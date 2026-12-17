package re.tipayet.app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import javax.imageio.IIOImage;
import javax.imageio.ImageWriteParam;
import javax.imageio.stream.ImageOutputStream;

/**
 * Valide, redimensionne et stocke les photos de plats hors du JAR.
 *
 * <p>Le service vérifie le type annoncé et la signature réelle du fichier,
 * limite sa taille et produit un nom aléatoire avant l'écriture.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC12, US14 et critère R-14.</p>
 */
@Service
public class PhotoStorageService {
    /** Taille maximale acceptée pour un fichier téléversé (5 Mio). */
    public static final long MAX_BYTES = 5L * 1024 * 1024;
    private final Path directory;

    /**
     * Configure le répertoire externe destiné aux fichiers image.
     *
     * @param directory chemin du répertoire configuré
     */
    public PhotoStorageService(@Value("${TIPAYET_PHOTO_DIR:${tipayet.photo-dir:./storage/photos}}") String directory) {
        this.directory=Path.of(directory).toAbsolutePath().normalize();
    }
    /**
     * Valide et enregistre une image PNG ou JPEG redimensionnée.
     *
     * @param upload fichier fourni par le formulaire gérant
     * @return chemin public de l'image enregistrée sous {@code /photos/}
     * @throws IOException si la lecture ou l'écriture du fichier échoue
     * @throws IllegalArgumentException si le fichier est vide, trop grand ou invalide
     */
    public String store(MultipartFile upload) throws IOException {
        if(upload==null || upload.isEmpty()) throw new IllegalArgumentException("Choisissez un fichier image.");
        if(upload.getSize()>MAX_BYTES) throw new IllegalArgumentException("La photo ne doit pas dépasser 5 Mo.");
        String mime=upload.getContentType();
        String expected="image/png".equalsIgnoreCase(mime)?"png":"image/jpeg".equalsIgnoreCase(mime)?"jpg":null;
        if(expected==null) throw new IllegalArgumentException("Formats acceptés : PNG ou JPEG.");
        byte[] content=upload.getBytes();
        boolean png=content.length>=8 && (content[0]&255)==137 && content[1]==80 && content[2]==78 && content[3]==71 && content[4]==13 && content[5]==10 && content[6]==26 && content[7]==10;
        boolean jpeg=content.length>=3 && (content[0]&255)==255 && (content[1]&255)==216 && (content[2]&255)==255;
        if(("png".equals(expected)&&!png)||("jpg".equals(expected)&&!jpeg)) throw new IllegalArgumentException("Le contenu du fichier ne correspond pas à son type annoncé.");
        BufferedImage image;
        try(var in=new java.io.ByteArrayInputStream(content)) {
            image=ImageIO.read(in);
            if(image==null || image.getWidth()>6000 || image.getHeight()>6000) throw new IllegalArgumentException("Le fichier n'est pas une image valide ou ses dimensions sont trop grandes.");
        }
        byte[] optimized=optimize(image,expected);
        String extension="png".equals(expected)?".png":".jpg";
        String filename=UUID.randomUUID()+extension;
        Files.createDirectories(directory);
        Path target=directory.resolve(filename).normalize();
        if(!target.startsWith(directory)) throw new IllegalArgumentException("Nom de fichier invalide.");
        Files.write(target,optimized,StandardOpenOption.CREATE_NEW,StandardOpenOption.WRITE);
        return "/photos/"+filename;
    }

    /**
     * Réduit les dimensions à 1600 pixels au plus et encode l'image de sortie.
     *
     * @param source image validée en mémoire
     * @param format format de sortie {@code png} ou {@code jpg}
     * @return octets de l'image optimisée
     * @throws IOException si aucun encodeur ne peut écrire l'image
     */
    private byte[] optimize(BufferedImage source,String format) throws IOException {
        double scale=Math.min(1d,1600d/Math.max(source.getWidth(),source.getHeight()));
        int width=Math.max(1,(int)Math.round(source.getWidth()*scale));
        int height=Math.max(1,(int)Math.round(source.getHeight()*scale));
        int type="png".equals(format)?BufferedImage.TYPE_INT_ARGB:BufferedImage.TYPE_INT_RGB;
        BufferedImage resized=new BufferedImage(width,height,type);
        Graphics2D graphics=resized.createGraphics();
        if(!"png".equals(format)){graphics.setColor(Color.WHITE);graphics.fillRect(0,0,width,height);}
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics.setRenderingHint(RenderingHints.KEY_RENDERING,RenderingHints.VALUE_RENDER_QUALITY);
        graphics.drawImage(source,0,0,width,height,null);graphics.dispose();
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();
        if("png".equals(format)){ImageIO.write(resized,"png",bytes);return bytes.toByteArray();}
        var writer=ImageIO.getImageWritersByFormatName("jpeg").next();
        try(ImageOutputStream output=ImageIO.createImageOutputStream(bytes)){
            writer.setOutput(output);ImageWriteParam params=writer.getDefaultWriteParam();
            if(params.canWriteCompressed()){params.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);params.setCompressionQuality(0.82f);}
            writer.write(null,new IIOImage(resized,null,null),params);
        } finally {writer.dispose();}
        return bytes.toByteArray();
    }
}
