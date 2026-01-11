package e0;

import java.io.IOException;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public abstract class q {

    class a extends q {
        a() {
        }

        @Override // e0.q
        public Object b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return q.this.b(c0263a);
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        public void d(m0.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.n();
            } else {
                q.this.d(cVar, obj);
            }
        }
    }

    public final q a() {
        return new a();
    }

    public abstract Object b(C0263a c0263a);

    public final AbstractC0206f c(Object obj) {
        try {
            h0.f fVar = new h0.f();
            d(fVar, obj);
            return fVar.E();
        } catch (IOException e2) {
            throw new g(e2);
        }
    }

    public abstract void d(m0.c cVar, Object obj);
}
