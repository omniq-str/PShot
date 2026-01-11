package y;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f7474a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7475b;

    /* renamed from: c, reason: collision with root package name */
    private final String f7476c;

    /* renamed from: d, reason: collision with root package name */
    private final List f7477d;

    /* renamed from: e, reason: collision with root package name */
    private final int f7478e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f7479f;

    public e(String str, String str2, String str3, List list) {
        this.f7474a = (String) A.e.f(str);
        this.f7475b = (String) A.e.f(str2);
        this.f7476c = (String) A.e.f(str3);
        this.f7477d = (List) A.e.f(list);
        this.f7479f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f7477d;
    }

    public int c() {
        return this.f7478e;
    }

    String d() {
        return this.f7479f;
    }

    public String e() {
        return this.f7474a;
    }

    public String f() {
        return this.f7475b;
    }

    public String g() {
        return this.f7476c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f7474a + ", mProviderPackage: " + this.f7475b + ", mQuery: " + this.f7476c + ", mCertificates:");
        for (int i2 = 0; i2 < this.f7477d.size(); i2++) {
            sb.append(" [");
            List list = (List) this.f7477d.get(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f7478e);
        return sb.toString();
    }
}
