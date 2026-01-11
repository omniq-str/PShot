package n0;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractActivityC0157u;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.ThemeButtonRoundedRect;
import com.riseupgames.proshot2.activities.AboutPageActivity;
import com.riseupgames.proshot2.activities.CustomizeActivity;
import com.riseupgames.proshot2.activities.MainActivity;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import q0.AbstractC0571h;
import q0.AbstractC0578o;
import q0.C0563B;
import q0.C0569f;
import q0.T;

/* loaded from: classes.dex */
public class S extends FrameLayout {

    /* renamed from: A, reason: collision with root package name */
    Button f5449A;

    /* renamed from: B, reason: collision with root package name */
    Button f5450B;

    /* renamed from: C, reason: collision with root package name */
    Button f5451C;

    /* renamed from: D, reason: collision with root package name */
    TextView f5452D;

    /* renamed from: E, reason: collision with root package name */
    ThemeButtonRoundedRect f5453E;

    /* renamed from: F, reason: collision with root package name */
    ThemeButtonRoundedRect f5454F;

    /* renamed from: G, reason: collision with root package name */
    ThemeButtonRoundedRect f5455G;

    /* renamed from: H, reason: collision with root package name */
    ThemeButtonRoundedRect f5456H;

    /* renamed from: I, reason: collision with root package name */
    ThemeButtonRoundedRect f5457I;

    /* renamed from: J, reason: collision with root package name */
    ThemeButtonRoundedRect f5458J;

    /* renamed from: K, reason: collision with root package name */
    ThemeButtonRoundedRect f5459K;

    /* renamed from: L, reason: collision with root package name */
    ThemeButtonRoundedRect f5460L;

    /* renamed from: M, reason: collision with root package name */
    ThemeButtonRoundedRect f5461M;

    /* renamed from: N, reason: collision with root package name */
    ThemeButtonRoundedRect f5462N;

    /* renamed from: O, reason: collision with root package name */
    ThemeButtonRoundedRect f5463O;

    /* renamed from: P, reason: collision with root package name */
    ThemeButtonRoundedRect f5464P;

    /* renamed from: Q, reason: collision with root package name */
    ThemeButtonRoundedRect f5465Q;

    /* renamed from: R, reason: collision with root package name */
    ThemeButtonRoundedRect f5466R;

    /* renamed from: S, reason: collision with root package name */
    ThemeButtonRoundedRect f5467S;

    /* renamed from: T, reason: collision with root package name */
    ThemeButtonRoundedRect f5468T;

    /* renamed from: U, reason: collision with root package name */
    ThemeButtonRoundedRect f5469U;

    /* renamed from: V, reason: collision with root package name */
    ThemeButtonRoundedRect f5470V;

    /* renamed from: W, reason: collision with root package name */
    ThemeButtonRoundedRect f5471W;

    /* renamed from: a, reason: collision with root package name */
    Context f5472a;

    /* renamed from: a0, reason: collision with root package name */
    ThemeButtonRoundedRect f5473a0;

    /* renamed from: b, reason: collision with root package name */
    private b f5474b;

    /* renamed from: b0, reason: collision with root package name */
    ImageView f5475b0;

    /* renamed from: c, reason: collision with root package name */
    private C0563B f5476c;

    /* renamed from: c0, reason: collision with root package name */
    ImageView f5477c0;

    /* renamed from: d, reason: collision with root package name */
    ConstraintLayout f5478d;

    /* renamed from: d0, reason: collision with root package name */
    FrameLayout f5479d0;

    /* renamed from: e, reason: collision with root package name */
    FrameLayout f5480e;

    /* renamed from: e0, reason: collision with root package name */
    TextView f5481e0;

    /* renamed from: f, reason: collision with root package name */
    Button f5482f;

    /* renamed from: f0, reason: collision with root package name */
    View f5483f0;

    /* renamed from: g, reason: collision with root package name */
    FrameLayout f5484g;

    /* renamed from: g0, reason: collision with root package name */
    View f5485g0;

    /* renamed from: h, reason: collision with root package name */
    TextView f5486h;

    /* renamed from: h0, reason: collision with root package name */
    View f5487h0;

    /* renamed from: i, reason: collision with root package name */
    TextView f5488i;

    /* renamed from: i0, reason: collision with root package name */
    View f5489i0;

    /* renamed from: j, reason: collision with root package name */
    FrameLayout f5490j;

    /* renamed from: j0, reason: collision with root package name */
    View f5491j0;

    /* renamed from: k, reason: collision with root package name */
    Button f5492k;

    /* renamed from: k0, reason: collision with root package name */
    boolean f5493k0;

    /* renamed from: l, reason: collision with root package name */
    FrameLayout f5494l;

