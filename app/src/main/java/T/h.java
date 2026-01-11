package T;

import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;

/* loaded from: classes.dex */
public class h {

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f877h = {0, 1, 1, 2, 4, 8, 0, 1, 0, 4, 8};

    /* renamed from: i, reason: collision with root package name */
    private static final SimpleDateFormat f878i = new SimpleDateFormat("yyyy:MM:dd kk:mm:ss");

    /* renamed from: j, reason: collision with root package name */
    private static Charset f879j = Charset.forName("US-ASCII");

    /* renamed from: a, reason: collision with root package name */
    private final short f880a;

    /* renamed from: b, reason: collision with root package name */
    private final short f881b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f882c;

    /* renamed from: d, reason: collision with root package name */
    private int f883d;

    /* renamed from: e, reason: collision with root package name */
    private int f884e;

    /* renamed from: f, reason: collision with root package name */
    private Object f885f = null;

    /* renamed from: g, reason: collision with root package name */
    private int f886g;

    h(short s2, short s3, int i2, int i3, boolean z2) {
        this.f880a = s2;
        this.f881b = s3;
        this.f883d = i2;
        this.f882c = z2;
        this.f884e = i3;
    }

    public static boolean A(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
    }

    public static boolean B(short s2) {
        return s2 == 1 || s2 == 2 || s2 == 3 || s2 == 4 || s2 == 5 || s2 == 7 || s2 == 9 || s2 == 10;
    }

    private boolean a(int i2) {
        return this.f882c && this.f883d != i2;
    }

    private boolean b(l[] lVarArr) {
        for (l lVar : lVarArr) {
            if (lVar.b() < -2147483648L || lVar.a() < -2147483648L || lVar.b() > 2147483647L || lVar.a() > 2147483647L) {
                return true;
            }
        }
        return false;
    }

    private boolean c(int[] iArr) {
        for (int i2 : iArr) {
            if (i2 < 0) {
                return true;
            }
        }
        return false;
    }

    private boolean d(long[] jArr) {
        for (long j2 : jArr) {
            if (j2 < 0 || j2 > 4294967295L) {
                return true;
            }
        }
        return false;
    }

    private boolean e(l[] lVarArr) {
        for (l lVar : lVarArr) {
            if (lVar.b() < 0 || lVar.a() < 0 || lVar.b() > 4294967295L || lVar.a() > 4294967295L) {
                return true;
            }
        }
        return false;
    }

    private boolean f(int[] iArr) {
        for (int i2 : iArr) {
            if (i2 > 65535 || i2 < 0) {
                return true;
            }
        }
        return false;
    }

    private static String g(short s2) {
        switch (s2) {
            case 1:
                return "UNSIGNED_BYTE";
            case 2:
                return "ASCII";
            case 3:
                return "UNSIGNED_SHORT";
            case 4:
                return "UNSIGNED_LONG";
            case 5:
                return "UNSIGNED_RATIONAL";
            case 6:
            case 8:
            default:
                return "";
            case 7:
                return "UNDEFINED";
            case 9:
                return "LONG";
            case 10:
                return "RATIONAL";
        }
    }

    public static int o(short s2) {
        return f877h[s2];
    }

    protected void C(boolean z2) {
        this.f882c = z2;
    }

    protected void D(int i2) {
        this.f884e = i2;
    }

    protected void E(int i2) {
        this.f886g = i2;
    }

    public boolean F(byte b2) {
        return L(new byte[]{b2});
    }

    public boolean G(int i2) {
        return N(new int[]{i2});
    }

    public boolean H(long j2) {
        return O(new long[]{j2});
    }

    public boolean I(l lVar) {
        return P(new l[]{lVar});
    }

