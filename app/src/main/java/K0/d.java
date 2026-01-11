package k0;

import e0.r;
import java.sql.Date;
import java.sql.Timestamp;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f5122a;

    /* renamed from: b, reason: collision with root package name */
    public static final h0.d f5123b;

    /* renamed from: c, reason: collision with root package name */
    public static final h0.d f5124c;

    /* renamed from: d, reason: collision with root package name */
    public static final r f5125d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f5126e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f5127f;

    class a extends h0.d {
        a(Class cls) {
            super(cls);
        }
    }

    class b extends h0.d {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z2;
        try {
            Class.forName("java.sql.Date");
            z2 = true;
        } catch (ClassNotFoundException unused) {
            z2 = false;
        }
        f5122a = z2;
        if (z2) {
            f5123b = new a(Date.class);
            f5124c = new b(Timestamp.class);
            f5125d = C0256a.f5116b;
            f5126e = C0257b.f5118b;
            f5127f = c.f5120b;
            return;
        }
        f5123b = null;
        f5124c = null;
        f5125d = null;
        f5126e = null;
        f5127f = null;
    }
}
