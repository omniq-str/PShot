package b0;

import a0.AbstractC0102d;
import a0.AbstractC0105g;
import a0.C0103e;
import android.content.Context;
import android.content.Intent;
import c0.t;
import c0.w;

/* renamed from: b0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0181m {

    /* renamed from: c, reason: collision with root package name */
    private static final c0.i f3502c = new c0.i("ReviewService");

    /* renamed from: a, reason: collision with root package name */
    t f3503a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3504b;

    /* JADX WARN: Type inference failed for: r7v0, types: [b0.i] */
    public C0181m(Context context) {
        this.f3504b = context.getPackageName();
        if (w.a(context)) {
            this.f3503a = new t(context, f3502c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), new Object() { // from class: b0.i
            }, null);
        }
    }

    public final AbstractC0102d a() {
        String str = this.f3504b;
        c0.i iVar = f3502c;
        iVar.c("requestInAppReview (%s)", str);
        if (this.f3503a == null) {
            iVar.a("Play Store app is either not installed or not the official version", new Object[0]);
            return AbstractC0105g.a(new C0169a(-1));
        }
        C0103e c0103e = new C0103e();
        this.f3503a.s(new C0178j(this, c0103e, c0103e), c0103e);
        return c0103e.a();
    }
}
