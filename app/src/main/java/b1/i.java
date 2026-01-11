package b1;

import d1.C0196c;
import d1.C0199f;
import d1.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: A, reason: collision with root package name */
    public static final C0196c f3727A;

    /* renamed from: B, reason: collision with root package name */
    public static final d1.r f3728B;

    /* renamed from: C, reason: collision with root package name */
    public static final d1.n f3729C;

    /* renamed from: D, reason: collision with root package name */
    public static final d1.n f3730D;

    /* renamed from: E, reason: collision with root package name */
    public static final C0196c f3731E;

    /* renamed from: F, reason: collision with root package name */
    public static final x f3732F;

    /* renamed from: G, reason: collision with root package name */
    public static final List f3733G;

    /* renamed from: a, reason: collision with root package name */
    public static final d1.h f3734a;

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f3735b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0196c f3736c;

    /* renamed from: d, reason: collision with root package name */
    public static final d1.s f3737d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0196c f3738e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1.s f3739f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0199f f3740g;

    /* renamed from: h, reason: collision with root package name */
    public static final d1.r f3741h;

    /* renamed from: i, reason: collision with root package name */
    public static final d1.s f3742i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0196c f3743j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0196c f3744k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0196c f3745l;

    /* renamed from: m, reason: collision with root package name */
    public static final d1.r f3746m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0196c f3747n;

    /* renamed from: o, reason: collision with root package name */
    public static final d1.r f3748o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0196c f3749p;

    /* renamed from: q, reason: collision with root package name */
    public static final d1.r f3750q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0196c f3751r;

    /* renamed from: s, reason: collision with root package name */
    public static final d1.r f3752s;

    /* renamed from: t, reason: collision with root package name */
    public static final C0196c f3753t;

    /* renamed from: u, reason: collision with root package name */
    public static final C0196c f3754u;

    /* renamed from: v, reason: collision with root package name */
    public static final d1.s f3755v;

    /* renamed from: w, reason: collision with root package name */
    public static final C0196c f3756w;

    /* renamed from: x, reason: collision with root package name */
    public static final d1.s f3757x;

    /* renamed from: y, reason: collision with root package name */
    public static final C0196c f3758y;

    /* renamed from: z, reason: collision with root package name */
    public static final d1.r f3759z;

    static {
        q qVar = q.EXIF_DIRECTORY_GPS;
        d1.h hVar = new d1.h("GPSVersionID", 0, 4, qVar);
        f3734a = hVar;
        f3735b = new byte[]{2, 3, 0, 0};
        C0196c c0196c = new C0196c("GPSLatitudeRef", 1, 2, qVar);
        f3736c = c0196c;
        d1.s sVar = new d1.s("GPSLatitude", 2, 3, qVar);
        f3737d = sVar;
        C0196c c0196c2 = new C0196c("GPSLongitudeRef", 3, 2, qVar);
        f3738e = c0196c2;
        d1.s sVar2 = new d1.s("GPSLongitude", 4, 3, qVar);
        f3739f = sVar2;
        C0199f c0199f = new C0199f("GPSAltitudeRef", 5, qVar);
        f3740g = c0199f;
        d1.r rVar = new d1.r("GPSAltitude", 6, qVar);
        f3741h = rVar;
        d1.s sVar3 = new d1.s("GPSTimeStamp", 7, 3, qVar);
        f3742i = sVar3;
        C0196c c0196c3 = new C0196c("GPSSatellites", 8, -1, qVar);
        f3743j = c0196c3;
        C0196c c0196c4 = new C0196c("GPSStatus", 9, 2, qVar);
        f3744k = c0196c4;
        C0196c c0196c5 = new C0196c("GPSMeasureMode", 10, 2, qVar);
        f3745l = c0196c5;
        d1.r rVar2 = new d1.r("GPSDOP", 11, qVar);
        f3746m = rVar2;
        C0196c c0196c6 = new C0196c("GPSSpeedRef", 12, 2, qVar);
        f3747n = c0196c6;
        d1.r rVar3 = new d1.r("GPSSpeed", 13, qVar);
        f3748o = rVar3;
        C0196c c0196c7 = new C0196c("GPSTrackRef", 14, 2, qVar);
        f3749p = c0196c7;
        d1.r rVar4 = new d1.r("GPSTrack", 15, qVar);
        f3750q = rVar4;
        C0196c c0196c8 = new C0196c("GPSImgDirectionRef", 16, 2, qVar);
        f3751r = c0196c8;
        d1.r rVar5 = new d1.r("GPSImgDirection", 17, qVar);
        f3752s = rVar5;
        C0196c c0196c9 = new C0196c("GPSMapDatum", 18, -1, qVar);
        f3753t = c0196c9;
        C0196c c0196c10 = new C0196c("GPSDestLatitudeRef", 19, 2, qVar);
        f3754u = c0196c10;
        d1.s sVar4 = new d1.s("GPSDestLatitude", 20, 3, qVar);
        f3755v = sVar4;
        C0196c c0196c11 = new C0196c("GPSDestLongitudeRef", 21, 2, qVar);
        f3756w = c0196c11;
        d1.s sVar5 = new d1.s("GPSDestLongitude", 22, 3, qVar);
        f3757x = sVar5;
        C0196c c0196c12 = new C0196c("GPSDestBearingRef", 23, 2, qVar);
        f3758y = c0196c12;
        d1.r rVar6 = new d1.r("GPSDestBearing", 24, qVar);
        f3759z = rVar6;
        C0196c c0196c13 = new C0196c("GPSDestDistanceRef", 25, 2, qVar);
        f3727A = c0196c13;
        d1.r rVar7 = new d1.r("GPSDestDistance", 26, qVar);
        f3728B = rVar7;
        d1.n nVar = new d1.n("GPSProcessingMethod", 27, qVar);
        f3729C = nVar;
        d1.n nVar2 = new d1.n("GPSAreaInformation", 28, qVar);
        f3730D = nVar2;
        C0196c c0196c14 = new C0196c("GPSDateStamp", 29, 11, qVar);
        f3731E = c0196c14;
        x xVar = new x("GPSDifferential", 30, qVar);
        f3732F = xVar;
        f3733G = Collections.unmodifiableList(Arrays.asList(hVar, c0196c, sVar, c0196c2, sVar2, c0199f, rVar, sVar3, c0196c3, c0196c4, c0196c5, rVar2, c0196c6, rVar3, c0196c7, rVar4, c0196c8, rVar5, c0196c9, c0196c10, sVar4, c0196c11, sVar5, c0196c12, rVar6, c0196c13, rVar7, nVar, nVar2, c0196c14, xVar));
    }
}
