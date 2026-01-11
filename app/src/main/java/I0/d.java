package I0;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class d extends J0.b {

    /* renamed from: c, reason: collision with root package name */
    private static final Logger f292c = Logger.getLogger(d.class.getName());

    public static List i() {
        return Arrays.asList(new M0.a(), new N0.a(), new O0.i(), new P0.a(), new Q0.a(), new R0.c(), new U0.a(), new V0.e(), new X0.a(), new Y0.a(), new Z0.b(), new a1.j(), new e1.a(), new f1.a(), new g1.a());
    }

    public final boolean e(String str) {
        String[] strArrG = g();
        if (strArrG == null) {
            return true;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase(Locale.ENGLISH);
            for (String str2 : strArrG) {
                if (str2.equals(lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean f(b bVar) {
        for (b bVar2 : h()) {
            if (bVar2.equals(bVar)) {
                return true;
            }
        }
        return false;
    }

    protected abstract String[] g();

    protected abstract b[] h();

    public abstract J0.f j(K0.a aVar, k kVar);

    public final J0.f k(byte[] bArr, k kVar) {
        return j(new K0.b(bArr), kVar);
    }
}
