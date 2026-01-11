package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.f0;
import androidx.fragment.app.AbstractActivityC0157u;
import androidx.savedstate.a;
import b.InterfaceC0168b;
import q.AbstractC0559a;
import q.m;
import x.C0671b;

/* loaded from: classes.dex */
public abstract class c extends AbstractActivityC0157u implements d, m.a {

    /* renamed from: A, reason: collision with root package name */
    private Resources f1386A;

    /* renamed from: z, reason: collision with root package name */
    private f f1387z;

    class a implements a.c {
        a() {
        }

        @Override // androidx.savedstate.a.c
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.Q1().B(bundle);
            return bundle;
        }
    }

    class b implements InterfaceC0168b {
        b() {
        }

        @Override // b.InterfaceC0168b
        public void a(Context context) {
            f fVarQ1 = c.this.Q1();
            fVarQ1.s();
            fVarQ1.x(c.this.C().b("androidx:appcompat"));
        }
    }

    public c() {
        S1();
    }

    private void S1() {
        C().h("androidx:appcompat", new a());
        r1(new b());
    }

    private boolean Z1(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.appcompat.app.d
    public void P0(androidx.appcompat.view.b bVar) {
    }

    public f Q1() {
        if (this.f1387z == null) {
            this.f1387z = f.h(this, this);
        }
        return this.f1387z;
    }

    public androidx.appcompat.app.a R1() {
        return Q1().r();
    }

    public void T1(q.m mVar) {
        mVar.b(this);
    }

    protected void U1(C0671b c0671b) {
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b V0(b.a aVar) {
        return null;
    }

    protected void V1(int i2) {
    }

    public void W1(q.m mVar) {
    }

    public void X1() {
    }

    public boolean Y1() {
        Intent intentF0 = f0();
        if (intentF0 == null) {
            return false;
        }
        if (!b2(intentF0)) {
            a2(intentF0);
            return true;
        }
        q.m mVarD = q.m.d(this);
        T1(mVarD);
        W1(mVarD);
        mVarD.e();
        try {
            AbstractC0559a.i(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void a2(Intent intent) {
        q.g.e(this, intent);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v1();
        Q1().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(Q1().g(context));
    }

    public boolean b2(Intent intent) {
        return q.g.f(this, intent);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarR1 = R1();
        if (getWindow().hasFeature(0)) {
            if (aVarR1 == null || !aVarR1.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // q.e, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarR1 = R1();
        if (keyCode == 82 && aVarR1 != null && aVarR1.p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // q.m.a
    public Intent f0() {
        return q.g.a(this);
    }

    @Override // android.app.Activity
    public View findViewById(int i2) {
        return Q1().j(i2);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return Q1().p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f1386A == null && f0.c()) {
            this.f1386A = new f0(this, super.getResources());
        }
        Resources resources = this.f1386A;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        Q1().t();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Q1().w(configuration);
        if (this.f1386A != null) {
            this.f1386A.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        X1();
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Q1().y();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (Z1(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarR1 = R1();
        if (menuItem.getItemId() != 16908332 || aVarR1 == null || (aVarR1.j() & 4) == 0) {
            return false;
        }
        return Y1();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        Q1().z(bundle);
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        Q1().A();
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onStart() {
        super.onStart();
        Q1().C();
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onStop() {
        super.onStop();
        Q1().D();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        Q1().M(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarR1 = R1();
        if (getWindow().hasFeature(0)) {
            if (aVarR1 == null || !aVarR1.q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.appcompat.app.d
    public void r0(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i2) {
        v1();
        Q1().H(i2);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        super.setTheme(i2);
        Q1().L(i2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        v1();
        Q1().I(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v1();
        Q1().J(view, layoutParams);
    }
}
