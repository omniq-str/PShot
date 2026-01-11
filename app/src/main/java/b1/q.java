package b1;

/* loaded from: classes.dex */
public enum q {
    TIFF_DIRECTORY_IFD0(true, 0, "IFD0"),
    TIFF_DIRECTORY_IFD1(true, 1, "IFD1"),
    TIFF_DIRECTORY_IFD2(true, 2, "IFD2"),
    TIFF_DIRECTORY_IFD3(true, 3, "IFD3"),
    EXIF_DIRECTORY_INTEROP_IFD(false, -4, "Interop IFD"),
    EXIF_DIRECTORY_MAKER_NOTES(false, -5, "Maker Notes"),
    EXIF_DIRECTORY_EXIF_IFD(false, -2, "Exif IFD"),
    EXIF_DIRECTORY_GPS(false, -3, "GPS IFD");


    /* renamed from: l, reason: collision with root package name */
    public static final q f3882l;

    /* renamed from: m, reason: collision with root package name */
    public static final q f3883m;

    /* renamed from: n, reason: collision with root package name */
    public static final q f3884n;

    /* renamed from: o, reason: collision with root package name */
    public static final q f3885o;

    /* renamed from: p, reason: collision with root package name */
    public static final q f3886p;

    /* renamed from: q, reason: collision with root package name */
    public static final q f3887q;

    /* renamed from: r, reason: collision with root package name */
    public static final q f3888r;

    /* renamed from: s, reason: collision with root package name */
    public static final q f3889s;

    /* renamed from: t, reason: collision with root package name */
    public static final q f3890t;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3892a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3893b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3894c;

    static {
        q qVar = TIFF_DIRECTORY_IFD0;
        q qVar2 = TIFF_DIRECTORY_IFD1;
        q qVar3 = TIFF_DIRECTORY_IFD2;
        q qVar4 = TIFF_DIRECTORY_IFD3;
        f3882l = qVar;
        f3883m = qVar;
        f3884n = qVar2;
        f3885o = qVar3;
        f3886p = qVar4;
        f3887q = qVar2;
        f3888r = qVar3;
        f3889s = qVar4;
        f3890t = null;
    }

    q(boolean z2, int i2, String str) {
        this.f3892a = z2;
        this.f3893b = i2;
        this.f3894c = str;
    }

    public boolean a() {
        return this.f3892a;
    }
}
