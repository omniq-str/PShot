package G;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* loaded from: classes.dex */
class e extends a {

    /* renamed from: b, reason: collision with root package name */
    private Context f225b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f226c;

    e(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f225b = context;
        this.f226c = uri;
    }

    private static Uri m(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // G.a
    public boolean a() {
        return b.a(this.f225b, this.f226c);
    }

    @Override // G.a
    public a b(String str, String str2) {
        Uri uriM = m(this.f225b, this.f226c, str, str2);
        if (uriM != null) {
            return new e(this, this.f225b, uriM);
        }
        return null;
    }

    @Override // G.a
    public boolean c() {
        try {
            return DocumentsContract.deleteDocument(this.f225b.getContentResolver(), this.f226c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // G.a
    public boolean d() {
        return b.c(this.f225b, this.f226c);
    }

    @Override // G.a
    public String h() {
        return b.d(this.f225b, this.f226c);
    }

    @Override // G.a
    public String i() {
        return b.f(this.f225b, this.f226c);
    }

    @Override // G.a
    public Uri j() {
        return this.f226c;
    }

    @Override // G.a
    public long k() {
        return b.g(this.f225b, this.f226c);
    }

    @Override // G.a
    public long l() {
        return b.h(this.f225b, this.f226c);
    }
}
