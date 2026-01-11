package s0;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class r extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f7401a;

    /* renamed from: b, reason: collision with root package name */
    private final b f7402b;

    /* renamed from: c, reason: collision with root package name */
    FrameLayout f7403c;

    /* renamed from: d, reason: collision with root package name */
    ImageView f7404d;

    /* renamed from: e, reason: collision with root package name */
    ImageView f7405e;

    /* renamed from: f, reason: collision with root package name */
    ImageView f7406f;

    /* renamed from: g, reason: collision with root package name */
    LinearLayout f7407g;

    /* renamed from: h, reason: collision with root package name */
    LinearLayout f7408h;

    /* renamed from: i, reason: collision with root package name */
    SeekBar f7409i;

    /* renamed from: j, reason: collision with root package name */
    TextView f7410j;

    /* renamed from: k, reason: collision with root package name */
    Button f7411k;

    /* renamed from: l, reason: collision with root package name */
    Button f7412l;

    /* renamed from: m, reason: collision with root package name */
    Button f7413m;

    /* renamed from: n, reason: collision with root package name */
    Button f7414n;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
            if (q0.T.f6907a.f7082k0.size() <= 1) {
                i2 = 0;
            }
            if (z2) {
                C0286o.f5642m.l("USER_PREFS_BRACKET_INDEX", i2);
            }
            if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") != T.k.BRACKET.d()) {
                r.this.f7410j.setText("±");
            } else {
                try {
                    r.this.f7410j.setText("±" + String.format("%.1f", q0.T.f6907a.f7082k0.get(i2)));
                } catch (IndexOutOfBoundsException e2) {
                    e2.printStackTrace();
                }
            }
            r.this.f7402b.A(r.this.f7410j.getText());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public interface b {
        void A(CharSequence charSequence);

        void D(boolean z2);

        boolean a();

        void d();

        void i();

        void t();
    }

    public r(Context context, b bVar) {
        super(context);
        this.f7401a = context;
        this.f7402b = bVar;
        FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.photo_settings_container, (ViewGroup) null);
        this.f7403c = frameLayout;
        addView(frameLayout);
        i();
        q();
        r();
        if (q0.T.f6907a.f7091p) {
            this.f7409i.setMax(r3.f7082k0.size() - 1);
            if (C0286o.f5642m.e("USER_PREFS_BRACKET_INDEX") >= q0.T.f6907a.f7082k0.size()) {
                C0286o.f5642m.l("USER_PREFS_BRACKET_INDEX", Math.max(0, q0.T.f6907a.f7082k0.size() - 1));
            }
            this.f7409i.setProgress(C0286o.f5642m.e("USER_PREFS_BRACKET_INDEX"));
        }
        this.f7405e.setVisibility(8);
        Drawable progressDrawable = this.f7409i.getProgressDrawable();
        int i2 = C0286o.f5650q;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        progressDrawable.setColorFilter(i2, mode);
        this.f7409i.getThumb().setColorFilter(C0286o.f5650q, mode);
    }

    private void i() {
        this.f7404d = (ImageView) this.f7403c.findViewById(R.id.singleShootingButton);
        this.f7405e = (ImageView) this.f7403c.findViewById(R.id.hdrShootingButton);
        this.f7406f = (ImageView) this.f7403c.findViewById(R.id.bracketShootingButton);
        this.f7407g = (LinearLayout) this.f7403c.findViewById(R.id.bracketingFramesButtonsContainer);
        this.f7408h = (LinearLayout) this.f7403c.findViewById(R.id.bracketingExposureContainer);
        this.f7409i = (SeekBar) this.f7403c.findViewById(R.id.bracketingSeekBar);
        this.f7410j = (TextView) this.f7403c.findViewById(R.id.bracketText);
        this.f7411k = (Button) this.f7403c.findViewById(R.id.bracket2FramesButton);
        this.f7412l = (Button) this.f7403c.findViewById(R.id.bracket3FramesButton);
        this.f7413m = (Button) this.f7403c.findViewById(R.id.bracket5FramesButton);
        this.f7414n = (Button) this.f7403c.findViewById(R.id.bracket7FramesButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.PHOTO.d());
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.HDR.d());
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
        this.f7402b.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.BRACKET.d());
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        C0286o.f5642m.l("USER_PREFS_BRACKET_FRAME_COUNT", 2);
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        C0286o.f5642m.l("USER_PREFS_BRACKET_FRAME_COUNT", 3);
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        C0286o.f5642m.l("USER_PREFS_BRACKET_FRAME_COUNT", 5);
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(View view) {
        C0286o.f5642m.l("USER_PREFS_BRACKET_FRAME_COUNT", 7);
        q0.T.e2(this.f7403c, this.f7401a, this.f7402b.a(), false);
        r();
    }

    private void q() {
        this.f7404d.setOnClickListener(new View.OnClickListener() { // from class: s0.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7394a.j(view);
            }
        });
        this.f7405e.setOnClickListener(new View.OnClickListener() { // from class: s0.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7395a.k(view);
            }
        });
        this.f7406f.setOnClickListener(new View.OnClickListener() { // from class: s0.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7396a.l(view);
            }
        });
        this.f7409i.setOnSeekBarChangeListener(new a());
        this.f7411k.setOnClickListener(new View.OnClickListener() { // from class: s0.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7397a.m(view);
            }
        });
        this.f7412l.setOnClickListener(new View.OnClickListener() { // from class: s0.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7398a.n(view);
            }
        });
        this.f7413m.setOnClickListener(new View.OnClickListener() { // from class: s0.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7399a.o(view);
            }
        });
        this.f7414n.setOnClickListener(new View.OnClickListener() { // from class: s0.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7400a.p(view);
            }
        });
    }

    private void r() {
        ImageView imageView = this.f7404d;
        Context context = this.f7401a;
        T.f fVar = T.f.UNSET;
        q0.T.L1(imageView, context, fVar, false);
        q0.T.L1(this.f7405e, this.f7401a, fVar, false);
        q0.T.M1(this.f7406f, this.f7401a, fVar, false, true);
        q0.T.L1(this.f7411k, this.f7401a, fVar, false);
        q0.T.L1(this.f7412l, this.f7401a, fVar, false);
        q0.T.L1(this.f7413m, this.f7401a, fVar, false);
        q0.T.L1(this.f7414n, this.f7401a, fVar, false);
        q0.T.Q(new View[]{this.f7406f});
        if (C0286o.f5657t0) {
            q0.T.J(new View[]{this.f7406f});
        }
        int iE = C0286o.f5642m.e("USER_PREFS_BRACKET_FRAME_COUNT");
        if (iE == 2) {
            q0.T.L1(this.f7411k, this.f7401a, T.f.SET, false);
        } else if (iE == 3) {
            q0.T.L1(this.f7412l, this.f7401a, T.f.SET, false);
        } else if (iE == 5) {
            q0.T.L1(this.f7413m, this.f7401a, T.f.SET, false);
        } else if (iE == 7) {
            q0.T.L1(this.f7414n, this.f7401a, T.f.SET, false);
        }
        if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") != T.k.BRACKET.d()) {
            if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") == T.k.PHOTO.d()) {
                q0.T.L1(this.f7404d, this.f7401a, T.f.SET, false);
            } else {
                q0.T.L1(this.f7405e, this.f7401a, T.f.SET, false);
            }
            this.f7407g.setAlpha(0.33f);
            this.f7408h.setAlpha(0.33f);
            this.f7410j.setText("±");
            this.f7409i.setEnabled(false);
            this.f7411k.setEnabled(false);
            this.f7412l.setEnabled(false);
            this.f7413m.setEnabled(false);
            this.f7414n.setEnabled(false);
        } else {
            q0.T.M1(this.f7406f, this.f7401a, T.f.SET, false, true);
            this.f7407g.setAlpha(1.0f);
            this.f7408h.setAlpha(1.0f);
            if (q0.T.f6907a.f7082k0.size() > 0) {
                int iE2 = C0286o.f5642m.e("USER_PREFS_BRACKET_INDEX");
                this.f7410j.setText("±" + String.format("%.1f", q0.T.f6907a.f7082k0.get(iE2)));
                this.f7402b.A(this.f7410j.getText());
            }
            this.f7409i.setEnabled(true);
            this.f7411k.setEnabled(true);
            this.f7412l.setEnabled(true);
            this.f7413m.setEnabled(true);
            this.f7414n.setEnabled(true);
        }
        this.f7402b.D(false);
        this.f7402b.i();
        this.f7402b.t();
    }
}
