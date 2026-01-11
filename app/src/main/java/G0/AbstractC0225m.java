package g0;

import e0.AbstractC0206f;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* renamed from: g0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0225m {
    public static void a(AbstractC0206f abstractC0206f, m0.c cVar) {
        h0.m.f4993V.d(cVar, abstractC0206f);
    }

    public static Writer b(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* renamed from: g0.m$b */
    private static final class b extends Writer {

        /* renamed from: a, reason: collision with root package name */
        private final Appendable f4866a;

        /* renamed from: b, reason: collision with root package name */
        private final a f4867b = new a();

        /* renamed from: g0.m$b$a */
        private static class a implements CharSequence {

            /* renamed from: a, reason: collision with root package name */
            private char[] f4868a;

            /* renamed from: b, reason: collision with root package name */
            private String f4869b;

            private a() {
            }

            void a(char[] cArr) {
                this.f4868a = cArr;
                this.f4869b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i2) {
                return this.f4868a[i2];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f4868a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i2, int i3) {
                return new String(this.f4868a, i2, i3 - i2);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f4869b == null) {
                    this.f4869b = new String(this.f4868a);
                }
                return this.f4869b;
            }
        }

        b(Appendable appendable) {
            this.f4866a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i2, int i3) throws IOException {
            this.f4867b.a(cArr);
            this.f4866a.append(this.f4867b, i2, i3 + i2);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f4866a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i2) throws IOException {
            this.f4866a.append((char) i2);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i2, int i3) throws IOException {
            this.f4866a.append(charSequence, i2, i3);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i2, int i3) throws IOException {
            Objects.requireNonNull(str);
            this.f4866a.append(str, i2, i3 + i2);
        }
    }
}
