package n0;

import android.app.LoaderManager;
import android.content.Loader;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.util.Log;
import android.util.Size;
import androidx.fragment.app.Fragment;
import com.riseupgames.proshot2.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.function.Predicate;
import p0.C0389b0;
import q0.AbstractC0578o;
import q0.C0575l;
import q0.T;

/* renamed from: n0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0280i implements LoaderManager.LoaderCallbacks {

    /* renamed from: d, reason: collision with root package name */
    private static int f5538d = 50;

    /* renamed from: e, reason: collision with root package name */
    private static int f5539e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static C0280i f5540f = null;

    /* renamed from: g, reason: collision with root package name */
    public static E.d f5541g = null;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f5542h = false;

    /* renamed from: i, reason: collision with root package name */
    private static HashMap f5543i = null;

    /* renamed from: j, reason: collision with root package name */
    private static int f5544j = 0;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f5545k = false;

    /* renamed from: l, reason: collision with root package name */
    private static String f5546l = "";

    /* renamed from: m, reason: collision with root package name */
    private static Bitmap f5547m;

    /* renamed from: n, reason: collision with root package name */
    private static ExecutorService f5548n = Executors.newFixedThreadPool(4);

    /* renamed from: o, reason: collision with root package name */
    private static Future f5549o;

    /* renamed from: a, reason: collision with root package name */
    private a f5550a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.c f5551b = null;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap f5552c = new ConcurrentHashMap();

    /* renamed from: n0.i$a */
    public interface a {
        void I(String str);

        void M0();
    }

    public C0280i() {
        f5543i = new HashMap();
    }

    public static void B() {
        f5539e = 2;
    }

    private void C(Cursor cursor) {
        f5545k = false;
        if (this.f5551b == null || cursor == null || !cursor.moveToFirst() || cursor.isClosed()) {
            f5545k = false;
            f5547m = null;
            this.f5550a.I("");
            return;
        }
        final String string = cursor.getString(cursor.getColumnIndexOrThrow("_id"));
        final Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(AbstractC0578o.l(this.f5551b), string);
        if (string.equals(f5546l)) {
            return;
        }
        f5546l = string;
        final int i2 = cursor.getString(cursor.getColumnIndexOrThrow("mime_type")).contains("video/") ? 2 : 1;
        Future future = f5549o;
        if (future != null && !future.isDone()) {
            f5549o.cancel(true);
        }
        f5549o = f5548n.submit(new Runnable() { // from class: n0.d
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.f5530a.w(i2, string, uriBuildDocumentUriUsingTree);
            }
        });
    }

    public static void D() {
        int i2 = f5539e + 1;
        f5539e = i2;
        if (i2 > j()) {
            f5539e = j();
        }
    }

    public static void E() {
        f5539e--;
    }

    public static int j() {
        return f5538d + 2;
    }

    public static int k() {
        return 2;
    }

    public static C0280i l() {
        if (f5540f == null) {
            f5540f = new C0280i();
        }
        return f5540f;
    }

    public static int m() {
        return f5539e;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x001d -> B:29:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap p(java.io.FileDescriptor r8) throws java.lang.Throwable {
        /*
            r7 = this;
            r7 = 1
            n0.C0280i.f5545k = r7
            r7 = 0
            android.media.MediaMetadataRetriever r6 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            r6.<init>()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            r6.setDataSource(r8)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r4 = 480(0x1e0, float:6.73E-43)
            r5 = 360(0x168, float:5.04E-43)
            r1 = 750(0x2ee, double:3.705E-321)
            r3 = 2
            r0 = r6
            android.graphics.Bitmap r7 = r0.getScaledFrameAtTime(r1, r3, r4, r5)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r6.release()     // Catch: java.io.IOException -> L1c
            goto L33
        L1c:
            r8 = move-exception
            r8.printStackTrace()
            goto L33
        L21:
            r7 = move-exception
            goto L34
        L23:
            r8 = move-exception
            goto L2b
        L25:
            r8 = move-exception
            r6 = r7
            r7 = r8
            goto L34
        L29:
            r8 = move-exception
            r6 = r7
        L2b:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L21
            if (r6 == 0) goto L33
            r6.release()     // Catch: java.io.IOException -> L1c
        L33:
            return r7
        L34:
            if (r6 == 0) goto L3e
            r6.release()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r8 = move-exception
            r8.printStackTrace()
        L3e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.C0280i.p(java.io.FileDescriptor):android.graphics.Bitmap");
    }

    private void q(Object obj) {
        Fragment fragmentM0;
        try {
            ((Cursor) obj).setNotificationUri(this.f5551b.getContentResolver(), AbstractC0578o.b(this.f5551b));
            f5541g.j((Cursor) obj);
            boolean zG4 = false;
            if (obj != null) {
                f5544j = ((Cursor) obj).getCount();
            } else {
                f5544j = 0;
            }
            f5542h = true;
            androidx.appcompat.app.c cVar = this.f5551b;
            if (cVar != null && (fragmentM0 = cVar.G1().m0("ViewfinderFragmentTag")) != null) {
                zG4 = ((C0389b0) fragmentM0).G4();
            }
            if (!zG4) {
                try {
                    C((Cursor) obj);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f5550a.M0();
        } catch (Exception unused) {
            new Handler().post(new Runnable() { // from class: n0.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5527a.t();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object s(String str) {
        return new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        T.m.A2("", this.f5551b.getString(R.string.storage_permission_error) + "\n0xA211", false).x2(this.f5551b.G1(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i2) {
        f5542h = false;
        this.f5551b.getLoaderManager().destroyLoader(i2);
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Uri uri, String str) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f5551b.getContentResolver().openFileDescriptor(uri, "r");
            try {
                f5547m = p(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                this.f5550a.I(str);
                parcelFileDescriptorOpenFileDescriptor.close();
            } finally {
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(int i2, final String str, final Uri uri) throws IOException {
        try {
            if (Thread.interrupted()) {
                return;
            }
            if (i2 == 1) {
                Size size = new Size(256, 256);
                J.a aVarI = l().i(AbstractC0578o.l(this.f5551b), str, true, false);
                f5547m = q0.T.I1(this.f5551b, uri, size, aVarI != null ? aVarI.g("Orientation", 0) : 0, true);
            } else if (i2 == 2) {
                f5545k = true;
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f5551b.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    Bitmap bitmapP = p(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    f5547m = bitmapP;
                    if (bitmapP == null) {
                        this.f5551b.runOnUiThread(new Runnable() { // from class: n0.e
                            @Override // java.lang.Runnable
                            public final void run() throws IOException {
                                this.f5534a.v(uri, str);
                            }
                        });
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return;
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } finally {
                }
            }
            if (Thread.interrupted()) {
                return;
            }
            this.f5550a.I(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean x(String str, Object[] objArr) {
        return str.equals(objArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int y(Object[] objArr, Object[] objArr2) {
        return Long.compare(((Long) objArr2[4]).longValue(), ((Long) objArr[4]).longValue());
    }

    public void A() {
        Cursor cursorC = f5541g.c();
        if (cursorC != null) {
            C(cursorC);
        }
    }

    public void F(G.a aVar, boolean z2) {
        synchronized (C0286o.o1) {
            if (C0286o.n1 == null) {
                return;
            }
            try {
                final String documentId = DocumentsContract.getDocumentId(aVar.j());
                if (!z2) {
                    C0286o.n1.removeIf(new Predicate() { // from class: n0.g
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return C0280i.x(documentId, (Object[]) obj);
                        }
                    });
                    C0286o.p1.remove(documentId);
                    return;
                }
                Object[] objArr = {documentId, aVar.h(), aVar.i(), Long.valueOf(aVar.l()), Long.valueOf(aVar.k()), Long.valueOf(aVar.k())};
                List list = C0286o.n1;
                if (list != null) {
                    list.add(objArr);
                    C0286o.n1.sort(new Comparator() { // from class: n0.h
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return C0280i.y((Object[]) obj, (Object[]) obj2);
                        }
                    });
                }
            } catch (IllegalArgumentException e2) {
                Log.w("CacheUpdate", "Invalid SAF Uri for file: " + aVar.h(), e2);
            }
        }
    }

    public boolean h() {
        return f5542h;
    }

    /* JADX WARN: Finally extract failed */
    public J.a i(Uri uri, String str, boolean z2, boolean z3) {
        boolean z4;
        if (this.f5551b == null) {
            return null;
        }
        try {
            synchronized (this.f5552c.computeIfAbsent(uri.toString() + ":" + str, new Function() { // from class: n0.f
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return C0280i.s((String) obj);
                }
            })) {
                try {
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, str);
                    J.a aVar = (J.a) f5543i.get(uriBuildDocumentUriUsingTree.toString());
                    if (aVar != null && !z3) {
                        return aVar;
                    }
                    InputStream inputStreamOpenInputStream = this.f5551b.getContentResolver().openInputStream(uriBuildDocumentUriUsingTree);
                    if (inputStreamOpenInputStream != null) {
                        aVar = new J.a(inputStreamOpenInputStream);
                    }
                    if (str.toUpperCase().contains(".DNG")) {
                        if (z2 && aVar.g("Orientation", -1) > 0) {
                            return aVar;
                        }
                        InputStream inputStreamOpenInputStream2 = this.f5551b.getContentResolver().openInputStream(uriBuildDocumentUriUsingTree);
                        if (inputStreamOpenInputStream2 != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i2 = inputStreamOpenInputStream2.read(bArr);
                                    z4 = false;
                                    if (i2 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                                J0.f fVarE = I0.h.e(byteArrayOutputStream.toByteArray());
                                if (fVarE instanceof a1.i) {
                                    a1.i iVar = (a1.i) fVarE;
                                    a1.f fVarE2 = iVar.e(b1.s.f3973q);
                                    if (fVarE2 != null) {
                                        aVar.P("Orientation", Integer.valueOf(fVarE2.i()).toString());
                                    }
                                    a1.f fVarE3 = iVar.e(b1.f.f3683j0);
                                    if (fVarE3 == null) {
                                        fVarE3 = iVar.e(b1.f.f3714z);
                                    } else {
                                        z4 = true;
                                    }
                                    if (fVarE3 != null) {
                                        try {
                                            double dDoubleValue = ((J0.g) fVarE3.m()).doubleValue();
                                            if (z4) {
                                                dDoubleValue = Math.pow(2.0d, dDoubleValue / 2.0d);
                                            }
                                            aVar.P("FNumber", "" + dDoubleValue);
                                        } catch (Exception unused) {
                                        }
                                    }
                                    a1.f fVarE4 = iVar.e(b1.f.f3657a0);
                                    if (fVarE4 != null) {
                                        aVar.P("ISOSpeed", fVarE4.n());
                                    }
                                    a1.f fVarE5 = iVar.e(b1.f.f3681i0);
                                    if (fVarE5 == null) {
                                        fVarE5 = iVar.e(b1.f.x1);
                                    }
                                    if (fVarE5 != null) {
                                        aVar.P("ExposureTime", fVarE5.n());
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    inputStreamOpenInputStream2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                    }
                    if (aVar == null) {
                        return null;
                    }
                    if (f5543i.containsKey(uriBuildDocumentUriUsingTree.toString())) {
                        f5543i.replace(uriBuildDocumentUriUsingTree.toString(), aVar);
                    } else {
                        f5543i.put(uriBuildDocumentUriUsingTree.toString(), aVar);
                    }
                    return (J.a) f5543i.get(uriBuildDocumentUriUsingTree.toString());
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (IOException unused2) {
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public Bitmap n() {
        return f5547m;
    }

    public int o() {
        return f5544j;
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(final int i2, Bundle bundle) {
        if (this.f5551b == null) {
            new Handler().postDelayed(new Runnable() { // from class: n0.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5528a.u(i2);
                }
            }, 1000L);
        }
        try {
            G.a aVarG = G.a.g(this.f5551b, AbstractC0578o.l(this.f5551b));
            if (aVarG == null || !aVarG.d()) {
                return null;
            }
            return new C0575l(this.f5551b, aVarG.j());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Object obj) {
        q(obj);
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
        f5544j = 0;
        f5547m = null;
        f5546l = "";
        f5545k = false;
        f5541g.j(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r(androidx.appcompat.app.c cVar) {
        this.f5551b = cVar;
        if (cVar instanceof a) {
            this.f5550a = (a) cVar;
            f5541g = new E.d(this.f5551b, android.R.layout.simple_list_item_2, null, new String[]{"mime_type", "_id"}, new int[]{android.R.id.text1, android.R.id.text2}, 0);
            z();
        } else {
            throw new RuntimeException(cVar.toString() + " must implement OnFragmentInteractionListener");
        }
    }

    public void z() {
        f5544j = 0;
        f5546l = "";
        f5545k = false;
        if (f5542h) {
            this.f5551b.getLoaderManager().restartLoader(0, null, this);
        } else {
            this.f5551b.getLoaderManager().initLoader(0, null, this);
        }
        f5542h = false;
    }
}
