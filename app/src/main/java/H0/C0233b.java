package h0;

import e0.C0204d;
import e0.q;
import e0.r;
import g0.AbstractC0214b;
import g0.C0215c;
import g0.InterfaceC0221i;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0233b implements r {

    /* renamed from: a, reason: collision with root package name */
    private final C0215c f4916a;

    /* renamed from: h0.b$a */
    private static final class a extends q {

        /* renamed from: a, reason: collision with root package name */
        private final q f4917a;

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC0221i f4918b;

        public a(C0204d c0204d, Type type, q qVar, InterfaceC0221i interfaceC0221i) {
            this.f4917a = new l(c0204d, qVar, type);
            this.f4918b = interfaceC0221i;
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            Collection collection = (Collection) this.f4918b.a();
            c0263a.a();
            while (c0263a.l()) {
                collection.add(this.f4917a.b(c0263a));
            }
            c0263a.f();
            return collection;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Collection collection) throws IOException {
            if (collection == null) {
                cVar.n();
                return;
            }
            cVar.c();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f4917a.d(cVar, it.next());
            }
            cVar.f();
        }
    }

    public C0233b(C0215c c0215c) {
        this.f4916a = c0215c;
    }

    @Override // e0.r
    public q a(C0204d c0204d, C0261a c0261a) {
        Type typeD = c0261a.d();
        Class clsC = c0261a.c();
        if (!Collection.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type typeH = AbstractC0214b.h(typeD, clsC);
        return new a(c0204d, typeH, c0204d.l(C0261a.b(typeH)), this.f4916a.b(c0261a));
    }
}
