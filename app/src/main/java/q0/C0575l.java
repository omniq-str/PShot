package q0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.CursorLoader;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import n0.C0280i;
import n0.C0286o;

/* renamed from: q0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0575l extends CursorLoader {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f7125a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentResolver f7126b;

    public C0575l(Context context, Uri uri) {
        super(context);
        this.f7125a = uri;
        this.f7126b = context.getContentResolver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(Object[] objArr, Object[] objArr2) {
        return Long.compare(((Long) objArr2[4]).longValue(), ((Long) objArr[4]).longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ A.d e(long j2, String str, ContentResolver contentResolver, Uri uri, String str2, int i2) throws IOException {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd'T'HHmmss", locale);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str.startsWith("image/")) {
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        J.a aVar = new J.a(inputStreamOpenInputStream);
                        String strF = aVar.f("DateTimeOriginal");
                        if (strF == null) {
                            strF = aVar.f("DateTime");
                        }
                        j2 = simpleDateFormat.parse(strF).getTime();
                    } finally {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } catch (Exception e2) {
                Log.e("MetadataFail", "Image " + str2 + ": " + e2.getMessage());
            }
        } else if (str.startsWith("video/")) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(5);
                            if (strExtractMetadata != null && !strExtractMetadata.isEmpty()) {
                                if (strExtractMetadata.endsWith("Z")) {
                                    long time = simpleDateFormat2.parse(strExtractMetadata.substring(0, strExtractMetadata.length() - 1)).getTime() - TimeZone.getDefault().getRawOffset();
                                    if (time <= jCurrentTimeMillis) {
                                        j2 = time;
                                    }
                                } else {
                                    long time2 = simpleDateFormat2.parse(strExtractMetadata).getTime();
                                    if (time2 <= jCurrentTimeMillis) {
                                        j2 = time2;
                                    }
                                }
                            }
                        } finally {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                } catch (Exception e3) {
                    Log.e("MetadataFail", "Video " + str2 + ": " + e3.getMessage());
                }
                mediaMetadataRetriever.release();
            } catch (Throwable th3) {
                mediaMetadataRetriever.release();
                throw th3;
            }
        }
        return new A.d(Integer.valueOf(i2), new A.d(str2, Long.valueOf(j2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(String[] strArr, Object[] objArr, Object[] objArr2) {
        int iCompare = Long.compare(((Long) objArr2[strArr.length - 1]).longValue(), ((Long) objArr[strArr.length - 1]).longValue());
        if (iCompare != 0) {
            return iCompare;
        }
        return Long.compare(((Long) objArr2[4]).longValue(), ((Long) objArr[4]).longValue());
    }

    public static Cursor g(final ContentResolver contentResolver, Uri uri) {
        Date date = new Date();
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        final String[] strArr = {"document_id", "_display_name", "mime_type", "_size", "last_modified", "date_added"};
        ArrayList arrayList = new ArrayList();
        synchronized (C0286o.o1) {
            try {
                char c2 = 0;
                if (C0286o.n1 != null) {
                    arrayList = new ArrayList(C0286o.n1);
                } else {
                    Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, strArr, null, null, null);
                    if (cursorQuery == null) {
                        return null;
                    }
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        if (string != null && (string.startsWith("image/") || string.startsWith("video/"))) {
                            if (!"vnd.android.document/directory".equals(string) && (string2 == null || !string2.startsWith(".trashed"))) {
                                if (cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size")) >= 512) {
                                    Object[] objArr = new Object[6];
                                    for (int i2 = 0; i2 < 5; i2++) {
                                        if (strArr[i2].equals("_size") || strArr[i2].equals("last_modified")) {
                                            objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else {
                                            objArr[i2] = cursorQuery.getString(i2);
                                        }
                                    }
                                    objArr[5] = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("last_modified")));
                                    arrayList.add(objArr);
                                }
                            }
                        }
                    }
                    cursorQuery.close();
                    arrayList.sort(new Comparator() { // from class: q0.i
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return C0575l.d((Object[]) obj, (Object[]) obj2);
                        }
                    });
                    C0286o.n1 = new ArrayList(arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < Math.min(arrayList.size(), C0280i.j() - C0280i.k()); i3++) {
                    arrayList2.add((Object[]) arrayList.get(i3));
                }
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                while (i4 < arrayList2.size()) {
                    try {
                        Object[] objArr2 = (Object[]) arrayList2.get(i4);
                        final String str = (String) objArr2[c2];
                        final String str2 = (String) objArr2[2];
                        final long jLongValue = ((Long) objArr2[4]).longValue();
                        HashMap map = C0286o.p1;
                        C0286o.g gVar = (C0286o.g) map.get(str);
                        if (gVar != null) {
                            if (gVar.f5698b != jLongValue) {
                                gVar.f5698b = jLongValue;
                                map.replace(str, gVar);
                            }
                            ((Object[]) arrayList2.get(i4))[5] = Long.valueOf(gVar.f5697a);
                        } else {
                            final Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, str);
                            final int i5 = i4;
                            arrayList3.add(executorServiceNewFixedThreadPool.submit(new Callable() { // from class: q0.j
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return C0575l.e(jLongValue, str2, contentResolver, uriBuildDocumentUriUsingTree, str, i5);
                                }
                            }));
                        }
                        i4++;
                        c2 = 0;
                    } finally {
                        executorServiceNewFixedThreadPool.shutdown();
                    }
                }
                try {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        A.d dVar = (A.d) ((Future) it.next()).get(15L, TimeUnit.SECONDS);
                        if (dVar != null) {
                            int iIntValue = ((Integer) dVar.f0a).intValue();
                            Object obj = dVar.f1b;
                            String str3 = (String) ((A.d) obj).f0a;
                            Long l2 = (Long) ((A.d) obj).f1b;
                            long jLongValue2 = l2.longValue();
                            long jLongValue3 = ((Long) ((Object[]) arrayList2.get(iIntValue))[4]).longValue();
                            ((Object[]) arrayList2.get(iIntValue))[5] = l2;
                            HashMap map2 = C0286o.p1;
                            synchronized (map2) {
                                map2.put(str3, new C0286o.g(jLongValue2, jLongValue3));
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e("FutureCollect", "Failed: " + e2.getMessage());
                }
                arrayList2.sort(new Comparator() { // from class: q0.k
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return C0575l.f(strArr, (Object[]) obj2, (Object[]) obj3);
                    }
                });
                MatrixCursor matrixCursor = new MatrixCursor(strArr);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    matrixCursor.addRow((Object[]) it2.next());
                }
                matrixCursor.moveToPosition(-1);
                C0286o.m1 = new Date().getTime() - date.getTime();
                return matrixCursor;
            } finally {
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.content.CursorLoader, android.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        return new C0580q(g(this.f7126b, this.f7125a));
    }
}
