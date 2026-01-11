package G;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
class c extends a {

    /* renamed from: b, reason: collision with root package name */
    private File f222b;

    c(a aVar, File file) {
        super(aVar);
        this.f222b = file;
    }

    private static boolean m(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zM = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zM &= m(file2);
                }
                if (!file2.delete()) {
                    Log.w("DocumentFile", "Failed to delete " + file2);
                    zM = false;
                }
            }
        }
        return zM;
    }

    private static String n(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // G.a
    public boolean a() {
        return this.f222b.canWrite();
    }

    @Override // G.a
    public a b(String str, String str2) throws IOException {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f222b, str2);
        try {
            file.createNewFile();
            return new c(this, file);
        } catch (IOException e2) {
            Log.w("DocumentFile", "Failed to createFile: " + e2);
            return null;
        }
    }

    @Override // G.a
    public boolean c() {
        m(this.f222b);
        return this.f222b.delete();
    }

    @Override // G.a
    public boolean d() {
        return this.f222b.exists();
    }

    @Override // G.a
    public String h() {
        return this.f222b.getName();
    }

    @Override // G.a
    public String i() {
        if (this.f222b.isDirectory()) {
            return null;
        }
        return n(this.f222b.getName());
    }

    @Override // G.a
    public Uri j() {
        return Uri.fromFile(this.f222b);
    }

    @Override // G.a
    public long k() {
        return this.f222b.lastModified();
    }

    @Override // G.a
    public long l() {
        return this.f222b.length();
    }
}
