package re.tipayet.app.controller;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;
import re.tipayet.app.entity.*;
import re.tipayet.app.repository.*;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class HomeControllerTest {
    PlatRepository plats; ClientRepository clients; CommandeRepository commandes; HomeController controller;
    @BeforeEach void setup(){plats=mock(PlatRepository.class);clients=mock(ClientRepository.class);commandes=mock(CommandeRepository.class);controller=new HomeController(plats,clients,commandes);}

    @Test void refusesDishMadeUnavailableBeforeCheckout(){
        Plat p=new Plat();p.setIdplat(7);p.setEstactif(true);p.setEstdispolible(false);
        when(plats.findAllById(any())).thenReturn(List.of(p)); MockHttpSession session=new MockHttpSession();session.setAttribute("panier",new LinkedHashMap<>(Map.of(7,1)));
        ExtendedModelMap model=new ExtendedModelMap();
        assertEquals("html/client_mon_panier",controller.valider("Alex","Test","0600000000",session,model,new RedirectAttributesModelMap()));
        verify(commandes,never()).save(any());
    }
    @Test void persistsSnapshotsFromDatabaseAndClearsCart(){
        Plat p=new Plat();p.setIdplat(7);p.setNom("Cari");p.setPrix(new BigDecimal("9.50"));p.setEstactif(true);p.setEstdispolible(true);
        when(plats.findAllById(any())).thenReturn(List.of(p)); MockHttpSession session=new MockHttpSession();session.setAttribute("panier",new LinkedHashMap<>(Map.of(7,2)));
        ExtendedModelMap model=new ExtendedModelMap();
        assertEquals("html/client_commande_confirm_e",controller.valider("Alex","Test","0600000000",session,model,new RedirectAttributesModelMap()));
        verify(commandes).save(argThat(c->c.getLignes().size()==1 && c.getLignes().getFirst().getPrixUnitaire().equals(new BigDecimal("9.50")) && c.getLignes().getFirst().getNomPlat().equals("Cari") && c.getLignes().getFirst().getQuantite()==2 && c.getDateCreation()!=null && "À préparer".equals(c.getStatut()) && c.getReference().matches("TP-[0-9A-F]{12}")));
        assertNull(session.getAttribute("panier"));
    }
    @Test void refusesEmptyContactFields(){
        assertEquals("redirect:/panier",controller.valider(" ","Test","0600",new MockHttpSession(),new ExtendedModelMap(),new RedirectAttributesModelMap()));
        verify(clients,never()).save(any());
    }
    @Test void refusesMissingOrNegativePriceWithoutPersisting(){
        Plat p=new Plat();p.setIdplat(7);p.setNom("Cari");p.setEstactif(true);p.setEstdispolible(true);
        when(plats.findAllById(any())).thenReturn(List.of(p)); MockHttpSession session=new MockHttpSession();session.setAttribute("panier",new LinkedHashMap<>(Map.of(7,1)));
        assertEquals("html/client_mon_panier",controller.valider("Alex","Test","0600000000",session,new ExtendedModelMap(),new RedirectAttributesModelMap()));
        verify(commandes,never()).save(any());
    }
    @Test void refusesNonPositiveQuantity(){
        Plat p=new Plat();p.setIdplat(7);p.setNom("Cari");p.setPrix(new BigDecimal("9.50"));p.setEstactif(true);p.setEstdispolible(true);
        when(plats.findAllById(any())).thenReturn(List.of(p)); MockHttpSession session=new MockHttpSession();session.setAttribute("panier",new LinkedHashMap<>(Map.of(7,0)));
        assertEquals("html/client_mon_panier",controller.valider("Alex","Test","0600000000",session,new ExtendedModelMap(),new RedirectAttributesModelMap()));
        verify(commandes,never()).save(any());
    }
}
