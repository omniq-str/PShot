package B0;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static final n f126a;

    /* renamed from: b, reason: collision with root package name */
    private static final F0.b[] f127b;

    static {
        n nVar = null;
        try {
            nVar = (n) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (nVar == null) {
            nVar = new n();
        }
        f126a = nVar;
        f127b = new F0.b[0];
    }

    public static F0.d a(g gVar) {
        return f126a.a(gVar);
    }

    public static F0.b b(Class cls) {
        return f126a.b(cls);
    }

    public static F0.c c(Class cls) {
        return f126a.c(cls, "");
    }

    public static String d(j jVar) {
        return f126a.e(jVar);
    }
}
