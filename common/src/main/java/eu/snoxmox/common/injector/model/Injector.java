package eu.snoxmox.common.injector.model;



import java.lang.reflect.Constructor;
import java.util.Objects;
import java.util.function.Supplier;

public final class Injector<T> {
    private final Class<T> indicator;
    private final T prebuilt;
    private final Supplier<? extends T> maker;

    public Injector(Class<T> type) {
        this(type, (T) null);
    }

    public Injector(T instance) {
        this((Class<T>) instance.getClass(), instance);
    }

    public Injector(Class<T> type, T instance) {
        this.indicator = Objects.requireNonNull(type);
        this.prebuilt = instance;
        this.maker = null;
    }

    public Injector(Class<T> type, Supplier<? extends T> maker) {
        this.indicator = Objects.requireNonNull(type);
        this.prebuilt = null;
        this.maker = Objects.requireNonNull(maker);
    }

    public Class<T> getIndicator() { return indicator; }

    public T getInstance() {
        if (prebuilt != null) return prebuilt;
        if (maker != null)    return maker.get();
        try {
            Constructor<T> c = indicator.getDeclaredConstructor();
            if (!c.canAccess(null)) c.setAccessible(true);
            return c.newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Cannot create " + indicator.getName(), e);
        }
    }
}