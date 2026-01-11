package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f3263a = new m();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f3264b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f3265c = new HashMap();

    private m() {
    }

    private final InterfaceC0166d a(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            B0.i.d(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            android.support.v4.media.session.b.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    private final Constructor b(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Package r3 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r3 != null ? r3.getName() : "";
            B0.i.d(name, "fullPackage");
            if (name.length() != 0) {
                B0.i.d(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                B0.i.d(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            B0.i.d(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            B0.i.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static final String c(String str) {
        B0.i.e(str, "className");
        return G0.c.c(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Map map = f3264b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && j.class.isAssignableFrom(cls);
    }

    public static final i f(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        B0.i.e(obj, "object");
        boolean z2 = obj instanceof i;
        boolean z3 = obj instanceof InterfaceC0164b;
        if (z2 && z3) {
            return new DefaultLifecycleObserverAdapter((InterfaceC0164b) obj, (i) obj);
        }
        if (z3) {
            return new DefaultLifecycleObserverAdapter((InterfaceC0164b) obj, null);
        }
        if (z2) {
            return (i) obj;
        }
        Class<?> cls = obj.getClass();
        m mVar = f3263a;
        if (mVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        Object obj2 = f3265c.get(cls);
        B0.i.b(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            mVar.a((Constructor) list.get(0), obj);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        InterfaceC0166d[] interfaceC0166dArr = new InterfaceC0166d[size];
        for (int i2 = 0; i2 < size; i2++) {
            f3263a.a((Constructor) list.get(i2), obj);
            interfaceC0166dArr[i2] = null;
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC0166dArr);
    }

    private final int g(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f3265c.put(cls, u0.k.a(constructorB));
            return 2;
        }
        if (C0163a.f3234c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            B0.i.d(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f3265c.get(superclass);
            B0.i.b(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        B0.i.d(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                B0.i.d(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f3265c.get(cls2);
                B0.i.b(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f3265c.put(cls, arrayList);
        return 2;
    }
}
