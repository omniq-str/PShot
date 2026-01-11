package s0;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import java.text.DecimalFormat;
import n0.C0286o;
import q0.C0569f;
import q0.T;

/* renamed from: s0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0601E extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f7280a;

    /* renamed from: b, reason: collision with root package name */
    private final a f7281b;

    /* renamed from: c, reason: collision with root package name */
    FrameLayout f7282c;

    /* renamed from: d, reason: collision with root package name */
    FrameLayout f7283d;

    /* renamed from: e, reason: collision with root package name */
    Button f7284e;

    /* renamed from: f, reason: collision with root package name */
    Button f7285f;

    /* renamed from: g, reason: collision with root package name */
    Button f7286g;

    /* renamed from: h, reason: collision with root package name */
    Button f7287h;

    /* renamed from: i, reason: collision with root package name */
    Button f7288i;

    /* renamed from: j, reason: collision with root package name */
    Button f7289j;

    /* renamed from: k, reason: collision with root package name */
    LinearLayout f7290k;

    /* renamed from: l, reason: collision with root package name */
    TextView f7291l;

    /* renamed from: m, reason: collision with root package name */
    View f7292m;

    /* renamed from: n, reason: collision with root package name */
    ImageView f7293n;

    /* renamed from: o, reason: collision with root package name */
    TextView f7294o;

    /* renamed from: p, reason: collision with root package name */
    LinearLayout f7295p;

    /* renamed from: q, reason: collision with root package name */
    TextView f7296q;

    /* renamed from: r, reason: collision with root package name */
    LinearLayout f7297r;

    /* renamed from: s, reason: collision with root package name */
    TextView f7298s;

    /* renamed from: t, reason: collision with root package name */
    TextView f7299t;

    /* renamed from: s0.E$a */
    public interface a {
        boolean a();

        void b();

        void c();

        void g();
    }

    public C0601E(Context context, a aVar) {
        super(context);
        this.f7280a = context;
        this.f7281b = aVar;
        FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.slomo_settings_container, (ViewGroup) null);
        this.f7282c = frameLayout;
        addView(frameLayout);
        m();
        z();
        A();
    }

    private void A() {
        C0569f c0569f;
        int i2;
        C0569f c0569f2 = q0.T.f6907a;
        boolean z2 = c0569f2.f7033O0 > 0 || c0569f2.f7035P0 > 0 || c0569f2.f7037Q0 > 0;
        Button[] buttonArr = {this.f7284e, this.f7285f, this.f7286g, this.f7287h, this.f7288i, this.f7289j};
        if (!z2) {
            q0.T.J(buttonArr);
            return;
        }
        this.f7299t.setSelected(false);
        if (C0286o.f5574I == 2) {
            new Handler().postDelayed(new Runnable() { // from class: s0.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7418a.y();
                }
            }, 2000L);
        }
        q0.T.J(new View[]{this.f7284e, this.f7285f, this.f7286g, this.f7287h, this.f7288i, this.f7289j});
        if (q0.T.f6907a.f7033O0 > 0) {
            q0.T.Q(new View[]{this.f7284e});
        }
        if (q0.T.f6907a.f7035P0 > 0) {
            q0.T.Q(new View[]{this.f7285f});
        }
        if (q0.T.f6907a.f7037Q0 > 0) {
            q0.T.Q(new View[]{this.f7286g});
        }
        int iE = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA");
        if (q0.T.f6907a.f7068e) {
            iE = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA");
        }
        if (iE == 0) {
            int i3 = q0.T.f6907a.f7033O0;
            if (i3 >= 240) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i, this.f7289j});
            } else if (i3 >= 120) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i});
            } else {
                q0.T.Q(new View[]{this.f7287h});
            }
        } else if (iE == 1) {
            C0569f c0569f3 = q0.T.f6907a;
            if (c0569f3.f7035P0 >= 240) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i, this.f7289j});
            } else if (c0569f3.f7033O0 >= 120) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i});
            } else {
                q0.T.Q(new View[]{this.f7287h});
            }
        } else if (iE == 2) {
            C0569f c0569f4 = q0.T.f6907a;
            if (c0569f4.f7037Q0 >= 240) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i, this.f7289j});
            } else if (c0569f4.f7033O0 >= 120) {
                q0.T.Q(new View[]{this.f7287h, this.f7288i});
            } else {
                q0.T.Q(new View[]{this.f7287h});
            }
        }
        int iE2 = C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA");
        if (q0.T.f6907a.f7068e) {
            iE2 = C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA");
        }
        if (iE == 0) {
            C0569f c0569f5 = q0.T.f6907a;
            int i4 = c0569f5.f7033O0;
            if (i4 < iE2) {
                int i5 = (i4 < 120 && i4 >= 100) ? 100 : 120;
                if (c0569f5.f7068e) {
                    C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", i5);
                } else {
                    C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", i5);
                }
            }
        } else if (iE == 1) {
            C0569f c0569f6 = q0.T.f6907a;
            int i6 = c0569f6.f7035P0;
            if (i6 < iE2) {
                int i7 = (i6 < 120 && i6 >= 100) ? 100 : 120;
                if (c0569f6.f7068e) {
                    C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", i7);
                } else {
                    C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", i7);
                }
            }
        } else if (iE == 2 && (i2 = (c0569f = q0.T.f6907a).f7037Q0) < iE2) {
            int i8 = (i2 < 120 && i2 >= 100) ? 100 : 120;
            if (c0569f.f7068e) {
                C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", i8);
            } else {
                C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", i8);
            }
        }
        Button button = this.f7284e;
        Context context = this.f7280a;
        T.f fVar = T.f.UNSET;
        q0.T.L1(button, context, fVar, false);
        q0.T.L1(this.f7285f, this.f7280a, fVar, false);
        q0.T.L1(this.f7286g, this.f7280a, fVar, false);
        if (q0.T.f6907a.f7068e) {
            int iE3 = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA");
            if (iE3 == 0) {
                q0.T.L1(this.f7284e, this.f7280a, T.f.SET, false);
            } else if (iE3 == 1) {
                q0.T.L1(this.f7285f, this.f7280a, T.f.SET, false);
            } else if (iE3 == 2) {
                q0.T.L1(this.f7286g, this.f7280a, T.f.SET, false);
            }
        } else {
            int iE4 = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA");
            if (iE4 == 0) {
                q0.T.L1(this.f7284e, this.f7280a, T.f.SET, false);
            } else if (iE4 == 1) {
                q0.T.L1(this.f7285f, this.f7280a, T.f.SET, false);
            } else if (iE4 == 2) {
                q0.T.L1(this.f7286g, this.f7280a, T.f.SET, false);
            }
        }
        q0.T.L1(this.f7287h, this.f7280a, fVar, false);
        q0.T.L1(this.f7288i, this.f7280a, fVar, false);
        q0.T.L1(this.f7289j, this.f7280a, fVar, false);
        if (q0.T.f6907a.f7068e) {
            int iE5 = C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA");
            if (iE5 == 100) {
                q0.T.L1(this.f7287h, this.f7280a, T.f.SET, false);
            } else if (iE5 == 120) {
                q0.T.L1(this.f7288i, this.f7280a, T.f.SET, false);
            } else if (iE5 == 240) {
                q0.T.L1(this.f7289j, this.f7280a, T.f.SET, false);
            }
        } else {
            int iE6 = C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA");
            if (iE6 == 100) {
                q0.T.L1(this.f7287h, this.f7280a, T.f.SET, false);
            } else if (iE6 == 120) {
                q0.T.L1(this.f7288i, this.f7280a, T.f.SET, false);
            } else if (iE6 == 240) {
                q0.T.L1(this.f7289j, this.f7280a, T.f.SET, false);
            }
        }
        this.f7296q.setText(new DecimalFormat("0.#").format(C0286o.f5642m.e("MIC_KHZ") / 1000.0f));
        this.f7298s.setText("" + C0286o.f5642m.e("MIC_BITRATE"));
        q0.T.L1(this.f7295p, this.f7280a, fVar, false);
        q0.T.L1(this.f7297r, this.f7280a, fVar, false);
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            q0.T.L1(this.f7290k, this.f7280a, fVar, false);
            this.f7291l.setText(getResources().getString(R.string.off));
            this.f7295p.setAlpha(0.33f);
            this.f7297r.setAlpha(0.33f);
            this.f7293n.setAlpha(0.33f);
            this.f7294o.setAlpha(0.33f);
            this.f7292m.setAlpha(0.33f);
        } else {
            q0.T.L1(this.f7290k, this.f7280a, T.f.SET, false);
            this.f7291l.setText(getResources().getString(R.string.on));
            this.f7295p.setAlpha(1.0f);
            this.f7297r.setAlpha(1.0f);
            this.f7293n.setAlpha(1.0f);
            this.f7294o.setAlpha(1.0f);
            this.f7292m.setAlpha(1.0f);
        }
        this.f7281b.b();
        this.f7281b.c();
    }

    private void m() {
        this.f7283d = (FrameLayout) this.f7282c.findViewById(R.id.slomoSettingsContainer);
        this.f7284e = (Button) this.f7282c.findViewById(R.id.slomo720pButton);
        this.f7285f = (Button) this.f7282c.findViewById(R.id.slomo1080pButton);
        this.f7286g = (Button) this.f7282c.findViewById(R.id.slomo4KButton);
        this.f7287h = (Button) this.f7282c.findViewById(R.id.slmoFrameRate100);
        this.f7288i = (Button) this.f7282c.findViewById(R.id.slomoFrameRate120);
        this.f7289j = (Button) this.f7282c.findViewById(R.id.slomoFrameRate240);
        this.f7290k = (LinearLayout) this.f7282c.findViewById(R.id.slomoMuteButton);
        this.f7291l = (TextView) this.f7282c.findViewById(R.id.slomoMuteButtonText);
        this.f7292m = this.f7282c.findViewById(R.id.slomoUIMicSectionDottedLines);
        this.f7294o = (TextView) this.f7282c.findViewById(R.id.slomoExternalMicrophoneNameLabel);
        this.f7293n = (ImageView) this.f7282c.findViewById(R.id.slomoUIMicIcon);
        this.f7295p = (LinearLayout) this.f7282c.findViewById(R.id.slomoMicHzButton);
        this.f7296q = (TextView) this.f7282c.findViewById(R.id.slomoMicHzButtonText);
        this.f7297r = (LinearLayout) this.f7282c.findViewById(R.id.slomoMicBitrateButton);
        this.f7298s = (TextView) this.f7282c.findViewById(R.id.slomoMicBitrateButtonText);
        this.f7299t = (TextView) this.f7282c.findViewById(R.id.slomoWarningText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA", 0);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA", 0);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA", 1);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA", 1);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r1
  0x0025: PHI (r1v1 int) = (r1v0 int), (r1v5 int) binds: [B:5:0x0016, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void p(android.view.View r5) {
        /*
            r4 = this;
            n0.T r5 = n0.C0286o.f5642m
            java.lang.String r0 = "MUTE_VIDEO"
            boolean r5 = r5.b(r0)
            if (r5 != 0) goto L3e
            n0.T r5 = n0.C0286o.f5642m
            java.lang.String r0 = "MIC_BITRATE"
            int r5 = r5.e(r0)
            r1 = 128(0x80, float:1.8E-43)
            r2 = 96
            if (r5 == r2) goto L25
            r3 = 256(0x100, float:3.59E-43)
            if (r5 == r1) goto L27
            r1 = 320(0x140, float:4.48E-43)
            if (r5 == r3) goto L25
            if (r5 == r1) goto L23
            goto L28
        L23:
            r5 = r2
            goto L28
        L25:
            r5 = r1
            goto L28
        L27:
            r5 = r3
        L28:
            n0.T r1 = n0.C0286o.f5642m
            r1.l(r0, r5)
            android.widget.FrameLayout r5 = r4.f7282c
            android.content.Context r0 = r4.f7280a
            s0.E$a r1 = r4.f7281b
            boolean r1 = r1.a()
            r2 = 0
            q0.T.e2(r5, r0, r1, r2)
            r4.A()
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C0601E.p(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA", 2);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA", 2);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", 100);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", 100);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", 120);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", 120);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", 240);
        } else {
            C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", 240);
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        C0286o.f5642m.i("MUTE_VIDEO", !C0286o.f5642m.b("MUTE_VIDEO"));
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            return;
        }
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        this.f7281b.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(View view) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            return;
        }
        this.f7281b.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            return;
        }
        int iE = C0286o.f5642m.e("MIC_KHZ");
        if (iE == 44100) {
            iE = 48000;
        } else if (iE == 48000) {
            iE = 44100;
        }
        C0286o.f5642m.l("MIC_KHZ", iE);
        q0.T.e2(this.f7282c, this.f7280a, this.f7281b.a(), false);
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f7299t.setSelected(true);
    }

    private void z() {
        this.f7284e.setOnClickListener(new View.OnClickListener() { // from class: s0.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7416a.n(view);
            }
        });
        this.f7285f.setOnClickListener(new View.OnClickListener() { // from class: s0.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7420a.o(view);
            }
        });
        this.f7286g.setOnClickListener(new View.OnClickListener() { // from class: s0.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7421a.q(view);
            }
        });
        this.f7287h.setOnClickListener(new View.OnClickListener() { // from class: s0.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7422a.r(view);
            }
        });
        this.f7288i.setOnClickListener(new View.OnClickListener() { // from class: s0.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7423a.s(view);
            }
        });
        this.f7289j.setOnClickListener(new View.OnClickListener() { // from class: s0.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7276a.t(view);
            }
        });
        this.f7290k.setOnClickListener(new View.OnClickListener() { // from class: s0.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7277a.u(view);
            }
        });
        this.f7293n.setOnClickListener(new View.OnClickListener() { // from class: s0.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7278a.v(view);
            }
        });
        this.f7294o.setOnClickListener(new View.OnClickListener() { // from class: s0.D
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7279a.w(view);
            }
        });
        this.f7295p.setOnClickListener(new View.OnClickListener() { // from class: s0.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7417a.x(view);
            }
        });
        this.f7297r.setOnClickListener(new View.OnClickListener() { // from class: s0.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7419a.p(view);
            }
        });
    }

    public void setMicLabel(CharSequence charSequence) {
        this.f7294o.setText(charSequence);
    }
}