    /* renamed from: l0, reason: collision with root package name */
    Date f5495l0;

    /* renamed from: m, reason: collision with root package name */
    FrameLayout f5496m;

    /* renamed from: m0, reason: collision with root package name */
    int f5497m0;

    /* renamed from: n, reason: collision with root package name */
    FrameLayout f5498n;

    /* renamed from: n0, reason: collision with root package name */
    int f5499n0;

    /* renamed from: o, reason: collision with root package name */
    TextView f5500o;

    /* renamed from: p, reason: collision with root package name */
    TextView f5501p;

    /* renamed from: q, reason: collision with root package name */
    FrameLayout f5502q;

    /* renamed from: r, reason: collision with root package name */
    FrameLayout f5503r;

    /* renamed from: s, reason: collision with root package name */
    LinearLayout f5504s;

    /* renamed from: t, reason: collision with root package name */
    TextView f5505t;

    /* renamed from: u, reason: collision with root package name */
    View f5506u;

    /* renamed from: v, reason: collision with root package name */
    View f5507v;

    /* renamed from: w, reason: collision with root package name */
    TextView f5508w;

    /* renamed from: x, reason: collision with root package name */
    TextView f5509x;

    /* renamed from: y, reason: collision with root package name */
    Button f5510y;

    /* renamed from: z, reason: collision with root package name */
    Button f5511z;

