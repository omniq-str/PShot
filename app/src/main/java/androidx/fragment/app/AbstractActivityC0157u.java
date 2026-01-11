package androidx.fragment.app;

import B.InterfaceC0091u;
import B.InterfaceC0094x;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.f;
import androidx.savedstate.a;
import b.InterfaceC0168b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import q.AbstractC0559a;
import r.InterfaceC0589b;

/* renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0157u extends ComponentActivity implements AbstractC0559a.b {

    /* renamed from: w, reason: collision with root package name */
    boolean f3184w;

    /* renamed from: x, reason: collision with root package name */
    boolean f3185x;

    /* renamed from: u, reason: collision with root package name */
    final C0161y f3182u = C0161y.b(new a());

    /* renamed from: v, reason: collision with root package name */
    final androidx.lifecycle.l f3183v = new androidx.lifecycle.l(this);

    /* renamed from: y, reason: collision with root package name */
    boolean f3186y = true;

    /* renamed from: androidx.fragment.app.u$a */
    class a extends A implements InterfaceC0589b, r.c, q.i, q.j, androidx.lifecycle.B, androidx.activity.q, androidx.activity.result.e, O.d, N, InterfaceC0091u {
        public a() {
            super(AbstractActivityC0157u.this);
        }

        @Override // O.d
        public androidx.savedstate.a C() {
            return AbstractActivityC0157u.this.C();
        }

        @Override // androidx.lifecycle.B
        public androidx.lifecycle.A C0() {
            return AbstractActivityC0157u.this.C0();
        }

        @Override // B.InterfaceC0091u
        public void D0(InterfaceC0094x interfaceC0094x) {
            AbstractActivityC0157u.this.D0(interfaceC0094x);
        }

        @Override // q.i
        public void E(A.a aVar) {
            AbstractActivityC0157u.this.E(aVar);
        }

        @Override // q.j
        public void J(A.a aVar) {
            AbstractActivityC0157u.this.J(aVar);
        }

        @Override // r.InterfaceC0589b
        public void L0(A.a aVar) {
            AbstractActivityC0157u.this.L0(aVar);
        }

        @Override // B.InterfaceC0091u
        public void R(InterfaceC0094x interfaceC0094x) {
            AbstractActivityC0157u.this.R(interfaceC0094x);
        }

        @Override // androidx.activity.result.e
        public androidx.activity.result.d S() {
            return AbstractActivityC0157u.this.S();
        }

        @Override // androidx.lifecycle.k
        public androidx.lifecycle.f S0() {
            return AbstractActivityC0157u.this.f3183v;
        }

        @Override // r.c
        public void Z(A.a aVar) {
            AbstractActivityC0157u.this.Z(aVar);
        }

        @Override // androidx.fragment.app.N
        public void a(J j2, Fragment fragment) {
            AbstractActivityC0157u.this.O1(fragment);
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public View c(int i2) {
            return AbstractActivityC0157u.this.findViewById(i2);
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public boolean d() {
            Window window = AbstractActivityC0157u.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // q.i
        public void h0(A.a aVar) {
            AbstractActivityC0157u.this.h0(aVar);
        }

        @Override // androidx.fragment.app.A
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC0157u.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // q.j
        public void j0(A.a aVar) {
            AbstractActivityC0157u.this.j0(aVar);
        }

        @Override // androidx.fragment.app.A
        public LayoutInflater k() {
            return AbstractActivityC0157u.this.getLayoutInflater().cloneInContext(AbstractActivityC0157u.this);
        }

        @Override // r.c
        public void m0(A.a aVar) {
            AbstractActivityC0157u.this.m0(aVar);
        }

        @Override // androidx.fragment.app.A
        public void o() {
            p();
        }

        public void p() {
            AbstractActivityC0157u.this.w1();
        }

        @Override // androidx.fragment.app.A
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC0157u j() {
            return AbstractActivityC0157u.this;
        }

        @Override // androidx.activity.q
        public OnBackPressedDispatcher z() {
            return AbstractActivityC0157u.this.z();
        }

        @Override // r.InterfaceC0589b
        public void z0(A.a aVar) {
            AbstractActivityC0157u.this.z0(aVar);
        }
    }

    public AbstractActivityC0157u() {
        H1();
    }

    private void H1() {
        C().h("android:support:lifecycle", new a.c() { // from class: androidx.fragment.app.q
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return this.f3178a.I1();
            }
        });
        L0(new A.a() { // from class: androidx.fragment.app.r
            @Override // A.a
            public final void a(Object obj) {
                this.f3179a.J1((Configuration) obj);
            }
        });
        s1(new A.a() { // from class: androidx.fragment.app.s
            @Override // A.a
            public final void a(Object obj) {
                this.f3180a.K1((Intent) obj);
            }
        });
        r1(new InterfaceC0168b() { // from class: androidx.fragment.app.t
            @Override // b.InterfaceC0168b
            public final void a(Context context) {
                this.f3181a.L1(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle I1() {
        M1();
        this.f3183v.h(f.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(Configuration configuration) {
        this.f3182u.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(Intent intent) {
        this.f3182u.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1(Context context) {
        this.f3182u.a(null);
    }

    private static boolean N1(J j2, f.b bVar) {
        boolean zN1 = false;
        for (Fragment fragment : j2.z0()) {
            if (fragment != null) {
                if (fragment.Z() != null) {
                    zN1 |= N1(fragment.P(), bVar);
                }
                X x2 = fragment.f2785W;
                if (x2 != null && x2.S0().b().d(f.b.STARTED)) {
                    fragment.f2785W.f(bVar);
                    zN1 = true;
                }
                if (fragment.f2784V.b().d(f.b.STARTED)) {
                    fragment.f2784V.m(bVar);
                    zN1 = true;
                }
            }
        }
        return zN1;
    }

    final View F1(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3182u.n(view, str, context, attributeSet);
    }

    public J G1() {
        return this.f3182u.l();
    }

    void M1() {
        while (N1(G1(), f.b.CREATED)) {
        }
    }

    public void O1(Fragment fragment) {
    }

    protected void P1() {
        this.f3183v.h(f.a.ON_RESUME);
        this.f3182u.h();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (k1(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f3184w);
            printWriter.print(" mResumed=");
            printWriter.print(this.f3185x);
            printWriter.print(" mStopped=");
            printWriter.print(this.f3186y);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f3182u.l().a0(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        this.f3182u.m();
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3183v.h(f.a.ON_CREATE);
        this.f3182u.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewF1 = F1(view, str, context, attributeSet);
        return viewF1 == null ? super.onCreateView(view, str, context, attributeSet) : viewF1;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f3182u.f();
        this.f3183v.h(f.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            return this.f3182u.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f3185x = false;
        this.f3182u.g();
        this.f3183v.h(f.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        P1();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.f3182u.m();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f3182u.m();
        super.onResume();
        this.f3185x = true;
        this.f3182u.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f3182u.m();
        super.onStart();
        this.f3186y = false;
        if (!this.f3184w) {
            this.f3184w = true;
            this.f3182u.c();
        }
        this.f3182u.k();
        this.f3183v.h(f.a.ON_START);
        this.f3182u.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f3182u.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f3186y = true;
        M1();
        this.f3182u.j();
        this.f3183v.h(f.a.ON_STOP);
    }

    @Override // q.AbstractC0559a.b
    public final void u(int i2) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewF1 = F1(null, str, context, attributeSet);
        return viewF1 == null ? super.onCreateView(str, context, attributeSet) : viewF1;
    }
}
