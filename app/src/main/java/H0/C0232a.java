package h0;

import e0.C0204d;
import e0.q;
import e0.r;
import g0.AbstractC0214b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0232a extends q {

    /* renamed from: c, reason: collision with root package name */
    public static final r f4913c = new C0052a();

    /* renamed from: a, reason: collision with root package name */
    private final Class f4914a;

    /* renamed from: b, reason: collision with root package name */
    private final q f4915b;

    /* renamed from: h0.a$a, reason: collision with other inner class name */
    class C0052a implements r {
        C0052a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            Type typeD = c0261a.d();
            if (!(typeD instanceof GenericArrayType) && (!(typeD instanceof Class) || !((Class) typeD).isArray())) {
                return null;
            }
            Type typeG = AbstractC0214b.g(typeD);
            return new C0232a(c0204d, c0204d.l(C0261a.b(typeG)), AbstractC0214b.k(typeG));
        }
    }

    public C0232a(C0204d c0204d, q qVar, Class cls) {
        this.f4915b = new l(c0204d, qVar, cls);
        this.f4914a = cls;
    }

    @Override // e0.q
    public Object b(C0263a c0263a) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (c0263a.z() == EnumC0264b.NULL) {
            c0263a.v();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c0263a.a();
        while (c0263a.l()) {
            arrayList.add(this.f4915b.b(c0263a));
        }
        c0263a.f();
        int size = arrayList.size();
        if (!this.f4914a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f4914a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f4914a, size);
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(objNewInstance, i2, arrayList.get(i2));
        }
        return objNewInstance;
    }

    @Override // e0.q
    public void d(m0.c cVar, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            cVar.n();
            return;
        }
        cVar.c();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            this.f4915b.d(cVar, Array.get(obj, i2));
        }
        cVar.f();
    }
}
