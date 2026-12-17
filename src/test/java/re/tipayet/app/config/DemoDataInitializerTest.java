package re.tipayet.app.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Profile;
import re.tipayet.app.entity.Plat;
import re.tipayet.app.repository.PlatRepository;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DemoDataInitializerTest {
    @Test
    void insertsThreeClearlyMarkedAllergenFreeDishesOnlyOnce() throws Exception {
        PlatRepository repository = mock(PlatRepository.class);
        List<Plat> database = new ArrayList<>();
        when(repository.findAllByOrderByNomAsc()).thenAnswer(invocation -> new ArrayList<>(database));
        when(repository.save(any(Plat.class))).thenAnswer(invocation -> {
            Plat plat = invocation.getArgument(0);
            plat.setIdplat(database.size() + 1);
            database.add(plat);
            return plat;
        });

        DemoDataInitializer initializer = new DemoDataInitializer(repository);
        initializer.run(new DefaultApplicationArguments(new String[0]));
        initializer.run(new DefaultApplicationArguments(new String[0]));

        assertEquals(3, database.size());
        assertTrue(database.stream().allMatch(plat -> plat.getNom().startsWith("TEST — ")));
        assertTrue(database.stream().allMatch(plat -> plat.getDescription().contains("prix fictif")));
        assertTrue(database.stream().allMatch(plat -> plat.getAllergenes().isEmpty()));
        assertEquals(2, database.stream().filter(plat -> Boolean.TRUE.equals(plat.getEstdispolible())).count());
        assertEquals(1, database.stream().filter(plat -> Boolean.FALSE.equals(plat.getEstdispolible())).count());
        verify(repository, times(3)).save(any(Plat.class));
    }

    @Test
    void initializerIsNotRegisteredWhenProdProfileIsActive() {
        new ApplicationContextRunner()
                .withInitializer(context -> context.getEnvironment().setActiveProfiles("prod"))
                .withUserConfiguration(DemoDataInitializer.class)
                .run(context -> assertFalse(context.containsBean("demoDataInitializer")));

        Profile profile = DemoDataInitializer.class.getAnnotation(Profile.class);
        assertArrayEquals(new String[]{"dev & !prod"}, profile.value());
    }
}
