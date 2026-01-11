package b1;

import d1.F;
import d1.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final x f3836a;

    /* renamed from: b, reason: collision with root package name */
    public static final x f3837b;

    /* renamed from: c, reason: collision with root package name */
    public static final F f3838c;

    /* renamed from: d, reason: collision with root package name */
    public static final F f3839d;

    /* renamed from: e, reason: collision with root package name */
    public static final F f3840e;

    /* renamed from: f, reason: collision with root package name */
    public static final F f3841f;

    /* renamed from: g, reason: collision with root package name */
    public static final F f3842g;

    /* renamed from: h, reason: collision with root package name */
    public static final List f3843h;

    static {
        q qVar = q.f3882l;
        x xVar = new x("Rating", 18246, qVar);
        f3836a = xVar;
        x xVar2 = new x("RatingPercent", 18249, qVar);
        f3837b = xVar2;
        F f2 = new F("XPTitle", 40091, qVar);
        f3838c = f2;
        F f3 = new F("XPComment", 40092, qVar);
        f3839d = f3;
        F f4 = new F("XPAuthor", 40093, qVar);
        f3840e = f4;
        F f5 = new F("XPKeywords", 40094, qVar);
        f3841f = f5;
        F f6 = new F("XPSubject", 40095, qVar);
        f3842g = f6;
        f3843h = Collections.unmodifiableList(Arrays.asList(xVar, xVar2, f2, f3, f4, f5, f6));
    }
}
