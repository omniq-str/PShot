package y0;

import C0.c;
import x0.AbstractC0673a;

/* renamed from: y0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0677a extends AbstractC0673a {

    /* renamed from: y0.a$a, reason: collision with other inner class name */
    private static final class C0070a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0070a f7513a = new C0070a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f7514b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f7514b = num;
        }

        private C0070a() {
        }
    }

    private final boolean b(int i2) {
        Integer num = C0070a.f7514b;
        return num == null || num.intValue() >= i2;
    }

    @Override // w0.AbstractC0667a
    public c a() {
        return b(34) ? new D0.a() : super.a();
    }
}
