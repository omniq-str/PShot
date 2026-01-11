package h0;

import e0.C0204d;
import e0.InterfaceC0203c;
import e0.n;
import e0.q;
import e0.r;
import f0.InterfaceC0209b;
import f0.InterfaceC0210c;
import g0.AbstractC0214b;
import g0.AbstractC0223k;
import g0.AbstractC0224l;
import g0.C0215c;
import g0.C0216d;
import g0.InterfaceC0221i;
import j0.AbstractC0252a;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public final class j implements r {

    /* renamed from: a, reason: collision with root package name */
    private final C0215c f4944a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0203c f4945b;

    /* renamed from: c, reason: collision with root package name */
    private final C0216d f4946c;

    /* renamed from: d, reason: collision with root package name */
    private final h0.e f4947d;

    /* renamed from: e, reason: collision with root package name */
    private final List f4948e;

    class a extends c {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f4949f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Method f4950g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f4951h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ q f4952i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ C0204d f4953j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ C0261a f4954k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4955l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f4956m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Field field, boolean z2, boolean z3, boolean z4, Method method, boolean z5, q qVar, C0204d c0204d, C0261a c0261a, boolean z6, boolean z7) {
            super(str, field, z2, z3);
            this.f4949f = z4;
            this.f4950g = method;
            this.f4951h = z5;
            this.f4952i = qVar;
            this.f4953j = c0204d;
            this.f4954k = c0261a;
            this.f4955l = z6;
            this.f4956m = z7;
        }

        @Override // h0.j.c
        void a(C0263a c0263a, int i2, Object[] objArr) {
            Object objB = this.f4952i.b(c0263a);
            if (objB != null || !this.f4955l) {
                objArr[i2] = objB;
                return;
            }
            throw new e0.j("null is not allowed as value for record component '" + this.f4961c + "' of primitive type; at path " + c0263a.i());
        }

        @Override // h0.j.c
        void b(C0263a c0263a, Object obj) throws IllegalAccessException, IllegalArgumentException {
            Object objB = this.f4952i.b(c0263a);
            if (objB == null && this.f4955l) {
                return;
            }
            if (this.f4949f) {
                j.c(obj, this.f4960b);
            } else if (this.f4956m) {
                throw new e0.g("Cannot set value of 'static final' " + AbstractC0252a.g(this.f4960b, false));
            }
            this.f4960b.set(obj, objB);
        }

        @Override // h0.j.c
        void c(m0.c cVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f4962d) {
                if (this.f4949f) {
                    Method method = this.f4950g;
                    if (method == null) {
                        j.c(obj, this.f4960b);
                    } else {
                        j.c(obj, method);
                    }
                }
                Method method2 = this.f4950g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e2) {
                        throw new e0.g("Accessor " + AbstractC0252a.g(this.f4950g, false) + " threw exception", e2.getCause());
                    }
                } else {
                    objInvoke = this.f4960b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                cVar.l(this.f4959a);
                (this.f4951h ? this.f4952i : new l(this.f4953j, this.f4952i, this.f4954k.d())).d(cVar, objInvoke);
            }
        }
    }

    public static abstract class b extends q {

        /* renamed from: a, reason: collision with root package name */
        final Map f4958a;

        b(Map map) {
            this.f4958a = map;
        }

        @Override // e0.q
        public Object b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            Object objE = e();
            try {
                c0263a.b();
                while (c0263a.l()) {
                    c cVar = (c) this.f4958a.get(c0263a.t());
                    if (cVar == null || !cVar.f4963e) {
                        c0263a.J();
                    } else {
                        g(objE, c0263a, cVar);
                    }
                }
                c0263a.g();
                return f(objE);
            } catch (IllegalAccessException e2) {
                throw AbstractC0252a.e(e2);
            } catch (IllegalStateException e3) {
                throw new e0.l(e3);
            }
        }

        @Override // e0.q
        public void d(m0.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.n();
                return;
            }
            cVar.d();
            try {
                Iterator it = this.f4958a.values().iterator();
                while (it.hasNext()) {
                    ((c) it.next()).c(cVar, obj);
                }
                cVar.g();
            } catch (IllegalAccessException e2) {
                throw AbstractC0252a.e(e2);
            }
        }

        abstract Object e();

        abstract Object f(Object obj);

        abstract void g(Object obj, C0263a c0263a, c cVar);
    }

    static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final String f4959a;

        /* renamed from: b, reason: collision with root package name */
        final Field f4960b;

        /* renamed from: c, reason: collision with root package name */
        final String f4961c;

        /* renamed from: d, reason: collision with root package name */
        final boolean f4962d;

        /* renamed from: e, reason: collision with root package name */
        final boolean f4963e;

        protected c(String str, Field field, boolean z2, boolean z3) {
            this.f4959a = str;
            this.f4960b = field;
            this.f4961c = field.getName();
            this.f4962d = z2;
            this.f4963e = z3;
        }

        abstract void a(C0263a c0263a, int i2, Object[] objArr);

        abstract void b(C0263a c0263a, Object obj);

        abstract void c(m0.c cVar, Object obj);
    }

    private static final class d extends b {

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC0221i f4964b;

        d(InterfaceC0221i interfaceC0221i, Map map) {
            super(map);
            this.f4964b = interfaceC0221i;
        }

        @Override // h0.j.b
        Object e() {
            return this.f4964b.a();
        }

        @Override // h0.j.b
        Object f(Object obj) {
            return obj;
        }

        @Override // h0.j.b
        void g(Object obj, C0263a c0263a, c cVar) {
            cVar.b(c0263a, obj);
        }
    }

    private static final class e extends b {

        /* renamed from: e, reason: collision with root package name */
        static final Map f4965e = j();

        /* renamed from: b, reason: collision with root package name */
        private final Constructor f4966b;

        /* renamed from: c, reason: collision with root package name */
        private final Object[] f4967c;

        /* renamed from: d, reason: collision with root package name */
        private final Map f4968d;

        e(Class cls, Map map, boolean z2) throws SecurityException {
            super(map);
            this.f4968d = new HashMap();
            Constructor constructorI = AbstractC0252a.i(cls);
            this.f4966b = constructorI;
            if (z2) {
                j.c(null, constructorI);
            } else {
                AbstractC0252a.l(constructorI);
            }
            String[] strArrJ = AbstractC0252a.j(cls);
            for (int i2 = 0; i2 < strArrJ.length; i2++) {
                this.f4968d.put(strArrJ[i2], Integer.valueOf(i2));
            }
            Class<?>[] parameterTypes = this.f4966b.getParameterTypes();
            this.f4967c = new Object[parameterTypes.length];
            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                this.f4967c[i3] = f4965e.get(parameterTypes[i3]);
            }
        }

        private static Map j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // h0.j.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.f4967c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // h0.j.b
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object f(Object[] objArr) {
            try {
                return this.f4966b.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                throw AbstractC0252a.e(e2);
            } catch (IllegalArgumentException | InstantiationException e3) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC0252a.c(this.f4966b) + "' with args " + Arrays.toString(objArr), e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC0252a.c(this.f4966b) + "' with args " + Arrays.toString(objArr), e4.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // h0.j.b
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, C0263a c0263a, c cVar) {
            Integer num = (Integer) this.f4968d.get(cVar.f4961c);
            if (num != null) {
                cVar.a(c0263a, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC0252a.c(this.f4966b) + "' for field with name '" + cVar.f4961c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public j(C0215c c0215c, InterfaceC0203c interfaceC0203c, C0216d c0216d, h0.e eVar, List list) {
        this.f4944a = c0215c;
        this.f4945b = interfaceC0203c;
        this.f4946c = c0216d;
        this.f4947d = eVar;
        this.f4948e = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (AbstractC0224l.a(accessibleObject, obj)) {
            return;
        }
        throw new e0.g(AbstractC0252a.g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private c d(C0204d c0204d, Field field, Method method, String str, C0261a c0261a, boolean z2, boolean z3, boolean z4) {
        boolean zA = AbstractC0223k.a(c0261a.c());
        int modifiers = field.getModifiers();
        boolean z5 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        InterfaceC0209b interfaceC0209b = (InterfaceC0209b) field.getAnnotation(InterfaceC0209b.class);
        q qVarB = interfaceC0209b != null ? this.f4947d.b(this.f4944a, c0204d, c0261a, interfaceC0209b) : null;
        boolean z6 = qVarB != null;
        if (qVarB == null) {
            qVarB = c0204d.l(c0261a);
        }
        return new a(str, field, z2, z3, z4, method, z6, qVarB, c0204d, c0261a, zA, z5);
    }

    private Map e(C0204d c0204d, C0261a c0261a, Class cls, boolean z2, boolean z3) throws SecurityException {
        boolean z4;
        Method method;
        int i2;
        int i3;
        boolean z5;
        j jVar = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        C0261a c0261aB = c0261a;
        boolean z6 = z2;
        Class clsC = cls;
        while (clsC != Object.class) {
            Field[] declaredFields = clsC.getDeclaredFields();
            boolean z7 = true;
            boolean z8 = false;
            if (clsC != cls && declaredFields.length > 0) {
                n nVarB = AbstractC0224l.b(jVar.f4948e, clsC);
                if (nVarB == n.BLOCK_ALL) {
                    throw new e0.g("ReflectionAccessFilter does not permit using reflection for " + clsC + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z6 = nVarB == n.BLOCK_INACCESSIBLE;
            }
            boolean z9 = z6;
            int length = declaredFields.length;
            int i4 = 0;
            while (i4 < length) {
                Field field = declaredFields[i4];
                boolean zG = jVar.g(field, z7);
                boolean zG2 = jVar.g(field, z8);
                if (zG || zG2) {
                    c cVar = null;
                    if (!z3) {
                        z4 = zG2;
                        method = null;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        method = null;
                        z4 = z8;
                    } else {
                        Method methodH = AbstractC0252a.h(clsC, field);
                        if (!z9) {
                            AbstractC0252a.l(methodH);
                        }
                        if (methodH.getAnnotation(InterfaceC0210c.class) != null && field.getAnnotation(InterfaceC0210c.class) == null) {
                            throw new e0.g("@SerializedName on " + AbstractC0252a.g(methodH, z8) + " is not supported");
                        }
                        z4 = zG2;
                        method = methodH;
                    }
                    if (!z9 && method == null) {
                        AbstractC0252a.l(field);
                    }
                    Type typeO = AbstractC0214b.o(c0261aB.d(), clsC, field.getGenericType());
                    List listF = jVar.f(field);
                    int size = listF.size();
                    int i5 = z8;
                    while (i5 < size) {
                        String str = (String) listF.get(i5);
                        boolean z10 = i5 != 0 ? z8 : zG;
                        int i6 = i5;
                        c cVar2 = cVar;
                        int i7 = size;
                        List list = listF;
                        Field field2 = field;
                        int i8 = i4;
                        int i9 = length;
                        boolean z11 = z8;
                        cVar = cVar2 == null ? (c) linkedHashMap.put(str, d(c0204d, field, method, str, C0261a.b(typeO), z10, z4, z9)) : cVar2;
                        i5 = i6 + 1;
                        zG = z10;
                        i4 = i8;
                        size = i7;
                        listF = list;
                        field = field2;
                        length = i9;
                        z8 = z11;
                    }
                    c cVar3 = cVar;
                    Field field3 = field;
                    i2 = i4;
                    i3 = length;
                    z5 = z8;
                    if (cVar3 != null) {
                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + cVar3.f4959a + "'; conflict is caused by fields " + AbstractC0252a.f(cVar3.f4960b) + " and " + AbstractC0252a.f(field3));
                    }
                } else {
                    i2 = i4;
                    i3 = length;
                    z5 = z8;
                }
                i4 = i2 + 1;
                z7 = true;
                jVar = this;
                length = i3;
                z8 = z5;
            }
            c0261aB = C0261a.b(AbstractC0214b.o(c0261aB.d(), clsC, clsC.getGenericSuperclass()));
            clsC = c0261aB.c();
            jVar = this;
            z6 = z9;
        }
        return linkedHashMap;
    }

    private List f(Field field) {
        InterfaceC0210c interfaceC0210c = (InterfaceC0210c) field.getAnnotation(InterfaceC0210c.class);
        if (interfaceC0210c == null) {
            return Collections.singletonList(this.f4945b.a(field));
        }
        String strValue = interfaceC0210c.value();
        String[] strArrAlternate = interfaceC0210c.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    private boolean g(Field field, boolean z2) {
        return (this.f4946c.c(field.getType(), z2) || this.f4946c.f(field, z2)) ? false : true;
    }

    @Override // e0.r
    public q a(C0204d c0204d, C0261a c0261a) {
        Class clsC = c0261a.c();
        if (!Object.class.isAssignableFrom(clsC)) {
            return null;
        }
        n nVarB = AbstractC0224l.b(this.f4948e, clsC);
        if (nVarB != n.BLOCK_ALL) {
            boolean z2 = nVarB == n.BLOCK_INACCESSIBLE;
            return AbstractC0252a.k(clsC) ? new e(clsC, e(c0204d, c0261a, clsC, z2, true), z2) : new d(this.f4944a.b(c0261a), e(c0204d, c0261a, clsC, z2, false));
        }
        throw new e0.g("ReflectionAccessFilter does not permit using reflection for " + clsC + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
