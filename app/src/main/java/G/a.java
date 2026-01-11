package G;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final a f221a;

    a(a aVar) {
        this.f221a = aVar;
    }

    public static a e(File file) {
        return new c(null, file);
    }

    public static a f(Context context, Uri uri) {
        return new d(null, context, uri);
    }

    public static a g(Context context, Uri uri) {
        return new e(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public abstract boolean a();

    public abstract a b(String str, String str2);

    public abstract boolean c();

    public abstract boolean d();

    public abstract String h();

    public abstract String i();

    public abstract Uri j();

    public abstract long k();

    public abstract long l();
}
