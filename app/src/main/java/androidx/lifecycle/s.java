package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.f;
import androidx.lifecycle.t;

/* loaded from: classes.dex */
public final class s implements k {

    /* renamed from: i, reason: collision with root package name */
    public static final b f3268i = new b(null);

    /* renamed from: j, reason: collision with root package name */
    private static final s f3269j = new s();

    /* renamed from: a, reason: collision with root package name */
    private int f3270a;

    /* renamed from: b, reason: collision with root package name */
    private int f3271b;

    /* renamed from: e, reason: collision with root package name */
    private Handler f3274e;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3272c = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3273d = true;

    /* renamed from: f, reason: collision with root package name */
    private final l f3275f = new l(this);

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f3276g = new Runnable() { // from class: androidx.lifecycle.r
        @Override // java.lang.Runnable
        public final void run() {
            s.h(this.f3267a);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final t.a f3277h = new d();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3278a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            B0.i.e(activity, "activity");
            B0.i.e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        public /* synthetic */ b(B0.e eVar) {
            this();
        }

        public final k a() {
            return s.f3269j;
        }

        public final void b(Context context) {
            B0.i.e(context, "context");
            s.f3269j.g(context);
        }

        private b() {
        }
    }

    public static final class c extends AbstractC0165c {

        public static final class a extends AbstractC0165c {
            final /* synthetic */ s this$0;

            a(s sVar) {
                this.this$0 = sVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                B0.i.e(activity, "activity");
                this.this$0.d();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                B0.i.e(activity, "activity");
                this.this$0.e();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC0165c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            B0.i.e(activity, "activity");
        }

        @Override // androidx.lifecycle.AbstractC0165c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            B0.i.e(activity, "activity");
            s.this.c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            B0.i.e(activity, "activity");
            a.a(activity, new a(s.this));
        }

        @Override // androidx.lifecycle.AbstractC0165c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            B0.i.e(activity, "activity");
            s.this.f();
        }
    }

    public static final class d implements t.a {
        d() {
        }

        @Override // androidx.lifecycle.t.a
        public void a() {
        }

        @Override // androidx.lifecycle.t.a
        public void b() {
            s.this.d();
        }

        @Override // androidx.lifecycle.t.a
        public void c() {
            s.this.e();
        }
    }

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(s sVar) {
        B0.i.e(sVar, "this$0");
        sVar.i();
        sVar.j();
    }

    @Override // androidx.lifecycle.k
    public f S0() {
        return this.f3275f;
    }

    public final void c() {
        int i2 = this.f3271b - 1;
        this.f3271b = i2;
        if (i2 == 0) {
            Handler handler = this.f3274e;
            B0.i.b(handler);
            handler.postDelayed(this.f3276g, 700L);
        }
    }

    public final void d() {
        int i2 = this.f3271b + 1;
        this.f3271b = i2;
        if (i2 == 1) {
            if (this.f3272c) {
                this.f3275f.h(f.a.ON_RESUME);
                this.f3272c = false;
            } else {
                Handler handler = this.f3274e;
                B0.i.b(handler);
                handler.removeCallbacks(this.f3276g);
            }
        }
    }

    public final void e() {
        int i2 = this.f3270a + 1;
        this.f3270a = i2;
        if (i2 == 1 && this.f3273d) {
            this.f3275f.h(f.a.ON_START);
            this.f3273d = false;
        }
    }

    public final void f() {
        this.f3270a--;
        j();
    }

    public final void g(Context context) {
        B0.i.e(context, "context");
        this.f3274e = new Handler();
        this.f3275f.h(f.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        B0.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void i() {
        if (this.f3271b == 0) {
            this.f3272c = true;
            this.f3275f.h(f.a.ON_PAUSE);
        }
    }

    public final void j() {
        if (this.f3270a == 0 && this.f3272c) {
            this.f3275f.h(f.a.ON_STOP);
            this.f3273d = true;
        }
    }
}
