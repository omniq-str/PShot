package D;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final b f188a;

    private static final class a implements b {

        /* renamed from: a, reason: collision with root package name */
        final InputContentInfo f189a;

        a(Object obj) {
            this.f189a = (InputContentInfo) obj;
        }

        @Override // D.d.b
        public void a() {
            this.f189a.requestPermission();
        }

        @Override // D.d.b
        public Uri b() {
            return this.f189a.getLinkUri();
        }

        @Override // D.d.b
        public ClipDescription c() {
            return this.f189a.getDescription();
        }

        @Override // D.d.b
        public Object d() {
            return this.f189a;
        }

        @Override // D.d.b
        public Uri e() {
            return this.f189a.getContentUri();
        }
    }

    private interface b {
        void a();

        Uri b();

        ClipDescription c();

        Object d();

        Uri e();
    }

    private d(b bVar) {
        this.f188a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f188a.e();
    }

    public ClipDescription b() {
        return this.f188a.c();
    }

    public Uri c() {
        return this.f188a.b();
    }

    public void d() {
        this.f188a.a();
    }

    public Object e() {
        return this.f188a.d();
    }
}
