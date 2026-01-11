package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
import x.C0671b;

/* loaded from: classes.dex */
abstract class t {
    private static C0671b a(C0671b c0671b, C0671b c0671b2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = 0;
        while (i2 < c0671b.f() + c0671b2.f()) {
            Locale localeC = i2 < c0671b.f() ? c0671b.c(i2) : c0671b2.c(i2 - c0671b.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i2++;
        }
        return C0671b.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static C0671b b(C0671b c0671b, C0671b c0671b2) {
        return (c0671b == null || c0671b.e()) ? C0671b.d() : a(c0671b, c0671b2);
    }
}
