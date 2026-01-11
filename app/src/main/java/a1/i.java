package a1;

import J0.e;
import J0.f;
import d1.AbstractC0194a;
import java.nio.ByteOrder;
import java.util.List;

/* loaded from: classes.dex */
public class i extends J0.e {

    /* renamed from: c, reason: collision with root package name */
    public final a1.b f1084c;

    public static class a extends J0.e implements f.a {

        /* renamed from: c, reason: collision with root package name */
        public final int f1085c;

        /* renamed from: d, reason: collision with root package name */
        private final c f1086d;

        /* renamed from: e, reason: collision with root package name */
        private final ByteOrder f1087e;

        public a(ByteOrder byteOrder, c cVar) {
            this.f1085c = cVar.f1056d;
            this.f1086d = cVar;
            this.f1087e = byteOrder;
        }

        @Override // J0.e, J0.f.a
        public String a(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(str != null ? str : "");
            sb.append(this.f1086d.c());
            sb.append(": ");
            sb.append(h() != null ? " (tiffImageData)" : "");
            sb.append(g() != null ? " (jpegImageData)" : "");
            sb.append("\n");
            sb.append(super.a(str));
            sb.append("\n");
            return sb.toString();
        }

        public void e(f fVar) {
            b(new b(fVar));
        }

        public f f(AbstractC0194a abstractC0194a) {
            return this.f1086d.e(abstractC0194a);
        }

        public a1.a g() {
            return this.f1086d.i();
        }

        public h h() {
            return this.f1086d.l();
        }
    }

    public static class b extends e.a {

        /* renamed from: c, reason: collision with root package name */
        private final f f1088c;

        public b(f fVar) {
            super(fVar.l(), fVar.n());
            this.f1088c = fVar;
        }
    }

    public i(a1.b bVar) {
        this.f1084c = bVar;
    }

    public f e(AbstractC0194a abstractC0194a) {
        return f(abstractC0194a, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a1.f f(d1.AbstractC0194a r7, boolean r8) {
        /*
            r6 = this;
            int r0 = r7.f4718b
            java.lang.Integer r0 = a1.o.e(r0)
            if (r0 != 0) goto La
            r0 = 0
            goto Le
        La:
            int r0 = r0.intValue()
        Le:
            java.util.List r6 = r6.g()
            r1 = 0
            if (r8 != 0) goto L1b
            b1.q r2 = r7.f4721e
            b1.q r3 = b1.q.f3890t
            if (r2 == r3) goto L7a
        L1b:
            java.util.Iterator r2 = r6.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()
            J0.f$a r3 = (J0.f.a) r3
            a1.i$a r3 = (a1.i.a) r3
            int r4 = r3.f1085c
            b1.q r5 = r7.f4721e
            int r5 = r5.f3893b
            if (r4 != r5) goto L1f
            a1.f r3 = r3.f(r7)
            if (r3 == 0) goto L1f
            return r3
        L3c:
            if (r8 != 0) goto L93
            r8 = 1
            if (r0 <= r8) goto L42
            goto L93
        L42:
            java.util.Iterator r8 = r6.iterator()
        L46:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r8.next()
            J0.f$a r0 = (J0.f.a) r0
            a1.i$a r0 = (a1.i.a) r0
            b1.q r2 = r7.f4721e
            boolean r2 = r2.a()
            if (r2 == 0) goto L67
            int r2 = r0.f1085c
            if (r2 < 0) goto L67
            a1.f r0 = r0.f(r7)
            if (r0 == 0) goto L46
            return r0
        L67:
            b1.q r2 = r7.f4721e
            boolean r2 = r2.a()
            if (r2 != 0) goto L46
            int r2 = r0.f1085c
            if (r2 >= 0) goto L46
            a1.f r0 = r0.f(r7)
            if (r0 == 0) goto L46
            return r0
        L7a:
            java.util.Iterator r6 = r6.iterator()
        L7e:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L93
            java.lang.Object r8 = r6.next()
            J0.f$a r8 = (J0.f.a) r8
            a1.i$a r8 = (a1.i.a) r8
            a1.f r8 = r8.f(r7)
            if (r8 == 0) goto L7e
            return r8
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.i.f(d1.a, boolean):a1.f");
    }

    public List g() {
        return super.d();
    }
}
