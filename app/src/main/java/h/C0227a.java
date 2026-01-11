package h;

import B.AbstractC0073b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import r.AbstractC0588a;
import u.AbstractC0649a;
import v.InterfaceMenuItemC0664b;

/* renamed from: h.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0227a implements InterfaceMenuItemC0664b {

    /* renamed from: a, reason: collision with root package name */
    private final int f4879a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4880b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4881c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f4882d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f4883e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f4884f;

    /* renamed from: g, reason: collision with root package name */
    private char f4885g;

    /* renamed from: i, reason: collision with root package name */
    private char f4887i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f4889k;

    /* renamed from: l, reason: collision with root package name */
    private Context f4890l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f4891m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f4892n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f4893o;

    /* renamed from: h, reason: collision with root package name */
    private int f4886h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f4888j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f4894p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f4895q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4896r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4897s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f4898t = 16;

    public C0227a(Context context, int i2, int i3, int i4, int i5, CharSequence charSequence) {
        this.f4890l = context;
        this.f4879a = i3;
        this.f4880b = i2;
        this.f4881c = i5;
        this.f4882d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f4889k;
        if (drawable != null) {
            if (this.f4896r || this.f4897s) {
                Drawable drawableI = AbstractC0649a.i(drawable);
                this.f4889k = drawableI;
                Drawable drawableMutate = drawableI.mutate();
                this.f4889k = drawableMutate;
                if (this.f4896r) {
                    AbstractC0649a.g(drawableMutate, this.f4894p);
                }
                if (this.f4897s) {
                    AbstractC0649a.h(this.f4889k, this.f4895q);
                }
            }
        }
    }

    @Override // v.InterfaceMenuItemC0664b
    public AbstractC0073b a() {
        return null;
    }

    @Override // v.InterfaceMenuItemC0664b
    public InterfaceMenuItemC0664b b(AbstractC0073b abstractC0073b) {
        throw new UnsupportedOperationException();
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setActionView(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f4888j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f4887i;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f4892n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f4880b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f4889k;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f4894p;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f4895q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f4884f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f4879a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f4886h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f4885g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f4881c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f4882d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4883e;
        return charSequence != null ? charSequence : this.f4882d;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f4893o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f4898t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f4898t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f4898t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f4898t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        this.f4887i = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        this.f4898t = (z2 ? 1 : 0) | (this.f4898t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        this.f4898t = (z2 ? 2 : 0) | (this.f4898t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        this.f4898t = (z2 ? 16 : 0) | (this.f4898t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f4889k = drawable;
        c();
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4894p = colorStateList;
        this.f4896r = true;
        c();
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4895q = mode;
        this.f4897s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f4884f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        this.f4885g = c2;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f4891m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.f4885g = c2;
        this.f4887i = Character.toLowerCase(c3);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public void setShowAsAction(int i2) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f4882d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4883e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        this.f4898t = (this.f4898t & 8) | (z2 ? 0 : 8);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i2) {
        this.f4887i = Character.toLowerCase(c2);
        this.f4888j = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0664b setContentDescription(CharSequence charSequence) {
        this.f4892n = charSequence;
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i2) {
        this.f4885g = c2;
        this.f4886h = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i2) {
        this.f4882d = this.f4890l.getResources().getString(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0664b setTooltipText(CharSequence charSequence) {
        this.f4893o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i2) {
        this.f4889k = AbstractC0588a.d(this.f4890l, i2);
        c();
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.f4885g = c2;
        this.f4886h = KeyEvent.normalizeMetaState(i2);
        this.f4887i = Character.toLowerCase(c3);
        this.f4888j = KeyEvent.normalizeMetaState(i3);
        return this;
    }
}
