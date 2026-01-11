package h;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import k.i;
import v.InterfaceMenuItemC0664b;

/* renamed from: h.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0228b {

    /* renamed from: a, reason: collision with root package name */
    final Context f4899a;

    /* renamed from: b, reason: collision with root package name */
    private i f4900b;

    /* renamed from: c, reason: collision with root package name */
    private i f4901c;

    AbstractC0228b(Context context) {
        this.f4899a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC0664b)) {
            return menuItem;
        }
        InterfaceMenuItemC0664b interfaceMenuItemC0664b = (InterfaceMenuItemC0664b) menuItem;
        if (this.f4900b == null) {
            this.f4900b = new i();
        }
        MenuItem menuItem2 = (MenuItem) this.f4900b.get(interfaceMenuItemC0664b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC0229c menuItemC0229c = new MenuItemC0229c(this.f4899a, interfaceMenuItemC0664b);
        this.f4900b.put(interfaceMenuItemC0664b, menuItemC0229c);
        return menuItemC0229c;
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    final void e() {
        i iVar = this.f4900b;
        if (iVar != null) {
            iVar.clear();
        }
        i iVar2 = this.f4901c;
        if (iVar2 != null) {
            iVar2.clear();
        }
    }

    final void f(int i2) {
        if (this.f4900b == null) {
            return;
        }
        int i3 = 0;
        while (i3 < this.f4900b.size()) {
            if (((InterfaceMenuItemC0664b) this.f4900b.f(i3)).getGroupId() == i2) {
                this.f4900b.g(i3);
                i3--;
            }
            i3++;
        }
    }

    final void g(int i2) {
        if (this.f4900b == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f4900b.size(); i3++) {
            if (((InterfaceMenuItemC0664b) this.f4900b.f(i3)).getItemId() == i2) {
                this.f4900b.g(i3);
                return;
            }
        }
    }
}
