package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f3250a = new h();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f3251b = new AtomicBoolean(false);

    public static final class a extends AbstractC0165c {
        @Override // androidx.lifecycle.AbstractC0165c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            B0.i.e(activity, "activity");
            t.f3280b.b(activity);
        }
    }

    private h() {
    }

    public static final void a(Context context) {
        B0.i.e(context, "context");
        if (f3251b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        B0.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
