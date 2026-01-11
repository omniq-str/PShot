package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C;
import androidx.lifecycle.f;

/* loaded from: classes.dex */
public class k extends Dialog implements androidx.lifecycle.k, q, O.d {

    /* renamed from: a, reason: collision with root package name */
    private androidx.lifecycle.l f1235a;

    /* renamed from: b, reason: collision with root package name */
    private final O.c f1236b;

    /* renamed from: c, reason: collision with root package name */
    private final OnBackPressedDispatcher f1237c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, int i2) {
        super(context, i2);
        B0.i.e(context, "context");
        this.f1236b = O.c.f494d.a(this);
        this.f1237c = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.j
            @Override // java.lang.Runnable
            public final void run() {
                k.d(this.f1234a);
            }
        });
    }

    private final androidx.lifecycle.l b() {
        androidx.lifecycle.l lVar = this.f1235a;
        if (lVar != null) {
            return lVar;
        }
        androidx.lifecycle.l lVar2 = new androidx.lifecycle.l(this);
        this.f1235a = lVar2;
        return lVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(k kVar) {
        B0.i.e(kVar, "this$0");
        super.onBackPressed();
    }

    @Override // O.d
    public androidx.savedstate.a C() {
        return this.f1236b.b();
    }

    @Override // androidx.lifecycle.k
    public androidx.lifecycle.f S0() {
        return b();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        B0.i.e(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    public void c() {
        Window window = getWindow();
        B0.i.b(window);
        View decorView = window.getDecorView();
        B0.i.d(decorView, "window!!.decorView");
        C.a(decorView, this);
        Window window2 = getWindow();
        B0.i.b(window2);
        View decorView2 = window2.getDecorView();
        B0.i.d(decorView2, "window!!.decorView");
        t.a(decorView2, this);
        Window window3 = getWindow();
        B0.i.b(window3);
        View decorView3 = window3.getDecorView();
        B0.i.d(decorView3, "window!!.decorView");
        O.e.a(decorView3, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f1237c.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f1237c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            B0.i.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.n(onBackInvokedDispatcher);
        }
        this.f1236b.d(bundle);
        b().h(f.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        B0.i.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f1236b.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        b().h(f.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        b().h(f.a.ON_DESTROY);
        this.f1235a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i2) {
        c();
        super.setContentView(i2);
    }

    @Override // androidx.activity.q
    public final OnBackPressedDispatcher z() {
        return this.f1237c;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        B0.i.e(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        B0.i.e(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
