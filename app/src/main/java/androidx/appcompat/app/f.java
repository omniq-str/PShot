package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import k.C0254b;
import q.AbstractC0561c;
import x.C0671b;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    static c f1391a = new c(new d());

    /* renamed from: b, reason: collision with root package name */
    private static int f1392b = -100;

    /* renamed from: c, reason: collision with root package name */
    private static C0671b f1393c = null;

    /* renamed from: d, reason: collision with root package name */
    private static C0671b f1394d = null;

    /* renamed from: e, reason: collision with root package name */
    private static Boolean f1395e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f1396f = false;

    /* renamed from: g, reason: collision with root package name */
    private static final C0254b f1397g = new C0254b();

    /* renamed from: h, reason: collision with root package name */
    private static final Object f1398h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private static final Object f1399i = new Object();

    static class a {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    static class c implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Object f1400a = new Object();

        /* renamed from: b, reason: collision with root package name */
        final Queue f1401b = new ArrayDeque();

        /* renamed from: c, reason: collision with root package name */
        final Executor f1402c;

        /* renamed from: d, reason: collision with root package name */
        Runnable f1403d;

        c(Executor executor) {
            this.f1402c = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                e();
            }
        }

        protected void e() {
            synchronized (this.f1400a) {
                try {
                    Runnable runnable = (Runnable) this.f1401b.poll();
                    this.f1403d = runnable;
                    if (runnable != null) {
                        this.f1402c.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f1400a) {
                try {
                    this.f1401b.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f1404a.d(runnable);
                        }
                    });
                    if (this.f1403d == null) {
                        e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    f() {
    }

    static void E(f fVar) {
        synchronized (f1398h) {
            F(fVar);
        }
    }

    private static void F(f fVar) {
        synchronized (f1398h) {
            try {
                Iterator it = f1397g.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 == fVar || fVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void N(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (k().e()) {
                    String strB = AbstractC0561c.b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.b(systemService, a.a(strB));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    static void O(final Context context) {
        if (u(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f1396f) {
                    return;
                }
                f1391a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.v(context);
                    }
                });
                return;
            }
            synchronized (f1399i) {
                try {
                    C0671b c0671b = f1393c;
                    if (c0671b == null) {
                        if (f1394d == null) {
                            f1394d = C0671b.b(AbstractC0561c.b(context));
                        }
                        if (f1394d.e()) {
                        } else {
                            f1393c = f1394d;
                        }
                    } else if (!c0671b.equals(f1394d)) {
                        C0671b c0671b2 = f1393c;
                        f1394d = c0671b2;
                        AbstractC0561c.a(context, c0671b2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static void d(f fVar) {
        synchronized (f1398h) {
            F(fVar);
            f1397g.add(new WeakReference(fVar));
        }
    }

    public static f h(Activity activity, androidx.appcompat.app.d dVar) {
        return new h(activity, dVar);
    }

    public static f i(Dialog dialog, androidx.appcompat.app.d dVar) {
        return new h(dialog, dVar);
    }

    public static C0671b k() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objO = o();
            if (objO != null) {
                return C0671b.h(b.a(objO));
            }
        } else {
            C0671b c0671b = f1393c;
            if (c0671b != null) {
                return c0671b;
            }
        }
        return C0671b.d();
    }

    public static int m() {
        return f1392b;
    }

    static Object o() {
        Context contextL;
        Iterator it = f1397g.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null && (contextL = fVar.l()) != null) {
                return contextL.getSystemService("locale");
            }
        }
        return null;
    }

    static C0671b q() {
        return f1393c;
    }

    static boolean u(Context context) {
        if (f1395e == null) {
            try {
                Bundle bundle = r.a(context).metaData;
                if (bundle != null) {
                    f1395e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1395e = Boolean.FALSE;
            }
        }
        return f1395e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(Context context) {
        N(context);
        f1396f = true;
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D();

    public abstract boolean G(int i2);

    public abstract void H(int i2);

    public abstract void I(View view);

    public abstract void J(View view, ViewGroup.LayoutParams layoutParams);

    public void K(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void L(int i2);

    public abstract void M(CharSequence charSequence);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public void f(Context context) {
    }

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract View j(int i2);

    public abstract Context l();

    public abstract int n();

    public abstract MenuInflater p();

    public abstract androidx.appcompat.app.a r();

    public abstract void s();

    public abstract void t();

    public abstract void w(Configuration configuration);

    public abstract void x(Bundle bundle);

    public abstract void y();

    public abstract void z(Bundle bundle);
}
