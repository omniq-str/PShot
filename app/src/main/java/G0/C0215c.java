package g0;

import j0.AbstractC0252a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import l0.C0261a;

/* renamed from: g0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0215c {

    /* renamed from: a, reason: collision with root package name */
    private final Map f4806a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4807b;

    /* renamed from: c, reason: collision with root package name */
    private final List f4808c;

    /* renamed from: g0.c$a */
    class a implements InterfaceC0221i {
        a() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new TreeSet();
        }
    }

    /* renamed from: g0.c$b */
    class b implements InterfaceC0221i {
        b() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new LinkedHashSet();
        }
    }

    /* renamed from: g0.c$c, reason: collision with other inner class name */
    class C0049c implements InterfaceC0221i {
        C0049c() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new ArrayDeque();
        }
    }

    /* renamed from: g0.c$d */
    class d implements InterfaceC0221i {
        d() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new ArrayList();
        }
    }

    /* renamed from: g0.c$e */
    class e implements InterfaceC0221i {
        e() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* renamed from: g0.c$f */
    class f implements InterfaceC0221i {
        f() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    /* renamed from: g0.c$g */
    class g implements InterfaceC0221i {
        g() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new TreeMap();
        }
    }

    /* renamed from: g0.c$h */
    class h implements InterfaceC0221i {
        h() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new LinkedHashMap();
        }
    }

    /* renamed from: g0.c$i */
    class i implements InterfaceC0221i {
        i() {
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            return new C0220h();
        }
    }

    /* renamed from: g0.c$j */
    class j implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f4809a;

        j(Class cls) {
            this.f4809a = cls;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            try {
                return AbstractC0226n.f4870a.d(this.f4809a);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to create instance of " + this.f4809a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e2);
            }
        }
    }

    /* renamed from: g0.c$k */
    class k implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4811a;

        k(String str) {
            this.f4811a = str;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            throw new e0.g(this.f4811a);
        }
    }

    /* renamed from: g0.c$l */
    class l implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4813a;

        l(String str) {
            this.f4813a = str;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            throw new e0.g(this.f4813a);
        }
    }

    /* renamed from: g0.c$m */
    class m implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4815a;

        m(String str) {
            this.f4815a = str;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            throw new e0.g(this.f4815a);
        }
    }

    /* renamed from: g0.c$n */
    class n implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f4817a;

        n(Type type) {
            this.f4817a = type;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            Type type = this.f4817a;
            if (!(type instanceof ParameterizedType)) {
                throw new e0.g("Invalid EnumSet type: " + this.f4817a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new e0.g("Invalid EnumSet type: " + this.f4817a.toString());
        }
    }

    /* renamed from: g0.c$o */
    class o implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f4818a;

        o(Type type) {
            this.f4818a = type;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            Type type = this.f4818a;
            if (!(type instanceof ParameterizedType)) {
                throw new e0.g("Invalid EnumMap type: " + this.f4818a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new e0.g("Invalid EnumMap type: " + this.f4818a.toString());
        }
    }

    /* renamed from: g0.c$p */
    class p implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4819a;

        p(String str) {
            this.f4819a = str;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            throw new e0.g(this.f4819a);
        }
    }

    /* renamed from: g0.c$q */
    class q implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4820a;

        q(String str) {
            this.f4820a = str;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            throw new e0.g(this.f4820a);
        }
    }

    /* renamed from: g0.c$r */
    class r implements InterfaceC0221i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f4821a;

        r(Constructor constructor) {
            this.f4821a = constructor;
        }

        @Override // g0.InterfaceC0221i
        public Object a() {
            try {
                return this.f4821a.newInstance(null);
            } catch (IllegalAccessException e2) {
                throw AbstractC0252a.e(e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC0252a.c(this.f4821a) + "' with no args", e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC0252a.c(this.f4821a) + "' with no args", e4.getCause());
            }
        }
    }

    public C0215c(Map map, boolean z2, List list) {
        this.f4806a = map;
        this.f4807b = z2;
        this.f4808c = list;
    }

    static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    private static InterfaceC0221i c(Class cls, e0.n nVar) throws NoSuchMethodException, SecurityException {
        String strM;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            e0.n nVar2 = e0.n.ALLOW;
            if (nVar == nVar2 || (AbstractC0224l.a(declaredConstructor, null) && (nVar != e0.n.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (nVar != nVar2 || (strM = AbstractC0252a.m(declaredConstructor)) == null) ? new r(declaredConstructor) : new q(strM);
            }
            return new p("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static InterfaceC0221i d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new C0049c() : new d();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C0261a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new i() : new h();
        }
        return null;
    }

    private static InterfaceC0221i e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new n(type);
        }
        if (cls == EnumMap.class) {
            return new o(type);
        }
        return null;
    }

    private InterfaceC0221i f(Class cls) {
        if (this.f4807b) {
            return new j(cls);
        }
        return new k("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public InterfaceC0221i b(C0261a c0261a) throws NoSuchMethodException, SecurityException {
        Type typeD = c0261a.d();
        Class clsC = c0261a.c();
        android.support.v4.media.session.b.a(this.f4806a.get(typeD));
        android.support.v4.media.session.b.a(this.f4806a.get(clsC));
        InterfaceC0221i interfaceC0221iE = e(typeD, clsC);
        if (interfaceC0221iE != null) {
            return interfaceC0221iE;
        }
        e0.n nVarB = AbstractC0224l.b(this.f4808c, clsC);
        InterfaceC0221i interfaceC0221iC = c(clsC, nVarB);
        if (interfaceC0221iC != null) {
            return interfaceC0221iC;
        }
        InterfaceC0221i interfaceC0221iD = d(typeD, clsC);
        if (interfaceC0221iD != null) {
            return interfaceC0221iD;
        }
        String strA = a(clsC);
        if (strA != null) {
            return new l(strA);
        }
        if (nVarB == e0.n.ALLOW) {
            return f(clsC);
        }
        return new m("Unable to create instance of " + clsC + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f4806a.toString();
    }
}
