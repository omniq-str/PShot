package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0152o extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: f0, reason: collision with root package name */
    private Handler f3155f0;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f3164o0;

    /* renamed from: q0, reason: collision with root package name */
    private Dialog f3166q0;

    /* renamed from: r0, reason: collision with root package name */
    private boolean f3167r0;

    /* renamed from: s0, reason: collision with root package name */
    private boolean f3168s0;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f3169t0;

    /* renamed from: g0, reason: collision with root package name */
    private Runnable f3156g0 = new a();

    /* renamed from: h0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f3157h0 = new b();

    /* renamed from: i0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f3158i0 = new c();

    /* renamed from: j0, reason: collision with root package name */
    private int f3159j0 = 0;

    /* renamed from: k0, reason: collision with root package name */
    private int f3160k0 = 0;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f3161l0 = true;

    /* renamed from: m0, reason: collision with root package name */
    private boolean f3162m0 = true;

    /* renamed from: n0, reason: collision with root package name */
    private int f3163n0 = -1;

    /* renamed from: p0, reason: collision with root package name */
    private androidx.lifecycle.p f3165p0 = new d();

    /* renamed from: u0, reason: collision with root package name */
    private boolean f3170u0 = false;

    /* renamed from: androidx.fragment.app.o$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC0152o.this.f3158i0.onDismiss(DialogInterfaceOnCancelListenerC0152o.this.f3166q0);
        }
    }

    /* renamed from: androidx.fragment.app.o$b */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0152o.this.f3166q0 != null) {
                DialogInterfaceOnCancelListenerC0152o dialogInterfaceOnCancelListenerC0152o = DialogInterfaceOnCancelListenerC0152o.this;
                dialogInterfaceOnCancelListenerC0152o.onCancel(dialogInterfaceOnCancelListenerC0152o.f3166q0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.o$c */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0152o.this.f3166q0 != null) {
                DialogInterfaceOnCancelListenerC0152o dialogInterfaceOnCancelListenerC0152o = DialogInterfaceOnCancelListenerC0152o.this;
                dialogInterfaceOnCancelListenerC0152o.onDismiss(dialogInterfaceOnCancelListenerC0152o.f3166q0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.o$d */
    class d implements androidx.lifecycle.p {
        d() {
        }

        @Override // androidx.lifecycle.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.lifecycle.k kVar) {
            if (kVar == null || !DialogInterfaceOnCancelListenerC0152o.this.f3162m0) {
                return;
            }
            View viewQ1 = DialogInterfaceOnCancelListenerC0152o.this.Q1();
            if (viewQ1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC0152o.this.f3166q0 != null) {
                if (J.N0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC0152o.this.f3166q0);
                }
                DialogInterfaceOnCancelListenerC0152o.this.f3166q0.setContentView(viewQ1);
            }
        }
    }

    /* renamed from: androidx.fragment.app.o$e */
    class e extends AbstractC0159w {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0159w f3175a;

        e(AbstractC0159w abstractC0159w) {
            this.f3175a = abstractC0159w;
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public View c(int i2) {
            return this.f3175a.d() ? this.f3175a.c(i2) : DialogInterfaceOnCancelListenerC0152o.this.t2(i2);
        }

        @Override // androidx.fragment.app.AbstractC0159w
        public boolean d() {
            return this.f3175a.d() || DialogInterfaceOnCancelListenerC0152o.this.u2();
        }
    }

    private void p2(boolean z2, boolean z3, boolean z4) {
        if (this.f3168s0) {
            return;
        }
        this.f3168s0 = true;
        this.f3169t0 = false;
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f3166q0.dismiss();
            if (!z3) {
                if (Looper.myLooper() == this.f3155f0.getLooper()) {
                    onDismiss(this.f3166q0);
                } else {
                    this.f3155f0.post(this.f3156g0);
                }
            }
        }
        this.f3167r0 = true;
        if (this.f3163n0 >= 0) {
            if (z4) {
                e0().k1(this.f3163n0, 1);
            } else {
                e0().i1(this.f3163n0, 1, z2);
            }
            this.f3163n0 = -1;
            return;
        }
        T tR = e0().r();
        tR.p(true);
        tR.m(this);
        if (z4) {
            tR.i();
        } else if (z2) {
            tR.h();
        } else {
            tR.g();
        }
    }

    private void v2(Bundle bundle) {
        if (this.f3162m0 && !this.f3170u0) {
            try {
                this.f3164o0 = true;
                Dialog dialogS2 = s2(bundle);
                this.f3166q0 = dialogS2;
                if (this.f3162m0) {
                    w2(dialogS2, this.f3159j0);
                    Context contextQ = Q();
                    if (contextQ instanceof Activity) {
                        this.f3166q0.setOwnerActivity((Activity) contextQ);
                    }
                    this.f3166q0.setCancelable(this.f3161l0);
                    this.f3166q0.setOnCancelListener(this.f3157h0);
                    this.f3166q0.setOnDismissListener(this.f3158i0);
                    this.f3170u0 = true;
                } else {
                    this.f3166q0 = null;
                }
                this.f3164o0 = false;
            } catch (Throwable th) {
                this.f3164o0 = false;
                throw th;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    AbstractC0159w G() {
        return new e(super.G());
    }

    @Override // androidx.fragment.app.Fragment
    public void G0(Bundle bundle) {
        super.G0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void J0(Context context) {
        super.J0(context);
        t0().e(this.f3165p0);
        if (this.f3169t0) {
            return;
        }
        this.f3168s0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        this.f3155f0 = new Handler();
        this.f3162m0 = this.f2763A == 0;
        if (bundle != null) {
            this.f3159j0 = bundle.getInt("android:style", 0);
            this.f3160k0 = bundle.getInt("android:theme", 0);
            this.f3161l0 = bundle.getBoolean("android:cancelable", true);
            this.f3162m0 = bundle.getBoolean("android:showsDialog", this.f3162m0);
            this.f3163n0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        super.U0();
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            this.f3167r0 = true;
            dialog.setOnDismissListener(null);
            this.f3166q0.dismiss();
            if (!this.f3168s0) {
                onDismiss(this.f3166q0);
            }
            this.f3166q0 = null;
            this.f3170u0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        if (!this.f3169t0 && !this.f3168s0) {
            this.f3168s0 = true;
        }
        t0().h(this.f3165p0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater W0(Bundle bundle) {
        LayoutInflater layoutInflaterW0 = super.W0(bundle);
        if (this.f3162m0 && !this.f3164o0) {
            v2(bundle);
            if (J.N0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f3166q0;
            return dialog != null ? layoutInflaterW0.cloneInContext(dialog.getContext()) : layoutInflaterW0;
        }
        if (J.N0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (this.f3162m0) {
                Log.d("FragmentManager", "mCreatingDialog = true: " + str);
            } else {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
            }
        }
        return layoutInflaterW0;
    }

    @Override // androidx.fragment.app.Fragment
    public void j1(Bundle bundle) {
        super.j1(bundle);
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i2 = this.f3159j0;
        if (i2 != 0) {
            bundle.putInt("android:style", i2);
        }
        int i3 = this.f3160k0;
        if (i3 != 0) {
            bundle.putInt("android:theme", i3);
        }
        boolean z2 = this.f3161l0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z3 = this.f3162m0;
        if (!z3) {
            bundle.putBoolean("android:showsDialog", z3);
        }
        int i4 = this.f3163n0;
        if (i4 != -1) {
            bundle.putInt("android:backStackId", i4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void k1() {
        super.k1();
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            this.f3167r0 = false;
            dialog.show();
            View decorView = this.f3166q0.getWindow().getDecorView();
            androidx.lifecycle.C.a(decorView, this);
            androidx.lifecycle.D.a(decorView, this);
            O.e.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(Bundle bundle) {
        Bundle bundle2;
        super.n1(bundle);
        if (this.f3166q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f3166q0.onRestoreInstanceState(bundle2);
    }

    public void o2() {
        p2(false, false, false);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f3167r0) {
            return;
        }
        if (J.N0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        p2(true, true, false);
    }

    public Dialog q2() {
        return this.f3166q0;
    }

    public int r2() {
        return this.f3160k0;
    }

    public Dialog s2(Bundle bundle) {
        if (J.N0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.activity.k(P1(), r2());
    }

    View t2(int i2) {
        Dialog dialog = this.f3166q0;
        if (dialog != null) {
            return dialog.findViewById(i2);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    void u1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.u1(layoutInflater, viewGroup, bundle);
        if (this.f2773K != null || this.f3166q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f3166q0.onRestoreInstanceState(bundle2);
    }

    boolean u2() {
        return this.f3170u0;
    }

    public void w2(Dialog dialog, int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void x2(J j2, String str) {
        this.f3168s0 = false;
        this.f3169t0 = true;
        T tR = j2.r();
        tR.p(true);
        tR.e(this, str);
        tR.g();
    }
}
