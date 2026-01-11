package A;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f0a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1b;

    public d(Object obj, Object obj2) {
        this.f0a = obj;
        this.f1b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f0a, this.f0a) && c.a(dVar.f1b, this.f1b);
    }

    public int hashCode() {
        Object obj = this.f0a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f1b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f0a + " " + this.f1b + "}";
    }
}