    public boolean J(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Short) {
            return G(((Short) obj).shortValue() & 65535);
        }
        if (obj instanceof String) {
            return K((String) obj);
        }
        if (obj instanceof int[]) {
            return N((int[]) obj);
        }
        if (obj instanceof long[]) {
            return O((long[]) obj);
        }
        if (obj instanceof l) {
            return I((l) obj);
        }
        if (obj instanceof l[]) {
            return P((l[]) obj);
        }
        if (obj instanceof byte[]) {
            return L((byte[]) obj);
        }
        if (obj instanceof Integer) {
            return G(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return H(((Long) obj).longValue());
        }
        if (obj instanceof Byte) {
            return F(((Byte) obj).byteValue());
        }
        if (obj instanceof Short[]) {
            Short[] shArr = (Short[]) obj;
            int[] iArr = new int[shArr.length];
            for (int i2 = 0; i2 < shArr.length; i2++) {
                Short sh = shArr[i2];
                iArr[i2] = sh == null ? 0 : sh.shortValue() & 65535;
            }
            return N(iArr);
        }
        if (obj instanceof Integer[]) {
            Integer[] numArr = (Integer[]) obj;
            int[] iArr2 = new int[numArr.length];
            for (int i3 = 0; i3 < numArr.length; i3++) {
                Integer num = numArr[i3];
                iArr2[i3] = num == null ? 0 : num.intValue();
            }
            return N(iArr2);
        }
        if (obj instanceof Long[]) {
            Long[] lArr = (Long[]) obj;
            long[] jArr = new long[lArr.length];
            for (int i4 = 0; i4 < lArr.length; i4++) {
                Long l2 = lArr[i4];
                jArr[i4] = l2 == null ? 0L : l2.longValue();
            }
            return O(jArr);
        }
        if (!(obj instanceof Byte[])) {
            return false;
        }
        Byte[] bArr = (Byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        for (int i5 = 0; i5 < bArr.length; i5++) {
            Byte b2 = bArr[i5];
            bArr2[i5] = b2 == null ? (byte) 0 : b2.byteValue();
        }
        return L(bArr2);
    }

    public boolean K(String str) {
        short s2 = this.f881b;
        if (s2 != 2 && s2 != 7) {
            return false;
        }
        byte[] bytes = str.getBytes(f879j);
        if (bytes.length > 0) {
            if (bytes[bytes.length - 1] != 0 && this.f881b != 7) {
                bytes = Arrays.copyOf(bytes, bytes.length + 1);
            }
        } else if (this.f881b == 2 && this.f883d == 1) {
            bytes = new byte[]{0};
        }
        int length = bytes.length;
        if (a(length)) {
            return false;
        }
        this.f883d = length;
        this.f885f = bytes;
        return true;
    }

    public boolean L(byte[] bArr) {
        return M(bArr, 0, bArr.length);
    }

    public boolean M(byte[] bArr, int i2, int i3) {
        if (a(i3)) {
            return false;
        }
        short s2 = this.f881b;
        if (s2 != 1 && s2 != 7) {
            return false;
        }
        byte[] bArr2 = new byte[i3];
        this.f885f = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.f883d = i3;
        return true;
    }

    public boolean N(int[] iArr) {
        if (a(iArr.length)) {
            return false;
        }
        short s2 = this.f881b;
        if (s2 != 3 && s2 != 9 && s2 != 4) {
            return false;
        }
        if (s2 == 3 && f(iArr)) {
            return false;
        }
        if (this.f881b == 4 && c(iArr)) {
            return false;
        }
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        this.f885f = jArr;
        this.f883d = iArr.length;
        return true;
    }

    public boolean O(long[] jArr) {
        if (a(jArr.length) || this.f881b != 4 || d(jArr)) {
            return false;
        }
        this.f885f = jArr;
        this.f883d = jArr.length;
        return true;
    }

    public boolean P(l[] lVarArr) {
        if (a(lVarArr.length)) {
            return false;
        }
        short s2 = this.f881b;
        if (s2 != 5 && s2 != 10) {
            return false;
        }
        if (s2 == 5 && e(lVarArr)) {
            return false;
        }
        if (this.f881b == 10 && b(lVarArr)) {
            return false;
        }
        this.f885f = lVarArr;
        this.f883d = lVarArr.length;
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hVar.f880a != this.f880a || hVar.f883d != this.f883d || hVar.f881b != this.f881b) {
            return false;
        }
        Object obj2 = this.f885f;
        if (obj2 == null) {
            return hVar.f885f == null;
        }
        Object obj3 = hVar.f885f;
        if (obj3 == null) {
            return false;
        }
        if (obj2 instanceof long[]) {
            if (obj3 instanceof long[]) {
                return Arrays.equals((long[]) obj2, (long[]) obj3);
            }
            return false;
        }
        if (obj2 instanceof l[]) {
            if (obj3 instanceof l[]) {
                return Arrays.equals((l[]) obj2, (l[]) obj3);
            }
            return false;
        }
        if (!(obj2 instanceof byte[])) {
            return obj2.equals(obj3);
        }
        if (obj3 instanceof byte[]) {
            return Arrays.equals((byte[]) obj2, (byte[]) obj3);
        }
        return false;
    }

