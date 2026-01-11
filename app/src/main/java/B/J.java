package B;

import android.view.MotionEvent;

/* loaded from: classes.dex */
class J {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f10a = new float[20];

    /* renamed from: b, reason: collision with root package name */
    private final long[] f11b = new long[20];

    /* renamed from: c, reason: collision with root package name */
    private float f12c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    private int f13d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f14e = 0;

    J() {
    }

    private void b() {
        this.f13d = 0;
        this.f12c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j2;
        int i2 = this.f13d;
        if (i2 < 2) {
            return 0.0f;
        }
        int i3 = this.f14e;
        int i4 = ((i3 + 20) - (i2 - 1)) % 20;
        long j3 = this.f11b[i3];
        while (true) {
            jArr = this.f11b;
            j2 = jArr[i4];
            if (j3 - j2 <= 100) {
                break;
            }
            this.f13d--;
            i4 = (i4 + 1) % 20;
        }
        int i5 = this.f13d;
        if (i5 < 2) {
            return 0.0f;
        }
        if (i5 == 2) {
            int i6 = (i4 + 1) % 20;
            if (j2 == jArr[i6]) {
                return 0.0f;
            }
            return this.f10a[i6] / (r2 - j2);
        }
        float fAbs = 0.0f;
        int i7 = 0;
        for (int i8 = 0; i8 < this.f13d - 1; i8++) {
            int i9 = i8 + i4;
            long[] jArr2 = this.f11b;
            long j4 = jArr2[i9 % 20];
            int i10 = (i9 + 1) % 20;
            if (jArr2[i10] != j4) {
                i7++;
                float f2 = f(fAbs);
                float f3 = this.f10a[i10] / (this.f11b[i10] - j4);
                fAbs += (f3 - f2) * Math.abs(f3);
                if (i7 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f2) {
        return (f2 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f2) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f13d != 0 && eventTime - this.f11b[this.f14e] > 40) {
            b();
        }
        int i2 = (this.f14e + 1) % 20;
        this.f14e = i2;
        int i3 = this.f13d;
        if (i3 != 20) {
            this.f13d = i3 + 1;
        }
        this.f10a[i2] = motionEvent.getAxisValue(26);
        this.f11b[this.f14e] = eventTime;
    }

    void c(int i2, float f2) {
        float fE = e() * i2;
        this.f12c = fE;
        if (fE < (-Math.abs(f2))) {
            this.f12c = -Math.abs(f2);
        } else if (this.f12c > Math.abs(f2)) {
            this.f12c = Math.abs(f2);
        }
    }

    float d(int i2) {
        if (i2 != 26) {
            return 0.0f;
        }
        return this.f12c;
    }
}
