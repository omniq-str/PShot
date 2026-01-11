package u0;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class m extends l {
    public static List c() {
        return w.f7449a;
    }

    public static final int d(List list) {
        B0.i.e(list, "<this>");
        return list.size() - 1;
    }

    public static List e(Object... objArr) {
        B0.i.e(objArr, "elements");
        return objArr.length > 0 ? AbstractC0660h.c(objArr) : k.c();
    }

    public static final List f(List list) {
        B0.i.e(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : k.a(list.get(0)) : k.c();
    }

    public static void g() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
