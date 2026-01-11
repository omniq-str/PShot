package V0;

/* loaded from: classes.dex */
public enum c {
    GREYSCALE(0, true, false, 1, new int[]{1, 2, 4, 8, 16}),
    TRUE_COLOR(2, false, false, 3, new int[]{8, 16}),
    INDEXED_COLOR(3, false, false, 1, new int[]{1, 2, 4, 8}),
    GREYSCALE_WITH_ALPHA(4, true, true, 2, new int[]{8, 16}),
    TRUE_COLOR_WITH_ALPHA(6, false, true, 4, new int[]{8, 16});


    /* renamed from: a, reason: collision with root package name */
    private final int f964a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f965b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f966c;

    /* renamed from: d, reason: collision with root package name */
    private final int f967d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f968e;

    c(int i2, boolean z2, boolean z3, int i3, int[] iArr) {
        this.f964a = i2;
        this.f965b = z2;
        this.f966c = z3;
        this.f967d = i3;
        this.f968e = iArr;
    }

    public static c a(int i2) {
        for (c cVar : values()) {
            if (cVar.f964a == i2) {
                return cVar;
            }
        }
        return null;
    }
}
