package androidx.appcompat.widget;

/* loaded from: classes.dex */
class T {

    /* renamed from: a, reason: collision with root package name */
    private int f2121a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f2122b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f2123c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f2124d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f2125e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f2126f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2127g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2128h = false;

    T() {
    }

    public int a() {
        return this.f2127g ? this.f2121a : this.f2122b;
    }

    public int b() {
        return this.f2121a;
    }

    public int c() {
        return this.f2122b;
    }

    public int d() {
        return this.f2127g ? this.f2122b : this.f2121a;
    }

    public void e(int i2, int i3) {
        this.f2128h = false;
        if (i2 != Integer.MIN_VALUE) {
            this.f2125e = i2;
            this.f2121a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f2126f = i3;
            this.f2122b = i3;
        }
    }

    public void f(boolean z2) {
        if (z2 == this.f2127g) {
            return;
        }
        this.f2127g = z2;
        if (!this.f2128h) {
            this.f2121a = this.f2125e;
            this.f2122b = this.f2126f;
            return;
        }
        if (z2) {
            int i2 = this.f2124d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f2125e;
            }
            this.f2121a = i2;
            int i3 = this.f2123c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = this.f2126f;
            }
            this.f2122b = i3;
            return;
        }
        int i4 = this.f2123c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f2125e;
        }
        this.f2121a = i4;
        int i5 = this.f2124d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = this.f2126f;
        }
        this.f2122b = i5;
    }

    public void g(int i2, int i3) {
        this.f2123c = i2;
        this.f2124d = i3;
        this.f2128h = true;
        if (this.f2127g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f2121a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.f2122b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f2121a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f2122b = i3;
        }
    }
}
