package s0;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.riseupgames.proshot2.R;
import n0.C0286o;
import q0.T;

/* renamed from: s0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0613i extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f7374a;

    /* renamed from: b, reason: collision with root package name */
    private final b f7375b;

    /* renamed from: c, reason: collision with root package name */
    FrameLayout f7376c;

    /* renamed from: d, reason: collision with root package name */
    FrameLayout f7377d;

    /* renamed from: e, reason: collision with root package name */
    LinearLayout f7378e;

    /* renamed from: f, reason: collision with root package name */
    LinearLayout f7379f;

    /* renamed from: g, reason: collision with root package name */
    LinearLayout f7380g;

    /* renamed from: h, reason: collision with root package name */
    LinearLayout f7381h;

    /* renamed from: i, reason: collision with root package name */
    Button f7382i;

    /* renamed from: j, reason: collision with root package name */
    Button f7383j;

    /* renamed from: k, reason: collision with root package name */
    Button f7384k;

    /* renamed from: l, reason: collision with root package name */
    SeekBar f7385l;

    /* renamed from: m, reason: collision with root package name */
    Button f7386m;

    /* renamed from: s0.i$a */
    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
            C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_TIME_INDEX", i2);
            C0613i.this.r();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* renamed from: s0.i$b */
    public interface b {
        void i();

        void x();
    }

    public C0613i(Context context, b bVar) {
        super(context);
        this.f7374a = context;
        this.f7375b = bVar;
        FrameLayout frameLayout = (FrameLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.light_painting_settings_container, (ViewGroup) null);
        this.f7376c = frameLayout;
        addView(frameLayout);
        i();
        this.f7385l.setMax(q0.T.f6917k.length - 1);
        q();
        r();
    }

    private void i() {
        this.f7377d = (FrameLayout) this.f7376c.findViewById(R.id.lightPaintingSettingsContainer);
        this.f7378e = (LinearLayout) this.f7376c.findViewById(R.id.lightPaintingLightModeButton);
        this.f7379f = (LinearLayout) this.f7376c.findViewById(R.id.lightPaintingWaterModeButton);
        this.f7380g = (LinearLayout) this.f7376c.findViewById(R.id.lightPaintingStarsModeButton);
        this.f7381h = (LinearLayout) this.f7376c.findViewById(R.id.lightPaintingBulbModeButton);
        this.f7382i = (Button) this.f7376c.findViewById(R.id.lightPaintingLowResButton);
        this.f7383j = (Button) this.f7376c.findViewById(R.id.lightPaintingHighResButton);
        this.f7384k = (Button) this.f7376c.findViewById(R.id.lightPaintingMaxResButton);
        this.f7385l = (SeekBar) this.f7376c.findViewById(R.id.lightPaintingLengthSeekBar);
        this.f7386m = (Button) this.f7376c.findViewById(R.id.lightPaintingLengthText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_MODE", 0);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
        this.f7375b.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_MODE", 1);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
        this.f7375b.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_MODE", 2);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
        this.f7375b.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_MODE", 3);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
        this.f7375b.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE", 0);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE", 1);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(View view) {
        C0286o.f5642m.l("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE", 2);
        q0.T.e2(this.f7376c, this.f7374a, false, false);
        r();
    }

    private void q() {
        this.f7378e.setOnClickListener(new View.OnClickListener() { // from class: s0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7338a.j(view);
            }
        });
        this.f7379f.setOnClickListener(new View.OnClickListener() { // from class: s0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7340a.k(view);
            }
        });
        this.f7380g.setOnClickListener(new View.OnClickListener() { // from class: s0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7342a.l(view);
            }
        });
        this.f7381h.setOnClickListener(new View.OnClickListener() { // from class: s0.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7344a.m(view);
            }
        });
        this.f7382i.setOnClickListener(new View.OnClickListener() { // from class: s0.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7371a.n(view);
            }
        });
        this.f7383j.setOnClickListener(new View.OnClickListener() { // from class: s0.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7372a.o(view);
            }
        });
        this.f7384k.setOnClickListener(new View.OnClickListener() { // from class: s0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7373a.p(view);
            }
        });
        this.f7385l.setOnSeekBarChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.f7385l.setProgress(C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX"));
        Drawable progressDrawable = this.f7385l.getProgressDrawable();
        int i2 = C0286o.f5650q;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        progressDrawable.setColorFilter(i2, mode);
        this.f7385l.getThumb().setColorFilter(C0286o.f5650q, mode);
        int i3 = q0.T.f6917k[C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX")];
        String str = i3 + " " + this.f7374a.getResources().getString(R.string.seconds_abbrev);
        if (i3 >= 9999) {
            str = "∞";
        } else if (i3 >= 60) {
            str = (i3 / 60) + " " + this.f7374a.getResources().getString(R.string.minutes_abbrev);
        }
        this.f7386m.setText(str);
        LinearLayout linearLayout = this.f7378e;
        Context context = this.f7374a;
        T.f fVar = T.f.UNSET;
        q0.T.L1(linearLayout, context, fVar, false);
        q0.T.L1(this.f7379f, this.f7374a, fVar, false);
        q0.T.L1(this.f7380g, this.f7374a, fVar, false);
        q0.T.L1(this.f7381h, this.f7374a, fVar, false);
        int iE = C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_MODE");
        if (iE == 0) {
            q0.T.L1(this.f7378e, this.f7374a, T.f.SET, false);
        } else if (iE == 1) {
            q0.T.L1(this.f7379f, this.f7374a, T.f.SET, false);
        } else if (iE == 2) {
            q0.T.L1(this.f7380g, this.f7374a, T.f.SET, false);
        } else if (iE == 3) {
            q0.T.L1(this.f7381h, this.f7374a, T.f.SET, false);
        }
        q0.T.L1(this.f7382i, this.f7374a, fVar, false);
        q0.T.L1(this.f7383j, this.f7374a, fVar, false);
        q0.T.L1(this.f7384k, this.f7374a, fVar, false);
        int iE2 = C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE");
        if (iE2 == 0) {
            q0.T.L1(this.f7382i, this.f7374a, T.f.SET, false);
        } else if (iE2 == 1) {
            q0.T.L1(this.f7383j, this.f7374a, T.f.SET, false);
        } else if (iE2 == 2) {
            q0.T.L1(this.f7384k, this.f7374a, T.f.SET, false);
        }
        this.f7375b.x();
    }
}
