package R0;

import R0.f;
import T0.g;
import T0.h;
import T0.i;
import T0.j;
import T0.k;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class c extends I0.d {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f618d = Logger.getLogger(c.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final String f619e;

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f620f;

    class a implements f.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int[] f621a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f622b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int[] f623c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f624d;

        a(int[] iArr, List list, int[] iArr2, boolean z2) {
            this.f621a = iArr;
            this.f622b = list;
            this.f623c = iArr2;
            this.f624d = z2;
        }

        @Override // R0.f.a
        public boolean a() {
            return false;
        }

        @Override // R0.f.a
        public boolean b(int i2, byte[] bArr, int i3, byte[] bArr2, byte[] bArr3) {
            if (i2 == 65497) {
                return false;
            }
            if (!c.this.s(i2, this.f621a)) {
                return true;
            }
            switch (i2) {
                case 65504:
                    this.f622b.add(new h(i2, bArr3));
                    break;
                case 65506:
                    this.f622b.add(new T0.c(i2, bArr3));
                    break;
                case 65517:
                    this.f622b.add(new T0.a(i2, bArr3));
                    break;
                case 65518:
                    this.f622b.add(new T0.b(i2, bArr3));
                    break;
                default:
                    if (Arrays.binarySearch(this.f623c, i2) < 0) {
                        if (i2 != 65499) {
                            if (i2 >= 65505 && i2 <= 65519) {
                                this.f622b.add(new k(i2, bArr3));
                                break;
                            } else if (i2 == 65534) {
                                this.f622b.add(new T0.e(i2, bArr3));
                                break;
                            }
                        } else {
                            this.f622b.add(new T0.f(i2, bArr3));
                            break;
                        }
                    } else {
                        this.f622b.add(new j(i2, bArr3));
                        break;
                    }
                    break;
            }
            return !this.f624d;
        }

        @Override // R0.f.a
        public void c(int i2, byte[] bArr, byte[] bArr2) {
        }
    }

    static {
        I0.c cVar = I0.c.JPEG;
        f619e = cVar.a();
        f620f = cVar.d();
    }

    public c() {
        d(ByteOrder.BIG_ENDIAN);
    }

    private List m(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g gVar = (g) ((i) it.next());
            if (r(gVar)) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    public static boolean r(g gVar) {
        return J0.c.w(gVar.g(), R0.a.f607c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(int i2, int[] iArr) {
        if (iArr == null) {
            return true;
        }
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    @Override // I0.d
    protected String[] g() {
        return f620f;
    }

    @Override // I0.d
    protected I0.b[] h() {
        return new I0.b[]{I0.c.JPEG};
    }

    public a1.i n(K0.a aVar, a1.k kVar) throws IOException, I0.e {
        byte[] bArrO = o(aVar);
        if (bArrO == null) {
            return null;
        }
        if (kVar == null) {
            kVar = new a1.k();
        }
        kVar.c(true);
        return (a1.i) new a1.j().k(bArrO, kVar);
    }

    public byte[] o(K0.a aVar) throws IOException, I0.e {
        List listT = t(aVar, new int[]{65505}, false);
        if (listT == null || listT.isEmpty()) {
            return null;
        }
        List listM = m(listT);
        Logger logger = f618d;
        if (logger.isLoggable(Level.FINEST)) {
            logger.finest("exif_segments.size: " + listM.size());
        }
        if (listM.isEmpty()) {
            return null;
        }
        if (listM.size() <= 1) {
            return J0.c.r("trimmed exif bytes", ((g) listM.get(0)).g(), 6);
        }
        throw new I0.e("Imaging currently can't parse EXIF metadata split across multiple APP1 segments.  Please send this image to the Imaging project.");
    }

    @Override // I0.d
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public J0.f j(K0.a aVar, d dVar) throws IOException, I0.e {
        if (dVar == null) {
            dVar = new d();
        }
        a1.i iVarN = n(aVar, new a1.k());
        e eVarQ = q(aVar, dVar);
        if (iVarN == null && eVarQ == null) {
            return null;
        }
        return new b(eVarQ, iVarN);
    }

    public e q(K0.a aVar, d dVar) throws IOException, I0.e {
        List listT = t(aVar, new int[]{65517}, false);
        if (listT == null || listT.isEmpty()) {
            return null;
        }
        Iterator it = listT.iterator();
        S0.h hVar = null;
        while (it.hasNext()) {
            S0.h hVarJ = ((T0.a) ((i) it.next())).j(dVar);
            if (hVarJ != null) {
                if (hVar != null) {
                    throw new I0.e("Jpeg contains more than one Photoshop App13 segment.");
                }
                hVar = hVarJ;
            }
        }
        if (hVar == null) {
            return null;
        }
        return new e(hVar);
    }

    public List t(K0.a aVar, int[] iArr, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        new f().e(aVar, new a(iArr, arrayList, new int[]{65472, 65473, 65474, 65475, 65477, 65478, 65479, 65481, 65482, 65483, 65485, 65486, 65487}, z2));
        return arrayList;
    }
}
