package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
abstract class l {

    private static class a implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f2728a;

        a(ByteBuffer byteBuffer) {
            this.f2728a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.l.c
        public long a() {
            return l.c(this.f2728a.getInt());
        }

        @Override // androidx.emoji2.text.l.c
        public void b(int i2) {
            ByteBuffer byteBuffer = this.f2728a;
            byteBuffer.position(byteBuffer.position() + i2);
        }

        @Override // androidx.emoji2.text.l.c
        public int c() {
            return this.f2728a.getInt();
        }

        @Override // androidx.emoji2.text.l.c
        public long getPosition() {
            return this.f2728a.position();
        }

        @Override // androidx.emoji2.text.l.c
        public int readUnsignedShort() {
            return l.d(this.f2728a.getShort());
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final long f2729a;

        /* renamed from: b, reason: collision with root package name */
        private final long f2730b;

        b(long j2, long j3) {
            this.f2729a = j2;
            this.f2730b = j3;
        }

        long a() {
            return this.f2729a;
        }
    }

    private interface c {
        long a();

        void b(int i2);

        int c();

        long getPosition();

        int readUnsignedShort();
    }

    private static b a(c cVar) throws IOException {
        long jA;
        cVar.b(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.b(6);
        int i2 = 0;
        while (true) {
            if (i2 >= unsignedShort) {
                jA = -1;
                break;
            }
            int iC = cVar.c();
            cVar.b(4);
            jA = cVar.a();
            cVar.b(4);
            if (1835365473 == iC) {
                break;
            }
            i2++;
        }
        if (jA != -1) {
            cVar.b((int) (jA - cVar.getPosition()));
            cVar.b(12);
            long jA2 = cVar.a();
            for (int i3 = 0; i3 < jA2; i3++) {
                int iC2 = cVar.c();
                long jA3 = cVar.a();
                long jA4 = cVar.a();
                if (1164798569 == iC2 || 1701669481 == iC2) {
                    return new b(jA3 + jA, jA4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static H.b b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new a(byteBufferDuplicate)).a());
        return H.b.h(byteBufferDuplicate);
    }

    static long c(int i2) {
        return i2 & 4294967295L;
    }

    static int d(short s2) {
        return s2 & 65535;
    }
}
