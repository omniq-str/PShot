package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class e extends b implements e.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f1579c;

    /* renamed from: d, reason: collision with root package name */
    private ActionBarContextView f1580d;

    /* renamed from: e, reason: collision with root package name */
    private b.a f1581e;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference f1582f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1583g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1584h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f1585i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z2) {
        this.f1579c = context;
        this.f1580d = actionBarContextView;
        this.f1581e = aVar;
        androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f1585i = eVarT;
        eVarT.S(this);
        this.f1584h = z2;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f1581e.b(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f1580d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f1583g) {
            return;
        }
        this.f1583g = true;
        this.f1581e.d(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f1582f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f1585i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f1580d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1580d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f1580d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f1581e.a(this, this.f1585i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f1580d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f1580d.setCustomView(view);
        this.f1582f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i2) {
        o(this.f1579c.getString(i2));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f1580d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i2) {
        r(this.f1579c.getString(i2));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f1580d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z2) {
        super.s(z2);
        this.f1580d.setTitleOptional(z2);
    }
}
