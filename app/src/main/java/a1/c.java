package a1;

import b1.s;
import d1.AbstractC0194a;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: d, reason: collision with root package name */
    public final int f1056d;

    /* renamed from: e, reason: collision with root package name */
    public final List f1057e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1058f;

    /* renamed from: g, reason: collision with root package name */
    private h f1059g;

    /* renamed from: h, reason: collision with root package name */
    private a1.a f1060h;

    /* renamed from: i, reason: collision with root package name */
    private final ByteOrder f1061i;

    public static final class a extends e {
        public a(long j2, int i2) {
            super(j2, i2);
        }
    }

    public c(int i2, List list, long j2, long j3, ByteOrder byteOrder) {
        super(j2, (list.size() * 12) + 6);
        this.f1056d = i2;
        this.f1057e = Collections.unmodifiableList(list);
        this.f1058f = j3;
        this.f1061i = byteOrder;
    }

    public static String d(int i2) {
        switch (i2) {
            case -4:
                return "Interoperability";
            case -3:
                return "Gps";
            case -2:
                return "Exif";
            case -1:
                return "Unknown";
            case 0:
                return "Root";
            case 1:
                return "Sub";
            case 2:
                return "Thumbnail";
            default:
                return "Bad Type";
        }
    }

    private List k(f fVar, f fVar2) throws I0.e {
        int[] iArrH = fVar.h();
        int[] iArrH2 = fVar2.h();
        if (iArrH.length == iArrH2.length) {
            ArrayList arrayList = new ArrayList(iArrH.length);
            for (int i2 = 0; i2 < iArrH.length; i2++) {
                arrayList.add(new a(iArrH[i2], iArrH2[i2]));
            }
            return arrayList;
        }
        throw new I0.e("offsets.length(" + iArrH.length + ") != byteCounts.length(" + iArrH2.length + ")");
    }

    public String c() {
        return d(this.f1056d);
    }

    public f e(AbstractC0194a abstractC0194a) {
        return f(abstractC0194a, false);
    }

    public f f(AbstractC0194a abstractC0194a, boolean z2) throws I0.e {
        List<f> list = this.f1057e;
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            if (fVar.j() == abstractC0194a.f4718b) {
                return fVar;
            }
        }
        if (!z2) {
            return null;
        }
        throw new I0.e("Missing expected field: " + abstractC0194a.a());
    }

    public List g() {
        return new ArrayList(this.f1057e);
    }

    public int h(d1.o oVar) throws I0.e {
        f fVarE = e(oVar);
        if (fVarE == null) {
            throw new I0.e("Required field \"" + oVar.f4717a + "\" is missing");
        }
        if (!oVar.f4719c.contains(fVarE.g())) {
            throw new I0.e("Required field \"" + oVar.f4717a + "\" has incorrect type " + fVarE.g().b());
        }
        if (fVarE.d() == 1) {
            return oVar.c(fVarE.b(), fVarE.a());
        }
        throw new I0.e("Field \"" + oVar.f4717a + "\" has wrong count " + fVarE.d());
    }

    public a1.a i() {
        return this.f1060h;
    }

    public a j() throws I0.e {
        f fVarE = e(s.f3960j0);
        f fVarE2 = e(s.f3962k0);
        if (fVarE == null || fVarE2 == null) {
            throw new I0.e("Couldn't find image data.");
        }
        return new a(fVarE.h()[0], fVarE2.h()[0]);
    }

    public h l() {
        return this.f1059g;
    }

    public List m() throws I0.e {
        f fVarE = e(s.f3937W);
        f fVarE2 = e(s.f3938X);
        f fVarE3 = e(s.f3971p);
        f fVarE4 = e(s.f3979t);
        if (fVarE != null && fVarE2 != null) {
            return k(fVarE, fVarE2);
        }
        if (fVarE3 == null || fVarE4 == null) {
            throw new I0.e("Couldn't find image data.");
        }
        return k(fVarE3, fVarE4);
    }

    public boolean n() {
        return e(s.f3960j0) != null;
    }

    public boolean o() {
        return (e(s.f3937W) == null && e(s.f3971p) == null) ? false : true;
    }

    public boolean p() throws I0.e {
        f fVarE = e(s.f3937W);
        f fVarE2 = e(s.f3938X);
        f fVarE3 = e(s.f3971p);
        f fVarE4 = e(s.f3979t);
        if (fVarE != null && fVarE2 != null) {
            return false;
        }
        if (fVarE3 == null || fVarE4 == null) {
            throw new I0.e("Couldn't find image data.");
        }
        return true;
    }

    public void q(a1.a aVar) {
        this.f1060h = aVar;
    }

    public void r(h hVar) {
        this.f1059g = hVar;
    }
}
