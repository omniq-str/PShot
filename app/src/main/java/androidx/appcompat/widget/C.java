package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import s.f;

/* loaded from: classes.dex */
class C {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1956a;

    /* renamed from: b, reason: collision with root package name */
    private X f1957b;

    /* renamed from: c, reason: collision with root package name */
    private X f1958c;

    /* renamed from: d, reason: collision with root package name */
    private X f1959d;

    /* renamed from: e, reason: collision with root package name */
    private X f1960e;

    /* renamed from: f, reason: collision with root package name */
    private X f1961f;

    /* renamed from: g, reason: collision with root package name */
    private X f1962g;

    /* renamed from: h, reason: collision with root package name */
    private X f1963h;

    /* renamed from: i, reason: collision with root package name */
    private final E f1964i;

    /* renamed from: j, reason: collision with root package name */
    private int f1965j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f1966k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f1967l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1968m;

    class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1969a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1970b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1971c;

        a(int i2, int i3, WeakReference weakReference) {
            this.f1969a = i2;
            this.f1970b = i3;
            this.f1971c = weakReference;
        }

        @Override // s.f.e
        /* renamed from: h */
        public void f(int i2) {
        }

        @Override // s.f.e
        /* renamed from: i */
        public void g(Typeface typeface) {
            int i2 = this.f1969a;
            if (i2 != -1) {
                typeface = e.a(typeface, i2, (this.f1970b & 2) != 0);
            }
            C.this.n(this.f1971c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1973a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1974b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1975c;

        b(TextView textView, Typeface typeface, int i2) {
            this.f1973a = textView;
            this.f1974b = typeface;
            this.f1975c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1973a.setTypeface(this.f1974b, this.f1975c);
        }
    }

    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i2, int i3, int i4, int i5) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
        }

        static void c(TextView textView, int[] iArr, int i2) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class e {
        static Typeface a(Typeface typeface, int i2, boolean z2) {
            return Typeface.create(typeface, i2, z2);
        }
    }

    C(TextView textView) {
        this.f1956a = textView;
        this.f1964i = new E(textView);
    }

    private void B(int i2, float f2) {
        this.f1964i.t(i2, f2);
    }

    private void C(Context context, Z z2) {
        String strN;
        this.f1965j = z2.j(d.j.q2, this.f1965j);
        int iJ = z2.j(d.j.s2, -1);
        this.f1966k = iJ;
        if (iJ != -1) {
            this.f1965j &= 2;
        }
        int i2 = d.j.r2;
        if (!z2.r(i2) && !z2.r(d.j.t2)) {
            int i3 = d.j.p2;
            if (z2.r(i3)) {
                this.f1968m = false;
                int iJ2 = z2.j(i3, 1);
                if (iJ2 == 1) {
                    this.f1967l = Typeface.SANS_SERIF;
                    return;
                } else if (iJ2 == 2) {
                    this.f1967l = Typeface.SERIF;
                    return;
                } else {
                    if (iJ2 != 3) {
                        return;
                    }
                    this.f1967l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1967l = null;
        int i4 = d.j.t2;
        if (z2.r(i4)) {
            i2 = i4;
        }
        int i5 = this.f1966k;
        int i6 = this.f1965j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = z2.i(i2, this.f1965j, new a(i5, i6, new WeakReference(this.f1956a)));
                if (typefaceI != null) {
                    if (this.f1966k != -1) {
                        this.f1967l = e.a(Typeface.create(typefaceI, 0), this.f1966k, (this.f1965j & 2) != 0);
                    } else {
                        this.f1967l = typefaceI;
                    }
                }
                this.f1968m = this.f1967l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1967l != null || (strN = z2.n(i2)) == null) {
            return;
        }
        if (this.f1966k != -1) {
            this.f1967l = e.a(Typeface.create(strN, 0), this.f1966k, (this.f1965j & 2) != 0);
        } else {
            this.f1967l = Typeface.create(strN, this.f1965j);
        }
    }

    private void a(Drawable drawable, X x2) {
        if (drawable == null || x2 == null) {
            return;
        }
        C0123k.i(drawable, x2, this.f1956a.getDrawableState());
    }

    private static X d(Context context, C0123k c0123k, int i2) {
        ColorStateList colorStateListF = c0123k.f(context, i2);
        if (colorStateListF == null) {
            return null;
        }
        X x2 = new X();
        x2.f2205d = true;
        x2.f2202a = colorStateListF;
        return x2;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1956a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1956a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1956a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1956a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1956a.getCompoundDrawables();
        TextView textView2 = this.f1956a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        X x2 = this.f1963h;
        this.f1957b = x2;
        this.f1958c = x2;
        this.f1959d = x2;
        this.f1960e = x2;
        this.f1961f = x2;
        this.f1962g = x2;
    }

    void A(int i2, float f2) {
        if (g0.f2295a || l()) {
            return;
        }
        B(i2, f2);
    }

    void b() {
        if (this.f1957b != null || this.f1958c != null || this.f1959d != null || this.f1960e != null) {
            Drawable[] compoundDrawables = this.f1956a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1957b);
            a(compoundDrawables[1], this.f1958c);
            a(compoundDrawables[2], this.f1959d);
            a(compoundDrawables[3], this.f1960e);
        }
        if (this.f1961f == null && this.f1962g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1956a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1961f);
        a(compoundDrawablesRelative[2], this.f1962g);
    }

    void c() {
        this.f1964i.a();
    }

    int e() {
        return this.f1964i.f();
    }

    int f() {
        return this.f1964i.g();
    }

    int g() {
        return this.f1964i.h();
    }

    int[] h() {
        return this.f1964i.i();
    }

    int i() {
        return this.f1964i.j();
    }

    ColorStateList j() {
        X x2 = this.f1963h;
        if (x2 != null) {
            return x2.f2202a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        X x2 = this.f1963h;
        if (x2 != null) {
            return x2.f2203b;
        }
        return null;
    }

    boolean l() {
        return this.f1964i.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m(android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1968m) {
            this.f1967l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1965j));
                } else {
                    textView.setTypeface(typeface, this.f1965j);
                }
            }
        }
    }

    void o(boolean z2, int i2, int i3, int i4, int i5) {
        if (g0.f2295a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i2) {
        String strN;
        Z zS = Z.s(context, i2, d.j.n2);
        int i3 = d.j.v2;
        if (zS.r(i3)) {
            s(zS.a(i3, false));
        }
        int i4 = d.j.o2;
        if (zS.r(i4) && zS.e(i4, -1) == 0) {
            this.f1956a.setTextSize(0, 0.0f);
        }
        C(context, zS);
        int i5 = d.j.u2;
        if (zS.r(i5) && (strN = zS.n(i5)) != null) {
            d.d(this.f1956a, strN);
        }
        zS.w();
        Typeface typeface = this.f1967l;
        if (typeface != null) {
            this.f1956a.setTypeface(typeface, this.f1965j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        D.a.e(editorInfo, textView.getText());
    }

    void s(boolean z2) {
        this.f1956a.setAllCaps(z2);
    }

    void t(int i2, int i3, int i4, int i5) {
        this.f1964i.p(i2, i3, i4, i5);
    }

    void u(int[] iArr, int i2) {
        this.f1964i.q(iArr, i2);
    }

    void v(int i2) {
        this.f1964i.r(i2);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1963h == null) {
            this.f1963h = new X();
        }
        X x2 = this.f1963h;
        x2.f2202a = colorStateList;
        x2.f2205d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1963h == null) {
            this.f1963h = new X();
        }
        X x2 = this.f1963h;
        x2.f2203b = mode;
        x2.f2204c = mode != null;
        z();
    }
}
