package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f3324a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f3325b;

    /* renamed from: c, reason: collision with root package name */
    private final i.c f3326c;

    /* renamed from: e, reason: collision with root package name */
    private final File f3328e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3329f;

    /* renamed from: g, reason: collision with root package name */
    private final String f3330g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3331h;

    /* renamed from: j, reason: collision with root package name */
    private d[] f3333j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f3334k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3332i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f3327d = d();

    public c(AssetManager assetManager, Executor executor, i.c cVar, String str, String str2, String str3, File file) {
        this.f3324a = assetManager;
        this.f3325b = executor;
        this.f3326c = cVar;
        this.f3329f = str;
        this.f3330g = str2;
        this.f3331h = str3;
        this.f3328e = file;
    }

    private c b(d[] dVarArr, byte[] bArr) throws IOException {
        InputStream inputStreamH;
        try {
            inputStreamH = h(this.f3324a, this.f3331h);
        } catch (FileNotFoundException e2) {
            this.f3326c.b(9, e2);
        } catch (IOException e3) {
            this.f3326c.b(7, e3);
        } catch (IllegalStateException e4) {
            this.f3333j = null;
            this.f3326c.b(8, e4);
        }
        if (inputStreamH == null) {
            if (inputStreamH != null) {
                inputStreamH.close();
            }
            return null;
        }
        try {
            this.f3333j = n.q(inputStreamH, n.o(inputStreamH, n.f3362b), bArr, dVarArr);
            inputStreamH.close();
            return this;
        } catch (Throwable th) {
            try {
                inputStreamH.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f3332i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 34) {
            return null;
        }
        switch (i2) {
        }
        return null;
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return h(assetManager, this.f3330g);
        } catch (FileNotFoundException e2) {
            this.f3326c.b(6, e2);
            return null;
        } catch (IOException e3) {
            this.f3326c.b(7, e3);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(int i2, Object obj) {
        this.f3326c.b(i2, obj);
    }

    private InputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f3326c.a(5, null);
            }
            return null;
        }
    }

    private d[] j(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    try {
                        d[] dVarArrW = n.w(inputStream, n.o(inputStream, n.f3361a), this.f3329f);
                        try {
                            inputStream.close();
                            return dVarArrW;
                        } catch (IOException e2) {
                            this.f3326c.b(7, e2);
                            return dVarArrW;
                        }
                    } catch (IOException e3) {
                        this.f3326c.b(7, e3);
                        inputStream.close();
                        return null;
                    }
                } catch (IllegalStateException e4) {
                    this.f3326c.b(8, e4);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e5) {
                this.f3326c.b(7, e5);
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e6) {
                this.f3326c.b(7, e6);
            }
            throw th;
        }
    }

    private static boolean k() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 34) {
            return false;
        }
        switch (i2) {
        }
        return false;
    }

    private void l(final int i2, final Object obj) {
        this.f3325b.execute(new Runnable() { // from class: androidx.profileinstaller.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f3321a.g(i2, obj);
            }
        });
    }

    public boolean e() throws IOException {
        if (this.f3327d == null) {
            l(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f3328e.exists()) {
            try {
                this.f3328e.createNewFile();
            } catch (IOException unused) {
                l(4, null);
                return false;
            }
        } else if (!this.f3328e.canWrite()) {
            l(4, null);
            return false;
        }
        this.f3332i = true;
        return true;
    }

    public c i() {
        c cVarB;
        c();
        if (this.f3327d == null) {
            return this;
        }
        InputStream inputStreamF = f(this.f3324a);
        if (inputStreamF != null) {
            this.f3333j = j(inputStreamF);
        }
        d[] dVarArr = this.f3333j;
        return (dVarArr == null || !k() || (cVarB = b(dVarArr, this.f3327d)) == null) ? this : cVarB;
    }

    public c m() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        d[] dVarArr = this.f3333j;
        byte[] bArr = this.f3327d;
        if (dVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e2) {
                this.f3326c.b(7, e2);
            } catch (IllegalStateException e3) {
                this.f3326c.b(8, e3);
            }
            try {
                n.E(byteArrayOutputStream, bArr);
                if (!n.B(byteArrayOutputStream, bArr, dVarArr)) {
                    this.f3326c.b(5, null);
                    this.f3333j = null;
                    byteArrayOutputStream.close();
                    return this;
                }
                this.f3334k = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                this.f3333j = null;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return this;
    }

    public boolean n() {
        byte[] bArr = this.f3334k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f3328e);
                    try {
                        e.l(byteArrayInputStream, fileOutputStream);
                        l(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                l(6, e2);
                return false;
            } catch (IOException e3) {
                l(7, e3);
                return false;
            }
        } finally {
            this.f3334k = null;
            this.f3333j = null;
        }
    }
}
