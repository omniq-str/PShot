package k0;

import e0.C0204d;
import e0.l;
import e0.q;
import e0.r;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0257b extends q {

    /* renamed from: b, reason: collision with root package name */
    static final r f5118b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f5119a;

    /* renamed from: k0.b$a */
    class a implements r {
        a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            Class clsC = c0261a.c();
            a aVar = null;
            if (clsC == Time.class) {
                return new C0257b(aVar);
            }
            return null;
        }
    }

    /* synthetic */ C0257b(a aVar) {
        this();
    }

    @Override // e0.q
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(C0263a c0263a) throws IOException {
        Time time;
        if (c0263a.z() == EnumC0264b.NULL) {
            c0263a.v();
            return null;
        }
        String strX = c0263a.x();
        try {
            synchronized (this) {
                time = new Time(this.f5119a.parse(strX).getTime());
            }
            return time;
        } catch (ParseException e2) {
            throw new l("Failed parsing '" + strX + "' as SQL Time; at path " + c0263a.k(), e2);
        }
    }

    @Override // e0.q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(m0.c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.n();
            return;
        }
        synchronized (this) {
            str = this.f5119a.format((Date) time);
        }
        cVar.B(str);
    }

    private C0257b() {
        this.f5119a = new SimpleDateFormat("hh:mm:ss a");
    }
}
