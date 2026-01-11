package l0;

import g0.AbstractC0214b;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0261a {

    /* renamed from: a, reason: collision with root package name */
    private final Class f5132a;

    /* renamed from: b, reason: collision with root package name */
    private final Type f5133b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5134c;

    private C0261a(Type type) {
        Objects.requireNonNull(type);
        Type typeB = AbstractC0214b.b(type);
        this.f5133b = typeB;
        this.f5132a = AbstractC0214b.k(typeB);
        this.f5134c = typeB.hashCode();
    }

    public static C0261a a(Class cls) {
        return new C0261a(cls);
    }

    public static C0261a b(Type type) {
        return new C0261a(type);
    }

    public final Class c() {
        return this.f5132a;
    }

    public final Type d() {
        return this.f5133b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0261a) && AbstractC0214b.f(this.f5133b, ((C0261a) obj).f5133b);
    }

    public final int hashCode() {
        return this.f5134c;
    }

    public final String toString() {
        return AbstractC0214b.t(this.f5133b);
    }
}
