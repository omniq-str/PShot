package B;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class G implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    private final View f4a;

    /* renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f5b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f6c;

    private G(View view, Runnable runnable) {
        this.f4a = view;
        this.f5b = view.getViewTreeObserver();
        this.f6c = runnable;
    }

    public static G a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        G g2 = new G(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(g2);
        view.addOnAttachStateChangeListener(g2);
        return g2;
    }

    public void b() {
        if (this.f5b.isAlive()) {
            this.f5b.removeOnPreDrawListener(this);
        } else {
            this.f4a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f4a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f6c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
