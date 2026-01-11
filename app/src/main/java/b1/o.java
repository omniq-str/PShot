package b1;

import d1.B;
import d1.C0199f;
import d1.x;
import d1.y;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final y f3858a;

    /* renamed from: b, reason: collision with root package name */
    public static final x f3859b;

    /* renamed from: c, reason: collision with root package name */
    public static final y f3860c;

    /* renamed from: d, reason: collision with root package name */
    public static final d1.i f3861d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1.o f3862e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0199f f3863f;

    /* renamed from: g, reason: collision with root package name */
    public static final d1.o f3864g;

    /* renamed from: h, reason: collision with root package name */
    public static final d1.h f3865h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0199f f3866i;

    /* renamed from: j, reason: collision with root package name */
    public static final d1.s f3867j;

    /* renamed from: k, reason: collision with root package name */
    public static final B f3868k;

    /* renamed from: l, reason: collision with root package name */
    public static final d1.q f3869l;

    /* renamed from: m, reason: collision with root package name */
    public static final y f3870m;

    /* renamed from: n, reason: collision with root package name */
    public static final List f3871n;

    static {
        q qVar = q.f3890t;
        y yVar = new y("BadFaxLines", 326, 1, qVar);
        f3858a = yVar;
        x xVar = new x("CleanFaxData", 327, qVar);
        f3859b = xVar;
        y yVar2 = new y("ConsecutiveBadFaxLines", 328, 1, qVar);
        f3860c = yVar2;
        d1.i iVar = new d1.i("GlobalParametersIFD", 400, qVar);
        f3861d = iVar;
        d1.o oVar = new d1.o("ProfileType", 401, qVar);
        f3862e = oVar;
        C0199f c0199f = new C0199f("FaxProfile", 402, qVar);
        f3863f = c0199f;
        d1.o oVar2 = new d1.o("CodingMethods", 403, qVar);
        f3864g = oVar2;
        d1.h hVar = new d1.h("VersionYear", 404, 4, qVar);
        f3865h = hVar;
        C0199f c0199f2 = new C0199f("ModeNumber", 405, qVar);
        f3866i = c0199f2;
        d1.s sVar = new d1.s("Decode", 433, -1, qVar);
        f3867j = sVar;
        B b2 = new B("DefaultImageColor", 434, -1, qVar);
        f3868k = b2;
        d1.q qVar2 = new d1.q("StripRowCounts", 559, -1, qVar);
        f3869l = qVar2;
        y yVar3 = new y("ImageLayer", 34732, 2, qVar);
        f3870m = yVar3;
        f3871n = Collections.unmodifiableList(Arrays.asList(yVar, xVar, yVar2, iVar, oVar, c0199f, oVar2, hVar, c0199f2, sVar, b2, qVar2, yVar3));
    }
}
