package S0;

import I0.i;
import I0.k;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class b extends J0.b {

    /* renamed from: c, reason: collision with root package name */
    private static final Logger f630c = Logger.getLogger(b.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final ByteOrder f631d = ByteOrder.BIG_ENDIAN;

    /* renamed from: e, reason: collision with root package name */
    private static final List f632e = Arrays.asList(1084, 1085, 1086, 1087);

    /* renamed from: f, reason: collision with root package name */
    private static final Charset f633f = StandardCharsets.ISO_8859_1;

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f634g = {27, 37, 71};

    public b() {
        d(ByteOrder.BIG_ENDIAN);
    }

    private Charset e(byte[] bArr) {
        String str = new String(bArr, StandardCharsets.ISO_8859_1);
        try {
            if (Charset.isSupported(str)) {
                return Charset.forName(str);
            }
        } catch (IllegalArgumentException unused) {
        }
        byte[] bArr2 = new byte[bArr.length];
        int i2 = 0;
        for (byte b2 : bArr) {
            if (b2 != 32) {
                bArr2[i2] = b2;
                i2++;
            }
        }
        return Objects.deepEquals(bArr2, f634g) ? StandardCharsets.UTF_8 : f633f;
    }

    public boolean f(byte[] bArr) {
        J0.a aVar = R0.a.f613i;
        if (!J0.c.w(bArr, aVar)) {
            return false;
        }
        int iC = aVar.c();
        return iC + 4 <= bArr.length && J0.d.i(bArr, iC, f631d) == R0.a.f614j;
    }

    protected List g(byte[] bArr, boolean z2) throws IOException {
        byte[] bArr2;
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            J0.a aVar = R0.a.f613i;
            if (!aVar.a(J0.c.q("", byteArrayInputStream, aVar.c(), "App13 Segment missing identification string"))) {
                throw new I0.e("Not a Photoshop App13 Segment");
            }
            while (true) {
                try {
                    ByteOrder byteOrder = f631d;
                    int iL = J0.c.l("", byteArrayInputStream, "Image Resource Block missing identification string", byteOrder);
                    int i2 = R0.a.f614j;
                    if (iL != i2) {
                        throw new I0.e("Invalid Image Resource Block Signature");
                    }
                    int iK = J0.c.k("", byteArrayInputStream, "Image Resource Block missing type", byteOrder);
                    h1.a.a("blockType: " + iK + " (0x" + Integer.toHexString(iK) + ")");
                    if (f632e.contains(Integer.valueOf(iK))) {
                        h1.a.a("Skipping blockType: " + iK + " (0x" + Integer.toHexString(iK) + ")");
                        J0.c.s(i2, byteArrayInputStream);
                    } else {
                        byte bO = J0.c.o("Name length", byteArrayInputStream, "Image Resource Block missing name length");
                        if (bO > 0) {
                            h1.a.a("blockNameLength: " + ((int) bO) + " (0x" + Integer.toHexString(bO) + ")");
                        }
                        if (bO == 0) {
                            J0.c.o("Block name bytes", byteArrayInputStream, "Image Resource Block has invalid name");
                            bArr2 = i.f314a;
                        } else {
                            try {
                                byte[] bArrQ = J0.c.q("", byteArrayInputStream, bO, "Invalid Image Resource Block name");
                                if (bO % 2 == 0) {
                                    J0.c.o("Padding byte", byteArrayInputStream, "Image Resource Block missing padding byte");
                                }
                                bArr2 = bArrQ;
                            } catch (IOException e2) {
                                if (z2) {
                                    throw e2;
                                }
                                byteArrayInputStream.close();
                                return arrayList;
                            }
                        }
                        int iL2 = J0.c.l("", byteArrayInputStream, "Image Resource Block missing size", byteOrder);
                        h1.a.a("blockSize: " + iL2 + " (0x" + Integer.toHexString(iL2) + ")");
                        if (iL2 > bArr.length) {
                            throw new I0.e("Invalid Block Size : " + iL2 + " > " + bArr.length);
                        }
                        try {
                            arrayList.add(new a(iK, bArr2, J0.c.q("", byteArrayInputStream, iL2, "Invalid Image Resource Block data")));
                            if (iL2 % 2 != 0) {
                                J0.c.o("Padding byte", byteArrayInputStream, "Image Resource Block missing padding byte");
                            }
                        } catch (IOException e3) {
                            if (z2) {
                                throw e3;
                            }
                            byteArrayInputStream.close();
                            return arrayList;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    protected List h(byte[] bArr) {
        Charset charsetE = f633f;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= bArr.length) {
                return arrayList;
            }
            int i4 = bArr[i2] & 255;
            h1.a.a("tagMarker: " + i4 + " (0x" + Integer.toHexString(i4) + ")");
            if (i4 != 28) {
                Logger logger = f630c;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("Unexpected record tag marker in IPTC data.");
                }
                return arrayList;
            }
            int i5 = bArr[i3] & 255;
            h1.a.a("recordNumber: " + i5 + " (0x" + Integer.toHexString(i5) + ")");
            int i6 = bArr[i2 + 2] & 255;
            h1.a.a("recordType: " + i6 + " (0x" + Integer.toHexString(i6) + ")");
            int iU = J0.d.u(bArr, i2 + 3, c());
            int i7 = i2 + 5;
            boolean z2 = iU > 32767;
            int i8 = iU & 32767;
            if (z2) {
                h1.a.a("extendedDataset. dataFieldCountLength: " + i8);
            }
            if (z2) {
                return arrayList;
            }
            byte[] bArrV = J0.c.v(bArr, i7, iU);
            i2 = i7 + iU;
            if (i5 == 1 && i6 == 90) {
                charsetE = e(bArrV);
            } else if (i5 == 2) {
                if (i6 == 0) {
                    Logger logger2 = f630c;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine("ignore record version record! " + arrayList.size());
                    }
                } else {
                    arrayList.add(new d(f.a(i6), new String(bArrV, charsetE)));
                }
            }
        }
    }

    public h i(byte[] bArr, k kVar) {
        return j(bArr, kVar != null && kVar.a());
    }

    public h j(byte[] bArr, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        List<a> listG = g(bArr, z2);
        for (a aVar : listG) {
            if (aVar.b()) {
                arrayList.addAll(h(aVar.a()));
            }
        }
        return new h(arrayList, listG);
    }
}
