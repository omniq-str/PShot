package b0;

import a0.AbstractC0102d;
import a0.AbstractC0105g;
import a0.C0103e;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* renamed from: b0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176h implements InterfaceC0171c {

    /* renamed from: a, reason: collision with root package name */
    private final C0181m f3495a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f3496b = new Handler(Looper.getMainLooper());

    C0176h(C0181m c0181m) {
        this.f3495a = c0181m;
    }

    @Override // b0.InterfaceC0171c
    public final AbstractC0102d a(Activity activity, AbstractC0170b abstractC0170b) {
        if (abstractC0170b.b()) {
            return AbstractC0105g.b(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", abstractC0170b.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        C0103e c0103e = new C0103e();
        intent.putExtra("result_receiver", new ResultReceiverC0175g(this, this.f3496b, c0103e));
        activity.startActivity(intent);
        return c0103e.a();
    }

    @Override // b0.InterfaceC0171c
    public final AbstractC0102d b() {
        return this.f3495a.a();
    }
}
