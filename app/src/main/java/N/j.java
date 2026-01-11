package n;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class j extends C0270f {

    /* renamed from: v0, reason: collision with root package name */
    protected C0270f[] f5400v0 = new C0270f[4];

    /* renamed from: w0, reason: collision with root package name */
    protected int f5401w0 = 0;

    public void I0(C0270f c0270f) {
        int i2 = this.f5401w0 + 1;
        C0270f[] c0270fArr = this.f5400v0;
        if (i2 > c0270fArr.length) {
            this.f5400v0 = (C0270f[]) Arrays.copyOf(c0270fArr, c0270fArr.length * 2);
        }
        C0270f[] c0270fArr2 = this.f5400v0;
        int i3 = this.f5401w0;
        c0270fArr2[i3] = c0270f;
        this.f5401w0 = i3 + 1;
    }

    public void J0() {
        this.f5401w0 = 0;
    }
}
