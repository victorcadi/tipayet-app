package re.tipayet.app.service;

import org.junit.jupiter.api.Test;
import re.tipayet.app.entity.Plat;
import re.tipayet.app.repository.AllergeneRepository;
import java.util.List;
import static org.mockito.Mockito.*;

class AllergeneServiceTest {
    @Test void storesOnlyLabelsExplicitlyEnteredByManager(){
        AllergeneRepository repository=mock(AllergeneRepository.class);AllergeneService service=new AllergeneService(repository);Plat p=new Plat();p.setIdplat(42);
        service.remplacer(p,"Arachides, lait\n soja, lait ");
        verify(repository).deleteAll(List.of());verify(repository,times(3)).save(argThat(a->List.of("Arachides","lait","soja").contains(a.getLibelle())&&a.getPlat()==p));
    }
    @Test void blankInputClearsExistingValuesWithoutInventingAny(){
        AllergeneRepository repository=mock(AllergeneRepository.class);AllergeneService service=new AllergeneService(repository);Plat p=new Plat();p.setIdplat(42);
        service.remplacer(p,null);verify(repository).deleteAll(List.of());verify(repository,never()).save(any());
    }
}
