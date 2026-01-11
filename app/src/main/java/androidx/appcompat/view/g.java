package androidx.appcompat.view;

import B.AbstractC0073b;
import B.AbstractC0093w;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Z;
import d.j;
import h.MenuItemC0229c;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import v.InterfaceMenuC0663a;

/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f1592e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f1593f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f1594a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f1595b;

    /* renamed from: c, reason: collision with root package name */
    Context f1596c;

    /* renamed from: d, reason: collision with root package name */
    private Object f1597d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f1598c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f1599a;

        /* renamed from: b, reason: collision with root package name */
        private Method f1600b;

        public a(Object obj, String str) {
            this.f1599a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1600b = cls.getMethod(str, f1598c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.f1600b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1600b.invoke(this.f1599a, menuItem)).booleanValue();
                }
                this.f1600b.invoke(this.f1599a, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    private class b {

        /* renamed from: A, reason: collision with root package name */
        AbstractC0073b f1601A;

        /* renamed from: B, reason: collision with root package name */
        private CharSequence f1602B;

        /* renamed from: C, reason: collision with root package name */
        private CharSequence f1603C;

        /* renamed from: D, reason: collision with root package name */
        private ColorStateList f1604D = null;

        /* renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f1605E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f1607a;

        /* renamed from: b, reason: collision with root package name */
        private int f1608b;

        /* renamed from: c, reason: collision with root package name */
        private int f1609c;

        /* renamed from: d, reason: collision with root package name */
        private int f1610d;

        /* renamed from: e, reason: collision with root package name */
        private int f1611e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1612f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1613g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f1614h;

        /* renamed from: i, reason: collision with root package name */
        private int f1615i;

        /* renamed from: j, reason: collision with root package name */
        private int f1616j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f1617k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f1618l;

        /* renamed from: m, reason: collision with root package name */
        private int f1619m;

        /* renamed from: n, reason: collision with root package name */
        private char f1620n;

        /* renamed from: o, reason: collision with root package name */
        private int f1621o;

        /* renamed from: p, reason: collision with root package name */
        private char f1622p;

        /* renamed from: q, reason: collision with root package name */
        private int f1623q;

        /* renamed from: r, reason: collision with root package name */
        private int f1624r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f1625s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f1626t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f1627u;

        /* renamed from: v, reason: collision with root package name */
        private int f1628v;

        /* renamed from: w, reason: collision with root package name */
        private int f1629w;

        /* renamed from: x, reason: collision with root package name */
        private String f1630x;

        /* renamed from: y, reason: collision with root package name */
        private String f1631y;

        /* renamed from: z, reason: collision with root package name */
        private String f1632z;

        public b(Menu menu) {
            this.f1607a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f1596c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        private void i(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z2 = false;
            menuItem.setChecked(this.f1625s).setVisible(this.f1626t).setEnabled(this.f1627u).setCheckable(this.f1624r >= 1).setTitleCondensed(this.f1618l).setIcon(this.f1619m);
            int i2 = this.f1628v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            if (this.f1632z != null) {
                if (g.this.f1596c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1632z));
            }
            if (this.f1624r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof MenuItemC0229c) {
                    ((MenuItemC0229c) menuItem).h(true);
                }
            }
            String str = this.f1630x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1592e, g.this.f1594a));
                z2 = true;
            }
            int i3 = this.f1629w;
            if (i3 > 0) {
                if (z2) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i3);
                }
            }
            AbstractC0073b abstractC0073b = this.f1601A;
            if (abstractC0073b != null) {
                AbstractC0093w.a(menuItem, abstractC0073b);
            }
            AbstractC0093w.c(menuItem, this.f1602B);
            AbstractC0093w.g(menuItem, this.f1603C);
            AbstractC0093w.b(menuItem, this.f1620n, this.f1621o);
            AbstractC0093w.f(menuItem, this.f1622p, this.f1623q);
            PorterDuff.Mode mode = this.f1605E;
            if (mode != null) {
                AbstractC0093w.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f1604D;
            if (colorStateList != null) {
                AbstractC0093w.d(menuItem, colorStateList);
            }
        }

        public void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f1614h = true;
            i(this.f1607a.add(this.f1608b, this.f1615i, this.f1616j, this.f1617k));
        }

        public SubMenu b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f1614h = true;
            SubMenu subMenuAddSubMenu = this.f1607a.addSubMenu(this.f1608b, this.f1615i, this.f1616j, this.f1617k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1614h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f1596c.obtainStyledAttributes(attributeSet, j.o1);
            this.f1608b = typedArrayObtainStyledAttributes.getResourceId(j.q1, 0);
            this.f1609c = typedArrayObtainStyledAttributes.getInt(j.s1, 0);
            this.f1610d = typedArrayObtainStyledAttributes.getInt(j.t1, 0);
            this.f1611e = typedArrayObtainStyledAttributes.getInt(j.u1, 0);
            this.f1612f = typedArrayObtainStyledAttributes.getBoolean(j.r1, true);
            this.f1613g = typedArrayObtainStyledAttributes.getBoolean(j.p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            Z zT = Z.t(g.this.f1596c, attributeSet, j.v1);
            this.f1615i = zT.m(j.y1, 0);
            this.f1616j = (zT.j(j.B1, this.f1609c) & (-65536)) | (zT.j(j.C1, this.f1610d) & 65535);
            this.f1617k = zT.o(j.D1);
            this.f1618l = zT.o(j.E1);
            this.f1619m = zT.m(j.w1, 0);
            this.f1620n = c(zT.n(j.F1));
            this.f1621o = zT.j(j.M1, 4096);
            this.f1622p = c(zT.n(j.G1));
            this.f1623q = zT.j(j.Q1, 4096);
            int i2 = j.H1;
            if (zT.r(i2)) {
                this.f1624r = zT.a(i2, false) ? 1 : 0;
            } else {
                this.f1624r = this.f1611e;
            }
            this.f1625s = zT.a(j.z1, false);
            this.f1626t = zT.a(j.A1, this.f1612f);
            this.f1627u = zT.a(j.x1, this.f1613g);
            this.f1628v = zT.j(j.R1, -1);
            this.f1632z = zT.n(j.I1);
            this.f1629w = zT.m(j.J1, 0);
            this.f1630x = zT.n(j.L1);
            String strN = zT.n(j.K1);
            this.f1631y = strN;
            boolean z2 = strN != null;
            if (z2 && this.f1629w == 0 && this.f1630x == null) {
                this.f1601A = (AbstractC0073b) e(strN, g.f1593f, g.this.f1595b);
            } else {
                if (z2) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f1601A = null;
            }
            this.f1602B = zT.o(j.N1);
            this.f1603C = zT.o(j.S1);
            int i3 = j.P1;
            if (zT.r(i3)) {
                this.f1605E = I.c(zT.j(i3, -1), this.f1605E);
            } else {
                this.f1605E = null;
            }
            int i4 = j.O1;
            if (zT.r(i4)) {
                this.f1604D = zT.c(i4);
            } else {
                this.f1604D = null;
            }
            zT.w();
            this.f1614h = false;
        }

        public void h() {
            this.f1608b = 0;
            this.f1609c = 0;
            this.f1610d = 0;
            this.f1611e = 0;
            this.f1612f = true;
            this.f1613g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f1592e = clsArr;
        f1593f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1596c = context;
        Object[] objArr = {context};
        this.f1594a = objArr;
        this.f1595b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        while (!z2) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z3 && name2.equals(str)) {
                        z3 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC0073b abstractC0073b = bVar.f1601A;
                            if (abstractC0073b == null || !abstractC0073b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z2 = true;
                    }
                }
            } else if (!z3) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z3 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f1597d == null) {
            this.f1597d = a(this.f1596c);
        }
        return this.f1597d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i2, Menu menu) {
        if (!(menu instanceof InterfaceMenuC0663a)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z2 = false;
        try {
            try {
                layout = this.f1596c.getResources().getLayout(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z2 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z2) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z2) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
