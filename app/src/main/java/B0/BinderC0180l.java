package b0;

import a0.C0103e;
import android.app.PendingIntent;
import android.os.Bundle;

/* renamed from: b0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class BinderC0180l extends AbstractBinderC0179k {
    BinderC0180l(C0181m c0181m, C0103e c0103e, String str) {
        super(c0181m, new c0.i("OnRequestInstallCallback"), c0103e);
    }

    @Override // b0.AbstractBinderC0179k, c0.h
    public final void b(Bundle bundle) {
        super.b(bundle);
        this.f3500c.c(new C0173e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
