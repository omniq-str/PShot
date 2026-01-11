package androidx.appcompat.view.menu;

import B.r;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import d.AbstractC0192d;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1803a;

    /* renamed from: b, reason: collision with root package name */
    private final e f1804b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1805c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1806d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1807e;

    /* renamed from: f, reason: collision with root package name */
    private View f1808f;

    /* renamed from: g, reason: collision with root package name */
    private int f1809g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1810h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f1811i;

    /* renamed from: j, reason: collision with root package name */
    private h f1812j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1813k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1814l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z2, int i2) {
        this(context, eVar, view, z2, i2, 0);
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f1803a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f1803a.getResources().getDimensionPixelSize(AbstractC0192d.f4491a) ? new b(this.f1803a, this.f1808f, this.f1806d, this.f1807e, this.f1805c) : new l(this.f1803a, this.f1804b, this.f1808f, this.f1806d, this.f1807e, this.f1805c);
        bVar.l(this.f1804b);
        bVar.u(this.f1814l);
        bVar.p(this.f1808f);
        bVar.h(this.f1811i);
        bVar.r(this.f1810h);
        bVar.s(this.f1809g);
        return bVar;
    }

    private void l(int i2, int i3, boolean z2, boolean z3) {
        h hVarC = c();
        hVarC.v(z3);
        if (z2) {
            if ((r.a(this.f1809g, this.f1808f.getLayoutDirection()) & 7) == 5) {
                i2 -= this.f1808f.getWidth();
            }
            hVarC.t(i2);
            hVarC.w(i3);
            int i4 = (int) ((this.f1803a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.q(new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4));
        }
        hVarC.f();
    }

    public void b() {
        if (d()) {
            this.f1812j.dismiss();
        }
    }

    public h c() {
        if (this.f1812j == null) {
            this.f1812j = a();
        }
        return this.f1812j;
    }

    public boolean d() {
        h hVar = this.f1812j;
        return hVar != null && hVar.b();
    }

    protected void e() {
        this.f1812j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1813k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1808f = view;
    }

    public void g(boolean z2) {
        this.f1810h = z2;
        h hVar = this.f1812j;
        if (hVar != null) {
            hVar.r(z2);
        }
    }

    public void h(int i2) {
        this.f1809g = i2;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1813k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f1811i = aVar;
        h hVar = this.f1812j;
        if (hVar != null) {
            hVar.h(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1808f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i2, int i3) {
        if (d()) {
            return true;
        }
        if (this.f1808f == null) {
            return false;
        }
        l(i2, i3, true, true);
        return true;
    }

    public i(Context context, e eVar, View view, boolean z2, int i2, int i3) {
        this.f1809g = 8388611;
        this.f1814l = new a();
        this.f1803a = context;
        this.f1804b = eVar;
        this.f1808f = view;
        this.f1805c = z2;
        this.f1806d = i2;
        this.f1807e = i3;
    }
}
