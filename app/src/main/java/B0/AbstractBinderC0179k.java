package b0;

import a0.C0103e;
import android.os.Bundle;
import c0.t;

/* renamed from: b0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractBinderC0179k extends c0.g {

    /* renamed from: b, reason: collision with root package name */
    final c0.i f3499b;

    /* renamed from: c, reason: collision with root package name */
    final C0103e f3500c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0181m f3501d;

    AbstractBinderC0179k(C0181m c0181m, c0.i iVar, C0103e c0103e) {
        this.f3501d = c0181m;
        this.f3499b = iVar;
        this.f3500c = c0103e;
    }

    @Override // c0.h
    public void b(Bundle bundle) {
        t tVar = this.f3501d.f3503a;
        if (tVar != null) {
            tVar.u(this.f3500c);
        }
        this.f3499b.c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
