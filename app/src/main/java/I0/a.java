package I0;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f264d = Logger.getLogger(a.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final boolean f265a;

    /* renamed from: b, reason: collision with root package name */
    private final String f266b;

    /* renamed from: c, reason: collision with root package name */
    private final List f267c = new ArrayList();

    public a(String str, boolean z2) {
        this.f266b = str;
        this.f265a = z2;
    }

    public static a h() {
        return new a("ignore", false);
    }

    private String i(int i2) {
        return i2 + " (" + Integer.toHexString(i2) + ")";
    }

    public void a(String str) throws e {
        this.f267c.add(str);
        if (this.f265a) {
            throw new e(str);
        }
    }

    public void b(String str, int i2) throws e {
        a(str + ": " + i(i2));
    }

    public boolean c(String str, int i2, int i3, int i4) throws e {
        if (i4 >= i2 && i4 <= i3) {
            return true;
        }
        a(str + ": bounds check: " + i2 + " <= " + i4 + " <= " + i3 + ": false");
        return false;
    }

    public boolean d(String str, int i2, int i3) {
        return e(str, new int[]{i2}, i3);
    }

    public boolean e(String str, int[] iArr, int i2) throws e {
        for (int i3 : iArr) {
            if (i2 == i3) {
                return true;
            }
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append(str);
        sb.append(": Unexpected value: (valid: ");
        if (iArr.length > 1) {
            sb.append('{');
        }
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(i(iArr[i4]));
        }
        if (iArr.length > 1) {
            sb.append('}');
        }
        sb.append(", actual: ");
        sb.append(i(i2));
        sb.append(")");
        a(sb.toString());
        return false;
    }

    public boolean f(String str, byte[] bArr, byte[] bArr2) throws e {
        if (bArr.length != bArr2.length) {
            a(str + ": Unexpected length: (expected: " + bArr.length + ", actual: " + bArr2.length + ")");
            return false;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                a(str + ": Unexpected value: (expected: " + i(bArr[i2]) + ", actual: " + i(bArr2[i2]) + ")");
                return false;
            }
        }
        return true;
    }

    public void g(PrintWriter printWriter) {
        printWriter.println("Format Compliance: " + this.f266b);
        if (this.f267c.isEmpty()) {
            printWriter.println("\tNo comments.");
        } else {
            int i2 = 0;
            while (i2 < this.f267c.size()) {
                StringBuilder sb = new StringBuilder();
                sb.append("\t");
                int i3 = i2 + 1;
                sb.append(i3);
                sb.append(": ");
                sb.append((String) this.f267c.get(i2));
                printWriter.println(sb.toString());
                i2 = i3;
            }
        }
        printWriter.println("");
        printWriter.flush();
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        g(new PrintWriter(stringWriter));
        return stringWriter.getBuffer().toString();
    }
}
