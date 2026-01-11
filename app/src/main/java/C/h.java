package C;

import C.k;
import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f131a;

    /* renamed from: b, reason: collision with root package name */
    public int f132b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f133c = -1;

    public static class a {

        /* renamed from: A, reason: collision with root package name */
        public static final a f134A;

        /* renamed from: B, reason: collision with root package name */
        public static final a f135B;

        /* renamed from: C, reason: collision with root package name */
        public static final a f136C;

        /* renamed from: D, reason: collision with root package name */
        public static final a f137D;

        /* renamed from: E, reason: collision with root package name */
        public static final a f138E;

        /* renamed from: F, reason: collision with root package name */
        public static final a f139F;

        /* renamed from: G, reason: collision with root package name */
        public static final a f140G;

        /* renamed from: H, reason: collision with root package name */
        public static final a f141H;

        /* renamed from: I, reason: collision with root package name */
        public static final a f142I;

        /* renamed from: J, reason: collision with root package name */
        public static final a f143J;

        /* renamed from: K, reason: collision with root package name */
        public static final a f144K;

        /* renamed from: L, reason: collision with root package name */
        public static final a f145L;

        /* renamed from: M, reason: collision with root package name */
        public static final a f146M;

        /* renamed from: N, reason: collision with root package name */
        public static final a f147N;

        /* renamed from: O, reason: collision with root package name */
        public static final a f148O;

        /* renamed from: P, reason: collision with root package name */
        public static final a f149P;

        /* renamed from: Q, reason: collision with root package name */
        public static final a f150Q;

        /* renamed from: R, reason: collision with root package name */
        public static final a f151R;

        /* renamed from: S, reason: collision with root package name */
        public static final a f152S;

        /* renamed from: T, reason: collision with root package name */
        public static final a f153T;

        /* renamed from: U, reason: collision with root package name */
        public static final a f154U;

        /* renamed from: d, reason: collision with root package name */
        public static final a f155d = new a(1, null);

        /* renamed from: e, reason: collision with root package name */
        public static final a f156e = new a(2, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f157f = new a(4, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f158g = new a(8, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f159h = new a(16, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f160i = new a(32, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f161j = new a(64, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f162k = new a(128, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f163l = new a(256, null, k.b.class);

        /* renamed from: m, reason: collision with root package name */
        public static final a f164m = new a(512, null, k.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f165n = new a(1024, null, k.c.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f166o = new a(2048, null, k.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f167p = new a(4096, null);

        /* renamed from: q, reason: collision with root package name */
        public static final a f168q = new a(8192, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f169r = new a(16384, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f170s = new a(32768, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f171t = new a(65536, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f172u = new a(131072, null, k.g.class);

        /* renamed from: v, reason: collision with root package name */
        public static final a f173v = new a(262144, null);

        /* renamed from: w, reason: collision with root package name */
        public static final a f174w = new a(524288, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f175x = new a(1048576, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f176y = new a(2097152, null, k.h.class);

        /* renamed from: z, reason: collision with root package name */
        public static final a f177z;

        /* renamed from: a, reason: collision with root package name */
        final Object f178a;

        /* renamed from: b, reason: collision with root package name */
        private final int f179b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f180c;

        static {
            int i2 = Build.VERSION.SDK_INT;
            f177z = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f134A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, k.e.class);
            f135B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f136C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f137D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f138E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f139F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            f140G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            f141H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            f142I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            f143J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f144K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, k.f.class);
            f145L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, k.d.class);
            f146M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            f147N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            f148O = new a(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f149P = new a(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f150Q = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f151R = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f152S = new a(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f153T = new a(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f154U = new a(i2 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i2, CharSequence charSequence) {
            this(null, i2, charSequence, null, null);
        }

        public int a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f178a).getId();
        }

        public CharSequence b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f178a).getLabel();
        }

        public boolean c(View view, Bundle bundle) {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f178a;
            return obj2 == null ? aVar.f178a == null : obj2.equals(aVar.f178a);
        }

        public int hashCode() {
            Object obj = this.f178a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strF = h.f(this.f179b);
            if (strF.equals("ACTION_UNKNOWN") && b() != null) {
                strF = b().toString();
            }
            sb.append(strF);
            return sb.toString();
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i2, CharSequence charSequence, Class cls) {
            this(null, i2, charSequence, null, cls);
        }

        a(Object obj, int i2, CharSequence charSequence, k kVar, Class cls) {
            this.f179b = i2;
            if (obj == null) {
                this.f178a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
            } else {
                this.f178a = obj;
            }
            this.f180c = cls;
        }
    }

    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    private h(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f131a = accessibilityNodeInfo;
    }

    public static h X(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new h(accessibilityNodeInfo);
    }

    private List d(String str) {
        ArrayList<Integer> integerArrayList = this.f131a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f131a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String f(int i2) {
        if (i2 == 1) {
            return "ACTION_FOCUS";
        }
        if (i2 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i2) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i2) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i2) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i2) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean g(int i2) {
        Bundle bundleP = p();
        return bundleP != null && (bundleP.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i2) == i2;
    }

    public static ClickableSpan[] l(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private boolean x() {
        return !d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public boolean A() {
        return this.f131a.isChecked();
    }

    public boolean B() {
        return this.f131a.isClickable();
    }

    public boolean C() {
        return this.f131a.isContextClickable();
    }

    public boolean D() {
        return this.f131a.isEnabled();
    }

    public boolean E() {
        return this.f131a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public boolean F() {
        return this.f131a.isFocusable();
    }

    public boolean G() {
        return this.f131a.isFocused();
    }

    public boolean H() {
        return g(67108864);
    }

    public boolean I() {
        return this.f131a.isImportantForAccessibility();
    }

    public boolean J() {
        return this.f131a.isLongClickable();
    }

    public boolean K() {
        return this.f131a.isPassword();
    }

    public boolean L() {
        return this.f131a.isScrollable();
    }

    public boolean M() {
        return this.f131a.isSelected();
    }

    public boolean N() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f131a) : g(8388608);
    }

    public boolean O() {
        return this.f131a.isVisibleToUser();
    }

    public boolean P(int i2, Bundle bundle) {
        return this.f131a.performAction(i2, bundle);
    }

    public void Q(CharSequence charSequence) {
        this.f131a.setClassName(charSequence);
    }

    public void R(boolean z2) {
        this.f131a.setHeading(z2);
    }

    public void S(CharSequence charSequence) {
        this.f131a.setPaneTitle(charSequence);
    }

    public void T(boolean z2) {
        this.f131a.setScreenReaderFocusable(z2);
    }

    public void U(boolean z2) {
        this.f131a.setScrollable(z2);
    }

    public void V(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f131a, charSequence);
        } else {
            this.f131a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public AccessibilityNodeInfo W() {
        return this.f131a;
    }

    public void a(int i2) {
        this.f131a.addAction(i2);
    }

    public void b(a aVar) {
        this.f131a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f178a);
    }

    public void c(CharSequence charSequence, View view) {
    }

    public List e() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f131a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a(actionList.get(i2)));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f131a;
        if (accessibilityNodeInfo == null) {
            if (hVar.f131a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(hVar.f131a)) {
            return false;
        }
        return this.f133c == hVar.f133c && this.f132b == hVar.f132b;
    }

    public void h(Rect rect) {
        this.f131a.getBoundsInParent(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f131a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i(Rect rect) {
        this.f131a.getBoundsInScreen(rect);
    }

    public void j(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f131a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f131a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public CharSequence k() {
        return this.f131a.getClassName();
    }

    public CharSequence m() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f131a) : this.f131a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public CharSequence n() {
        return this.f131a.getContentDescription();
    }

    public CharSequence o() {
        return this.f131a.getError();
    }

    public Bundle p() {
        return this.f131a.getExtras();
    }

    public int q() {
        return this.f131a.getMaxTextLength();
    }

    public CharSequence r() {
        return this.f131a.getPackageName();
    }

    public CharSequence s() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f131a) : this.f131a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public CharSequence t() {
        if (!x()) {
            return this.f131a.getText();
        }
        List listD = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listD2 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listD3 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listD4 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f131a.getText(), 0, this.f131a.getText().length()));
        for (int i2 = 0; i2 < listD.size(); i2++) {
            spannableString.setSpan(new C.a(((Integer) listD4.get(i2)).intValue(), this, p().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listD.get(i2)).intValue(), ((Integer) listD2.get(i2)).intValue(), ((Integer) listD3.get(i2)).intValue());
        }
        return spannableString;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        h(rect);
        sb.append("; boundsInParent: " + rect);
        i(rect);
        sb.append("; boundsInScreen: " + rect);
        j(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(r());
        sb.append("; className: ");
        sb.append(k());
        sb.append("; text: ");
        sb.append(t());
        sb.append("; error: ");
        sb.append(o());
        sb.append("; maxTextLength: ");
        sb.append(q());
        sb.append("; stateDescription: ");
        sb.append(s());
        sb.append("; contentDescription: ");
        sb.append(n());
        sb.append("; tooltipText: ");
        sb.append(u());
        sb.append("; viewIdResName: ");
        sb.append(w());
        sb.append("; uniqueId: ");
        sb.append(v());
        sb.append("; checkable: ");
        sb.append(z());
        sb.append("; checked: ");
        sb.append(A());
        sb.append("; fieldRequired: ");
        sb.append(E());
        sb.append("; focusable: ");
        sb.append(F());
        sb.append("; focused: ");
        sb.append(G());
        sb.append("; selected: ");
        sb.append(M());
        sb.append("; clickable: ");
        sb.append(B());
        sb.append("; longClickable: ");
        sb.append(J());
        sb.append("; contextClickable: ");
        sb.append(C());
        sb.append("; enabled: ");
        sb.append(D());
        sb.append("; password: ");
        sb.append(K());
        sb.append("; scrollable: " + L());
        sb.append("; containerTitle: ");
        sb.append(m());
        sb.append("; granularScrollingSupported: ");
        sb.append(H());
        sb.append("; importantForAccessibility: ");
        sb.append(I());
        sb.append("; visible: ");
        sb.append(O());
        sb.append("; isTextSelectable: ");
        sb.append(N());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(y());
        sb.append("; [");
        List listE = e();
        for (int i2 = 0; i2 < listE.size(); i2++) {
            a aVar = (a) listE.get(i2);
            String strF = f(aVar.a());
            if (strF.equals("ACTION_UNKNOWN") && aVar.b() != null) {
                strF = aVar.b().toString();
            }
            sb.append(strF);
            if (i2 != listE.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.f131a.getTooltipText();
    }

    public String v() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f131a) : this.f131a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public String w() {
        return this.f131a.getViewIdResourceName();
    }

    public boolean y() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f131a) : g(64);
    }

    public boolean z() {
        return this.f131a.isCheckable();
    }
}
