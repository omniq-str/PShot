package h0;

import e0.C0204d;
import e0.q;
import e0.r;
import f0.InterfaceC0209b;
import g0.C0215c;
import l0.C0261a;

/* loaded from: classes.dex */
public final class e implements r {

    /* renamed from: a, reason: collision with root package name */
    private final C0215c f4923a;

    public e(C0215c c0215c) {
        this.f4923a = c0215c;
    }

    @Override // e0.r
    public q a(C0204d c0204d, C0261a c0261a) {
        InterfaceC0209b interfaceC0209b = (InterfaceC0209b) c0261a.c().getAnnotation(InterfaceC0209b.class);
        if (interfaceC0209b == null) {
            return null;
        }
        return b(this.f4923a, c0204d, c0261a, interfaceC0209b);
    }

    q b(C0215c c0215c, C0204d c0204d, C0261a c0261a, InterfaceC0209b interfaceC0209b) {
        q qVarA;
        Object objA = c0215c.b(C0261a.a(interfaceC0209b.value())).a();
        boolean zNullSafe = interfaceC0209b.nullSafe();
        if (objA instanceof q) {
            qVarA = (q) objA;
        } else {
            if (!(objA instanceof r)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + c0261a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            qVarA = ((r) objA).a(c0204d, c0261a);
        }
        return (qVarA == null || !zNullSafe) ? qVarA : qVarA.a();
    }
}