    class a implements T.n.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            S.this.f5504s.performClick();
        }

        @Override // q0.T.n.a
        public void b() {
            new Handler().post(new Runnable() { // from class: n0.Q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5448a.d();
                }
            });
        }

        @Override // q0.T.n.a
        public void c() {
        }
    }

    public interface b {
        boolean B0();

        void G0();

        boolean H();

        int b();

        void b0();

        void d();

        boolean g();

        void i(int i2);

        void k0();

        boolean p0();

        void q();

        void u0();

        void x0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public S(Context context) {
        super(context);
        this.f5476c = new C0563B();
        this.f5495l0 = new Date(0L);
        this.f5497m0 = 500;
        this.f5499n0 = 0;
        this.f5472a = context;
        ConstraintLayout constraintLayout = (ConstraintLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.settings_panel, (ViewGroup) null);
        this.f5478d = constraintLayout;
        addView(constraintLayout);
        if (!(context instanceof b)) {
            throw new RuntimeException(context.toString() + " must implement CameraUIActivityInterface");
        }
        this.f5474b = (b) context;
        this.f5493k0 = true;
        w();
        setupTouchEvents(context);
        f0();
        h0();
        this.f5477c0.setTranslationY((-C0286o.f5578K) * 49.0f);
        T();
        new Handler().postDelayed(new Runnable() { // from class: n0.D
            @Override // java.lang.Runnable
            public final void run() {
                this.f5433a.x();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(T.n.a aVar) {
        T.n.H2(this.f5472a.getString(R.string.save_location), this.f5472a.getString(R.string.custom_save_location_permission_reset_message), false, false, aVar).x2(((MainActivity) this.f5472a).G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(View view) {
        this.f5474b.q();
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(View view) {
        this.f5472a.startActivity(new Intent(this.f5472a, (Class<?>) CustomizeActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(View view) {
        C0286o.f5642m.i("SHOW HACKS", true);
        W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(View view) {
        boolean zB = C0286o.f5642m.b("MWB_HACK");
        C0286o.f5642m.i("MWB_HACK", !zB);
        V();
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        this.f5474b.k0();
        if (zB) {
            return;
        }
        T.m.A2("", this.f5472a.getString(R.string.hack_or_instability_warning), false).x2(((MainActivity) this.f5472a).G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        boolean zB = C0286o.f5642m.b("ISOSHR_HACK");
        C0286o.f5642m.i("ISOSHR_HACK", !zB);
        V();
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        this.f5474b.k0();
        if (zB) {
            return;
        }
        T.m.A2("", this.f5472a.getString(R.string.hack_or_instability_warning), false).x2(((MainActivity) this.f5472a).G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(View view) {
        boolean zB = C0286o.f5642m.b("MF_HACK");
        C0286o.f5642m.i("MF_HACK", !zB);
        V();
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        this.f5474b.k0();
        if (zB) {
            return;
        }
        T.m.A2("", this.f5472a.getString(R.string.hack_or_instability_warning), false).x2(((MainActivity) this.f5472a).G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        boolean zB = C0286o.f5642m.b("RAW_HACK");
        C0286o.f5642m.i("RAW_HACK", !zB);
        V();
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        this.f5474b.k0();
        if (zB) {
            return;
        }
        T.m.A2("", this.f5472a.getString(R.string.hack_or_instability_warning), false).x2(((MainActivity) this.f5472a).G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Context context, View view) {
        C0286o.g(((ThemeButtonRoundedRect) view).getColor());
        q0.T.e2(view, context, this.f5474b.H(), false);
        this.f5474b.b0();
        e0();
        h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K(Context context, View view) {
        C0286o.f5642m.i("HIDE_SETTINGS_PANEL_ASSIST_ARROW", true);
        context.startActivity(new Intent(context, (Class<?>) AboutPageActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(View view) {
        int iE = C0286o.f5642m.e("USER_PREFS_LEVEL") + 1;
        if (iE > 2) {
            iE = 0;
        }
        C0286o.f5642m.l("USER_PREFS_LEVEL", iE);
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        setLevelButton(false);
        this.f5474b.u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        if (q0.T.f6907a.f7109y) {
            int iE = C0286o.f5642m.e("USER_PREFS_NOISE_REDUCTION_MODE");
            if (iE == 0) {
                iE = 1;
            } else if (iE == 1) {
                iE = 2;
            } else if (iE == 2) {
                iE = 0;
            }
            C0286o.f5642m.l("USER_PREFS_NOISE_REDUCTION_MODE", iE);
            q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        }
        Z();
        this.f5474b.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        if (q0.T.f6907a.f7093q) {
            int iE = C0286o.f5642m.e("HISTOGRAM_TYPE") + 1;
            if (iE > 3) {
                iE = 0;
            }
            C0286o.f5642m.l("HISTOGRAM_TYPE", iE);
            q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
            X();
            this.f5474b.G0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(View view) {
        C0286o.f5642m.i("USER_PREFS_USE_LOCATION", !C0286o.f5642m.b("USER_PREFS_USE_LOCATION"));
        if (!this.f5474b.B0()) {
            C0286o.f5642m.i("USER_PREFS_USE_LOCATION", false);
        }
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.i("USER_PREFS_FRONT_STABILIZATION_MODE_OFF", !C0286o.f5642m.b("USER_PREFS_FRONT_STABILIZATION_MODE_OFF"));
        } else {
            C0286o.f5642m.i("USER_PREFS_REAR_STABILIZATION_MODE_OFF", !C0286o.f5642m.b("USER_PREFS_REAR_STABILIZATION_MODE_OFF"));
        }
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        d0();
        this.f5474b.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(View view) {
        int iE = C0286o.f5642m.e("SHARPNESS_VALUE") + 1;
        if (iE > 3) {
            iE = 0;
        }
        C0286o.f5642m.l("SHARPNESS_VALUE", iE);
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        c0();
        this.f5474b.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        C0286o.f5642m.i("USER_PREFS_MAX_BRIGHTNESS", !r0.b("USER_PREFS_MAX_BRIGHTNESS"));
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        b0();
        this.f5474b.x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(View view) {
        boolean zB = C0286o.f5642m.b("ROTATION_LOCK");
        C0286o.f5642m.i("ROTATION_LOCK", !zB);
        C0286o.f5642m.l("ROTATION_LOCK_ORIENTATON", !zB ? this.f5474b.b() : -1);
        q0.T.e2(view, this.f5472a, this.f5474b.H(), false);
        a0();
        if (zB) {
            q0.T.L1(this.f5503r, this.f5472a, T.f.UNSET, false);
            this.f5474b.i(-1);
        } else {
            q0.T.L1(this.f5503r, this.f5472a, T.f.SET, false);
            b bVar = this.f5474b;
            bVar.i(bVar.b());
        }
    }

    private void T() {
        this.f5477c0.animate().translationYBy((-C0286o.f5578K) * 11.0f).setDuration(1000L).setInterpolator(new AccelerateDecelerateInterpolator()).withLayer().withEndAction(new Runnable() { // from class: n0.E
            @Override // java.lang.Runnable
            public final void run() {
                this.f5434a.z();
            }
        });
    }

    private void U() {
        if (!C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER")) {
            q0.T.L1(this.f5504s, this.f5472a, T.f.UNSET, false);
            this.f5505t.setVisibility(8);
            this.f5505t.setText("");
            this.f5506u.setVisibility(0);
            this.f5507v.setVisibility(0);
        } else if (C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI") == "") {
            final a aVar = new a();
            new Handler().post(new Runnable() { // from class: n0.G
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5436a.A(aVar);
                }
            });
            return;
        } else {
            q0.T.L1(this.f5504s, this.f5472a, T.f.UNSET, false);
            this.f5505t.setVisibility(0);
            this.f5505t.setText(AbstractC0578o.b((AbstractActivityC0157u) this.f5472a).getPath());
            this.f5506u.setVisibility(8);
            this.f5507v.setVisibility(8);
        }
        this.f5504s.forceLayout();
    }

    private void V() {
        q0.T.J(new View[]{this.f5511z, this.f5449A, this.f5450B, this.f5451C});
        Button button = this.f5511z;
        Context context = this.f5472a;
        T.f fVar = T.f.UNSET;
        q0.T.L1(button, context, fVar, false);
        boolean z2 = q0.T.f6907a.f7032O;
        if (z2) {
            this.f5483f0.setVisibility(8);
            q0.T.Q(new View[]{this.f5511z});
            if (C0286o.f5642m.b("MWB_HACK")) {
                q0.T.L1(this.f5511z, this.f5472a, T.f.SET, false);
            }
        } else if (C0286o.f5642m.b("SHOW HACKS")) {
            this.f5483f0.setVisibility(0);
            this.f5511z.setVisibility(8);
        }
        q0.T.L1(this.f5449A, this.f5472a, fVar, false);
        C0569f c0569f = q0.T.f6907a;
        boolean z3 = !(c0569f.f7079j || c0569f.f7083l) || C0286o.f5642m.b("ISOSHR_HACK");
        if (z3) {
            this.f5485g0.setVisibility(8);
            q0.T.Q(new View[]{this.f5449A});
            if (C0286o.f5642m.b("ISOSHR_HACK")) {
                q0.T.L1(this.f5449A, this.f5472a, T.f.SET, false);
            }
        } else if (C0286o.f5642m.b("SHOW HACKS")) {
            this.f5485g0.setVisibility(0);
            this.f5449A.setVisibility(8);
        }
        q0.T.L1(this.f5450B, this.f5472a, fVar, false);
        boolean z4 = q0.T.f6907a.f7034P;
        if (z4) {
            this.f5487h0.setVisibility(8);
            q0.T.Q(new View[]{this.f5450B});
            if (C0286o.f5642m.b("MF_HACK")) {
                q0.T.L1(this.f5450B, this.f5472a, T.f.SET, false);
            }
        } else if (C0286o.f5642m.b("SHOW HACKS")) {
            this.f5487h0.setVisibility(0);
            this.f5450B.setVisibility(8);
        }
        q0.T.L1(this.f5451C, this.f5472a, fVar, false);
        boolean z5 = q0.T.f6907a.f7105w;
        if (z5) {
            this.f5489i0.setVisibility(8);
            q0.T.Q(new View[]{this.f5451C});
            if (C0286o.f5642m.b("RAW_HACK")) {
                q0.T.L1(this.f5451C, this.f5472a, T.f.SET, false);
            }
        } else if (C0286o.f5642m.b("SHOW HACKS")) {
            this.f5489i0.setVisibility(0);
            this.f5451C.setVisibility(8);
        }
        Button button2 = this.f5511z;
        Typeface typeface = Typeface.MONOSPACE;
        button2.setTypeface(typeface);
        this.f5449A.setTypeface(typeface);
        this.f5450B.setTypeface(typeface);
        this.f5451C.setTypeface(typeface);
        if (z2 || z3 || z4 || z5) {
            return;
        }
        this.f5510y.setVisibility(0);
        this.f5483f0.setVisibility(8);
        this.f5485g0.setVisibility(8);
        this.f5487h0.setVisibility(8);
        this.f5489i0.setVisibility(8);
        q0.T.J(new View[]{this.f5510y});
        this.f5509x.setText(getResources().getString(R.string.none_avail_for_this_lens));
    }

    private void W() {
        q0.T.L1(this.f5510y, this.f5472a, T.f.UNSET, false);
        this.f5510y.setTypeface(Typeface.MONOSPACE);
        if (C0286o.f5642m.b("SHOW HACKS")) {
            this.f5510y.setVisibility(8);
            this.f5511z.setVisibility(0);
            this.f5449A.setVisibility(0);
            this.f5450B.setVisibility(0);
            this.f5451C.setVisibility(0);
        } else {
            this.f5510y.setVisibility(0);
            this.f5511z.setVisibility(8);
            this.f5449A.setVisibility(8);
            this.f5450B.setVisibility(8);
            this.f5451C.setVisibility(8);
        }
        V();
    }

    private void X() {
        this.f5492k.setVisibility(8);
        if (!q0.T.f6907a.f7093q) {
            q0.T.L1(this.f5490j, this.f5472a, T.f.UNSET, false);
            q0.T.J(new View[]{this.f5490j});
            return;
        }
        q0.T.Q(new View[]{this.f5490j});
        if (C0286o.f5642m.e("HISTOGRAM_TYPE") > 0) {
            this.f5492k.setVisibility(0);
            this.f5492k.setText("" + C0286o.f5642m.e("HISTOGRAM_TYPE"));
            q0.T.L1(this.f5490j, this.f5472a, T.f.SET, false);
        } else {
            q0.T.L1(this.f5490j, this.f5472a, T.f.UNSET, false);
        }
        if (this.f5474b.g()) {
            return;
        }
        q0.T.J(new View[]{this.f5490j});
    }

    private void Y() {
        if (C0286o.f5642m.b("USER_PREFS_USE_LOCATION")) {
            q0.T.L1(this.f5494l, this.f5472a, T.f.SET, false);
        } else {
            q0.T.L1(this.f5494l, this.f5472a, T.f.UNSET, false);
        }
    }

    private void Z() {
        String str = "OFF";
        if (q0.T.f6907a.f7109y) {
            q0.T.Q(new View[]{this.f5484g});
            int iE = C0286o.f5642m.e("USER_PREFS_NOISE_REDUCTION_MODE");
            if (iE == 0) {
                q0.T.L1(this.f5484g, this.f5472a, T.f.UNSET, false);
            } else if (iE == 1) {
                q0.T.L1(this.f5484g, this.f5472a, T.f.SET, false);
                str = "MIN";
            } else if (iE != 2) {
                str = "";
            } else {
                q0.T.L1(this.f5484g, this.f5472a, T.f.SET, false);
                str = "HQ";
            }
            this.f5488i.setText(str);
        } else {
            this.f5488i.setText("OFF");
            q0.T.L1(this.f5484g, this.f5472a, T.f.UNSET, false);
            q0.T.J(new View[]{this.f5484g});
        }
        this.f5486h.setTypeface(Typeface.DEFAULT_BOLD);
        this.f5488i.setTypeface(Typeface.MONOSPACE);
    }

    private void a0() {
        if (C0286o.f5642m.b("ROTATION_LOCK")) {
            q0.T.L1(this.f5503r, this.f5472a, T.f.SET, false);
        } else {
            q0.T.L1(this.f5503r, this.f5472a, T.f.UNSET, false);
        }
    }

    private void b0() {
        if (C0286o.f5642m.b("USER_PREFS_MAX_BRIGHTNESS")) {
            q0.T.L1(this.f5502q, this.f5472a, T.f.SET, false);
        } else {
            q0.T.L1(this.f5502q, this.f5472a, T.f.UNSET, false);
        }
    }

    private void c0() {
        C0569f c0569f = q0.T.f6907a;
        if (!c0569f.f7111z && !c0569f.f7004A) {
            q0.T.L1(this.f5498n, this.f5472a, T.f.UNSET, false);
            q0.T.J(new View[]{this.f5498n});
            return;
        }
        if (C0286o.f5642m.e("SHARPNESS_VALUE") > 0) {
            q0.T.L1(this.f5498n, this.f5472a, T.f.SET, false);
        } else {
            q0.T.L1(this.f5498n, this.f5472a, T.f.UNSET, false);
        }
        int iE = C0286o.f5642m.e("SHARPNESS_VALUE");
        if (iE == 0) {
            this.f5501p.setText(getResources().getString(R.string.off));
        } else if (iE == 1) {
            this.f5501p.setText("+1◦◦");
        } else if (iE == 2) {
            this.f5501p.setText("◦+2◦");
        } else if (iE == 3) {
            this.f5501p.setText("◦◦+3");
        }
        this.f5500o.setTextSize(q0.T.C(this.f5472a.getResources().getDimension(R.dimen.defaultButtonFontSizeMedium), this.f5472a));
        if (this.f5500o.getText().length() == 6) {
            this.f5500o.setTextSize(q0.T.C(this.f5472a.getResources().getDimension(R.dimen.defaultButtonFontSize), this.f5472a));
        } else if (this.f5500o.getText().length() == 7) {
            this.f5500o.setTextSize(q0.T.C(this.f5472a.getResources().getDimension(R.dimen.defaultButtonFontSizeSmallPlusOne), this.f5472a));
        } else if (this.f5500o.getText().length() == 8) {
            this.f5500o.setTextSize(q0.T.C(this.f5472a.getResources().getDimension(R.dimen.defaultButtonFontSizeSmall), this.f5472a));
        } else if (this.f5500o.getText().length() >= 9) {
            this.f5500o.setTextSize(q0.T.C(this.f5472a.getResources().getDimension(R.dimen.defaultButtonFontSizeExtraSmall), this.f5472a));
        }
        this.f5500o.setTypeface(Typeface.DEFAULT_BOLD);
        this.f5501p.setTypeface(Typeface.MONOSPACE);
    }

    private void d0() {
        if (!q0.T.f6907a.f7099t) {
            q0.T.L1(this.f5496m, this.f5472a, T.f.UNSET, false);
            q0.T.J(new View[]{this.f5496m});
            return;
        }
        q0.T.Q(new View[]{this.f5496m});
        boolean zB = C0286o.f5642m.b("USER_PREFS_REAR_STABILIZATION_MODE_OFF");
        if (q0.T.f6907a.f7068e) {
            zB = C0286o.f5642m.b("USER_PREFS_FRONT_STABILIZATION_MODE_OFF");
        }
        if (zB) {
            q0.T.L1(this.f5496m, this.f5472a, T.f.UNSET, false);
        } else {
            q0.T.L1(this.f5496m, this.f5472a, T.f.SET, false);
        }
    }

    private void e0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f5453E);
        arrayList.add(this.f5454F);
        arrayList.add(this.f5455G);
        arrayList.add(this.f5456H);
        arrayList.add(this.f5457I);
        arrayList.add(this.f5458J);
        arrayList.add(this.f5459K);
        arrayList.add(this.f5460L);
        arrayList.add(this.f5461M);
        arrayList.add(this.f5462N);
        arrayList.add(this.f5463O);
        arrayList.add(this.f5464P);
        arrayList.add(this.f5465Q);
        arrayList.add(this.f5466R);
        arrayList.add(this.f5467S);
        arrayList.add(this.f5468T);
        arrayList.add(this.f5469U);
        arrayList.add(this.f5470V);
        arrayList.add(this.f5471W);
        arrayList.add(this.f5473a0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ThemeButtonRoundedRect themeButtonRoundedRect = (ThemeButtonRoundedRect) it.next();
            themeButtonRoundedRect.setSelected(false);
            if (themeButtonRoundedRect.getColor() == C0286o.f5642m.e("USER_PREFS_UI_COLOR")) {
                themeButtonRoundedRect.setSelected(true);
            }
        }
    }

    private void f0() {
        this.f5453E.setColor(Color.parseColor("#00BB50"));
        this.f5454F.setColor(Color.parseColor("#29FA60"));
        this.f5455G.setColor(Color.parseColor("#83DAEF"));
        this.f5456H.setColor(Color.parseColor("#4CAAF3"));
        this.f5457I.setColor(Color.parseColor("#4198FF"));
        this.f5458J.setColor(Color.parseColor("#c489dd"));
        this.f5459K.setColor(Color.parseColor("#E592FF"));
        this.f5460L.setColor(Color.parseColor("#EEC6F7"));
        this.f5461M.setColor(Color.parseColor("#FC4450"));
        this.f5462N.setColor(Color.parseColor("#FF2600"));
        this.f5463O.setColor(Color.parseColor("#FEF057"));
        this.f5464P.setColor(Color.parseColor("#FFA700"));
        this.f5465Q.setColor(Color.parseColor("#EFC94C"));
        this.f5466R.setColor(Color.parseColor("#FFD479"));
        this.f5467S.setColor(Color.parseColor("#F6C59D"));
        this.f5468T.setColor(Color.parseColor("#ECA6A7"));
        this.f5469U.setColor(Color.parseColor("#BDBDBE"));
        this.f5470V.setColor(Color.parseColor("#D9D9D9"));
        this.f5471W.setColor(Color.parseColor("#F5F8F1"));
        this.f5473a0.setColor(Color.parseColor("#FFFFFF"));
    }

    private void h0() {
        this.f5478d.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-16777216, q0.T.r0(0.067f), q0.T.r0(0.275f)}));
        this.f5491j0.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{q0.T.r0(0.275f), q0.T.r0(0.55f), q0.T.r0(0.75f), q0.T.r0(0.55f), q0.T.r0(0.275f)}));
        setLevelButton(false);
        Z();
        X();
        Y();
        d0();
        c0();
        b0();
        a0();
        U();
        e0();
        W();
        q0.T.L1(this.f5479d0, this.f5472a, T.f.UNSET, false);
        ((TextView) ((ViewGroup) this.f5479d0.getChildAt(0)).getChildAt(1)).setTypeface(Typeface.DEFAULT_BOLD);
        TextView textView = this.f5508w;
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        this.f5452D.setTypeface(typeface);
        if (this.f5474b.p0()) {
            q0.T.J(new View[]{this.f5490j, this.f5504s});
        }
        if (q0.T.f6907a.f7099t) {
            return;
        }
        q0.T.J(new View[]{this.f5496m});
    }

    private void setLevelButton(boolean z2) {
        if (z2 || C0286o.f5642m.e("USER_PREFS_LEVEL") == 0) {
            q0.T.L1(this.f5480e, this.f5472a, T.f.UNSET, false);
            this.f5482f.setText("0");
            this.f5482f.setVisibility(8);
            return;
        }
        this.f5482f.setVisibility(0);
        if (C0286o.f5642m.e("USER_PREFS_LEVEL") == 1) {
            this.f5482f.setText("1");
            q0.T.L1(this.f5480e, this.f5472a, T.f.SET, false);
        } else if (C0286o.f5642m.e("USER_PREFS_LEVEL") == 2) {
            this.f5482f.setText("2");
            q0.T.L1(this.f5480e, this.f5472a, T.f.SET, false);
        }
    }

    private void setupTouchEvents(final Context context) {
        this.f5478d.setOnClickListener(new View.OnClickListener() { // from class: n0.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S.B(view);
            }
        });
        this.f5480e.setOnClickListener(new View.OnClickListener() { // from class: n0.P
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5447a.L(view);
            }
        });
        this.f5484g.setOnClickListener(new View.OnClickListener() { // from class: n0.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5789a.M(view);
            }
        });
        this.f5490j.setOnClickListener(new View.OnClickListener() { // from class: n0.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5790a.N(view);
            }
        });
        this.f5494l.setOnClickListener(new View.OnClickListener() { // from class: n0.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5791a.O(view);
            }
        });
        this.f5496m.setOnClickListener(new View.OnClickListener() { // from class: n0.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5792a.P(view);
            }
        });
        this.f5498n.setOnClickListener(new View.OnClickListener() { // from class: n0.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5793a.Q(view);
            }
        });
        this.f5502q.setOnClickListener(new View.OnClickListener() { // from class: n0.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5430a.R(view);
            }
        });
        this.f5503r.setOnClickListener(new View.OnClickListener() { // from class: n0.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5431a.S(view);
            }
        });
        this.f5504s.setOnClickListener(new View.OnClickListener() { // from class: n0.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5432a.C(view);
            }
        });
        this.f5479d0.setOnClickListener(new View.OnClickListener() { // from class: n0.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5435a.D(view);
            }
        });
        this.f5510y.setOnClickListener(new View.OnClickListener() { // from class: n0.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5439a.E(view);
            }
        });
        this.f5511z.setOnClickListener(new View.OnClickListener() { // from class: n0.J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5440a.F(view);
            }
        });
        this.f5449A.setOnClickListener(new View.OnClickListener() { // from class: n0.K
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5441a.G(view);
            }
        });
        this.f5450B.setOnClickListener(new View.OnClickListener() { // from class: n0.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5442a.H(view);
            }
        });
        this.f5451C.setOnClickListener(new View.OnClickListener() { // from class: n0.M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5443a.I(view);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: n0.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5444a.J(context, view);
            }
        };
        this.f5453E.setOnClickListener(onClickListener);
        this.f5454F.setOnClickListener(onClickListener);
        this.f5455G.setOnClickListener(onClickListener);
        this.f5456H.setOnClickListener(onClickListener);
        this.f5457I.setOnClickListener(onClickListener);
        this.f5458J.setOnClickListener(onClickListener);
        this.f5459K.setOnClickListener(onClickListener);
        this.f5460L.setOnClickListener(onClickListener);
        this.f5461M.setOnClickListener(onClickListener);
        this.f5462N.setOnClickListener(onClickListener);
        this.f5463O.setOnClickListener(onClickListener);
        this.f5464P.setOnClickListener(onClickListener);
        this.f5465Q.setOnClickListener(onClickListener);
        this.f5466R.setOnClickListener(onClickListener);
        this.f5467S.setOnClickListener(onClickListener);
        this.f5468T.setOnClickListener(onClickListener);
        this.f5469U.setOnClickListener(onClickListener);
        this.f5470V.setOnClickListener(onClickListener);
        this.f5471W.setOnClickListener(onClickListener);
        this.f5473a0.setOnClickListener(onClickListener);
        this.f5475b0.setOnClickListener(new View.OnClickListener() { // from class: n0.O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                S.K(context, view);
            }
        });
    }

    private void w() {
        this.f5480e = (FrameLayout) this.f5478d.findViewById(R.id.levelButton);
        this.f5482f = (Button) this.f5478d.findViewById(R.id.levelButtonText);
        this.f5484g = (FrameLayout) this.f5478d.findViewById(R.id.noiseReductionButton);
        this.f5486h = (TextView) this.f5478d.findViewById(R.id.noiseReductionButtonTitle);
        this.f5488i = (TextView) this.f5478d.findViewById(R.id.noiseReductionButtonText);
        this.f5490j = (FrameLayout) this.f5478d.findViewById(R.id.histogramButton);
        this.f5492k = (Button) this.f5478d.findViewById(R.id.histogramButtonText);
        this.f5494l = (FrameLayout) this.f5478d.findViewById(R.id.locationButton);
        this.f5496m = (FrameLayout) this.f5478d.findViewById(R.id.stabilizationButton);
        this.f5498n = (FrameLayout) this.f5478d.findViewById(R.id.sharpnessButton);
        this.f5500o = (TextView) this.f5478d.findViewById(R.id.sharpnessButtonTitle);
        this.f5501p = (TextView) this.f5478d.findViewById(R.id.sharpnessButtonText);
        this.f5502q = (FrameLayout) this.f5478d.findViewById(R.id.screenBrightnessButton);
        this.f5503r = (FrameLayout) this.f5478d.findViewById(R.id.rotationLockButton);
        this.f5504s = (LinearLayout) this.f5478d.findViewById(R.id.customSaveLocationButton);
        this.f5506u = this.f5478d.findViewById(R.id.storageButtonHackPadding1);
        this.f5505t = (TextView) this.f5478d.findViewById(R.id.storageLocationText);
        this.f5507v = this.f5478d.findViewById(R.id.storageButtonHackPadding2);
        this.f5452D = (TextView) this.f5478d.findViewById(R.id.themeLabel);
        this.f5453E = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton1);
        this.f5454F = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton2);
        this.f5455G = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton3);
        this.f5456H = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton4);
        this.f5457I = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton5);
        this.f5458J = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton6);
        this.f5459K = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton7);
        this.f5460L = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton8);
        this.f5461M = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton9);
        this.f5462N = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton10);
        this.f5463O = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton11);
        this.f5464P = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton12);
        this.f5465Q = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton13);
        this.f5466R = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton14);
        this.f5467S = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton15);
        this.f5468T = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton16);
        this.f5469U = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton17);
        this.f5470V = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton18);
        this.f5471W = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton19);
        this.f5473a0 = (ThemeButtonRoundedRect) this.f5478d.findViewById(R.id.themeButton20);
        this.f5508w = (TextView) this.f5478d.findViewById(R.id.hacksLabel);
        this.f5509x = (TextView) this.f5478d.findViewById(R.id.hacksLabel2);
        this.f5510y = (Button) this.f5478d.findViewById(R.id.showHacksButton);
        this.f5511z = (Button) this.f5478d.findViewById(R.id.mwbHackButton);
        this.f5449A = (Button) this.f5478d.findViewById(R.id.isoShrHackButton);
        this.f5450B = (Button) this.f5478d.findViewById(R.id.manualFocusHackButton);
        this.f5451C = (Button) this.f5478d.findViewById(R.id.rawHackButton);
        this.f5475b0 = (ImageView) this.f5478d.findViewById(R.id.infoButton);
        this.f5477c0 = (ImageView) this.f5478d.findViewById(R.id.infoButtonPointer);
        this.f5481e0 = (TextView) this.f5478d.findViewById(R.id.currentHardwareStats);
        this.f5479d0 = (FrameLayout) this.f5478d.findViewById(R.id.customizeButton);
        this.f5483f0 = this.f5478d.findViewById(R.id.mwbHackButtonPlaceholder);
        this.f5485g0 = this.f5478d.findViewById(R.id.isoShrHackButtonPlaceholder);
        this.f5487h0 = this.f5478d.findViewById(R.id.manualFocusHackButtonPlaceholder);
        this.f5489i0 = this.f5478d.findViewById(R.id.rawHackButtonPlaceholder);
        this.f5491j0 = this.f5478d.findViewById(R.id.bottomLine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        if (this.f5493k0) {
            this.f5505t.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        if (this.f5493k0) {
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (this.f5493k0) {
            this.f5477c0.animate().translationYBy(C0286o.f5578K * 11.0f).setDuration(1000L).setInterpolator(new AccelerateDecelerateInterpolator()).withLayer().withEndAction(new Runnable() { // from class: n0.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5438a.y();
                }
            });
        }
    }

    public void g0() {
        String str;
        if (new Date().getTime() - this.f5495l0.getTime() >= this.f5497m0) {
            this.f5499n0++;
            this.f5495l0 = new Date();
            int iB = AbstractC0571h.b();
            if (iB <= 90 || this.f5499n0 > 3) {
                str = "CPU: " + iB + "%";
            } else {
                str = "CPU: ...";
            }
            long[] jArrA = this.f5476c.a();
            this.f5481e0.setText(str + "\nRAM: " + jArrA[0] + " / " + jArrA[1] + "MB");
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f5493k0 = false;
        this.f5505t.setSelected(false);
    }
}
