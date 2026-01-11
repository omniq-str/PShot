package s0;

import android.content.Context;
import android.os.Build;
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

/* loaded from: classes.dex */
public class e0 extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f7345a;

    /* renamed from: b, reason: collision with root package name */
    private final a f7346b;

    /* renamed from: c, reason: collision with root package name */
    FrameLayout f7347c;

    /* renamed from: d, reason: collision with root package name */
    FrameLayout f7348d;

    /* renamed from: e, reason: collision with root package name */
    Button f7349e;

    /* renamed from: f, reason: collision with root package name */
    Button f7350f;

    /* renamed from: g, reason: collision with root package name */
    Button f7351g;

    /* renamed from: h, reason: collision with root package name */
    Button f7352h;

    /* renamed from: i, reason: collision with root package name */
    LinearLayout f7353i;

    /* renamed from: j, reason: collision with root package name */
    TextView f7354j;

    /* renamed from: k, reason: collision with root package name */
    Button f7355k;

    /* renamed from: l, reason: collision with root package name */
    Button f7356l;

    /* renamed from: m, reason: collision with root package name */
    Button f7357m;

    /* renamed from: n, reason: collision with root package name */
    Button f7358n;

    /* renamed from: o, reason: collision with root package name */
    Button f7359o;

    /* renamed from: p, reason: collision with root package name */
    Button f7360p;

    /* renamed from: q, reason: collision with root package name */
    LinearLayout f7361q;

    /* renamed from: r, reason: collision with root package name */
    ImageView f7362r;

    /* renamed from: s, reason: collision with root package name */
    TextView f7363s;

    /* renamed from: t, reason: collision with root package name */
    View f7364t;

    /* renamed from: u, reason: collision with root package name */
    LinearLayout f7365u;

    /* renamed from: v, reason: collision with root package name */
    TextView f7366v;

    /* renamed from: w, reason: collision with root package name */
    LinearLayout f7367w;

    /* renamed from: x, reason: collision with root package name */
    TextView f7368x;

    /* renamed from: y, reason: collision with root package name */
    LinearLayout f7369y;

    /* renamed from: z, reason: collision with root package name */
    TextView f7370z;

    public interface a {
        void B();

        boolean a();

        void b();

        void c();

        void g();
    }

    public e0(Context context, a aVar) {
        super(context);
        this.f7345a = context;
        this.f7346b = aVar;
        FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.video_settings_container, (ViewGroup) null);
        this.f7347c = frameLayout;
        addView(frameLayout);
        q();
        I();
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 2);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 2);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 3);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 3);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 3);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 3);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
        if (C0286o.f5642m.b("HAS_SHOWN_VIDEO_MAX_RES_WARNING")) {
            return;
        }
        C0286o.f5642m.i("HAS_SHOWN_VIDEO_MAX_RES_WARNING", true);
        this.f7346b.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 24);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 24);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 25);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 25);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 30);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 30);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 48);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 48);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 50);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 50);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    private void I() {
        this.f7349e.setOnClickListener(new View.OnClickListener() { // from class: s0.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7323a.s(view);
            }
        });
        this.f7350f.setOnClickListener(new View.OnClickListener() { // from class: s0.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7339a.t(view);
            }
        });
        this.f7351g.setOnClickListener(new View.OnClickListener() { // from class: s0.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7341a.A(view);
            }
        });
        this.f7352h.setOnClickListener(new View.OnClickListener() { // from class: s0.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7343a.B(view);
            }
        });
        this.f7353i.setOnClickListener(new View.OnClickListener() { // from class: s0.O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7324a.C(view);
            }
        });
        this.f7355k.setOnClickListener(new View.OnClickListener() { // from class: s0.P
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7325a.D(view);
            }
        });
        this.f7356l.setOnClickListener(new View.OnClickListener() { // from class: s0.Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7326a.E(view);
            }
        });
        this.f7357m.setOnClickListener(new View.OnClickListener() { // from class: s0.S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7327a.F(view);
            }
        });
        this.f7358n.setOnClickListener(new View.OnClickListener() { // from class: s0.T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7328a.G(view);
            }
        });
        this.f7359o.setOnClickListener(new View.OnClickListener() { // from class: s0.U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7329a.H(view);
            }
        });
        this.f7360p.setOnClickListener(new View.OnClickListener() { // from class: s0.V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7330a.u(view);
            }
        });
        this.f7362r.setOnClickListener(new View.OnClickListener() { // from class: s0.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7331a.v(view);
            }
        });
        this.f7363s.setOnClickListener(new View.OnClickListener() { // from class: s0.X
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7332a.w(view);
            }
        });
        this.f7365u.setOnClickListener(new View.OnClickListener() { // from class: s0.Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7333a.x(view);
            }
        });
        this.f7367w.setOnClickListener(new View.OnClickListener() { // from class: s0.Z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7334a.y(view);
            }
        });
        this.f7369y.setOnClickListener(new View.OnClickListener() { // from class: s0.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7337a.z(view);
            }
        });
    }

    private void J() {
        q0.T.Q(new View[]{this.f7349e});
        q0.T.Q(new View[]{this.f7350f});
        q0.T.Q(new View[]{this.f7351g});
        q0.T.Q(new View[]{this.f7352h});
        q0.T.Q(new View[]{this.f7353i});
        this.f7353i.setVisibility(8);
        this.f7352h.setVisibility(0);
        if (q0.T.f6907a.f7019H0) {
            this.f7354j.setText(q0.T.I0(q0.T.a1(q0.T.f6907a.f7067d1)) + "K");
            this.f7353i.setVisibility(0);
            this.f7352h.setVisibility(8);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31) {
            this.f7352h.setVisibility(8);
        }
        if (i2 < 31 && !q0.T.f6907a.f7019H0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7351g.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, 0, layoutParams.bottomMargin);
            this.f7351g.setLayoutParams(layoutParams);
        }
        if (!q0.T.f6907a.f7013E0) {
            q0.T.J(new View[]{this.f7349e});
        }
        if (!q0.T.f6907a.f7015F0) {
            q0.T.J(new View[]{this.f7350f});
        }
        if (!q0.T.f6907a.f7017G0) {
            q0.T.J(new View[]{this.f7351g});
        }
        if (!q0.T.f6907a.f7021I0) {
            q0.T.J(new View[]{this.f7352h});
        }
        boolean z2 = q0.T.f6907a.f7019H0;
        q0.T.Q(new View[]{this.f7358n});
        q0.T.Q(new View[]{this.f7359o});
        q0.T.Q(new View[]{this.f7360p});
        if (q0.T.f6907a.f7068e) {
            int iE = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA");
            if (iE != 0) {
                if (iE != 1) {
                    if (iE != 2) {
                        if (iE == 3) {
                            C0569f c0569f = q0.T.f6907a;
                            if (!c0569f.f7031N0 && !c0569f.f7029M0) {
                                r();
                            }
                        }
                    } else if (!q0.T.f6907a.f7027L0) {
                        r();
                    }
                } else if (!q0.T.f6907a.f7025K0) {
                    r();
                }
            } else if (!q0.T.f6907a.f7023J0) {
                r();
            }
        } else {
            int iE2 = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA");
            if (iE2 != 0) {
                if (iE2 != 1) {
                    if (iE2 != 2) {
                        if (iE2 == 3) {
                            C0569f c0569f2 = q0.T.f6907a;
                            if (!c0569f2.f7031N0 && !c0569f2.f7029M0) {
                                r();
                            }
                        }
                    } else if (!q0.T.f6907a.f7027L0) {
                        r();
                    }
                } else if (!q0.T.f6907a.f7025K0) {
                    r();
                }
            } else if (!q0.T.f6907a.f7023J0) {
                r();
            }
        }
        Button button = this.f7349e;
        Context context = this.f7345a;
        T.f fVar = T.f.UNSET;
        q0.T.L1(button, context, fVar, false);
        q0.T.L1(this.f7350f, this.f7345a, fVar, false);
        q0.T.L1(this.f7351g, this.f7345a, fVar, false);
        q0.T.L1(this.f7353i, this.f7345a, fVar, false);
        q0.T.L1(this.f7352h, this.f7345a, fVar, false);
        if (q0.T.f6907a.f7068e) {
            int iE3 = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA");
            if (iE3 == 0) {
                q0.T.L1(this.f7349e, this.f7345a, T.f.SET, false);
            } else if (iE3 == 1) {
                q0.T.L1(this.f7350f, this.f7345a, T.f.SET, false);
            } else if (iE3 == 2) {
                q0.T.L1(this.f7351g, this.f7345a, T.f.SET, false);
            } else if (iE3 == 3) {
                if (q0.T.f6907a.f7021I0) {
                    q0.T.L1(this.f7352h, this.f7345a, T.f.SET, false);
                } else {
                    q0.T.L1(this.f7353i, this.f7345a, T.f.SET, false);
                }
            }
        } else {
            int iE4 = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA");
            if (iE4 == 0) {
                q0.T.L1(this.f7349e, this.f7345a, T.f.SET, false);
            } else if (iE4 == 1) {
                q0.T.L1(this.f7350f, this.f7345a, T.f.SET, false);
            } else if (iE4 == 2) {
                q0.T.L1(this.f7351g, this.f7345a, T.f.SET, false);
            } else if (iE4 == 3) {
                if (q0.T.f6907a.f7021I0) {
                    q0.T.L1(this.f7352h, this.f7345a, T.f.SET, false);
                } else {
                    q0.T.L1(this.f7353i, this.f7345a, T.f.SET, false);
                }
            }
        }
        this.f7361q.setVisibility(8);
        if (q0.T.Y0() > 30) {
            this.f7361q.setVisibility(0);
        }
        q0.T.L1(this.f7355k, this.f7345a, fVar, false);
        q0.T.L1(this.f7356l, this.f7345a, fVar, false);
        q0.T.L1(this.f7357m, this.f7345a, fVar, false);
        q0.T.L1(this.f7358n, this.f7345a, fVar, false);
        q0.T.L1(this.f7359o, this.f7345a, fVar, false);
        q0.T.L1(this.f7360p, this.f7345a, fVar, false);
        int iY0 = q0.T.Y0();
        if (iY0 == 24) {
            q0.T.L1(this.f7355k, this.f7345a, T.f.SET, false);
        } else if (iY0 == 25) {
            q0.T.L1(this.f7356l, this.f7345a, T.f.SET, false);
        } else if (iY0 == 30) {
            q0.T.L1(this.f7357m, this.f7345a, T.f.SET, false);
        } else if (iY0 == 48) {
            q0.T.L1(this.f7358n, this.f7345a, T.f.SET, false);
        } else if (iY0 == 50) {
            q0.T.L1(this.f7359o, this.f7345a, T.f.SET, false);
        } else if (iY0 == 60) {
            q0.T.L1(this.f7360p, this.f7345a, T.f.SET, false);
        }
        this.f7368x.setText(new DecimalFormat("0.#").format(C0286o.f5642m.e("MIC_KHZ") / 1000.0f));
        this.f7370z.setText("" + C0286o.f5642m.e("MIC_BITRATE"));
        q0.T.L1(this.f7367w, this.f7345a, fVar, false);
        q0.T.L1(this.f7369y, this.f7345a, fVar, false);
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            q0.T.L1(this.f7365u, this.f7345a, fVar, false);
            this.f7366v.setText(getResources().getString(R.string.off));
            this.f7367w.setAlpha(0.33f);
            this.f7369y.setAlpha(0.33f);
            this.f7362r.setAlpha(0.33f);
            this.f7363s.setAlpha(0.33f);
            this.f7364t.setAlpha(0.33f);
        } else {
            q0.T.L1(this.f7365u, this.f7345a, T.f.SET, false);
            this.f7366v.setText(getResources().getString(R.string.on));
            this.f7367w.setAlpha(1.0f);
            this.f7369y.setAlpha(1.0f);
            this.f7362r.setAlpha(1.0f);
            this.f7363s.setAlpha(1.0f);
            this.f7364t.setAlpha(1.0f);
        }
        this.f7346b.b();
        this.f7346b.c();
    }

    private void q() {
        this.f7348d = (FrameLayout) this.f7347c.findViewById(R.id.videoSettingsContainer);
        this.f7349e = (Button) this.f7347c.findViewById(R.id.video720pButton);
        this.f7350f = (Button) this.f7347c.findViewById(R.id.video1080pButton);
        this.f7351g = (Button) this.f7347c.findViewById(R.id.video4KButton);
        this.f7352h = (Button) this.f7347c.findViewById(R.id.video8KButton);
        this.f7353i = (LinearLayout) this.f7347c.findViewById(R.id.videoMaxResButton);
        this.f7354j = (TextView) this.f7347c.findViewById(R.id.videoMaxResButtonText);
        this.f7355k = (Button) this.f7347c.findViewById(R.id.videoFrameRate24);
        this.f7356l = (Button) this.f7347c.findViewById(R.id.videoFrameRate25);
        this.f7357m = (Button) this.f7347c.findViewById(R.id.videoFrameRate30);
        this.f7358n = (Button) this.f7347c.findViewById(R.id.videoFrameRate48);
        this.f7359o = (Button) this.f7347c.findViewById(R.id.videoFrameRate50);
        this.f7360p = (Button) this.f7347c.findViewById(R.id.videoFrameRate60);
        this.f7361q = (LinearLayout) this.f7347c.findViewById(R.id.videoModeHighFrameRateWarning);
        this.f7362r = (ImageView) this.f7347c.findViewById(R.id.videoUIMicIcon);
        this.f7363s = (TextView) this.f7347c.findViewById(R.id.videoExternalMicrophoneNameLabel);
        this.f7364t = this.f7347c.findViewById(R.id.videoUIMicSectionDottedLines);
        this.f7365u = (LinearLayout) this.f7347c.findViewById(R.id.videoMuteButton);
        this.f7366v = (TextView) this.f7347c.findViewById(R.id.videoMuteButtonText);
        this.f7367w = (LinearLayout) this.f7347c.findViewById(R.id.videoMicHzButton);
        this.f7368x = (TextView) this.f7347c.findViewById(R.id.videoMicHzButtonText);
        this.f7367w = (LinearLayout) this.f7347c.findViewById(R.id.videoMicHzButton);
        this.f7368x = (TextView) this.f7347c.findViewById(R.id.videoMicHzButtonText);
        this.f7369y = (LinearLayout) this.f7347c.findViewById(R.id.videoMicBitrateButton);
        this.f7370z = (TextView) this.f7347c.findViewById(R.id.videoMicBitrateButtonText);
    }

    private void r() {
        if (q0.T.x1()) {
            return;
        }
        q0.T.J(new View[]{this.f7358n});
        q0.T.J(new View[]{this.f7359o});
        q0.T.J(new View[]{this.f7360p});
        if (q0.T.f6907a.f7068e) {
            if (C0286o.f5642m.e("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA") > 30) {
                C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 30);
            }
        } else if (C0286o.f5642m.e("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA") > 30) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 30);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 0);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 0);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 1);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 1);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        if (q0.T.f6907a.f7068e) {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 60);
        } else {
            C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 60);
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            return;
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        this.f7346b.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(View view) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            return;
        }
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        this.f7346b.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        C0286o.f5642m.i("MUTE_VIDEO", !C0286o.f5642m.b("MUTE_VIDEO"));
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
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
        q0.T.e2(this.f7347c, this.f7345a, this.f7346b.a(), false);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r1
  0x0025: PHI (r1v1 int) = (r1v0 int), (r1v5 int) binds: [B:5:0x0016, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void z(android.view.View r5) {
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
            android.widget.FrameLayout r5 = r4.f7347c
            android.content.Context r0 = r4.f7345a
            s0.e0$a r1 = r4.f7346b
            boolean r1 = r1.a()
            r2 = 0
            q0.T.e2(r5, r0, r1, r2)
            r4.J()
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.e0.z(android.view.View):void");
    }

    public void setMicLabel(CharSequence charSequence) {
        this.f7363s.setText(charSequence);
    }
}
