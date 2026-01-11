package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static Configuration f1573f;

    /* renamed from: a, reason: collision with root package name */
    private int f1574a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f1575b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f1576c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f1577d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f1578e;

    public d(Context context, int i2) {
        super(context);
        this.f1574a = i2;
    }

    private Resources b() {
        if (this.f1578e == null) {
            Configuration configuration = this.f1577d;
            if (configuration == null || e(configuration)) {
                this.f1578e = super.getResources();
            } else {
                this.f1578e = createConfigurationContext(this.f1577d).getResources();
            }
        }
        return this.f1578e;
    }

    private void d() {
        boolean z2 = this.f1575b == null;
        if (z2) {
            this.f1575b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1575b.setTo(theme);
            }
        }
        f(this.f1575b, this.f1574a, z2);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1573f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1573f = configuration2;
        }
        return configuration.equals(f1573f);
    }

    public void a(Configuration configuration) {
        if (this.f1578e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1577d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1577d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1574a;
    }

    protected void f(Resources.Theme theme, int i2, boolean z2) {
        theme.applyStyle(i2, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f1576c == null) {
            this.f1576c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1576c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1575b;
        if (theme != null) {
            return theme;
        }
        if (this.f1574a == 0) {
            this.f1574a = d.i.f4602c;
        }
        d();
        return this.f1575b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        if (this.f1574a != i2) {
            this.f1574a = i2;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1575b = theme;
    }
}
