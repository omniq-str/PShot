package u0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import t0.AbstractC0646g;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class u extends t {
    public static boolean l(Iterable iterable, Object obj) {
        B0.i.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : n(iterable, obj) >= 0;
    }

    public static Object m(Iterable iterable) {
        B0.i.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final int n(Iterable iterable, Object obj) {
        B0.i.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i2 = 0;
        for (Object obj2 : iterable) {
            if (i2 < 0) {
                k.g();
            }
            if (B0.i.a(obj, obj2)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static Object o(List list) {
        B0.i.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(m.d(list));
    }

    public static final Collection p(Iterable iterable, Collection collection) {
        B0.i.e(iterable, "<this>");
        B0.i.e(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List q(Iterable iterable) {
        B0.i.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m.f(r(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return k.c();
        }
        if (size != 1) {
            return k.s(collection);
        }
        return k.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List r(Iterable iterable) {
        B0.i.e(iterable, "<this>");
        return iterable instanceof Collection ? k.s((Collection) iterable) : (List) p(iterable, new ArrayList());
    }

    public static List s(Collection collection) {
        B0.i.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set t(Iterable iterable) {
        B0.i.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return I.c((Set) p(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return G.b();
        }
        if (size != 1) {
            return (Set) p(iterable, new LinkedHashSet(AbstractC0651A.a(collection.size())));
        }
        return H.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static List u(Iterable iterable, Iterable iterable2) {
        B0.i.e(iterable, "<this>");
        B0.i.e(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(k.h(iterable, 10), k.h(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(AbstractC0646g.a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
