package androidx.lifecycle;

import androidx.lifecycle.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0163a {

    /* renamed from: c, reason: collision with root package name */
    static C0163a f3234c = new C0163a();

    /* renamed from: a, reason: collision with root package name */
    private final Map f3235a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f3236b = new HashMap();

    /* renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    static class C0036a {

        /* renamed from: a, reason: collision with root package name */
        final Map f3237a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f3238b;

        C0036a(Map map) {
            this.f3238b = map;
            for (Map.Entry entry : map.entrySet()) {
                f.a aVar = (f.a) entry.getValue();
                List arrayList = (List) this.f3237a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f3237a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        private static void b(List list, k kVar, f.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(kVar, aVar, obj);
                }
            }
        }

        void a(k kVar, f.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            b((List) this.f3237a.get(aVar), kVar, aVar, obj);
            b((List) this.f3237a.get(f.a.ON_ANY), kVar, aVar, obj);
        }
    }

    /* renamed from: androidx.lifecycle.a$b */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f3239a;

        /* renamed from: b, reason: collision with root package name */
        final Method f3240b;

        b(int i2, Method method) throws SecurityException {
            this.f3239a = i2;
            this.f3240b = method;
            method.setAccessible(true);
        }

        void a(k kVar, f.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i2 = this.f3239a;
                if (i2 == 0) {
                    this.f3240b.invoke(obj, null);
                } else if (i2 == 1) {
                    this.f3240b.invoke(obj, kVar);
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    this.f3240b.invoke(obj, kVar, aVar);
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to call observer method", e3.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3239a == bVar.f3239a && this.f3240b.getName().equals(bVar.f3240b.getName());
        }

        public int hashCode() {
            return (this.f3239a * 31) + this.f3240b.getName().hashCode();
        }
    }

    C0163a() {
    }

    private C0036a a(Class cls, Method[] methodArr) {
        int i2;
        C0036a c0036aC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0036aC = c(superclass)) != null) {
            map.putAll(c0036aC.f3238b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f3238b.entrySet()) {
                e(map, (b) entry.getKey(), (f.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            q qVar = (q) method.getAnnotation(q.class);
            if (qVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else {
                    if (!k.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i2 = 1;
                }
                f.a aVarValue = qVar.value();
                if (parameterTypes.length > 1) {
                    if (!f.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != f.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i2 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i2, method), aVarValue, cls);
                z2 = true;
            }
        }
        C0036a c0036a = new C0036a(map);
        this.f3235a.put(cls, c0036a);
        this.f3236b.put(cls, Boolean.valueOf(z2));
        return c0036a;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e2) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
        }
    }

    private void e(Map map, b bVar, f.a aVar, Class cls) {
        f.a aVar2 = (f.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f3240b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    C0036a c(Class cls) {
        C0036a c0036a = (C0036a) this.f3235a.get(cls);
        return c0036a != null ? c0036a : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f3236b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((q) method.getAnnotation(q.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f3236b.put(cls, Boolean.FALSE);
        return false;
    }
}
