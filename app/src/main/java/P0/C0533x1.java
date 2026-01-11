package p0;

import B.Z;
import android.animation.LayoutTransition;
import android.app.RecoverableSecurityException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import android.util.Size;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.fragment.app.AbstractActivityC0157u;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.ViewCameraButton;
import com.riseupgames.proshot2.views.ProShotVideoView;
import com.riseupgames.proshot2.views.TouchImageView;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import n0.C0280i;
import n0.C0286o;
import q0.AbstractC0578o;
import q0.T;
import t.C0631b;

/* renamed from: p0.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0533x1 extends M5 implements TouchImageView.c {
    private static ExecutorService S1 = Executors.newFixedThreadPool(4);
    private static Future T1;

    /* renamed from: C0, reason: collision with root package name */
    private Runnable f6647C0;

    /* renamed from: D0, reason: collision with root package name */
    ProgressBar f6648D0;

    /* renamed from: E0, reason: collision with root package name */
    LinearLayout f6649E0;

    /* renamed from: F0, reason: collision with root package name */
    View f6650F0;

    /* renamed from: G0, reason: collision with root package name */
    View f6651G0;

    /* renamed from: H0, reason: collision with root package name */
    View f6652H0;

    /* renamed from: I0, reason: collision with root package name */
    FrameLayout f6653I0;

    /* renamed from: J0, reason: collision with root package name */
    LinearLayout f6654J0;
    private GestureDetector J1;

    /* renamed from: K0, reason: collision with root package name */
    LinearLayout f6655K0;
    private GestureDetector K1;

    /* renamed from: L0, reason: collision with root package name */
    ImageView f6656L0;

    /* renamed from: M0, reason: collision with root package name */
    ImageView f6657M0;
    private f M1;

    /* renamed from: N0, reason: collision with root package name */
    ImageView f6658N0;

    /* renamed from: O0, reason: collision with root package name */
    LinearLayout f6659O0;

    /* renamed from: P0, reason: collision with root package name */
    TextView f6660P0;

    /* renamed from: Q0, reason: collision with root package name */
    LinearLayout f6661Q0;

    /* renamed from: R0, reason: collision with root package name */
    ImageView f6662R0;

    /* renamed from: S0, reason: collision with root package name */
    FrameLayout f6663S0;

    /* renamed from: T0, reason: collision with root package name */
    FrameLayout f6664T0;

    /* renamed from: U0, reason: collision with root package name */
    LinearLayout f6665U0;

    /* renamed from: V0, reason: collision with root package name */
    FrameLayout f6666V0;

    /* renamed from: W0, reason: collision with root package name */
    ImageView f6667W0;

    /* renamed from: X0, reason: collision with root package name */
    ImageView f6668X0;

    /* renamed from: Y0, reason: collision with root package name */
    LinearLayout f6669Y0;

    /* renamed from: Z0, reason: collision with root package name */
    SeekBar f6670Z0;

    /* renamed from: a1, reason: collision with root package name */
    TextView f6671a1;

    /* renamed from: b1, reason: collision with root package name */
    FrameLayout f6672b1;

    /* renamed from: c1, reason: collision with root package name */
    TextView f6673c1;

    /* renamed from: d1, reason: collision with root package name */
    TextView f6674d1;

    /* renamed from: e1, reason: collision with root package name */
    TextView f6675e1;

    /* renamed from: f1, reason: collision with root package name */
    TextView f6676f1;

    /* renamed from: g1, reason: collision with root package name */
    TextView f6678g1;

    /* renamed from: h1, reason: collision with root package name */
    TextView f6680h1;
    FrameLayout i1;
    TextView j1;
    TextView k1;
    LinearLayout l1;

    /* renamed from: m0, reason: collision with root package name */
    Handler f6685m0;
    RelativeLayout m1;

    /* renamed from: n0, reason: collision with root package name */
    private View f6686n0;
    ViewCameraButton n1;
    TextView o1;

    /* renamed from: p0, reason: collision with root package name */
    Uri f6688p0;
    TextView p1;
    TextView q1;

    /* renamed from: r0, reason: collision with root package name */
    long f6690r0;
    TextView r1;

    /* renamed from: s0, reason: collision with root package name */
    long f6691s0;
    TextView s1;
    View t1;

    /* renamed from: g0, reason: collision with root package name */
    private final int f6677g0 = 50;

    /* renamed from: h0, reason: collision with root package name */
    private final int f6679h0 = 2002;

    /* renamed from: i0, reason: collision with root package name */
    private final int f6681i0 = 3003;

    /* renamed from: j0, reason: collision with root package name */
    private final int f6682j0 = 4147;

    /* renamed from: k0, reason: collision with root package name */
    private final int f6683k0 = 7777;

    /* renamed from: l0, reason: collision with root package name */
    private final int f6684l0 = 8888;

    /* renamed from: o0, reason: collision with root package name */
    public String f6687o0 = "";

    /* renamed from: q0, reason: collision with root package name */
    int f6689q0 = -1;

    /* renamed from: t0, reason: collision with root package name */
    boolean f6692t0 = false;

    /* renamed from: u0, reason: collision with root package name */
    boolean f6693u0 = false;

    /* renamed from: v0, reason: collision with root package name */
    TouchImageView f6694v0 = null;

    /* renamed from: w0, reason: collision with root package name */
    ProShotVideoView f6695w0 = null;

    /* renamed from: x0, reason: collision with root package name */
    e f6696x0 = null;

    /* renamed from: y0, reason: collision with root package name */
    j f6697y0 = null;

    /* renamed from: z0, reason: collision with root package name */
    Handler f6698z0 = null;

    /* renamed from: A0, reason: collision with root package name */
    boolean f6645A0 = false;

    /* renamed from: B0, reason: collision with root package name */
    private Handler f6646B0 = new Handler(Looper.getMainLooper());
    int u1 = 0;
    MediaPlayer v1 = null;
    boolean w1 = false;
    boolean x1 = false;
    Handler y1 = new Handler();
    boolean z1 = false;
    boolean A1 = false;
    int B1 = 0;
    boolean C1 = false;
    boolean D1 = false;
    boolean E1 = false;
    boolean F1 = false;
    private boolean G1 = false;
    boolean H1 = false;
    boolean I1 = false;
    final Intent L1 = new Intent("android.intent.action.SEND");
    boolean N1 = false;
    boolean O1 = false;
    boolean P1 = false;
    private final Runnable Q1 = new b();
    BitmapDrawable R1 = null;

    /* renamed from: p0.x1$a */
    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            C0533x1.this.o3();
            C0533x1 c0533x1 = C0533x1.this;
            c0533x1.z1 = false;
            c0533x1.v1.setVolume(100.0f, 100.0f);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z2) throws IllegalStateException {
            MediaPlayer mediaPlayer;
            C0533x1 c0533x1 = C0533x1.this;
            if (c0533x1.z1) {
                return;
            }
            if (z2 && (mediaPlayer = c0533x1.v1) != null) {
                try {
                    c0533x1.x1 = false;
                    if (!c0533x1.A1) {
                        c0533x1.A1 = true;
                        c0533x1.z1 = true;
                        mediaPlayer.setVolume(0.0f, 0.0f);
                        C0533x1.this.p3();
                        C0533x1.this.f6685m0.postDelayed(new Runnable() { // from class: p0.w1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f6636a.b();
                            }
                        }, 100L);
                        return;
                    }
                    if (mediaPlayer.isPlaying()) {
                        C0533x1.this.f6695w0.pause();
                    }
                    C0533x1.this.v1.seekTo(i2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            C0533x1 c0533x12 = C0533x1.this;
            if (!c0533x12.A1 || c0533x12.f6695w0.getBackground() == null) {
                return;
            }
            C0533x1.this.f6695w0.setBackground(null);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            try {
                MediaPlayer mediaPlayer = C0533x1.this.v1;
                if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                    return;
                }
                C0533x1.this.C1 = true;
            } catch (Exception unused) {
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            C0533x1 c0533x1 = C0533x1.this;
            if (c0533x1.C1) {
                c0533x1.f6695w0.start();
                C0533x1.this.f6668X0.setVisibility(8);
                C0533x1.this.f6667W0.setVisibility(0);
            }
            C0533x1.this.C1 = false;
        }
    }

    /* renamed from: p0.x1$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0533x1 c0533x1 = C0533x1.this;
            if (!c0533x1.O1) {
                c0533x1.y1.postDelayed(this, 100L);
                return;
            }
            MediaPlayer mediaPlayer = c0533x1.v1;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.getDuration();
                    int currentPosition = C0533x1.this.v1.getCurrentPosition();
                    C0533x1 c0533x12 = C0533x1.this;
                    if (c0533x12.A1) {
                        c0533x12.f6671a1.setText(q0.T.Y1(currentPosition / 1000));
                    } else {
                        c0533x12.f6671a1.setText(q0.T.Y1(c0533x12.B1 / 1000));
                    }
                    C0533x1.this.f6670Z0.setProgress(currentPosition);
                } catch (Exception unused) {
                }
                C0533x1.this.y1.postDelayed(this, 15L);
            }
        }
    }

    /* renamed from: p0.x1$c */
    class c implements ProShotVideoView.a {
        c() {
        }

        @Override // com.riseupgames.proshot2.views.ProShotVideoView.a
        public void a() {
            C0533x1 c0533x1 = C0533x1.this;
            c0533x1.w1 = true;
            c0533x1.A1 = true;
            c0533x1.x1 = false;
            if (c0533x1.f6670Z0.isPressed()) {
                return;
            }
            C0533x1.this.f6668X0.setVisibility(8);
            C0533x1.this.f6667W0.setVisibility(0);
        }

        @Override // com.riseupgames.proshot2.views.ProShotVideoView.a
        public void b() {
            C0533x1 c0533x1 = C0533x1.this;
            c0533x1.w1 = false;
            c0533x1.x1 = false;
            c0533x1.A4(true, true);
            C0533x1.this.f6668X0.setVisibility(0);
            C0533x1.this.f6667W0.setVisibility(8);
        }
    }

    /* renamed from: p0.x1$d */
    class d implements AbstractC0578o.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ContentResolver f6702a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f6703b;

        /* renamed from: p0.x1$d$a */
        class a implements T.n.a {
            a() {
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
            @Override // q0.T.n.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void b() throws java.lang.IllegalStateException, java.io.FileNotFoundException {
                /*
                    r5 = this;
                    r0 = 0
                    n0.C0286o.f5643m0 = r0
                    n0.C0286o.f5645n0 = r0
                    p0.x1$d r1 = p0.C0533x1.d.this
                    p0.x1 r1 = p0.C0533x1.this
                    int r2 = r1.f6689q0
                    r3 = 2
                    if (r2 != r3) goto L3a
                    com.riseupgames.proshot2.views.ProShotVideoView r1 = r1.f6695w0
                    if (r1 == 0) goto L3a
                    boolean r1 = r1.isPlaying()
                    if (r1 == 0) goto L21
                    p0.x1$d r1 = p0.C0533x1.d.this
                    p0.x1 r1 = p0.C0533x1.this
                    com.riseupgames.proshot2.views.ProShotVideoView r1 = r1.f6695w0
                    r1.pause()
                L21:
                    p0.x1$d r1 = p0.C0533x1.d.this     // Catch: java.lang.Exception -> L36
                    p0.x1 r1 = p0.C0533x1.this     // Catch: java.lang.Exception -> L36
                    android.media.MediaPlayer r1 = r1.v1     // Catch: java.lang.Exception -> L36
                    if (r1 == 0) goto L3a
                    r1.stop()     // Catch: java.lang.Exception -> L36
                    p0.x1$d r1 = p0.C0533x1.d.this     // Catch: java.lang.Exception -> L36
                    p0.x1 r1 = p0.C0533x1.this     // Catch: java.lang.Exception -> L36
                    android.media.MediaPlayer r1 = r1.v1     // Catch: java.lang.Exception -> L36
                    r1.reset()     // Catch: java.lang.Exception -> L36
                    goto L3a
                L36:
                    r1 = move-exception
                    r1.printStackTrace()
                L3a:
                    p0.x1$d r1 = p0.C0533x1.d.this     // Catch: java.lang.Exception -> L56
                    android.content.Context r1 = r1.f6703b     // Catch: java.lang.Exception -> L56
                    android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L56
                    p0.x1$d r2 = p0.C0533x1.d.this     // Catch: java.lang.Exception -> L56
                    p0.x1 r2 = p0.C0533x1.this     // Catch: java.lang.Exception -> L56
                    android.net.Uri r2 = r2.f6688p0     // Catch: java.lang.Exception -> L56
                    android.provider.DocumentsContract.deleteDocument(r1, r2)     // Catch: java.lang.Exception -> L56
                    r1 = 1
                    java.lang.String r2 = "Delete"
                    java.lang.String r3 = "File permanently deleted"
                    android.util.Log.d(r2, r3)     // Catch: java.lang.Exception -> L54
                    goto L80
                L54:
                    r2 = move-exception
                    goto L58
                L56:
                    r2 = move-exception
                    r1 = r0
                L58:
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    r3.<init>()
                    java.lang.String r4 = "Failed to delete "
                    r3.append(r4)
                    p0.x1$d r4 = p0.C0533x1.d.this
                    p0.x1 r4 = p0.C0533x1.this
                    android.net.Uri r4 = r4.f6688p0
                    r3.append(r4)
                    java.lang.String r4 = ": "
                    r3.append(r4)
                    java.lang.String r2 = r2.getMessage()
                    r3.append(r2)
                    java.lang.String r2 = r3.toString()
                    java.lang.String r3 = "DeleteFail"
                    android.util.Log.e(r3, r2)
                L80:
                    if (r1 != 0) goto La8
                    p0.x1$d r1 = p0.C0533x1.d.this
                    p0.x1 r1 = p0.C0533x1.this
                    p0.C0533x1.f3(r1)
                    p0.x1$d r1 = p0.C0533x1.d.this
                    p0.x1 r1 = p0.C0533x1.this
                    r2 = 2131624186(0x7f0e00fa, float:1.8875545E38)
                    java.lang.String r1 = r1.q0(r2)
                    java.lang.String r2 = ""
                    q0.T$m r0 = q0.T.m.A2(r2, r1, r0)
                    p0.x1$d r5 = p0.C0533x1.d.this
                    p0.x1 r5 = p0.C0533x1.this
                    androidx.fragment.app.J r5 = r5.Y()
                    java.lang.String r1 = "dialog"
                    r0.x2(r5, r1)
                    goto Laf
                La8:
                    p0.x1$d r5 = p0.C0533x1.d.this
                    p0.x1 r5 = p0.C0533x1.this
                    p0.C0533x1.i3(r5)
                Laf:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.d.a.b():void");
            }

            @Override // q0.T.n.a
            public void c() {
                C0533x1.this.n3();
            }
        }

        d(ContentResolver contentResolver, Context context) {
            this.f6702a = contentResolver;
            this.f6703b = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        @Override // q0.AbstractC0578o.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(android.net.Uri r11) {
            /*
                r10 = this;
                r0 = 0
                r1 = 1
                if (r11 == 0) goto L38
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 30
                if (r2 >= r3) goto Lb
                goto L38
            Lb:
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.content.IntentSender.SendIntentException -> L32
                r2.<init>()     // Catch: android.content.IntentSender.SendIntentException -> L32
                r2.add(r11)     // Catch: android.content.IntentSender.SendIntentException -> L32
                android.content.ContentResolver r11 = r10.f6702a     // Catch: android.content.IntentSender.SendIntentException -> L32
                android.app.PendingIntent r11 = p0.AbstractC0549y1.a(r11, r2, r1)     // Catch: android.content.IntentSender.SendIntentException -> L32
                p0.x1 r2 = p0.C0533x1.this     // Catch: android.content.IntentSender.SendIntentException -> L32
                android.content.IntentSender r3 = r11.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L32
                r8 = 0
                r9 = 0
                r4 = 4147(0x1033, float:5.811E-42)
                r5 = 0
                r6 = 0
                r7 = 0
                r2.j2(r3, r4, r5, r6, r7, r8, r9)     // Catch: android.content.IntentSender.SendIntentException -> L32
                n0.C0286o.f5643m0 = r1     // Catch: android.content.IntentSender.SendIntentException -> L2f
                n0.C0286o.f5645n0 = r1     // Catch: android.content.IntentSender.SendIntentException -> L2f
                r2 = r0
                goto L39
            L2f:
                r11 = move-exception
                r2 = r0
                goto L34
            L32:
                r11 = move-exception
                r2 = r1
            L34:
                r11.printStackTrace()
                goto L39
            L38:
                r2 = r1
            L39:
                if (r2 == 0) goto L6f
                n0.C0286o.f5643m0 = r1
                n0.C0286o.f5645n0 = r1
                p0.x1$d$a r11 = new p0.x1$d$a
                r11.<init>()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                p0.x1 r3 = p0.C0533x1.this
                r4 = 2131624015(0x7f0e004f, float:1.8875198E38)
                java.lang.String r3 = r3.q0(r4)
                r2.append(r3)
                java.lang.String r3 = "?"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.String r3 = ""
                q0.T$n r11 = q0.T.n.H2(r3, r2, r1, r0, r11)
                p0.x1 r10 = p0.C0533x1.this
                androidx.fragment.app.J r10 = r10.Y()
                java.lang.String r0 = "dialog"
                r11.x2(r10, r0)
            L6f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.d.a(android.net.Uri):void");
        }
    }

    /* renamed from: p0.x1$e */
    class e extends AsyncTask {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f6706a;

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f6707b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f6708c = false;

        public e(ImageView imageView, VideoView videoView) {
            this.f6706a = new WeakReference(imageView);
            this.f6707b = new WeakReference(videoView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            C0533x1.this.f6661Q0.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:71:0x010f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0110 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.graphics.Bitmap doInBackground(java.lang.Boolean... r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 273
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.e.doInBackground(java.lang.Boolean[]):android.graphics.Bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            WeakReference weakReference;
            C0533x1.this.f6648D0.setVisibility(8);
            C0533x1.this.f6648D0.setIndeterminate(false);
            if (bitmap != null) {
                C0533x1 c0533x1 = C0533x1.this;
                int i2 = c0533x1.f6689q0;
                if (i2 == 1 && (weakReference = this.f6706a) != null) {
                    ImageView imageView = (ImageView) weakReference.get();
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                        C0533x1.this.f6645A0 = true;
                    }
                } else if (i2 == 2 && this.f6707b != null) {
                    AbstractActivityC0157u abstractActivityC0157uK = c0533x1.K();
                    if (((VideoView) this.f6707b.get()) != null && abstractActivityC0157uK != null) {
                        BitmapDrawable bitmapDrawable = C0533x1.this.R1;
                        if (bitmapDrawable != null && bitmapDrawable.getBitmap() != null) {
                            C0533x1.this.R1.getBitmap().recycle();
                        }
                        C0533x1.this.R1 = new BitmapDrawable(abstractActivityC0157uK.getResources(), bitmap);
                        C0533x1 c0533x12 = C0533x1.this;
                        c0533x12.f6695w0.setBackground(c0533x12.R1);
                        C0533x1.this.f6695w0.setAlpha(1.0f);
                        C0533x1.this.f6645A0 = true;
                    }
                }
            }
            cancel(true);
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            super.onCancelled();
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            if (this.f6708c || C0533x1.this.K() == null) {
                Log.e("ProShot", "returned early form BitmapWorker");
            } else {
                super.onPreExecute();
            }
        }
    }

    /* renamed from: p0.x1$f */
    public interface f {
        int b();

        void d1();

        void y0(boolean... zArr);
    }

    /* renamed from: p0.x1$g */
    private class g extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (f3 > 500.0f && Math.abs(f2) < Math.abs(f3) * 0.5f) {
                C0533x1.this.s3();
            }
            return super.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            ProShotVideoView proShotVideoView = C0533x1.this.f6695w0;
            if (proShotVideoView != null && proShotVideoView.isPlaying()) {
                C0533x1.this.A4(!r0.P1, false);
            }
            return super.onSingleTapConfirmed(motionEvent);
        }

        private g() {
        }
    }

    /* renamed from: p0.x1$h */
    private class h extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (f3 > 500.0f && Math.abs(f2) < Math.abs(f3) * 0.5f) {
                C0533x1.this.s3();
            }
            return super.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            C0286o.f5642m.i("HIDE_CAMERA_ROLL_UI", !C0286o.f5642m.b("HIDE_CAMERA_ROLL_UI"));
            C0533x1.this.A4(!r0.P1, true);
            return super.onSingleTapConfirmed(motionEvent);
        }

        private h() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0.x1$i */
    class i extends AsyncTask {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            C0533x1.this.f6674d1.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i() {
            C0533x1.this.f6674d1.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j() {
            C0533x1.this.p1.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k() {
            C0533x1.this.q1.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(boolean z2) {
            if (z2) {
                C0533x1.this.f6662R0.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(String str, String str2, String str3, String str4, String str5) {
            C0533x1.this.k1.setText(str);
            C0533x1.this.y4(str2, str3);
            String str6 = str4 + " FPS";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, str6.length(), 33);
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), str6.length() - 3, str6.length(), 33);
            int i2 = C0286o.t1;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), str6.length() - 3, str6.length(), 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), str6.length() - 4, str6.length() - 3, 33);
            C0533x1.this.p1.setText(spannableStringBuilder);
            String str7 = str5 + " MBIT/S";
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
            spannableStringBuilder2.setSpan(new TypefaceSpan(C0286o.r1), 0, str7.length(), 33);
            spannableStringBuilder2.setSpan(new TypefaceSpan(C0286o.q1), str7.length() - 6, str7.length(), 33);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(i2), str7.length() - 6, str7.length(), 33);
            spannableStringBuilder2.setSpan(new ScaleXSpan(0.5f), str7.length() - 7, str7.length() - 6, 33);
            C0533x1.this.q1.setText(spannableStringBuilder2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) throws Throwable {
            MediaMetadataRetriever mediaMetadataRetriever;
            String str;
            int i2;
            final String str2;
            final String str3;
            final String string;
            final String string2;
            MediaMetadataRetriever mediaMetadataRetriever2 = null;
            try {
                AbstractActivityC0157u abstractActivityC0157uK = C0533x1.this.K();
                try {
                    if (abstractActivityC0157uK != null) {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                        } catch (Exception e2) {
                            e = e2;
                            mediaMetadataRetriever = null;
                        } catch (Throwable th) {
                            th = th;
                            if (0 != 0) {
                                mediaMetadataRetriever2.release();
                            }
                            throw th;
                        }
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = C0533x1.this.K().getContentResolver().openFileDescriptor(C0533x1.this.f6688p0, "r");
                            try {
                                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                final boolean z2 = false;
                                if (strExtractMetadata != null) {
                                    i2 = Integer.parseInt(strExtractMetadata);
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    long j2 = i2;
                                    str = String.format("%02d:%02d", Long.valueOf(timeUnit.toMinutes(j2)), Long.valueOf(timeUnit.toSeconds(j2) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j2))));
                                } else {
                                    str = "0:00";
                                    i2 = 0;
                                }
                                final String str4 = str;
                                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                                if (strExtractMetadata2 == null) {
                                    abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.A1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f6166a.h();
                                        }
                                    });
                                    str2 = "-";
                                } else {
                                    str2 = strExtractMetadata2;
                                }
                                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                                if (strExtractMetadata3 == null) {
                                    abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.B1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f6176a.i();
                                        }
                                    });
                                    str3 = "-";
                                } else {
                                    str3 = strExtractMetadata3;
                                }
                                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(32);
                                if (strExtractMetadata4 != null) {
                                    strExtractMetadata4 = "" + ((int) (((int) Float.parseFloat(strExtractMetadata4)) / (i2 / 1000.0f)));
                                }
                                if (strExtractMetadata4 == null) {
                                    String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(25);
                                    if (strExtractMetadata5 != null) {
                                        string = Integer.toString((int) Float.parseFloat(strExtractMetadata5));
                                    } else {
                                        abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.C1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f6187a.j();
                                            }
                                        });
                                        string = "-";
                                    }
                                } else {
                                    string = strExtractMetadata4;
                                }
                                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(20);
                                if (strExtractMetadata6 != null) {
                                    string2 = Long.toString(Long.parseLong(strExtractMetadata6) / 1048576);
                                } else {
                                    abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.D1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f6198a.k();
                                        }
                                    });
                                    string2 = "-";
                                }
                                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(23);
                                if (strExtractMetadata7 != null && !strExtractMetadata7.equals("")) {
                                    z2 = true;
                                }
                                abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.E1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f6208a.l(z2);
                                    }
                                });
                                abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.F1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f6222a.m(str4, str2, str3, string, string2);
                                    }
                                });
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                            if (mediaMetadataRetriever != null) {
                                mediaMetadataRetriever.release();
                            }
                            return null;
                        }
                        mediaMetadataRetriever.release();
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e4) {
                Log.e("", "Video error happened");
                e4.printStackTrace();
            }
            return null;
        }

        private i() {
        }
    }

    /* renamed from: p0.x1$j */
    class j extends AsyncTask {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f6713a;

        public j(ImageView imageView) {
            this.f6713a = new WeakReference(imageView);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Boolean... boolArr) {
            if (C0533x1.this.K() != null) {
                try {
                    Size size = new Size(800, 600);
                    J.a aVarI = C0280i.l().i(AbstractC0578o.l(C0533x1.this.K()), C0533x1.this.f6687o0, true, false);
                    return q0.T.I1(C0533x1.this.K(), C0533x1.this.f6688p0, size, aVarI != null ? aVarI.g("Orientation", 0) : 0, true);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            ImageView imageView;
            e eVar = C0533x1.this.f6696x0;
            if (eVar == null || eVar.getStatus() != AsyncTask.Status.RUNNING) {
                C0533x1.this.f6648D0.setVisibility(8);
                C0533x1.this.f6648D0.setIndeterminate(false);
            }
            super.onPostExecute(bitmap);
            if (bitmap == null || (imageView = (ImageView) this.f6713a.get()) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            C0533x1.this.f6645A0 = true;
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            super.onCancelled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A3(G.a aVar) {
        C0280i.l().F(aVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A4(boolean z2, boolean z3) {
        if (z2 && C0286o.f5642m.b("HIDE_CAMERA_ROLL_UI")) {
            z2 = false;
            z3 = false;
        }
        if (this.H1) {
            this.f6654J0.setVisibility(0);
            this.l1.setVisibility(8);
            this.f6654J0.setAlpha(1.0f);
            return;
        }
        if (z2) {
            this.P1 = true;
            this.l1.setVisibility(0);
            this.f6654J0.setVisibility(0);
            if (z3) {
                this.l1.animate().alpha(1.0f).setDuration(300L).withLayer();
                this.f6654J0.animate().alpha(1.0f).setDuration(300L).withLayer();
                this.f6659O0.animate().alpha(1.0f).setDuration(300L).withLayer();
                return;
            } else {
                this.l1.setAlpha(1.0f);
                this.f6654J0.setAlpha(1.0f);
                this.f6659O0.setAlpha(1.0f);
                return;
            }
        }
        this.P1 = false;
        if (z3) {
            this.l1.animate().alpha(0.0f).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: p0.E0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6207a.f4();
                }
            });
            this.f6654J0.animate().alpha(0.0f).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: p0.P0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6296a.g4();
                }
            });
            this.f6659O0.animate().alpha(0.0f).setDuration(300L).withLayer();
        } else {
            this.l1.setAlpha(0.0f);
            this.l1.setVisibility(8);
            this.f6654J0.setAlpha(0.0f);
            this.f6654J0.setVisibility(4);
            this.f6659O0.setAlpha(0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B3(View view, int i2) {
        if (view != null) {
            view.animate().translationYBy(-i2).setDuration(0L);
        }
    }

    private void B4() {
        T.m.A2("", "Insufficient permission to modify file.", false).x2(Y(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C3(final View view, final int i2) {
        this.M1.y0(new boolean[0]);
        this.I1 = false;
        this.f6685m0.postDelayed(new Runnable() { // from class: p0.p1
            @Override // java.lang.Runnable
            public final void run() {
                C0533x1.B3(view, i2);
            }
        }, 100L);
    }

    private void C4() {
        T.m.A2("", k0().getString(R.string.error_opening_editor), false).x2(Y(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(final View view, final int i2) {
        view.clearAnimation();
        this.f6685m0.post(new Runnable() { // from class: p0.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6574a.C3(view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(MediaPlayer mediaPlayer, int i2, int i3) {
        ProShotVideoView proShotVideoView;
        if (this.M1 == null || this.f6686n0 == null) {
            return;
        }
        this.f6652H0.forceLayout();
        try {
            if (!mediaPlayer.isPlaying() || (proShotVideoView = this.f6695w0) == null) {
                return;
            }
            proShotVideoView.setBackground(null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F3(MediaPlayer mediaPlayer) {
        this.v1 = mediaPlayer;
        this.f6672b1.setVisibility(0);
        this.f6670Z0.setProgress(0);
        try {
            this.B1 = this.v1.getDuration();
        } catch (Exception unused) {
        }
        this.f6670Z0.setMax(this.B1);
        this.y1.removeCallbacksAndMessages(null);
        this.y1.postDelayed(this.Q1, 15L);
        this.v1.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: p0.n1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i2, int i3) {
                this.f6569a.E3(mediaPlayer2, i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G3(View view, MotionEvent motionEvent) {
        this.J1.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H3(MediaPlayer mediaPlayer) {
        this.w1 = false;
        this.A1 = false;
        this.x1 = true;
        A4(true, true);
        this.f6668X0.setVisibility(0);
        this.f6667W0.setVisibility(8);
        this.f6695w0.seekTo(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I3() {
        h4();
        this.f6666V0.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J3(MediaPlayer mediaPlayer, int i2, int i3) {
        if (this.w1 && K() != null) {
            K().runOnUiThread(new Runnable() { // from class: p0.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6546a.I3();
                }
            });
        }
        this.w1 = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.v1.isPlaying()) {
            return;
        }
        this.f6666V0.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean L3(View view, MotionEvent motionEvent) {
        this.K1.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M3() {
        C0286o.f5643m0 = false;
        C0286o.f5645n0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N3() {
        C0286o.f5643m0 = false;
        C0286o.f5645n0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O3() {
        if (this.N1) {
            return;
        }
        C0286o.f5643m0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ B.Z R3(View view, B.Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        f fVar = this.M1;
        int iB = fVar != null ? fVar.b() : 1;
        if (iB == 0) {
            view.setPadding(c0631bF.f7426a, 0, (int) C0286o.f5600V, 0);
        } else if (iB == 8) {
            view.setPadding((int) C0286o.f5600V, 0, c0631bF.f7428c, 0);
        } else {
            view.setPadding(0, 0, 0, 0);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ B.Z S3(View view, B.Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        f fVar = this.M1;
        int iB = fVar != null ? fVar.b() : 1;
        if (iB == 0) {
            view.setPadding(c0631bF.f7426a, 0, (int) C0286o.f5600V, 0);
        } else if (iB == 8) {
            view.setPadding((int) C0286o.f5600V, 0, c0631bF.f7428c, 0);
        } else {
            view.setPadding(0, 0, 0, 0);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T3(Context context, View view) {
        Object obj = this.M1;
        if (obj != null) {
            Context context2 = (Context) obj;
            if (Build.VERSION.SDK_INT < 30 || q4(this.f6688p0, context2, 8888)) {
                try {
                    Intent intent = new Intent("android.intent.action.EDIT");
                    intent.setDataAndType(this.f6688p0, context.getContentResolver().getType(this.f6688p0));
                    intent.addFlags(3);
                    intent.putExtra("output", this.f6688p0);
                    Iterator<ResolveInfo> it = context2.getPackageManager().queryIntentActivities(intent, 65536).iterator();
                    while (it.hasNext()) {
                        context2.grantUriPermission(it.next().activityInfo.packageName, this.f6688p0, 3);
                    }
                    h2(Intent.createChooser(intent, k0().getString(R.string.select_an_editor)), 2002);
                    C0286o.f5643m0 = true;
                } catch (Exception unused) {
                    C4();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        C0286o.f5642m.i("HIDE_CAMERA_ROLL_UI", !C0286o.f5642m.b("HIDE_CAMERA_ROLL_UI"));
        n4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3() {
        if (this.f6645A0) {
            return;
        }
        this.f6648D0.setVisibility(0);
        this.f6648D0.setIndeterminate(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3(View view) {
        m3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3(View view) {
        r3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(View view) {
        try {
            MediaPlayer mediaPlayer = this.v1;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                p3();
            } else {
                o3();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        f fVar = this.M1;
        if (fVar != null) {
            fVar.y0(new boolean[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        f fVar = this.M1;
        if (fVar != null) {
            fVar.y0(new boolean[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        o4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d4(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4() {
        ProShotVideoView proShotVideoView = this.f6695w0;
        if (proShotVideoView != null) {
            proShotVideoView.setVisibility(0);
            this.f6695w0.setBackground(this.R1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4() {
        this.l1.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4() {
        this.f6654J0.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void i4(J.a r14, G.a r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 991
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.i4(J.a, G.a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j4(boolean z2, final G.a aVar) {
        final J.a aVarI = C0280i.l().i(AbstractC0578o.l((Context) this.M1), this.f6687o0, false, z2);
        ((AbstractActivityC0157u) this.M1).runOnUiThread(new Runnable() { // from class: p0.j1
            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                this.f6535a.i4(aVarI, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k4() {
        this.f6669Y0.setLayoutTransition(new LayoutTransition());
    }

    private void m3() {
        if (this.H1) {
            return;
        }
        this.w1 = false;
        try {
            MediaPlayer mediaPlayer = this.v1;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                this.f6695w0.pause();
            }
        } catch (Exception unused) {
        }
        Object obj = this.M1;
        if (obj != null) {
            Context context = (Context) obj;
            this.f6656L0.setEnabled(false);
            this.f6657M0.setEnabled(false);
            this.f6673c1.setEnabled(false);
            this.f6656L0.setAlpha(0.5f);
            this.f6657M0.setAlpha(0.5f);
            this.f6673c1.setAlpha(0.5f);
            if (Build.VERSION.SDK_INT < 30 || q4(this.f6688p0, context, 7777)) {
                ContentResolver contentResolver = context.getContentResolver();
                AbstractC0578o.j(contentResolver, this.f6688p0, context, new d(contentResolver, context));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4() {
        Handler handler = this.f6698z0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f6698z0 = null;
        }
        e eVar = new e(this.f6694v0, this.f6695w0);
        this.f6696x0 = eVar;
        eVar.execute(new Boolean[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3() {
        this.f6656L0.setEnabled(true);
        this.f6657M0.setEnabled(true);
        this.f6673c1.setEnabled(true);
        this.f6656L0.setAlpha(1.0f);
        this.f6657M0.setAlpha(1.0f);
        this.f6673c1.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3() {
        ProShotVideoView proShotVideoView = this.f6695w0;
        if (proShotVideoView != null) {
            if (proShotVideoView.isPlaying()) {
                this.f6695w0.pause();
            } else {
                this.f6695w0.start();
            }
        }
    }

    private void o4() {
        try {
            try {
                Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_GALLERY");
                intentMakeMainSelectorActivity.setFlags(268435456);
                f2(intentMakeMainSelectorActivity);
            } catch (Exception unused) {
                Intent intent = new Intent("android.intent.action.PICK");
                intent.setDataAndType(Uri.parse("content://com.samsung.android.gallery.provider"), "vnd.android.cursor.dir/image");
                f2(intent);
            }
        } catch (Exception unused2) {
            T.m.A2("", "Couldn't find a Gallery app", false).x2(Y(), "dialog");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3() {
        e eVar = this.f6696x0;
        if (eVar == null || eVar.isCancelled()) {
            try {
                if (this.M1 != null) {
                    this.v1.setVolume(100.0f, 100.0f);
                    this.f6695w0.start();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void l4() {
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (this.f6686n0 == null || abstractActivityC0157uK == null) {
            return;
        }
        f fVar = this.M1;
        int iB = fVar != null ? fVar.b() : 1;
        B.L.E(this.f6686n0);
        B.L.E(this.f6672b1);
        B.L.E(this.f6655K0);
        ViewGroup.LayoutParams layoutParams = this.f6650F0.getLayoutParams();
        layoutParams.width = -1;
        if (iB == 1) {
            layoutParams.height = (int) C0286o.f5600V;
        } else {
            layoutParams.height = 0;
        }
        this.f6650F0.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3() throws IllegalStateException {
        final Context context = (Context) this.M1;
        if (this.f6695w0.isPlaying()) {
            this.f6695w0.pause();
        }
        try {
            MediaPlayer mediaPlayer = this.v1;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        if (C0286o.f5588P) {
            C0280i.E();
        }
        this.D1 = true;
        int i2 = C0286o.f5602W;
        final ImageView imageView = new ImageView[]{this.f6694v0}[0];
        if (imageView != null) {
            imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setDuration(i2).withEndAction(new Runnable() { // from class: p0.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6482a.v3(imageView);
                }
            });
        }
        long j2 = i2;
        this.f6695w0.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setDuration(j2).withEndAction(new Runnable() { // from class: p0.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6490a.w3();
            }
        });
        this.f6651G0.setVisibility(8);
        this.f6685m0.postDelayed(new Runnable() { // from class: p0.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6497a.x3();
            }
        }, j2);
        try {
            final G.a aVarF = G.a.f((AbstractActivityC0157u) this.M1, this.f6688p0);
            final String strF = AbstractC0578o.f(aVarF.j(), false, context);
            this.f6685m0.post(new Runnable() { // from class: p0.f1
                @Override // java.lang.Runnable
                public final void run() {
                    C0533x1.z3(context, strF);
                }
            });
            this.f6685m0.post(new Runnable() { // from class: p0.g1
                @Override // java.lang.Runnable
                public final void run() {
                    C0533x1.A3(aVarF);
                }
            });
        } catch (Exception unused2) {
        }
    }

    private boolean q4(Uri uri, Context context, int i2) throws FileNotFoundException {
        try {
            context.getContentResolver().openFileDescriptor(uri, "w");
            return true;
        } catch (SecurityException e2) {
            if (Build.VERSION.SDK_INT < 30) {
                B4();
                return false;
            }
            if (!(e2 instanceof RecoverableSecurityException)) {
                B4();
                return false;
            }
            try {
                j2(((RecoverableSecurityException) e2).getUserAction().getActionIntent().getIntentSender(), i2, null, 0, 0, 0, null);
                C0286o.f5643m0 = true;
                return false;
            } catch (Exception unused) {
                B4();
                return false;
            }
        } catch (Exception unused2) {
            B4();
            return false;
        }
    }

    private void r3() {
        if (this.H1) {
            return;
        }
        this.w1 = false;
        try {
            MediaPlayer mediaPlayer = this.v1;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                this.f6695w0.pause();
            }
        } catch (Exception unused) {
        }
        Object obj = this.M1;
        if (obj != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(((Context) obj).getContentResolver().getType(this.f6688p0));
            intent.putExtra("android.intent.extra.STREAM", this.f6688p0);
            intent.addFlags(1);
            h2(Intent.createChooser(intent, "Share media using"), 3003);
            C0286o.f5643m0 = true;
        }
    }

    private void r4() {
        this.r1.setText("");
        this.f6674d1.setText("");
        this.f6675e1.setText("");
        this.j1.setText("");
        this.f6676f1.setText("");
        this.p1.setText("");
        this.k1.setText("");
        this.q1.setText("");
        this.s1.setText("");
        this.f6678g1.setText("");
        this.f6671a1.setText(q0.T.Y1(this.B1 / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3() {
        if (this.I1) {
            return;
        }
        this.I1 = true;
        int i2 = this.f6689q0;
        final View view = i2 == 2 ? this.f6695w0 : i2 == 1 ? this.f6694v0 : null;
        if (view == null) {
            return;
        }
        final int width = this.f6686n0.getWidth() > this.f6686n0.getHeight() ? this.f6686n0.getWidth() : this.f6686n0.getHeight();
        view.animate().translationYBy(width).setDuration(C0286o.f5606Y).setInterpolator(new DecelerateInterpolator(2.0f)).withLayer().withEndAction(new Runnable() { // from class: p0.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6473a.D3(view, width);
            }
        });
    }

    private void s4() {
        this.f6651G0.setVisibility(8);
        this.m1.setVisibility(8);
        this.f6648D0.setVisibility(8);
        this.f6648D0.setIndeterminate(false);
        this.f6660P0.setVisibility(8);
        this.f6661Q0.setVisibility(8);
        this.f6649E0.setVisibility(8);
        this.f6672b1.setVisibility(8);
        this.f6646B0.removeCallbacks(this.f6647C0);
    }

    private void t3() {
        this.f6695w0.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: p0.S0
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                this.f6318a.F3(mediaPlayer);
            }
        });
        this.f6695w0.setOnTouchListener(new View.OnTouchListener() { // from class: p0.T0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f6326a.G3(view, motionEvent);
            }
        });
        this.f6695w0.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: p0.U0
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.f6335a.H3(mediaPlayer);
            }
        });
        this.f6695w0.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: p0.V0
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                return this.f6342a.J3(mediaPlayer, i2, i3);
            }
        });
        this.f6695w0.setPlayPauseListener(new c());
        this.f6651G0.setOnClickListener(new View.OnClickListener() { // from class: p0.W0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6349a.K3(view);
            }
        });
        this.f6651G0.setOnTouchListener(new View.OnTouchListener() { // from class: p0.X0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f6355a.L3(view, motionEvent);
            }
        });
    }

    private void t4() {
        this.l1.setAlpha(1.0f);
        ImageView imageView = this.f6656L0;
        ImageView imageView2 = this.f6657M0;
        ImageView imageView3 = this.f6658N0;
        imageView.setAlpha(1.0f);
        imageView.setEnabled(true);
        imageView2.setAlpha(1.0f);
        imageView2.setEnabled(true);
        imageView3.setAlpha(1.0f);
        imageView3.setEnabled(true);
        this.f6673c1.setAlpha(1.0f);
        this.f6673c1.setEnabled(true);
        this.f6667W0.setVisibility(8);
        this.f6668X0.setVisibility(0);
        this.f6670Z0.setProgress(0);
        this.f6671a1.setText(q0.T.Y1(this.B1 / 1000));
        this.A1 = false;
        this.z1 = false;
        this.x1 = false;
        this.B1 = 0;
        this.F1 = false;
        this.G1 = false;
        this.f6694v0.setImageDrawable(null);
        ProShotVideoView proShotVideoView = this.f6695w0;
        if (proShotVideoView != null) {
            proShotVideoView.setVideoURI(null);
        }
    }

    private void u3() {
        Handler handler = this.f6698z0;
        if (handler != null && handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f6698z0 = null;
        }
        e eVar = this.f6696x0;
        if (eVar != null && eVar.getStatus() == AsyncTask.Status.RUNNING) {
            e eVar2 = this.f6696x0;
            eVar2.f6708c = true;
            eVar2.cancel(true);
            this.f6696x0 = null;
        }
        j jVar = this.f6697y0;
        if (jVar == null || jVar.getStatus() != AsyncTask.Status.RUNNING) {
            return;
        }
        this.f6697y0.cancel(true);
        this.f6697y0 = null;
    }

    private void u4() {
        this.f6648D0.setIndeterminateTintList(ColorStateList.valueOf(C0286o.f5650q));
        this.f6648D0.setProgressTintList(ColorStateList.valueOf(C0286o.f5650q));
        TextView textView = this.f6660P0;
        AbstractActivityC0157u abstractActivityC0157uK = K();
        T.f fVar = T.f.UNSET;
        q0.T.L1(textView, abstractActivityC0157uK, fVar, false);
        this.f6660P0.setTypeface(C0286o.r1);
        q0.T.L1(this.f6661Q0, K(), fVar, false);
        Drawable progressDrawable = this.f6670Z0.getProgressDrawable();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        progressDrawable.setColorFilter(-1, mode);
        this.f6670Z0.getThumb().setColorFilter(-1, mode);
        q0.T.L1(this.o1, K(), T.f.SET, false);
        this.o1.setTypeface(Typeface.MONOSPACE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v3(ImageView imageView) {
        try {
            imageView.setImageDrawable(k0().getDrawable(R.drawable.blank, null));
        } catch (IllegalStateException unused) {
            imageView.setImageDrawable(null);
        }
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.D1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void v4(long r11) {
        /*
            r10 = this;
            p0.x1$f r0 = r10.M1
            java.lang.String r1 = ""
            if (r0 == 0) goto La7
            android.content.Context r0 = (android.content.Context) r0
            boolean r0 = android.text.format.DateFormat.is24HourFormat(r0)
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            java.util.Date r3 = new java.util.Date
            r3.<init>()
            r2.setTime(r3)
            r3 = 5
            int r4 = r2.get(r3)
            r5 = 2
            int r6 = r2.get(r5)
            r7 = 1
            int r8 = r2.get(r7)
            r2.setTimeInMillis(r11)
            int r3 = r2.get(r3)
            int r5 = r2.get(r5)
            int r2 = r2.get(r7)
            if (r6 != r5) goto L4f
            if (r8 != r2) goto L4f
            if (r4 != r3) goto L44
            r2 = 2131624176(0x7f0e00f0, float:1.8875524E38)
            java.lang.String r2 = r10.q0(r2)
            goto L54
        L44:
            int r4 = r4 - r7
            if (r4 != r3) goto L4f
            r2 = 2131624211(0x7f0e0113, float:1.8875595E38)
            java.lang.String r2 = r10.q0(r2)
            goto L54
        L4f:
            java.lang.String r2 = "MMM dd, yyyy"
            r9 = r2
            r2 = r1
            r1 = r9
        L54:
            if (r0 == 0) goto L6d
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "  HH:mm"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.<init>(r1)
            goto L83
        L6d:
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "  hh:mm a"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.<init>(r1)
        L83:
            java.util.Date r1 = new java.util.Date
            r1.<init>(r11)
            java.lang.String r11 = r0.format(r1)
            android.widget.TextView r12 = r10.s1
            r0 = 0
            r12.setVisibility(r0)
            android.widget.TextView r10 = r10.s1
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r2)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.setText(r11)
            goto Lb3
        La7:
            android.widget.TextView r11 = r10.s1
            r11.setText(r1)
            android.widget.TextView r10 = r10.s1
            r11 = 8
            r10.setVisibility(r11)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.v4(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w3() {
        this.f6695w0.setScaleX(1.0f);
        this.f6695w0.setScaleY(1.0f);
        this.D1 = false;
        this.f6695w0.setVideoURI(null);
        this.f6695w0.setBackground(null);
    }

    private void w4(String str) {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length != 2) {
            this.f6678g1.setText(str);
            return;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, str.length(), 33);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), str.length() - str3.length(), str.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), str.length() - str3.length(), str.length(), 33);
        spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), str2.length(), str2.length() + 1, 33);
        this.f6678g1.setText(spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3() {
        f fVar = this.M1;
        if (fVar != null) {
            fVar.d1();
        }
    }

    private void x4(int i2) {
        String str = String.format("%.1f", Float.valueOf(Math.round((i2 / 1000000.0f) * 10.0f) / 10.0f));
        String str2 = str + " MP";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, str2.length(), 33);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), str2.length() - 2, str2.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), str2.length() - 2, str2.length(), 33);
        spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), str.length(), str.length() + 1, 33);
        this.r1.setText(spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y3(String str, Uri uri) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y4(String str, String str2) {
        String str3 = str + "x" + str2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, str3.length(), 33);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), str.toString().length(), str.toString().length() + 1, 33);
        this.f6674d1.setText(spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z3(Context context, String str) {
        MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: p0.m1
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public final void onScanCompleted(String str2, Uri uri) {
                C0533x1.y3(str2, uri);
            }
        });
    }

    private void z4() {
        this.l1.setAlpha(0.0f);
        s4();
        ImageView imageView = this.f6656L0;
        ImageView imageView2 = this.f6657M0;
        imageView.setAlpha(0.2f);
        imageView.setEnabled(false);
        imageView2.setAlpha(0.2f);
        imageView2.setEnabled(false);
        this.f6673c1.setAlpha(0.2f);
        this.f6673c1.setEnabled(false);
        this.H1 = true;
        this.f6687o0 = "";
        this.f6694v0.setVisibility(8);
        this.f6695w0.setVisibility(8);
        this.f6649E0.setVisibility(0);
        this.f6680h1.setVisibility(8);
    }

    public void D4(int i2, boolean z2) {
        if (this.P1 && z2) {
            A4(false, false);
            A4(true, true);
        }
        this.f6669Y0.setLayoutTransition(null);
        this.f6685m0.post(new Runnable() { // from class: p0.Y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6364a.k4();
            }
        });
        this.f6659O0.setTranslationX(0.0f);
        int i3 = this.f6689q0;
        if (i3 == 1) {
            if (i2 == 0 || i2 == 8) {
                this.r1.setVisibility(0);
                this.f6674d1.setVisibility(0);
                String[] strArrSplit = this.f6675e1.getText().toString().split(" ");
                if (strArrSplit.length == 1 && !this.f6675e1.getText().toString().contains("ISO")) {
                    String[] strArrSplit2 = this.f6675e1.getText().toString().split("ISO");
                    if (strArrSplit2.length == 1) {
                        String str = "ISO " + strArrSplit2[0];
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, str.length(), 33);
                        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), 0, 3, 33);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), 0, 3, 33);
                        spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), 3, 4, 33);
                        this.f6675e1.setText(spannableStringBuilder);
                    }
                } else if (strArrSplit.length == 2 && this.f6675e1.getText().toString().contains("ISO")) {
                    String str2 = "ISO " + strArrSplit[1];
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
                    spannableStringBuilder2.setSpan(new TypefaceSpan(C0286o.r1), 0, str2.length(), 33);
                    spannableStringBuilder2.setSpan(new TypefaceSpan(C0286o.q1), 0, 3, 33);
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(C0286o.t1), 0, 3, 33);
                    spannableStringBuilder2.setSpan(new ScaleXSpan(0.5f), 3, 4, 33);
                    this.f6675e1.setText(spannableStringBuilder2);
                }
                String[] strArrSplit3 = this.f6676f1.getText().toString().split(" ");
                String upperCase = q0(R.string.seconds_abbrev).toUpperCase();
                if (strArrSplit3.length == 1 && !this.f6676f1.getText().toString().contains(upperCase)) {
                    String[] strArrSplit4 = this.f6676f1.getText().toString().split(upperCase);
                    if (strArrSplit4.length == 1) {
                        String str3 = strArrSplit4[0];
                        String str4 = str3 + " " + upperCase;
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str4);
                        spannableStringBuilder3.setSpan(new TypefaceSpan(C0286o.r1), 0, str4.length(), 33);
                        spannableStringBuilder3.setSpan(new TypefaceSpan(C0286o.q1), str4.length() - upperCase.length(), str4.length(), 33);
                        spannableStringBuilder3.setSpan(new ForegroundColorSpan(C0286o.t1), str4.length() - upperCase.length(), str4.length(), 33);
                        spannableStringBuilder3.setSpan(new ScaleXSpan(0.5f), str3.length(), str3.length() + 1, 33);
                        this.f6676f1.setText(spannableStringBuilder3);
                    }
                } else if (strArrSplit3.length == 2 && this.f6676f1.getText().toString().contains(upperCase)) {
                    String str5 = strArrSplit3[0];
                    String str6 = str5 + " " + upperCase;
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str6);
                    spannableStringBuilder4.setSpan(new TypefaceSpan(C0286o.r1), 0, str6.length(), 33);
                    spannableStringBuilder4.setSpan(new TypefaceSpan(C0286o.q1), str6.length() - upperCase.length(), str6.length(), 33);
                    spannableStringBuilder4.setSpan(new ForegroundColorSpan(C0286o.t1), str6.length() - upperCase.length(), str6.length(), 33);
                    spannableStringBuilder4.setSpan(new ScaleXSpan(0.5f), str5.length(), str5.length() + 1, 33);
                    this.f6676f1.setText(spannableStringBuilder4);
                }
            } else {
                this.r1.setVisibility(0);
                this.f6674d1.setVisibility(8);
                String[] strArrSplit5 = this.f6675e1.getText().toString().split(" ");
                if (strArrSplit5.length == 2 && strArrSplit5[0].equals("ISO")) {
                    String str7 = strArrSplit5[0];
                    String str8 = strArrSplit5[1];
                    String str9 = str7 + " " + str8;
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(str9);
                    if (str8.length() >= 5) {
                        spannableStringBuilder5 = new SpannableStringBuilder(str8);
                    } else {
                        if (str8.length() >= 4) {
                            spannableStringBuilder5.setSpan(new ScaleXSpan(0.3f), str7.length(), str7.length() + 1, 33);
                        } else {
                            spannableStringBuilder5.setSpan(new ScaleXSpan(0.5f), str7.length(), str7.length() + 1, 33);
                        }
                        spannableStringBuilder5.setSpan(new TypefaceSpan(C0286o.q1), 0, str7.length(), 33);
                        spannableStringBuilder5.setSpan(new ForegroundColorSpan(C0286o.t1), 0, str7.length(), 33);
                        str8 = str9;
                    }
                    spannableStringBuilder5.setSpan(new TypefaceSpan(C0286o.r1), 0, str8.length(), 33);
                    this.f6675e1.setText(spannableStringBuilder5);
                }
                String[] strArrSplit6 = this.f6676f1.getText().toString().split(" ");
                String upperCase2 = q0(R.string.seconds_abbrev).toUpperCase();
                if (strArrSplit6.length == 2 && strArrSplit6[1].equals(upperCase2)) {
                    String str10 = strArrSplit6[1];
                    String str11 = strArrSplit6[0];
                    String str12 = str11 + " " + str10;
                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(str12);
                    if (str11.length() >= 7) {
                        spannableStringBuilder6 = new SpannableStringBuilder(str11);
                    } else {
                        if (str11.length() >= 6) {
                            spannableStringBuilder6.setSpan(new ScaleXSpan(0.3f), str11.length(), str11.length() + 1, 33);
                        } else {
                            spannableStringBuilder6.setSpan(new ScaleXSpan(0.5f), str11.length(), str11.length() + 1, 33);
                        }
                        spannableStringBuilder6.setSpan(new TypefaceSpan(C0286o.q1), str11.length(), str12.length(), 33);
                        spannableStringBuilder6.setSpan(new ForegroundColorSpan(C0286o.t1), str11.length(), str12.length(), 33);
                        str11 = str12;
                    }
                    spannableStringBuilder6.setSpan(new TypefaceSpan(C0286o.r1), 0, str11.length(), 33);
                    this.f6676f1.setText(spannableStringBuilder6);
                }
            }
        } else if (i3 == 2) {
            if (i2 == 0 || i2 == 8) {
                this.k1.setVisibility(0);
            } else {
                this.k1.setVisibility(8);
            }
        }
        if (this.M1 != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.i1.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f6669Y0.getLayoutParams();
            if (i2 == 0 || i2 == 8) {
                layoutParams.weight = 2.0f;
                layoutParams2.weight = 1.0f;
            } else {
                layoutParams.weight = 1.0f;
                layoutParams2.weight = 1.0f;
            }
            this.i1.setLayoutParams(layoutParams);
            this.f6669Y0.setLayoutParams(layoutParams2);
        }
        l4();
        this.f6685m0.post(new Runnable() { // from class: p0.Z0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6375a.l4();
            }
        });
    }

    public void E4(float f2, int i2, int i3, boolean z2) {
        int i4 = (int) (C0286o.f5578K * 125.0f);
        int i5 = this.f6278f0;
        if ((i5 == i2 && i2 < i3 && z2) || ((i5 == i2 && i2 == i3 && z2) || ((i5 == i2 && i2 == i3 && !z2) || (i5 < i2 && i2 == i3 && z2)))) {
            float f3 = (-i4) * f2;
            this.f6659O0.setTranslationX(f3);
            this.f6648D0.setTranslationX(f3);
            this.l1.setTranslationX(this.f6686n0.getWidth() * f2);
        } else if ((i5 == i2 && i2 == i3 && !z2) || ((i5 > i2 && i5 == i3 && z2) || ((i5 > i2 && i5 == i3 && !z2) || ((i5 > i2 && i2 == i3 && !z2) || (i5 < i2 && i2 == i3 && !z2))))) {
            float f4 = 1.0f - f2;
            float f5 = i4 * f4;
            this.f6659O0.setTranslationX(f5);
            this.f6648D0.setTranslationX(f5);
            this.l1.setTranslationX((-this.f6686n0.getWidth()) * f4);
        } else if (i5 > i2 && i2 < i3 && z2) {
            float f6 = (-i4) * f2;
            this.f6659O0.setTranslationX(f6);
            this.f6648D0.setTranslationX(f6);
            this.l1.setTranslationX(this.f6686n0.getWidth() * f2);
        } else if (i5 > i2 && i2 == i3 && z2) {
            float f7 = 1.0f - f2;
            float f8 = i4 * f7;
            this.f6659O0.setTranslationX(f8);
            this.f6648D0.setTranslationX(f8);
            this.l1.setTranslationX((-this.f6686n0.getWidth()) * f7);
        } else if (i5 < i2 && i2 < i3 && !z2) {
            float f9 = 1.0f - f2;
            float f10 = i4 * f9;
            this.f6659O0.setTranslationX(f10);
            this.f6648D0.setTranslationX(f10);
            this.l1.setTranslationX((-this.f6686n0.getWidth()) * f9);
        } else if (i5 == i2 && i2 < i3 && !z2) {
            float f11 = (-i4) * f2;
            this.f6659O0.setTranslationX(f11);
            this.f6648D0.setTranslationX(f11);
            this.l1.setTranslationX(this.f6686n0.getWidth() * f2);
        }
        this.f6654J0.setTranslationX(this.l1.getTranslationX());
        if (f2 == 0.0f) {
            this.f6663S0.setTranslationX(-((int) q0.T.y(50.0f)));
            this.f6664T0.setTranslationX((int) q0.T.y(50.0f));
        } else {
            float f12 = i4;
            this.f6663S0.setTranslationX(((this.f6659O0.getTranslationX() / f12) * this.f6663S0.getWidth()) - this.f6663S0.getWidth());
            this.f6664T0.setTranslationX(((this.f6659O0.getTranslationX() / f12) * this.f6664T0.getWidth()) + this.f6664T0.getWidth());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void H0(int i2, int i3, Intent intent) throws IllegalStateException {
        super.H0(i2, i3, intent);
        if (i2 == 7777) {
            this.f6685m0.postDelayed(new Runnable() { // from class: p0.l1
                @Override // java.lang.Runnable
                public final void run() {
                    C0533x1.M3();
                }
            }, 500L);
            if (i3 == -1) {
                m3();
                return;
            }
            return;
        }
        if (i2 == 4147) {
            this.f6685m0.postDelayed(new Runnable() { // from class: p0.q1
                @Override // java.lang.Runnable
                public final void run() {
                    C0533x1.N3();
                }
            }, 500L);
            if (i3 == -1) {
                q3();
                return;
            } else {
                if (i3 == 0) {
                    n3();
                    return;
                }
                return;
            }
        }
        if (i2 == 8888) {
            this.f6685m0.postDelayed(new Runnable() { // from class: p0.r1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6600a.O3();
                }
            }, 500L);
            if (i3 == -1) {
                this.f6673c1.performClick();
                return;
            }
            return;
        }
        if (i2 == 2002) {
            if (i3 == -1) {
                this.f6693u0 = true;
            }
            this.f6685m0.postDelayed(new Runnable() { // from class: p0.s1
                @Override // java.lang.Runnable
                public final void run() {
                    C0286o.f5643m0 = false;
                }
            }, 500L);
        } else if (i2 == 3003) {
            this.f6685m0.postDelayed(new Runnable() { // from class: p0.t1
                @Override // java.lang.Runnable
                public final void run() {
                    C0286o.f5643m0 = false;
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void J0(Context context) {
        super.J0(context);
        if (!(context instanceof f)) {
            throw new RuntimeException(context.toString() + " must implement MainActivityInterface");
        }
        this.M1 = (f) context;
        if (this.f6686n0 != null) {
            this.n1.setIgnoreDriveMode(true);
            l4();
            A4(true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View Q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f6692t0 = true;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_roll_item, viewGroup, false);
        this.f6686n0 = viewInflate;
        viewInflate.setTag(this);
        TouchImageView touchImageView = (TouchImageView) this.f6686n0.findViewById(R.id.imageView);
        this.f6694v0 = touchImageView;
        touchImageView.setCameraRollGestureListenerListener(this);
        this.f6695w0 = (ProShotVideoView) this.f6686n0.findViewById(R.id.videoView);
        this.f6674d1 = (TextView) this.f6686n0.findViewById(R.id.exifResolution);
        this.f6675e1 = (TextView) this.f6686n0.findViewById(R.id.exifIso);
        this.f6676f1 = (TextView) this.f6686n0.findViewById(R.id.exifShutter);
        this.f6678g1 = (TextView) this.f6686n0.findViewById(R.id.exifFileSize);
        this.f6680h1 = (TextView) this.f6686n0.findViewById(R.id.exifFileName);
        this.i1 = (FrameLayout) this.f6686n0.findViewById(R.id.exifFileNameContainer);
        this.j1 = (TextView) this.f6686n0.findViewById(R.id.exifAperture);
        this.k1 = (TextView) this.f6686n0.findViewById(R.id.exifVideoDuration);
        this.l1 = (LinearLayout) this.f6686n0.findViewById(R.id.exifContainer);
        this.f6653I0 = (FrameLayout) this.f6686n0.findViewById(R.id.mediaPreviewContainer);
        this.f6654J0 = (LinearLayout) this.f6686n0.findViewById(R.id.uiButtons);
        this.f6655K0 = (LinearLayout) this.f6686n0.findViewById(R.id.buttonsArea);
        this.m1 = (RelativeLayout) this.f6686n0.findViewById(R.id.unknownFileIndicator);
        this.n1 = (ViewCameraButton) this.f6686n0.findViewById(R.id.returnToCameraButton);
        this.o1 = (TextView) this.f6686n0.findViewById(R.id.returnToCameraEndText);
        this.p1 = (TextView) this.f6686n0.findViewById(R.id.exifVideoFPS);
        this.q1 = (TextView) this.f6686n0.findViewById(R.id.exifVideoBitrate);
        this.f6648D0 = (ProgressBar) this.f6686n0.findViewById(R.id.loadingThumbnailProgressBar);
        this.f6649E0 = (LinearLayout) this.f6686n0.findViewById(R.id.endPlaceholder);
        this.f6650F0 = this.f6686n0.findViewById(R.id.navigationBarPaddingPortrait);
        this.f6651G0 = this.f6686n0.findViewById(R.id.videoViewTouchCover);
        this.f6652H0 = this.f6686n0.findViewById(R.id.videoAnchorView);
        this.r1 = (TextView) this.f6686n0.findViewById(R.id.exifMP);
        this.s1 = (TextView) this.f6686n0.findViewById(R.id.exifDate);
        this.f6656L0 = (ImageView) this.f6686n0.findViewById(R.id.deleteButton);
        this.f6657M0 = (ImageView) this.f6686n0.findViewById(R.id.shareButton);
        this.f6658N0 = (ImageView) this.f6686n0.findViewById(R.id.goToPhotosAppButton);
        this.f6666V0 = (FrameLayout) this.f6686n0.findViewById(R.id.playPauseButtonContainer);
        this.f6667W0 = (ImageView) this.f6686n0.findViewById(R.id.pauseButton);
        this.f6668X0 = (ImageView) this.f6686n0.findViewById(R.id.playButton);
        this.f6659O0 = (LinearLayout) this.f6686n0.findViewById(R.id.labelsContainer);
        this.f6660P0 = (TextView) this.f6686n0.findViewById(R.id.rawLabel);
        this.f6661Q0 = (LinearLayout) this.f6686n0.findViewById(R.id.muteLabel);
        this.f6662R0 = (ImageView) this.f6686n0.findViewById(R.id.locationIcon);
        this.f6663S0 = (FrameLayout) this.f6686n0.findViewById(R.id.parallaxBarLeft);
        this.f6664T0 = (FrameLayout) this.f6686n0.findViewById(R.id.parallaxBarRight);
        this.f6665U0 = (LinearLayout) this.f6686n0.findViewById(R.id.exifDateAndLocationContainer);
        this.t1 = this.f6686n0.findViewById(R.id.buttonsPlaceholder);
        this.f6669Y0 = (LinearLayout) this.f6686n0.findViewById(R.id.bottomButtonsContainer);
        this.f6670Z0 = (SeekBar) this.f6686n0.findViewById(R.id.videoSeekBar);
        this.f6671a1 = (TextView) this.f6686n0.findViewById(R.id.videoTime);
        this.f6672b1 = (FrameLayout) this.f6686n0.findViewById(R.id.videoSeekContainer);
        this.f6673c1 = (TextView) this.f6686n0.findViewById(R.id.editButton);
        this.f6685m0 = new Handler(Looper.getMainLooper());
        B.L.O(this.f6672b1, new B.D() { // from class: p0.u1
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6620a.R3(view, z2);
            }
        });
        B.L.O(this.f6655K0, new B.D() { // from class: p0.H0
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6238a.S3(view, z2);
            }
        });
        B.L.E(this.f6686n0);
        B.L.E(this.f6672b1);
        B.L.E(this.f6655K0);
        final Context context = (Context) this.M1;
        this.f6660P0.setTypeface(C0286o.r1);
        TextView textView = this.f6680h1;
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        this.f6671a1.setTypeface(typeface);
        this.k1.setTypeface(C0286o.r1);
        this.f6673c1.setTypeface(typeface);
        r4();
        u4();
        this.f6647C0 = new Runnable() { // from class: p0.I0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6244a.W3();
            }
        };
        if (C0280i.l().h()) {
            h4();
        }
        this.l1.setBackgroundColor(C0286o.f5656t);
        this.f6663S0.getLayoutParams().width = (int) q0.T.y(50.0f);
        this.f6664T0.getLayoutParams().width = (int) q0.T.y(50.0f);
        this.J1 = new GestureDetector(context, new g());
        this.K1 = new GestureDetector(context, new h());
        ((View) this.f6656L0.getParent()).setOnClickListener(new View.OnClickListener() { // from class: p0.J0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6250a.X3(view);
            }
        });
        ((View) this.f6657M0.getParent()).setOnClickListener(new View.OnClickListener() { // from class: p0.K0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6260a.Y3(view);
            }
        });
        this.f6666V0.setOnClickListener(new View.OnClickListener() { // from class: p0.L0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6266a.Z3(view);
            }
        });
        ((View) this.n1.getParent()).setOnClickListener(new View.OnClickListener() { // from class: p0.M0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6273a.a4(view);
            }
        });
        this.o1.setOnClickListener(new View.OnClickListener() { // from class: p0.N0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6280a.b4(view);
            }
        });
        ((View) this.f6658N0.getParent()).setOnClickListener(new View.OnClickListener() { // from class: p0.O0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6288a.c4(view);
            }
        });
        this.f6654J0.setOnClickListener(new View.OnClickListener() { // from class: p0.Q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0533x1.d4(view);
            }
        });
        this.f6673c1.setOnClickListener(new View.OnClickListener() { // from class: p0.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6627a.T3(context, view);
            }
        });
        this.f6694v0.setOnClickListener(new View.OnClickListener() { // from class: p0.F0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6221a.U3(view);
            }
        });
        this.f6670Z0.setOnSeekBarChangeListener(new a());
        if (this.M1 != null) {
            this.n1.setIgnoreDriveMode(true);
            this.f6685m0.post(new Runnable() { // from class: p0.G0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6233a.V3();
                }
            });
            A4(true, false);
        }
        f fVar = this.M1;
        if (fVar != null) {
            D4(fVar.b(), false);
        }
        t3();
        return this.f6686n0;
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        u3();
        this.f6685m0.removeCallbacksAndMessages(null);
        super.U0();
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        Drawable background;
        Drawable drawable;
        super.V0();
        ImageView imageView = new ImageView[]{this.f6694v0}[0];
        if (imageView != null && (drawable = imageView.getDrawable()) != null && drawable.getClass() == BitmapDrawable.class) {
            ((BitmapDrawable) drawable).getBitmap().recycle();
        }
        ProShotVideoView proShotVideoView = this.f6695w0;
        if (proShotVideoView == null || (background = proShotVideoView.getBackground()) == null || background.getClass() != BitmapDrawable.class) {
            return;
        }
        ((BitmapDrawable) background).getBitmap().recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void d1() {
        super.d1();
        this.N1 = true;
        try {
            MediaPlayer mediaPlayer = this.v1;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            o3();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void e2(boolean z2) throws IllegalStateException {
        this.O1 = z2;
        if (!z2) {
            ProShotVideoView proShotVideoView = this.f6695w0;
            if (proShotVideoView != null) {
                proShotVideoView.setVisibility(8);
                this.f6685m0.postDelayed(new Runnable() { // from class: p0.R0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6311a.e4();
                    }
                }, 100L);
            }
        } else if (this.f6686n0 != null) {
            this.n1.invalidate();
            u4();
        }
        if (this.f6686n0 != null) {
            l4();
            A4(true, false);
        }
        if (this.f6686n0 == null || !z2 || !C0280i.l().h()) {
            this.f6645A0 = true;
            ProShotVideoView proShotVideoView2 = this.f6695w0;
            if (proShotVideoView2 != null) {
                try {
                    proShotVideoView2.pause();
                } catch (Exception unused) {
                }
                if (this.v1 != null) {
                    this.f6670Z0.setProgress(0);
                    try {
                        this.v1.seekTo(0);
                    } catch (Exception unused2) {
                    }
                }
            }
            TouchImageView touchImageView = this.f6694v0;
            if (touchImageView != null && touchImageView.M()) {
                this.f6694v0.P();
            }
        }
        super.e2(z2);
    }

    @Override // androidx.fragment.app.Fragment
    public void i1() {
        super.i1();
        this.N1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01de  */
    @Override // p0.M5
    /* renamed from: m2, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h4() {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0533x1.h4():void");
    }

    public void n4() {
        A4(!this.P1, true);
    }

    @Override // com.riseupgames.proshot2.views.TouchImageView.c
    public void q(boolean z2) {
        if (!this.G1) {
            this.G1 = true;
            j jVar = this.f6697y0;
            if (jVar != null) {
                jVar.cancel(true);
            }
            Handler handler = this.f6685m0;
            this.f6698z0 = handler;
            handler.post(new Runnable() { // from class: p0.a1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6380a.m4();
                }
            });
            if (this.E1) {
                this.f6648D0.setVisibility(0);
                this.f6648D0.setIndeterminate(true);
            }
        }
        this.F1 = z2;
    }

    @Override // com.riseupgames.proshot2.views.TouchImageView.c
    public void u() {
        s3();
    }
}