    public String h() {
        Object obj = this.f885f;
        if (obj == null) {
            return "";
        }
        if (obj instanceof byte[]) {
            return this.f881b == 2 ? new String((byte[]) obj, f879j) : Arrays.toString((byte[]) obj);
        }
        if (obj instanceof long[]) {
            return ((long[]) obj).length == 1 ? String.valueOf(((long[]) obj)[0]) : Arrays.toString((long[]) obj);
        }
        if (!(obj instanceof Object[])) {
            return obj.toString();
        }
        if (((Object[]) obj).length != 1) {
            return Arrays.toString((Object[]) obj);
        }
        Object obj2 = ((Object[]) obj)[0];
        return obj2 == null ? "" : obj2.toString();
    }

    protected void i(int i2) {
        this.f883d = i2;
    }

    protected void j(byte[] bArr) {
        k(bArr, 0, bArr.length);
    }

    protected void k(byte[] bArr, int i2, int i3) {
        short s2 = this.f881b;
        if (s2 != 7 && s2 != 1) {
            throw new IllegalArgumentException("Cannot get BYTE value from " + g(this.f881b));
        }
        Object obj = this.f885f;
        int i4 = this.f883d;
        if (i3 > i4) {
            i3 = i4;
        }
        System.arraycopy(obj, 0, bArr, i2, i3);
    }

    public int l() {
        return this.f883d;
    }

    public int m() {
        return l() * o(n());
    }

    public short n() {
        return this.f881b;
    }

    public int p() {
        return this.f884e;
    }

    protected int q() {
        return this.f886g;
    }

    protected l r(int i2) {
        short s2 = this.f881b;
        if (s2 == 10 || s2 == 5) {
            return ((l[]) this.f885f)[i2];
        }
        throw new IllegalArgumentException("Cannot get RATIONAL value from " + g(this.f881b));
    }

    protected byte[] s() {
        return (byte[]) this.f885f;
    }

    public short t() {
        return this.f880a;
    }

    public String toString() {
        return String.format("tag id: %04X\n", Short.valueOf(this.f880a)) + "ifd id: " + this.f884e + "\ntype: " + g(this.f881b) + "\ncount: " + this.f883d + "\noffset: " + this.f886g + "\nvalue: " + h() + "\n";
    }

    public Object u() {
        return this.f885f;
    }

    public int v(int i2) {
        int[] iArrW = w();
        return (iArrW == null || iArrW.length < 1) ? i2 : iArrW[0];
    }

    public int[] w() {
        Object obj = this.f885f;
        int[] iArr = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            iArr = new int[jArr.length];
            for (int i2 = 0; i2 < jArr.length; i2++) {
                iArr[i2] = (int) jArr[i2];
            }
        }
        return iArr;
    }

    protected long x(int i2) {
        Object obj = this.f885f;
        if (obj instanceof long[]) {
            return ((long[]) obj)[i2];
        }
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i2];
        }
        throw new IllegalArgumentException("Cannot get integer value from " + g(this.f881b));
    }

    protected boolean y() {
        return this.f882c;
    }

    public boolean z() {
        return this.f885f != null;
    }
}
