package Z0;

import J0.e;
import J0.f;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
class d implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f1019e = {35, 63, 82, 65, 68, 73, 65, 78, 67, 69};

    /* renamed from: f, reason: collision with root package name */
    private static final Pattern f1020f = Pattern.compile("-Y (\\d+) \\+X (\\d+)");

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f1021g = {2, 2};

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f1022a;

    /* renamed from: b, reason: collision with root package name */
    private e f1023b;

    /* renamed from: c, reason: collision with root package name */
    private int f1024c = -1;

    /* renamed from: d, reason: collision with root package name */
    private int f1025d = -1;

    d(K0.a aVar) {
        this.f1022a = aVar.c();
    }

    private void b() throws IOException, I0.e {
        J0.c.n(this.f1022a, f1019e, "Not a valid HDR: Incorrect Header");
        a aVar = new a(this.f1022a);
        if (!aVar.b().isEmpty()) {
            throw new I0.e("Not a valid HDR: Incorrect Header");
        }
        this.f1023b = new e();
        for (String strB = aVar.b(); !strB.isEmpty(); strB = aVar.b()) {
            int iIndexOf = strB.indexOf(61);
            if (iIndexOf > 0) {
                String strSubstring = strB.substring(0, iIndexOf);
                String strSubstring2 = strB.substring(iIndexOf + 1);
                if ("FORMAT".equals(strSubstring2) && !"32-bit_rle_rgbe".equals(strSubstring2)) {
                    throw new I0.e("Only 32-bit_rle_rgbe images are supported, trying to read " + strSubstring2);
                }
                this.f1023b.c(strSubstring, strSubstring2);
            } else {
                this.f1023b.c("<command>", strB);
            }
        }
    }

    f a() throws IOException, I0.e {
        if (this.f1023b == null) {
            b();
        }
        return this.f1023b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1022a.close();
    }
}
