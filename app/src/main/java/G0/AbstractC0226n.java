package g0;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: g0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0226n {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0226n f4870a = c();

    /* renamed from: g0.n$a */
    class a extends AbstractC0226n {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f4871b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f4872c;

        a(Method method, Object obj) {
            this.f4871b = method;
            this.f4872c = obj;
        }

        @Override // g0.AbstractC0226n
        public Object d(Class cls) {
            AbstractC0226n.b(cls);
            return this.f4871b.invoke(this.f4872c, cls);
        }
    }

    /* renamed from: g0.n$b */
    class b extends AbstractC0226n {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f4873b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4874c;

        b(Method method, int i2) {
            this.f4873b = method;
            this.f4874c = i2;
        }

        @Override // g0.AbstractC0226n
        public Object d(Class cls) {
            AbstractC0226n.b(cls);
            return this.f4873b.invoke(null, cls, Integer.valueOf(this.f4874c));
        }
    }

    /* renamed from: g0.n$c */
    class c extends AbstractC0226n {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f4875b;

        c(Method method) {
            this.f4875b = method;
        }

        @Override // g0.AbstractC0226n
        public Object d(Class cls) {
            AbstractC0226n.b(cls);
            return this.f4875b.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: g0.n$d */
    class d extends AbstractC0226n {
        d() {
        }

        @Override // g0.AbstractC0226n
        public Object d(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class cls) {
        String strA = C0215c.a(cls);
        if (strA == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strA);
    }

    private static AbstractC0226n c() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                }
            } catch (Exception unused2) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        } catch (Exception unused3) {
            return new d();
        }
    }

    public abstract Object d(Class cls);
}
