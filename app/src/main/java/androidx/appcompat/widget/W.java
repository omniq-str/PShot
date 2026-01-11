package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class W extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2198c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f2199d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f2200a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f2201b;

    private W(Context context) {
        super(context);
        if (!f0.c()) {
            this.f2200a = new Y(this, context.getResources());
            this.f2201b = null;
            return;
        }
        f0 f0Var = new f0(this, context.getResources());
        this.f2200a = f0Var;
        Resources.Theme themeNewTheme = f0Var.newTheme();
        this.f2201b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        if ((context instanceof W) || (context.getResources() instanceof Y) || (context.getResources() instanceof f0)) {
            return false;
        }
        return f0.c();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f2198c) {
            try {
                ArrayList arrayList = f2199d;
                if (arrayList == null) {
                    f2199d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f2199d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f2199d.remove(size);
                        }
                    }
                    for (int size2 = f2199d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f2199d.get(size2);
                        W w2 = weakReference2 != null ? (W) weakReference2.get() : null;
                        if (w2 != null && w2.getBaseContext() == context) {
                            return w2;
                        }
                    }
                }
                W w3 = new W(context);
                f2199d.add(new WeakReference(w3));
                return w3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f2200a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f2200a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2201b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        Resources.Theme theme = this.f2201b;
        if (theme == null) {
            super.setTheme(i2);
        } else {
            theme.applyStyle(i2, true);
        }
    }
}
