package B;

import C.h;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p.AbstractC0376b;

/* renamed from: B.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0072a {

    /* renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f64c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f65a;

    /* renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f66b;

    /* renamed from: B.a$a, reason: collision with other inner class name */
    static final class C0000a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        final C0072a f67a;

        C0000a(C0072a c0072a) {
            this.f67a = c0072a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f67a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C.i iVarB = this.f67a.b(view);
            if (iVarB != null) {
                return (AccessibilityNodeProvider) iVarB.a();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f67a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C.h hVarX = C.h.X(accessibilityNodeInfo);
            hVarX.T(L.v(view));
            hVarX.R(L.u(view));
            hVarX.S(L.j(view));
            hVarX.V(L.r(view));
            this.f67a.g(view, hVarX);
            hVarX.c(accessibilityNodeInfo.getText(), view);
            List listC = C0072a.c(view);
            for (int i2 = 0; i2 < listC.size(); i2++) {
                hVarX.b((h.a) listC.get(i2));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f67a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f67a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
            return this.f67a.j(view, i2, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i2) {
            this.f67a.l(view, i2);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f67a.m(view, accessibilityEvent);
        }
    }

    public C0072a() {
        this(f64c);
    }

    static List c(View view) {
        List list = (List) view.getTag(AbstractC0376b.f6095H);
        return list == null ? Collections.emptyList() : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrL = C.h.l(view.createAccessibilityNodeInfo().getText());
            for (int i2 = 0; clickableSpanArrL != null && i2 < clickableSpanArrL.length; i2++) {
                if (clickableSpan.equals(clickableSpanArrL[i2])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i2, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(AbstractC0376b.f6096I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i2)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f65a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public C.i b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f65a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C.i(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f66b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f65a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, C.h hVar) {
        this.f65a.onInitializeAccessibilityNodeInfo(view, hVar.W());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f65a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f65a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i2, Bundle bundle) {
        List listC = c(view);
        boolean zPerformAccessibilityAction = false;
        int i3 = 0;
        while (true) {
            if (i3 >= listC.size()) {
                break;
            }
            h.a aVar = (h.a) listC.get(i3);
            if (aVar.a() == i2) {
                zPerformAccessibilityAction = aVar.c(view, bundle);
                break;
            }
            i3++;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f65a.performAccessibilityAction(view, i2, bundle);
        }
        return (zPerformAccessibilityAction || i2 != AbstractC0376b.f6106a || bundle == null) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i2) {
        this.f65a.sendAccessibilityEvent(view, i2);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f65a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0072a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f65a = accessibilityDelegate;
        this.f66b = new C0000a(this);
    }
}
