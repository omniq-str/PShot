package J0;

import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class d {
    private static double a(byte[] bArr, int i2, ByteOrder byteOrder) {
        long j2 = bArr[i2] & 255;
        long j3 = bArr[i2 + 1] & 255;
        long j4 = bArr[i2 + 2] & 255;
        long j5 = bArr[i2 + 3] & 255;
        long j6 = bArr[i2 + 4] & 255;
        long j7 = bArr[i2 + 5] & 255;
        long j8 = bArr[i2 + 6] & 255;
        long j9 = 255 & bArr[i2 + 7];
        return Double.longBitsToDouble(byteOrder == ByteOrder.BIG_ENDIAN ? (j2 << 56) | (j3 << 48) | (j4 << 40) | (j5 << 32) | (j6 << 24) | (j7 << 16) | (j8 << 8) | j9 : j2 | (j9 << 56) | (j8 << 48) | (j7 << 40) | (j6 << 32) | (j5 << 24) | (j4 << 16) | (j3 << 8));
    }

    public static double b(byte[] bArr, ByteOrder byteOrder) {
        return a(bArr, 0, byteOrder);
    }

    private static double[] c(byte[] bArr, int i2, int i3, ByteOrder byteOrder) {
        int i4 = i3 / 8;
        double[] dArr = new double[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            dArr[i5] = a(bArr, (i5 * 8) + i2, byteOrder);
        }
        return dArr;
    }

    public static double[] d(byte[] bArr, ByteOrder byteOrder) {
        return c(bArr, 0, bArr.length, byteOrder);
    }

    private static float e(byte[] bArr, int i2, ByteOrder byteOrder) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        int i6 = bArr[i2 + 3] & 255;
        return Float.intBitsToFloat(byteOrder == ByteOrder.BIG_ENDIAN ? i6 | (i3 << 24) | (i4 << 16) | (i5 << 8) : (i6 << 24) | (i5 << 16) | (i4 << 8) | i3);
    }

    public static float f(byte[] bArr, ByteOrder byteOrder) {
        return e(bArr, 0, byteOrder);
    }

    private static float[] g(byte[] bArr, int i2, int i3, ByteOrder byteOrder) {
        int i4 = i3 / 4;
        float[] fArr = new float[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = e(bArr, (i5 * 4) + i2, byteOrder);
        }
        return fArr;
    }

    public static float[] h(byte[] bArr, ByteOrder byteOrder) {
        return g(bArr, 0, bArr.length, byteOrder);
    }

    public static int i(byte[] bArr, int i2, ByteOrder byteOrder) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        int i6 = bArr[i2 + 3] & 255;
        return byteOrder == ByteOrder.BIG_ENDIAN ? i6 | (i3 << 24) | (i4 << 16) | (i5 << 8) : (i6 << 24) | (i5 << 16) | (i4 << 8) | i3;
    }

    public static int j(byte[] bArr, ByteOrder byteOrder) {
        return i(bArr, 0, byteOrder);
    }

    private static int[] k(byte[] bArr, int i2, int i3, ByteOrder byteOrder) {
        int i4 = i3 / 4;
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = i(bArr, (i5 * 4) + i2, byteOrder);
        }
        return iArr;
    }

    public static int[] l(byte[] bArr, ByteOrder byteOrder) {
        return k(bArr, 0, bArr.length, byteOrder);
    }

    private static g m(byte[] bArr, int i2, ByteOrder byteOrder, boolean z2) {
        int i3;
        int i4;
        int i5 = bArr[i2] & 255;
        int i6 = bArr[i2 + 1] & 255;
        int i7 = bArr[i2 + 2] & 255;
        int i8 = bArr[i2 + 3] & 255;
        int i9 = bArr[i2 + 4] & 255;
        int i10 = bArr[i2 + 5] & 255;
        int i11 = bArr[i2 + 6] & 255;
        int i12 = bArr[i2 + 7] & 255;
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            i3 = (i5 << 24) | (i6 << 16) | (i7 << 8) | i8;
            i4 = i12 | (i9 << 24) | (i10 << 16) | (i11 << 8);
        } else {
            i3 = (i8 << 24) | (i7 << 16) | (i6 << 8) | i5;
            i4 = (i12 << 24) | (i11 << 16) | (i10 << 8) | i9;
        }
        return new g(i3, i4, z2);
    }

    public static g n(byte[] bArr, ByteOrder byteOrder, boolean z2) {
        return m(bArr, 0, byteOrder, z2);
    }

    private static g[] o(byte[] bArr, int i2, int i3, ByteOrder byteOrder, boolean z2) {
        int i4 = i3 / 8;
        g[] gVarArr = new g[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            gVarArr[i5] = m(bArr, (i5 * 8) + i2, byteOrder, z2);
        }
        return gVarArr;
    }

    public static g[] p(byte[] bArr, ByteOrder byteOrder, boolean z2) {
        return o(bArr, 0, bArr.length, byteOrder, z2);
    }

    private static short q(byte[] bArr, int i2, ByteOrder byteOrder) {
        return (short) u(bArr, i2, byteOrder);
    }

    public static short r(byte[] bArr, ByteOrder byteOrder) {
        return q(bArr, 0, byteOrder);
    }

    private static short[] s(byte[] bArr, int i2, int i3, ByteOrder byteOrder) {
        int i4 = i3 / 2;
        short[] sArr = new short[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            sArr[i5] = q(bArr, (i5 * 2) + i2, byteOrder);
        }
        return sArr;
    }

    public static short[] t(byte[] bArr, ByteOrder byteOrder) {
        return s(bArr, 0, bArr.length, byteOrder);
    }

    public static int u(byte[] bArr, int i2, ByteOrder byteOrder) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        return byteOrder == ByteOrder.BIG_ENDIAN ? i4 | (i3 << 8) : (i4 << 8) | i3;
    }

    public static int v(byte[] bArr, ByteOrder byteOrder) {
        return u(bArr, 0, byteOrder);
    }
}
