package u0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class l {
    public static List a(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        B0.i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static final Object[] b(int i2, Object[] objArr) {
        B0.i.e(objArr, "array");
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
