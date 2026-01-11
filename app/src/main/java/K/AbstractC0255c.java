package k;

import java.lang.reflect.Array;

/* renamed from: k.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0255c {
    static Object[] a(Object[] objArr, int i2) {
        if (objArr.length < i2) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
