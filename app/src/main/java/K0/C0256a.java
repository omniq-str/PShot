package k0;

import e0.C0204d;
import e0.l;
import e0.q;
import e0.r;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0256a extends q {

    /* renamed from: b, reason: collision with root package name */
    static final r f5116b = new C0057a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f5117a;

    /* renamed from: k0.a$a, reason: collision with other inner class name */
    class C0057a implements r {
        C0057a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            Class clsC = c0261a.c();
            C0057a c0057a = null;
            if (clsC == Date.class) {
                return new C0256a(c0057a);
            }
            return null;
        }
    }

    /* synthetic */ C0256a(C0057a c0057a) {
        this();
    }

    @Override // e0.q
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(C0263a c0263a) throws IOException {
        java.util.Date date;
        if (c0263a.z() == EnumC0264b.NULL) {
            c0263a.v();
            return null;
        }
        String strX = c0263a.x();
        try {
            synchronized (this) {
                date = this.f5117a.parse(strX);
            }
            return new Date(date.getTime());
        } catch (ParseException e2) {
            throw new l("Failed parsing '" + strX + "' as SQL Date; at path " + c0263a.k(), e2);
        }
    }

    @Override // e0.q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(m0.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.n();
            return;
        }
        synchronized (this) {
            str = this.f5117a.format((java.util.Date) date);
        }
        cVar.B(str);
    }

    private C0256a() {
        this.f5117a = new SimpleDateFormat("MMM d, yyyy");
    }
}
