package h0;

import e0.C0204d;
import e0.q;
import e0.r;
import g0.AbstractC0217e;
import g0.AbstractC0222j;
import i0.AbstractC0249a;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: h0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0234c extends q {

    /* renamed from: b, reason: collision with root package name */
    public static final r f4919b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f4920a;

    /* renamed from: h0.c$a */
    class a implements r {
        a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            if (c0261a.c() == Date.class) {
                return new C0234c();
            }
            return null;
        }
    }

    public C0234c() {
        ArrayList arrayList = new ArrayList();
        this.f4920a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (AbstractC0217e.d()) {
            arrayList.add(AbstractC0222j.c(2, 2));
        }
    }

    private Date e(C0263a c0263a) throws IOException {
        String strX = c0263a.x();
        synchronized (this.f4920a) {
            try {
                Iterator it = this.f4920a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(strX);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return AbstractC0249a.c(strX, new ParsePosition(0));
                } catch (ParseException e2) {
                    throw new e0.l("Failed parsing '" + strX + "' as Date; at path " + c0263a.k(), e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e0.q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(C0263a c0263a) throws IOException {
        if (c0263a.z() != EnumC0264b.NULL) {
            return e(c0263a);
        }
        c0263a.v();
        return null;
    }

    @Override // e0.q
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(m0.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.n();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f4920a.get(0);
        synchronized (this.f4920a) {
            str = dateFormat.format(date);
        }
        cVar.B(str);
    }
}
