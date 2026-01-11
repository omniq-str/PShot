package e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f4779a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f4780b;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ m[] f4781c;

    enum a extends m {
        a(String str, int i2) {
            super(str, i2, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f4779a = aVar;
        m mVar = new m("STRING", 1) { // from class: e0.m.b
            {
                a aVar2 = null;
            }
        };
        f4780b = mVar;
        f4781c = new m[]{aVar, mVar};
    }

    private m(String str, int i2) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f4781c.clone();
    }

    /* synthetic */ m(String str, int i2, a aVar) {
        this(str, i2);
    }
}
