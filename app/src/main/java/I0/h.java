package I0;

import java.io.InputStream;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f295a = {71, 73};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f296b = {137, 80};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f297c = {255, 216};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f298d = {66, 77};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f299e = {77, 77};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f300f = {73, 73};

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f301g = {80, 55};

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f302h = {56, 66};

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f303i = {80, 49};

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f304j = {80, 52};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f305k = {80, 50};

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f306l = {80, 53};

    /* renamed from: m, reason: collision with root package name */
    private static final int[] f307m = {80, 51};

    /* renamed from: n, reason: collision with root package name */
    private static final int[] f308n = {80, 54};

    /* renamed from: o, reason: collision with root package name */
    private static final int[] f309o = {151, 74};

    /* renamed from: p, reason: collision with root package name */
    private static final int[] f310p = {66, 50};

    /* renamed from: q, reason: collision with root package name */
    private static final int[] f311q = {105, 99};

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f312r = {177, 104};

    /* renamed from: s, reason: collision with root package name */
    private static final int[] f313s = {35, 63};

    private static boolean c(int[] iArr, int[] iArr2) {
        if (iArr.length == 2 || iArr2.length == 2) {
            return iArr[0] == iArr2[0] && iArr[1] == iArr2[1];
        }
        throw new IllegalArgumentException("Invalid Byte Pair.");
    }

    private static J0.f d(K0.a aVar) {
        return h1.f.f(aVar).j(aVar, null);
    }

    public static J0.f e(byte[] bArr) {
        return d(new K0.b(bArr));
    }

    public static b f(final K0.a aVar) {
        if (aVar == null) {
            return c.UNKNOWN;
        }
        InputStream inputStreamC = aVar.c();
        try {
            int i2 = inputStreamC.read();
            int i3 = inputStreamC.read();
            if (i2 < 0 || i3 < 0) {
                throw new IllegalArgumentException("Couldn't read magic numbers to guess format.");
            }
            int[] iArr = {i2 & 255, i3 & 255};
            if (c(f295a, iArr)) {
                c cVar = c.GIF;
                inputStreamC.close();
                return cVar;
            }
            if (c(f296b, iArr)) {
                c cVar2 = c.PNG;
                inputStreamC.close();
                return cVar2;
            }
            if (c(f297c, iArr)) {
                c cVar3 = c.JPEG;
                inputStreamC.close();
                return cVar3;
            }
            if (c(f298d, iArr)) {
                c cVar4 = c.BMP;
                inputStreamC.close();
                return cVar4;
            }
            if (c(f299e, iArr)) {
                c cVar5 = c.TIFF;
                inputStreamC.close();
                return cVar5;
            }
            if (c(f300f, iArr)) {
                c cVar6 = c.TIFF;
                inputStreamC.close();
                return cVar6;
            }
            if (c(f302h, iArr)) {
                c cVar7 = c.PSD;
                inputStreamC.close();
                return cVar7;
            }
            if (c(f301g, iArr)) {
                c cVar8 = c.PAM;
                inputStreamC.close();
                return cVar8;
            }
            if (c(f303i, iArr)) {
                c cVar9 = c.PBM;
                inputStreamC.close();
                return cVar9;
            }
            if (c(f304j, iArr)) {
                c cVar10 = c.PBM;
                inputStreamC.close();
                return cVar10;
            }
            if (c(f305k, iArr)) {
                c cVar11 = c.PGM;
                inputStreamC.close();
                return cVar11;
            }
            if (c(f306l, iArr)) {
                c cVar12 = c.PGM;
                inputStreamC.close();
                return cVar12;
            }
            if (c(f307m, iArr)) {
                c cVar13 = c.PPM;
                inputStreamC.close();
                return cVar13;
            }
            if (c(f308n, iArr)) {
                c cVar14 = c.PPM;
                inputStreamC.close();
                return cVar14;
            }
            if (c(f309o, iArr)) {
                int i4 = inputStreamC.read();
                int i5 = inputStreamC.read();
                if (i4 < 0 || i5 < 0) {
                    throw new IllegalArgumentException("Couldn't read magic numbers to guess format.");
                }
                if (c(f310p, new int[]{i4 & 255, i5 & 255})) {
                    c cVar15 = c.JBIG2;
                    inputStreamC.close();
                    return cVar15;
                }
            } else {
                if (c(f311q, iArr)) {
                    c cVar16 = c.ICNS;
                    inputStreamC.close();
                    return cVar16;
                }
                if (c(f312r, iArr)) {
                    c cVar17 = c.DCX;
                    inputStreamC.close();
                    return cVar17;
                }
                if (c(f313s, iArr)) {
                    c cVar18 = c.RGBE;
                    inputStreamC.close();
                    return cVar18;
                }
            }
            b bVar = (b) Stream.of((Object[]) c.values()).filter(new Predicate() { // from class: I0.f
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return h.h(aVar, (c) obj);
                }
            }).findFirst().orElse(c.UNKNOWN);
            inputStreamC.close();
            return bVar;
        } catch (Throwable th) {
            if (inputStreamC != null) {
                try {
                    inputStreamC.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean g(K0.a aVar, String str) {
        String strB = aVar.b();
        if (strB == null || strB.trim().length() == 0) {
            return false;
        }
        return str != null && str.trim().length() > 0 && strB.substring(strB.lastIndexOf(46) + 1).equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean h(final K0.a aVar, c cVar) {
        return Stream.of((Object[]) cVar.d()).anyMatch(new Predicate() { // from class: I0.g
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return h.g(aVar, (String) obj);
            }
        });
    }
}
