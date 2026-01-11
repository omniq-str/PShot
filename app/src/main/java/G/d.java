package G;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* loaded from: classes.dex */
class d extends a {

    /* renamed from: b, reason: collision with root package name */
    private Context f223b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f224c;

    d(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f223b = context;
        this.f224c = uri;
    }

    @Override // G.a
    public boolean a() {
        return b.a(this.f223b, this.f224c);
    }

    @Override // G.a
    public a b(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // G.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f223b.getContentResolver(), this.f224c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // G.a
    public boolean d() {
        return b.c(this.f223b, this.f224c);
    }

    @Override // G.a
    public String h() {
        return b.d(this.f223b, this.f224c);
    }

    @Override // G.a
    public String i() {
        return b.f(this.f223b, this.f224c);
    }

    @Override // G.a
    public Uri j() {
        return this.f224c;
    }

    @Override // G.a
    public long k() {
        return b.g(this.f223b, this.f224c);
    }

    @Override // G.a
    public long l() {
        return b.h(this.f223b, this.f224c);
    }
}
