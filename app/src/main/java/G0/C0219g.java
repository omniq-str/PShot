package g0;

import java.math.BigDecimal;

/* renamed from: g0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0219g extends Number {

    /* renamed from: a, reason: collision with root package name */
    private final String f4837a;

    public C0219g(String str) {
        this.f4837a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f4837a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0219g)) {
            return false;
        }
        String str = this.f4837a;
        String str2 = ((C0219g) obj).f4837a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f4837a);
    }

    public int hashCode() {
        return this.f4837a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f4837a);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f4837a).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(this.f4837a);
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f4837a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f4837a).longValue();
        }
    }

    public String toString() {
        return this.f4837a;
    }
}
