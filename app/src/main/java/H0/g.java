package h0;

import e0.AbstractC0206f;
import e0.C0204d;
import e0.q;
import e0.r;
import g0.AbstractC0214b;
import g0.AbstractC0218f;
import g0.AbstractC0225m;
import g0.C0215c;
import g0.InterfaceC0221i;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public final class g implements r {

    /* renamed from: a, reason: collision with root package name */
    private final C0215c f4929a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f4930b;

    private final class a extends q {

        /* renamed from: a, reason: collision with root package name */
        private final q f4931a;

        /* renamed from: b, reason: collision with root package name */
        private final q f4932b;

        /* renamed from: c, reason: collision with root package name */
        private final InterfaceC0221i f4933c;

        public a(C0204d c0204d, Type type, q qVar, Type type2, q qVar2, InterfaceC0221i interfaceC0221i) {
            this.f4931a = new l(c0204d, qVar, type);
            this.f4932b = new l(c0204d, qVar2, type2);
            this.f4933c = interfaceC0221i;
        }

        private String e(AbstractC0206f abstractC0206f) {
            if (!abstractC0206f.g()) {
                if (abstractC0206f.e()) {
                    return "null";
                }
                throw new AssertionError();
            }
            e0.k kVarC = abstractC0206f.c();
            if (kVarC.m()) {
                return String.valueOf(kVarC.i());
            }
            if (kVarC.k()) {
                return Boolean.toString(kVarC.h());
            }
            if (kVarC.n()) {
                return kVarC.j();
            }
            throw new AssertionError();
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(C0263a c0263a) throws IOException {
            EnumC0264b enumC0264bZ = c0263a.z();
            if (enumC0264bZ == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            Map map = (Map) this.f4933c.a();
            if (enumC0264bZ == EnumC0264b.BEGIN_ARRAY) {
                c0263a.a();
                while (c0263a.l()) {
                    c0263a.a();
                    Object objB = this.f4931a.b(c0263a);
                    if (map.put(objB, this.f4932b.b(c0263a)) != null) {
                        throw new e0.l("duplicate key: " + objB);
                    }
                    c0263a.f();
                }
                c0263a.f();
            } else {
                c0263a.b();
                while (c0263a.l()) {
                    AbstractC0218f.f4836a.a(c0263a);
                    Object objB2 = this.f4931a.b(c0263a);
                    if (map.put(objB2, this.f4932b.b(c0263a)) != null) {
                        throw new e0.l("duplicate key: " + objB2);
                    }
                }
                c0263a.g();
            }
            return map;
        }

        @Override // e0.q
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Map map) throws IOException {
            if (map == null) {
                cVar.n();
                return;
            }
            if (!g.this.f4930b) {
                cVar.d();
                for (Map.Entry entry : map.entrySet()) {
                    cVar.l(String.valueOf(entry.getKey()));
                    this.f4932b.d(cVar, entry.getValue());
                }
                cVar.g();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i2 = 0;
            boolean z2 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                AbstractC0206f abstractC0206fC = this.f4931a.c(entry2.getKey());
                arrayList.add(abstractC0206fC);
                arrayList2.add(entry2.getValue());
                z2 |= abstractC0206fC.d() || abstractC0206fC.f();
            }
            if (!z2) {
                cVar.d();
                int size = arrayList.size();
                while (i2 < size) {
                    cVar.l(e((AbstractC0206f) arrayList.get(i2)));
                    this.f4932b.d(cVar, arrayList2.get(i2));
                    i2++;
                }
                cVar.g();
                return;
            }
            cVar.c();
            int size2 = arrayList.size();
            while (i2 < size2) {
                cVar.c();
                AbstractC0225m.a((AbstractC0206f) arrayList.get(i2), cVar);
                this.f4932b.d(cVar, arrayList2.get(i2));
                cVar.f();
                i2++;
            }
            cVar.f();
        }
    }

    public g(C0215c c0215c, boolean z2) {
        this.f4929a = c0215c;
        this.f4930b = z2;
    }

    private q b(C0204d c0204d, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? m.f5001f : c0204d.l(C0261a.b(type));
    }

    @Override // e0.r
    public q a(C0204d c0204d, C0261a c0261a) throws NoSuchMethodException, SecurityException {
        Type typeD = c0261a.d();
        Class clsC = c0261a.c();
        if (!Map.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type[] typeArrJ = AbstractC0214b.j(typeD, clsC);
        return new a(c0204d, typeArrJ[0], b(c0204d, typeArrJ[0]), typeArrJ[1], c0204d.l(C0261a.b(typeArrJ[1])), this.f4929a.b(c0261a));
    }
}
