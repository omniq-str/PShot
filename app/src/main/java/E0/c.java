package E0;

/* loaded from: classes.dex */
public final class c extends E0.a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f217e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final c f218f = new c(1, 0);

    public static final class a {
        public /* synthetic */ a(B0.e eVar) {
            this();
        }

        private a() {
        }
    }

    public c(int i2, int i3) {
        super(i2, i3, 1);
    }

    @Override // E0.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (a() != cVar.a() || b() != cVar.b()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // E0.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return b() + (a() * 31);
    }

    @Override // E0.a
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // E0.a
    public String toString() {
        return a() + ".." + b();
    }
}
