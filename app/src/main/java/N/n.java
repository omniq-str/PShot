package n;

/* loaded from: classes.dex */
public class n extends o {

    /* renamed from: c, reason: collision with root package name */
    float f5416c = 0.0f;

    @Override // n.o
    public void e() {
        super.e();
        this.f5416c = 0.0f;
    }

    public void g() {
        this.f5418b = 2;
    }

    public void h(int i2) {
        int i3 = this.f5418b;
        if (i3 == 0 || this.f5416c != i2) {
            this.f5416c = i2;
            if (i3 == 1) {
                c();
            }
            b();
        }
    }
}
