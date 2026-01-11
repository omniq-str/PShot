package u0;

import java.lang.reflect.Array;

/* renamed from: u0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0658f {
    public static final Object[] a(Object[] objArr, int i2) throws NegativeArraySizeException {
        B0.i.e(objArr, "reference");
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
        B0.i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) objNewInstance;
    }

    public static final void b(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
    }
}
