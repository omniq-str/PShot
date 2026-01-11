package m;

import java.util.Arrays;
import m.i;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0262a {

    /* renamed from: b, reason: collision with root package name */
    private final b f5136b;

    /* renamed from: c, reason: collision with root package name */
    private final c f5137c;

    /* renamed from: a, reason: collision with root package name */
    int f5135a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f5138d = 8;

    /* renamed from: e, reason: collision with root package name */
    private i f5139e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f5140f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f5141g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f5142h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f5143i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f5144j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f5145k = false;

    C0262a(b bVar, c cVar) {
        this.f5136b = bVar;
        this.f5137c = cVar;
    }

    private boolean k(i iVar, e eVar) {
        return iVar.f5184j <= 1;
    }

    final void a(i iVar, float f2, boolean z2) {
        if (f2 == 0.0f) {
            return;
        }
        int i2 = this.f5143i;
        if (i2 == -1) {
            this.f5143i = 0;
            this.f5142h[0] = f2;
            this.f5140f[0] = iVar.f5176b;
            this.f5141g[0] = -1;
            iVar.f5184j++;
            iVar.a(this.f5136b);
            this.f5135a++;
            if (this.f5145k) {
                return;
            }
            int i3 = this.f5144j + 1;
            this.f5144j = i3;
            int[] iArr = this.f5140f;
            if (i3 >= iArr.length) {
                this.f5145k = true;
                this.f5144j = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i2 != -1 && i5 < this.f5135a; i5++) {
            int i6 = this.f5140f[i2];
            int i7 = iVar.f5176b;
            if (i6 == i7) {
                float[] fArr = this.f5142h;
                float f3 = fArr[i2] + f2;
                fArr[i2] = f3;
                if (f3 == 0.0f) {
                    if (i2 == this.f5143i) {
                        this.f5143i = this.f5141g[i2];
                    } else {
                        int[] iArr2 = this.f5141g;
                        iArr2[i4] = iArr2[i2];
                    }
                    if (z2) {
                        iVar.c(this.f5136b);
                    }
                    if (this.f5145k) {
                        this.f5144j = i2;
                    }
                    iVar.f5184j--;
                    this.f5135a--;
                    return;
                }
                return;
            }
            if (i6 < i7) {
                i4 = i2;
            }
            i2 = this.f5141g[i2];
        }
        int length = this.f5144j;
        int i8 = length + 1;
        if (this.f5145k) {
            int[] iArr3 = this.f5140f;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i8;
        }
        int[] iArr4 = this.f5140f;
        if (length >= iArr4.length && this.f5135a < iArr4.length) {
            int i9 = 0;
            while (true) {
                int[] iArr5 = this.f5140f;
                if (i9 >= iArr5.length) {
                    break;
                }
                if (iArr5[i9] == -1) {
                    length = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr6 = this.f5140f;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i10 = this.f5138d * 2;
            this.f5138d = i10;
            this.f5145k = false;
            this.f5144j = length - 1;
            this.f5142h = Arrays.copyOf(this.f5142h, i10);
            this.f5140f = Arrays.copyOf(this.f5140f, this.f5138d);
            this.f5141g = Arrays.copyOf(this.f5141g, this.f5138d);
        }
        this.f5140f[length] = iVar.f5176b;
        this.f5142h[length] = f2;
        if (i4 != -1) {
            int[] iArr7 = this.f5141g;
            iArr7[length] = iArr7[i4];
            iArr7[i4] = length;
        } else {
            this.f5141g[length] = this.f5143i;
            this.f5143i = length;
        }
        iVar.f5184j++;
        iVar.a(this.f5136b);
        this.f5135a++;
        if (!this.f5145k) {
            this.f5144j++;
        }
        int i11 = this.f5144j;
        int[] iArr8 = this.f5140f;
        if (i11 >= iArr8.length) {
            this.f5145k = true;
            this.f5144j = iArr8.length - 1;
        }
    }

    i b(e eVar) {
        int i2 = this.f5143i;
        i iVar = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        boolean z2 = false;
        boolean z3 = false;
        i iVar2 = null;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            float[] fArr = this.f5142h;
            float f4 = fArr[i2];
            i iVar3 = this.f5137c.f5153c[this.f5140f[i2]];
            if (f4 < 0.0f) {
                if (f4 > -0.001f) {
                    fArr[i2] = 0.0f;
                    iVar3.c(this.f5136b);
                    f4 = 0.0f;
                }
            } else if (f4 < 0.001f) {
                fArr[i2] = 0.0f;
                iVar3.c(this.f5136b);
                f4 = 0.0f;
            }
            if (f4 != 0.0f) {
                if (iVar3.f5181g == i.a.UNRESTRICTED) {
                    if (iVar2 == null || f2 > f4) {
                        boolean zK = k(iVar3, eVar);
                        z2 = zK;
                        f2 = f4;
                        iVar2 = iVar3;
                    } else if (!z2 && k(iVar3, eVar)) {
                        f2 = f4;
                        iVar2 = iVar3;
                        z2 = true;
                    }
                } else if (iVar2 == null && f4 < 0.0f) {
                    if (iVar == null || f3 > f4) {
                        boolean zK2 = k(iVar3, eVar);
                        z3 = zK2;
                        f3 = f4;
                        iVar = iVar3;
                    } else if (!z3 && k(iVar3, eVar)) {
                        f3 = f4;
                        iVar = iVar3;
                        z3 = true;
                    }
                }
            }
            i2 = this.f5141g[i2];
        }
        return iVar2 != null ? iVar2 : iVar;
    }

    public final void c() {
        int i2 = this.f5143i;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            i iVar = this.f5137c.f5153c[this.f5140f[i2]];
            if (iVar != null) {
                iVar.c(this.f5136b);
            }
            i2 = this.f5141g[i2];
        }
        this.f5143i = -1;
        this.f5144j = -1;
        this.f5145k = false;
        this.f5135a = 0;
    }

    final boolean d(i iVar) {
        int i2 = this.f5143i;
        if (i2 == -1) {
            return false;
        }
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            if (this.f5140f[i2] == iVar.f5176b) {
                return true;
            }
            i2 = this.f5141g[i2];
        }
        return false;
    }

    void e(float f2) {
        int i2 = this.f5143i;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            float[] fArr = this.f5142h;
            fArr[i2] = fArr[i2] / f2;
            i2 = this.f5141g[i2];
        }
    }

    public final float f(i iVar) {
        int i2 = this.f5143i;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            if (this.f5140f[i2] == iVar.f5176b) {
                return this.f5142h[i2];
            }
            i2 = this.f5141g[i2];
        }
        return 0.0f;
    }

    i g(boolean[] zArr, i iVar) {
        i.a aVar;
        int i2 = this.f5143i;
        i iVar2 = null;
        float f2 = 0.0f;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            float f3 = this.f5142h[i2];
            if (f3 < 0.0f) {
                i iVar3 = this.f5137c.f5153c[this.f5140f[i2]];
                if ((zArr == null || !zArr[iVar3.f5176b]) && iVar3 != iVar && (((aVar = iVar3.f5181g) == i.a.SLACK || aVar == i.a.ERROR) && f3 < f2)) {
                    f2 = f3;
                    iVar2 = iVar3;
                }
            }
            i2 = this.f5141g[i2];
        }
        return iVar2;
    }

    final i h(int i2) {
        int i3 = this.f5143i;
        for (int i4 = 0; i3 != -1 && i4 < this.f5135a; i4++) {
            if (i4 == i2) {
                return this.f5137c.f5153c[this.f5140f[i3]];
            }
            i3 = this.f5141g[i3];
        }
        return null;
    }

    final float i(int i2) {
        int i3 = this.f5143i;
        for (int i4 = 0; i3 != -1 && i4 < this.f5135a; i4++) {
            if (i4 == i2) {
                return this.f5142h[i3];
            }
            i3 = this.f5141g[i3];
        }
        return 0.0f;
    }

    void j() {
        int i2 = this.f5143i;
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            float[] fArr = this.f5142h;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f5141g[i2];
        }
    }

    public final void l(i iVar, float f2) {
        if (f2 == 0.0f) {
            m(iVar, true);
            return;
        }
        int i2 = this.f5143i;
        if (i2 == -1) {
            this.f5143i = 0;
            this.f5142h[0] = f2;
            this.f5140f[0] = iVar.f5176b;
            this.f5141g[0] = -1;
            iVar.f5184j++;
            iVar.a(this.f5136b);
            this.f5135a++;
            if (this.f5145k) {
                return;
            }
            int i3 = this.f5144j + 1;
            this.f5144j = i3;
            int[] iArr = this.f5140f;
            if (i3 >= iArr.length) {
                this.f5145k = true;
                this.f5144j = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i2 != -1 && i5 < this.f5135a; i5++) {
            int i6 = this.f5140f[i2];
            int i7 = iVar.f5176b;
            if (i6 == i7) {
                this.f5142h[i2] = f2;
                return;
            }
            if (i6 < i7) {
                i4 = i2;
            }
            i2 = this.f5141g[i2];
        }
        int length = this.f5144j;
        int i8 = length + 1;
        if (this.f5145k) {
            int[] iArr2 = this.f5140f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i8;
        }
        int[] iArr3 = this.f5140f;
        if (length >= iArr3.length && this.f5135a < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f5140f;
                if (i9 >= iArr4.length) {
                    break;
                }
                if (iArr4[i9] == -1) {
                    length = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr5 = this.f5140f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i10 = this.f5138d * 2;
            this.f5138d = i10;
            this.f5145k = false;
            this.f5144j = length - 1;
            this.f5142h = Arrays.copyOf(this.f5142h, i10);
            this.f5140f = Arrays.copyOf(this.f5140f, this.f5138d);
            this.f5141g = Arrays.copyOf(this.f5141g, this.f5138d);
        }
        this.f5140f[length] = iVar.f5176b;
        this.f5142h[length] = f2;
        if (i4 != -1) {
            int[] iArr6 = this.f5141g;
            iArr6[length] = iArr6[i4];
            iArr6[i4] = length;
        } else {
            this.f5141g[length] = this.f5143i;
            this.f5143i = length;
        }
        iVar.f5184j++;
        iVar.a(this.f5136b);
        int i11 = this.f5135a + 1;
        this.f5135a = i11;
        if (!this.f5145k) {
            this.f5144j++;
        }
        int[] iArr7 = this.f5140f;
        if (i11 >= iArr7.length) {
            this.f5145k = true;
        }
        if (this.f5144j >= iArr7.length) {
            this.f5145k = true;
            this.f5144j = iArr7.length - 1;
        }
    }

    public final float m(i iVar, boolean z2) {
        if (this.f5139e == iVar) {
            this.f5139e = null;
        }
        int i2 = this.f5143i;
        if (i2 == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.f5135a) {
            if (this.f5140f[i2] == iVar.f5176b) {
                if (i2 == this.f5143i) {
                    this.f5143i = this.f5141g[i2];
                } else {
                    int[] iArr = this.f5141g;
                    iArr[i4] = iArr[i2];
                }
                if (z2) {
                    iVar.c(this.f5136b);
                }
                iVar.f5184j--;
                this.f5135a--;
                this.f5140f[i2] = -1;
                if (this.f5145k) {
                    this.f5144j = i2;
                }
                return this.f5142h[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f5141g[i2];
        }
        return 0.0f;
    }

    final void n(b bVar, b bVar2, boolean z2) {
        int i2 = this.f5143i;
        while (true) {
            for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
                int i4 = this.f5140f[i2];
                i iVar = bVar2.f5146a;
                if (i4 == iVar.f5176b) {
                    float f2 = this.f5142h[i2];
                    m(iVar, z2);
                    C0262a c0262a = bVar2.f5149d;
                    int i5 = c0262a.f5143i;
                    for (int i6 = 0; i5 != -1 && i6 < c0262a.f5135a; i6++) {
                        a(this.f5137c.f5153c[c0262a.f5140f[i5]], c0262a.f5142h[i5] * f2, z2);
                        i5 = c0262a.f5141g[i5];
                    }
                    bVar.f5147b += bVar2.f5147b * f2;
                    if (z2) {
                        bVar2.f5146a.c(bVar);
                    }
                    i2 = this.f5143i;
                } else {
                    i2 = this.f5141g[i2];
                }
            }
            return;
        }
    }

    void o(b bVar, b[] bVarArr) {
        int i2 = this.f5143i;
        while (true) {
            for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
                i iVar = this.f5137c.f5153c[this.f5140f[i2]];
                if (iVar.f5177c != -1) {
                    float f2 = this.f5142h[i2];
                    m(iVar, true);
                    b bVar2 = bVarArr[iVar.f5177c];
                    if (!bVar2.f5150e) {
                        C0262a c0262a = bVar2.f5149d;
                        int i4 = c0262a.f5143i;
                        for (int i5 = 0; i4 != -1 && i5 < c0262a.f5135a; i5++) {
                            a(this.f5137c.f5153c[c0262a.f5140f[i4]], c0262a.f5142h[i4] * f2, true);
                            i4 = c0262a.f5141g[i4];
                        }
                    }
                    bVar.f5147b += bVar2.f5147b * f2;
                    bVar2.f5146a.c(bVar);
                    i2 = this.f5143i;
                } else {
                    i2 = this.f5141g[i2];
                }
            }
            return;
        }
    }

    public String toString() {
        int i2 = this.f5143i;
        String str = "";
        for (int i3 = 0; i2 != -1 && i3 < this.f5135a; i3++) {
            str = ((str + " -> ") + this.f5142h[i2] + " : ") + this.f5137c.f5153c[this.f5140f[i2]];
            i2 = this.f5141g[i2];
        }
        return str;
    }
}
