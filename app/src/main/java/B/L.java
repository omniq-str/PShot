package B;

import B.C0072a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import p.AbstractC0376b;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    private static WeakHashMap f15a;

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f16b = {AbstractC0376b.f6107b, AbstractC0376b.f6108c, AbstractC0376b.f6119n, AbstractC0376b.f6130y, AbstractC0376b.f6089B, AbstractC0376b.f6090C, AbstractC0376b.f6091D, AbstractC0376b.f6092E, AbstractC0376b.f6093F, AbstractC0376b.f6094G, AbstractC0376b.f6109d, AbstractC0376b.f6110e, AbstractC0376b.f6111f, AbstractC0376b.f6112g, AbstractC0376b.f6113h, AbstractC0376b.f6114i, AbstractC0376b.f6115j, AbstractC0376b.f6116k, AbstractC0376b.f6117l, AbstractC0376b.f6118m, AbstractC0376b.f6120o, AbstractC0376b.f6121p, AbstractC0376b.f6122q, AbstractC0376b.f6123r, AbstractC0376b.f6124s, AbstractC0376b.f6125t, AbstractC0376b.f6126u, AbstractC0376b.f6127v, AbstractC0376b.f6128w, AbstractC0376b.f6129x, AbstractC0376b.f6131z, AbstractC0376b.f6088A};

    /* renamed from: c, reason: collision with root package name */
    private static final F f17c = new F() { // from class: B.K
        @Override // B.F
        public final C0075d a(C0075d c0075d) {
            return L.w(c0075d);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final e f18d = new e();

    class a extends f {
        a(int i2, Class cls, int i3) {
            super(i2, cls, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(j.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            j.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f {
        b(int i2, Class cls, int i3, int i4) {
            super(i2, cls, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return j.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            j.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f {
        c(int i2, Class cls, int i3, int i4) {
            super(i2, cls, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.c(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f {
        d(int i2, Class cls, int i3) {
            super(i2, cls, i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(j.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            j.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // B.L.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private final WeakHashMap f19a = new WeakHashMap();

        e() {
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f19a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                b(view);
            }
        }

        void c(View view) {
            this.f19a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            d(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f20a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f21b;

        /* renamed from: c, reason: collision with root package name */
        private final int f22c;

        /* renamed from: d, reason: collision with root package name */
        private final int f23d;

        f(int i2, Class cls, int i3) {
            this(i2, cls, 0, i3);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f22c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.f20a);
            if (this.f21b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                L.g(view);
                view.setTag(this.f20a, obj);
                L.x(view, this.f23d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i2, Class cls, int i3, int i4) {
            this.f20a = i2;
            this.f21b = cls;
            this.f23d = i3;
            this.f22c = i4;
        }
    }

    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return S.f32b ? S.c(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            Z f24a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f25b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ D f26c;

            a(View view, D d2) {
                this.f25b = view;
                this.f26c = d2;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                Z zV = Z.v(windowInsets, view);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 30) {
                    h.a(windowInsets, this.f25b);
                    if (zV.equals(this.f24a)) {
                        return this.f26c.a(view, zV).t();
                    }
                }
                this.f24a = zV;
                Z zA = this.f26c.a(view, zV);
                if (i2 >= 30) {
                    return zA.t();
                }
                L.E(view);
                return zA.t();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(AbstractC0376b.f6105R);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static Z b(View view, Z z2, Rect rect) {
            WindowInsets windowInsetsT = z2.t();
            if (windowInsetsT != null) {
                return Z.v(view.computeSystemWindowInsets(windowInsetsT, rect), view);
            }
            rect.setEmpty();
            return z2;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static String e(View view) {
            return view.getTransitionName();
        }

        static void f(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void g(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void h(View view, float f2) {
            view.setElevation(f2);
        }

        static void i(View view, D d2) {
            a aVar = d2 != null ? new a(view, d2) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(AbstractC0376b.f6100M, aVar);
            }
            if (view.getTag(AbstractC0376b.f6099L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(AbstractC0376b.f6105R));
            }
        }

        static void j(View view, String str) {
            view.setTransitionName(str);
        }

        static void k(View view) {
            view.stopNestedScroll();
        }
    }

    private static class i {
        public static Z a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            Z zU = Z.u(rootWindowInsets);
            zU.r(zU);
            zU.d(view.getRootView());
            return zU;
        }

        static void b(View view, int i2, int i3) {
            view.setScrollIndicators(i2, i3);
        }
    }

    static class j {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z2) {
            view.setAccessibilityHeading(z2);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z2) {
            view.setScreenReaderFocusable(z2);
        }
    }

    private static class k {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    private static class l {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        static void c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class m {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C0075d b(View view, C0075d c0075d) {
            ContentInfo contentInfoF = c0075d.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? c0075d : C0075d.g(contentInfoPerformReceiveContent);
        }
    }

    public static C0075d A(View view, C0075d c0075d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0075d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return m.b(view, c0075d);
        }
        E e2 = (E) view.getTag(AbstractC0376b.f6101N);
        if (e2 == null) {
            return m(view).a(c0075d);
        }
        C0075d c0075dA = e2.a(view, c0075d);
        if (c0075dA == null) {
            return null;
        }
        return m(view).a(c0075dA);
    }

    public static void B(View view) {
        view.postInvalidateOnAnimation();
    }

    public static void C(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void D(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    public static void E(View view) {
        g.c(view);
    }

    public static void F(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        k.b(view, context, iArr, attributeSet, typedArray, i2, i3);
    }

    private static f G() {
        return new a(AbstractC0376b.f6103P, Boolean.class, 28);
    }

    public static void H(View view, C0072a c0072a) {
        if (c0072a == null && (i(view) instanceof C0072a.C0000a)) {
            c0072a = new C0072a();
        }
        N(view);
        view.setAccessibilityDelegate(c0072a == null ? null : c0072a.d());
    }

    public static void I(View view, CharSequence charSequence) {
        z().f(view, charSequence);
        if (charSequence != null) {
            f18d.a(view);
        } else {
            f18d.c(view);
        }
    }

    public static void J(View view, ColorStateList colorStateList) {
        h.f(view, colorStateList);
    }

    public static void K(View view, PorterDuff.Mode mode) {
        h.g(view, mode);
    }

    public static void L(View view, float f2) {
        h.h(view, f2);
    }

    public static void M(View view, int i2) {
        view.setImportantForAccessibility(i2);
    }

    private static void N(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static void O(View view, D d2) {
        h.i(view, d2);
    }

    public static void P(View view, int i2, int i3) {
        i.b(view, i2, i3);
    }

    public static void Q(View view, String str) {
        h.j(view, str);
    }

    private static f R() {
        return new c(AbstractC0376b.f6104Q, CharSequence.class, 64, 30);
    }

    public static void S(View view) {
        h.k(view);
    }

    private static f b() {
        return new d(AbstractC0376b.f6097J, Boolean.class, 28);
    }

    public static V c(View view) {
        if (f15a == null) {
            f15a = new WeakHashMap();
        }
        V v2 = (V) f15a.get(view);
        if (v2 != null) {
            return v2;
        }
        V v3 = new V(view);
        f15a.put(view, v3);
        return v3;
    }

    public static Z d(View view, Z z2, Rect rect) {
        return h.b(view, z2, rect);
    }

    public static Z e(View view, Z z2) {
        int i2 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsT = z2.t();
        if (windowInsetsT != null) {
            WindowInsets windowInsetsA = i2 >= 30 ? l.a(view, windowInsetsT) : g.a(view, windowInsetsT);
            if (!windowInsetsA.equals(windowInsetsT)) {
                return Z.v(windowInsetsA, view);
            }
        }
        return z2;
    }

    static boolean f(View view, KeyEvent keyEvent) {
        return false;
    }

    static void g(View view) {
        C0072a c0072aH = h(view);
        if (c0072aH == null) {
            c0072aH = new C0072a();
        }
        H(view, c0072aH);
    }

    public static C0072a h(View view) {
        View.AccessibilityDelegate accessibilityDelegateI = i(view);
        if (accessibilityDelegateI == null) {
            return null;
        }
        return accessibilityDelegateI instanceof C0072a.C0000a ? ((C0072a.C0000a) accessibilityDelegateI).f67a : new C0072a(accessibilityDelegateI);
    }

    private static View.AccessibilityDelegate i(View view) {
        return k.a(view);
    }

    public static CharSequence j(View view) {
        return (CharSequence) z().e(view);
    }

    public static ColorStateList k(View view) {
        return h.c(view);
    }

    public static PorterDuff.Mode l(View view) {
        return h.d(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static F m(View view) {
        return view instanceof F ? (F) view : f17c;
    }

    public static int n(View view) {
        return view.getImportantForAccessibility();
    }

    public static int o(View view) {
        return view.getMinimumHeight();
    }

    public static String[] p(View view) {
        return Build.VERSION.SDK_INT >= 31 ? m.a(view) : (String[]) view.getTag(AbstractC0376b.f6102O);
    }

    public static Z q(View view) {
        return i.a(view);
    }

    public static CharSequence r(View view) {
        return (CharSequence) R().e(view);
    }

    public static String s(View view) {
        return h.e(view);
    }

    public static int t(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static boolean u(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean v(View view) {
        Boolean bool = (Boolean) G().e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C0075d w(C0075d c0075d) {
        return c0075d;
    }

    static void x(View view, int i2) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z2 = j(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z2 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i2);
                if (z2) {
                    accessibilityEventObtain.getText().add(j(view));
                    N(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i2 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i2);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(j(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                }
            }
        }
    }

    public static Z y(View view, Z z2) {
        WindowInsets windowInsetsT = z2.t();
        if (windowInsetsT != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsT);
            if (!windowInsetsB.equals(windowInsetsT)) {
                return Z.v(windowInsetsB, view);
            }
        }
        return z2;
    }

    private static f z() {
        return new b(AbstractC0376b.f6098K, CharSequence.class, 8, 28);
    }
}
