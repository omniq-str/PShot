package androidx.lifecycle;

import androidx.lifecycle.C0163a;
import androidx.lifecycle.f;
import java.lang.reflect.InvocationTargetException;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements i {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3230a;

    /* renamed from: b, reason: collision with root package name */
    private final C0163a.C0036a f3231b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f3230a = obj;
        this.f3231b = C0163a.f3234c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, f.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f3231b.a(kVar, aVar, this.f3230a);
    }
}
