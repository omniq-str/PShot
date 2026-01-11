package R0;

import a1.i;

/* loaded from: classes.dex */
public class b implements J0.f {

    /* renamed from: c, reason: collision with root package name */
    private static final String f615c = System.getProperty("line.separator");

    /* renamed from: a, reason: collision with root package name */
    private final e f616a;

    /* renamed from: b, reason: collision with root package name */
    private final i f617b;

    public b(e eVar, i iVar) {
        this.f616a = eVar;
        this.f617b = iVar;
    }

    public String a(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (this.f617b == null) {
            sb.append("No Exif metadata.");
        } else {
            sb.append("Exif metadata:");
            sb.append(f615c);
            sb.append(this.f617b.a("\t"));
        }
        String str2 = f615c;
        sb.append(str2);
        sb.append(str);
        if (this.f616a == null) {
            sb.append("No Photoshop (IPTC) metadata.");
        } else {
            sb.append("Photoshop (IPTC) metadata:");
            sb.append(str2);
            sb.append(this.f616a.a("\t"));
        }
        return sb.toString();
    }

    public String toString() {
        return a(null);
    }
}
