package J;

import J.b;
import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class a {

    /* renamed from: U, reason: collision with root package name */
    private static final SimpleDateFormat f337U;

    /* renamed from: V, reason: collision with root package name */
    private static final SimpleDateFormat f338V;

    /* renamed from: Z, reason: collision with root package name */
    private static final d[] f342Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final d[] f343a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final d[] f344b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final d[] f345c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final d[] f346d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final d f347e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final d[] f348f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final d[] f349g0;

    /* renamed from: h0, reason: collision with root package name */
    private static final d[] f350h0;

    /* renamed from: i0, reason: collision with root package name */
    private static final d[] f351i0;

    /* renamed from: j0, reason: collision with root package name */
    static final d[][] f352j0;

    /* renamed from: k0, reason: collision with root package name */
    private static final d[] f353k0;

    /* renamed from: l0, reason: collision with root package name */
    private static final HashMap[] f354l0;

    /* renamed from: m0, reason: collision with root package name */
    private static final HashMap[] f355m0;

    /* renamed from: n0, reason: collision with root package name */
    private static final Set f356n0;

    /* renamed from: o0, reason: collision with root package name */
    private static final HashMap f357o0;

    /* renamed from: p0, reason: collision with root package name */
    private static final Charset f358p0;

    /* renamed from: q0, reason: collision with root package name */
    static final byte[] f359q0;

    /* renamed from: r0, reason: collision with root package name */
    private static final byte[] f360r0;

    /* renamed from: s0, reason: collision with root package name */
    private static final Pattern f361s0;

    /* renamed from: t0, reason: collision with root package name */
    private static final Pattern f362t0;

    /* renamed from: u0, reason: collision with root package name */
    private static final Pattern f363u0;

    /* renamed from: v0, reason: collision with root package name */
    private static final Pattern f365v0;

    /* renamed from: a, reason: collision with root package name */
    private String f370a;

    /* renamed from: b, reason: collision with root package name */
    private FileDescriptor f371b;

    /* renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f372c;

    /* renamed from: d, reason: collision with root package name */
    private int f373d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f374e;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap[] f375f;

    /* renamed from: g, reason: collision with root package name */
    private Set f376g;

    /* renamed from: h, reason: collision with root package name */
    private ByteOrder f377h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f378i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f379j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f380k;

    /* renamed from: l, reason: collision with root package name */
    private int f381l;

    /* renamed from: m, reason: collision with root package name */
    private int f382m;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f383n;

    /* renamed from: o, reason: collision with root package name */
    private int f384o;

    /* renamed from: p, reason: collision with root package name */
    private int f385p;

    /* renamed from: q, reason: collision with root package name */
    private int f386q;

    /* renamed from: r, reason: collision with root package name */
    private int f387r;

    /* renamed from: s, reason: collision with root package name */
    private int f388s;

    /* renamed from: t, reason: collision with root package name */
    private c f389t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f390u;

    /* renamed from: v, reason: collision with root package name */
    private static final boolean f364v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    private static final List f366w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x, reason: collision with root package name */
    private static final List f367x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f368y = {8, 8, 8};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f369z = {4};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f317A = {8};

    /* renamed from: B, reason: collision with root package name */
    static final byte[] f318B = {-1, -40, -1};

    /* renamed from: C, reason: collision with root package name */
    private static final byte[] f319C = {102, 116, 121, 112};

    /* renamed from: D, reason: collision with root package name */
    private static final byte[] f320D = {109, 105, 102, 49};

    /* renamed from: E, reason: collision with root package name */
    private static final byte[] f321E = {104, 101, 105, 99};

    /* renamed from: F, reason: collision with root package name */
    private static final byte[] f322F = {97, 118, 105, 102};

    /* renamed from: G, reason: collision with root package name */
    private static final byte[] f323G = {97, 118, 105, 115};

    /* renamed from: H, reason: collision with root package name */
    private static final byte[] f324H = {79, 76, 89, 77, 80, 0};

    /* renamed from: I, reason: collision with root package name */
    private static final byte[] f325I = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: J, reason: collision with root package name */
    private static final byte[] f326J = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: K, reason: collision with root package name */
    static final byte[] f327K = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* renamed from: L, reason: collision with root package name */
    private static final byte[] f328L = {82, 73, 70, 70};

    /* renamed from: M, reason: collision with root package name */
    private static final byte[] f329M = {87, 69, 66, 80};

    /* renamed from: N, reason: collision with root package name */
    private static final byte[] f330N = {69, 88, 73, 70};

    /* renamed from: O, reason: collision with root package name */
    private static final byte[] f331O = {-99, 1, 42};

    /* renamed from: P, reason: collision with root package name */
    private static final byte[] f332P = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: Q, reason: collision with root package name */
    private static final byte[] f333Q = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: R, reason: collision with root package name */
    private static final byte[] f334R = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: S, reason: collision with root package name */
    private static final byte[] f335S = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: T, reason: collision with root package name */
    private static final byte[] f336T = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: W, reason: collision with root package name */
    private static final String[] f339W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: X, reason: collision with root package name */
    private static final int[] f340X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: Y, reason: collision with root package name */
    private static final byte[] f341Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: J.a$a, reason: collision with other inner class name */
    class C0010a extends MediaDataSource {

        /* renamed from: a, reason: collision with root package name */
        long f391a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f392b;

        C0010a(f fVar) {
            this.f392b = fVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j2, byte[] bArr, int i2, int i3) {
            if (i3 == 0) {
                return 0;
            }
            if (j2 < 0) {
                return -1;
            }
            try {
                long j3 = this.f391a;
                if (j3 != j2) {
                    if (j3 >= 0 && j2 >= j3 + this.f392b.available()) {
                        return -1;
                    }
                    this.f392b.g(j2);
                    this.f391a = j2;
                }
                if (i3 > this.f392b.available()) {
                    i3 = this.f392b.available();
                }
                int i4 = this.f392b.read(bArr, i2, i3);
                if (i4 >= 0) {
                    this.f391a += i4;
                    return i4;
                }
            } catch (IOException unused) {
            }
            this.f391a = -1L;
            return -1;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f399a;

        /* renamed from: b, reason: collision with root package name */
        public final int f400b;

        /* renamed from: c, reason: collision with root package name */
        public final long f401c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f402d;

        c(int i2, int i3, byte[] bArr) {
            this(i2, i3, -1L, bArr);
        }

        public static c a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new c(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f358p0);
            return new c(1, bytes.length, bytes);
        }

        public static c b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d2 : dArr) {
                byteBufferWrap.putDouble(d2);
            }
            return new c(12, dArr.length, byteBufferWrap.array());
        }

        public static c c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i2 : iArr) {
                byteBufferWrap.putInt(i2);
            }
            return new c(9, iArr.length, byteBufferWrap.array());
        }

        public static c d(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[10] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f407a);
                byteBufferWrap.putInt((int) eVar.f408b);
            }
            return new c(10, eVarArr.length, byteBufferWrap.array());
        }

        public static c e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f358p0);
            return new c(2, bytes.length, bytes);
        }

        public static c f(long j2, ByteOrder byteOrder) {
            return g(new long[]{j2}, byteOrder);
        }

        public static c g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j2 : jArr) {
                byteBufferWrap.putInt((int) j2);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c h(e eVar, ByteOrder byteOrder) {
            return i(new e[]{eVar}, byteOrder);
        }

        public static c i(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f407a);
                byteBufferWrap.putInt((int) eVar.f408b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c j(int i2, ByteOrder byteOrder) {
            return k(new int[]{i2}, byteOrder);
        }

        public static c k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f340X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i2 : iArr) {
                byteBufferWrap.putShort((short) i2);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                if (((long[]) objO).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                if (((int[]) objO).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objO;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i2 < jArr.length) {
                    sb.append(jArr[i2]);
                    i2++;
                    if (i2 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i2 < iArr.length) {
                    sb.append(iArr[i2]);
                    i2++;
                    if (i2 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i2 < dArr.length) {
                    sb.append(dArr[i2]);
                    i2++;
                    if (i2 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objO instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objO;
            while (i2 < eVarArr.length) {
                sb.append(eVarArr[i2].f407a);
                sb.append('/');
                sb.append(eVarArr[i2].f408b);
                i2++;
                if (i2 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:17:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:180:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object o(java.nio.ByteOrder r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 454
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: J.a.c.o(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + a.f339W[this.f399a] + ", data length:" + this.f402d.length + ")";
        }

        c(int i2, int i3, long j2, byte[] bArr) {
            this.f399a = i2;
            this.f400b = i3;
            this.f401c = j2;
            this.f402d = bArr;
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        public final long f407a;

        /* renamed from: b, reason: collision with root package name */
        public final long f408b;

        /* synthetic */ e(long j2, long j3, C0010a c0010a) {
            this(j2, j3);
        }

        public static e b(double d2) {
            long j2;
            long j3;
            long j4 = 1;
            if (d2 >= 9.223372036854776E18d || d2 <= -9.223372036854776E18d) {
                return new e(d2 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d2);
            long j5 = 0;
            long j6 = 1;
            double d3 = dAbs;
            long j7 = 0;
            while (true) {
                double d4 = d3 % 1.0d;
                long j8 = (long) (d3 - d4);
                j2 = j7 + (j8 * j4);
                j3 = (j8 * j5) + j6;
                d3 = 1.0d / d4;
                long j9 = j4;
                if (Math.abs(dAbs - (j2 / j3)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j6 = j5;
                j4 = j2;
                j7 = j9;
                j5 = j3;
            }
            if (d2 < 0.0d) {
                j2 = -j2;
            }
            return new e(j2, j3);
        }

        public double a() {
            return this.f407a / this.f408b;
        }

        public String toString() {
            return this.f407a + "/" + this.f408b;
        }

        private e(long j2, long j3) {
            if (j3 == 0) {
                this.f407a = 0L;
                this.f408b = 1L;
            } else {
                this.f407a = j2;
                this.f408b = j3;
            }
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        f342Z = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f343a0 = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f344b0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f345c0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f346d0 = dVarArr5;
        f347e0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f348f0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f349g0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f350h0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f351i0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f352j0 = dVarArr10;
        f353k0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f354l0 = new HashMap[dVarArr10.length];
        f355m0 = new HashMap[dVarArr10.length];
        f356n0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f357o0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f358p0 = charsetForName;
        f359q0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f360r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f337U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f338V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            d[][] dVarArr11 = f352j0;
            if (i2 >= dVarArr11.length) {
                HashMap map = f357o0;
                d[] dVarArr12 = f353k0;
                map.put(Integer.valueOf(dVarArr12[0].f403a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f403a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f403a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f403a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f403a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f403a), 8);
                f361s0 = Pattern.compile(".*[1-9].*");
                f362t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f363u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f365v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f354l0[i2] = new HashMap();
            f355m0[i2] = new HashMap();
            for (d dVar : dVarArr11[i2]) {
                f354l0[i2].put(Integer.valueOf(dVar.f403a), dVar);
                f355m0[i2].put(dVar.f404b, dVar);
            }
            i2++;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    private boolean A(byte[] bArr) {
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f326J;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private boolean B(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i2 = 0; i2 < bytes.length; i2++) {
            if (bArr[i2] != bytes[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean C(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderK = K(bVar);
            this.f377h = byteOrderK;
            bVar.e(byteOrderK);
            boolean z2 = bVar.readShort() == 85;
            bVar.close();
            return z2;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    private static boolean D(FileDescriptor fileDescriptor) throws ErrnoException {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f364v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean E(HashMap map) {
        c cVar;
        int iM;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.o(this.f377h);
            int[] iArr2 = f368y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f373d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iM = cVar.m(this.f377h)) == 1 && Arrays.equals(iArr, f317A)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f364v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean F(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m(this.f377h) <= 512 && cVar2.m(this.f377h) <= 512;
    }

    private boolean G(byte[] bArr) {
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f328L;
            if (i2 >= bArr2.length) {
                int i3 = 0;
                while (true) {
                    byte[] bArr3 = f329M;
                    if (i3 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f328L.length + i3 + 4] != bArr3[i3]) {
                        return false;
                    }
                    i3++;
                }
            } else {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
    }

    private void H(InputStream inputStream) {
        for (int i2 = 0; i2 < f352j0.length; i2++) {
            try {
                try {
                    this.f375f[i2] = new HashMap();
                } catch (IOException | UnsupportedOperationException e2) {
                    boolean z2 = f364v;
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                    }
                    e();
                    if (!z2) {
                        return;
                    }
                }
            } catch (Throwable th) {
                e();
                if (f364v) {
                    J();
                }
                throw th;
            }
        }
        if (!this.f374e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f373d = k(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (R(this.f373d)) {
            f fVar = new f(inputStream);
            if (!this.f374e) {
                int i3 = this.f373d;
                if (i3 == 12 || i3 == 15) {
                    i(fVar, i3);
                } else if (i3 == 7) {
                    l(fVar);
                } else if (i3 == 10) {
                    p(fVar);
                } else {
                    o(fVar);
                }
            } else if (!q(fVar)) {
                e();
                if (f364v) {
                    J();
                    return;
                }
                return;
            }
            fVar.g(this.f385p);
            Q(fVar);
        } else {
            b bVar = new b(inputStream);
            int i4 = this.f373d;
            if (i4 == 4) {
                j(bVar, 0, 0);
            } else if (i4 == 13) {
                m(bVar);
            } else if (i4 == 9) {
                n(bVar);
            } else if (i4 == 14) {
                s(bVar);
            }
        }
        e();
        if (!f364v) {
            return;
        }
        J();
    }

    private void I(b bVar) throws IOException {
        ByteOrder byteOrderK = K(bVar);
        this.f377h = byteOrderK;
        bVar.e(byteOrderK);
        int unsignedShort = bVar.readUnsignedShort();
        int i2 = this.f373d;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = bVar.readInt();
        if (i3 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i3);
        }
        int i4 = i3 - 8;
        if (i4 > 0) {
            bVar.f(i4);
        }
    }

    private void J() {
        for (int i2 = 0; i2 < this.f375f.length; i2++) {
            Log.d("ExifInterface", "The size of tag group[" + i2 + "]: " + this.f375f[i2].size());
            for (Map.Entry entry : this.f375f[i2].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.n(this.f377h) + "'");
            }
        }
    }

    private ByteOrder K(b bVar) throws IOException {
        short s2 = bVar.readShort();
        if (s2 == 18761) {
            if (f364v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            if (f364v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    private void L(byte[] bArr, int i2) throws IOException {
        f fVar = new f(bArr);
        I(fVar);
        M(fVar, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0280  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void M(J.a.f r26, int r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 956
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J.a.M(J.a$f, int):void");
    }

    private void N(int i2, String str, String str2) {
        if (this.f375f[i2].isEmpty() || this.f375f[i2].get(str) == null) {
            return;
        }
        HashMap map = this.f375f[i2];
        map.put(str2, (c) map.get(str));
        this.f375f[i2].remove(str);
    }

    private void O(f fVar, int i2) throws Throwable {
        c cVar = (c) this.f375f[i2].get("ImageLength");
        c cVar2 = (c) this.f375f[i2].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = (c) this.f375f[i2].get("JPEGInterchangeFormat");
            c cVar4 = (c) this.f375f[i2].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int iM = cVar3.m(this.f377h);
            int iM2 = cVar3.m(this.f377h);
            fVar.g(iM);
            byte[] bArr = new byte[iM2];
            fVar.readFully(bArr);
            j(new b(bArr), iM, i2);
        }
    }

    private void Q(b bVar) throws Throwable {
        HashMap map = this.f375f[4];
        c cVar = (c) map.get("Compression");
        if (cVar == null) {
            this.f384o = 6;
            v(bVar, map);
            return;
        }
        int iM = cVar.m(this.f377h);
        this.f384o = iM;
        if (iM != 1) {
            if (iM == 6) {
                v(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (E(map)) {
            w(bVar, map);
        }
    }

    private static boolean R(int i2) {
        return (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) ? false : true;
    }

    private void S(int i2, int i3) throws Throwable {
        if (this.f375f[i2].isEmpty() || this.f375f[i3].isEmpty()) {
            if (f364v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) this.f375f[i2].get("ImageLength");
        c cVar2 = (c) this.f375f[i2].get("ImageWidth");
        c cVar3 = (c) this.f375f[i3].get("ImageLength");
        c cVar4 = (c) this.f375f[i3].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f364v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f364v) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = cVar.m(this.f377h);
        int iM2 = cVar2.m(this.f377h);
        int iM3 = cVar3.m(this.f377h);
        int iM4 = cVar4.m(this.f377h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap[] mapArr = this.f375f;
        HashMap map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    private static void T(CRC32 crc32, int i2) {
        crc32.update(i2 >>> 24);
        crc32.update(i2 >>> 16);
        crc32.update(i2 >>> 8);
        crc32.update(i2);
    }

    private void U(f fVar, int i2) throws Throwable {
        c cVarJ;
        c cVarJ2;
        c cVar = (c) this.f375f[i2].get("DefaultCropSize");
        c cVar2 = (c) this.f375f[i2].get("SensorTopBorder");
        c cVar3 = (c) this.f375f[i2].get("SensorLeftBorder");
        c cVar4 = (c) this.f375f[i2].get("SensorBottomBorder");
        c cVar5 = (c) this.f375f[i2].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                O(fVar, i2);
                return;
            }
            int iM = cVar2.m(this.f377h);
            int iM2 = cVar4.m(this.f377h);
            int iM3 = cVar5.m(this.f377h);
            int iM4 = cVar3.m(this.f377h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            c cVarJ3 = c.j(iM2 - iM, this.f377h);
            c cVarJ4 = c.j(iM3 - iM4, this.f377h);
            this.f375f[i2].put("ImageLength", cVarJ3);
            this.f375f[i2].put("ImageWidth", cVarJ4);
            return;
        }
        if (cVar.f399a == 5) {
            e[] eVarArr = (e[]) cVar.o(this.f377h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarJ = c.h(eVarArr[0], this.f377h);
            cVarJ2 = c.h(eVarArr[1], this.f377h);
        } else {
            int[] iArr = (int[]) cVar.o(this.f377h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarJ = c.j(iArr[0], this.f377h);
            cVarJ2 = c.j(iArr[1], this.f377h);
        }
        this.f375f[i2].put("ImageWidth", cVarJ);
        this.f375f[i2].put("ImageLength", cVarJ2);
    }

    private void V() throws Throwable {
        S(0, 5);
        S(0, 4);
        S(5, 4);
        c cVar = (c) this.f375f[1].get("PixelXDimension");
        c cVar2 = (c) this.f375f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f375f[0].put("ImageWidth", cVar);
            this.f375f[0].put("ImageLength", cVar2);
        }
        if (this.f375f[4].isEmpty() && F(this.f375f[5])) {
            HashMap[] mapArr = this.f375f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!F(this.f375f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        N(0, "ThumbnailOrientation", "Orientation");
        N(0, "ThumbnailImageLength", "ImageLength");
        N(0, "ThumbnailImageWidth", "ImageWidth");
        N(5, "ThumbnailOrientation", "Orientation");
        N(5, "ThumbnailImageLength", "ImageLength");
        N(5, "ThumbnailImageWidth", "ImageWidth");
        N(4, "Orientation", "ThumbnailOrientation");
        N(4, "ImageLength", "ThumbnailImageLength");
        N(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void e() {
        String strF = f("DateTimeOriginal");
        if (strF != null && f("DateTime") == null) {
            this.f375f[0].put("DateTime", c.e(strF));
        }
        if (f("ImageWidth") == null) {
            this.f375f[0].put("ImageWidth", c.f(0L, this.f377h));
        }
        if (f("ImageLength") == null) {
            this.f375f[0].put("ImageLength", c.f(0L, this.f377h));
        }
        if (f("Orientation") == null) {
            this.f375f[0].put("Orientation", c.f(0L, this.f377h));
        }
        if (f("LightSource") == null) {
            this.f375f[1].put("LightSource", c.f(0L, this.f377h));
        }
    }

    private c h(String str) {
        c cVar;
        c cVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f364v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && t(this.f373d) == 2 && (cVar2 = this.f389t) != null) {
            return cVar2;
        }
        for (int i2 = 0; i2 < f352j0.length; i2++) {
            c cVar3 = (c) this.f375f[i2].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.f389t) == null) {
            return null;
        }
        return cVar;
    }

    private void i(f fVar, int i2) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i3 = Build.VERSION.SDK_INT;
        if (i2 == 15 && i3 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                b.a.a(mediaMetadataRetriever, new C0010a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f375f[0].put("ImageWidth", c.j(Integer.parseInt(strExtractMetadata), this.f377h));
                }
                if (strExtractMetadata3 != null) {
                    this.f375f[0].put("ImageLength", c.j(Integer.parseInt(strExtractMetadata3), this.f377h));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    this.f375f[0].put("Orientation", c.j(i4 != 90 ? i4 != 180 ? i4 != 270 ? 1 : 8 : 3 : 6, this.f377h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.g(i5);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, f359q0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    fVar.readFully(bArr2);
                    this.f385p = i7;
                    L(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j2 = i9;
                    fVar.g(j2);
                    byte[] bArr3 = new byte[i10];
                    fVar.readFully(bArr3);
                    this.f389t = new c(1, i10, j2, bArr3);
                    this.f390u = true;
                }
                if (f364v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e2) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e2);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x016e, code lost:
    
        r21.e(r20.f377h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0173, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00ad. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015c A[LOOP:0: B:10:0x0037->B:55:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0162 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j(J.a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J.a.j(J.a$b, int, int):void");
    }

    private int k(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (y(bArr)) {
            return 4;
        }
        if (B(bArr)) {
            return 9;
        }
        int iX = x(bArr);
        if (iX != 0) {
            return iX;
        }
        if (z(bArr)) {
            return 7;
        }
        if (C(bArr)) {
            return 10;
        }
        if (A(bArr)) {
            return 13;
        }
        return G(bArr) ? 14 : 0;
    }

    private void l(f fVar) throws Throwable {
        int i2;
        int i3;
        o(fVar);
        c cVar = (c) this.f375f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f402d);
            fVar2.e(this.f377h);
            byte[] bArr = f324H;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.g(0L);
            byte[] bArr3 = f325I;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.g(12L);
            }
            M(fVar2, 6);
            c cVar2 = (c) this.f375f[7].get("PreviewImageStart");
            c cVar3 = (c) this.f375f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f375f[5].put("JPEGInterchangeFormat", cVar2);
                this.f375f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.f375f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.o(this.f377h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i4 = iArr[2];
                int i5 = iArr[0];
                if (i4 <= i5 || (i2 = iArr[3]) <= (i3 = iArr[1])) {
                    return;
                }
                int i6 = (i4 - i5) + 1;
                int i7 = (i2 - i3) + 1;
                if (i6 < i7) {
                    int i8 = i6 + i7;
                    i7 = i8 - i7;
                    i6 = i8 - i7;
                }
                c cVarJ = c.j(i6, this.f377h);
                c cVarJ2 = c.j(i7, this.f377h);
                this.f375f[0].put("ImageWidth", cVarJ);
                this.f375f[0].put("ImageLength", cVarJ2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r17.f390u = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m(J.a.b r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J.a.m(J.a$b):void");
    }

    private void n(b bVar) throws Throwable {
        boolean z2 = f364v;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        int i4 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i3];
        bVar.f(i2 - bVar.b());
        bVar.readFully(bArr4);
        j(new b(bArr4), i2, 5);
        bVar.f(i4 - bVar.b());
        bVar.e(ByteOrder.BIG_ENDIAN);
        int i5 = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f347e0.f403a) {
                short s2 = bVar.readShort();
                short s3 = bVar.readShort();
                c cVarJ = c.j(s2, this.f377h);
                c cVarJ2 = c.j(s3, this.f377h);
                this.f375f[0].put("ImageLength", cVarJ);
                this.f375f[0].put("ImageWidth", cVarJ2);
                if (f364v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            bVar.f(unsignedShort2);
        }
    }

    private void o(f fVar) throws Throwable {
        c cVar;
        I(fVar);
        M(fVar, 0);
        U(fVar, 0);
        U(fVar, 5);
        U(fVar, 4);
        V();
        if (this.f373d != 8 || (cVar = (c) this.f375f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f402d);
        fVar2.e(this.f377h);
        fVar2.f(6);
        M(fVar2, 9);
        c cVar2 = (c) this.f375f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f375f[1].put("ColorSpace", cVar2);
        }
    }

    private void p(f fVar) throws Throwable {
        if (f364v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        o(fVar);
        c cVar = (c) this.f375f[0].get("JpgFromRaw");
        if (cVar != null) {
            j(new b(cVar.f402d), (int) cVar.f401c, 5);
        }
        c cVar2 = (c) this.f375f[0].get("ISO");
        c cVar3 = (c) this.f375f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f375f[1].put("PhotographicSensitivity", cVar2);
    }

    private boolean q(f fVar) throws IOException {
        byte[] bArr = f359q0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrC = fVar.c();
        this.f385p = bArr.length;
        L(bArrC, 0);
        return true;
    }

    private void s(b bVar) throws Throwable {
        if (f364v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.e(ByteOrder.LITTLE_ENDIAN);
        bVar.f(f328L.length);
        int i2 = bVar.readInt() + 8;
        byte[] bArr = f329M;
        bVar.f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i3 = bVar.readInt();
                int i4 = length + 8;
                if (Arrays.equals(f330N, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i3];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f359q0;
                    if (J.b.d(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i3);
                    }
                    this.f385p = i4;
                    L(bArrCopyOfRange, 0);
                    Q(new b(bArrCopyOfRange));
                    return;
                }
                if (i3 % 2 == 1) {
                    i3++;
                }
                length = i4 + i3;
                if (length == i2) {
                    return;
                }
                if (length > i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.f(i3);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt WebP file.", e2);
            }
        }
    }

    private static int t(int i2) {
        if (i2 != 4) {
            return (i2 == 9 || i2 == 15 || i2 == 12 || i2 == 13) ? 2 : 1;
        }
        return 3;
    }

    private static Pair u(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairU = u(strArrSplit[0]);
            if (((Integer) pairU.first).intValue() == 2) {
                return pairU;
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                Pair pairU2 = u(strArrSplit[i2]);
                int iIntValue = (((Integer) pairU2.first).equals(pairU.first) || ((Integer) pairU2.second).equals(pairU.first)) ? ((Integer) pairU.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairU.second).intValue() == -1 || !(((Integer) pairU2.first).equals(pairU.second) || ((Integer) pairU2.second).equals(pairU.second))) ? -1 : ((Integer) pairU.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairU = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairU = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairU;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j2 = Long.parseLong(str);
                    return (j2 < 0 || j2 > 65535) ? j2 < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j3 = (long) Double.parseDouble(strArrSplit2[0]);
                long j4 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j3 >= 0 && j4 >= 0) {
                    if (j3 <= 2147483647L && j4 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    private void v(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM = cVar.m(this.f377h);
        int iM2 = cVar2.m(this.f377h);
        if (this.f373d == 7) {
            iM += this.f386q;
        }
        if (iM > 0 && iM2 > 0) {
            this.f378i = true;
            if (this.f370a == null && this.f372c == null && this.f371b == null) {
                byte[] bArr = new byte[iM2];
                bVar.f(iM);
                bVar.readFully(bArr);
                this.f383n = bArr;
            }
            this.f381l = iM;
            this.f382m = iM2;
        }
        if (f364v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iM2);
        }
    }

    private void w(b bVar, HashMap map) throws IOException {
        byte[] bArr;
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrC = J.b.c(cVar.o(this.f377h));
        long[] jArrC2 = J.b.c(cVar2.o(this.f377h));
        if (jArrC == null || jArrC.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrC2 == null || jArrC2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrC.length != jArrC2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j2 = 0;
        for (long j3 : jArrC2) {
            j2 += j3;
        }
        int i2 = (int) j2;
        byte[] bArr2 = new byte[i2];
        this.f380k = true;
        this.f379j = true;
        this.f378i = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < jArrC.length) {
            int i6 = (int) jArrC[i3];
            int i7 = (int) jArrC2[i3];
            if (i3 < jArrC.length - 1) {
                bArr = bArr2;
                if (i6 + i7 != jArrC[i3 + 1]) {
                    this.f380k = false;
                }
            } else {
                bArr = bArr2;
            }
            int i8 = i6 - i4;
            if (i8 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.f(i8);
                int i9 = i4 + i8;
                byte[] bArr3 = new byte[i7];
                try {
                    bVar.readFully(bArr3);
                    i4 = i9 + i7;
                    byte[] bArr4 = bArr;
                    System.arraycopy(bArr3, 0, bArr4, i5, i7);
                    i5 += i7;
                    i3++;
                    bArr2 = bArr4;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i7 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i8 + " bytes.");
                return;
            }
        }
        this.f383n = bArr2;
        if (this.f380k) {
            this.f381l = (int) jArrC[0];
            this.f382m = i2;
        }
    }

    private int x(byte[] bArr) throws Throwable {
        b bVar;
        long length;
        byte[] bArr2;
        long j2;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
                try {
                    length = bVar.readInt();
                    bArr2 = new byte[4];
                    bVar.readFully(bArr2);
                } catch (Exception e2) {
                    e = e2;
                    bVar2 = bVar;
                    if (f364v) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (!Arrays.equals(bArr2, f319C)) {
            bVar.close();
            return 0;
        }
        if (length == 1) {
            length = bVar.readLong();
            j2 = 16;
            if (length < 16) {
                bVar.close();
                return 0;
            }
        } else {
            j2 = 8;
        }
        if (length > bArr.length) {
            length = bArr.length;
        }
        long j3 = length - j2;
        if (j3 < 8) {
            bVar.close();
            return 0;
        }
        byte[] bArr3 = new byte[4];
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (long j4 = 0; j4 < j3 / 4; j4++) {
            try {
                bVar.readFully(bArr3);
                if (j4 != 1) {
                    if (Arrays.equals(bArr3, f320D)) {
                        z2 = true;
                    } else if (Arrays.equals(bArr3, f321E)) {
                        z3 = true;
                    } else if (Arrays.equals(bArr3, f322F) || Arrays.equals(bArr3, f323G)) {
                        z4 = true;
                    }
                    if (!z2) {
                        continue;
                    } else {
                        if (z3) {
                            bVar.close();
                            return 12;
                        }
                        if (z4) {
                            bVar.close();
                            return 15;
                        }
                    }
                }
            } catch (EOFException unused) {
                bVar.close();
                return 0;
            }
        }
        bVar.close();
        return 0;
    }

    private static boolean y(byte[] bArr) {
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f318B;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private boolean z(byte[] bArr) throws Throwable {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderK = K(bVar);
            this.f377h = byteOrderK;
            bVar.e(byteOrderK);
            short s2 = bVar.readShort();
            boolean z2 = s2 == 20306 || s2 == 21330;
            bVar.close();
            return z2;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    public void P(String str, String str2) throws NumberFormatException {
        d dVar;
        int i2;
        String str3;
        int i3;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f364v) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i4 = 2;
        String str5 = "/";
        int i5 = 1;
        if (strReplaceAll != null) {
            if (f356n0.contains(str4) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = e.b(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            } else if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f362t0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = f363u0.matcher(strReplaceAll).find();
                boolean zFind2 = f365v0.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        if ("Xmp".equals(str4)) {
            boolean z2 = this.f375f[0].containsKey("Xmp") || this.f375f[5].containsKey("Xmp");
            int iT = t(this.f373d);
            if ((iT == 2 && (this.f389t != null || !z2)) || (iT == 3 && !z2)) {
                this.f389t = strReplaceAll != null ? c.a(strReplaceAll) : null;
                return;
            }
        }
        int i6 = 0;
        while (i6 < f352j0.length) {
            if ((i6 != 4 || this.f378i) && (dVar = (d) f355m0[i6].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair pairU = u(strReplaceAll);
                    if (dVar.f405c == ((Integer) pairU.first).intValue() || dVar.f405c == ((Integer) pairU.second).intValue()) {
                        i2 = dVar.f405c;
                    } else {
                        int i7 = dVar.f406d;
                        if (i7 == -1 || !(i7 == ((Integer) pairU.first).intValue() || dVar.f406d == ((Integer) pairU.second).intValue())) {
                            int i8 = dVar.f405c;
                            if (i8 == i5 || i8 == 7 || i8 == i4) {
                                i2 = i8;
                            } else if (f364v) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Given tag (");
                                sb.append(str4);
                                sb.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f339W;
                                sb.append(strArr[dVar.f405c]);
                                sb.append(dVar.f406d == -1 ? "" : ", " + strArr[dVar.f406d]);
                                sb.append(" (guess: ");
                                sb.append(strArr[((Integer) pairU.first).intValue()]);
                                sb.append(((Integer) pairU.second).intValue() != -1 ? ", " + strArr[((Integer) pairU.second).intValue()] : "");
                                sb.append(")");
                                Log.d("ExifInterface", sb.toString());
                            }
                        } else {
                            i2 = dVar.f406d;
                        }
                    }
                    switch (i2) {
                        case 1:
                            str3 = str5;
                            i3 = i5;
                            this.f375f[i6].put(str4, c.a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            str3 = str5;
                            i3 = i5;
                            this.f375f[i6].put(str4, c.e(strReplaceAll));
                            break;
                        case 3:
                            str3 = str5;
                            i3 = i5;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                                iArr[i9] = Integer.parseInt(strArrSplit[i9]);
                            }
                            this.f375f[i6].put(str4, c.k(iArr, this.f377h));
                            break;
                        case 4:
                            str3 = str5;
                            i3 = i5;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
                                jArr[i10] = Long.parseLong(strArrSplit2[i10]);
                            }
                            this.f375f[i6].put(str4, c.g(jArr, this.f377h));
                            break;
                        case 5:
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            e[] eVarArr = new e[strArrSplit3.length];
                            int i11 = 0;
                            while (i11 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i11].split(str5, -1);
                                eVarArr[i11] = new e((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]), null);
                                i11++;
                                str5 = str5;
                            }
                            str3 = str5;
                            i3 = 1;
                            this.f375f[i6].put(str4, c.i(eVarArr, this.f377h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (f364v) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i2);
                                break;
                            }
                            break;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i12 = 0; i12 < strArrSplit5.length; i12++) {
                                iArr2[i12] = Integer.parseInt(strArrSplit5[i12]);
                            }
                            this.f375f[i6].put(str4, c.c(iArr2, this.f377h));
                            str3 = str5;
                            i3 = 1;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            e[] eVarArr2 = new e[strArrSplit6.length];
                            int i13 = 0;
                            while (i13 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i13].split(str5, -1);
                                eVarArr2[i13] = new e((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i5]), null);
                                i13++;
                                strArrSplit6 = strArrSplit6;
                                i5 = 1;
                            }
                            this.f375f[i6].put(str4, c.d(eVarArr2, this.f377h));
                            str3 = str5;
                            i3 = 1;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i14 = 0; i14 < strArrSplit8.length; i14++) {
                                dArr[i14] = Double.parseDouble(strArrSplit8[i14]);
                            }
                            this.f375f[i6].put(str4, c.b(dArr, this.f377h));
                            break;
                    }
                } else {
                    this.f375f[i6].remove(str4);
                }
                str3 = str5;
                i3 = i5;
            } else {
                str3 = str5;
                i3 = i5;
            }
            i6++;
            i5 = i3;
            str5 = str3;
            i4 = 2;
        }
    }

    public String f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarH = h(str);
        if (cVarH == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f356n0.contains(str)) {
                return cVarH.n(this.f377h);
            }
            try {
                return Double.toString(cVarH.l(this.f377h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i2 = cVarH.f399a;
        if (i2 != 5 && i2 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarH.f399a);
            return null;
        }
        e[] eVarArr = (e[]) cVarH.o(this.f377h);
        if (eVarArr == null || eVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
            return null;
        }
        e eVar = eVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (eVar.f407a / eVar.f408b));
        e eVar2 = eVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (eVar2.f407a / eVar2.f408b));
        e eVar3 = eVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f407a / eVar3.f408b)));
    }

    public int g(String str, int i2) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarH = h(str);
        if (cVarH == null) {
            return i2;
        }
        try {
            return cVarH.m(this.f377h);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] r() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "ExifInterface"
            boolean r1 = r8.f378i
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            byte[] r1 = r8.f383n
            if (r1 == 0) goto Ld
            return r1
        Ld:
            android.content.res.AssetManager$AssetInputStream r1 = r8.f372c     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            if (r1 == 0) goto L2d
            boolean r3 = r1.markSupported()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L21
            if (r3 == 0) goto L24
            r1.reset()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L21
        L1a:
            r3 = r2
            goto L55
        L1c:
            r8 = move-exception
            r3 = r2
        L1e:
            r2 = r1
            goto L8c
        L21:
            r8 = move-exception
            r3 = r2
            goto L7e
        L24:
            java.lang.String r8 = "Cannot read thumbnail from inputstream without mark/reset support"
            android.util.Log.d(r0, r8)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L21
            J.b.b(r1)
            return r2
        L2d:
            java.lang.String r1 = r8.f370a     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            if (r1 == 0) goto L40
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.lang.String r3 = r8.f370a     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            goto L1a
        L39:
            r8 = move-exception
            r3 = r2
            goto L8c
        L3c:
            r8 = move-exception
            r1 = r2
            r3 = r1
            goto L7e
        L40:
            java.io.FileDescriptor r1 = r8.f371b     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.io.FileDescriptor r1 = android.system.Os.dup(r1)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            int r3 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r4 = 0
            android.system.Os.lseek(r1, r4, r3)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r7 = r3
            r3 = r1
            r1 = r7
        L55:
            J.a$b r4 = new J.a$b     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r5 = r8.f381l     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r6 = r8.f385p     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r5 = r5 + r6
            r4.f(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            int r5 = r8.f382m     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r4.readFully(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r8.f383n = r5     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            J.b.b(r1)
            if (r3 == 0) goto L73
            J.b.a(r3)
        L73:
            return r5
        L74:
            r8 = move-exception
            goto L1e
        L76:
            r8 = move-exception
            goto L7e
        L78:
            r8 = move-exception
            r3 = r1
            goto L8c
        L7b:
            r8 = move-exception
            r3 = r1
            r1 = r2
        L7e:
            java.lang.String r4 = "Encountered exception while getting thumbnail"
            android.util.Log.d(r0, r4, r8)     // Catch: java.lang.Throwable -> L74
            J.b.b(r1)
            if (r3 == 0) goto L8b
            J.b.a(r3)
        L8b:
            return r2
        L8c:
            J.b.b(r2)
            if (r3 == 0) goto L94
            J.b.a(r3)
        L94:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: J.a.r():byte[]");
    }

    private static class b extends InputStream implements DataInput {

        /* renamed from: a, reason: collision with root package name */
        protected final DataInputStream f394a;

        /* renamed from: b, reason: collision with root package name */
        protected int f395b;

        /* renamed from: c, reason: collision with root package name */
        private ByteOrder f396c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f397d;

        /* renamed from: e, reason: collision with root package name */
        private int f398e;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f398e = bArr.length;
        }

        public int a() {
            return this.f398e;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f394a.available();
        }

        public int b() {
            return this.f395b;
        }

        public byte[] c() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i2 = 0;
            while (true) {
                if (i2 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i3 = this.f394a.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
                if (i3 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i2);
                }
                i2 += i3;
                this.f395b += i3;
            }
        }

        public long d() {
            return readInt() & 4294967295L;
        }

        public void e(ByteOrder byteOrder) {
            this.f396c = byteOrder;
        }

        public void f(int i2) throws IOException {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i2 - i3;
                int iSkip = (int) this.f394a.skip(i4);
                if (iSkip <= 0) {
                    if (this.f397d == null) {
                        this.f397d = new byte[8192];
                    }
                    iSkip = this.f394a.read(this.f397d, 0, Math.min(8192, i4));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i2 + " bytes.");
                    }
                }
                i3 += iSkip;
            }
            this.f395b += i3;
        }

        @Override // java.io.InputStream
        public void mark(int i2) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f395b++;
            return this.f394a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f395b++;
            return this.f394a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f395b++;
            int i2 = this.f394a.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f395b += 2;
            return this.f394a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i2, int i3) throws IOException {
            this.f395b += i3;
            this.f394a.readFully(bArr, i2, i3);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f395b += 4;
            int i2 = this.f394a.read();
            int i3 = this.f394a.read();
            int i4 = this.f394a.read();
            int i5 = this.f394a.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f396c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            throw new IOException("Invalid byte order: " + this.f396c);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f395b += 8;
            int i2 = this.f394a.read();
            int i3 = this.f394a.read();
            int i4 = this.f394a.read();
            int i5 = this.f394a.read();
            int i6 = this.f394a.read();
            int i7 = this.f394a.read();
            int i8 = this.f394a.read();
            int i9 = this.f394a.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f396c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i9 << 56) + (i8 << 48) + (i7 << 40) + (i6 << 32) + (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i2 << 56) + (i3 << 48) + (i4 << 40) + (i5 << 32) + (i6 << 24) + (i7 << 16) + (i8 << 8) + i9;
            }
            throw new IOException("Invalid byte order: " + this.f396c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i2;
            this.f395b += 2;
            int i3 = this.f394a.read();
            int i4 = this.f394a.read();
            if ((i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f396c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i2 = (i4 << 8) + i3;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f396c);
                }
                i2 = (i3 << 8) + i4;
            }
            return (short) i2;
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f395b += 2;
            return this.f394a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f395b++;
            return this.f394a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f395b += 2;
            int i2 = this.f394a.read();
            int i3 = this.f394a.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f396c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i2 << 8) + i3;
            }
            throw new IOException("Invalid byte order: " + this.f396c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i2) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) throws IOException {
            int i4 = this.f394a.read(bArr, i2, i3);
            this.f395b += i4;
            return i4;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f395b += bArr.length;
            this.f394a.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f394a = dataInputStream;
            dataInputStream.mark(0);
            this.f395b = 0;
            this.f396c = byteOrder;
            this.f398e = inputStream instanceof b ? ((b) inputStream).a() : -1;
        }
    }

    private static class f extends b {
        f(byte[] bArr) {
            super(bArr);
            this.f394a.mark(Integer.MAX_VALUE);
        }

        public void g(long j2) throws IOException {
            int i2 = this.f395b;
            if (i2 > j2) {
                this.f395b = 0;
                this.f394a.reset();
            } else {
                j2 -= i2;
            }
            f((int) j2);
        }

        f(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f394a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.io.InputStream r3, int r4) {
        /*
            r2 = this;
            r2.<init>()
            J.a$d[][] r0 = J.a.f352j0
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r2.f375f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r2.f376g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r2.f377h = r0
            if (r3 == 0) goto L57
            r0 = 0
            r2.f370a = r0
            r1 = 1
            if (r4 != r1) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            r2.f374e = r1
            if (r1 == 0) goto L29
            r2.f372c = r0
            r2.f371b = r0
            goto L53
        L29:
            boolean r4 = r3 instanceof android.content.res.AssetManager.AssetInputStream
            if (r4 == 0) goto L35
            r4 = r3
            android.content.res.AssetManager$AssetInputStream r4 = (android.content.res.AssetManager.AssetInputStream) r4
            r2.f372c = r4
            r2.f371b = r0
            goto L53
        L35:
            boolean r4 = r3 instanceof java.io.FileInputStream
            if (r4 == 0) goto L4f
            r4 = r3
            java.io.FileInputStream r4 = (java.io.FileInputStream) r4
            java.io.FileDescriptor r1 = r4.getFD()
            boolean r1 = D(r1)
            if (r1 == 0) goto L4f
            r2.f372c = r0
            java.io.FileDescriptor r4 = r4.getFD()
            r2.f371b = r4
            goto L53
        L4f:
            r2.f372c = r0
            r2.f371b = r0
        L53:
            r2.H(r3)
            return
        L57:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "inputStream cannot be null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: J.a.<init>(java.io.InputStream, int):void");
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f403a;

        /* renamed from: b, reason: collision with root package name */
        public final String f404b;

        /* renamed from: c, reason: collision with root package name */
        public final int f405c;

        /* renamed from: d, reason: collision with root package name */
        public final int f406d;

        d(String str, int i2, int i3) {
            this.f404b = str;
            this.f403a = i2;
            this.f405c = i3;
            this.f406d = -1;
        }

        boolean a(int i2) {
            int i3;
            int i4 = this.f405c;
            if (i4 == 7 || i2 == 7 || i4 == i2 || (i3 = this.f406d) == i2) {
                return true;
            }
            if ((i4 == 4 || i3 == 4) && i2 == 3) {
                return true;
            }
            if ((i4 == 9 || i3 == 9) && i2 == 8) {
                return true;
            }
            return (i4 == 12 || i3 == 12) && i2 == 11;
        }

        d(String str, int i2, int i3, int i4) {
            this.f404b = str;
            this.f403a = i2;
            this.f405c = i3;
            this.f406d = i4;
        }
    }
}
