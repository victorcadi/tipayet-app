package re.tipayet.app.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PhotoStorageServiceTest {
    @TempDir Path temp;
    private byte[] png(int width,int height) throws Exception {var image=new BufferedImage(width,height,BufferedImage.TYPE_INT_RGB);var out=new ByteArrayOutputStream();ImageIO.write(image,"png",out);return out.toByteArray();}
    private byte[] jpeg(int width,int height) throws Exception {var image=new BufferedImage(width,height,BufferedImage.TYPE_INT_RGB);var out=new ByteArrayOutputStream();ImageIO.write(image,"jpeg",out);return out.toByteArray();}
    @Test void storesVerifiedPngWithGeneratedNameOutsideApplicationArchive() throws Exception {
        var storage=new PhotoStorageService(temp.toString());var file=new MockMultipartFile("photoFile","../../danger.png","image/png",png(2400,1200));
        String path=storage.store(file);assertTrue(path.matches("/photos/[0-9a-f-]{36}\\.png"));Path stored=temp.resolve(Path.of(path).getFileName());assertTrue(Files.exists(stored));
        var resized=ImageIO.read(stored.toFile());assertEquals(1600,resized.getWidth());assertEquals(800,resized.getHeight());
    }
    @Test void acceptsAndReencodesJpeg(){
        var storage=new PhotoStorageService(temp.toString());var file=new MockMultipartFile("photoFile","photo.jpg","image/jpeg",assertDoesNotThrow(()->jpeg(2000,1000)));
        String path=assertDoesNotThrow(()->storage.store(file));assertTrue(path.endsWith(".jpg"));
        assertDoesNotThrow(()->assertEquals(1600,ImageIO.read(temp.resolve(Path.of(path).getFileName()).toFile()).getWidth()));
    }
    @Test void rejectsUnsupportedMimeAndMismatchedContent() throws Exception {
        var storage=new PhotoStorageService(temp.toString());assertThrows(IllegalArgumentException.class,()->storage.store(new MockMultipartFile("f","a.svg","image/svg+xml","<svg/>".getBytes())));
        assertThrows(IllegalArgumentException.class,()->storage.store(new MockMultipartFile("f","a.png","image/png","not an image".getBytes())));
    }
    @Test void rejectsOversizedFile(){
        var storage=new PhotoStorageService(temp.toString());var tooLarge=new MockMultipartFile("f","a.png","image/png",new byte[(int)PhotoStorageService.MAX_BYTES+1]);
        assertThrows(IllegalArgumentException.class,()->storage.store(tooLarge));
    }
}
