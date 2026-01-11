package N;

import B0.i;
import androidx.lifecycle.x;
import androidx.lifecycle.y;

/* loaded from: classes.dex */
public final class b implements y.b {

    /* renamed from: b, reason: collision with root package name */
    private final f[] f485b;

    public b(f... fVarArr) {
        i.e(fVarArr, "initializers");
        this.f485b = fVarArr;
    }

    @Override // androidx.lifecycle.y.b
    public x b(Class cls, a aVar) {
        i.e(cls, "modelClass");
        i.e(aVar, "extras");
        x xVar = null;
        for (f fVar : this.f485b) {
            if (i.a(fVar.a(), cls)) {
                Object objD = fVar.b().d(aVar);
                xVar = objD instanceof x ? (x) objD : null;
            }
        }
        if (xVar != null) {
            return xVar;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
