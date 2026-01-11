package J0;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f410b = Logger.getLogger(b.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private ByteOrder f411a = ByteOrder.BIG_ENDIAN;

    protected final void a(PrintWriter printWriter, String str, int i2, int i3) {
        printWriter.print(str + ": " + i2 + " (");
        int i4 = i2;
        for (int i5 = 0; i5 < i3; i5++) {
            if (i5 > 0) {
                printWriter.print(",");
            }
            int i6 = i4 & 255;
            printWriter.print(((char) i6) + " [" + i6 + "]");
            i4 >>= 8;
        }
        printWriter.println(") [0x" + Integer.toHexString(i2) + ", " + Integer.toBinaryString(i2) + "]");
        printWriter.flush();
    }

    protected final void b(String str, int i2, int i3) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    a(printWriter, str, i2, i3);
                    printWriter.flush();
                    stringWriter.flush();
                    f410b.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            f410b.log(Level.SEVERE, e2.getMessage(), (Throwable) e2);
        }
    }

    public ByteOrder c() {
        return this.f411a;
    }

    protected void d(ByteOrder byteOrder) {
        this.f411a = byteOrder;
    }
}
