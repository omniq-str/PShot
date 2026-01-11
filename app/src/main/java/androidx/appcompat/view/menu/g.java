package androidx.appcompat.view.menu;

import B.AbstractC0073b;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.k;
import e.AbstractC0200a;
import u.AbstractC0649a;
import v.InterfaceMenuItemC0664b;

/* loaded from: classes.dex */
public final class g implements InterfaceMenuItemC0664b {

    /* renamed from: A, reason: collision with root package name */
    private View f1770A;

    /* renamed from: B, reason: collision with root package name */
    private AbstractC0073b f1771B;

    /* renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f1772C;

    /* renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f1774E;

    /* renamed from: a, reason: collision with root package name */
    private final int f1775a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1776b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1777c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1778d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1779e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f1780f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f1781g;

    /* renamed from: h, reason: collision with root package name */
    private char f1782h;

    /* renamed from: j, reason: collision with root package name */
    private char f1784j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1786l;

    /* renamed from: n, reason: collision with root package name */
    e f1788n;

    /* renamed from: o, reason: collision with root package name */
    private m f1789o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f1790p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1791q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f1792r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f1793s;

    /* renamed from: z, reason: collision with root package name */
    private int f1800z;

    /* renamed from: i, reason: collision with root package name */
    private int f1783i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f1785k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f1787m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f1794t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1795u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1796v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1797w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1798x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f1799y = 16;

    /* renamed from: D, reason: collision with root package name */
    private boolean f1773D = false;

    class a implements AbstractC0073b.InterfaceC0001b {
        a() {
        }

        @Override // B.AbstractC0073b.InterfaceC0001b
        public void onActionProviderVisibilityChanged(boolean z2) {
            g gVar = g.this;
            gVar.f1788n.K(gVar);
        }
    }

    g(e eVar, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.f1788n = eVar;
        this.f1775a = i3;
        this.f1776b = i2;
        this.f1777c = i4;
        this.f1778d = i5;
        this.f1779e = charSequence;
        this.f1800z = i6;
    }

