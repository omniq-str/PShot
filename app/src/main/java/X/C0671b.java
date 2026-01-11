package x;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: x.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0671b {

    /* renamed from: b, reason: collision with root package name */
    private static final C0671b f7456b = a(new Locale[0]);

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0672c f7457a;

    /* renamed from: x.b$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final Locale[] f7458a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* renamed from: x.b$b, reason: collision with other inner class name */
    static class C0067b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private C0671b(InterfaceC0672c interfaceC0672c) {
        this.f7457a = interfaceC0672c;
    }

    public static C0671b a(Locale... localeArr) {
        return h(C0067b.a(localeArr));
    }

    public static C0671b b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            localeArr[i2] = a.a(strArrSplit[i2]);
        }
        return a(localeArr);
    }

    public static C0671b d() {
        return f7456b;
    }

    public static C0671b h(LocaleList localeList) {
        return new C0671b(new d(localeList));
    }

    public Locale c(int i2) {
        return this.f7457a.get(i2);
    }

    public boolean e() {
        return this.f7457a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0671b) && this.f7457a.equals(((C0671b) obj).f7457a);
    }

    public int f() {
        return this.f7457a.size();
    }

    public String g() {
        return this.f7457a.b();
    }

    public int hashCode() {
        return this.f7457a.hashCode();
    }

    public String toString() {
        return this.f7457a.toString();
    }
}
