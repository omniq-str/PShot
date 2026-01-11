package androidx.appcompat.app;

import B.AbstractC0089s;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import d.AbstractC0189a;

/* loaded from: classes.dex */
public abstract class p extends androidx.activity.k implements d {

    /* renamed from: d, reason: collision with root package name */
    private f f1506d;

    /* renamed from: e, reason: collision with root package name */
    private final AbstractC0089s.a f1507e;

    public p(Context context, int i2) {
        super(context, f(context, i2));
        this.f1507e = new AbstractC0089s.a() { // from class: androidx.appcompat.app.o
            @Override // B.AbstractC0089s.a
            public final boolean c0(KeyEvent keyEvent) {
                return this.f1505a.g(keyEvent);
            }
        };
        f fVarE = e();
        fVarE.L(f(context, i2));
        fVarE.x(null);
    }

    private static int f(Context context, int i2) {
        if (i2 != 0) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC0189a.f4478w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.appcompat.app.d
    public void P0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b V0(b.a aVar) {
        return null;
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().y();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0089s.b(this.f1507e, getWindow().getDecorView(), this, keyEvent);
    }

    public f e() {
        if (this.f1506d == null) {
            this.f1506d = f.i(this, this);
        }
        return this.f1506d;
    }

    @Override // android.app.Dialog
    public View findViewById(int i2) {
        return e().j(i2);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i2) {
        return e().G(i2);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().t();
    }

    @Override // androidx.activity.k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().s();
        super.onCreate(bundle);
        e().x(bundle);
    }

    @Override // androidx.activity.k, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().D();
    }

    @Override // androidx.appcompat.app.d
    public void r0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(int i2) {
        c();
        e().H(i2);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().M(charSequence);
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(View view) {
        c();
        e().I(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i2) {
        super.setTitle(i2);
        e().M(getContext().getString(i2));
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().J(view, layoutParams);
    }
}
