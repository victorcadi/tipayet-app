package re.tipayet.app;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import re.tipayet.app.entity.*;
import re.tipayet.app.repository.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class OrderJourneyIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired PlatRepository plats;
    @Autowired ClientRepository clients;
    @Autowired CommandeRepository commandes;
    @Autowired LigneCommandeRepository lignes;
    @Autowired AllergeneRepository allergenes;
    private final List<Path> createdPhotos=new ArrayList<>();

    @AfterEach void cleanupPhotos() throws Exception {for(Path p:createdPhotos)Files.deleteIfExists(p);}

    @Test void clientCanBrowseCartChangeQuantitiesAndCheckoutWithoutEmail() throws Exception {
        Plat a=plat("Cari-it-"+UUID.randomUUID(),"2.50");Plat b=plat("Rougail-it-"+UUID.randomUUID(),"4.00");
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString(a.getNom())));
        mvc.perform(get("/plats/{id}",a.getIdplat())).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString(a.getNom())));
        MvcResult addedA=mvc.perform(post("/panier/ajouter/{id}",a.getIdplat()).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection()).andReturn();
        MockHttpSession session=(MockHttpSession)addedA.getRequest().getSession(false);
        mvc.perform(post("/panier/ajouter/{id}",a.getIdplat()).session(session).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        mvc.perform(post("/panier/ajouter/{id}",b.getIdplat()).session(session).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        mvc.perform(post("/panier/{id}",a.getIdplat()).session(session).param("quantite","3").with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        mvc.perform(get("/panier").session(session)).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("11.50")));
        mvc.perform(get("/").session(session)).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("11.50")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString(a.getNom())))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Voir mon panier")));
        String info=mvc.perform(get("/commande").session(session)).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertTrue(info.contains("Dès que votre commande sera prête"));assertFalse(info.toLowerCase().contains("email"));assertFalse(info.toLowerCase().contains("e-mail"));
        String confirmation=mvc.perform(post("/commande").session(session).param("prenom","Alex").param("nom","Integration").param("telephone","0692000000").with(SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Paiement en espèces"))).andReturn().getResponse().getContentAsString();
        var matcher=Pattern.compile("TP-[0-9A-F]{12}").matcher(confirmation);assertTrue(matcher.find());
        Commande saved=commandes.findByReference(matcher.group()).orElseThrow();
        assertEquals(2,saved.getLignes().size());assertEquals("À préparer",saved.getStatut());
        LigneCommande lineA=saved.getLignes().stream().filter(l->l.getPlat().getIdplat().equals(a.getIdplat())).findFirst().orElseThrow();
        assertEquals(3,lineA.getQuantite());assertEquals(a.getNom(),lineA.getNomPlat());assertEquals(new BigDecimal("2.50"),lineA.getPrixUnitaire());
        assertEquals("Alex",saved.getClient().getPrenom());assertNull(session.getAttribute("panier"));
    }

    @Test @WithMockUser(roles="GERANT") void managerSeesOrdersAndCanMarkThemReady() throws Exception {
        Client client=new Client();client.setPrenom("Sam");client.setNom("Test");client.setTelephone("0692111222");clients.save(client);
        Plat p=plat("Plat-admin-"+UUID.randomUUID(),"7.25");Commande c=new Commande();c.setClient(client);c.setReference("TP-IT-"+UUID.randomUUID().toString().substring(0,8));c.setDateCreation(java.time.LocalDateTime.now());c.setStatut("À préparer");
        LigneCommande l=new LigneCommande();l.setCommande(c);l.setPlat(p);l.setQuantite(2);l.setNomPlat(p.getNom());l.setPrixUnitaire(p.getPrix());c.getLignes().add(l);commandes.save(c);
        mvc.perform(get("/gerant/commandes")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("tel:0692111222"))).andExpect(content().string(org.hamcrest.Matchers.containsString(p.getNom())));
        mvc.perform(get("/gerant/commandes/{id}",c.getIdcommande())).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("tel:0692111222"))).andExpect(content().string(org.hamcrest.Matchers.containsString(p.getNom())));
        mvc.perform(post("/gerant/commandes/{id}/prete",c.getIdcommande()).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        assertEquals("Prête",commandes.findById(c.getIdcommande()).orElseThrow().getStatut());
    }

    @Test @WithMockUser(roles="GERANT") void managerCanCreateEditAvailabilityAllergensAndReplacePhoto() throws Exception {
        String key=UUID.randomUUID().toString();
        MockMultipartFile firstPhoto=new MockMultipartFile("photoFile","first.png","image/png",png());
        mvc.perform(multipart("/gerant/plats").file(firstPhoto).param("nom","Plat-test-"+key).param("prix","8.50").param("description","Test integration").param("estdispolible","true").param("allergenesSaisis","Arachides, lait").with(SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection());
        Plat p=plats.findAllByOrderByNomAsc().stream().filter(x->x.getNom().equals("Plat-test-"+key)).findFirst().orElseThrow();
        assertEquals(2,allergenes.findAllByPlat_Idplat(p.getIdplat()).size());String oldPhoto=p.getPhoto();createdPhotos.add(Path.of("storage/photos").toAbsolutePath().resolve(Path.of(oldPhoto).getFileName()));assertTrue(Files.exists(createdPhotos.getLast()));
        mvc.perform(get("/gerant/plats")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString(p.getNom()))).andExpect(content().string(org.hamcrest.Matchers.containsString(oldPhoto)));
        mvc.perform(get("/gerant/plats/{id}/modifier",p.getIdplat())).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Arachides")));
        MockMultipartFile replacement=new MockMultipartFile("photoFile","replacement.png","image/png",png());
        mvc.perform(multipart("/gerant/plats/{id}",p.getIdplat()).file(replacement).param("nom","Plat-modifie-"+key).param("prix","9.25").param("description","Description modifiee").param("allergenesSaisis","Soja").with(SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection());
        p=plats.findById(p.getIdplat()).orElseThrow();assertEquals("Plat-modifie-"+key,p.getNom());assertEquals(new BigDecimal("9.25"),p.getPrix());assertNotEquals(oldPhoto,p.getPhoto());assertTrue(p.getEstdispolible());
        createdPhotos.add(Path.of("storage/photos").toAbsolutePath().resolve(Path.of(p.getPhoto()).getFileName()));assertTrue(Files.exists(createdPhotos.getLast()));
        var savedAllergens=allergenes.findAllByPlat_Idplat(p.getIdplat());assertEquals(1,savedAllergens.size());assertEquals("Soja",savedAllergens.getFirst().getLibelle());
        mvc.perform(post("/gerant/plats/{id}/disponibilite",p.getIdplat()).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        assertFalse(plats.findById(p.getIdplat()).orElseThrow().getEstdispolible());
        mvc.perform(post("/gerant/plats/{id}/disponibilite",p.getIdplat()).with(SecurityMockMvcRequestPostProcessors.csrf())).andExpect(status().is3xxRedirection());
        assertTrue(plats.findById(p.getIdplat()).orElseThrow().getEstdispolible());
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Disponible")));
    }

    private Plat plat(String nom,String prix){Plat p=new Plat();p.setNom(nom);p.setPrix(new BigDecimal(prix));p.setDescription("Plat pour test");p.setEstdispolible(true);p.setEstactif(true);return plats.save(p);}
    private byte[] png() throws Exception {var image=new BufferedImage(4,4,BufferedImage.TYPE_INT_RGB);var output=new ByteArrayOutputStream();ImageIO.write(image,"png",output);return output.toByteArray();}
}
