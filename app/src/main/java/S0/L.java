package s0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.riseupgames.proshot2.R;
import n0.C0286o;

/* loaded from: classes.dex */
public class L extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    Context f7306a;

    /* renamed from: b, reason: collision with root package name */
    private final c f7307b;

    /* renamed from: c, reason: collision with root package name */
    LinearLayout f7308c;

    /* renamed from: d, reason: collision with root package name */
    LinearLayout f7309d;

    /* renamed from: e, reason: collision with root package name */
    ImageView f7310e;

    /* renamed from: f, reason: collision with root package name */
    ImageView f7311f;

    /* renamed from: g, reason: collision with root package name */
    LinearLayout f7312g;

    /* renamed from: h, reason: collision with root package name */
    Button f7313h;

    /* renamed from: i, reason: collision with root package name */
    Button f7314i;

    /* renamed from: j, reason: collision with root package name */
    Button f7315j;

    /* renamed from: k, reason: collision with root package name */
    Button f7316k;

    /* renamed from: l, reason: collision with root package name */
    SeekBar f7317l;

    /* renamed from: m, reason: collision with root package name */
    SeekBar f7318m;

    /* renamed from: n, reason: collision with root package name */
    Button f7319n;

    /* renamed from: o, reason: collision with root package name */
    Button f7320o;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
            C0286o.f5642m.l("USER_PREFS_TIMELAPSE_DURATION_INDEX", i2);
            L.this.p();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
            C0286o.f5642m.l("USER_PREFS_TIMELAPSE_INTERVAL_INDEX", i2);
            L.this.p();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public interface c {
        boolean a();

        void b();

        void c();

        void o(int i2);
    }

    public L(Context context, c cVar) {
        super(context);
        this.f7306a = context;
        this.f7307b = cVar;
        LinearLayout linearLayout = (LinearLayout) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.timelapse_settings_container, (ViewGroup) null);
        this.f7308c = linearLayout;
        addView(linearLayout);
        h();
        this.f7317l.setMax(q0.T.f6914h.length - 1);
        this.f7318m.setMax(q0.T.f6915i.length - 1);
        o();
        p();
    }

    private void h() {
        this.f7309d = (LinearLayout) this.f7308c.findViewById(R.id.timelapseSettingsContainer);
        this.f7310e = (ImageView) this.f7308c.findViewById(R.id.timelapsePhotoButton);
        this.f7311f = (ImageView) this.f7308c.findViewById(R.id.timelapseVideoButton);
        this.f7317l = (SeekBar) this.f7308c.findViewById(R.id.timelapseIntervalSeekBar);
        this.f7318m = (SeekBar) this.f7308c.findViewById(R.id.timelapseDurationSeekBar);
        this.f7319n = (Button) this.f7308c.findViewById(R.id.timelapseIntervalText);
        this.f7320o = (Button) this.f7308c.findViewById(R.id.timelapseDurationText);
        this.f7313h = (Button) this.f7308c.findViewById(R.id.timelapse24FPSButton);
        this.f7314i = (Button) this.f7308c.findViewById(R.id.timelapse25FPSButton);
        this.f7315j = (Button) this.f7308c.findViewById(R.id.timelapse30FPSButton);
        this.f7316k = (Button) this.f7308c.findViewById(R.id.timelapse60FPSButton);
        this.f7312g = (LinearLayout) this.f7308c.findViewById(R.id.timelapseFPSSection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 0);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 1);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 2);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 3);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO", 0);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
        this.f7307b.o(C0286o.f5574I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO", 1);
        q0.T.e2(this.f7308c, this.f7306a, this.f7307b.a(), false);
        p();
        this.f7307b.o(C0286o.f5574I);
    }

    private void o() {
        this.f7313h.setOnClickListener(new View.OnClickListener() { // from class: s0.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7300a.i(view);
            }
        });
        this.f7314i.setOnClickListener(new View.OnClickListener() { // from class: s0.G
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7301a.j(view);
            }
        });
        this.f7315j.setOnClickListener(new View.OnClickListener() { // from class: s0.H
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7302a.k(view);
            }
        });
        this.f7316k.setOnClickListener(new View.OnClickListener() { // from class: s0.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7303a.l(view);
            }
        });
        this.f7310e.setOnClickListener(new View.OnClickListener() { // from class: s0.J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7304a.m(view);
            }
        });
        this.f7311f.setOnClickListener(new View.OnClickListener() { // from class: s0.K
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f7305a.n(view);
            }
        });
        this.f7318m.setOnSeekBarChangeListener(new a());
        this.f7317l.setOnSeekBarChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fd A[Catch: IndexOutOfBoundsException -> 0x0081, TryCatch #0 {IndexOutOfBoundsException -> 0x0081, blocks: (B:3:0x000f, B:6:0x0055, B:8:0x0066, B:9:0x007b, B:20:0x00dd, B:22:0x00fd, B:24:0x0115, B:25:0x012a, B:28:0x0147, B:30:0x0158, B:31:0x016d, B:32:0x0173, B:33:0x0189, B:35:0x01b0, B:45:0x0206, B:47:0x0210, B:49:0x026a, B:48:0x023e, B:41:0x01df, B:42:0x01e9, B:43:0x01f3, B:44:0x01fd, B:26:0x012f, B:34:0x019e, B:13:0x0084, B:15:0x009c, B:17:0x00ad, B:18:0x00c2, B:19:0x00c7), top: B:54:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019e A[Catch: IndexOutOfBoundsException -> 0x0081, TryCatch #0 {IndexOutOfBoundsException -> 0x0081, blocks: (B:3:0x000f, B:6:0x0055, B:8:0x0066, B:9:0x007b, B:20:0x00dd, B:22:0x00fd, B:24:0x0115, B:25:0x012a, B:28:0x0147, B:30:0x0158, B:31:0x016d, B:32:0x0173, B:33:0x0189, B:35:0x01b0, B:45:0x0206, B:47:0x0210, B:49:0x026a, B:48:0x023e, B:41:0x01df, B:42:0x01e9, B:43:0x01f3, B:44:0x01fd, B:26:0x012f, B:34:0x019e, B:13:0x0084, B:15:0x009c, B:17:0x00ad, B:18:0x00c2, B:19:0x00c7), top: B:54:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01fd A[Catch: IndexOutOfBoundsException -> 0x0081, TryCatch #0 {IndexOutOfBoundsException -> 0x0081, blocks: (B:3:0x000f, B:6:0x0055, B:8:0x0066, B:9:0x007b, B:20:0x00dd, B:22:0x00fd, B:24:0x0115, B:25:0x012a, B:28:0x0147, B:30:0x0158, B:31:0x016d, B:32:0x0173, B:33:0x0189, B:35:0x01b0, B:45:0x0206, B:47:0x0210, B:49:0x026a, B:48:0x023e, B:41:0x01df, B:42:0x01e9, B:43:0x01f3, B:44:0x01fd, B:26:0x012f, B:34:0x019e, B:13:0x0084, B:15:0x009c, B:17:0x00ad, B:18:0x00c2, B:19:0x00c7), top: B:54:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0210 A[Catch: IndexOutOfBoundsException -> 0x0081, TryCatch #0 {IndexOutOfBoundsException -> 0x0081, blocks: (B:3:0x000f, B:6:0x0055, B:8:0x0066, B:9:0x007b, B:20:0x00dd, B:22:0x00fd, B:24:0x0115, B:25:0x012a, B:28:0x0147, B:30:0x0158, B:31:0x016d, B:32:0x0173, B:33:0x0189, B:35:0x01b0, B:45:0x0206, B:47:0x0210, B:49:0x026a, B:48:0x023e, B:41:0x01df, B:42:0x01e9, B:43:0x01f3, B:44:0x01fd, B:26:0x012f, B:34:0x019e, B:13:0x0084, B:15:0x009c, B:17:0x00ad, B:18:0x00c2, B:19:0x00c7), top: B:54:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x023e A[Catch: IndexOutOfBoundsException -> 0x0081, TryCatch #0 {IndexOutOfBoundsException -> 0x0081, blocks: (B:3:0x000f, B:6:0x0055, B:8:0x0066, B:9:0x007b, B:20:0x00dd, B:22:0x00fd, B:24:0x0115, B:25:0x012a, B:28:0x0147, B:30:0x0158, B:31:0x016d, B:32:0x0173, B:33:0x0189, B:35:0x01b0, B:45:0x0206, B:47:0x0210, B:49:0x026a, B:48:0x023e, B:41:0x01df, B:42:0x01e9, B:43:0x01f3, B:44:0x01fd, B:26:0x012f, B:34:0x019e, B:13:0x0084, B:15:0x009c, B:17:0x00ad, B:18:0x00c2, B:19:0x00c7), top: B:54:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.L.p():void");
    }
}
