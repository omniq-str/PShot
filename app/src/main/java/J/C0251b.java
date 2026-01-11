package j;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: j.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0251b implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    c f5057a;

    /* renamed from: b, reason: collision with root package name */
    private c f5058b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakHashMap f5059c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    private int f5060d = 0;

    /* renamed from: j.b$a */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.C0251b.e
        c b(c cVar) {
            return cVar.f5064d;
        }

        @Override // j.C0251b.e
        c c(c cVar) {
            return cVar.f5063c;
        }
    }

    /* renamed from: j.b$b, reason: collision with other inner class name */
    private static class C0054b extends e {
        C0054b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.C0251b.e
        c b(c cVar) {
            return cVar.f5063c;
        }

        @Override // j.C0251b.e
        c c(c cVar) {
            return cVar.f5064d;
        }
    }

    /* renamed from: j.b$c */
    static class c implements Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        final Object f5061a;

        /* renamed from: b, reason: collision with root package name */
        final Object f5062b;

        /* renamed from: c, reason: collision with root package name */
        c f5063c;

        /* renamed from: d, reason: collision with root package name */
        c f5064d;

        c(Object obj, Object obj2) {
            this.f5061a = obj;
            this.f5062b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f5061a.equals(cVar.f5061a) && this.f5062b.equals(cVar.f5062b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f5061a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f5062b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f5062b.hashCode() ^ this.f5061a.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f5061a + "=" + this.f5062b;
        }
    }

    /* renamed from: j.b$d */
    public class d extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private c f5065a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f5066b = true;

        d() {
        }

        @Override // j.C0251b.f
        void a(c cVar) {
            c cVar2 = this.f5065a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f5064d;
                this.f5065a = cVar3;
                this.f5066b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f5066b) {
                this.f5066b = false;
                this.f5065a = C0251b.this.f5057a;
            } else {
                c cVar = this.f5065a;
                this.f5065a = cVar != null ? cVar.f5063c : null;
            }
            return this.f5065a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f5066b) {
                return C0251b.this.f5057a != null;
            }
            c cVar = this.f5065a;
            return (cVar == null || cVar.f5063c == null) ? false : true;
        }
    }

    /* renamed from: j.b$e */
    private static abstract class e extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        c f5068a;

        /* renamed from: b, reason: collision with root package name */
        c f5069b;

        e(c cVar, c cVar2) {
            this.f5068a = cVar2;
            this.f5069b = cVar;
        }

        private c e() {
            c cVar = this.f5069b;
            c cVar2 = this.f5068a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // j.C0251b.f
        public void a(c cVar) {
            if (this.f5068a == cVar && cVar == this.f5069b) {
                this.f5069b = null;
                this.f5068a = null;
            }
            c cVar2 = this.f5068a;
            if (cVar2 == cVar) {
                this.f5068a = b(cVar2);
            }
            if (this.f5069b == cVar) {
                this.f5069b = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f5069b;
            this.f5069b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f5069b != null;
        }
    }

    /* renamed from: j.b$f */
    public static abstract class f {
        abstract void a(c cVar);
    }

    public Iterator a() {
        C0054b c0054b = new C0054b(this.f5058b, this.f5057a);
        this.f5059c.put(c0054b, Boolean.FALSE);
        return c0054b;
    }

    public Map.Entry b() {
        return this.f5057a;
    }

    protected c c(Object obj) {
        c cVar = this.f5057a;
        while (cVar != null && !cVar.f5061a.equals(obj)) {
            cVar = cVar.f5063c;
        }
        return cVar;
    }

    public d d() {
        d dVar = new d();
        this.f5059c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry e() {
        return this.f5058b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0251b)) {
            return false;
        }
        C0251b c0251b = (C0251b) obj;
        if (size() != c0251b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c0251b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    c f(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f5060d++;
        c cVar2 = this.f5058b;
        if (cVar2 == null) {
            this.f5057a = cVar;
            this.f5058b = cVar;
            return cVar;
        }
        cVar2.f5063c = cVar;
        cVar.f5064d = cVar2;
        this.f5058b = cVar;
        return cVar;
    }

    public Object g(Object obj, Object obj2) {
        c cVarC = c(obj);
        if (cVarC != null) {
            return cVarC.f5062b;
        }
        f(obj, obj2);
        return null;
    }

    public Object h(Object obj) {
        c cVarC = c(obj);
        if (cVarC == null) {
            return null;
        }
        this.f5060d--;
        if (!this.f5059c.isEmpty()) {
            Iterator it = this.f5059c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarC);
            }
        }
        c cVar = cVarC.f5064d;
        if (cVar != null) {
            cVar.f5063c = cVarC.f5063c;
        } else {
            this.f5057a = cVarC.f5063c;
        }
        c cVar2 = cVarC.f5063c;
        if (cVar2 != null) {
            cVar2.f5064d = cVar;
        } else {
            this.f5058b = cVar;
        }
        cVarC.f5063c = null;
        cVarC.f5064d = null;
        return cVarC.f5062b;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f5057a, this.f5058b);
        this.f5059c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f5060d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
