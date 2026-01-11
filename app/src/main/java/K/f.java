package k;

import java.util.Arrays;
import l.AbstractC0258a;
import u0.AbstractC0657e;

/* loaded from: classes.dex */
public class f implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f5094a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f5095b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f5096c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f5097d;

    public f() {
        this(0, 1, null);
    }

    public void a() {
        int i2 = this.f5097d;
        Object[] objArr = this.f5096c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f5097d = 0;
        this.f5094a = false;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        B0.i.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        f fVar = (f) objClone;
        fVar.f5095b = (long[]) this.f5095b.clone();
        fVar.f5096c = (Object[]) this.f5096c.clone();
        return fVar;
    }

    public Object c(long j2) {
        int iB = AbstractC0258a.b(this.f5095b, this.f5097d, j2);
        if (iB < 0 || this.f5096c[iB] == g.f5098a) {
            return null;
        }
        return this.f5096c[iB];
    }

    public long d(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f5097d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
        }
        if (this.f5094a) {
            long[] jArr = this.f5095b;
            Object[] objArr = this.f5096c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != g.f5098a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f5094a = false;
            this.f5097d = i4;
        }
        return this.f5095b[i2];
    }

    public void e(long j2, Object obj) {
        int iB = AbstractC0258a.b(this.f5095b, this.f5097d, j2);
        if (iB >= 0) {
            this.f5096c[iB] = obj;
            return;
        }
        int i2 = ~iB;
        if (i2 < this.f5097d && this.f5096c[i2] == g.f5098a) {
            this.f5095b[i2] = j2;
            this.f5096c[i2] = obj;
            return;
        }
        if (this.f5094a) {
            int i3 = this.f5097d;
            long[] jArr = this.f5095b;
            if (i3 >= jArr.length) {
                Object[] objArr = this.f5096c;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj2 = objArr[i5];
                    if (obj2 != g.f5098a) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr[i4] = obj2;
                            objArr[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f5094a = false;
                this.f5097d = i4;
                i2 = ~AbstractC0258a.b(this.f5095b, i4, j2);
            }
        }
        int i6 = this.f5097d;
        if (i6 >= this.f5095b.length) {
            int iF = AbstractC0258a.f(i6 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f5095b, iF);
            B0.i.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f5095b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f5096c, iF);
            B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f5096c = objArrCopyOf;
        }
        int i7 = this.f5097d;
        if (i7 - i2 != 0) {
            long[] jArr2 = this.f5095b;
            int i8 = i2 + 1;
            AbstractC0657e.e(jArr2, jArr2, i8, i2, i7);
            Object[] objArr2 = this.f5096c;
            AbstractC0657e.f(objArr2, objArr2, i8, i2, this.f5097d);
        }
        this.f5095b[i2] = j2;
        this.f5096c[i2] = obj;
        this.f5097d++;
    }

    public void f(long j2) {
        int iB = AbstractC0258a.b(this.f5095b, this.f5097d, j2);
        if (iB < 0 || this.f5096c[iB] == g.f5098a) {
            return;
        }
        this.f5096c[iB] = g.f5098a;
        this.f5094a = true;
    }

    public int g() {
        if (this.f5094a) {
            int i2 = this.f5097d;
            long[] jArr = this.f5095b;
            Object[] objArr = this.f5096c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != g.f5098a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f5094a = false;
            this.f5097d = i3;
        }
        return this.f5097d;
    }

    public Object h(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f5097d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
        }
        if (this.f5094a) {
            long[] jArr = this.f5095b;
            Object[] objArr = this.f5096c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != g.f5098a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f5094a = false;
            this.f5097d = i4;
        }
        return this.f5096c[i2];
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5097d * 28);
        sb.append('{');
        int i2 = this.f5097d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(d(i3));
            sb.append('=');
            Object objH = h(i3);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        B0.i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public f(int i2) {
        if (i2 == 0) {
            this.f5095b = AbstractC0258a.f5129b;
            this.f5096c = AbstractC0258a.f5130c;
        } else {
            int iF = AbstractC0258a.f(i2);
            this.f5095b = new long[iF];
            this.f5096c = new Object[iF];
        }
    }

    public /* synthetic */ f(int i2, int i3, B0.e eVar) {
        this((i3 & 1) != 0 ? 10 : i2);
    }
}
