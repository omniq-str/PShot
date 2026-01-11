package j0;

import e0.g;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: j0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0252a {

    /* renamed from: a, reason: collision with root package name */
    private static final b f5070a;

    /* renamed from: j0.a$b */
    private static abstract class b {
        private b() {
        }

        public abstract Method a(Class cls, Field field);

        abstract Constructor b(Class cls);

        abstract String[] c(Class cls);

        abstract boolean d(Class cls);
    }

    /* renamed from: j0.a$c */
    private static class c extends b {
        private c() {
            super();
        }

        @Override // j0.AbstractC0252a.b
        public Method a(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // j0.AbstractC0252a.b
        Constructor b(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // j0.AbstractC0252a.b
        String[] c(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // j0.AbstractC0252a.b
        boolean d(Class cls) {
            return false;
        }
    }

    /* renamed from: j0.a$d */
    private static class d extends b {

        /* renamed from: a, reason: collision with root package name */
        private final Method f5071a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f5072b;

        /* renamed from: c, reason: collision with root package name */
        private final Method f5073c;

        /* renamed from: d, reason: collision with root package name */
        private final Method f5074d;

        @Override // j0.AbstractC0252a.b
        public Method a(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e2) {
                throw AbstractC0252a.d(e2);
            }
        }

        @Override // j0.AbstractC0252a.b
        public Constructor b(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f5072b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i2 = 0; i2 < objArr.length; i2++) {
                    clsArr[i2] = (Class) this.f5074d.invoke(objArr[i2], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e2) {
                throw AbstractC0252a.d(e2);
            }
        }

        @Override // j0.AbstractC0252a.b
        String[] c(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f5072b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i2 = 0; i2 < objArr.length; i2++) {
                    strArr[i2] = (String) this.f5073c.invoke(objArr[i2], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e2) {
                throw AbstractC0252a.d(e2);
            }
        }

        @Override // j0.AbstractC0252a.b
        boolean d(Class cls) {
            try {
                return ((Boolean) this.f5071a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e2) {
                throw AbstractC0252a.d(e2);
            }
        }

        private d() throws NoSuchMethodException, SecurityException {
            super();
            this.f5071a = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f5072b = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f5073c = componentType.getMethod("getName", null);
            this.f5074d = componentType.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (NoSuchMethodException unused) {
            cVar = new c();
        }
        f5070a = cVar;
    }

    private static void b(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i2].getSimpleName());
        }
        sb.append(')');
    }

    public static String c(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        b(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RuntimeException d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    public static RuntimeException e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static String f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    public static String g(AccessibleObject accessibleObject, boolean z2) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            b(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z2 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static Method h(Class cls, Field field) {
        return f5070a.a(cls, field);
    }

    public static Constructor i(Class cls) {
        return f5070a.b(cls);
    }

    public static String[] j(Class cls) {
        return f5070a.c(cls);
    }

    public static boolean k(Class cls) {
        return f5070a.d(cls);
    }

    public static void l(AccessibleObject accessibleObject) throws SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e2) {
            throw new g("Failed making " + g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e2);
        }
    }

    public static String m(Constructor constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e2) {
            return "Failed making constructor '" + c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e2.getMessage();
        }
    }
}
