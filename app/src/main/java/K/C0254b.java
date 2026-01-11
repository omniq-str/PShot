package k;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import l.AbstractC0258a;
import u0.AbstractC0657e;

/* renamed from: k.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254b implements Collection, Set {

    /* renamed from: a, reason: collision with root package name */
    private int[] f5087a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f5088b;

    /* renamed from: c, reason: collision with root package name */
    private int f5089c;

    /* renamed from: k.b$a */
    private final class a extends e {
        public a() {
            super(C0254b.this.e());
        }

        @Override // k.e
        protected Object a(int i2) {
            return C0254b.this.j(i2);
        }

        @Override // k.e
        protected void b(int i2) {
            C0254b.this.f(i2);
        }
    }

    public C0254b() {
        this(0, 1, null);
    }

    public final void a(int i2) {
        int iE = e();
        if (c().length < i2) {
            int[] iArrC = c();
            Object[] objArrB = b();
            d.a(this, i2);
            if (e() > 0) {
                AbstractC0657e.g(iArrC, c(), 0, 0, e(), 6, null);
                AbstractC0657e.h(objArrB, b(), 0, 0, e(), 6, null);
            }
        }
        if (e() != iE) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i2;
        int iC;
        int iE = e();
        if (obj == null) {
            iC = d.d(this);
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iC = d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i3 = ~iC;
        if (iE >= c().length) {
            int i4 = 8;
            if (iE >= 8) {
                i4 = (iE >> 1) + iE;
            } else if (iE < 4) {
                i4 = 4;
            }
            int[] iArrC = c();
            Object[] objArrB = b();
            d.a(this, i4);
            if (iE != e()) {
                throw new ConcurrentModificationException();
            }
            if (!(c().length == 0)) {
                AbstractC0657e.g(iArrC, c(), 0, 0, iArrC.length, 6, null);
                AbstractC0657e.h(objArrB, b(), 0, 0, objArrB.length, 6, null);
            }
        }
        if (i3 < iE) {
            int i5 = i3 + 1;
            AbstractC0657e.d(c(), c(), i5, i3, iE);
            AbstractC0657e.f(b(), b(), i5, i3, iE);
        }
        if (iE != e() || i3 >= c().length) {
            throw new ConcurrentModificationException();
        }
        c()[i3] = i2;
        b()[i3] = obj;
        i(e() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        B0.i.e(collection, "elements");
        a(e() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object[] b() {
        return this.f5088b;
    }

    public final int[] c() {
        return this.f5087a;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (e() != 0) {
            h(AbstractC0258a.f5128a);
            g(AbstractC0258a.f5130c);
            i(0);
        }
        if (e() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        B0.i.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int d() {
        return this.f5089c;
    }

    public final int e() {
        return this.f5089c;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && size() == ((Set) obj).size()) {
            try {
                int iE = e();
                for (int i2 = 0; i2 < iE; i2++) {
                    if (((Set) obj).contains(j(i2))) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final Object f(int i2) {
        int iE = e();
        Object obj = b()[i2];
        if (iE <= 1) {
            clear();
        } else {
            int i3 = iE - 1;
            if (c().length <= 8 || e() >= c().length / 3) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    AbstractC0657e.d(c(), c(), i2, i4, iE);
                    AbstractC0657e.f(b(), b(), i2, i4, iE);
                }
                b()[i3] = null;
            } else {
                int iE2 = e() > 8 ? e() + (e() >> 1) : 8;
                int[] iArrC = c();
                Object[] objArrB = b();
                d.a(this, iE2);
                if (i2 > 0) {
                    AbstractC0657e.g(iArrC, c(), 0, 0, i2, 6, null);
                    AbstractC0657e.h(objArrB, b(), 0, 0, i2, 6, null);
                }
                if (i2 < i3) {
                    int i5 = i2 + 1;
                    AbstractC0657e.d(iArrC, c(), i2, i5, iE);
                    AbstractC0657e.f(objArrB, b(), i2, i5, iE);
                }
            }
            if (iE != e()) {
                throw new ConcurrentModificationException();
            }
            i(i3);
        }
        return obj;
    }

    public final void g(Object[] objArr) {
        B0.i.e(objArr, "<set-?>");
        this.f5088b = objArr;
    }

    public final void h(int[] iArr) {
        B0.i.e(iArr, "<set-?>");
        this.f5087a = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrC = c();
        int iE = e();
        int i2 = 0;
        for (int i3 = 0; i3 < iE; i3++) {
            i2 += iArrC[i3];
        }
        return i2;
    }

    public final void i(int i2) {
        this.f5089c = i2;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return e() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final Object j(int i2) {
        return b()[i2];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        f(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        B0.i.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        B0.i.e(collection, "elements");
        boolean z2 = false;
        for (int iE = e() - 1; -1 < iE; iE--) {
            if (!u0.k.l(collection, b()[iE])) {
                f(iE);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return d();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC0657e.i(this.f5088b, 0, this.f5089c);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(e() * 14);
        sb.append('{');
        int iE = e();
        for (int i2 = 0; i2 < iE; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objJ = j(i2);
            if (objJ != this) {
                sb.append(objJ);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        B0.i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C0254b(int i2) {
        this.f5087a = AbstractC0258a.f5128a;
        this.f5088b = AbstractC0258a.f5130c;
        if (i2 > 0) {
            d.a(this, i2);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        B0.i.e(objArr, "array");
        Object[] objArrA = AbstractC0255c.a(objArr, this.f5089c);
        AbstractC0657e.f(this.f5088b, objArrA, 0, 0, this.f5089c);
        B0.i.d(objArrA, "result");
        return objArrA;
    }

    public /* synthetic */ C0254b(int i2, int i3, B0.e eVar) {
        this((i3 & 1) != 0 ? 0 : i2);
    }
}
