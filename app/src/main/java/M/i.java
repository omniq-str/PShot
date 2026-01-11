package m;

import java.util.Arrays;

/* loaded from: classes.dex */
public class i {

    /* renamed from: k, reason: collision with root package name */
    private static int f5174k = 1;

    /* renamed from: a, reason: collision with root package name */
    private String f5175a;

    /* renamed from: e, reason: collision with root package name */
    public float f5179e;

    /* renamed from: g, reason: collision with root package name */
    a f5181g;

    /* renamed from: b, reason: collision with root package name */
    public int f5176b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f5177c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f5178d = 0;

    /* renamed from: f, reason: collision with root package name */
    float[] f5180f = new float[7];

    /* renamed from: h, reason: collision with root package name */
    b[] f5182h = new b[8];

    /* renamed from: i, reason: collision with root package name */
    int f5183i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f5184j = 0;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f5181g = aVar;
    }

    static void b() {
        f5174k++;
    }

    public final void a(b bVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.f5183i;
            if (i2 >= i3) {
                b[] bVarArr = this.f5182h;
                if (i3 >= bVarArr.length) {
                    this.f5182h = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f5182h;
                int i4 = this.f5183i;
                bVarArr2[i4] = bVar;
                this.f5183i = i4 + 1;
                return;
            }
            if (this.f5182h[i2] == bVar) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void c(b bVar) {
        int i2 = this.f5183i;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f5182h[i3] == bVar) {
                for (int i4 = 0; i4 < (i2 - i3) - 1; i4++) {
                    b[] bVarArr = this.f5182h;
                    int i5 = i3 + i4;
                    bVarArr[i5] = bVarArr[i5 + 1];
                }
                this.f5183i--;
                return;
            }
        }
    }

    public void d() {
        this.f5175a = null;
        this.f5181g = a.UNKNOWN;
        this.f5178d = 0;
        this.f5176b = -1;
        this.f5177c = -1;
        this.f5179e = 0.0f;
        this.f5183i = 0;
        this.f5184j = 0;
    }

    public void e(a aVar, String str) {
        this.f5181g = aVar;
    }

    public final void f(b bVar) {
        int i2 = this.f5183i;
        for (int i3 = 0; i3 < i2; i3++) {
            b bVar2 = this.f5182h[i3];
            bVar2.f5149d.n(bVar2, bVar, false);
        }
        this.f5183i = 0;
    }

    public String toString() {
        return "" + this.f5175a;
    }
}
