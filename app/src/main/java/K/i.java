package k;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import l.AbstractC0258a;
import u0.AbstractC0657e;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private int[] f5108a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f5109b;

    /* renamed from: c, reason: collision with root package name */
    private int f5110c;

    public i() {
        this(0, 1, null);
    }

    private final int c(Object obj, int i2) {
        int i3 = this.f5110c;
        if (i3 == 0) {
            return -1;
        }
        int iA = AbstractC0258a.a(this.f5108a, i3, i2);
        if (iA < 0 || B0.i.a(obj, this.f5109b[iA << 1])) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f5108a[i4] == i2) {
            if (B0.i.a(obj, this.f5109b[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f5108a[i5] == i2; i5--) {
            if (B0.i.a(obj, this.f5109b[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    private final int e() {
        int i2 = this.f5110c;
        if (i2 == 0) {
            return -1;
        }
        int iA = AbstractC0258a.a(this.f5108a, i2, 0);
        if (iA < 0 || this.f5109b[iA << 1] == null) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f5108a[i3] == 0) {
            if (this.f5109b[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f5108a[i4] == 0; i4--) {
            if (this.f5109b[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int a(Object obj) {
        int i2 = this.f5110c * 2;
        Object[] objArr = this.f5109b;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (B0.i.a(obj, objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public void b(int i2) {
        int i3 = this.f5110c;
        int[] iArr = this.f5108a;
        if (iArr.length < i2) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            B0.i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f5108a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f5109b, i2 * 2);
            B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f5109b = objArrCopyOf;
        }
        if (this.f5110c != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f5110c > 0) {
            this.f5108a = AbstractC0258a.f5128a;
            this.f5109b = AbstractC0258a.f5130c;
            this.f5110c = 0;
        }
        if (this.f5110c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public int d(Object obj) {
        return obj == null ? e() : c(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof i) {
                if (size() != ((i) obj).size()) {
                    return false;
                }
                i iVar = (i) obj;
                int i2 = this.f5110c;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object objF = f(i3);
                    Object objI = i(i3);
                    Object obj2 = iVar.get(objF);
                    if (objI == null) {
                        if (obj2 != null || !iVar.containsKey(objF)) {
                            return false;
                        }
                    } else if (!B0.i.a(objI, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.f5110c;
            for (int i5 = 0; i5 < i4; i5++) {
                Object objF2 = f(i5);
                Object objI2 = i(i5);
                Object obj3 = ((Map) obj).get(objF2);
                if (objI2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!B0.i.a(objI2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object f(int i2) {
        if (i2 >= 0 && i2 < this.f5110c) {
            return this.f5109b[i2 << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
    }

    public Object g(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f5110c)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
        }
        Object[] objArr = this.f5109b;
        int i4 = i2 << 1;
        Object obj = objArr[i4 + 1];
        if (i3 <= 1) {
            clear();
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f5108a;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i2 < i5) {
                    int i6 = i2 + 1;
                    AbstractC0657e.d(iArr, iArr, i2, i6, i3);
                    Object[] objArr2 = this.f5109b;
                    AbstractC0657e.f(objArr2, objArr2, i4, i6 << 1, i3 << 1);
                }
                Object[] objArr3 = this.f5109b;
                int i7 = i5 << 1;
                objArr3[i7] = null;
                objArr3[i7 + 1] = null;
            } else {
                int i8 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
                B0.i.d(iArrCopyOf, "copyOf(this, newSize)");
                this.f5108a = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f5109b, i8 << 1);
                B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
                this.f5109b = objArrCopyOf;
                if (i3 != this.f5110c) {
                    throw new ConcurrentModificationException();
                }
                if (i2 > 0) {
                    AbstractC0657e.d(iArr, this.f5108a, 0, 0, i2);
                    AbstractC0657e.f(objArr, this.f5109b, 0, 0, i4);
                }
                if (i2 < i5) {
                    int i9 = i2 + 1;
                    AbstractC0657e.d(iArr, this.f5108a, i2, i9, i3);
                    AbstractC0657e.f(objArr, this.f5109b, i4, i9 << 1, i3 << 1);
                }
            }
            if (i3 != this.f5110c) {
                throw new ConcurrentModificationException();
            }
            this.f5110c = i5;
        }
        return obj;
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f5109b[(iD << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f5109b[(iD << 1) + 1] : obj2;
    }

    public Object h(int i2, Object obj) {
        if (i2 < 0 || i2 >= this.f5110c) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
        }
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f5109b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public int hashCode() {
        int[] iArr = this.f5108a;
        Object[] objArr = this.f5109b;
        int i2 = this.f5110c;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public Object i(int i2) {
        if (i2 >= 0 && i2 < this.f5110c) {
            return this.f5109b[(i2 << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i2).toString());
    }

    public boolean isEmpty() {
        return this.f5110c <= 0;
    }

    public Object put(Object obj, Object obj2) {
        int i2 = this.f5110c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(obj, iHashCode) : e();
        if (iC >= 0) {
            int i3 = (iC << 1) + 1;
            Object[] objArr = this.f5109b;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~iC;
        int[] iArr = this.f5108a;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
            B0.i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f5108a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f5109b, i5 << 1);
            B0.i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f5109b = objArrCopyOf;
            if (i2 != this.f5110c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i4 < i2) {
            int[] iArr2 = this.f5108a;
            int i6 = i4 + 1;
            AbstractC0657e.d(iArr2, iArr2, i6, i4, i2);
            Object[] objArr2 = this.f5109b;
            AbstractC0657e.f(objArr2, objArr2, i6 << 1, i4 << 1, this.f5110c << 1);
        }
        int i7 = this.f5110c;
        if (i2 == i7) {
            int[] iArr3 = this.f5108a;
            if (i4 < iArr3.length) {
                iArr3[i4] = iHashCode;
                Object[] objArr3 = this.f5109b;
                int i8 = i4 << 1;
                objArr3[i8] = obj;
                objArr3[i8 + 1] = obj2;
                this.f5110c = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return g(iD);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD, obj2);
        }
        return null;
    }

    public int size() {
        return this.f5110c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5110c * 28);
        sb.append('{');
        int i2 = this.f5110c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objF = f(i3);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objI = i(i3);
            if (objI != sb) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        B0.i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public i(int i2) {
        this.f5108a = i2 == 0 ? AbstractC0258a.f5128a : new int[i2];
        this.f5109b = i2 == 0 ? AbstractC0258a.f5130c : new Object[i2 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !B0.i.a(obj2, i(iD))) {
            return false;
        }
        g(iD);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !B0.i.a(obj2, i(iD))) {
            return false;
        }
        h(iD, obj3);
        return true;
    }

    public /* synthetic */ i(int i2, int i3, B0.e eVar) {
        this((i3 & 1) != 0 ? 0 : i2);
    }
}
