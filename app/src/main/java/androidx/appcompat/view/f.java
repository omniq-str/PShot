package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import h.MenuC0230d;
import h.MenuItemC0229c;
import java.util.ArrayList;
import v.InterfaceMenuC0663a;
import v.InterfaceMenuItemC0664b;

/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f1586a;

    /* renamed from: b, reason: collision with root package name */
    final b f1587b;

    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1588a;

        /* renamed from: b, reason: collision with root package name */
        final Context f1589b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f1590c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final k.i f1591d = new k.i();

        public a(Context context, ActionMode.Callback callback) {
            this.f1589b = context;
            this.f1588a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f1591d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC0230d menuC0230d = new MenuC0230d(this.f1589b, (InterfaceMenuC0663a) menu);
            this.f1591d.put(menu, menuC0230d);
            return menuC0230d;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f1588a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, MenuItem menuItem) {
            return this.f1588a.onActionItemClicked(e(bVar), new MenuItemC0229c(this.f1589b, (InterfaceMenuItemC0664b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1588a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public void d(b bVar) {
            this.f1588a.onDestroyActionMode(e(bVar));
        }

        public ActionMode e(b bVar) {
            int size = this.f1590c.size();
            for (int i2 = 0; i2 < size; i2++) {
                f fVar = (f) this.f1590c.get(i2);
                if (fVar != null && fVar.f1587b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1589b, bVar);
            this.f1590c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1586a = context;
        this.f1587b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1587b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1587b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC0230d(this.f1586a, (InterfaceMenuC0663a) this.f1587b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1587b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1587b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1587b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1587b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1587b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1587b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1587b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1587b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1587b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1587b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1587b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z2) {
        this.f1587b.s(z2);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i2) {
        this.f1587b.n(i2);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i2) {
        this.f1587b.q(i2);
    }
}
