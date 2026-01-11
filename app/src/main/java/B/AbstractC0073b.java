package B;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: B.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0073b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f68a;

    /* renamed from: b, reason: collision with root package name */
    private a f69b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0001b f70c;

    /* renamed from: B.b$a */
    public interface a {
    }

    /* renamed from: B.b$b, reason: collision with other inner class name */
    public interface InterfaceC0001b {
        void onActionProviderVisibilityChanged(boolean z2);
    }

    public AbstractC0073b(Context context) {
        this.f68a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f70c = null;
        this.f69b = null;
    }

    public void h(a aVar) {
        this.f69b = aVar;
    }

    public abstract void i(InterfaceC0001b interfaceC0001b);
}
