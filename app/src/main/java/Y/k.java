package y;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import t.AbstractC0635f;
import t.AbstractC0636g;

/* loaded from: classes.dex */
public abstract class k {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f7498a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7499b;

        /* renamed from: c, reason: collision with root package name */
        private final int f7500c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f7501d;

        /* renamed from: e, reason: collision with root package name */
        private final int f7502e;

        public b(Uri uri, int i2, int i3, boolean z2, int i4) {
            this.f7498a = (Uri) A.e.f(uri);
            this.f7499b = i2;
            this.f7500c = i3;
            this.f7501d = z2;
            this.f7502e = i4;
        }

        static b a(Uri uri, int i2, int i3, boolean z2, int i4) {
            return new b(uri, i2, i3, z2, i4);
        }

        public int b() {
            return this.f7502e;
        }

        public int c() {
            return this.f7499b;
        }

        public Uri d() {
            return this.f7498a;
        }

        public int e() {
            return this.f7500c;
        }

        public boolean f() {
            return this.f7501d;
        }
    }

    public static class c {
        public abstract void a(int i2);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return AbstractC0636g.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, AbstractC0635f.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i2, boolean z2, int i3, Handler handler, c cVar) {
        C0674a c0674a = new C0674a(cVar, l.b(handler));
        if (!z2) {
            return i.d(context, list, i2, null, c0674a);
        }
        if (list.size() <= 1) {
            return i.e(context, (e) list.get(0), c0674a, i2, i3);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f7496a;

        /* renamed from: b, reason: collision with root package name */
        private final List f7497b;

        public a(int i2, b[] bVarArr) {
            this.f7496a = i2;
            this.f7497b = Collections.singletonList(bVarArr);
        }

        static a a(int i2, List list) {
            return new a(i2, list);
        }

        static a b(int i2, b[] bVarArr) {
            return new a(i2, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f7497b.get(0);
        }

        public List d() {
            return this.f7497b;
        }

        public int e() {
            return this.f7496a;
        }

        boolean f() {
            return this.f7497b.size() > 1;
        }

        a(int i2, List list) {
            this.f7496a = i2;
            this.f7497b = list;
        }
    }
}
