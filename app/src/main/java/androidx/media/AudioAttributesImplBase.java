package androidx.media;

import java.util.Arrays;

/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    int f3316a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f3317b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f3318c = 0;

    /* renamed from: d, reason: collision with root package name */
    int f3319d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f3317b;
    }

    public int b() {
        int i2 = this.f3318c;
        int iC = c();
        if (iC == 6) {
            i2 |= 4;
        } else if (iC == 7) {
            i2 |= 1;
        }
        return i2 & 273;
    }

    public int c() {
        int i2 = this.f3319d;
        return i2 != -1 ? i2 : AudioAttributesCompat.a(false, this.f3318c, this.f3316a);
    }

    public int d() {
        return this.f3316a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f3317b == audioAttributesImplBase.a() && this.f3318c == audioAttributesImplBase.b() && this.f3316a == audioAttributesImplBase.d() && this.f3319d == audioAttributesImplBase.f3319d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3317b), Integer.valueOf(this.f3318c), Integer.valueOf(this.f3316a), Integer.valueOf(this.f3319d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f3319d != -1) {
            sb.append(" stream=");
            sb.append(this.f3319d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f3316a));
        sb.append(" content=");
        sb.append(this.f3317b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f3318c).toUpperCase());
        return sb.toString();
    }
}
