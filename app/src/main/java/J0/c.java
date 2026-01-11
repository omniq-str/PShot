package J0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f412a = Logger.getLogger(c.class.getName());

    public static int a(char c2, char c3, char c4, char c5) {
        return ((c2 & 255) << 24) | ((c3 & 255) << 16) | ((c4 & 255) << 8) | (c5 & 255);
    }

    public static boolean b(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        if (bArr.length < i2 + i4 || bArr2.length < i3 + i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i2 + i5] != bArr2[i3 + i5]) {
                return false;
            }
        }
        return true;
    }

    public static void c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0);
    }

    public static int e(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static byte[] f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        c(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] g(byte[] bArr, int i2) {
        if (i2 > bArr.length) {
            i2 = bArr.length;
        }
        return v(bArr, 0, i2);
    }

    public static void h(String str, byte b2) {
        f412a.finest(str + ": '" + Integer.toBinaryString(b2 & 255));
    }

    public static void i(String str, int i2) {
        f412a.finest(str + ": '" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255)) + "'");
    }

    public static byte[] j(int i2) {
        return new byte[]{(byte) (i2 >> 24), (byte) (i2 >> 16), (byte) (i2 >> 8), (byte) i2};
    }

    public static int k(String str, InputStream inputStream, String str2, ByteOrder byteOrder) throws IOException {
        int i2 = inputStream.read();
        int i3 = inputStream.read();
        if ((i2 | i3) >= 0) {
            return byteOrder == ByteOrder.BIG_ENDIAN ? (i2 << 8) | i3 : i2 | (i3 << 8);
        }
        throw new IOException(str2);
    }

    public static int l(String str, InputStream inputStream, String str2, ByteOrder byteOrder) throws IOException {
        int i2 = inputStream.read();
        int i3 = inputStream.read();
        int i4 = inputStream.read();
        int i5 = inputStream.read();
        if ((i2 | i3 | i4 | i5) >= 0) {
            return byteOrder == ByteOrder.BIG_ENDIAN ? (i2 << 24) | (i3 << 16) | (i4 << 8) | i5 : i2 | (i5 << 24) | (i4 << 16) | (i3 << 8);
        }
        throw new IOException(str2);
    }

    public static void m(InputStream inputStream, a aVar, String str) throws IOException, I0.e {
        for (int i2 = 0; i2 < aVar.c(); i2++) {
            int i3 = inputStream.read();
            byte b2 = (byte) (i3 & 255);
            if (i3 < 0) {
                throw new I0.e("Unexpected EOF.");
            }
            if (b2 != aVar.b(i2)) {
                throw new I0.e(str);
            }
        }
    }

    public static void n(InputStream inputStream, byte[] bArr, String str) throws IOException, I0.e {
        for (byte b2 : bArr) {
            int i2 = inputStream.read();
            byte b3 = (byte) (i2 & 255);
            if (i2 < 0) {
                throw new I0.e("Unexpected EOF.");
            }
            if (b3 != b2) {
                throw new I0.e(str);
            }
        }
    }

    public static byte o(String str, InputStream inputStream, String str2) throws IOException {
        int i2 = inputStream.read();
        if (i2 >= 0) {
            return (byte) (i2 & 255);
        }
        throw new IOException(str2);
    }

    public static byte[] p(InputStream inputStream, int i2) {
        return q("", inputStream, i2, "Unexpected EOF");
    }

    public static byte[] q(String str, InputStream inputStream, int i2, String str2) throws IOException {
        if (i2 < 0) {
            throw new IOException(String.format("%s, invalid length: %d", str2, Integer.valueOf(i2)));
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                throw new IOException(str2 + " count: " + i4 + " read: " + i3 + " length: " + i2);
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] r(String str, byte[] bArr, int i2) {
        return v(bArr, i2, bArr.length - i2);
    }

    public static boolean s(int i2, InputStream inputStream) throws IOException {
        byte[] bArrJ = j(i2);
        while (true) {
            int i3 = 0;
            do {
                int i4 = inputStream.read();
                if (i4 == -1) {
                    return false;
                }
                if (bArrJ[i3] == i4) {
                    i3++;
                }
            } while (i3 != bArrJ.length);
            return true;
        }
    }

    public static void t(InputStream inputStream, long j2) throws IOException {
        u(inputStream, j2, "Couldn't skip bytes");
    }

    public static void u(InputStream inputStream, long j2, String str) throws IOException {
        long j3 = 0;
        while (j2 != j3) {
            long jSkip = inputStream.skip(j2 - j3);
            if (jSkip < 1) {
                throw new IOException(str + " (" + jSkip + ")");
            }
            j3 += jSkip;
        }
    }

    public static byte[] v(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    public static boolean w(byte[] bArr, a aVar) {
        if (bArr == null || bArr.length < aVar.c()) {
            return false;
        }
        for (int i2 = 0; i2 < aVar.c(); i2++) {
            if (bArr[i2] != aVar.b(i2)) {
                return false;
            }
        }
        return true;
    }
}
