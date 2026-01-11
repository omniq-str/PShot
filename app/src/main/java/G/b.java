package G;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
abstract class b {
    public static boolean a(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strE = e(context, uri);
        int i2 = i(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        if ((i2 & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strE) || (i2 & 8) == 0) {
            return (TextUtils.isEmpty(strE) || (i2 & 2) == 0) ? false : true;
        }
        return true;
    }

    private static void b(AutoCloseable autoCloseable) throws Exception {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean c(Context context, Uri uri) throws Exception {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e2) {
            Log.w("DocumentFile", "Failed query: " + e2);
            return false;
        } finally {
            b(cursorQuery);
        }
    }

    public static String d(Context context, Uri uri) {
        return k(context, uri, "_display_name", null);
    }

    private static String e(Context context, Uri uri) {
        return k(context, uri, "mime_type", null);
    }

    public static String f(Context context, Uri uri) {
        String strE = e(context, uri);
        if ("vnd.android.document/directory".equals(strE)) {
            return null;
        }
        return strE;
    }

    public static long g(Context context, Uri uri) {
        return j(context, uri, "last_modified", 0L);
    }

    public static long h(Context context, Uri uri) {
        return j(context, uri, "_size", 0L);
    }

    private static int i(Context context, Uri uri, String str, int i2) {
        return (int) j(context, uri, str, i2);
    }

    private static long j(Context context, Uri uri, String str, long j2) throws Exception {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j2 : cursorQuery.getLong(0);
        } catch (Exception e2) {
            Log.w("DocumentFile", "Failed query: " + e2);
            return j2;
        } finally {
            b(cursorQuery);
        }
    }

    private static String k(Context context, Uri uri, String str, String str2) throws Exception {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception e2) {
            Log.w("DocumentFile", "Failed query: " + e2);
            return str2;
        } finally {
            b(cursorQuery);
        }
    }
}
