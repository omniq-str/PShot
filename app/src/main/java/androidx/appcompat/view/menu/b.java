package androidx.appcompat.view.menu;

import B.r;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.P;
import d.AbstractC0192d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: B, reason: collision with root package name */
    private static final int f1685B = d.g.f4576e;

    /* renamed from: A, reason: collision with root package name */
    boolean f1686A;

    /* renamed from: b, reason: collision with root package name */
    private final Context f1687b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1688c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1689d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1690e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1691f;

    /* renamed from: g, reason: collision with root package name */
    final Handler f1692g;

    /* renamed from: o, reason: collision with root package name */
    private View f1700o;

    /* renamed from: p, reason: collision with root package name */
    View f1701p;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1703r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1704s;

    /* renamed from: t, reason: collision with root package name */
    private int f1705t;

    /* renamed from: u, reason: collision with root package name */
    private int f1706u;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1708w;

    /* renamed from: x, reason: collision with root package name */
    private j.a f1709x;

    /* renamed from: y, reason: collision with root package name */
    ViewTreeObserver f1710y;

    /* renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1711z;

    /* renamed from: h, reason: collision with root package name */
    private final List f1693h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    final List f1694i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1695j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1696k = new ViewOnAttachStateChangeListenerC0023b();

    /* renamed from: l, reason: collision with root package name */
    private final O f1697l = new c();

    /* renamed from: m, reason: collision with root package name */
    private int f1698m = 0;

    /* renamed from: n, reason: collision with root package name */
    private int f1699n = 0;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1707v = false;

    /* renamed from: q, reason: collision with root package name */
    private int f1702q = D();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.b() || b.this.f1694i.size() <= 0 || ((d) b.this.f1694i.get(0)).f1719a.x()) {
                return;
            }
            View view = b.this.f1701p;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.f1694i.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f1719a.f();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0023b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0023b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f1710y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f1710y = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f1710y.removeGlobalOnLayoutListener(bVar.f1695j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements O {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f1715a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f1716b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f1717c;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f1715a = dVar;
                this.f1716b = menuItem;
                this.f1717c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f1715a;
                if (dVar != null) {
                    b.this.f1686A = true;
                    dVar.f1720b.e(false);
                    b.this.f1686A = false;
                }
                if (this.f1716b.isEnabled() && this.f1716b.hasSubMenu()) {
                    this.f1717c.M(this.f1716b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.O
        public void a(e eVar, MenuItem menuItem) {
            b.this.f1692g.removeCallbacksAndMessages(null);
            int size = b.this.f1694i.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                } else if (eVar == ((d) b.this.f1694i.get(i2)).f1720b) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return;
            }
            int i3 = i2 + 1;
            b.this.f1692g.postAtTime(new a(i3 < b.this.f1694i.size() ? (d) b.this.f1694i.get(i3) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.O
        public void h(e eVar, MenuItem menuItem) {
            b.this.f1692g.removeCallbacksAndMessages(eVar);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final P f1719a;

        /* renamed from: b, reason: collision with root package name */
        public final e f1720b;

        /* renamed from: c, reason: collision with root package name */
        public final int f1721c;

        public d(P p2, e eVar, int i2) {
            this.f1719a = p2;
            this.f1720b = eVar;
            this.f1721c = i2;
        }

        public ListView a() {
            return this.f1719a.k();
        }
    }

    public b(Context context, View view, int i2, int i3, boolean z2) {
        this.f1687b = context;
        this.f1700o = view;
        this.f1689d = i2;
        this.f1690e = i3;
        this.f1691f = z2;
        Resources resources = context.getResources();
        this.f1688c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC0192d.f4492b));
        this.f1692g = new Handler();
    }

    private int A(e eVar) {
        int size = this.f1694i.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (eVar == ((d) this.f1694i.get(i2)).f1720b) {
                return i2;
            }
        }
        return -1;
    }

    private MenuItem B(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = eVar.getItem(i2);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(dVar.f1720b, eVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            }
            if (menuItemB == dVar2.getItem(i2)) {
                break;
            }
            i2++;
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return this.f1700o.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int E(int i2) {
        List list = this.f1694i;
        ListView listViewA = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1701p.getWindowVisibleDisplayFrame(rect);
        return this.f1702q == 1 ? (iArr[0] + listViewA.getWidth()) + i2 > rect.right ? 0 : 1 : iArr[0] - i2 < 0 ? 1 : 0;
    }

    private void F(e eVar) {
        d dVar;
        View viewC;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1687b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f1691f, f1685B);
        if (!b() && this.f1707v) {
            dVar2.d(true);
        } else if (b()) {
            dVar2.d(h.x(eVar));
        }
        int iO = h.o(dVar2, null, this.f1687b, this.f1688c);
        P pZ = z();
        pZ.o(dVar2);
        pZ.B(iO);
        pZ.C(this.f1699n);
        if (this.f1694i.size() > 0) {
            List list = this.f1694i;
            dVar = (d) list.get(list.size() - 1);
            viewC = C(dVar, eVar);
        } else {
            dVar = null;
            viewC = null;
        }
        if (viewC != null) {
            pZ.Q(false);
            pZ.N(null);
            int iE = E(iO);
            boolean z2 = iE == 1;
            this.f1702q = iE;
            pZ.z(viewC);
            if ((this.f1699n & 5) != 5) {
                iO = z2 ? viewC.getWidth() : 0 - iO;
            } else if (!z2) {
                iO = 0 - viewC.getWidth();
            }
            pZ.c(iO);
            pZ.I(true);
            pZ.n(0);
        } else {
            if (this.f1703r) {
                pZ.c(this.f1705t);
            }
            if (this.f1704s) {
                pZ.n(this.f1706u);
            }
            pZ.D(n());
        }
        this.f1694i.add(new d(pZ, eVar, this.f1702q));
        pZ.f();
        ListView listViewK = pZ.k();
        listViewK.setOnKeyListener(this);
        if (dVar == null && this.f1708w && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(d.g.f4583l, (ViewGroup) listViewK, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewK.addHeaderView(frameLayout, null, false);
            pZ.f();
        }
    }

    private P z() {
        P p2 = new P(this.f1687b, null, this.f1689d, this.f1690e);
        p2.P(this.f1697l);
        p2.H(this);
        p2.G(this);
        p2.z(this.f1700o);
        p2.C(this.f1699n);
        p2.F(true);
        p2.E(2);
        return p2;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z2) {
        int iA = A(eVar);
        if (iA < 0) {
            return;
        }
        int i2 = iA + 1;
        if (i2 < this.f1694i.size()) {
            ((d) this.f1694i.get(i2)).f1720b.e(false);
        }
        d dVar = (d) this.f1694i.remove(iA);
        dVar.f1720b.P(this);
        if (this.f1686A) {
            dVar.f1719a.O(null);
            dVar.f1719a.A(0);
        }
        dVar.f1719a.dismiss();
        int size = this.f1694i.size();
        if (size > 0) {
            this.f1702q = ((d) this.f1694i.get(size - 1)).f1721c;
        } else {
            this.f1702q = D();
        }
        if (size != 0) {
            if (z2) {
                ((d) this.f1694i.get(0)).f1720b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f1709x;
        if (aVar != null) {
            aVar.a(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1710y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1710y.removeGlobalOnLayoutListener(this.f1695j);
            }
            this.f1710y = null;
        }
        this.f1701p.removeOnAttachStateChangeListener(this.f1696k);
        this.f1711z.onDismiss();
    }

    @Override // h.InterfaceC0231e
    public boolean b() {
        return this.f1694i.size() > 0 && ((d) this.f1694i.get(0)).f1719a.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // h.InterfaceC0231e
    public void dismiss() {
        int size = this.f1694i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f1694i.toArray(new d[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                d dVar = dVarArr[i2];
                if (dVar.f1719a.b()) {
                    dVar.f1719a.dismiss();
                }
            }
        }
    }

    @Override // h.InterfaceC0231e
    public void f() {
        if (b()) {
            return;
        }
        Iterator it = this.f1693h.iterator();
        while (it.hasNext()) {
            F((e) it.next());
        }
        this.f1693h.clear();
        View view = this.f1700o;
        this.f1701p = view;
        if (view != null) {
            boolean z2 = this.f1710y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1710y = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1695j);
            }
            this.f1701p.addOnAttachStateChangeListener(this.f1696k);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f1709x = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        for (d dVar : this.f1694i) {
            if (mVar == dVar.f1720b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        l(mVar);
        j.a aVar = this.f1709x;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z2) {
        Iterator it = this.f1694i.iterator();
        while (it.hasNext()) {
            h.y(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // h.InterfaceC0231e
    public ListView k() {
        if (this.f1694i.isEmpty()) {
            return null;
        }
        return ((d) this.f1694i.get(r1.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.h
    public void l(e eVar) {
        eVar.c(this, this.f1687b);
        if (b()) {
            F(eVar);
        } else {
            this.f1693h.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f1694i.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f1694i.get(i2);
            if (!dVar.f1719a.b()) {
                break;
            } else {
                i2++;
            }
        }
        if (dVar != null) {
            dVar.f1720b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(View view) {
        if (this.f1700o != view) {
            this.f1700o = view;
            this.f1699n = r.a(this.f1698m, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z2) {
        this.f1707v = z2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i2) {
        if (this.f1698m != i2) {
            this.f1698m = i2;
            this.f1699n = r.a(i2, this.f1700o.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i2) {
        this.f1703r = true;
        this.f1705t = i2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f1711z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z2) {
        this.f1708w = z2;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i2) {
        this.f1704s = true;
        this.f1706u = i2;
    }
}
