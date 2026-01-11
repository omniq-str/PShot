package g0;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* renamed from: g0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0224l {

    /* renamed from: g0.l$b */
    private static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4864a;

        /* renamed from: g0.l$b$a */
        class a extends b {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Method f4865b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.f4865b = method;
            }

            @Override // g0.AbstractC0224l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f4865b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e2) {
                    throw new RuntimeException("Failed invoking canAccess", e2);
                }
            }
        }

        /* renamed from: g0.l$b$b, reason: collision with other inner class name */
        class C0050b extends b {
            C0050b() {
                super();
            }

            @Override // g0.AbstractC0224l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (AbstractC0217e.d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C0050b();
            }
            f4864a = aVar;
        }

        private b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.f4864a.a(accessibleObject, obj);
    }

    public static e0.n b(List list, Class cls) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return e0.n.ALLOW;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }
}
