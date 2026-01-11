package B0;

/* loaded from: classes.dex */
public abstract class g extends a implements f, F0.d {

    /* renamed from: h, reason: collision with root package name */
    private final int f120h;

    /* renamed from: i, reason: collision with root package name */
    private final int f121i;

    public g(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f120h = i2;
        this.f121i = i3 >> 1;
    }

    @Override // B0.a
    protected F0.a e() {
        return m.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return g().equals(gVar.g()) && i().equals(gVar.i()) && this.f121i == gVar.f121i && this.f120h == gVar.f120h && i.a(f(), gVar.f()) && i.a(h(), gVar.h());
        }
        if (obj instanceof F0.d) {
            return obj.equals(d());
        }
        return false;
    }

    public int hashCode() {
        return (((h() == null ? 0 : h().hashCode() * 31) + g().hashCode()) * 31) + i().hashCode();
    }

    public String toString() {
        F0.a aVarD = d();
        if (aVarD != this) {
            return aVarD.toString();
        }
        if ("<init>".equals(g())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + g() + " (Kotlin reflection is not available)";
    }
}
