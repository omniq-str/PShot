package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: androidx.appcompat.widget.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0131t extends PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f2347b = false;

    /* renamed from: a, reason: collision with root package name */
    private boolean f2348a;

    public C0131t(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(context, attributeSet, i2, i3);
    }

    private void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        Z zU = Z.u(context, attributeSet, d.j.Y1, i2, i3);
        int i4 = d.j.a2;
        if (zU.r(i4)) {
            b(zU.a(i4, false));
        }
        setBackgroundDrawable(zU.f(d.j.Z1));
        zU.w();
    }

    private void b(boolean z2) {
        if (f2347b) {
            this.f2348a = z2;
        } else {
            androidx.core.widget.g.a(this, z2);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i2, int i3) {
        if (f2347b && this.f2348a) {
            i3 -= view.getHeight();
        }
        super.showAsDropDown(view, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i2, int i3, int i4, int i5) {
        if (f2347b && this.f2348a) {
            i3 -= view.getHeight();
        }
        super.update(view, i2, i3, i4, i5);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i2, int i3, int i4) {
        if (f2347b && this.f2348a) {
            i3 -= view.getHeight();
        }
        super.showAsDropDown(view, i2, i3, i4);
    }
}
