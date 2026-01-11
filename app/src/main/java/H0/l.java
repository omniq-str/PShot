package h0;

import e0.C0204d;
import e0.q;
import h0.j;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import l0.C0261a;
import m0.C0263a;

/* loaded from: classes.dex */
final class l extends q {

    /* renamed from: a, reason: collision with root package name */
    private final C0204d f4969a;

    /* renamed from: b, reason: collision with root package name */
    private final q f4970b;

    /* renamed from: c, reason: collision with root package name */
    private final Type f4971c;

    l(C0204d c0204d, q qVar, Type type) {
        this.f4969a = c0204d;
        this.f4970b = qVar;
        this.f4971c = type;
    }

    private static Type e(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    private static boolean f(q qVar) {
        q qVarE;
        while ((qVar instanceof k) && (qVarE = ((k) qVar).e()) != qVar) {
            qVar = qVarE;
        }
        return qVar instanceof j.b;
    }

    @Override // e0.q
    public Object b(C0263a c0263a) {
        return this.f4970b.b(c0263a);
    }

    @Override // e0.q
    public void d(m0.c cVar, Object obj) {
        q qVarL = this.f4970b;
        Type typeE = e(this.f4971c, obj);
        if (typeE != this.f4971c) {
            qVarL = this.f4969a.l(C0261a.b(typeE));
            if ((qVarL instanceof j.b) && !f(this.f4970b)) {
                qVarL = this.f4970b;
            }
        }
        qVarL.d(cVar, obj);
    }
}
