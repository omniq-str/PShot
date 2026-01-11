package g0;

import e0.C0201a;
import e0.C0204d;
import e0.q;
import e0.r;
import f0.InterfaceC0208a;
import f0.InterfaceC0211d;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l0.C0261a;
import m0.C0263a;

/* renamed from: g0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0216d implements r, Cloneable {

    /* renamed from: g, reason: collision with root package name */
    public static final C0216d f4822g = new C0216d();

    /* renamed from: d, reason: collision with root package name */
    private boolean f4826d;

    /* renamed from: a, reason: collision with root package name */
    private double f4823a = -1.0d;

    /* renamed from: b, reason: collision with root package name */
    private int f4824b = 136;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4825c = true;

    /* renamed from: e, reason: collision with root package name */
    private List f4827e = Collections.emptyList();

    /* renamed from: f, reason: collision with root package name */
    private List f4828f = Collections.emptyList();

    /* renamed from: g0.d$a */
    class a extends q {

        /* renamed from: a, reason: collision with root package name */
        private q f4829a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4830b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4831c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0204d f4832d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ C0261a f4833e;

        a(boolean z2, boolean z3, C0204d c0204d, C0261a c0261a) {
            this.f4830b = z2;
            this.f4831c = z3;
            this.f4832d = c0204d;
            this.f4833e = c0261a;
        }

        private q e() {
            q qVar = this.f4829a;
            if (qVar != null) {
                return qVar;
            }
            q qVarM = this.f4832d.m(C0216d.this, this.f4833e);
            this.f4829a = qVarM;
            return qVarM;
        }

        @Override // e0.q
        public Object b(C0263a c0263a) throws IOException {
            if (!this.f4830b) {
                return e().b(c0263a);
            }
            c0263a.J();
            return null;
        }

        @Override // e0.q
        public void d(m0.c cVar, Object obj) throws IOException {
            if (this.f4831c) {
                cVar.n();
            } else {
                e().d(cVar, obj);
            }
        }
    }

    private boolean d(Class cls) {
        if (this.f4823a != -1.0d && !l((InterfaceC0211d) cls.getAnnotation(InterfaceC0211d.class), (f0.e) cls.getAnnotation(f0.e.class))) {
            return true;
        }
        if (this.f4825c || !h(cls)) {
            return g(cls);
        }
        return true;
    }

    private boolean e(Class cls, boolean z2) {
        Iterator it = (z2 ? this.f4827e : this.f4828f).iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    private boolean g(Class cls) {
        return (Enum.class.isAssignableFrom(cls) || i(cls) || (!cls.isAnonymousClass() && !cls.isLocalClass())) ? false : true;
    }

    private boolean h(Class cls) {
        return cls.isMemberClass() && !i(cls);
    }

    private boolean i(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean j(InterfaceC0211d interfaceC0211d) {
        if (interfaceC0211d != null) {
            return this.f4823a >= interfaceC0211d.value();
        }
        return true;
    }

    private boolean k(f0.e eVar) {
        if (eVar != null) {
            return this.f4823a < eVar.value();
        }
        return true;
    }

    private boolean l(InterfaceC0211d interfaceC0211d, f0.e eVar) {
        return j(interfaceC0211d) && k(eVar);
    }

    @Override // e0.r
    public q a(C0204d c0204d, C0261a c0261a) {
        Class clsC = c0261a.c();
        boolean zD = d(clsC);
        boolean z2 = zD || e(clsC, true);
        boolean z3 = zD || e(clsC, false);
        if (z2 || z3) {
            return new a(z3, z2, c0204d, c0261a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0216d clone() {
        try {
            return (C0216d) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean c(Class cls, boolean z2) {
        return d(cls) || e(cls, z2);
    }

    public boolean f(Field field, boolean z2) {
        InterfaceC0208a interfaceC0208a;
        if ((this.f4824b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f4823a != -1.0d && !l((InterfaceC0211d) field.getAnnotation(InterfaceC0211d.class), (f0.e) field.getAnnotation(f0.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f4826d && ((interfaceC0208a = (InterfaceC0208a) field.getAnnotation(InterfaceC0208a.class)) == null || (!z2 ? interfaceC0208a.deserialize() : interfaceC0208a.serialize()))) {
            return true;
        }
        if ((!this.f4825c && h(field.getType())) || g(field.getType())) {
            return true;
        }
        List list = z2 ? this.f4827e : this.f4828f;
        if (list.isEmpty()) {
            return false;
        }
        new C0201a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }
}
