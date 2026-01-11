package B;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* renamed from: B.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0075d {

    /* renamed from: a, reason: collision with root package name */
    private final f f71a;

    /* renamed from: B.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final c f72a;

        public a(ClipData clipData, int i2) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f72a = new b(clipData, i2);
            } else {
                this.f72a = new C0002d(clipData, i2);
            }
        }

        public C0075d a() {
            return this.f72a.a();
        }

        public a b(Bundle bundle) {
            this.f72a.setExtras(bundle);
            return this;
        }

        public a c(int i2) {
            this.f72a.c(i2);
            return this;
        }

        public a d(Uri uri) {
            this.f72a.b(uri);
            return this;
        }
    }

    /* renamed from: B.d$b */
    private static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f73a;

        b(ClipData clipData, int i2) {
            this.f73a = AbstractC0078g.a(clipData, i2);
        }

        @Override // B.C0075d.c
        public C0075d a() {
            return new C0075d(new e(this.f73a.build()));
        }

        @Override // B.C0075d.c
        public void b(Uri uri) {
            this.f73a.setLinkUri(uri);
        }

        @Override // B.C0075d.c
        public void c(int i2) {
            this.f73a.setFlags(i2);
        }

        @Override // B.C0075d.c
        public void setExtras(Bundle bundle) {
            this.f73a.setExtras(bundle);
        }
    }

    /* renamed from: B.d$c */
    private interface c {
        C0075d a();

        void b(Uri uri);

        void c(int i2);

        void setExtras(Bundle bundle);
    }

    /* renamed from: B.d$d, reason: collision with other inner class name */
    private static final class C0002d implements c {

        /* renamed from: a, reason: collision with root package name */
        ClipData f74a;

        /* renamed from: b, reason: collision with root package name */
        int f75b;

        /* renamed from: c, reason: collision with root package name */
        int f76c;

        /* renamed from: d, reason: collision with root package name */
        Uri f77d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f78e;

        C0002d(ClipData clipData, int i2) {
            this.f74a = clipData;
            this.f75b = i2;
        }

        @Override // B.C0075d.c
        public C0075d a() {
            return new C0075d(new g(this));
        }

        @Override // B.C0075d.c
        public void b(Uri uri) {
            this.f77d = uri;
        }

        @Override // B.C0075d.c
        public void c(int i2) {
            this.f76c = i2;
        }

        @Override // B.C0075d.c
        public void setExtras(Bundle bundle) {
            this.f78e = bundle;
        }
    }

    /* renamed from: B.d$e */
    private static final class e implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ContentInfo f79a;

        e(ContentInfo contentInfo) {
            this.f79a = AbstractC0074c.a(A.e.f(contentInfo));
        }

        @Override // B.C0075d.f
        public ClipData a() {
            return this.f79a.getClip();
        }

        @Override // B.C0075d.f
        public int b() {
            return this.f79a.getFlags();
        }

        @Override // B.C0075d.f
        public ContentInfo c() {
            return this.f79a;
        }

        @Override // B.C0075d.f
        public int d() {
            return this.f79a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f79a + "}";
        }
    }

    /* renamed from: B.d$f */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    /* renamed from: B.d$g */
    private static final class g implements f {

        /* renamed from: a, reason: collision with root package name */
        private final ClipData f80a;

        /* renamed from: b, reason: collision with root package name */
        private final int f81b;

        /* renamed from: c, reason: collision with root package name */
        private final int f82c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f83d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f84e;

        g(C0002d c0002d) {
            this.f80a = (ClipData) A.e.f(c0002d.f74a);
            this.f81b = A.e.b(c0002d.f75b, 0, 5, "source");
            this.f82c = A.e.e(c0002d.f76c, 1);
            this.f83d = c0002d.f77d;
            this.f84e = c0002d.f78e;
        }

        @Override // B.C0075d.f
        public ClipData a() {
            return this.f80a;
        }

        @Override // B.C0075d.f
        public int b() {
            return this.f82c;
        }

        @Override // B.C0075d.f
        public ContentInfo c() {
            return null;
        }

        @Override // B.C0075d.f
        public int d() {
            return this.f81b;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f80a.getDescription());
            sb.append(", source=");
            sb.append(C0075d.e(this.f81b));
            sb.append(", flags=");
            sb.append(C0075d.a(this.f82c));
            if (this.f83d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f83d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f84e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C0075d(f fVar) {
        this.f71a = fVar;
    }

    static String a(int i2) {
        return (i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2);
    }

    static String e(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? String.valueOf(i2) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static C0075d g(ContentInfo contentInfo) {
        return new C0075d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f71a.a();
    }

    public int c() {
        return this.f71a.b();
    }

    public int d() {
        return this.f71a.d();
    }

    public ContentInfo f() {
        ContentInfo contentInfoC = this.f71a.c();
        Objects.requireNonNull(contentInfoC);
        return AbstractC0074c.a(contentInfoC);
    }

    public String toString() {
        return this.f71a.toString();
    }
}
