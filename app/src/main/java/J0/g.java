package J0;

import java.text.NumberFormat;

/* loaded from: classes.dex */
public class g extends Number {

    /* renamed from: a, reason: collision with root package name */
    public final long f417a;

    /* renamed from: b, reason: collision with root package name */
    public final long f418b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f419c;

    public g(int i2, int i3, boolean z2) {
        this.f419c = z2;
        if (z2) {
            this.f417a = i2 & 4294967295L;
            this.f418b = i3 & 4294967295L;
        } else {
            this.f417a = i2;
            this.f418b = i3;
        }
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f417a / this.f418b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) (this.f417a / this.f418b);
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f417a / this.f418b;
    }

    public String toString() {
        if (this.f418b == 0) {
            return "Invalid rational (" + this.f417a + "/" + this.f418b + ")";
        }
        NumberFormat numberFormat = NumberFormat.getInstance();
        long j2 = this.f417a;
        long j3 = this.f418b;
        if (j2 % j3 == 0) {
            return numberFormat.format(j2 / j3);
        }
        return this.f417a + "/" + this.f418b + " (" + numberFormat.format(this.f417a / this.f418b) + ")";
    }
}
