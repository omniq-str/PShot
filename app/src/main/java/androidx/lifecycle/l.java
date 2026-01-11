package androidx.lifecycle;

import androidx.lifecycle.f;
import i.C0246c;
import j.C0250a;
import j.C0251b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class l extends f {

    /* renamed from: j, reason: collision with root package name */
    public static final a f3252j = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3253b;

    /* renamed from: c, reason: collision with root package name */
    private C0250a f3254c;

    /* renamed from: d, reason: collision with root package name */
    private f.b f3255d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f3256e;

    /* renamed from: f, reason: collision with root package name */
    private int f3257f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3258g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3259h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f3260i;

    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        public final f.b a(f.b bVar, f.b bVar2) {
            B0.i.e(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private f.b f3261a;

        /* renamed from: b, reason: collision with root package name */
        private i f3262b;

        public b(j jVar, f.b bVar) {
            B0.i.e(bVar, "initialState");
            B0.i.b(jVar);
            this.f3262b = m.f(jVar);
            this.f3261a = bVar;
        }

        public final void a(k kVar, f.a aVar) {
            B0.i.e(aVar, "event");
            f.b bVarD = aVar.d();
            this.f3261a = l.f3252j.a(this.f3261a, bVarD);
            i iVar = this.f3262b;
            B0.i.b(kVar);
            iVar.d(kVar, aVar);
            this.f3261a = bVarD;
        }

        public final f.b b() {
            return this.f3261a;
        }
    }

    private l(k kVar, boolean z2) {
        this.f3253b = z2;
        this.f3254c = new C0250a();
        this.f3255d = f.b.INITIALIZED;
        this.f3260i = new ArrayList();
        this.f3256e = new WeakReference(kVar);
    }

    private final void d(k kVar) {
        Iterator itA = this.f3254c.a();
        B0.i.d(itA, "observerMap.descendingIterator()");
        while (itA.hasNext() && !this.f3259h) {
            Map.Entry entry = (Map.Entry) itA.next();
            B0.i.d(entry, "next()");
            j jVar = (j) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3255d) > 0 && !this.f3259h && this.f3254c.contains(jVar)) {
                f.a aVarA = f.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                l(aVarA.d());
                bVar.a(kVar, aVarA);
                k();
            }
        }
    }

    private final f.b e(j jVar) {
        b bVar;
        Map.Entry entryI = this.f3254c.i(jVar);
        f.b bVar2 = null;
        f.b bVarB = (entryI == null || (bVar = (b) entryI.getValue()) == null) ? null : bVar.b();
        if (!this.f3260i.isEmpty()) {
            bVar2 = (f.b) this.f3260i.get(r0.size() - 1);
        }
        a aVar = f3252j;
        return aVar.a(aVar.a(this.f3255d, bVarB), bVar2);
    }

    private final void f(String str) {
        if (!this.f3253b || C0246c.f().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(k kVar) {
        C0251b.d dVarD = this.f3254c.d();
        B0.i.d(dVarD, "observerMap.iteratorWithAdditions()");
        while (dVarD.hasNext() && !this.f3259h) {
            Map.Entry entry = (Map.Entry) dVarD.next();
            j jVar = (j) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f3255d) < 0 && !this.f3259h && this.f3254c.contains(jVar)) {
                l(bVar.b());
                f.a aVarB = f.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(kVar, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f3254c.size() == 0) {
            return true;
        }
        Map.Entry entryB = this.f3254c.b();
        B0.i.b(entryB);
        f.b bVarB = ((b) entryB.getValue()).b();
        Map.Entry entryE = this.f3254c.e();
        B0.i.b(entryE);
        f.b bVarB2 = ((b) entryE.getValue()).b();
        return bVarB == bVarB2 && this.f3255d == bVarB2;
    }

    private final void j(f.b bVar) {
        f.b bVar2 = this.f3255d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == f.b.INITIALIZED && bVar == f.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f3255d + " in component " + this.f3256e.get()).toString());
        }
        this.f3255d = bVar;
        if (this.f3258g || this.f3257f != 0) {
            this.f3259h = true;
            return;
        }
        this.f3258g = true;
        n();
        this.f3258g = false;
        if (this.f3255d == f.b.DESTROYED) {
            this.f3254c = new C0250a();
        }
    }

    private final void k() {
        this.f3260i.remove(r1.size() - 1);
    }

    private final void l(f.b bVar) {
        this.f3260i.add(bVar);
    }

    private final void n() {
        k kVar = (k) this.f3256e.get();
        if (kVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f3259h = false;
            f.b bVar = this.f3255d;
            Map.Entry entryB = this.f3254c.b();
            B0.i.b(entryB);
            if (bVar.compareTo(((b) entryB.getValue()).b()) < 0) {
                d(kVar);
            }
            Map.Entry entryE = this.f3254c.e();
            if (!this.f3259h && entryE != null && this.f3255d.compareTo(((b) entryE.getValue()).b()) > 0) {
                g(kVar);
            }
        }
        this.f3259h = false;
    }

    @Override // androidx.lifecycle.f
    public void a(j jVar) {
        k kVar;
        B0.i.e(jVar, "observer");
        f("addObserver");
        f.b bVar = this.f3255d;
        f.b bVar2 = f.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = f.b.INITIALIZED;
        }
        b bVar3 = new b(jVar, bVar2);
        if (((b) this.f3254c.g(jVar, bVar3)) == null && (kVar = (k) this.f3256e.get()) != null) {
            boolean z2 = this.f3257f != 0 || this.f3258g;
            f.b bVarE = e(jVar);
            this.f3257f++;
            while (bVar3.b().compareTo(bVarE) < 0 && this.f3254c.contains(jVar)) {
                l(bVar3.b());
                f.a aVarB = f.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(kVar, aVarB);
                k();
                bVarE = e(jVar);
            }
            if (!z2) {
                n();
            }
            this.f3257f--;
        }
    }

    @Override // androidx.lifecycle.f
    public f.b b() {
        return this.f3255d;
    }

    @Override // androidx.lifecycle.f
    public void c(j jVar) {
        B0.i.e(jVar, "observer");
        f("removeObserver");
        this.f3254c.h(jVar);
    }

    public void h(f.a aVar) {
        B0.i.e(aVar, "event");
        f("handleLifecycleEvent");
        j(aVar.d());
    }

    public void m(f.b bVar) {
        B0.i.e(bVar, "state");
        f("setCurrentState");
        j(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(k kVar) {
        this(kVar, true);
        B0.i.e(kVar, "provider");
    }
}
