package n;

import java.util.ArrayList;
import n.C0269e;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private int f5419a;

    /* renamed from: b, reason: collision with root package name */
    private int f5420b;

    /* renamed from: c, reason: collision with root package name */
    private int f5421c;

    /* renamed from: d, reason: collision with root package name */
    private int f5422d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f5423e = new ArrayList();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private C0269e f5424a;

        /* renamed from: b, reason: collision with root package name */
        private C0269e f5425b;

        /* renamed from: c, reason: collision with root package name */
        private int f5426c;

        /* renamed from: d, reason: collision with root package name */
        private C0269e.c f5427d;

        /* renamed from: e, reason: collision with root package name */
        private int f5428e;

        public a(C0269e c0269e) {
            this.f5424a = c0269e;
            this.f5425b = c0269e.i();
            this.f5426c = c0269e.d();
            this.f5427d = c0269e.h();
            this.f5428e = c0269e.c();
        }

        public void a(C0270f c0270f) {
            c0270f.h(this.f5424a.j()).b(this.f5425b, this.f5426c, this.f5427d, this.f5428e);
        }

        public void b(C0270f c0270f) {
            C0269e c0269eH = c0270f.h(this.f5424a.j());
            this.f5424a = c0269eH;
            if (c0269eH != null) {
                this.f5425b = c0269eH.i();
                this.f5426c = this.f5424a.d();
                this.f5427d = this.f5424a.h();
                this.f5428e = this.f5424a.c();
                return;
            }
            this.f5425b = null;
            this.f5426c = 0;
            this.f5427d = C0269e.c.STRONG;
            this.f5428e = 0;
        }
    }

    public p(C0270f c0270f) {
        this.f5419a = c0270f.G();
        this.f5420b = c0270f.H();
        this.f5421c = c0270f.D();
        this.f5422d = c0270f.r();
        ArrayList arrayListI = c0270f.i();
        int size = arrayListI.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f5423e.add(new a((C0269e) arrayListI.get(i2)));
        }
    }

    public void a(C0270f c0270f) {
        c0270f.C0(this.f5419a);
        c0270f.D0(this.f5420b);
        c0270f.y0(this.f5421c);
        c0270f.b0(this.f5422d);
        int size = this.f5423e.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((a) this.f5423e.get(i2)).a(c0270f);
        }
    }

    public void b(C0270f c0270f) {
        this.f5419a = c0270f.G();
        this.f5420b = c0270f.H();
        this.f5421c = c0270f.D();
        this.f5422d = c0270f.r();
        int size = this.f5423e.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((a) this.f5423e.get(i2)).b(c0270f);
        }
    }
}
