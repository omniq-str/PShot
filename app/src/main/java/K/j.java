package k;

import java.util.Arrays;
import l.AbstractC0258a;
import u0.AbstractC0657e;

/* loaded from: classes.dex */
public class j implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f5111a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f5112b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f5113c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f5114d;

    public j() {
        this(0, 1, null);
    }

    public void a(int i2, Object obj) {
        int i3 = this.f5114d;
        if (i3 != 0 && i2 <= this.f5112b[i3 - 1]) {
            f(i2, obj);
            return;
        }
        if (this.f5111a && i3 >= this.f5112b.length) {
            k.d(this);
        }
        int i4 = this.f5114d;
        if (i4 >= this.f5112b.length) {
            int iE = AbstractC0258a.e(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f5112b, iE);
            B0.i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f5112b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f5113c, iE);
            B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f5113c = objArrCopyOf;
        }
        this.f5112b[i4] = i2;
        this.f5113c[i4] = obj;
        this.f5114d = i4 + 1;
    }

    public void b() {
        int i2 = this.f5114d;
        Object[] objArr = this.f5113c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f5114d = 0;
        this.f5111a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public j clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        B0.i.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        j jVar = (j) objClone;
        jVar.f5112b = (int[]) this.f5112b.clone();
        jVar.f5113c = (Object[]) this.f5113c.clone();
        return jVar;
    }

    public Object d(int i2) {
        return k.c(this, i2);
    }

    public int e(int i2) {
        if (this.f5111a) {
            k.d(this);
        }
        return this.f5112b[i2];
    }

    public void f(int i2, Object obj) {
        int iA = AbstractC0258a.a(this.f5112b, this.f5114d, i2);
        if (iA >= 0) {
            this.f5113c[iA] = obj;
            return;
        }
        int i3 = ~iA;
        if (i3 < this.f5114d && this.f5113c[i3] == k.f5115a) {
            this.f5112b[i3] = i2;
            this.f5113c[i3] = obj;
            return;
        }
        if (this.f5111a && this.f5114d >= this.f5112b.length) {
            k.d(this);
            i3 = ~AbstractC0258a.a(this.f5112b, this.f5114d, i2);
        }
        int i4 = this.f5114d;
        if (i4 >= this.f5112b.length) {
            int iE = AbstractC0258a.e(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f5112b, iE);
            B0.i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f5112b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f5113c, iE);
            B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f5113c = objArrCopyOf;
        }
        int i5 = this.f5114d;
        if (i5 - i3 != 0) {
            int[] iArr = this.f5112b;
            int i6 = i3 + 1;
            AbstractC0657e.d(iArr, iArr, i6, i3, i5);
            Object[] objArr = this.f5113c;
            AbstractC0657e.f(objArr, objArr, i6, i3, this.f5114d);
        }
        this.f5112b[i3] = i2;
        this.f5113c[i3] = obj;
        this.f5114d++;
    }

    public int g() {
        if (this.f5111a) {
            k.d(this);
        }
        return this.f5114d;
    }

    public Object h(int i2) {
        if (this.f5111a) {
            k.d(this);
        }
        return this.f5113c[i2];
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5114d * 28);
        sb.append('{');
        int i2 = this.f5114d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(e(i3));
            sb.append('=');
            Object objH = h(i3);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        B0.i.d(string, "buffer.toString()");
        return string;
    }

    public j(int i2) {
        if (i2 == 0) {
            this.f5112b = AbstractC0258a.f5128a;
            this.f5113c = AbstractC0258a.f5130c;
        } else {
            int iE = AbstractC0258a.e(i2);
            this.f5112b = new int[iE];
            this.f5113c = new Object[iE];
        }
    }

    public /* synthetic */ j(int i2, int i3, B0.e eVar) {
        this((i3 & 1) != 0 ? 10 : i2);
    }
}
