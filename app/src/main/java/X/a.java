package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: X.a$a, reason: collision with other inner class name */
    public static final class C0013a {

        /* renamed from: a, reason: collision with root package name */
        private final List f1011a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f1012b;

        /* synthetic */ C0013a(Object obj, c cVar) {
            b.a(obj);
            this.f1012b = obj;
            this.f1011a = new ArrayList();
        }

        public C0013a a(String str, Object obj) {
            b.a(str);
            this.f1011a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f1012b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f1011a.size();
            for (int i2 = 0; i2 < size; i2++) {
                sb.append((String) this.f1011a.get(i2));
                if (i2 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static C0013a c(Object obj) {
        return new C0013a(obj, null);
    }
}
