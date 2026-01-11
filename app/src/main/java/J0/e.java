package J0;

import J0.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e implements f {

    /* renamed from: b, reason: collision with root package name */
    private static final String f413b = System.getProperty("line.separator");

    /* renamed from: a, reason: collision with root package name */
    private final List f414a = new ArrayList();

    public static class a implements f.a {

        /* renamed from: a, reason: collision with root package name */
        private final String f415a;

        /* renamed from: b, reason: collision with root package name */
        private final String f416b;

        public a(String str, String str2) {
            this.f415a = str;
            this.f416b = str2;
        }

        @Override // J0.f.a
        public String a(String str) {
            String str2 = this.f415a + ": " + this.f416b;
            if (str == null) {
                return str2;
            }
            return str + str2;
        }

        public String toString() {
            return a(null);
        }
    }

    public String a(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < this.f414a.size(); i2++) {
            if (i2 > 0) {
                sb.append(f413b);
            }
            sb.append(((f.a) this.f414a.get(i2)).a(str + "\t"));
        }
        return sb.toString();
    }

    public void b(f.a aVar) {
        this.f414a.add(aVar);
    }

    public void c(String str, String str2) {
        b(new a(str, str2));
    }

    public List d() {
        return new ArrayList(this.f414a);
    }

    public String toString() {
        return a(null);
    }
}
