package N;

import A0.l;
import B0.i;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z0.AbstractC0679a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final List f486a = new ArrayList();

    public final void a(F0.b bVar, l lVar) {
        i.e(bVar, "clazz");
        i.e(lVar, "initializer");
        this.f486a.add(new f(AbstractC0679a.a(bVar), lVar));
    }

    public final y.b b() {
        f[] fVarArr = (f[]) this.f486a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
