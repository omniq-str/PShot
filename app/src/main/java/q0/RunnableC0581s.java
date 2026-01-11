package q0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.DngCreator;
import android.location.Location;
import android.media.ExifInterface;
import android.media.Image;
import android.media.ThumbnailUtils;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.Script;
import android.renderscript.Type;
import androidx.fragment.app.AbstractActivityC0157u;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import n0.C0286o;
import n0.C0290t;
import p0.C0389b0;
import q0.T;

/* renamed from: q0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class RunnableC0581s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Image f7159a;

    /* renamed from: b, reason: collision with root package name */
    private Bitmap f7160b;

    /* renamed from: c, reason: collision with root package name */
    private G.a f7161c;

    /* renamed from: d, reason: collision with root package name */
    private C0389b0 f7162d;

    /* renamed from: e, reason: collision with root package name */
    private int f7163e;

    /* renamed from: f, reason: collision with root package name */
    private int f7164f;

    /* renamed from: h, reason: collision with root package name */
    private Location f7166h;

    /* renamed from: i, reason: collision with root package name */
    private int f7167i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7168j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7169k;

    /* renamed from: l, reason: collision with root package name */
    CameraCharacteristics f7170l;

    /* renamed from: m, reason: collision with root package name */
    T.l f7171m;

    /* renamed from: g, reason: collision with root package name */
    private T.c f7165g = null;

    /* renamed from: n, reason: collision with root package name */
    OutputStream f7172n = null;

    /* renamed from: o, reason: collision with root package name */
    boolean f7173o = false;

    public RunnableC0581s(Image image, Bitmap bitmap, G.a aVar, C0389b0 c0389b0, int i2, int i3, Location location, int i4, boolean z2, CameraCharacteristics cameraCharacteristics, T.l lVar) {
        this.f7168j = false;
        this.f7159a = image;
        this.f7160b = bitmap;
        this.f7161c = aVar;
        this.f7162d = c0389b0;
        this.f7163e = i2;
        this.f7164f = i3;
        this.f7166h = location;
        this.f7167i = i4;
        this.f7170l = cameraCharacteristics;
        this.f7171m = lVar;
        this.f7169k = z2;
        if (i4 == 32 || i4 == 37 || i4 == 38 || i4 == 36) {
            this.f7168j = true;
        }
    }

    private int b(BitmapFactory.Options options, int i2, int i3) {
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        int i6 = 1;
        if (i4 > i3 || i5 > i2) {
            int i7 = i4 / 2;
            int i8 = i5 / 2;
            while (i7 / i6 >= i3 && i8 / i6 >= i2) {
                i6 *= 2;
            }
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Rect d() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.RunnableC0581s.d():android.graphics.Rect");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(boolean z2) {
        if (z2) {
            this.f7162d.S4(this.f7161c, this.f7167i);
        } else {
            this.f7162d.S4(null, this.f7167i);
        }
    }

    private boolean f() {
        return C0286o.f5642m.e("SELECTED_ASPECT_RATIO") == 0 || C0286o.f5642m.e("SELECTED_ASPECT_RATIO") == 3;
    }

    private void g() {
        Bitmap bitmapCreateBitmap;
        this.f7165g = new T.c();
        Rect rectD = d();
        CameraCharacteristics cameraCharacteristics = this.f7170l;
        Matrix matrixD0 = T.d0(this.f7163e, this.f7164f, cameraCharacteristics != null && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0);
        int iE0 = T.e0(this.f7163e, this.f7164f);
        if (this.f7167i == 35 && this.f7163e == 90 && this.f7164f == 8) {
            matrixD0 = new Matrix();
            matrixD0.postRotate(-iE0);
        }
        Matrix matrix = matrixD0;
        if (matrix != null) {
            Bitmap bitmap = this.f7160b;
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.f7160b.getHeight(), matrix, true);
            if (f()) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, rectD.left, rectD.top, rectD.width(), rectD.height());
            }
        } else {
            Bitmap bitmap2 = this.f7160b;
            bitmapCreateBitmap = f() ? Bitmap.createBitmap(bitmap2, rectD.left, rectD.top, rectD.width(), rectD.height(), matrix, true) : bitmap2;
        }
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, C0286o.f5642m.e("USER_PREFS_JPEG_QUALITY"), this.f7172n);
    }

    private void h() throws Exception {
        Location location;
        DngCreator dngCreator = new DngCreator(this.f7170l, this.f7171m.f6966a);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            dngCreator.writeImage(byteArrayOutputStream, this.f7159a);
            dngCreator.setThumbnail(c(byteArrayOutputStream.toByteArray()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (C0286o.f5642m.b("USER_PREFS_USE_LOCATION") && (location = this.f7166h) != null) {
            dngCreator.setLocation(location);
        }
        int i2 = this.f7164f;
        if (i2 == 1 && this.f7163e == 90) {
            dngCreator.setOrientation(6);
        } else if (i2 == 1 && this.f7163e == 270) {
            dngCreator.setOrientation(8);
        } else if (i2 == 2 && this.f7163e == 270) {
            dngCreator.setOrientation(3);
        } else if (i2 == 8 && this.f7163e == 90) {
            dngCreator.setOrientation(3);
        }
        try {
            dngCreator.writeImage(this.f7172n, this.f7159a);
            dngCreator.close();
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            dngCreator.close();
            throw e3;
        }
    }

    private void i() throws IOException {
        Bitmap bitmapDecodeByteArray;
        boolean z2;
        ByteBuffer buffer = this.f7159a.getPlanes()[0].getBuffer();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        boolean z3 = true;
        if (f()) {
            T.c cVar = new T.c();
            this.f7165g = cVar;
            cVar.t(bArr, 63);
            Rect rectD = d();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inJustDecodeBounds = true;
            options.inPremultiplied = false;
            bitmapDecodeByteArray = BitmapRegionDecoder.newInstance(bArr, 0, iRemaining, false).decodeRegion(rectD, options);
            z2 = true;
        } else {
            bitmapDecodeByteArray = null;
            z2 = false;
        }
        if (this.f7169k) {
            if (!z2) {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
            }
            Bitmap bitmap = bitmapDecodeByteArray;
            T.c cVar2 = new T.c();
            this.f7165g = cVar2;
            cVar2.t(bArr, 63);
            Matrix matrix = new Matrix();
            int i2 = this.f7164f;
            if (i2 == 0) {
                int i3 = this.f7163e;
                if (i3 == 90 || i3 == 270) {
                    matrix.preScale(-1.0f, 1.0f);
                } else {
                    matrix.preScale(1.0f, -1.0f);
                }
            } else if (i2 == 8) {
                int i4 = this.f7163e;
                if (i4 == 90 || i4 == 270) {
                    matrix.preScale(-1.0f, 1.0f);
                } else {
                    matrix.preScale(1.0f, -1.0f);
                }
            } else {
                int i5 = this.f7163e;
                if (i5 == 90 || i5 == 270) {
                    matrix.preScale(1.0f, -1.0f);
                } else {
                    matrix.preScale(-1.0f, 1.0f);
                }
            }
            bitmapDecodeByteArray = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } else {
            z3 = z2;
        }
        if (!z3) {
            this.f7172n.write(bArr);
            return;
        }
        this.f7165g.u(ThumbnailUtils.extractThumbnail(bitmapDecodeByteArray, bitmapDecodeByteArray.getWidth() / 16, bitmapDecodeByteArray.getHeight() / 16));
        this.f7165g.z(bitmapDecodeByteArray, this.f7172n, C0286o.f5642m.e("USER_PREFS_JPEG_QUALITY"));
    }

    private void j() {
        C0290t c0290t;
        int width = this.f7159a.getWidth();
        int height = this.f7159a.getHeight();
        Image.Plane[] planes = this.f7159a.getPlanes();
        int rowStride = planes[0].getRowStride();
        int rowStride2 = planes[1].getRowStride();
        int pixelStride = planes[1].getPixelStride();
        ByteBuffer buffer = planes[0].getBuffer();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        int i2 = rowStride * width;
        if (iRemaining < i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, 0, bArr2, 0, iRemaining);
            bArr = bArr2;
        }
        ByteBuffer buffer2 = planes[1].getBuffer();
        int iRemaining2 = buffer2.remaining();
        byte[] bArr3 = new byte[iRemaining2];
        buffer2.get(bArr3);
        ByteBuffer buffer3 = planes[2].getBuffer();
        byte[] bArr4 = new byte[buffer3.remaining()];
        buffer3.get(bArr4);
        try {
            c0290t = new C0290t(C0286o.f5644n);
        } catch (Exception unused) {
            C0286o.f5644n = RenderScript.create(this.f7162d.Q());
            c0290t = new C0290t(C0286o.f5644n);
        }
        RenderScript renderScript = C0286o.f5644n;
        Type.Builder builder = new Type.Builder(renderScript, Element.U8(renderScript));
        builder.setX(rowStride).setY(height);
        Allocation allocationCreateTyped = Allocation.createTyped(C0286o.f5644n, builder.create());
        allocationCreateTyped.copyFrom(bArr);
        c0290t.g(allocationCreateTyped);
        RenderScript renderScript2 = C0286o.f5644n;
        Type.Builder builder2 = new Type.Builder(renderScript2, Element.U8(renderScript2));
        builder2.setX(iRemaining2);
        Allocation allocationCreateTyped2 = Allocation.createTyped(C0286o.f5644n, builder2.create());
        allocationCreateTyped2.copyFrom(bArr3);
        c0290t.c(allocationCreateTyped2);
        Allocation allocationCreateTyped3 = Allocation.createTyped(C0286o.f5644n, builder2.create());
        allocationCreateTyped3.copyFrom(bArr4);
        c0290t.f(allocationCreateTyped3);
        c0290t.b(width);
        c0290t.e(rowStride2);
        c0290t.d(pixelStride);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f7160b = bitmapCreateBitmap;
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(C0286o.f5644n, bitmapCreateBitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
        Script.LaunchOptions launchOptions = new Script.LaunchOptions();
        launchOptions.setX(0, width);
        launchOptions.setY(0, height);
        c0290t.a(allocationCreateFromBitmap, launchOptions);
        allocationCreateFromBitmap.copyTo(this.f7160b);
        g();
    }

    public Bitmap c(byte[] bArr) {
        int iRound;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int iRound2 = 256;
        options.inSampleSize = b(options, 256, 256);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bitmapDecodeByteArray == null || (bitmapDecodeByteArray.getWidth() <= 256 && bitmapDecodeByteArray.getHeight() <= 256)) {
            return bitmapDecodeByteArray;
        }
        float width = bitmapDecodeByteArray.getWidth() / bitmapDecodeByteArray.getHeight();
        if (width > 1.0f) {
            iRound = Math.round(256 / width);
        } else {
            iRound2 = Math.round(256 * width);
            iRound = 256;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iRound2, iRound, true);
        bitmapDecodeByteArray.recycle();
        return bitmapCreateScaledBitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Throwable th;
        AbstractActivityC0157u abstractActivityC0157uK;
        Runnable runnable;
        ExifInterface exifInterface = null;
        try {
            try {
                AbstractActivityC0157u abstractActivityC0157uK2 = this.f7162d.K();
                if (abstractActivityC0157uK2 != null) {
                    this.f7172n = abstractActivityC0157uK2.getContentResolver().openOutputStream(this.f7161c.j());
                }
                if (this.f7168j) {
                    h();
                } else {
                    int i2 = this.f7167i;
                    if (i2 == -1) {
                        g();
                    } else if (i2 == 35) {
                        j();
                    } else {
                        i();
                    }
                }
                Image image = this.f7159a;
                if (image != null) {
                    image.close();
                }
                OutputStream outputStream = this.f7172n;
                if (outputStream != null) {
                    try {
                        outputStream.close();
                        if (!this.f7173o && (this.f7167i == 35 || this.f7160b != null)) {
                            ExifInterface exifInterface2 = new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor());
                            try {
                                exifInterface2.setAttribute("ApertureValue", T.w(Double.parseDouble(this.f7171m.f6967b)));
                            } catch (Exception unused) {
                            }
                            exifInterface2.setAttribute("ISOSpeedRatings", this.f7171m.f6968c);
                            exifInterface2.setAttribute("ExposureTime", this.f7171m.f6969d);
                            exifInterface2.setAttribute("FocalLength", this.f7171m.f6971f);
                            exifInterface2.setAttribute("FocalLengthIn35mmFilm", this.f7171m.f6970e);
                            exifInterface2.setAttribute("Flash", "" + this.f7171m.f6972g);
                            exifInterface2.setAttribute("BrightnessValue", this.f7171m.f6973h);
                            exifInterface2.setAttribute("DateTime", new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                            exifInterface2.setAttribute("Make", Build.MANUFACTURER);
                            exifInterface2.setAttribute("Model", Build.MODEL);
                            exifInterface = exifInterface2;
                        }
                        try {
                            double d2 = Double.parseDouble(this.f7171m.f6969d);
                            if (d2 > 4.0d || (C0286o.f5657t0 && d2 != 0.0d)) {
                                ExifInterface exifInterface3 = exifInterface == null ? new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor()) : exifInterface;
                                try {
                                    exifInterface3.setAttribute("ExposureTime", this.f7171m.f6969d);
                                } catch (Exception unused2) {
                                }
                                exifInterface = exifInterface3;
                            }
                        } catch (Exception unused3) {
                        }
                        if (exifInterface != null) {
                            exifInterface.saveAttributes();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                abstractActivityC0157uK = this.f7162d.K();
                final boolean z2 = true;
                runnable = new Runnable() { // from class: q0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7157a.e(z2);
                    }
                };
            } catch (Exception e3) {
                e3.printStackTrace();
                Image image2 = this.f7159a;
                if (image2 != null) {
                    image2.close();
                }
                OutputStream outputStream2 = this.f7172n;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                        if (!this.f7173o && (this.f7167i == 35 || this.f7160b != null)) {
                            ExifInterface exifInterface4 = new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor());
                            try {
                                exifInterface4.setAttribute("ApertureValue", T.w(Double.parseDouble(this.f7171m.f6967b)));
                            } catch (Exception unused4) {
                            }
                            exifInterface4.setAttribute("ISOSpeedRatings", this.f7171m.f6968c);
                            exifInterface4.setAttribute("ExposureTime", this.f7171m.f6969d);
                            exifInterface4.setAttribute("FocalLength", this.f7171m.f6971f);
                            exifInterface4.setAttribute("FocalLengthIn35mmFilm", this.f7171m.f6970e);
                            exifInterface4.setAttribute("Flash", "" + this.f7171m.f6972g);
                            exifInterface4.setAttribute("BrightnessValue", this.f7171m.f6973h);
                            exifInterface4.setAttribute("DateTime", new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                            exifInterface4.setAttribute("Make", Build.MANUFACTURER);
                            exifInterface4.setAttribute("Model", Build.MODEL);
                            exifInterface = exifInterface4;
                        }
                        try {
                            double d3 = Double.parseDouble(this.f7171m.f6969d);
                            if (d3 > 4.0d || (C0286o.f5657t0 && d3 != 0.0d)) {
                                ExifInterface exifInterface5 = exifInterface == null ? new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor()) : exifInterface;
                                try {
                                    exifInterface5.setAttribute("ExposureTime", this.f7171m.f6969d);
                                } catch (Exception unused5) {
                                }
                                exifInterface = exifInterface5;
                            }
                        } catch (Exception unused6) {
                        }
                        if (exifInterface != null) {
                            exifInterface.saveAttributes();
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                abstractActivityC0157uK = this.f7162d.K();
                final boolean z3 = false;
                runnable = new Runnable() { // from class: q0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7157a.e(z3);
                    }
                };
            }
            abstractActivityC0157uK.runOnUiThread(runnable);
        } catch (Throwable th2) {
            Image image3 = this.f7159a;
            if (image3 != null) {
                image3.close();
            }
            OutputStream outputStream3 = this.f7172n;
            if (outputStream3 != null) {
                try {
                    outputStream3.close();
                    if (this.f7173o) {
                        th = th2;
                    } else {
                        th = th2;
                        if (this.f7167i != 35) {
                            try {
                                if (this.f7160b != null) {
                                    ExifInterface exifInterface6 = new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor());
                                    try {
                                        exifInterface6.setAttribute("ApertureValue", T.w(Double.parseDouble(this.f7171m.f6967b)));
                                    } catch (Exception unused7) {
                                    }
                                    exifInterface6.setAttribute("ISOSpeedRatings", this.f7171m.f6968c);
                                    exifInterface6.setAttribute("ExposureTime", this.f7171m.f6969d);
                                    exifInterface6.setAttribute("FocalLength", this.f7171m.f6971f);
                                    exifInterface6.setAttribute("FocalLengthIn35mmFilm", this.f7171m.f6970e);
                                    exifInterface6.setAttribute("Flash", "" + this.f7171m.f6972g);
                                    exifInterface6.setAttribute("BrightnessValue", this.f7171m.f6973h);
                                    exifInterface6.setAttribute("DateTime", new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                                    exifInterface6.setAttribute("Make", Build.MANUFACTURER);
                                    exifInterface6.setAttribute("Model", Build.MODEL);
                                    exifInterface = exifInterface6;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                e.printStackTrace();
                                final boolean z4 = false;
                                this.f7162d.K().runOnUiThread(new Runnable() { // from class: q0.r
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f7157a.e(z4);
                                    }
                                });
                                throw th;
                            }
                        } else {
                            ExifInterface exifInterface62 = new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor());
                            exifInterface62.setAttribute("ApertureValue", T.w(Double.parseDouble(this.f7171m.f6967b)));
                            exifInterface62.setAttribute("ISOSpeedRatings", this.f7171m.f6968c);
                            exifInterface62.setAttribute("ExposureTime", this.f7171m.f6969d);
                            exifInterface62.setAttribute("FocalLength", this.f7171m.f6971f);
                            exifInterface62.setAttribute("FocalLengthIn35mmFilm", this.f7171m.f6970e);
                            exifInterface62.setAttribute("Flash", "" + this.f7171m.f6972g);
                            exifInterface62.setAttribute("BrightnessValue", this.f7171m.f6973h);
                            exifInterface62.setAttribute("DateTime", new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                            exifInterface62.setAttribute("Make", Build.MANUFACTURER);
                            exifInterface62.setAttribute("Model", Build.MODEL);
                            exifInterface = exifInterface62;
                        }
                    }
                    try {
                        double d4 = Double.parseDouble(this.f7171m.f6969d);
                        if (d4 > 4.0d || (C0286o.f5657t0 && d4 != 0.0d)) {
                            ExifInterface exifInterface7 = exifInterface == null ? new ExifInterface(this.f7162d.Q().getContentResolver().openFileDescriptor(this.f7161c.j(), "rw").getFileDescriptor()) : exifInterface;
                            try {
                                exifInterface7.setAttribute("ExposureTime", this.f7171m.f6969d);
                            } catch (Exception unused8) {
                            }
                            exifInterface = exifInterface7;
                        }
                    } catch (Exception unused9) {
                    }
                    if (exifInterface != null) {
                        exifInterface.saveAttributes();
                    }
                } catch (Exception e6) {
                    e = e6;
                    th = th2;
                }
            } else {
                th = th2;
            }
            final boolean z42 = false;
            this.f7162d.K().runOnUiThread(new Runnable() { // from class: q0.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7157a.e(z42);
                }
            });
            throw th;
        }
    }
}