    private static void d(StringBuilder sb, int i2, int i3, String str) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1798x && (this.f1796v || this.f1797w)) {
            drawable = AbstractC0649a.i(drawable).mutate();
            if (this.f1796v) {
                AbstractC0649a.g(drawable, this.f1794t);
            }
            if (this.f1797w) {
                AbstractC0649a.h(drawable, this.f1795u);
            }
            this.f1798x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1788n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f1800z & 4) == 4;
    }

    @Override // v.InterfaceMenuItemC0664b
    public AbstractC0073b a() {
        return this.f1771B;
    }

    @Override // v.InterfaceMenuItemC0664b
    public InterfaceMenuItemC0664b b(AbstractC0073b abstractC0073b) {
        AbstractC0073b abstractC0073b2 = this.f1771B;
        if (abstractC0073b2 != null) {
            abstractC0073b2.g();
        }
        this.f1770A = null;
        this.f1771B = abstractC0073b;
        this.f1788n.L(true);
        AbstractC0073b abstractC0073b3 = this.f1771B;
        if (abstractC0073b3 != null) {
            abstractC0073b3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f1788n.J(this);
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1800z & 8) == 0) {
            return false;
        }
        if (this.f1770A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f1772C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1788n.f(this);
        }
        return false;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f1772C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1788n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f1778d;
    }

    char g() {
        return this.f1788n.H() ? this.f1784j : this.f1782h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public View getActionView() {
        View view = this.f1770A;
        if (view != null) {
            return view;
        }
        AbstractC0073b abstractC0073b = this.f1771B;
        if (abstractC0073b == null) {
            return null;
        }
        View viewC = abstractC0073b.c(this);
        this.f1770A = viewC;
        return viewC;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1785k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1784j;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1792r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1776b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1786l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1787m == 0) {
            return null;
        }
        Drawable drawableB = AbstractC0200a.b(this.f1788n.u(), this.f1787m);
        this.f1787m = 0;
        this.f1786l = drawableB;
        return e(drawableB);
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1794t;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1795u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1781g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1775a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f1774E;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1783i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1782h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1777c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1789o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1779e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1780f;
        return charSequence != null ? charSequence : this.f1779e;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1793s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f1788n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f1788n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(d.h.f4599k));
        }
        int i2 = this.f1788n.H() ? this.f1785k : this.f1783i;
        d(sb, i2, 65536, resources.getString(d.h.f4595g));
        d(sb, i2, 4096, resources.getString(d.h.f4591c));
        d(sb, i2, 2, resources.getString(d.h.f4590b));
        d(sb, i2, 1, resources.getString(d.h.f4596h));
        d(sb, i2, 4, resources.getString(d.h.f4598j));
        d(sb, i2, 8, resources.getString(d.h.f4594f));
        if (cG == '\b') {
            sb.append(resources.getString(d.h.f4592d));
        } else if (cG == '\n') {
            sb.append(resources.getString(d.h.f4593e));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(d.h.f4597i));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1789o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f1773D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1799y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1799y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1799y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0073b abstractC0073b = this.f1771B;
        return (abstractC0073b == null || !abstractC0073b.f()) ? (this.f1799y & 8) == 0 : (this.f1799y & 8) == 0 && this.f1771B.b();
    }

    public boolean j() {
        AbstractC0073b abstractC0073b;
        if ((this.f1800z & 8) == 0) {
            return false;
        }
        if (this.f1770A == null && (abstractC0073b = this.f1771B) != null) {
            this.f1770A = abstractC0073b.c(this);
        }
        return this.f1770A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1791q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f1788n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f1790p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1781g != null) {
            try {
                this.f1788n.u().startActivity(this.f1781g);
                return true;
            } catch (ActivityNotFoundException e2) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e2);
            }
        }
        AbstractC0073b abstractC0073b = this.f1771B;
        return abstractC0073b != null && abstractC0073b.d();
    }

    public boolean l() {
        return (this.f1799y & 32) == 32;
    }

    public boolean m() {
        return (this.f1799y & 4) != 0;
    }

    public boolean n() {
        return (this.f1800z & 1) == 1;
    }

    public boolean o() {
        return (this.f1800z & 2) == 2;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setActionView(int i2) {
        Context contextU = this.f1788n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i2, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setActionView(View view) {
        int i2;
        this.f1770A = view;
        this.f1771B = null;
        if (view != null && view.getId() == -1 && (i2 = this.f1775a) > 0) {
            view.setId(i2);
        }
        this.f1788n.J(this);
        return this;
    }

    public void r(boolean z2) {
        this.f1773D = z2;
        this.f1788n.L(false);
    }

    void s(boolean z2) {
        int i2 = this.f1799y;
        int i3 = (z2 ? 2 : 0) | (i2 & (-3));
        this.f1799y = i3;
        if (i2 != i3) {
            this.f1788n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        if (this.f1784j == c2) {
            return this;
        }
        this.f1784j = Character.toLowerCase(c2);
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z2) {
        int i2 = this.f1799y;
        int i3 = (z2 ? 1 : 0) | (i2 & (-2));
        this.f1799y = i3;
        if (i2 != i3) {
            this.f1788n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z2) {
        if ((this.f1799y & 4) != 0) {
            this.f1788n.U(this);
        } else {
            s(z2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f1799y |= 16;
        } else {
            this.f1799y &= -17;
        }
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1787m = 0;
        this.f1786l = drawable;
        this.f1798x = true;
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1794t = colorStateList;
        this.f1796v = true;
        this.f1798x = true;
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1795u = mode;
        this.f1797w = true;
        this.f1798x = true;
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1781g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        if (this.f1782h == c2) {
            return this;
        }
        this.f1782h = c2;
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f1772C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1791q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.f1782h = c2;
        this.f1784j = Character.toLowerCase(c3);
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1800z = i2;
        this.f1788n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1779e = charSequence;
        this.f1788n.L(false);
        m mVar = this.f1789o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1780f = charSequence;
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z2) {
        if (y(z2)) {
            this.f1788n.K(this);
        }
        return this;
    }

    public void t(boolean z2) {
        this.f1799y = (z2 ? 4 : 0) | (this.f1799y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1779e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z2) {
        if (z2) {
            this.f1799y |= 32;
        } else {
            this.f1799y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f1774E = contextMenuInfo;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC0664b setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    public void x(m mVar) {
        this.f1789o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z2) {
        int i2 = this.f1799y;
        int i3 = (z2 ? 0 : 8) | (i2 & (-9));
        this.f1799y = i3;
        return i2 != i3;
    }

    public boolean z() {
        return this.f1788n.A();
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0664b setContentDescription(CharSequence charSequence) {
        this.f1792r = charSequence;
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC0664b setTooltipText(CharSequence charSequence) {
        this.f1793s = charSequence;
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i2) {
        if (this.f1784j == c2 && this.f1785k == i2) {
            return this;
        }
        this.f1784j = Character.toLowerCase(c2);
        this.f1785k = KeyEvent.normalizeMetaState(i2);
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i2) {
        if (this.f1782h == c2 && this.f1783i == i2) {
            return this;
        }
        this.f1782h = c2;
        this.f1783i = KeyEvent.normalizeMetaState(i2);
        this.f1788n.L(false);
        return this;
    }

    @Override // v.InterfaceMenuItemC0664b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.f1782h = c2;
        this.f1783i = KeyEvent.normalizeMetaState(i2);
        this.f1784j = Character.toLowerCase(c3);
        this.f1785k = KeyEvent.normalizeMetaState(i3);
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i2) {
        this.f1786l = null;
        this.f1787m = i2;
        this.f1798x = true;
        this.f1788n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i2) {
        return setTitle(this.f1788n.u().getString(i2));
    }
}
