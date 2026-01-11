package q0;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.fragment.app.AbstractActivityC0157u;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.utils.ProShotContentProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.C0286o;
import q0.T;

/* renamed from: q0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0578o {

    /* renamed from: q0.o$a */
    public interface a {
        void a(Uri uri);
    }

    public static Uri b(AbstractActivityC0157u abstractActivityC0157u) {
        if (abstractActivityC0157u == null || !C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER") || C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI") == null || C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI") == "") {
            return null;
        }
        return ProShotContentProvider.a(c(abstractActivityC0157u).getPath());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.net.Uri c(android.content.Context r3) {
        /*
            if (r3 != 0) goto L5
            android.net.Uri r3 = android.net.Uri.EMPTY
            return r3
        L5:
            n0.T r0 = n0.C0286o.f5642m
            java.lang.String r1 = "USER_PREFS_CUSTOM_SAVE_LOCATION_URI"
            java.lang.String r0 = r0.g(r1)
            java.lang.String r1 = ""
            if (r0 != r1) goto L14
            android.net.Uri r3 = android.net.Uri.EMPTY
            return r3
        L14:
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L2c
            G.a r1 = G.a.g(r3, r0)     // Catch: java.lang.Exception -> L2a
            android.net.Uri r1 = r1.j()     // Catch: java.lang.Exception -> L2a
            r2 = 1
            java.lang.String r3 = f(r1, r2, r3)     // Catch: java.lang.Exception -> L2a
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Exception -> L2a
            goto L32
        L2a:
            r3 = move-exception
            goto L2e
        L2c:
            r3 = move-exception
            r0 = 0
        L2e:
            r3.printStackTrace()
            r3 = r0
        L32:
            if (r3 != 0) goto L36
            android.net.Uri r3 = android.net.Uri.EMPTY
        L36:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.AbstractC0578o.c(android.content.Context):android.net.Uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[PHI: r8
  0x0030: PHI (r8v5 android.database.Cursor) = (r8v3 android.database.Cursor), (r8v4 android.database.Cursor), (r8v6 android.database.Cursor) binds: [B:26:0x0041, B:28:0x0045, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L34 java.lang.SecurityException -> L36 java.lang.IllegalArgumentException -> L39
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L34 java.lang.SecurityException -> L36 java.lang.IllegalArgumentException -> L39
            if (r8 == 0) goto L2e
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L27 java.lang.SecurityException -> L2a java.lang.IllegalArgumentException -> L2c
            if (r9 == 0) goto L2e
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L27 java.lang.SecurityException -> L2a java.lang.IllegalArgumentException -> L2c
            java.lang.String r9 = r8.getString(r9)     // Catch: java.lang.Throwable -> L27 java.lang.SecurityException -> L2a java.lang.IllegalArgumentException -> L2c
            r8.close()
            return r9
        L27:
            r9 = move-exception
            r7 = r8
            goto L49
        L2a:
            r9 = move-exception
            goto L3c
        L2c:
            r9 = move-exception
            goto L42
        L2e:
            if (r8 == 0) goto L48
        L30:
            r8.close()
            goto L48
        L34:
            r9 = move-exception
            goto L49
        L36:
            r9 = move-exception
            r8 = r7
            goto L3c
        L39:
            r9 = move-exception
            r8 = r7
            goto L42
        L3c:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L27
            if (r8 == 0) goto L48
            goto L30
        L42:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L27
            if (r8 == 0) goto L48
            goto L30
        L48:
            return r7
        L49:
            if (r7 == 0) goto L4e
            r7.close()
        L4e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.AbstractC0578o.d(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.io.File e(android.net.Uri r8, boolean r9, android.content.Context r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.AbstractC0578o.e(android.net.Uri, boolean, android.content.Context):java.io.File");
    }

    public static String f(Uri uri, boolean z2, Context context) {
        File fileE = e(uri, z2, context);
        if (fileE == null) {
            return null;
        }
        return fileE.getAbsolutePath();
    }

    public static G.a g(String str, String str2, AbstractActivityC0157u abstractActivityC0157u) {
        G.a aVarB;
        if (C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER")) {
            Uri uri = Uri.parse(C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI"));
            try {
                aVarB = G.a.g(abstractActivityC0157u, uri).b("image/" + str2, str);
                if (aVarB == null) {
                    T.m.A2("Please re-assign save location", abstractActivityC0157u.getString(R.string.camera_error) + "\n0xA020\n\n" + uri.getPath(), false).x2(abstractActivityC0157u.G1(), "dialog");
                }
            } catch (IllegalArgumentException unused) {
                T.V1(abstractActivityC0157u.getString(R.string.custom_save_location_failed), abstractActivityC0157u);
                return g(str, str2, abstractActivityC0157u);
            }
        } else {
            G.a aVarE = G.a.e(new File(b(abstractActivityC0157u).getPath()));
            aVarB = aVarE.b("image/" + str2, str);
            if (aVarB == null) {
                T.m.A2("", abstractActivityC0157u.getString(R.string.camera_error) + "\n0xA020\n\n" + aVarE.j().getPath(), false).x2(abstractActivityC0157u.G1(), "dialog");
            }
        }
        return aVarB;
    }

    public static G.a h(String str, AbstractActivityC0157u abstractActivityC0157u) {
        G.a aVarB;
        if (C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER")) {
            Uri uri = Uri.parse(C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI"));
            try {
                aVarB = G.a.g(abstractActivityC0157u, uri).b("video/mp4", str);
                if (aVarB == null) {
                    T.m.A2("Please re-assign save location", abstractActivityC0157u.getString(R.string.camera_error) + "\n0xA020\n\n" + uri.getPath(), false).x2(abstractActivityC0157u.G1(), "dialog");
                }
            } catch (IllegalArgumentException unused) {
                T.V1(abstractActivityC0157u.getString(R.string.custom_save_location_failed), abstractActivityC0157u);
                return h(str, abstractActivityC0157u);
            }
        } else {
            G.a aVarE = G.a.e(new File(b(abstractActivityC0157u).getPath()));
            aVarB = aVarE.b("video/mp4", str);
            if (aVarB == null) {
                T.m.A2("", abstractActivityC0157u.getString(R.string.camera_error) + "\n0xA021\n\n" + aVarE.j().getPath(), false).x2(abstractActivityC0157u.G1(), "dialog");
            }
        }
        return aVarB;
    }

    public static String i(String str, int i2) {
        String str2;
        if (i2 > 0) {
            str2 = "_" + i2;
        } else {
            str2 = "";
        }
        return T.G0(str2 + str);
    }

    public static void j(ContentResolver contentResolver, Uri uri, Context context, final a aVar) {
        Uri uri2;
        String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
        if (strArrSplit.length < 2) {
            aVar.a(null);
            return;
        }
        String str = strArrSplit[1];
        String strSubstring = str.substring(str.lastIndexOf(47) + 1);
        String strSubstring2 = str.substring(0, str.lastIndexOf(47));
        String type = contentResolver.getType(uri);
        if (type != null && type.startsWith("image/")) {
            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            if (type == null || !type.startsWith("video/")) {
                aVar.a(null);
                return;
            }
            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        }
        Cursor cursorQuery = contentResolver.query(uri2, new String[]{"_id"}, "relative_path LIKE ? AND _display_name = ?", new String[]{strSubstring2 + "%", strSubstring}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                    cursorQuery.close();
                    aVar.a(ContentUris.withAppendedId(uri2, j2));
                    return;
                }
            } finally {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
        }
        MediaScannerConnection.scanFile(context, new String[]{"/storage/emulated/0/" + str}, new String[]{type}, new MediaScannerConnection.OnScanCompletedListener() { // from class: q0.n
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public final void onScanCompleted(String str2, Uri uri3) {
                AbstractC0578o.n(aVar, str2, uri3);
            }
        });
    }

    private static String k(Context context) {
        if (context == null) {
            return "";
        }
        String strG = C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI");
        return (!C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER") || strG == null || strG == "") ? "" : strG;
    }

    public static Uri l(Context context) {
        return Uri.parse(k(context));
    }

    public static boolean m(ArrayList arrayList, ArrayList arrayList2, String str) {
        boolean z2 = true;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((G.a) it.next()).h().equals(str)) {
                        return true;
                    }
                }
                synchronized (arrayList2) {
                    try {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (((G.a) it2.next()).h().equals(str)) {
                                return true;
                            }
                        }
                        try {
                            List list = C0286o.n1;
                            if (list != null) {
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    if (((Object[]) it3.next())[1].equals(str)) {
                                        break;
                                    }
                                }
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            return z2;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return false;
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(a aVar, String str, Uri uri) {
        if (uri != null) {
            aVar.a(uri);
        } else {
            aVar.a(null);
        }
    }
}
