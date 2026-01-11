package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import g.AbstractC0212a;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r.AbstractC0588a;
import u.AbstractC0649a;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: i, reason: collision with root package name */
    private static Q f2107i;

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap f2109a;

    /* renamed from: b, reason: collision with root package name */
    private k.i f2110b;

    /* renamed from: c, reason: collision with root package name */
    private k.j f2111c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f2112d = new WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f2113e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2114f;

    /* renamed from: g, reason: collision with root package name */
    private c f2115g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f2106h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final a f2108j = new a(6);

    private static class a extends k.h {
        public a(int i2) {
            super(i2);
        }

        private static int h(int i2, PorterDuff.Mode mode) {
            return ((i2 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter i(int i2, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(h(i2, mode)));
        }

        PorterDuffColorFilter j(int i2, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(h(i2, mode)), porterDuffColorFilter);
        }
    }

    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface c {
        Drawable a(Q q2, Context context, int i2);

        boolean b(Context context, int i2, Drawable drawable);

        ColorStateList c(Context context, int i2);

        boolean d(Context context, int i2, Drawable drawable);

        PorterDuff.Mode e(int i2);
    }

    private synchronized boolean a(Context context, long j2, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            k.f fVar = (k.f) this.f2112d.get(context);
            if (fVar == null) {
                fVar = new k.f();
                this.f2112d.put(context, fVar);
            }
            fVar.e(j2, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i2, ColorStateList colorStateList) {
        if (this.f2109a == null) {
            this.f2109a = new WeakHashMap();
        }
        k.j jVar = (k.j) this.f2109a.get(context);
        if (jVar == null) {
            jVar = new k.j();
            this.f2109a.put(context, jVar);
        }
        jVar.a(i2, colorStateList);
    }

    private void c(Context context) {
        if (this.f2114f) {
            return;
        }
        this.f2114f = true;
        Drawable drawableI = i(context, AbstractC0212a.f4798a);
        if (drawableI == null || !p(drawableI)) {
            this.f2114f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable e(Context context, int i2) throws Resources.NotFoundException {
        if (this.f2113e == null) {
            this.f2113e = new TypedValue();
        }
        TypedValue typedValue = this.f2113e;
        context.getResources().getValue(i2, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f2115g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i2);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized Q g() {
        try {
            if (f2107i == null) {
                Q q2 = new Q();
                f2107i = q2;
                o(q2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2107i;
    }

    private synchronized Drawable h(Context context, long j2) {
        k.f fVar = (k.f) this.f2112d.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fVar.c(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.f(j2);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterI;
        a aVar = f2108j;
        porterDuffColorFilterI = aVar.i(i2, mode);
        if (porterDuffColorFilterI == null) {
            porterDuffColorFilterI = new PorterDuffColorFilter(i2, mode);
            aVar.j(i2, mode, porterDuffColorFilterI);
        }
        return porterDuffColorFilterI;
    }

    private ColorStateList m(Context context, int i2) {
        k.j jVar;
        WeakHashMap weakHashMap = this.f2109a;
        if (weakHashMap == null || (jVar = (k.j) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) jVar.d(i2);
    }

    private static void o(Q q2) {
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof R.b) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i2) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        k.i iVar = this.f2110b;
        if (iVar == null || iVar.isEmpty()) {
            return null;
        }
        k.j jVar = this.f2111c;
        if (jVar != null) {
            String str = (String) jVar.d(i2);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f2110b.get(str) == null)) {
                return null;
            }
        } else {
            this.f2111c = new k.j();
        }
        if (this.f2113e == null) {
            this.f2113e = new TypedValue();
        }
        TypedValue typedValue = this.f2113e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2111c.a(i2, name);
                b bVar = (b) this.f2110b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableH == null) {
            this.f2111c.a(i2, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i2, boolean z2, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i2);
        if (colorStateListL != null) {
            Drawable drawableI = AbstractC0649a.i(drawable.mutate());
            AbstractC0649a.g(drawableI, colorStateListL);
            PorterDuff.Mode modeN = n(i2);
            if (modeN == null) {
                return drawableI;
            }
            AbstractC0649a.h(drawableI, modeN);
            return drawableI;
        }
        c cVar = this.f2115g;
        if ((cVar == null || !cVar.d(context, i2, drawable)) && !w(context, i2, drawable) && z2) {
            return null;
        }
        return drawable;
    }

    static void v(Drawable drawable, X x2, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = x2.f2205d;
        if (z2 || x2.f2204c) {
            drawable.setColorFilter(f(z2 ? x2.f2202a : null, x2.f2204c ? x2.f2203b : f2106h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i2) {
        return j(context, i2, false);
    }

    synchronized Drawable j(Context context, int i2, boolean z2) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i2);
            if (drawableQ == null) {
                drawableQ = e(context, i2);
            }
            if (drawableQ == null) {
                drawableQ = AbstractC0588a.d(context, i2);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i2, z2, drawableQ);
            }
            if (drawableQ != null) {
                I.a(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i2) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i2);
        if (colorStateListM == null) {
            c cVar = this.f2115g;
            colorStateListM = cVar == null ? null : cVar.c(context, i2);
            if (colorStateListM != null) {
                b(context, i2, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i2) {
        c cVar = this.f2115g;
        if (cVar == null) {
            return null;
        }
        return cVar.e(i2);
    }

    public synchronized void r(Context context) {
        k.f fVar = (k.f) this.f2112d.get(context);
        if (fVar != null) {
            fVar.a();
        }
    }

    synchronized Drawable s(Context context, f0 f0Var, int i2) {
        try {
            Drawable drawableQ = q(context, i2);
            if (drawableQ == null) {
                drawableQ = f0Var.a(i2);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i2, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f2115g = cVar;
    }

    boolean w(Context context, int i2, Drawable drawable) {
        c cVar = this.f2115g;
        return cVar != null && cVar.b(context, i2, drawable);
    }
}
