package T;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final long f893a;

    /* renamed from: b, reason: collision with root package name */
    private final long f894b;

    public l(long j2, long j3) {
        this.f893a = j2;
        this.f894b = j3;
    }

    public long a() {
        return this.f894b;
    }

    public long b() {
        return this.f893a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f893a == lVar.f893a && this.f894b == lVar.f894b;
    }

    public String toString() {
        return this.f893a + "/" + this.f894b;
    }
}
