package W0;

/* loaded from: classes.dex */
public class a extends J0.b {

    /* renamed from: c, reason: collision with root package name */
    public final int f973c;

    /* renamed from: d, reason: collision with root package name */
    public final int f974d;

    /* renamed from: e, reason: collision with root package name */
    public final int f975e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f976f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean[] f977g = new boolean[4];

    /* renamed from: h, reason: collision with root package name */
    public final boolean f978h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f979i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f980j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f981k;

    public a(int i2, int i3, int i4, byte[] bArr) {
        this.f973c = i2;
        this.f974d = i3;
        this.f975e = i4;
        this.f976f = (byte[]) bArr.clone();
        int i5 = 24;
        int i6 = 0;
        while (true) {
            boolean z2 = true;
            if (i6 >= 4) {
                boolean[] zArr = this.f977g;
                this.f978h = zArr[0];
                this.f979i = zArr[1];
                this.f980j = zArr[2];
                this.f981k = zArr[3];
                return;
            }
            int i7 = i3 >> i5;
            i5 -= 8;
            boolean[] zArr2 = this.f977g;
            if ((i7 & 32) <= 0) {
                z2 = false;
            }
            zArr2[i6] = z2;
            i6++;
        }
    }
}
