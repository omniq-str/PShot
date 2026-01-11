package g0;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* renamed from: g0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0220h extends AbstractMap implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    private static final Comparator f4838i = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Comparator f4839a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4840b;

    /* renamed from: c, reason: collision with root package name */
    e f4841c;

    /* renamed from: d, reason: collision with root package name */
    int f4842d;

    /* renamed from: e, reason: collision with root package name */
    int f4843e;

    /* renamed from: f, reason: collision with root package name */
    final e f4844f;

    /* renamed from: g, reason: collision with root package name */
    private b f4845g;

    /* renamed from: h, reason: collision with root package name */
    private c f4846h;

    /* renamed from: g0.h$a */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: g0.h$b */
    class b extends AbstractSet {

        /* renamed from: g0.h$b$a */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0220h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C0220h.this.e((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarE;
            if (!(obj instanceof Map.Entry) || (eVarE = C0220h.this.e((Map.Entry) obj)) == null) {
                return false;
            }
            C0220h.this.h(eVarE, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0220h.this.f4842d;
        }
    }

    /* renamed from: g0.h$c */
    final class c extends AbstractSet {

        /* renamed from: g0.h$c$a */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a().f4860f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0220h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C0220h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C0220h.this.i(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0220h.this.f4842d;
        }
    }

    /* renamed from: g0.h$d */
    private abstract class d implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        e f4851a;

        /* renamed from: b, reason: collision with root package name */
        e f4852b = null;

        /* renamed from: c, reason: collision with root package name */
        int f4853c;

        d() {
            this.f4851a = C0220h.this.f4844f.f4858d;
            this.f4853c = C0220h.this.f4843e;
        }

        final e a() {
            e eVar = this.f4851a;
            C0220h c0220h = C0220h.this;
            if (eVar == c0220h.f4844f) {
                throw new NoSuchElementException();
            }
            if (c0220h.f4843e != this.f4853c) {
                throw new ConcurrentModificationException();
            }
            this.f4851a = eVar.f4858d;
            this.f4852b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4851a != C0220h.this.f4844f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f4852b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C0220h.this.h(eVar, true);
            this.f4852b = null;
            this.f4853c = C0220h.this.f4843e;
        }
    }

    public C0220h() {
        this(f4838i, true);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void g(e eVar, boolean z2) {
        while (eVar != null) {
            e eVar2 = eVar.f4856b;
            e eVar3 = eVar.f4857c;
            int i2 = eVar2 != null ? eVar2.f4863i : 0;
            int i3 = eVar3 != null ? eVar3.f4863i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                e eVar4 = eVar3.f4856b;
                e eVar5 = eVar3.f4857c;
                int i5 = (eVar4 != null ? eVar4.f4863i : 0) - (eVar5 != null ? eVar5.f4863i : 0);
                if (i5 == -1 || (i5 == 0 && !z2)) {
                    k(eVar);
                } else {
                    l(eVar3);
                    k(eVar);
                }
                if (z2) {
                    return;
                }
            } else if (i4 == 2) {
                e eVar6 = eVar2.f4856b;
                e eVar7 = eVar2.f4857c;
                int i6 = (eVar6 != null ? eVar6.f4863i : 0) - (eVar7 != null ? eVar7.f4863i : 0);
                if (i6 == 1 || (i6 == 0 && !z2)) {
                    l(eVar);
                } else {
                    k(eVar2);
                    l(eVar);
                }
                if (z2) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.f4863i = i2 + 1;
                if (z2) {
                    return;
                }
            } else {
                eVar.f4863i = Math.max(i2, i3) + 1;
                if (!z2) {
                    return;
                }
            }
            eVar = eVar.f4855a;
        }
    }

    private void j(e eVar, e eVar2) {
        e eVar3 = eVar.f4855a;
        eVar.f4855a = null;
        if (eVar2 != null) {
            eVar2.f4855a = eVar3;
        }
        if (eVar3 == null) {
            this.f4841c = eVar2;
        } else if (eVar3.f4856b == eVar) {
            eVar3.f4856b = eVar2;
        } else {
            eVar3.f4857c = eVar2;
        }
    }

    private void k(e eVar) {
        e eVar2 = eVar.f4856b;
        e eVar3 = eVar.f4857c;
        e eVar4 = eVar3.f4856b;
        e eVar5 = eVar3.f4857c;
        eVar.f4857c = eVar4;
        if (eVar4 != null) {
            eVar4.f4855a = eVar;
        }
        j(eVar, eVar3);
        eVar3.f4856b = eVar;
        eVar.f4855a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f4863i : 0, eVar4 != null ? eVar4.f4863i : 0) + 1;
        eVar.f4863i = iMax;
        eVar3.f4863i = Math.max(iMax, eVar5 != null ? eVar5.f4863i : 0) + 1;
    }

    private void l(e eVar) {
        e eVar2 = eVar.f4856b;
        e eVar3 = eVar.f4857c;
        e eVar4 = eVar2.f4856b;
        e eVar5 = eVar2.f4857c;
        eVar.f4856b = eVar5;
        if (eVar5 != null) {
            eVar5.f4855a = eVar;
        }
        j(eVar, eVar2);
        eVar2.f4857c = eVar;
        eVar.f4855a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f4863i : 0, eVar5 != null ? eVar5.f4863i : 0) + 1;
        eVar.f4863i = iMax;
        eVar2.f4863i = Math.max(iMax, eVar4 != null ? eVar4.f4863i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f4841c = null;
        this.f4842d = 0;
        this.f4843e++;
        e eVar = this.f4844f;
        eVar.f4859e = eVar;
        eVar.f4858d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return f(obj) != null;
    }

    e d(Object obj, boolean z2) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f4839a;
        e eVar2 = this.f4841c;
        if (eVar2 != null) {
            Comparable comparable = comparator == f4838i ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f4860f) : comparator.compare(obj, eVar2.f4860f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f4856b : eVar2.f4857c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z2) {
            return null;
        }
        e eVar4 = this.f4844f;
        if (eVar2 != null) {
            eVar = new e(this.f4840b, eVar2, obj, eVar4, eVar4.f4859e);
            if (iCompareTo < 0) {
                eVar2.f4856b = eVar;
            } else {
                eVar2.f4857c = eVar;
            }
            g(eVar2, true);
        } else {
            if (comparator == f4838i && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(this.f4840b, eVar2, obj, eVar4, eVar4.f4859e);
            this.f4841c = eVar;
        }
        this.f4842d++;
        this.f4843e++;
        return eVar;
    }

    e e(Map.Entry entry) {
        e eVarF = f(entry.getKey());
        if (eVarF == null || !a(eVarF.f4862h, entry.getValue())) {
            return null;
        }
        return eVarF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f4845g;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f4845g = bVar2;
        return bVar2;
    }

    e f(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return d(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarF = f(obj);
        if (eVarF != null) {
            return eVarF.f4862h;
        }
        return null;
    }

    void h(e eVar, boolean z2) {
        int i2;
        if (z2) {
            e eVar2 = eVar.f4859e;
            eVar2.f4858d = eVar.f4858d;
            eVar.f4858d.f4859e = eVar2;
        }
        e eVar3 = eVar.f4856b;
        e eVar4 = eVar.f4857c;
        e eVar5 = eVar.f4855a;
        int i3 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                j(eVar, eVar3);
                eVar.f4856b = null;
            } else if (eVar4 != null) {
                j(eVar, eVar4);
                eVar.f4857c = null;
            } else {
                j(eVar, null);
            }
            g(eVar5, false);
            this.f4842d--;
            this.f4843e++;
            return;
        }
        e eVarB = eVar3.f4863i > eVar4.f4863i ? eVar3.b() : eVar4.a();
        h(eVarB, false);
        e eVar6 = eVar.f4856b;
        if (eVar6 != null) {
            i2 = eVar6.f4863i;
            eVarB.f4856b = eVar6;
            eVar6.f4855a = eVarB;
            eVar.f4856b = null;
        } else {
            i2 = 0;
        }
        e eVar7 = eVar.f4857c;
        if (eVar7 != null) {
            i3 = eVar7.f4863i;
            eVarB.f4857c = eVar7;
            eVar7.f4855a = eVarB;
            eVar.f4857c = null;
        }
        eVarB.f4863i = Math.max(i2, i3) + 1;
        j(eVar, eVarB);
    }

    e i(Object obj) {
        e eVarF = f(obj);
        if (eVarF != null) {
            h(eVarF, true);
        }
        return eVarF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f4846h;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f4846h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f4840b) {
            throw new NullPointerException("value == null");
        }
        e eVarD = d(obj, true);
        Object obj3 = eVarD.f4862h;
        eVarD.f4862h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarI = i(obj);
        if (eVarI != null) {
            return eVarI.f4862h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f4842d;
    }

    public C0220h(boolean z2) {
        this(f4838i, z2);
    }

    public C0220h(Comparator comparator, boolean z2) {
        this.f4842d = 0;
        this.f4843e = 0;
        this.f4839a = comparator == null ? f4838i : comparator;
        this.f4840b = z2;
        this.f4844f = new e(z2);
    }

    /* renamed from: g0.h$e */
    static final class e implements Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        e f4855a;

        /* renamed from: b, reason: collision with root package name */
        e f4856b;

        /* renamed from: c, reason: collision with root package name */
        e f4857c;

        /* renamed from: d, reason: collision with root package name */
        e f4858d;

        /* renamed from: e, reason: collision with root package name */
        e f4859e;

        /* renamed from: f, reason: collision with root package name */
        final Object f4860f;

        /* renamed from: g, reason: collision with root package name */
        final boolean f4861g;

        /* renamed from: h, reason: collision with root package name */
        Object f4862h;

        /* renamed from: i, reason: collision with root package name */
        int f4863i;

        e(boolean z2) {
            this.f4860f = null;
            this.f4861g = z2;
            this.f4859e = this;
            this.f4858d = this;
        }

        public e a() {
            e eVar = this.f4856b;
            while (true) {
                e eVar2 = eVar;
                e eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f4856b;
            }
        }

        public e b() {
            e eVar = this.f4857c;
            while (true) {
                e eVar2 = eVar;
                e eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f4857c;
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f4860f;
            if (obj2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!obj2.equals(entry.getKey())) {
                return false;
            }
            Object obj3 = this.f4862h;
            if (obj3 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!obj3.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f4860f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f4862h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f4860f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f4862h;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f4861g) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f4862h;
            this.f4862h = obj;
            return obj2;
        }

        public String toString() {
            return this.f4860f + "=" + this.f4862h;
        }

        e(boolean z2, e eVar, Object obj, e eVar2, e eVar3) {
            this.f4855a = eVar;
            this.f4860f = obj;
            this.f4861g = z2;
            this.f4863i = 1;
            this.f4858d = eVar2;
            this.f4859e = eVar3;
            eVar3.f4858d = this;
            eVar2.f4859e = this;
        }
    }
}
