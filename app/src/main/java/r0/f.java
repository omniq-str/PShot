package R0;

import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class f extends J0.b {

    public interface a {
        boolean a();

        boolean b(int i2, byte[] bArr, int i3, byte[] bArr2, byte[] bArr3);

        void c(int i2, byte[] bArr, byte[] bArr2);
    }

    public f() {
        d(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r12.a() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r11 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        r12.c(r5, r6, J0.c.f(r11));
        h1.a.a(r2 + " markers");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
    
        if (r11 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(K0.a r11, R0.f.a r12) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "segmentLengthBytes"
            java.io.InputStream r11 = r11.c()
            J0.a r1 = R0.a.f609e     // Catch: java.lang.Throwable -> L67
            java.lang.String r2 = "Not a Valid JPEG File: doesn't begin with 0xffd8"
            J0.c.m(r11, r1, r2)     // Catch: java.lang.Throwable -> L67
            r1 = 0
            r2 = r1
        Lf:
            r3 = 2
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> L67
        L12:
            r4 = 1
            r5 = r6[r4]     // Catch: java.lang.Throwable -> L67
            r6[r1] = r5     // Catch: java.lang.Throwable -> L67
            java.lang.String r5 = "marker"
            java.lang.String r7 = "Could not read marker"
            byte r5 = J0.c.o(r5, r11, r7)     // Catch: java.lang.Throwable -> L67
            r6[r4] = r5     // Catch: java.lang.Throwable -> L67
            r4 = r6[r1]     // Catch: java.lang.Throwable -> L67
            r7 = r4 & 255(0xff, float:3.57E-43)
            r8 = 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L12
            r7 = r5 & 255(0xff, float:3.57E-43)
            if (r7 == r8) goto L12
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r4
            r4 = 65497(0xffd9, float:9.1781E-41)
            if (r5 == r4) goto L71
            r4 = 65498(0xffda, float:9.1782E-41)
            if (r5 != r4) goto L3f
            goto L71
        L3f:
            byte[] r8 = J0.c.q(r0, r11, r3, r0)     // Catch: java.lang.Throwable -> L67
            java.nio.ByteOrder r4 = r10.c()     // Catch: java.lang.Throwable -> L67
            int r7 = J0.d.v(r8, r4)     // Catch: java.lang.Throwable -> L67
            if (r7 < r3) goto L69
            java.lang.String r3 = "Segment Data"
            int r4 = r7 + (-2)
            java.lang.String r9 = "Invalid Segment: insufficient data"
            byte[] r9 = J0.c.q(r3, r11, r4, r9)     // Catch: java.lang.Throwable -> L67
            r4 = r12
            boolean r3 = r4.b(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L67
            if (r3 != 0) goto L64
            if (r11 == 0) goto L63
            r11.close()
        L63:
            return
        L64:
            int r2 = r2 + 1
            goto Lf
        L67:
            r10 = move-exception
            goto L9e
        L69:
            I0.e r10 = new I0.e     // Catch: java.lang.Throwable -> L67
            java.lang.String r12 = "Invalid segment size"
            r10.<init>(r12)     // Catch: java.lang.Throwable -> L67
            throw r10     // Catch: java.lang.Throwable -> L67
        L71:
            boolean r10 = r12.a()     // Catch: java.lang.Throwable -> L67
            if (r10 != 0) goto L7d
            if (r11 == 0) goto L7c
            r11.close()
        L7c:
            return
        L7d:
            byte[] r10 = J0.c.f(r11)     // Catch: java.lang.Throwable -> L67
            r12.c(r5, r6, r10)     // Catch: java.lang.Throwable -> L67
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L67
            r10.<init>()     // Catch: java.lang.Throwable -> L67
            r10.append(r2)     // Catch: java.lang.Throwable -> L67
            java.lang.String r12 = " markers"
            r10.append(r12)     // Catch: java.lang.Throwable -> L67
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L67
            h1.a.a(r10)     // Catch: java.lang.Throwable -> L67
            if (r11 == 0) goto L9d
            r11.close()
        L9d:
            return
        L9e:
            if (r11 == 0) goto La8
            r11.close()     // Catch: java.lang.Throwable -> La4
            goto La8
        La4:
            r11 = move-exception
            r10.addSuppressed(r11)
        La8:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: R0.f.e(K0.a, R0.f$a):void");
    }
}
