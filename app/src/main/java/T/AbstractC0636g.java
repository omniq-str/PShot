package t;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import s.d;
import s.f;
import y.k;

/* renamed from: t.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0636g {

    /* renamed from: a, reason: collision with root package name */
    private static final AbstractC0638i f7431a;

    /* renamed from: b, reason: collision with root package name */
    private static final k.h f7432b;

    /* renamed from: t.g$a */
    public static class a extends k.c {

        /* renamed from: a, reason: collision with root package name */
        private f.e f7433a;

        public a(f.e eVar) {
            this.f7433a = eVar;
        }

        @Override // y.k.c
        public void a(int i2) {
            f.e eVar = this.f7433a;
            if (eVar != null) {
                eVar.f(i2);
            }
        }

        @Override // y.k.c
        public void b(Typeface typeface) {
            f.e eVar = this.f7433a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        Q.a.a("TypefaceCompat static init");
        f7431a = new C0637h();
        f7432b = new k.h(16);
        Q.a.b();
    }

    public static Typeface a(Context context, Typeface typeface, int i2) {
        if (context != null) {
            return Typeface.create(typeface, i2);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, k.b[] bVarArr, int i2) {
        Q.a.a("TypefaceCompat.createFromFontInfo");
        try {
            return f7431a.b(context, cancellationSignal, bVarArr, i2);
        } finally {
            Q.a.b();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i2) {
        Q.a.a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f7431a.c(context, cancellationSignal, list, i2);
        } finally {
            Q.a.b();
        }
    }

    public static Typeface d(Context context, d.b bVar, Resources resources, int i2, String str, int i3, int i4, f.e eVar, Handler handler, boolean z2) {
        Typeface typefaceA;
        if (bVar instanceof d.e) {
            d.e eVar2 = (d.e) bVar;
            Typeface typefaceH = h(eVar2.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = k.c(context, eVar2.a() != null ? AbstractC0635f.a(new Object[]{eVar2.c(), eVar2.a()}) : AbstractC0635f.a(new Object[]{eVar2.c()}), i4, !z2 ? eVar != null : eVar2.b() != 0, z2 ? eVar2.e() : -1, f.e.e(handler), new a(eVar));
        } else {
            typefaceA = f7431a.a(context, (d.c) bVar, resources, i4);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f7432b.d(f(resources, i2, str, i3, i4), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i2, String str, int i3, int i4) {
        Typeface typefaceD = f7431a.d(context, resources, i2, str, i4);
        if (typefaceD != null) {
            f7432b.d(f(resources, i2, str, i3, i4), typefaceD);
        }
        return typefaceD;
    }

    private static String f(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }

    public static Typeface g(Resources resources, int i2, String str, int i3, int i4) {
        return (Typeface) f7432b.c(f(resources, i2, str, i3, i4));
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
