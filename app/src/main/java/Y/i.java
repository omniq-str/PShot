package y;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import t.AbstractC0635f;
import t.AbstractC0636g;
import y.k;

/* loaded from: classes.dex */
abstract class i {

    /* renamed from: a, reason: collision with root package name */
    static final k.h f7480a = new k.h(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f7481b = l.a("fonts-androidx", 10, 10000);

    /* renamed from: c, reason: collision with root package name */
    static final Object f7482c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final k.i f7483d = new k.i();

    class a implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7484a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f7485b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ y.e f7486c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7487d;

        a(String str, Context context, y.e eVar, int i2) {
            this.f7484a = str;
            this.f7485b = context;
            this.f7486c = eVar;
            this.f7487d = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return i.c(this.f7484a, this.f7485b, AbstractC0635f.a(new Object[]{this.f7486c}), this.f7487d);
        }
    }

    class b implements A.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0674a f7488a;

        b(C0674a c0674a) {
            this.f7488a = c0674a;
        }

        @Override // A.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f7488a.b(eVar);
        }
    }

    class c implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7489a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f7490b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f7491c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7492d;

        c(String str, Context context, List list, int i2) {
            this.f7489a = str;
            this.f7490b = context;
            this.f7491c = list;
            this.f7492d = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return i.c(this.f7489a, this.f7490b, this.f7491c, this.f7492d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements A.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7493a;

        d(String str) {
            this.f7493a = str;
        }

        @Override // A.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e eVar) {
            synchronized (i.f7482c) {
                try {
                    k.i iVar = i.f7483d;
                    ArrayList arrayList = (ArrayList) iVar.get(this.f7493a);
                    if (arrayList == null) {
                        return;
                    }
                    iVar.remove(this.f7493a);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((A.a) arrayList.get(i2)).a(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            sb.append(((y.e) list.get(i3)).d());
            sb.append("-");
            sb.append(i2);
            if (i3 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    private static int b(k.a aVar) {
        int i2 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        k.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i2 = 0;
            for (k.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i2;
    }

    static e c(String str, Context context, List list, int i2) {
        Q.a.a("getFontSync");
        try {
            k.h hVar = f7480a;
            Typeface typeface = (Typeface) hVar.c(str);
            if (typeface != null) {
                return new e(typeface);
            }
            k.a aVarE = y.d.e(context, list, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceC = aVarE.f() ? AbstractC0636g.c(context, null, aVarE.d(), i2) : AbstractC0636g.b(context, null, aVarE.c(), i2);
            if (typefaceC == null) {
                return new e(-3);
            }
            hVar.d(str, typefaceC);
            return new e(typefaceC);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            Q.a.b();
        }
    }

    static Typeface d(Context context, List list, int i2, Executor executor, C0674a c0674a) {
        String strA = a(list, i2);
        Typeface typeface = (Typeface) f7480a.c(strA);
        if (typeface != null) {
            c0674a.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c0674a);
        synchronized (f7482c) {
            try {
                k.i iVar = f7483d;
                ArrayList arrayList = (ArrayList) iVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                iVar.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i2);
                if (executor == null) {
                    executor = f7481b;
                }
                l.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, y.e eVar, C0674a c0674a, int i2, int i3) {
        String strA = a(AbstractC0635f.a(new Object[]{eVar}), i2);
        Typeface typeface = (Typeface) f7480a.c(strA);
        if (typeface != null) {
            c0674a.b(new e(typeface));
            return typeface;
        }
        if (i3 == -1) {
            e eVarC = c(strA, context, AbstractC0635f.a(new Object[]{eVar}), i2);
            c0674a.b(eVarC);
            return eVarC.f7494a;
        }
        try {
            e eVar2 = (e) l.d(f7481b, new a(strA, context, eVar, i2), i3);
            c0674a.b(eVar2);
            return eVar2.f7494a;
        } catch (InterruptedException unused) {
            c0674a.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        final Typeface f7494a;

        /* renamed from: b, reason: collision with root package name */
        final int f7495b;

        e(int i2) {
            this.f7494a = null;
            this.f7495b = i2;
        }

        boolean a() {
            return this.f7495b == 0;
        }

        e(Typeface typeface) {
            this.f7494a = typeface;
            this.f7495b = 0;
        }
    }
}
