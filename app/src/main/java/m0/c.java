package m0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f5217j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f5218k = new String[128];

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f5219l;

    /* renamed from: a, reason: collision with root package name */
    private final Writer f5220a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f5221b = new int[32];

    /* renamed from: c, reason: collision with root package name */
    private int f5222c = 0;

    /* renamed from: d, reason: collision with root package name */
    private String f5223d;

    /* renamed from: e, reason: collision with root package name */
    private String f5224e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5225f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5226g;

    /* renamed from: h, reason: collision with root package name */
    private String f5227h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5228i;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            f5218k[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = f5218k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f5219l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        q(6);
        this.f5224e = ":";
        this.f5228i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f5220a = writer;
    }

    private void D() throws IOException {
        if (this.f5227h != null) {
            a();
            w(this.f5227h);
            this.f5227h = null;
        }
    }

    private void a() throws IOException {
        int iP = p();
        if (iP == 5) {
            this.f5220a.write(44);
        } else if (iP != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m();
        r(4);
    }

    private void b() throws IOException {
        int iP = p();
        if (iP == 1) {
            r(2);
            m();
            return;
        }
        if (iP == 2) {
            this.f5220a.append(',');
            m();
        } else {
            if (iP == 4) {
                this.f5220a.append((CharSequence) this.f5224e);
                r(5);
                return;
            }
            if (iP != 6) {
                if (iP != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f5225f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            r(7);
        }
    }

    private c e(int i2, int i3, char c2) throws IOException {
        int iP = p();
        if (iP != i3 && iP != i2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f5227h != null) {
            throw new IllegalStateException("Dangling name: " + this.f5227h);
        }
        this.f5222c--;
        if (iP == i3) {
            m();
        }
        this.f5220a.write(c2);
        return this;
    }

    private static boolean k(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void m() throws IOException {
        if (this.f5223d == null) {
            return;
        }
        this.f5220a.write(10);
        int i2 = this.f5222c;
        for (int i3 = 1; i3 < i2; i3++) {
            this.f5220a.write(this.f5223d);
        }
    }

    private c o(int i2, char c2) throws IOException {
        b();
        q(i2);
        this.f5220a.write(c2);
        return this;
    }

    private int p() {
        int i2 = this.f5222c;
        if (i2 != 0) {
            return this.f5221b[i2 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void q(int i2) {
        int i3 = this.f5222c;
        int[] iArr = this.f5221b;
        if (i3 == iArr.length) {
            this.f5221b = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.f5221b;
        int i4 = this.f5222c;
        this.f5222c = i4 + 1;
        iArr2[i4] = i2;
    }

    private void r(int i2) {
        this.f5221b[this.f5222c - 1] = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void w(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f5226g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = m0.c.f5219l
            goto L9
        L7:
            java.lang.String[] r0 = m0.c.f5218k
        L9:
            java.io.Writer r1 = r8.f5220a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f5220a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f5220a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f5220a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r8 = r8.f5220a
            r8.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.c.w(java.lang.String):void");
    }

    public c A(Number number) throws IOException {
        if (number == null) {
            return n();
        }
        D();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!k(cls) && !f5217j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f5225f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        b();
        this.f5220a.append((CharSequence) string);
        return this;
    }

    public c B(String str) throws IOException {
        if (str == null) {
            return n();
        }
        D();
        b();
        w(str);
        return this;
    }

    public c C(boolean z2) throws IOException {
        D();
        b();
        this.f5220a.write(z2 ? "true" : "false");
        return this;
    }

    public c c() throws IOException {
        D();
        return o(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5220a.close();
        int i2 = this.f5222c;
        if (i2 > 1 || (i2 == 1 && this.f5221b[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f5222c = 0;
    }

    public c d() throws IOException {
        D();
        return o(3, '{');
    }

    public c f() {
        return e(1, 2, ']');
    }

    public void flush() throws IOException {
        if (this.f5222c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f5220a.flush();
    }

    public c g() {
        return e(3, 5, '}');
    }

    public final boolean h() {
        return this.f5228i;
    }

    public final boolean i() {
        return this.f5226g;
    }

    public boolean j() {
        return this.f5225f;
    }

    public c l(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f5227h != null) {
            throw new IllegalStateException();
        }
        if (this.f5222c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f5227h = str;
        return this;
    }

    public c n() throws IOException {
        if (this.f5227h != null) {
            if (!this.f5228i) {
                this.f5227h = null;
                return this;
            }
            D();
        }
        b();
        this.f5220a.write("null");
        return this;
    }

    public final void s(boolean z2) {
        this.f5226g = z2;
    }

    public final void t(String str) {
        if (str.length() == 0) {
            this.f5223d = null;
            this.f5224e = ":";
        } else {
            this.f5223d = str;
            this.f5224e = ": ";
        }
    }

    public final void u(boolean z2) {
        this.f5225f = z2;
    }

    public final void v(boolean z2) {
        this.f5228i = z2;
    }

    public c x(double d2) throws IOException {
        D();
        if (this.f5225f || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            b();
            this.f5220a.append((CharSequence) Double.toString(d2));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d2);
    }

    public c y(long j2) throws IOException {
        D();
        b();
        this.f5220a.write(Long.toString(j2));
        return this;
    }

    public c z(Boolean bool) throws IOException {
        if (bool == null) {
            return n();
        }
        D();
        b();
        this.f5220a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }
}
