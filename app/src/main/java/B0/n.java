package B0;

/* loaded from: classes.dex */
public class n {
    public F0.d a(g gVar) {
        return gVar;
    }

    public F0.b b(Class cls) {
        return new c(cls);
    }

    public F0.c c(Class cls, String str) {
        return new k(cls, str);
    }

    public String d(f fVar) {
        String string = fVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String e(j jVar) {
        return d(jVar);
    }
}
