package k0;

import e0.C0204d;
import e0.q;
import e0.r;
import java.sql.Timestamp;
import java.util.Date;
import l0.C0261a;
import m0.C0263a;

/* loaded from: classes.dex */
class c extends q {

    /* renamed from: b, reason: collision with root package name */
    static final r f5120b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final q f5121a;

    class a implements r {
        a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            a aVar = null;
            if (c0261a.c() == Timestamp.class) {
                return new c(c0204d.k(Date.class), aVar);
            }
            return null;
        }
    }

    /* synthetic */ c(q qVar, a aVar) {
        this(qVar);
    }

    @Override // e0.q
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(C0263a c0263a) {
        Date date = (Date) this.f5121a.b(c0263a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // e0.q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(m0.c cVar, Timestamp timestamp) {
        this.f5121a.d(cVar, timestamp);
    }

    private c(q qVar) {
        this.f5121a = qVar;
    }
}
