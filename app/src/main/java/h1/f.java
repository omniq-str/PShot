package h1;

import I0.h;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* loaded from: classes.dex */
public abstract class f {
    public static I0.d e(final I0.b bVar) {
        return h(new Predicate() { // from class: h1.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.i(bVar, (I0.d) obj);
            }
        }, new Supplier() { // from class: h1.c
            @Override // java.util.function.Supplier
            public final Object get() {
                return f.j(bVar);
            }
        });
    }

    public static I0.d f(K0.a aVar) {
        I0.b bVarF = h.f(aVar);
        if (!bVarF.equals(I0.c.UNKNOWN)) {
            return e(bVarF);
        }
        String strB = aVar.b();
        if (strB != null) {
            return g(strB);
        }
        throw new IllegalArgumentException("Can't parse this format.");
    }

    public static I0.d g(final String str) {
        return h(new Predicate() { // from class: h1.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.k(str, (I0.d) obj);
            }
        }, new Supplier() { // from class: h1.e
            @Override // java.util.function.Supplier
            public final Object get() {
                return f.l(str);
            }
        });
    }

    private static I0.d h(Predicate predicate, Supplier supplier) {
        return (I0.d) I0.d.i().stream().filter(predicate).findFirst().orElseThrow(supplier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean i(I0.b bVar, I0.d dVar) {
        return dVar.f(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RuntimeException j(I0.b bVar) {
        return new IllegalArgumentException("Unknown Format: " + bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean k(String str, I0.d dVar) {
        return dVar.e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RuntimeException l(String str) {
        return new IllegalArgumentException("Unknown Extension: " + str);
    }
}
