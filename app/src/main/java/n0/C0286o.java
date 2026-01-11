package n0;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.renderscript.RenderScript;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* renamed from: n0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0286o {

    /* renamed from: A, reason: collision with root package name */
    public static int f5558A;

    /* renamed from: B, reason: collision with root package name */
    public static int f5560B;

    /* renamed from: C, reason: collision with root package name */
    public static int f5562C;

    /* renamed from: D, reason: collision with root package name */
    public static int f5564D;

    /* renamed from: E, reason: collision with root package name */
    public static int f5566E;

    /* renamed from: F, reason: collision with root package name */
    public static int f5568F;

    /* renamed from: G, reason: collision with root package name */
    public static int f5570G;

    /* renamed from: K, reason: collision with root package name */
    public static float f5578K;

    /* renamed from: L, reason: collision with root package name */
    public static float f5580L;

    /* renamed from: M, reason: collision with root package name */
    public static float f5582M;

    /* renamed from: l, reason: collision with root package name */
    public static C0286o f5640l;

    /* renamed from: m, reason: collision with root package name */
    public static T f5642m;

    /* renamed from: n, reason: collision with root package name */
    public static RenderScript f5644n;

    /* renamed from: o, reason: collision with root package name */
    public static int f5646o;

    /* renamed from: p, reason: collision with root package name */
    public static int f5648p;

    /* renamed from: q, reason: collision with root package name */
    public static int f5650q;
    public static Typeface q1;

    /* renamed from: r, reason: collision with root package name */
    public static int f5652r;
    public static Typeface r1;

    /* renamed from: s, reason: collision with root package name */
    public static int f5654s;
    public static Typeface s1;

    /* renamed from: t, reason: collision with root package name */
    public static int f5656t;
    public static final int t1;

    /* renamed from: u, reason: collision with root package name */
    public static int f5658u;
    public static c u1;

    /* renamed from: v, reason: collision with root package name */
    public static int f5660v;
    public static String v1;

    /* renamed from: w, reason: collision with root package name */
    public static int f5662w;
    private static boolean w1;

    /* renamed from: x, reason: collision with root package name */
    public static int f5664x;
    public static int[] x1;

    /* renamed from: y, reason: collision with root package name */
    public static int f5666y;
    public static String y1;

    /* renamed from: z, reason: collision with root package name */
    public static int f5668z;

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f5610a = {"android.permission.CAMERA"};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f5613b = {"android.permission.CAMERA"};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f5616c = {"android.permission.CAMERA"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f5619d = {"android.permission.CAMERA"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f5622e = {"android.permission.RECORD_AUDIO"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f5625f = {"android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.BLUETOOTH_CONNECT"};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f5628g = {"android.permission.READ_EXTERNAL_STORAGE"};

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f5631h = {"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f5634i = {"android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f5636j = {"android.permission.ACCESS_FINE_LOCATION"};

    /* renamed from: k, reason: collision with root package name */
    public static int f5638k = 5;

    /* renamed from: H, reason: collision with root package name */
    public static int f5572H = 0;

    /* renamed from: I, reason: collision with root package name */
    public static int f5574I = 0;

    /* renamed from: J, reason: collision with root package name */
    public static int f5576J = 1;

    /* renamed from: N, reason: collision with root package name */
    public static int f5584N = 175000000;

    /* renamed from: O, reason: collision with root package name */
    public static int f5586O = 225000000;

    /* renamed from: P, reason: collision with root package name */
    public static boolean f5588P = false;

    /* renamed from: Q, reason: collision with root package name */
    public static int f5590Q = 4;

    /* renamed from: R, reason: collision with root package name */
    public static int[] f5592R = new int[4];

    /* renamed from: S, reason: collision with root package name */
    public static int f5594S = -1;

    /* renamed from: T, reason: collision with root package name */
    public static boolean f5596T = false;

    /* renamed from: U, reason: collision with root package name */
    public static float f5598U = 0.0f;

    /* renamed from: V, reason: collision with root package name */
    public static float f5600V = 0.0f;

    /* renamed from: W, reason: collision with root package name */
    public static int f5602W = 333;

    /* renamed from: X, reason: collision with root package name */
    public static int f5604X = 200;

    /* renamed from: Y, reason: collision with root package name */
    public static int f5606Y = 500;

    /* renamed from: Z, reason: collision with root package name */
    public static Date f5608Z = new Date();

    /* renamed from: a0, reason: collision with root package name */
    public static long f5611a0 = 300000;

    /* renamed from: b0, reason: collision with root package name */
    public static boolean f5614b0 = true;

    /* renamed from: c0, reason: collision with root package name */
    public static boolean f5617c0 = false;

    /* renamed from: d0, reason: collision with root package name */
    public static boolean f5620d0 = false;

    /* renamed from: e0, reason: collision with root package name */
    public static boolean f5623e0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public static float f5626f0 = 0.5f;

    /* renamed from: g0, reason: collision with root package name */
    public static boolean f5629g0 = false;

    /* renamed from: h0, reason: collision with root package name */
    public static Point f5632h0 = new Point();

    /* renamed from: i0, reason: collision with root package name */
    public static b f5635i0 = b.AUTO;

    /* renamed from: j0, reason: collision with root package name */
    public static Point f5637j0 = new Point();

    /* renamed from: k0, reason: collision with root package name */
    public static float f5639k0 = 1.0f;

    /* renamed from: l0, reason: collision with root package name */
    public static float f5641l0 = 20.0f;

    /* renamed from: m0, reason: collision with root package name */
    public static boolean f5643m0 = false;

    /* renamed from: n0, reason: collision with root package name */
    public static boolean f5645n0 = false;

    /* renamed from: o0, reason: collision with root package name */
    public static boolean f5647o0 = false;

    /* renamed from: p0, reason: collision with root package name */
    public static d f5649p0 = d.HIGH;

    /* renamed from: q0, reason: collision with root package name */
    public static boolean f5651q0 = false;

    /* renamed from: r0, reason: collision with root package name */
    public static boolean f5653r0 = false;

    /* renamed from: s0, reason: collision with root package name */
    public static boolean f5655s0 = true;

    /* renamed from: t0, reason: collision with root package name */
    public static boolean f5657t0 = false;

    /* renamed from: u0, reason: collision with root package name */
    public static boolean f5659u0 = false;

    /* renamed from: v0, reason: collision with root package name */
    public static Integer f5661v0 = 2;

    /* renamed from: w0, reason: collision with root package name */
    public static boolean f5663w0 = false;

    /* renamed from: x0, reason: collision with root package name */
    public static float f5665x0 = 1.33f;

    /* renamed from: y0, reason: collision with root package name */
    public static String[] f5667y0 = {"Xiaomi Mi A2", "vivo V2114", "Lenovo Lenovo L78032"};

    /* renamed from: z0, reason: collision with root package name */
    public static String[] f5669z0 = {"Xiaomi Mi A2"};

    /* renamed from: A0, reason: collision with root package name */
    public static String[] f5559A0 = {"samsung SM-A528B"};

    /* renamed from: B0, reason: collision with root package name */
    public static String[] f5561B0 = {"motorola motorola edge 40 neo", "HONOR PGT-N19", "OnePlus CPH2423", "Xiaomi 23021RAAEG", "Huawei EVA-L09", "motorola motorola edge (2022)", "Vivo V2172A", "VIVO V2145", "INFINIX Infinix X6815D", "Xiaomi 2201116PG", "Huawei LYA-L09", "Nothing A063", "motorola edge 20 fusion", "Sony XQ-CC72", "ZTE ZTE A2023P", "ZTE ZTE Blade V10 Vita", "Ulefone Power Armor 14", "itel itel L5002"};

    /* renamed from: C0, reason: collision with root package name */
    public static String[] f5563C0 = {"Xiaomi Mi 10", "OnePlus 12 CPH2581", "moto g(7) play", "motorola moto g31", "Xiaomi Redmi Note 8 Pro", "UMIDIGI A7 Pro", "Xiaomi Mi 9 SE", "Huawei LYA-L29", "motorola moto g(60)s", "motorola moto e(7) plus"};

    /* renamed from: D0, reason: collision with root package name */
    public static String[] f5565D0 = {"Xiaomi M2012K11AG", "motorola motorola one 5G ace", "Xiaomi Redmi K20 Pro", "Xiaomi Redmi K30 Pro", "Xiaomi M2002J9G", "OnePlus NE2213", "Xiaomi Mi 10", "motorola motorola one 5G UW", "Xiaomi 22021211RG", "OnePlus 12 CPH2581", "Samsung SM-A526W", "UMIDIGI RP02", "OPPO CPH2307", "Xiaomi M2012K11AC", "motorola moto g31", "Xiaomi Redmi Note 8 Pro", "HMD Global Nokia 9", "OPPO CPH2305", "ZTE ZTE A2023G", "Xiaomi Redmi Note 7 Pro", "Realme RMX1851", "LGE LM-V405 ", "Samsung SM-N960U", "Xiaomi M2007J3SY", "UMIDIGI A7 Pro", "asus ASUS_I001DC", "Xiaomi POCOPHONE F1", "Xiaomi MI 8", "Xiaomi Mi 9 SE", "Xiaomi Mi 9 Lite", "Huawei LYA-L29", "LGE LM-G710", "motorola motorola edge 20 pro", "motorola moto g(60)s", "OPPO CPH2207", "OPPO CPH2173", "LGE LM-V600", "LGE LG-US998", "Xiaomi Mi MIX 2S", "OnePlus LE2113", "OnePlus LE2115", "OnePlus LE2121", "OnePlus LE2123", "OnePlus LE2125", "OnePlus LE2127"};

    /* renamed from: E0, reason: collision with root package name */
    public static String[] f5567E0 = {"motorola motorola edge 20 fusion", "motorola edge 20 lite", "motorola motorola edge 20 lite", "motorola edge 20", "motorola motorola edge 30 fusion", "motorola moto g84 5G", "Xiaomi M2102J20SG", "motorola XT2125-4", "Xiaomi Mi 9T Pro", "Xiaomi M2007J3SG", "Xiaomi Mi A2", "HMD Global Nokia 8.1", "motorola moto g(100)", "Samsung SM-A217F", "vivo V2145A", "vivo V2114", "OnePlus KB2005", "Xiaomi 2201116PG"};

    /* renamed from: F0, reason: collision with root package name */
    public static String[] f5569F0 = {"Google Pixel 7", "Google Pixel 7 Pro"};

    /* renamed from: G0, reason: collision with root package name */
    public static String[] f5571G0 = {"Google Pixel 6", "Google Pixel 6 Pro", "Google Pixel 7", "Google Pixel 7 Pro", "Google Pixel 8", "Google Pixel 8 Pro"};

    /* renamed from: H0, reason: collision with root package name */
    public static String[] f5573H0 = {"HONOR PGT-N19"};

    /* renamed from: I0, reason: collision with root package name */
    public static String[] f5575I0 = new String[0];

    /* renamed from: J0, reason: collision with root package name */
    public static String[] f5577J0 = {"Xiaomi Mi Note 10 Pro"};

    /* renamed from: K0, reason: collision with root package name */
    public static Map f5579K0 = new a();

    /* renamed from: L0, reason: collision with root package name */
    public static String f5581L0 = "RenderscriptTextureViewTag";

    /* renamed from: M0, reason: collision with root package name */
    public static boolean f5583M0 = false;

    /* renamed from: N0, reason: collision with root package name */
    public static boolean f5585N0 = false;

    /* renamed from: O0, reason: collision with root package name */
    public static boolean f5587O0 = false;

    /* renamed from: P0, reason: collision with root package name */
    public static boolean f5589P0 = false;

    /* renamed from: Q0, reason: collision with root package name */
    public static TotalCaptureResult f5591Q0 = null;

    /* renamed from: R0, reason: collision with root package name */
    public static int f5593R0 = 0;

    /* renamed from: S0, reason: collision with root package name */
    public static boolean f5595S0 = false;

    /* renamed from: T0, reason: collision with root package name */
    public static String f5597T0 = "EMPTY";

    /* renamed from: U0, reason: collision with root package name */
    public static int f5599U0 = 5;

    /* renamed from: V0, reason: collision with root package name */
    public static ArrayList f5601V0 = new ArrayList();

    /* renamed from: W0, reason: collision with root package name */
    public static List f5603W0 = Arrays.asList("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", "CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", "CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", "CAN_FORCE_4K_FOR_FRONT_CAMERA", f5597T0, "CAN_FORCE_720P_60", "CAN_FORCE_1080P_60", "CAN_FORCE_4K_30", "CAN_FORCE_4K_60", "CAN_FORCE_8K_30", "CAN_FORCE_8K_60", "CAN_FORCE_720P_120", "CAN_FORCE_720P_240", "CAN_FORCE_1080P_120", "CAN_FORCE_1080P_240", "CAN_FORCE_4K_120", "CAN_FORCE_4K_240", "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", "USE_PHYSICAL_ID_ZOOM_HACK");

    /* renamed from: X0, reason: collision with root package name */
    public static int f5605X0 = 0;

    /* renamed from: Y0, reason: collision with root package name */
    public static int f5607Y0 = -1;

    /* renamed from: Z0, reason: collision with root package name */
    public static int f5609Z0 = 0;

    /* renamed from: a1, reason: collision with root package name */
    public static int f5612a1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public static int f5615b1 = 0;

    /* renamed from: c1, reason: collision with root package name */
    public static int f5618c1 = 0;

    /* renamed from: d1, reason: collision with root package name */
    public static int f5621d1 = 0;

    /* renamed from: e1, reason: collision with root package name */
    public static int f5624e1 = 0;

    /* renamed from: f1, reason: collision with root package name */
    public static boolean f5627f1 = false;

    /* renamed from: g1, reason: collision with root package name */
    public static boolean f5630g1 = false;

    /* renamed from: h1, reason: collision with root package name */
    public static boolean f5633h1 = false;
    public static boolean i1 = false;
    public static boolean j1 = false;
    public static String k1 = "0";
    public static boolean l1 = false;
    public static long m1 = 0;
    public static List n1 = null;
    public static final Object o1 = new Object();
    public static final HashMap p1 = new HashMap();

    /* renamed from: n0.o$a */
    class a extends HashMap {
        a() {
            put("Fairphone FP4", "3");
        }
    }

    /* renamed from: n0.o$b */
    public enum b {
        AUTO(0),
        LOCK(1),
        SPOT(2);


        /* renamed from: a, reason: collision with root package name */
        private final int f5674a;

        b(int i2) {
            this.f5674a = i2;
        }
    }

    /* renamed from: n0.o$c */
    public enum c {
        UNKNOWN,
        PAUSED,
        PAUSED_NO_CAMERA,
        DISCONNECTED
    }

    /* renamed from: n0.o$d */
    public enum d {
        LOW,
        MED,
        HIGH
    }

    /* renamed from: n0.o$e */
    public enum e {
        HIGH(0),
        MID(1),
        LOW(2),
        OPTIMIZED_HIGH(3),
        ULTRA_LOW(4);


        /* renamed from: a, reason: collision with root package name */
        private final int f5690a;

        e(int i2) {
            this.f5690a = i2;
        }

        public int d() {
            return this.f5690a;
        }
    }

    /* renamed from: n0.o$f */
    public enum f {
        AUTO_SWITCH(0),
        MANUAL_ZOOM(1),
        MANUAL_ZOOM_SAFE_MODE(2),
        LEGACY(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f5696a;

        f(int i2) {
            this.f5696a = i2;
        }

        public int d() {
            return this.f5696a;
        }
    }

    /* renamed from: n0.o$g */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        public long f5697a;

        /* renamed from: b, reason: collision with root package name */
        public long f5698b;

        public g(long j2, long j3) {
            this.f5697a = j2;
            this.f5698b = j3;
        }
    }

    /* renamed from: n0.o$h */
    public enum h {
        DEFAULT(0),
        REC709(1),
        FLAT(2),
        LOG(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f5704a;

        h(int i2) {
            this.f5704a = i2;
        }

        public int d() {
            return this.f5704a;
        }
    }

    static {
        Typeface typeface = Typeface.MONOSPACE;
        q1 = typeface;
        r1 = Typeface.create(typeface, 600, false);
        s1 = Typeface.create(Typeface.SANS_SERIF, 500, false);
        t1 = Color.parseColor("#aaaaaa");
        u1 = c.UNKNOWN;
        v1 = "Media Event";
        w1 = false;
        x1 = new int[0];
        y1 = "";
    }

    private C0286o() {
        f5650q = -1;
        f5646o = Color.parseColor("#55FFFFFF");
        f5648p = Color.parseColor("#11FFFFFF");
        f5568F = Color.parseColor("#55777777");
        f5652r = Color.parseColor("#6A000000");
        f5654s = Color.parseColor("#DF151515");
        f5656t = Color.parseColor("#8F000000");
        f5658u = Color.parseColor("#7F7F7F");
        f5660v = Color.parseColor("#FF3F3F3F");
        f5662w = Color.parseColor("#222222");
        f5664x = Color.parseColor("#42E6E6E6");
        f5666y = Color.parseColor("#33FFFFFF");
        f5668z = Color.parseColor("#FFFFFF");
        f5558A = Color.parseColor("#7F7F7F7F");
        f5560B = -1;
        f5562C = -16777216;
        f5564D = Color.parseColor("#CC888888");
        f5566E = Color.parseColor("#33FFFFFF");
        f5570G = Color.parseColor("#f53729");
        f5592R[0] = Color.parseColor("#4285F4");
        f5592R[1] = Color.parseColor("#34A853");
        f5592R[2] = Color.parseColor("#FBBC05");
        f5592R[3] = Color.parseColor("#EA4335");
    }

    public static boolean f() {
        if (f5642m.e("LENS_MODE") == f.LEGACY.d()) {
            return false;
        }
        if ((f5574I == 0 || q0.T.v1()) && f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") >= 2) {
            return false;
        }
        return f5657t0 || f5642m.e("LENS_MODE") == f.AUTO_SWITCH.d();
    }

    public static void g(int i2) {
        T t2 = f5642m;
        if (t2 != null) {
            t2.l("USER_PREFS_UI_COLOR", i2);
            f5650q = i2;
        }
    }

    public static C0286o h() {
        if (f5640l == null) {
            f5640l = new C0286o();
        }
        return f5640l;
    }

    public static String[] i() {
        int i2 = Build.VERSION.SDK_INT;
        return i2 >= 33 ? f5613b : i2 >= 30 ? f5616c : f5610a;
    }

    private static boolean l() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(f5567E0).anyMatch(new Predicate() { // from class: n0.m
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0286o.q(str, (String) obj);
            }
        });
    }

    private static boolean m() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(f5559A0).anyMatch(new Predicate() { // from class: n0.l
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0286o.r(str, (String) obj);
            }
        });
    }

    private static boolean n() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(f5563C0).anyMatch(new Predicate() { // from class: n0.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0286o.s(str, (String) obj);
            }
        });
    }

    private static boolean o() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(f5565D0).anyMatch(new Predicate() { // from class: n0.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0286o.t(str, (String) obj);
            }
        });
    }

    private static boolean p() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(f5561B0).anyMatch(new Predicate() { // from class: n0.n
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C0286o.u(str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean r(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean s(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean t(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean u(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public void j(Context context) {
        if (w1) {
            return;
        }
        w1 = true;
        f5644n = RenderScript.create(context);
        k(context);
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem / 1048576;
        f5649p0 = d.HIGH;
        if (j2 < 4000) {
            f5649p0 = d.LOW;
        }
    }

    public void k(Context context) {
        String str;
        boolean z2;
        String str2;
        int i2;
        int i3;
        T tA = T.a();
        f5642m = tA;
        tA.h(context);
        if (f5642m.b("USER_PREFS_V2_INITIALIZED_1")) {
            str = "";
            z2 = true;
        } else {
            f5642m.i("USER_PREFS_V2_INITIALIZED_1", true);
            f5642m.k("EC_PERCENT_FLOAT_VALUE", 0.5f);
            f5642m.l("SELECTED_ASPECT_RATIO", 2);
            f5642m.k("USER_PREFS_CUSTOM_ASPECT_RATIO_WIDTH", 3.0f);
            f5642m.k("USER_PREFS_CUSTOM_ASPECT_RATIO_HEIGHT", 2.0f);
            f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM1_CAMERA_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM2_CAMERA_MODE_SETTINGS_LIST", new C0272a());
            f5642m.l("USER_PREFS_TIMELAPSE_INTERVAL_INDEX", 0);
            f5642m.l("USER_PREFS_TIMELAPSE_DURATION_INDEX", 10);
            f5642m.l("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO", 1);
            f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 2);
            f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT", 0);
            f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR", 0);
            f5642m.l("USER_PREFS_JPEG_QUALITY", 95);
            f5642m.l("USER_PREFS_BRACKET_FRAME_COUNT", 3);
            f5642m.l("USER_PREFS_NOISE_REDUCTION_MODE", 2);
            f5642m.l("USER_PREFS_LEVEL", 0);
            f5642m.i("USER_PREFS_SAVE_TO_CUSTOM_FOLDER", false);
            f5642m.n("USER_PREFS_CUSTOM_SAVE_LOCATION_URI", "");
            f5642m.i("USER_PREFS_MAX_BRIGHTNESS", false);
            f5642m.l("USER_PREFS_UI_COLOR", f5650q);
            f5642m.l("NTAFSLC", 0);
            f5642m.l("NSAA", 1);
            str = "";
            f5642m.m("TALAC", new Date().getTime());
            f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", 0);
            f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA", 0);
            f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 30);
            f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 30);
            f5642m.l("USER_PREFS_VIDEO_QUALITY_INDEX", 1);
            f5642m.i("USER_PREFS_FRONT_STABILIZATION_MODE_OFF", false);
            f5642m.i("USER_PREFS_REAR_STABILIZATION_MODE_OFF", false);
            z2 = false;
        }
        if (f5642m.b("USER_PREFS_V3_INITIALIZED_4")) {
            str2 = str;
        } else {
            f5642m.i("USER_PREFS_V3_INITIALIZED_4", true);
            f5642m.i("USER_PREFS_SAVE_TO_CUSTOM_FOLDER", false);
            str2 = str;
            f5642m.n("USER_PREFS_CUSTOM_SAVE_LOCATION_URI", str2);
            f5642m.l("USER_PREFS_PLAY_SHUTTER_NOISE", 2);
            f5642m.i("VIDEO_60FPS_HACK", false);
            f5642m.i("USER_PREFS_USE_LOCATION", false);
        }
        if (!f5642m.b("USER_PREFS_V4_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V4_INITIALIZED_2", true);
            f5642m.i("EDGE_MODE_ENABLED", true);
        }
        if (!f5642m.b("USER_PREFS_V5_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V5_INITIALIZED_2", true);
            f5642m.i("HAS_SET_ASPECT_RATIO_FIRST_RUN", false);
        }
        if (!f5642m.b("USER_PREFS_V6_INITIALIZED")) {
            f5642m.i("USER_PREFS_V6_INITIALIZED", true);
            f5642m.i("VIDEO_60FPS_HACK", false);
        }
        if (!f5642m.b("USER_PREFS_V7_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V7_INITIALIZED_2", true);
            f5642m.l("USER_PREFS_IMAGE_RESOLUTION_REDUCED_MODE", 0);
            f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX", 2);
        }
        if (!f5642m.b("USER_PREFS_V8_INITIALIZED")) {
            f5642m.i("USER_PREFS_V8_INITIALIZED", true);
            f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA", 0);
            f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA", 0);
            f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", 120);
            f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", 120);
        }
        if (!f5642m.b("USER_PREFS_V10_INITIALIZED")) {
            f5642m.i("USER_PREFS_V10_INITIALIZED", true);
            f5642m.l("BUILD_CODE_AT_LAST_REVIEW_PROMPT", 0);
            f5642m.l("NUM_TIMES_APP_RUN", 0);
        }
        if (!f5642m.b("USER_PREFS_V11_INITIALIZED")) {
            f5642m.i("USER_PREFS_V11_INITIALIZED", true);
            f5642m.i("SLOMO_60FPS_HACK", false);
        }
        if (!f5642m.b("USER_PREFS_V12_INITIALIZED")) {
            f5642m.i("USER_PREFS_V12_INITIALIZED", true);
            f5642m.l("VIDEO_FORMAT", 0);
        }
        if (!f5642m.b("USER_PREFS_V13_INITIALIZED")) {
            f5642m.i("USER_PREFS_V13_INITIALIZED", true);
            f5642m.l("RESUME_SETTINGS", 0);
        }
        if (!f5642m.b("USER_PREFS_V14_INITIALIZED")) {
            f5642m.i("USER_PREFS_V14_INITIALIZED", true);
            f5642m.l("VIDEO_STABILIZATION", 0);
        }
        if (!f5642m.b("USER_PREFS_V15_INITIALIZED")) {
            f5642m.i("USER_PREFS_V15_INITIALIZED", true);
            f5642m.i("MWB_HACK", false);
            f5642m.i("ISOSHR_HACK", false);
            f5642m.i("MF_HACK", false);
            f5642m.i("RAW_HACK", false);
        }
        if (!f5642m.b("USER_PREFS_V16_INITIALIZED")) {
            f5642m.i("USER_PREFS_V16_INITIALIZED", true);
            f5642m.l("USER_PREFS_LIGHT_PAINTING_TIME_INDEX", 0);
            f5642m.l("USER_PREFS_LIGHT_PAINTING_MODE", 0);
            f5642m.l("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE", 0);
            f5642m.l("HISTOGRAM_TYPE", 0);
            f5642m.i("IS_FIRST_APP_LAUNCH_FOR_CHANGELOG", true);
        }
        if (!f5642m.b("USER_PREFS_V17_INITIALIZED")) {
            f5642m.i("USER_PREFS_V17_INITIALIZED", true);
            f5642m.i("HIDE_CAMERA_ROLL_UI", false);
        }
        if (!f5642m.b("USER_PREFS_V18_INITIALIZED")) {
            f5642m.i("USER_PREFS_V18_INITIALIZED", true);
            f5642m.i("ROTATION_LOCK", false);
            f5642m.l("ROTATION_LOCK_ORIENTATON", -1);
        }
        if (!f5642m.b("USER_PREFS_V19_INITIALIZED")) {
            f5642m.i("USER_PREFS_V19_INITIALIZED", true);
            f5642m.l("ROTATION_LOCK_ORIENTATON", -1);
        }
        if (!f5642m.b("USER_PREFS_V20_INITIALIZED")) {
            f5642m.i("USER_PREFS_V20_INITIALIZED", true);
            f5642m.i("USER_PREFS_SAVE_TO_CUSTOM_FOLDER", false);
            f5642m.n("USER_PREFS_CUSTOM_SAVE_LOCATION_URI", str2);
        }
        if (!f5642m.b("USER_PREFS_V21_INITIALIZED")) {
            f5642m.i("USER_PREFS_V21_INITIALIZED", true);
        }
        if (!f5642m.b("USER_PREFS_V22_INITIALIZED")) {
            f5642m.i("USER_PREFS_V22_INITIALIZED", true);
            f5642m.i("SHOWN_USER_ONBOARDING", false);
        }
        if (!f5642m.b("USER_PREFS_V23_INITIALIZED")) {
            f5642m.i("USER_PREFS_V23_INITIALIZED", true);
        }
        if (!f5642m.b("USER_PREFS_V24_INITIALIZED")) {
            f5642m.i("USER_PREFS_V24_INITIALIZED", true);
            f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
        }
        if (!f5642m.b("USER_PREFS_V25_INITIALIZED")) {
            f5642m.i("USER_PREFS_V25_INITIALIZED", true);
            f5642m.i("SHOW HACKS", false);
        }
        if (!f5642m.b("USER_PREFS_V26_INITIALIZED") || !f5642m.b("USER_PREFS_V27_INITIALIZED")) {
            f5642m.i("USER_PREFS_V26_INITIALIZED", true);
            f5642m.i("USER_PREFS_V27_INITIALIZED", true);
            f5642m.l("IMAGE_PLUS", 1);
        }
        if (!f5642m.b("USER_PREFS_V28_INITIALIZED")) {
            f5642m.i("USER_PREFS_V28_INITIALIZED", true);
            f5642m.i("MATCH_VIEWFINDER_REFRESH_TO_SHUTTER", false);
        }
        if (!f5642m.b("USER_PREFS_V29_INITIALIZED")) {
            f5642m.i("USER_PREFS_V29_INITIALIZED", true);
            f5642m.m("TIME_USER_LEFT_APP", new Date().getTime());
            f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM1_CAMERA_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM2_CAMERA_MODE_SETTINGS_LIST", new C0272a());
        }
        if (!f5642m.b("USER_PREFS_V30_INITIALIZED")) {
            f5642m.i("USER_PREFS_V30_INITIALIZED", true);
            f5642m.i("HAS_SHOWN_VENDOR_EXTENSION_NOTE", false);
        }
        if (!f5642m.b("USER_PREFS_V31_INITIALIZED")) {
            f5642m.i("USER_PREFS_V31_INITIALIZED", true);
            f5642m.n("FILENAME_FORMAT", "yyyyMMdd_HHmmss");
            f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM1_CAMERA_MODE_SETTINGS_LIST", new C0272a());
            f5642m.j("USER_PREFS_CUSTOM2_CAMERA_MODE_SETTINGS_LIST", new C0272a());
        }
        if (!f5642m.b("USER_PREFS_V32_INITIALIZED")) {
            f5642m.i("USER_PREFS_V32_INITIALIZED", true);
            f5642m.i("MIRROR_SELFIE", false);
        }
        if (!f5642m.b("USER_PREFS_V33_INITIALIZED")) {
            f5642m.i("USER_PREFS_V33_INITIALIZED", true);
            f5642m.l("MIC_KHZ", 44100);
            f5642m.l("MIC_BITRATE", 256);
        }
        if (!f5642m.b("USER_PREFS_V34_INITIALIZED")) {
            f5642m.i("USER_PREFS_V34_INITIALIZED", true);
            f5642m.l("FOCUS_PEAKING", 0);
        }
        if (!f5642m.b("USER_PREFS_V35_INITIALIZED")) {
            f5642m.i("USER_PREFS_V35_INITIALIZED", true);
            f5642m.l("USER_PREFS_LIGHT_PAINTING_TIME_INDEX", q0.T.f6917k.length - 1);
        }
        if (!f5642m.b("USER_PREFS_V36_INITIALIZED")) {
            f5642m.i("USER_PREFS_V36_INITIALIZED", true);
            f5642m.i("REDUCE_VIDEO_HQ_PLUS_BITRATE_HACK", false);
        }
        if (!f5642m.b("USER_PREFS_V37_INITIALIZED")) {
            f5642m.i("USER_PREFS_V37_INITIALIZED", true);
            f5642m.i("HAS_SHOWN_VIDEO_MAX_RES_WARNING", false);
            f5642m.l("FOCUS_PEAKING_COLOR_INDEX", 0);
        }
        if (!f5642m.b("USER_PREFS_V38_INITIALIZED_1")) {
            f5642m.i("USER_PREFS_V38_INITIALIZED_1", true);
            f5642m.n("CAMERA_ID_BLACKLIST", str2);
            f5642m.i("DISALLOW_VIEWFINDER_PROCESSING", false);
        }
        if (!f5642m.b("USER_PREFS_V39_INITIALIZED")) {
            f5642m.i("USER_PREFS_V39_INITIALIZED", true);
            f5642m.i("MATCH_VIEWFINDER_REFRESH_TO_SHUTTER", false);
        }
        if (!f5642m.b("USER_PREFS_V40_INITIALIZED")) {
            f5642m.i("USER_PREFS_V40_INITIALIZED", true);
            f5642m.i("HAS_SHOWN_SHUTTER_WITH_SPEED_DAGGER_MESSAGE", false);
        }
        if (!f5642m.b("USER_PREFS_V41_INITIALIZED")) {
            f5642m.i("USER_PREFS_V41_INITIALIZED", true);
            f5642m.i("DISALLOW_VIEWFINDER_PROCESSING", false);
        }
        if (!f5642m.b("USER_PREFS_V42_INITIALIZED")) {
            f5642m.i("USER_PREFS_V42_INITIALIZED", true);
            f5642m.i("MUTE_VIDEO", false);
        }
        if (!f5642m.b("USER_PREFS_V43_INITIALIZED")) {
            f5642m.i("USER_PREFS_V43_INITIALIZED", true);
            f5642m.l("VIDEO_TONE_CURVE", 0);
        }
        if (!f5642m.b("USER_PREFS_V44_INITIALIZED")) {
            f5642m.i("USER_PREFS_V44_INITIALIZED", true);
            f5642m.i("HAS_RUN_CONFIGURATOR", false);
            f5642m.i("CAN_FORCE_720P_60", false);
            f5642m.i("CAN_FORCE_720P_120", false);
            f5642m.i("CAN_FORCE_720P_240", false);
            f5642m.i("CAN_FORCE_1080P_60", false);
            f5642m.i("CAN_FORCE_1080P_120", false);
            f5642m.i("CAN_FORCE_1080P_240", false);
            f5642m.i("CAN_FORCE_4K_30", false);
            f5642m.i("CAN_FORCE_4K_60", false);
            f5642m.i("CAN_FORCE_4K_120", false);
            f5642m.i("CAN_FORCE_4K_240", false);
            f5642m.i("CAN_FORCE_8K_30", false);
            f5642m.i("CAN_FORCE_8K_60", false);
        }
        if (!f5642m.b("USER_PREFS_V45_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V45_INITIALIZED_2", true);
            f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", true);
            f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", true);
            f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", true);
        }
        if (!f5642m.b("USER_PREFS_V46_INITIALIZED_3")) {
            f5642m.i("USER_PREFS_V46_INITIALIZED_3", true);
            f5642m.l("STARTUP_MODE", 0);
            f5642m.i("SHOW_AUDIO_METER", true);
            f5642m.l("VOLUME_PLUS_BUTTON_MODE", 1);
            f5642m.l("VOLUME_MINUS_BUTTON_MODE", 1);
            f5642m.l("USER_PREFS_APP_SOUNDS_VIBRATE_SILENT", 0);
            f5642m.n(str2, str2);
            f5642m.i("CAN_FORCE_4K_FOR_FRONT_CAMERA", false);
        }
        if (!f5642m.b("USER_PREFS_V47_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V47_INITIALIZED_2", true);
            f5642m.n("FILENAME_FORMAT", "yyyyMMdd_HHmmss");
            f5642m.i("HAS_SHOWN_RAW_NOTE", false);
            if (f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") >= 2) {
                f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
            }
        }
        if (!f5642m.b("USER_PREFS_V47_INITIALIZED")) {
            f5642m.i("USER_PREFS_V47_INITIALIZED", true);
            f5642m.i("ENABLE_CHANGELOG", true);
            f5642m.l("LOW_POWER_MODE", 0);
            f5642m.l("ANTI_BANDING_MODE", 3);
        }
        if (!f5642m.b("USER_PREFS_V49_INITIALIZED")) {
            f5642m.i("USER_PREFS_V49_INITIALIZED", true);
            f5642m.i("USE_GPS_FIX", false);
            f5642m.l("TAP_SCREEN_MODE", 1);
            f5642m.l("LONG_PRESS_SCREEN_MODE", 0);
        }
        if (!f5642m.b("USER_PREFS_V50_INITIALIZED")) {
            f5642m.i("USER_PREFS_V50_INITIALIZED", true);
            f5642m.l("LENS_MODE", f.AUTO_SWITCH.d());
            f5642m.n("VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", str2);
            f5642m.i("HAS_RUN_CONFIGURATORv2_1", false);
            f5642m.i("USE_PHYSICAL_ID_ZOOM_HACK", false);
        }
        if (!f5642m.b("USER_PREFS_V51_INITIALIZED")) {
            f5642m.i("USER_PREFS_V51_INITIALIZED", true);
            f5642m.i("HAS_RUN_CONFIGURATORv2_1", false);
        }
        if (!f5642m.b("USER_PREFS_V52_INITIALIZED")) {
            f5642m.i("USER_PREFS_V52_INITIALIZED", true);
            f5642m.l("SHARPNESS_VALUE", 1);
        }
        if (!f5642m.b("USER_PREFS_V53_INITIALIZED")) {
            f5642m.i("USER_PREFS_V53_INITIALIZED", true);
            f5642m.i("HAS_SHOWN_TIMELAPSE_LONG_EXPOSURE_WARNING", false);
        }
        if (!f5642m.b("USER_PREFS_V54_INITIALIZED")) {
            f5642m.i("USER_PREFS_V54_INITIALIZED", true);
            f5642m.l("DEVELOPER_CONTROL_VFP", 1);
            if (l()) {
                f5642m.l("DEVELOPER_CONTROL_VFP", 0);
            } else if (n() || o()) {
                f5642m.l("DEVELOPER_CONTROL_VFP", 4);
            } else if (p()) {
                f5642m.l("DEVELOPER_CONTROL_VFP", 2);
            } else if (m()) {
                f5642m.l("DEVELOPER_CONTROL_VFP", 3);
            }
            f5642m.i("DEVELOPER_CONTROL_LENS_HACK", true);
            if (q0.T.l1()) {
                i3 = 0;
                f5642m.i("DEVELOPER_CONTROL_LENS_HACK", false);
            } else {
                i3 = 0;
            }
            f5642m.l("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED", i3);
            if (q0.T.o1()) {
                f5642m.l("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED", 3);
            }
            if (q0.T.s1() && Build.VERSION.SDK_INT >= 31) {
                f5642m.l("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED", 6);
            }
            f5642m.l("DEVELOPER_CONTROL_UI_SCALING", 1);
            if (q0.T.k1()) {
                f5642m.l("DEVELOPER_CONTROL_UI_SCALING", 0);
            }
        }
        if (!f5642m.b("USER_PREFS_V55_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V55_INITIALIZED_2", true);
            f5642m.l("LENS_MODE", f5642m.e("OPTICAL_ZOOM_MODE"));
        }
        if (!f5642m.b("USER_PREFS_V56_INITIALIZED")) {
            f5642m.i("USER_PREFS_V56_INITIALIZED", true);
            f5642m.i("VIGNETTE_CORRECTION", true);
            f5642m.i("LENS_SHADING_MAP", true);
            f5642m.l("POST_RAW_SENSITIVITY_BOOST_VALUE", 100);
            f5642m.l("MIC_SOURCE", 0);
        }
        if (!f5642m.b("USER_PREFS_V57_INITIALIZED_2")) {
            f5642m.i("USER_PREFS_V57_INITIALIZED_2", true);
            f5642m.i("HAS_SHOWN_SELECT_SAVE_LOCATION_FOR_THE_FIRST_TIME", false);
            f5642m.i("HAS_SHOWN_THANK_YOU_MESSAGE", false);
            if (z2) {
                f5642m.i("HAS_SET_DEFAULT_VIDEO_RESOLUTION", true);
            } else {
                f5642m.i("HAS_SET_DEFAULT_VIDEO_RESOLUTION", false);
            }
        }
        if (!f5642m.b("USER_PREFS_V58_INITIALIZED")) {
            f5642m.i("USER_PREFS_V58_INITIALIZED", true);
            f5642m.l("AUDIO_ROUTING_MODE", 0);
            if (f5642m.b("SHOW_AUDIO_METER")) {
                f5642m.l("AUDIO_METER_MODE", 1);
            } else {
                f5642m.l("AUDIO_METER_MODE", 0);
            }
            f5642m.i("USE_GPS_FIX", false);
        }
        if (!f5642m.b("USER_PREFS_V59_INITIALIZED")) {
            f5642m.i("USER_PREFS_V59_INITIALIZED", true);
            if (f5642m.e("TAP_SCREEN_MODE") > 1) {
                T t2 = f5642m;
                t2.l("TAP_SCREEN_MODE", t2.e("TAP_SCREEN_MODE") + 1);
            }
            if (f5642m.e("LONG_PRESS_SCREEN_MODE") > 1) {
                T t3 = f5642m;
                t3.l("LONG_PRESS_SCREEN_MODE", t3.e("LONG_PRESS_SCREEN_MODE") + 1);
            }
        }
        if (!f5642m.b("USER_PREFS_V60_INITIALIZED")) {
            f5642m.i("USER_PREFS_V60_INITIALIZED", true);
            f5642m.i("BRACKETING_PATCH", false);
        }
        f5650q = f5642m.e("USER_PREFS_UI_COLOR");
        if (f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA") == 0) {
            i2 = 120;
            f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA", 120);
        } else {
            i2 = 120;
        }
        if (f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA") == 0) {
            f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", i2);
        }
    }
}
