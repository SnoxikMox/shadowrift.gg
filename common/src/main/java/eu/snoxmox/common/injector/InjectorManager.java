package eu.snoxmox.common.injector;

import eu.snoxmox.common.injector.annotation.Inject;
import eu.snoxmox.common.injector.model.Injector;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class InjectorManager {

    final List<Injector<?>> injectors = new ArrayList<>();

    Injector<?> findInjector(Class<?> target) {
        return injectors.stream()
                .filter(injector -> injector.getIndicator().equals(target))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Injector for " + target.getName() + " not found"));
    }

    public void addInjector(Injector<?>... injector) {
        injectors.addAll(List.of(injector));
        setupAllInjectors();
    }

    Set<Field> findAllFieldsToInject() {
        Reflections reflections = new Reflections(new ConfigurationBuilder()
                .setUrls(ClasspathHelper.forClassLoader(Thread.currentThread().getContextClassLoader()))
                .addScanners(Scanners.FieldsAnnotated));
        return reflections.getFieldsAnnotatedWith(Inject.class);
    }

    void setupAllInjectors() {
        Set<Field> fields = findAllFieldsToInject();
        for (Field field : fields) {
            if (!Modifier.isStatic(field.getModifiers())) continue;
            Object value = findInjector(field.getType()).getInstance();
            boolean restore = field.canAccess(null);
            if (!restore) field.setAccessible(true);
            try { field.set(null, value); }
            catch (IllegalAccessException e) { throw new RuntimeException(e); }
            finally { if (!restore) field.setAccessible(false); }
        }
    }

    public void injectInto(Object target) {
        for (Field field : target.getClass().getDeclaredFields()) {
            long start = System.currentTimeMillis();
            if (!field.isAnnotationPresent(Inject.class)) continue;
            Object value = findInjector(field.getType()).getInstance();
            boolean restore = field.canAccess(target);
            if (!restore) field.setAccessible(true);
            try { field.set(target, value); }
            catch (IllegalAccessException e) { throw new RuntimeException(e); }
            finally { if (!restore) field.setAccessible(false); }
            System.out.println("Injected " + field.getType().getSimpleName() + " into " + target.getClass().getSimpleName() + " in " + (System.currentTimeMillis() - start) + "ms");
        }
    }
}
