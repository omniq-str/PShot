package h;

import B.AbstractC0073b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import v.InterfaceMenuItemC0664b;

/* renamed from: h.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class MenuItemC0229c extends AbstractC0228b implements MenuItem {

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceMenuItemC0664b f4902d;

    /* renamed from: e, reason: collision with root package name */
    private Method f4903e;

    /* renamed from: h.c$a */
    private class a extends AbstractC0073b implements ActionProvider.VisibilityListener {

        /* renamed from: d, reason: collision with root package name */
        private AbstractC0073b.InterfaceC0001b f4904d;

        /* renamed from: e, reason: collision with root package name */
        private final ActionProvider f4905e;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f4905e = actionProvider;
        }

        @Override // B.AbstractC0073b
        public boolean a() {
            return this.f4905e.hasSubMenu();
        }

        @Override // B.AbstractC0073b
        public boolean b() {
            return this.f4905e.isVisible();
        }

        @Override // B.AbstractC0073b
        public View c(MenuItem menuItem) {
            return this.f4905e.onCreateActionView(menuItem);
        }

        @Override // B.AbstractC0073b
        public boolean d() {
            return this.f4905e.onPerformDefaultAction();
        }

        @Override // B.AbstractC0073b
        public void e(SubMenu subMenu) {
            this.f4905e.onPrepareSubMenu(MenuItemC0229c.this.d(subMenu));
        }

        @Override // B.AbstractC0073b
        public boolean f() {
            return this.f4905e.overridesItemVisibility();
        }

        @Override // B.AbstractC0073b
        public void i(AbstractC0073b.InterfaceC0001b interfaceC0001b) {
            this.f4904d = interfaceC0001b;
            ActionProvider actionProvider = this.f4905e;
            if (interfaceC0001b == null) {
                this = null;
            }
            actionProvider.setVisibilityListener(this);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z2) {
            AbstractC0073b.InterfaceC0001b interfaceC0001b = this.f4904d;
            if (interfaceC0001b != null) {
                interfaceC0001b.onActionProviderVisibilityChanged(z2);
            }
        }
    }

    /* renamed from: h.c$b */
    static class b extends FrameLayout implements androidx.appcompat.view.c {

        /* renamed from: a, reason: collision with root package name */
        final CollapsibleActionView f4907a;

        /* JADX WARN: Multi-variable type inference failed */
        b(View view) {
            super(view.getContext());
            this.f4907a = (CollapsibleActionView) view;
            addView(view);
        }

        View a() {
            return (View) this.f4907a;
        }

        @Override // androidx.appcompat.view.c
        public void c() {
            this.f4907a.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.c
        public void d() {
            this.f4907a.onActionViewCollapsed();
        }
    }

    /* renamed from: h.c$c, reason: collision with other inner class name */
    private class MenuItemOnActionExpandListenerC0051c implements MenuItem.OnActionExpandListener {

        /* renamed from: a, reason: collision with root package name */
        private final MenuItem.OnActionExpandListener f4908a;

        MenuItemOnActionExpandListenerC0051c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f4908a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f4908a.onMenuItemActionCollapse(MenuItemC0229c.this.c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f4908a.onMenuItemActionExpand(MenuItemC0229c.this.c(menuItem));
        }
    }

    /* renamed from: h.c$d */
    private class d implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final MenuItem.OnMenuItemClickListener f4910a;

        d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f4910a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f4910a.onMenuItemClick(MenuItemC0229c.this.c(menuItem));
        }
    }

    public MenuItemC0229c(Context context, InterfaceMenuItemC0664b interfaceMenuItemC0664b) {
        super(context);
        if (interfaceMenuItemC0664b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f4902d = interfaceMenuItemC0664b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f4902d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f4902d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC0073b abstractC0073bA = this.f4902d.a();
        if (abstractC0073bA instanceof a) {
            return ((a) abstractC0073bA).f4905e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f4902d.getActionView();
        return actionView instanceof b ? ((b) actionView).a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f4902d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f4902d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f4902d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f4902d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f4902d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f4902d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f4902d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f4902d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f4902d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f4902d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f4902d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f4902d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f4902d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return d(this.f4902d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f4902d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f4902d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f4902d.getTooltipText();
    }

    public void h(boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.f4903e == null) {
                this.f4903e = this.f4902d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f4903e.invoke(this.f4902d, Boolean.valueOf(z2));
        } catch (Exception e2) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f4902d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f4902d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f4902d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f4902d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f4902d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f4902d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f4899a, actionProvider);
        InterfaceMenuItemC0664b interfaceMenuItemC0664b = this.f4902d;
        if (actionProvider == null) {
            aVar = null;
        }
        interfaceMenuItemC0664b.b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f4902d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        this.f4902d.setAlphabeticShortcut(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        this.f4902d.setCheckable(z2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        this.f4902d.setChecked(z2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f4902d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        this.f4902d.setEnabled(z2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f4902d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4902d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4902d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f4902d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        this.f4902d.setNumericShortcut(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f4902d.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC0051c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f4902d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.f4902d.setShortcut(c2, c3);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i2) {
        this.f4902d.setShowAsAction(i2);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i2) {
        this.f4902d.setShowAsActionFlags(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f4902d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4902d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f4902d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        return this.f4902d.setVisible(z2);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i2) {
        this.f4902d.setAlphabeticShortcut(c2, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i2) {
        this.f4902d.setIcon(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i2) {
        this.f4902d.setNumericShortcut(c2, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.f4902d.setShortcut(c2, c3, i2, i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i2) {
        this.f4902d.setTitle(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i2) {
        this.f4902d.setActionView(i2);
        View actionView = this.f4902d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f4902d.setActionView(new b(actionView));
        }
        return this;
    }
}
