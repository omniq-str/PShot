package O0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class i extends I0.d {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f538d = Logger.getLogger(i.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final String f539e;

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f540f;

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f541g;

    /* renamed from: h, reason: collision with root package name */
    private static final byte[] f542h;

    static {
        I0.c cVar = I0.c.GIF;
        f539e = cVar.a();
        f540f = cVar.d();
        f541g = new byte[]{71, 73, 70};
        f542h = new byte[]{88, 77, 80, 32, 68, 97, 116, 97, 88, 77, 80};
    }

    public i() {
        super.d(ByteOrder.LITTLE_ENDIAN);
    }

    private int A(int i2, int i3) {
        int i4 = 1;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 *= i2;
        }
        return i4;
    }

    private int l(int i2) {
        return A(2, i2 + 1) * 3;
    }

    static a m(int i2) throws I0.e {
        switch (i2) {
            case 0:
                return a.UNSPECIFIED;
            case 1:
                return a.DO_NOT_DISPOSE;
            case 2:
                return a.RESTORE_TO_BACKGROUND;
            case 3:
                return a.RESTORE_TO_PREVIOUS;
            case 4:
                return a.TO_BE_DEFINED_1;
            case 5:
                return a.TO_BE_DEFINED_2;
            case 6:
                return a.TO_BE_DEFINED_3;
            case 7:
                return a.TO_BE_DEFINED_4;
            default:
                throw new I0.e("GIF: Invalid parsing of disposal method");
        }
    }

    private List n(List list, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f508a == i2) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List o(e eVar) throws I0.e {
        List listN = n(eVar.f525b, 44);
        if (listN.isEmpty()) {
            throw new I0.e("GIF: Couldn't read Image Descriptor");
        }
        List listN2 = n(eVar.f525b, 8697);
        if (!listN2.isEmpty() && listN2.size() != listN.size()) {
            throw new I0.e("GIF: Invalid amount of Graphic Control Extensions");
        }
        ArrayList arrayList = new ArrayList(listN.size());
        for (int i2 = 0; i2 < listN.size(); i2++) {
            l lVar = (l) listN.get(i2);
            if (lVar == null) {
                throw new I0.e(String.format("GIF: Couldn't read Image Descriptor of image number %d", Integer.valueOf(i2)));
            }
            arrayList.add(new f(lVar, listN2.isEmpty() ? null : (k) listN2.get(i2)));
        }
        return arrayList;
    }

    private List q(d dVar, InputStream inputStream, boolean z2, I0.a aVar) throws IOException, I0.e {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i2 = inputStream.read();
            if (i2 == -1) {
                throw new I0.e("GIF: unexpected end of data");
            }
            if (i2 != 0) {
                if (i2 == 33) {
                    int i3 = inputStream.read();
                    int i4 = ((i2 & 255) << 8) | (i3 & 255);
                    if (i3 != 1) {
                        if (i3 == 249) {
                            arrayList.add(w(i4, inputStream));
                        } else if (i3 != 254) {
                            if (i3 != 255) {
                                if (aVar != null) {
                                    aVar.b("Unknown block", i4);
                                }
                                arrayList.add(u(inputStream, i4));
                            } else {
                                byte[] bArrZ = z(inputStream);
                                if (aVar != null) {
                                    aVar.b("Unknown Application Extension (" + new String(bArrZ, StandardCharsets.US_ASCII) + ")", i4);
                                }
                                if (bArrZ.length > 0) {
                                    arrayList.add(v(inputStream, i4, bArrZ));
                                }
                            }
                        }
                    }
                    arrayList.add(u(inputStream, i4));
                } else {
                    if (i2 != 44) {
                        if (i2 == 59) {
                            return arrayList;
                        }
                        throw new I0.e("GIF: unknown code: " + i2);
                    }
                    arrayList.add(y(dVar, i2, inputStream, z2, aVar));
                }
            }
        }
    }

    private byte[] r(InputStream inputStream, int i2) {
        return J0.c.q("block", inputStream, l(i2), "GIF: corrupt Color Table");
    }

    private e s(K0.a aVar, boolean z2) {
        return t(aVar, z2, I0.a.h());
    }

    private e t(K0.a aVar, boolean z2, I0.a aVar2) throws IOException {
        InputStream inputStreamC = aVar.c();
        try {
            d dVarX = x(inputStreamC, aVar2);
            e eVar = new e(dVarX, dVarX.f520l ? r(inputStreamC, dVarX.f523o) : null, q(dVarX, inputStreamC, z2, aVar2));
            if (inputStreamC != null) {
                inputStreamC.close();
            }
            return eVar;
        } catch (Throwable th) {
            if (inputStreamC != null) {
                try {
                    inputStreamC.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private b u(InputStream inputStream, int i2) {
        return v(inputStream, i2, null);
    }

    private b v(InputStream inputStream, int i2, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null) {
            arrayList.add(bArr);
        }
        while (true) {
            byte[] bArrZ = z(inputStream);
            if (bArrZ.length < 1) {
                return new b(i2, arrayList);
            }
            arrayList.add(bArrZ);
        }
    }

    private k w(int i2, InputStream inputStream) throws IOException {
        J0.c.o("block_size", inputStream, "GIF: corrupt GraphicControlExt");
        byte bO = J0.c.o("packed fields", inputStream, "GIF: corrupt GraphicControlExt");
        int i3 = (bO & 28) >> 2;
        boolean z2 = (bO & 1) != 0;
        int iK = J0.c.k("delay in milliseconds", inputStream, "GIF: corrupt GraphicControlExt", c());
        int iO = J0.c.o("transparent color index", inputStream, "GIF: corrupt GraphicControlExt") & 255;
        J0.c.o("block terminator", inputStream, "GIF: corrupt GraphicControlExt");
        return new k(i2, bO, i3, z2, iK, iO);
    }

    private d x(InputStream inputStream, I0.a aVar) throws IOException, I0.e {
        byte b2;
        int i2;
        byte b3;
        byte bO = J0.c.o("identifier1", inputStream, "Not a Valid GIF File");
        byte bO2 = J0.c.o("identifier2", inputStream, "Not a Valid GIF File");
        byte bO3 = J0.c.o("identifier3", inputStream, "Not a Valid GIF File");
        byte bO4 = J0.c.o("version1", inputStream, "Not a Valid GIF File");
        byte bO5 = J0.c.o("version2", inputStream, "Not a Valid GIF File");
        byte bO6 = J0.c.o("version3", inputStream, "Not a Valid GIF File");
        if (aVar != null) {
            aVar.f("Signature", f541g, new byte[]{bO, bO2, bO3});
            aVar.d("version", 56, bO4);
            aVar.e("version", new int[]{55, 57}, bO5);
            aVar.d("version", 97, bO6);
        }
        Logger logger = f538d;
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            J0.c.i("identifier: ", (bO << 16) | (bO2 << 8) | bO3);
            J0.c.i("version: ", (bO4 << 16) | (bO5 << 8) | bO6);
        }
        int iK = J0.c.k("Logical Screen Width", inputStream, "Not a Valid GIF File", c());
        int iK2 = J0.c.k("Logical Screen Height", inputStream, "Not a Valid GIF File", c());
        if (aVar != null) {
            aVar.c("Width", 1, Integer.MAX_VALUE, iK);
            aVar.c("Height", 1, Integer.MAX_VALUE, iK2);
        }
        byte bO7 = J0.c.o("Packed Fields", inputStream, "Not a Valid GIF File");
        byte bO8 = J0.c.o("Background Color Index", inputStream, "Not a Valid GIF File");
        byte bO9 = J0.c.o("Pixel Aspect Ratio", inputStream, "Not a Valid GIF File");
        if (logger.isLoggable(level)) {
            J0.c.h("PackedFields bits", bO7);
        }
        boolean z2 = (bO7 & 128) > 0;
        if (logger.isLoggable(level)) {
            StringBuilder sb = new StringBuilder();
            b2 = bO9;
            sb.append("GlobalColorTableFlag: ");
            sb.append(z2);
            logger.finest(sb.toString());
        } else {
            b2 = bO9;
        }
        byte b4 = (byte) ((bO7 >> 4) & 7);
        if (logger.isLoggable(level)) {
            StringBuilder sb2 = new StringBuilder();
            i2 = iK;
            sb2.append("ColorResolution: ");
            sb2.append((int) b4);
            logger.finest(sb2.toString());
        } else {
            i2 = iK;
        }
        boolean z3 = (bO7 & 8) > 0;
        if (logger.isLoggable(level)) {
            StringBuilder sb3 = new StringBuilder();
            b3 = b4;
            sb3.append("SortFlag: ");
            sb3.append(z3);
            logger.finest(sb3.toString());
        } else {
            b3 = b4;
        }
        byte b5 = (byte) (bO7 & 7);
        if (logger.isLoggable(level)) {
            logger.finest("SizeofGlobalColorTable: " + ((int) b5));
        }
        if (aVar != null && z2 && bO8 != -1) {
            aVar.c("Background Color Index", 0, l(b5), bO8);
        }
        return new d(bO, bO2, bO3, bO4, bO5, bO6, i2, iK2, bO7, bO8, b2, z2, b3, z3, b5);
    }

    private l y(d dVar, int i2, InputStream inputStream, boolean z2, I0.a aVar) throws IOException, I0.e {
        byte[] bArrE;
        int iK = J0.c.k("Image Left Position", inputStream, "Not a Valid GIF File", c());
        int iK2 = J0.c.k("Image Top Position", inputStream, "Not a Valid GIF File", c());
        int iK3 = J0.c.k("Image Width", inputStream, "Not a Valid GIF File", c());
        int iK4 = J0.c.k("Image Height", inputStream, "Not a Valid GIF File", c());
        byte bO = J0.c.o("Packed Fields", inputStream, "Not a Valid GIF File");
        if (aVar != null) {
            aVar.c("Width", 1, dVar.f515g, iK3);
            aVar.c("Height", 1, dVar.f516h, iK4);
            aVar.c("Left Position", 0, dVar.f515g - iK3, iK);
            aVar.c("Top Position", 0, dVar.f516h - iK4, iK2);
        }
        Logger logger = f538d;
        Level level = Level.FINEST;
        if (logger.isLoggable(level)) {
            J0.c.h("PackedFields bits", bO);
        }
        boolean z3 = ((bO >> 7) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("LocalColorTableFlag: " + z3);
        }
        boolean z4 = ((bO >> 6) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("Interlace Flag: " + z4);
        }
        boolean z5 = ((bO >> 5) & 1) > 0;
        if (logger.isLoggable(level)) {
            logger.finest("Sort Flag: " + z5);
        }
        byte b2 = (byte) (bO & 7);
        if (logger.isLoggable(level)) {
            logger.finest("SizeofLocalColorTable: " + ((int) b2));
        }
        byte[] bArrR = z3 ? r(inputStream, b2) : null;
        if (z2) {
            int i3 = inputStream.read();
            if (logger.isLoggable(level)) {
                logger.finest("LZWMinimumCodeSize: " + i3);
            }
            u(inputStream, -1);
            bArrE = null;
        } else {
            bArrE = new L0.b(inputStream.read(), ByteOrder.LITTLE_ENDIAN).e(new ByteArrayInputStream(u(inputStream, -1).a()), iK3 * iK4);
        }
        return new l(i2, iK, iK2, iK3, iK4, bO, z3, z4, z5, b2, bArrR, bArrE);
    }

    private byte[] z(InputStream inputStream) {
        return J0.c.q("block", inputStream, J0.c.o("block_size", inputStream, "GIF: corrupt block") & 255, "GIF: corrupt block");
    }

    @Override // I0.d
    protected String[] g() {
        return f540f;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.GIF};
    }

    @Override // I0.d
    public /* bridge */ /* synthetic */ J0.f j(K0.a aVar, I0.k kVar) {
        android.support.v4.media.session.b.a(kVar);
        return p(aVar, null);
    }

    public J0.f p(K0.a aVar, j jVar) throws I0.e {
        e eVarS = s(aVar, false);
        d dVar = eVarS.f524a;
        if (dVar == null) {
            throw new I0.e("GIF: Couldn't read Header");
        }
        List<f> listO = o(eVarS);
        ArrayList arrayList = new ArrayList(listO.size());
        for (f fVar : listO) {
            a aVarM = m(fVar.f528b.f544c);
            int i2 = fVar.f528b.f546e;
            l lVar = fVar.f527a;
            arrayList.add(new h(i2, lVar.f548b, lVar.f549c, aVarM));
        }
        return new g(dVar.f515g, dVar.f516h, arrayList);
    }
}
