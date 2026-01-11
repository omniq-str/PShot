package u0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: u0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0661i extends AbstractC0660h {
    public static List k(Object[] objArr) {
        B0.i.e(objArr, "<this>");
        return (List) l(objArr, new ArrayList());
    }

    public static final Collection l(Object[] objArr, Collection collection) {
        B0.i.e(objArr, "<this>");
        B0.i.e(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static final int m(Object[] objArr) {
        B0.i.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static char n(char[] cArr) {
        B0.i.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }
}
