package q0;

import B.Z;
import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.renderscript.Short4;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.AbstractActivityC0157u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import n0.C0272a;
import n0.C0286o;
import r.AbstractC0588a;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static C0569f f6907a;

    /* renamed from: b, reason: collision with root package name */
    private static ArrayList f6908b;

    /* renamed from: c, reason: collision with root package name */
    private static Map f6909c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f6910d = null;

    /* renamed from: e, reason: collision with root package name */
    private static String[] f6911e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f6912f = {0, 25, 50, 100, 160, 200, 400, 800, 1600, 3200, 6400, 12800, 25600, 51200};

    /* renamed from: g, reason: collision with root package name */
    public static final Rational[] f6913g = {new Rational(300, 1), new Rational(120, 1), new Rational(90, 1), new Rational(60, 1), new Rational(30, 1), new Rational(20, 1), new Rational(15, 1), new Rational(10, 1), new Rational(8, 1), new Rational(4, 1), new Rational(2, 1), new Rational(1, 1), new Rational(1, 2), new Rational(1, 4), new Rational(1, 8), new Rational(1, 10), new Rational(1, 12), new Rational(1, 15), new Rational(1, 20), new Rational(1, 24), new Rational(1, 25), new Rational(1, 30), new Rational(1, 48), new Rational(1, 50), new Rational(1, 60), new Rational(1, 80), new Rational(1, 90), new Rational(1, 100), new Rational(1, 120), new Rational(1, 125), new Rational(1, 160), new Rational(1, 200), new Rational(1, 240), new Rational(1, 250), new Rational(1, 320), new Rational(1, 500), new Rational(1, 1000), new Rational(1, 2000), new Rational(1, 4000), new Rational(1, 8000), new Rational(1, 16000), new Rational(1, 32000)};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f6914h = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 15, 20, 30, 60, 120, 300};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f6915i = {1, 2, 5, 10, 30, 60, 120, 360, 720, 1440, 9999};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f6916j = {24, 25, 30, 60};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6917k = {1, 2, 4, 8, 15, 30, 60, 120, 300, 600, 1800, 3600, 9999};

    /* renamed from: l, reason: collision with root package name */
    private static ArrayList f6918l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private static ArrayList f6919m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    static List f6920n = new ArrayList();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC0157u f6921a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6922b;

        a(AbstractActivityC0157u abstractActivityC0157u, String str) {
            this.f6921a = abstractActivityC0157u;
            this.f6922b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f6921a, this.f6922b, 0).show();
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f6923a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f6924b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f6925c;

        b(View view, Bitmap bitmap, float f2) {
            this.f6923a = view;
            this.f6924b = bitmap;
            this.f6925c = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewWithTag = this.f6923a.findViewWithTag("BLUR_VIEW_TAG");
            if (viewFindViewWithTag != null) {
                ((ImageView) viewFindViewWithTag).setImageBitmap(this.f6924b);
                viewFindViewWithTag.setAlpha(1.0f - this.f6925c);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f6926a;

        c(View view) {
            this.f6926a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6926a.animate().alpha(1.0f).setDuration(100L).setInterpolator(new AccelerateInterpolator()).start();
        }
    }

    class d implements Interpolator {
        d() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            return T.P0(f2, 2.5d);
        }
    }

    public static abstract class e implements AdapterView.OnItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        long f6927a = 0;

        public abstract void a(AdapterView adapterView, View view, int i2, long j2);

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a(adapterView, view, i2, j2);
            this.f6927a = jCurrentTimeMillis;
        }
    }

    public enum f {
        UNSET,
        SET,
        UNSET_INVERSE,
        SET_INVERSE,
        UNSET_THEMED,
        PARTIAL_SET_THEMED,
        CLEAR_SET_THEMED
    }

    public static class g implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        }
    }

    public enum h {
        FLASH_OFF(0),
        FLASH_ON(1),
        FLASH_AUTO(2),
        FLASH_TORCH(3);


        /* renamed from: a, reason: collision with root package name */
        private final int f6941a;

        h(int i2) {
            this.f6941a = i2;
        }

        public int d() {
            return this.f6941a;
        }
    }

    public enum i {
        FOCUSED,
        NOT_FOCUSED,
        FOCUSING,
        FOCUS_FAILED_LOCKED,
        FOCUS_FAILED
    }

    public enum k {
        PHOTO(0),
        HDR(1),
        BRACKET(2);


        /* renamed from: a, reason: collision with root package name */
        private final int f6965a;

        k(int i2) {
            this.f6965a = i2;
        }

        public int d() {
            return this.f6965a;
        }
    }

    public static class l {

        /* renamed from: a, reason: collision with root package name */
        public CaptureResult f6966a;

        /* renamed from: b, reason: collision with root package name */
        public String f6967b;

        /* renamed from: c, reason: collision with root package name */
        public String f6968c;

        /* renamed from: d, reason: collision with root package name */
        public String f6969d;

        /* renamed from: e, reason: collision with root package name */
        public String f6970e;

        /* renamed from: f, reason: collision with root package name */
        public String f6971f;

        /* renamed from: g, reason: collision with root package name */
        public String f6972g;

        /* renamed from: h, reason: collision with root package name */
        public String f6973h;

        public l(CaptureResult captureResult) {
            this.f6967b = "0";
            this.f6968c = "0";
            this.f6969d = "0";
            this.f6970e = "0";
            this.f6971f = "0/100";
            this.f6972g = "0";
            this.f6973h = "0";
            if (captureResult == null) {
                return;
            }
            this.f6966a = captureResult;
            CaptureResult.Key key = CaptureResult.LENS_APERTURE;
            if (captureResult.get(key) != null) {
                this.f6967b = "" + this.f6966a.get(key);
            }
            CaptureResult captureResult2 = this.f6966a;
            CaptureResult.Key key2 = CaptureResult.SENSOR_SENSITIVITY;
            if (captureResult2.get(key2) != null) {
                this.f6968c = "" + this.f6966a.get(key2);
            }
            if (this.f6966a.get(CaptureResult.SENSOR_EXPOSURE_TIME) != null) {
                this.f6969d = "" + (((Long) this.f6966a.get(r0)).longValue() / 1.0E9d);
            }
            this.f6970e = "" + T.f6907a.f7110y0;
            CaptureResult captureResult3 = this.f6966a;
            CaptureResult.Key key3 = CaptureResult.LENS_FOCAL_LENGTH;
            if (captureResult3.get(key3) != null) {
                this.f6971f = ((int) (((Float) this.f6966a.get(key3)).floatValue() * 100.0f)) + "/100";
            }
            CaptureResult captureResult4 = this.f6966a;
            CaptureResult.Key key4 = CaptureResult.FLASH_MODE;
            if (captureResult4.get(key4) != null) {
                this.f6972g = "" + this.f6966a.get(key4);
            }
            if (this.f6966a.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION) != null) {
                this.f6973h = "" + (((Integer) this.f6966a.get(r0)).intValue() * T.f6907a.f7098s0.floatValue());
            }
        }
    }

    public static class m extends DialogInterfaceOnCancelListenerC0152o {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                m.this.y2();
            }
        }

        class b implements Animator.AnimatorListener {
            b() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                m.this.o2();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        public static m A2(String str, String str2, boolean z2) {
            C0286o.f5643m0 = true;
            m mVar = new m();
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            bundle.putString("message", str2);
            bundle.putBoolean("blackout_background", z2);
            mVar.V1(bundle);
            return mVar;
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o, androidx.fragment.app.Fragment
        public void k1() {
            super.k1();
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(q2().getWindow().getDecorView(), PropertyValuesHolder.ofFloat("scaleX", 0.9f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.9f, 1.0f), PropertyValuesHolder.ofFloat("alpha", 0.5f, 1.0f));
            objectAnimatorOfPropertyValuesHolder.setDuration(C0286o.f5606Y);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator());
            objectAnimatorOfPropertyValuesHolder.start();
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o, android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            super.onDismiss(dialogInterface);
            C0286o.f5643m0 = false;
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o
        public Dialog s2(Bundle bundle) {
            AbstractActivityC0157u abstractActivityC0157uK = K();
            AlertDialog.Builder builderZ2 = z2();
            if (O().getString("title") != "") {
                builderZ2.setTitle(O().getString("title"));
            }
            AlertDialog alertDialogCreate = builderZ2.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(C0286o.f5654s));
            Drawable drawableN0 = T.N0(abstractActivityC0157uK, C0286o.f5650q);
            GradientDrawable gradientDrawable = (GradientDrawable) drawableN0;
            gradientDrawable.setColor(C0286o.f5654s);
            if (O().getBoolean("blackout_background")) {
                gradientDrawable.setColor(C0286o.f5562C);
            }
            alertDialogCreate.getWindow().setBackgroundDrawable(new InsetDrawable(drawableN0, (int) T.y(20.0f)));
            alertDialogCreate.show();
            Button button = alertDialogCreate.getButton(-1);
            Button button2 = alertDialogCreate.getButton(-2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(button);
            if (button != null) {
                arrayList.add(button);
            }
            if (button2 != null) {
                arrayList.add(button2);
            }
            int iY = (int) T.y(4.0f);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Button button3 = (Button) it.next();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(iY, iY, iY, iY);
                button3.setLayoutParams(layoutParams);
                ((LinearLayout) button3.getParent()).setClipChildren(false);
                ((LinearLayout) button3.getParent()).setClipToPadding(false);
                ((FrameLayout) ((LinearLayout) button3.getParent()).getParent()).setClipChildren(false);
                ((FrameLayout) ((LinearLayout) button3.getParent()).getParent()).setClipToPadding(false);
                button3.getLayoutParams().width = (int) T.y(120.0f);
                button3.getLayoutParams().height = (int) T.y(45.0f);
                button3.setBackgroundDrawable(new GradientDrawable());
                T.L1(button3, abstractActivityC0157uK, f.SET, false);
                if (button3 == button2) {
                    T.L1(button3, abstractActivityC0157uK, f.UNSET, false);
                    button3.setTextColor(C0286o.f5650q);
                }
            }
            TextView textView = (TextView) alertDialogCreate.findViewById(R.id.message);
            textView.setTextColor(AbstractC0630a.j(C0286o.f5650q, 205));
            Typeface typeface = Typeface.MONOSPACE;
            textView.setTypeface(typeface);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), (int) T.y(35.0f));
            float f2 = -iY;
            textView.setTranslationX(f2);
            textView.setTranslationY(f2);
            if (O().getString("title") != "") {
                TextView textView2 = (TextView) alertDialogCreate.findViewById(k0().getIdentifier("alertTitle", "id", "android"));
                ((LinearLayout) textView2.getParent()).setClipChildren(false);
                ((LinearLayout) textView2.getParent()).setClipToPadding(false);
                textView2.setTextColor(C0286o.f5650q);
                textView2.setTypeface(typeface, 1);
                textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), (int) T.y(10.0f));
                textView2.setTranslationX(f2);
                textView2.setTranslationY(f2);
            }
            return alertDialogCreate;
        }

        protected void y2() {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(q2().getWindow().getDecorView(), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.9f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.9f), PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f));
            objectAnimatorOfPropertyValuesHolder.setDuration((C0286o.f5602W * 2) / 3);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator(2.0f));
            objectAnimatorOfPropertyValuesHolder.addListener(new b());
            objectAnimatorOfPropertyValuesHolder.start();
        }

        protected AlertDialog.Builder z2() {
            return new AlertDialog.Builder(K()).setMessage(O().getString("message")).setPositiveButton(R.string.ok, new a());
        }
    }

    public static class n extends m {

        public interface a extends Serializable {
            void b();

            void c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void E2(DialogInterface dialogInterface, int i2) {
            ((a) O().getSerializable("callback")).b();
            y2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void F2(DialogInterface dialogInterface, int i2) {
            ((a) O().getSerializable("callback")).c();
            y2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void G2(DialogInterface dialogInterface, int i2) {
            ((a) O().getSerializable("callback")).b();
            y2();
        }

        public static n H2(String str, String str2, boolean z2, boolean z3, a aVar) {
            C0286o.f5643m0 = true;
            n nVar = new n();
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            bundle.putString("message", str2);
            bundle.putString("show_cancel_button", z2 ? "YES" : "NO");
            bundle.putBoolean("blackout_background", z3);
            bundle.putSerializable("callback", aVar);
            nVar.V1(bundle);
            return nVar;
        }

        @Override // q0.T.m
        protected AlertDialog.Builder z2() {
            AbstractActivityC0157u abstractActivityC0157uK = K();
            return O().getString("show_cancel_button").equals("YES") ? new AlertDialog.Builder(abstractActivityC0157uK).setMessage(O().getString("message")).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: q0.V
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f6981a.E2(dialogInterface, i2);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: q0.W
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f6982a.F2(dialogInterface, i2);
                }
            }) : new AlertDialog.Builder(abstractActivityC0157uK).setMessage(O().getString("message")).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: q0.X
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f6983a.G2(dialogInterface, i2);
                }
            });
        }
    }

    public enum o {
        FLASH,
        ISO,
        WHITE_BALANCE,
        SHUTTER
    }

    public static float A(View view, MotionEvent motionEvent, int i2) {
        view.getLocationOnScreen(new int[2]);
        return motionEvent.getX(i2) + r0[0];
    }

    public static int A0(int i2) {
        int[] iArr;
        int iIntValue = ((Integer) f6907a.f7060b0.getLower()).intValue();
        if (i2 == 0) {
            return f6912f[i2];
        }
        if (i2 == 1) {
            return iIntValue;
        }
        int i3 = 0;
        while (true) {
            iArr = f6912f;
            if (i3 >= iArr.length) {
                i3 = -1;
                break;
            }
            int i4 = iArr[i3];
            if (iIntValue == i4) {
                break;
            }
            if (iIntValue < i4) {
                i3--;
                break;
            }
            i3++;
        }
        int i5 = i3 + (i2 - 1);
        if (i5 >= iArr.length) {
            return 999999999;
        }
        return iArr[i5] > ((Integer) f6907a.f7060b0.getUpper()).intValue() ? ((Integer) f6907a.f7060b0.getUpper()).intValue() : iArr[i5];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean A1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static float B(View view, MotionEvent motionEvent, int i2) {
        view.getLocationOnScreen(new int[2]);
        return motionEvent.getY(i2) + r0[1];
    }

    public static j B0(String str) {
        return C0(str, 256);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean B1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static float C(float f2, Context context) {
        if (context == null) {
            return 0.0f;
        }
        return f2 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static j C0(String str, int i2) {
        Iterator it = ((ArrayList) f6909c.get(Integer.valueOf(i2))).iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (jVar.f6949b.equals(str)) {
                return jVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean C1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static float D(float f2, Context context) {
        if (context == null) {
            return 0.0f;
        }
        return f2 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static String D0(CameraManager cameraManager, ArrayList arrayList, int i2) throws CameraAccessException {
        ArrayList arrayList2 = new ArrayList(Arrays.asList(Z(cameraManager)));
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (arrayList2.contains(str)) {
                try {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS;
                    if (cameraCharacteristics.get(key) != null && ((float[]) cameraCharacteristics.get(key)).length > 0) {
                        float[] fArr = (float[]) cameraCharacteristics.get(key);
                        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE;
                        if (key2 != null) {
                            int iU = U(fArr[0], (SizeF) cameraCharacteristics.get(key2));
                            if (iU >= 22 && iU <= 35) {
                                arrayList3.add(str);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (arrayList3.size() == 0 && arrayList.size() > 0) {
            arrayList3.add((String) arrayList.get(0));
        } else if (arrayList3.size() == 0) {
            try {
                arrayList3.add(cameraManager.getCameraIdList()[0]);
            } catch (Exception unused2) {
            }
        }
        if (arrayList3.size() == 0) {
            arrayList3.add("0");
        }
        Size size = new Size(0, 0);
        Iterator it2 = arrayList3.iterator();
        String str2 = null;
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            try {
                Size sizeF0 = F0(cameraManager.getCameraCharacteristics(str3), i2);
                if (W0(sizeF0) > W0(size)) {
                    str2 = str3;
                    size = sizeF0;
                }
            } catch (Exception unused3) {
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean D1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static Intent E(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("WTF", "couldn't find package name");
            str = "";
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{"support@riseupgames.com"});
        intent2.putExtra("android.intent.extra.SUBJECT", "ProShot Android");
        intent2.putExtra("android.intent.extra.TEXT", "--------------------------------------\nPlease include this info:\n" + ("ProShot " + str + "\n" + Build.MANUFACTURER + "\n" + Build.MODEL + " (" + Build.DEVICE + ")\nSDK " + Build.VERSION.SDK_INT) + "\n--------------------------------------");
        intent2.setSelector(intent);
        return intent2;
    }

    public static String E0(CameraManager cameraManager) throws CameraAccessException {
        for (String str : Z(cameraManager)) {
            if (N(cameraManager, str)) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean E1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static Rect F(int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5;
        int i6;
        float fJ0 = j0(z3);
        if (i2 > i3) {
            i5 = (int) (i3 * fJ0);
        } else {
            i5 = (int) (i2 * fJ0);
            i3 = i2;
            i2 = i3;
        }
        if (i5 > i2) {
            i6 = (int) (i2 / fJ0);
            i5 = i2;
        } else {
            i6 = i3;
        }
        if (z2) {
            i4 = 1;
        }
        if (m1(i4)) {
            int i7 = (i2 - i5) / 2;
            int i8 = (i3 - i6) / 2;
            return new Rect(i7, i8, i2 - i7, i3 - i8);
        }
        int i9 = (i3 - i6) / 2;
        int i10 = (i2 - i5) / 2;
        return new Rect(i9, i10, i3 - i9, i2 - i10);
    }

    public static Size F0(CameraCharacteristics cameraCharacteristics, int i2) {
        Comparator comparator = new Comparator() { // from class: q0.N
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return T.z1((Size) obj, (Size) obj2);
            }
        };
        Size[] sizeArr = (Size[]) O0((StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP), i2).toArray(new Size[0]);
        return sizeArr.length == 0 ? new Size(0, 0) : (Size) Arrays.stream(sizeArr).max(comparator).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean F1(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        view.clearAnimation();
        view.animate().alpha(0.5f).setDuration(100L).setInterpolator(new DecelerateInterpolator()).withEndAction(new c(view)).start();
        return false;
    }

    public static Bitmap G(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        if (i2 <= 0 || i3 <= 0 || i2 * i3 * 3 != bArr.length) {
            int length = bArr.length / 3;
            int iSqrt = (int) Math.sqrt(length);
            i4 = length / iSqrt;
            i5 = iSqrt;
        } else {
            i5 = i2;
            i4 = i3;
        }
        int i6 = i5 * i4;
        if (i6 * 3 != bArr.length) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i4, Bitmap.Config.ARGB_8888);
        int[] iArr = new int[i6];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        for (int i7 = 0; i7 < i6; i7++) {
            iArr[i7] = ((byteBufferWrap.get() & 255) << 16) | (-16777216) | ((byteBufferWrap.get() & 255) << 8) | (byteBufferWrap.get() & 255);
        }
        bitmapCreateBitmap.setPixels(iArr, 0, i5, 0, 0, i5, i4);
        return bitmapCreateBitmap;
    }

    public static String G0(String str) {
        Calendar calendar = Calendar.getInstance();
        String strG = C0286o.f5642m.g("FILENAME_FORMAT");
        String strG2 = C0286o.f5642m.g("");
        if (strG.contains("IMG_")) {
            strG = strG.replace("IMG_", "");
            strG2 = "IMG";
        }
        String str2 = new SimpleDateFormat(strG).format(calendar.getTime());
        if (!strG2.equals("")) {
            strG2 = strG2 + "_";
        }
        return strG2 + str2 + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean G1(String str, String str2) {
        return str2.equalsIgnoreCase(str);
    }

    public static boolean H(CameraManager cameraManager) throws CameraAccessException {
        Integer num;
        for (String str : Z(cameraManager)) {
            try {
                num = (Integer) f0(str).get(CameraCharacteristics.LENS_FACING);
            } catch (Exception unused) {
            }
            if (num != null && num.intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    public static int H0(Context context) {
        Z zQ;
        if (!(context instanceof AbstractActivityC0157u) || (zQ = B.L.q(((AbstractActivityC0157u) context).getWindow().getDecorView())) == null) {
            return 0;
        }
        C0631b c0631bF = zQ.f(Z.m.c());
        return Math.max(c0631bF.f7429d, Math.max(c0631bF.f7426a, c0631bF.f7428c));
    }

    public static float H1(float f2, float f3, float f4) {
        return f2 + ((f3 - f2) * f4);
    }

    public static boolean I(CameraManager cameraManager) throws CameraAccessException {
        j jVarC0;
        Integer num;
        for (String str : Z(cameraManager)) {
            try {
                num = (Integer) f0(str).get(CameraCharacteristics.LENS_FACING);
            } catch (Exception e2) {
                e2.printStackTrace();
                C0569f c0569f = f6907a;
                if (c0569f == null || (jVarC0 = C0(str, c0569f.f7007B0)) == null) {
                    continue;
                } else if (jVarC0.f6954g == 1) {
                    return true;
                }
            }
            if (num != null && num.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public static String I0(double d2) {
        DecimalFormat decimalFormat = new DecimalFormat("0", DecimalFormatSymbols.getInstance(Locale.getDefault()));
        decimalFormat.setMaximumFractionDigits(1);
        return decimalFormat.format(d2);
    }

    public static Bitmap I1(AbstractActivityC0157u abstractActivityC0157u, Uri uri, Size size, int i2, boolean z2) throws IOException {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpenInputStream = abstractActivityC0157u.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    int i3 = options.outWidth;
                    int i4 = options.outHeight;
                    if (i3 > 0 && i4 > 0) {
                        float f2 = i3 / i4;
                        int width = size.getWidth();
                        int height = size.getHeight();
                        float f3 = width;
                        float f4 = height;
                        float f5 = f3 / f4;
                        if (f2 != f5) {
                            if (f2 > f5) {
                                height = Math.round(f3 / f2);
                                if (width < size.getWidth()) {
                                    width = size.getWidth();
                                    height = Math.round(width / f2);
                                }
                            } else {
                                width = Math.round(f4 * f2);
                                if (height < size.getHeight()) {
                                    height = size.getHeight();
                                    width = Math.round(height * f2);
                                }
                            }
                        }
                        InputStream inputStreamOpenInputStream2 = abstractActivityC0157u.getContentResolver().openInputStream(uri);
                        try {
                            options.inJustDecodeBounds = false;
                            options.inSampleSize = q(i3, i4, width, height);
                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                            if (!z2 && bitmapDecodeStream != null) {
                                bitmapDecodeStream = Bitmap.createScaledBitmap(bitmapDecodeStream, width, height, true);
                            }
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                        } finally {
                        }
                    }
                    inputStreamOpenInputStream.close();
                    return null;
                } finally {
                }
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return (i2 == 0 || bitmapDecodeStream == null) ? bitmapDecodeStream : b2(bitmapDecodeStream, i2);
    }

    public static void J(View[] viewArr) {
        K(viewArr, false);
    }

    private static Drawable J0(Context context, int i2) {
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(com.riseupgames.proshot2.R.drawable.onscreen_button_circle_selected).getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(i2);
        return gradientDrawable;
    }

    public static Rect J1(Rect rect, float f2) {
        float fSqrt = (float) Math.sqrt(((rect.width() * rect.height()) * f2) / r0);
        float fWidth = rect.width() / ((rect.width() / rect.height()) * fSqrt);
        float fHeight = rect.height() / fSqrt;
        float fWidth2 = rect.width() * fWidth;
        float fHeight2 = rect.height() * fHeight;
        return new Rect((int) ((rect.width() - fWidth2) / 2.0f), (int) ((rect.height() - fHeight2) / 2.0f), (int) (((rect.width() - fWidth2) / 2.0f) + fWidth2), (int) (((rect.height() - fHeight2) / 2.0f) + fHeight2));
    }

    public static void K(View[] viewArr, boolean z2) {
        for (View view : viewArr) {
            view.setEnabled(false);
            if (z2) {
                view.animate().alpha(0.33f).setDuration(C0286o.f5602W);
            } else {
                view.setAlpha(0.33f);
            }
        }
    }

    private static Drawable K0(Context context, int i2, int i3) {
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(com.riseupgames.proshot2.R.drawable.onscreen_button_circle2).getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(i3);
        gradientDrawable.setStroke((int) (C0286o.f5578K * 1.25d), i2);
        return gradientDrawable;
    }

    public static Rational K1() {
        switch (C0286o.f5642m.e("DEVELOPER_CONTROL_MAX_SHUTTER_SPEED")) {
            case 0:
                return new Rational(0, 1);
            case 1:
                return new Rational(4, 1);
            case 2:
                return new Rational(8, 1);
            case 3:
                return new Rational(10, 1);
            case 4:
                return new Rational(15, 1);
            case 5:
                return new Rational(30, 1);
            case 6:
                return new Rational(50, 1);
            case 7:
                return new Rational(60, 1);
            case 8:
                return new Rational(90, 1);
            case 9:
                return new Rational(120, 1);
            case 10:
                return new Rational(300, 1);
            default:
                return new Rational(0, 1);
        }
    }

    public static boolean L(Size size, float f2) {
        return Math.abs(1.0f - (((float) size.getHeight()) / (((float) size.getWidth()) * (1.0f / f2)))) <= 0.0875f;
    }

    private static Drawable L0(Context context, int i2) {
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(com.riseupgames.proshot2.R.drawable.onscreen_button_selected).getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(i2);
        return gradientDrawable;
    }

    public static void L1(View view, Context context, f fVar, boolean z2) {
        M1(view, context, fVar, z2, false);
    }

    public static ObjectAnimator M(View view) {
        d dVar = new d();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, 20.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(dVar);
        objectAnimatorOfFloat.setStartDelay(0L);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    private static Drawable M0(Context context, int i2, int i3, f fVar) {
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(com.riseupgames.proshot2.R.drawable.onscreenbutton).getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(i3);
        gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), i2);
        if (fVar == f.UNSET_INVERSE) {
            gradientDrawable.setStroke((int) (C0286o.f5578K * 1.25f), i2);
        } else if (fVar == f.UNSET_THEMED || fVar == f.PARTIAL_SET_THEMED || fVar == f.CLEAR_SET_THEMED) {
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), AbstractC0630a.j(C0286o.f5650q, 171));
        }
        return gradientDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M1(android.view.View r6, android.content.Context r7, q0.T.f r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.T.M1(android.view.View, android.content.Context, q0.T$f, boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0110, code lost:
    
        r0 = r8.getPhysicalCameraIds();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0114, code lost:
    
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0116, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
    
        if (r0.hasNext() == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0120, code lost:
    
        r5 = u0(r12.getCameraCharacteristics(r0.next()));
        r8 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
    
        if (r8.hasNext() == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0138, code lost:
    
        r9 = (java.lang.Integer) r8.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0142, code lost:
    
        if (r5 != r9.intValue()) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0144, code lost:
    
        r1.remove(r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean N(android.hardware.camera2.CameraManager r12, java.lang.String r13) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.T.N(android.hardware.camera2.CameraManager, java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable N0(Context context, int i2) {
        GradientDrawable gradientDrawable = (GradientDrawable) context.getDrawable(com.riseupgames.proshot2.R.drawable.onscreenbutton).getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(C0286o.f5652r);
        gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), i2);
        return gradientDrawable;
    }

    public static void N1() {
        C0272a c0272aG0 = g0(1);
        c0272aG0.f5521b = 0;
        c0272aG0.f5523d = 1;
        c0272aG0.f5524e = 6500;
        c0272aG0.f5522c = 0;
        P1(1, c0272aG0);
        C0272a c0272aG02 = g0(2);
        c0272aG02.f5521b = 0;
        c0272aG02.f5523d = 1;
        c0272aG02.f5524e = 6500;
        c0272aG02.f5522c = 0;
        P1(2, c0272aG02);
    }

    public static boolean O(j jVar) {
        if (jVar != null && jVar.f6954g == 1) {
            boolean zEquals = jVar.f6949b.equals(C0286o.k1);
            if (!C0286o.f() && zEquals) {
                return true;
            }
            if (!C0286o.f() && !zEquals) {
                return false;
            }
            if (C0286o.f() && jVar.f6957j && !jVar.f6960m && !jVar.c()) {
                return false;
            }
        }
        return true;
    }

    public static List O0(StreamConfigurationMap streamConfigurationMap, int i2) {
        if (streamConfigurationMap.getOutputSizes(i2) == null) {
            return new ArrayList();
        }
        List listAsList = Arrays.asList(streamConfigurationMap.getOutputSizes(i2));
        if (streamConfigurationMap.getHighResolutionOutputSizes(i2) == null || streamConfigurationMap.getHighResolutionOutputSizes(i2).length <= 0 || g1() || C0286o.f5595S0) {
            return listAsList;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(streamConfigurationMap.getHighResolutionOutputSizes(i2)));
        arrayList.addAll(Arrays.asList(streamConfigurationMap.getOutputSizes(i2)));
        return arrayList;
    }

    public static double O1(double d2, int i2) {
        return Math.round(d2 * r0) / ((int) Math.pow(10.0d, i2));
    }

    public static Rational P(double d2) {
        double d3;
        boolean z2;
        double d4;
        double d5;
        double d6;
        if (d2 == 0.0d) {
            return new Rational(0, 0);
        }
        if (d2 < 0.0d) {
            d3 = (-1.0d) * d2;
            z2 = true;
        } else {
            d3 = d2;
            z2 = false;
        }
        if (d3 == 0.0d) {
            return new Rational(0, 0);
        }
        double d7 = 0.0d;
        double d8 = 0.0d;
        double d9 = d3;
        double d10 = 1.0d;
        double d11 = 1.0d;
        while (true) {
            double dFloor = Math.floor(d9);
            d4 = (dFloor * d10) + d7;
            d5 = d3;
            d6 = (dFloor * d8) + d11;
            d9 = 1.0d / (d9 - dFloor);
            if (Math.abs(d5 - (d4 / d6)) <= 1.0E-24d * d5) {
                break;
            }
            d11 = d8;
            d8 = d6;
            d3 = d5;
            double d12 = d10;
            d10 = d4;
            d7 = d12;
        }
        if (((int) (d6 / d4)) == 1) {
            return new Rational((int) (d5 * 10000.0d * (z2 ? -1 : 1)), 10000);
        }
        return new Rational(((int) d4) * (z2 ? -1 : 1), (int) d6);
    }

    public static float P0(float f2, double d2) {
        return (float) Math.pow(f2, d2);
    }

    public static void P1(int i2, C0272a c0272a) {
        new C0272a();
        if (i2 == 0) {
            c0272a.f5524e = 6500;
            C0286o.f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", c0272a);
            C0272a c0272aC = C0286o.f5642m.c("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST");
            c0272aC.f5520a = c0272a.f5520a;
            C0286o.f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", c0272aC);
            C0272a c0272aC2 = C0286o.f5642m.c("USER_PREFS_MANUAL_MODE_SETTINGS_LIST");
            c0272aC2.f5520a = c0272a.f5520a;
            C0286o.f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", c0272aC2);
            return;
        }
        if (i2 == 1) {
            C0286o.f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", c0272a);
            C0272a c0272aC3 = C0286o.f5642m.c("USER_PREFS_MANUAL_MODE_SETTINGS_LIST");
            c0272aC3.f5520a = c0272a.f5520a;
            c0272aC3.f5521b = c0272a.f5521b;
            c0272aC3.f5523d = c0272a.f5523d;
            C0286o.f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", c0272aC3);
            C0272a c0272aC4 = C0286o.f5642m.c("USER_PREFS_AUTO_MODE_SETTINGS_LIST");
            c0272aC4.f5520a = c0272a.f5520a;
            c0272aC4.f5521b = 0;
            c0272aC4.f5523d = 1;
            c0272aC4.f5522c = 0;
            C0286o.f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", c0272aC4);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                C0286o.f5642m.j("USER_PREFS_CUSTOM1_CAMERA_MODE_SETTINGS_LIST", c0272a);
                return;
            } else {
                if (i2 != 4) {
                    return;
                }
                C0286o.f5642m.j("USER_PREFS_CUSTOM2_CAMERA_MODE_SETTINGS_LIST", c0272a);
                return;
            }
        }
        C0286o.f5642m.j("USER_PREFS_MANUAL_MODE_SETTINGS_LIST", c0272a);
        c0272a.f5522c = 0;
        C0286o.f5642m.j("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST", c0272a);
        c0272a.f5521b = 0;
        c0272a.f5523d = 1;
        C0286o.f5642m.j("USER_PREFS_AUTO_MODE_SETTINGS_LIST", c0272a);
    }

    public static void Q(View[] viewArr) {
        for (View view : viewArr) {
            view.setEnabled(true);
            view.setAlpha(1.0f);
        }
    }

    public static Point Q0(Context context) {
        if (context == null) {
            return new Point();
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            return new Point(bounds.width(), bounds.height());
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    public static void Q1(EditText editText, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            Drawable drawableD = AbstractC0588a.d(editText.getContext(), declaredField.getInt(editText));
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawableD.setColorFilter(i2, mode);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableD, drawableD});
            Field declaredField4 = TextView.class.getDeclaredField("mTextSelectHandleRes");
            declaredField4.setAccessible(true);
            Drawable drawableD2 = AbstractC0588a.d(editText.getContext(), declaredField4.getInt(editText));
            drawableD2.setColorFilter(i2, mode);
            Field declaredField5 = TextView.class.getDeclaredField("mEditor");
            declaredField5.setAccessible(true);
            Object obj2 = declaredField5.get(editText);
            Field declaredField6 = obj2.getClass().getDeclaredField("mSelectHandleCenter");
            declaredField6.setAccessible(true);
            declaredField6.set(obj2, new Drawable[]{drawableD2, drawableD2}[0]);
        } catch (Exception unused) {
        }
    }

    public static void R(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                R((ViewGroup) childAt, z2);
            }
        }
    }

    public static BitmapDrawable R0(Resources resources, int i2, int i3, int i4) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i2, options);
        options.inSampleSize = q(options.outWidth, options.outHeight, i3, i4);
        options.inJustDecodeBounds = false;
        return new BitmapDrawable(resources, BitmapFactory.decodeResource(resources, i2, options));
    }

    public static void R1() {
        int iE = C0286o.f5642m.e("STARTUP_MODE");
        if (iE == 0 || iE == 1) {
            C0286o.f5574I = 0;
            return;
        }
        if (iE == 2) {
            C0286o.f5574I = 1;
        } else if (iE == 3) {
            C0286o.f5574I = 3;
        } else {
            if (iE != 4) {
                return;
            }
            C0286o.f5574I = 4;
        }
    }

    public static String S(long j2) {
        float f2 = j2 / 1048576.0f;
        long j3 = j2 / 1048576;
        String[] strArr = {"MB", "GB", "TB"};
        double d2 = j3;
        int iLog10 = (int) (Math.log10(d2) / Math.log10(1024.0d));
        boolean z2 = false;
        if (iLog10 < 0) {
            iLog10 = 0;
        }
        if (iLog10 >= 3) {
            iLog10 = 2;
        }
        if (j3 < 10 || (j3 > 1024 && j3 < 100000)) {
            z2 = true;
        }
        StringBuilder sb = new StringBuilder();
        double d3 = iLog10;
        sb.append((int) (d2 / Math.pow(1024.0d, d3)));
        sb.append(" ");
        sb.append(strArr[iLog10]);
        String string = sb.toString();
        if (!z2) {
            return string;
        }
        return String.format("%.1f", Double.valueOf(f2 / Math.pow(1024.0d, d3))) + " " + strArr[iLog10];
    }

    public static long S0(int i2) {
        try {
            long jLongValue = ((Long) f6907a.d().getUpper()).longValue();
            if (i2 == 0) {
                return 0L;
            }
            if (i2 == 1) {
                return jLongValue;
            }
            int length = f6913g.length - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                }
                Rational[] rationalArr = f6913g;
                if (jLongValue != ((long) (rationalArr[length].doubleValue() * 1.0E9d)) && jLongValue >= ((long) (rationalArr[length].doubleValue() * 1.0E9d))) {
                    length--;
                }
            }
            int i3 = length + (i2 - 1);
            Rational[] rationalArr2 = f6913g;
            if (i3 >= rationalArr2.length) {
                return -1L;
            }
            return ((long) (rationalArr2[i3].doubleValue() * 1.0E9d)) > ((Long) f6907a.d().getUpper()).longValue() ? ((Long) f6907a.c().getUpper()).longValue() : (long) (rationalArr2[i3].doubleValue() * 1.0E9d);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static boolean S1(CameraCharacteristics cameraCharacteristics) {
        int iY0;
        boolean z2 = false;
        if (cameraCharacteristics != null && !C0286o.f5595S0 && !T1(cameraCharacteristics) && (iY0 = Y0()) > 30 && iY0 <= 60) {
            CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
            if (cameraCharacteristics.get(key) != null) {
                Range[] rangeArr = (Range[]) cameraCharacteristics.get(key);
                int i2 = 0;
                while (true) {
                    if (i2 >= rangeArr.length) {
                        break;
                    }
                    if (((Integer) rangeArr[i2].getUpper()).intValue() >= iY0) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
                return !z2;
            }
        }
        return false;
    }

    public static Size T(List list, Size size, float f2, C0286o.e eVar) {
        Size size2;
        int size3 = list.size();
        Collections.sort(list, new g());
        Collections.reverse(list);
        float f3 = 1.0f;
        int i2 = 2200000;
        if (size.getWidth() * size.getHeight() > 2200000) {
            if (eVar == C0286o.e.MID) {
                f3 = 0.95f;
            } else if (eVar == C0286o.e.LOW) {
                i2 = 3000000;
                f3 = 0.1f;
            } else if (eVar == C0286o.e.ULTRA_LOW) {
                i2 = 300000;
                f3 = 0.04f;
            } else if (eVar == C0286o.e.OPTIMIZED_HIGH) {
                float width = 9000000.0f / (size.getWidth() * size.getHeight());
                if (width > 1.0f) {
                    return size;
                }
                f3 = width;
                i2 = 5000000;
            }
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size3 - 1) {
                size2 = size;
                break;
            }
            size2 = (Size) list.get(i3);
            if (L(size2, f2) && size2.getWidth() * size2.getHeight() <= size.getWidth() * size.getHeight() && (eVar.d() <= 0 || size2.getWidth() * size2.getHeight() <= Math.max(i2, size.getWidth() * size.getHeight() * f3))) {
                break;
            }
            i3++;
        }
        if (eVar == C0286o.e.OPTIMIZED_HIGH && W0(size2) < i2) {
            return T(list, size, f2, C0286o.e.HIGH);
        }
        if (eVar == C0286o.e.ULTRA_LOW && W0(size) == W0(size)) {
            return T(list, size, f2, C0286o.e.LOW);
        }
        if (eVar == C0286o.e.LOW) {
            W0(size2);
        }
        return size2;
    }

    public static int T0() {
        return f6916j[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX")];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean T1(CameraCharacteristics cameraCharacteristics) {
        if (cameraCharacteristics == null) {
            return false;
        }
        if (C0286o.f5595S0) {
            return true;
        }
        int iY0 = Y0();
        Size sizeZ0 = Z0();
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() != 1) {
            return false;
        }
        switch (W0(sizeZ0)) {
            case 921600:
                if (iY0 >= 48 && iY0 <= 60) {
                    if (!C0286o.f5642m.b("CAN_FORCE_720P_60") && !C0286o.f5642m.b("CAN_FORCE_1080P_60") && !C0286o.f5642m.b("CAN_FORCE_4K_60")) {
                        double outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(MediaRecorder.class, new Size(1280, 720)) / 1.0E9d;
                        if (outputMinFrameDuration <= 0.0d || ((int) (1.0d / outputMinFrameDuration)) < 60) {
                        }
                    }
                    return true;
                }
                if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_720P_120")) {
                    return true;
                }
                if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_720P_240")) {
                    return true;
                }
                return false;
            case 2073600:
                if (iY0 >= 48 && iY0 <= 60) {
                    if (!C0286o.f5642m.b("CAN_FORCE_1080P_60") && !C0286o.f5642m.b("CAN_FORCE_4K_60")) {
                        double outputMinFrameDuration2 = streamConfigurationMap.getOutputMinFrameDuration(MediaRecorder.class, new Size(1920, 1080)) / 1.0E9d;
                        if (outputMinFrameDuration2 <= 0.0d || ((int) (1.0d / outputMinFrameDuration2)) < 60) {
                        }
                    }
                    return true;
                }
                if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_1080P_120")) {
                    return true;
                }
                if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_1080P_240")) {
                    return true;
                }
                return false;
            case 8294400:
                if (iY0 < 48 || iY0 > 60) {
                    if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_4K_120")) {
                        return true;
                    }
                    if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_4K_240")) {
                        return true;
                    }
                } else {
                    if (C0286o.f5642m.b("CAN_FORCE_4K_60")) {
                        return true;
                    }
                    double outputMinFrameDuration3 = streamConfigurationMap.getOutputMinFrameDuration(MediaRecorder.class, new Size(3840, 2160)) / 1.0E9d;
                    if (outputMinFrameDuration3 > 0.0d && ((int) (1.0d / outputMinFrameDuration3)) >= 60) {
                        return true;
                    }
                }
                return false;
            case 33177600:
                if (iY0 >= 48 && iY0 <= 60) {
                    if (C0286o.f5642m.b("CAN_FORCE_8K_60")) {
                        return true;
                    }
                    double outputMinFrameDuration4 = streamConfigurationMap.getOutputMinFrameDuration(MediaRecorder.class, new Size(7680, 4320)) / 1.0E9d;
                    if (outputMinFrameDuration4 > 0.0d && ((int) (1.0d / outputMinFrameDuration4)) >= 60) {
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }

    public static int U(float f2, SizeF sizeF) {
        return Math.round((43.266f / ((float) Math.sqrt((sizeF.getWidth() * sizeF.getWidth()) + (sizeF.getHeight() * sizeF.getHeight())))) * f2);
    }

    public static Size U0() {
        Size size = new Size(0, 0);
        int iE = f6907a.f7068e ? C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT") : C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR");
        return iE != 0 ? iE != 1 ? iE != 2 ? size : new Size(3840, 2160) : new Size(1920, 1080) : new Size(1280, 720);
    }

    public static void U1(Context context, androidx.fragment.app.J j2, boolean z2, boolean z3) {
        String str;
        String str2;
        if (context == null) {
            return;
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            str = "?";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(com.riseupgames.proshot2.R.string.whats_new));
        if (z3) {
            str2 = " [" + str + "]";
        } else {
            str2 = "";
        }
        sb.append(str2);
        m mVarA2 = m.A2(sb.toString(), context.getString(com.riseupgames.proshot2.R.string.changelog), z2);
        if (j2 != null) {
            mVarA2.x2(j2, "dialog");
        }
    }

    public static int V() {
        int iE = C0286o.f5642m.e("FOCUS_PEAKING_COLOR_INDEX");
        if (iE == 1) {
            return -65536;
        }
        if (iE == 2) {
            return -16776961;
        }
        if (iE == 3) {
            return -1;
        }
        if (iE != 4) {
            return -16711936;
        }
        return C0286o.f5650q;
    }

    public static int V0() {
        int iE = C0286o.f5642m.e("USER_PREFS_TIMER_INDEX");
        if (iE == 0) {
            return 0;
        }
        if (iE == 1) {
            return 1;
        }
        if (iE == 2) {
            return 3;
        }
        if (iE == 3) {
            return 7;
        }
        if (iE != 4) {
            return iE != 5 ? 0 : 15;
        }
        return 10;
    }

    public static void V1(String str, AbstractActivityC0157u abstractActivityC0157u) {
        if (abstractActivityC0157u != null) {
            abstractActivityC0157u.runOnUiThread(new a(abstractActivityC0157u, str));
        }
    }

    public static String W(float f2) {
        float fRound = Math.round(f2 * 10.0f) / 10.0f;
        return fRound >= 10.0f ? String.format("%d", Integer.valueOf((int) fRound)) : String.format("%.1f", Float.valueOf(fRound));
    }

    public static int W0(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static boolean W1(CameraCharacteristics cameraCharacteristics) {
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() != 0) {
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList X(CameraManager cameraManager, boolean z2) throws CameraAccessException {
        Integer num;
        List listAsList;
        CameraCharacteristics cameraCharacteristics;
        int i2;
        boolean z3;
        if (f6908b != null && z2 && !C0286o.l1) {
            return f6908b;
        }
        if (f6910d != null && !z2 && !C0286o.l1) {
            return f6910d;
        }
        C0286o.l1 = false;
        ArrayList arrayList = new ArrayList();
        String[] strArrZ = Z(cameraManager);
        for (String str : strArrZ) {
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i3 = 30;
        int i4 = 11;
        if (Build.VERSION.SDK_INT >= 30) {
            for (String str2 : strArrZ) {
                try {
                    CameraCharacteristics cameraCharacteristics2 = cameraManager.getCameraCharacteristics(str2);
                    CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                    if (cameraCharacteristics2.get(key) != null && m((int[]) cameraCharacteristics2.get(key), 11)) {
                        int iU0 = u0(cameraCharacteristics2);
                        for (String str3 : cameraCharacteristics2.getPhysicalCameraIds()) {
                            arrayList2.add(str3);
                            CameraCharacteristics cameraCharacteristics3 = cameraManager.getCameraCharacteristics(str3);
                            if (z2 || arrayList.contains(str3)) {
                                int iU02 = u0(cameraCharacteristics3);
                                if (iU0 + 2 >= iU02 && iU0 - 2 <= iU02) {
                                    arrayList3.add(str3);
                                } else if (!arrayList.contains(str3)) {
                                    arrayList.add(str3);
                                }
                            } else {
                                arrayList.add(str3);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        String str4 = Build.MANUFACTURER + " " + Build.MODEL;
        boolean zL1 = l1();
        int i5 = 1;
        if (C0286o.f5642m != null && !zL1) {
            ArrayList arrayList4 = new ArrayList();
            for (int i6 = 0; i6 < 100; i6++) {
                String str5 = "" + i6;
                try {
                    if (cameraManager.getCameraCharacteristics(str5) != null) {
                        arrayList4.add(str5);
                    }
                } catch (Exception unused2) {
                }
            }
            for (Map.Entry entry : C0286o.f5579K0.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (str6.equalsIgnoreCase(str4)) {
                    arrayList4.remove(str7);
                }
            }
            try {
                listAsList = Arrays.asList(cameraManager.getCameraIdList());
            } catch (CameraAccessException unused3) {
                listAsList = null;
            }
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                String str8 = (String) it.next();
                try {
                    cameraCharacteristics = cameraManager.getCameraCharacteristics(str8);
                } catch (Exception unused4) {
                }
                if (cameraCharacteristics != null) {
                    CameraCharacteristics.Key key2 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                    if (cameraCharacteristics.get(key2) == null || !m((int[]) cameraCharacteristics.get(key2), i4)) {
                        if (!arrayList.contains(str8) && !arrayList2.contains(str8) && !arrayList3.contains(str8) && listAsList != null && !listAsList.contains(str8)) {
                            j jVar = new j(str8, cameraManager);
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    i2 = 0;
                                    break;
                                }
                                j jVar2 = new j((String) it2.next(), cameraManager);
                                if (jVar2.f6952e == jVar.f6952e && jVar2.f6954g == jVar.f6954g) {
                                    i2 = i5;
                                    break;
                                }
                            }
                            if (jVar.f6952e > i5) {
                                if (Build.VERSION.SDK_INT >= i3) {
                                    Iterator it3 = arrayList.iterator();
                                    z3 = false;
                                    while (it3.hasNext()) {
                                        try {
                                            CameraCharacteristics cameraCharacteristics4 = cameraManager.getCameraCharacteristics((String) it3.next());
                                            CameraCharacteristics.Key key3 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
                                            if (cameraCharacteristics4.get(key3) != null && m((int[]) cameraCharacteristics4.get(key3), i4)) {
                                                Iterator<String> it4 = cameraCharacteristics4.getPhysicalCameraIds().iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        j jVar3 = new j(it4.next(), cameraManager);
                                                        if (jVar3.f6952e == jVar.f6952e && jVar3.f6954g == jVar.f6954g) {
                                                            z3 = true;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        i4 = 11;
                                    }
                                } else {
                                    z3 = false;
                                }
                                if (i2 == 0 && !z3) {
                                    arrayList.add(str8);
                                }
                            }
                        }
                    }
                }
                i3 = 30;
                i4 = 11;
                i5 = 1;
            }
        }
        n0.T t2 = C0286o.f5642m;
        String[] strArrSplit = (t2 != null ? t2.g("CAMERA_ID_BLACKLIST") : "").split(",");
        ArrayList arrayList5 = new ArrayList(arrayList);
        if (strArrSplit != null && strArrSplit.length > 0) {
            for (String str9 : strArrSplit) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    String str10 = (String) it5.next();
                    if (str9.equals(str10)) {
                        arrayList5.remove(str10);
                    }
                }
            }
        }
        Iterator it6 = arrayList5.iterator();
        int i7 = 0;
        int i8 = 0;
        while (it6.hasNext()) {
            try {
                Integer num2 = (Integer) cameraManager.getCameraCharacteristics((String) it6.next()).get(CameraCharacteristics.LENS_FACING);
                if (num2 != null) {
                    if (num2.intValue() == 0) {
                        i8++;
                    } else if (num2.intValue() == 1) {
                        i7++;
                    }
                }
            } catch (Exception unused6) {
            }
        }
        ArrayList arrayList6 = (ArrayList) arrayList5.clone();
        Collections.reverse(arrayList6);
        Iterator it7 = arrayList6.iterator();
        int i9 = i8;
        while (it7.hasNext()) {
            String str11 = (String) it7.next();
            if (i9 > 6) {
                try {
                    Integer num3 = (Integer) cameraManager.getCameraCharacteristics(str11).get(CameraCharacteristics.LENS_FACING);
                    if (num3 != null && num3.intValue() == 0) {
                        arrayList5.remove(str11);
                        i9--;
                    }
                } catch (Exception unused7) {
                }
            }
        }
        Iterator it8 = arrayList6.iterator();
        while (it8.hasNext()) {
            String str12 = (String) it8.next();
            if (i7 > 6) {
                try {
                    num = (Integer) cameraManager.getCameraCharacteristics(str12).get(CameraCharacteristics.LENS_FACING);
                } catch (Exception unused8) {
                }
                if (num != null) {
                    if (num.intValue() == 1) {
                        try {
                            arrayList5.remove(str12);
                            i7--;
                        } catch (Exception unused9) {
                        }
                    }
                }
            }
        }
        if (z2) {
            ArrayList arrayList7 = (ArrayList) arrayList5.clone();
            f6908b = arrayList7;
            return arrayList7;
        }
        ArrayList arrayList8 = (ArrayList) arrayList5.clone();
        f6910d = arrayList8;
        return arrayList8;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int X0() {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.T.X0():int");
    }

    public static String X1(int i2) {
        if (i2 == -1) {
            return "-- : -- : --";
        }
        return String.format("%02d:%02d:%02d", Long.valueOf((i2 / 3600) % 24), Long.valueOf((i2 / 60) % 60), Long.valueOf(i2 % 60));
    }

    public static ArrayList Y(int i2) {
        return (ArrayList) f6909c.get(Integer.valueOf(i2));
    }

    public static int Y0() {
        return C0286o.f5574I == 2 ? f6907a.f7068e ? C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_FRONT_CAMERA") : C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA") : f6907a.f7068e ? C0286o.f5642m.e("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA") : C0286o.f5642m.e("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA");
    }

    public static String Y1(int i2) {
        if (i2 == -1) {
            return "--:--";
        }
        return String.format("%02d:%02d", Long.valueOf(i2 / 60), Long.valueOf(i2 % 60));
    }

    public static String[] Z(CameraManager cameraManager) throws CameraAccessException {
        String[] strArr = f6911e;
        if (strArr != null) {
            return strArr;
        }
        String[] cameraIdList = new String[0];
        try {
            cameraIdList = cameraManager.getCameraIdList();
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        for (String str : cameraIdList) {
            try {
                if (cameraManager.getCameraCharacteristics(str) == null) {
                    Log.d("CC is null!", "");
                }
            } catch (Exception unused2) {
                arrayList.add(str);
            }
        }
        String str2 = Build.MANUFACTURER + " " + Build.MODEL;
        for (Map.Entry entry : C0286o.f5579K0.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str3.equalsIgnoreCase(str2)) {
                arrayList.add(str4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str5 : cameraIdList) {
            Iterator it = arrayList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (((String) it.next()).equals(str5)) {
                    z2 = true;
                }
            }
            if (!z2) {
                arrayList2.add(str5);
            }
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        f6911e = strArr2;
        return strArr2;
    }

    public static Size Z0() {
        Size size;
        Size size2 = new Size(0, 0);
        C0569f c0569f = f6907a;
        if (c0569f == null) {
            return size2;
        }
        int iE = c0569f.f7068e ? C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_FRONT_CAMERA") : C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA");
        if (C0286o.f5574I == 2) {
            iE = f6907a.f7068e ? C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_FRONT_CAMERA") : C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA");
        }
        if (iE == 0) {
            return new Size(1280, 720);
        }
        if (iE == 1) {
            return new Size(1920, 1080);
        }
        if (iE == 2) {
            return new Size(3840, 2160);
        }
        if (iE != 3) {
            return size2;
        }
        if (C0286o.f5595S0) {
            return new Size(7680, 4320);
        }
        if (f6907a.f7058a1 == null && C0286o.f5642m.b("CAN_FORCE_8K_30")) {
            return new Size(7680, 4320);
        }
        C0569f c0569f2 = f6907a;
        return (c0569f2.f7058a1 != null || (size = c0569f2.f7067d1) == null) ? new Size(7680, 4320) : size;
    }

    public static MotionEvent Z1(View view, View view2, MotionEvent motionEvent) {
        if (!view.isAttachedToWindow() || !view2.isAttachedToWindow()) {
            return motionEvent;
        }
        view2.getLocationOnScreen(new int[2]);
        int pointerCount = motionEvent.getPointerCount();
        float[] fArr = new float[pointerCount];
        float[] fArr2 = new float[pointerCount];
        int[] iArr = new int[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            fArr[i2] = A(view, motionEvent, i2) - r2[0];
            fArr2[i2] = B(view, motionEvent, i2) - r2[1];
            iArr[i2] = motionEvent.getPointerId(i2);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerPropertiesArr[i3] = pointerProperties;
            motionEvent.getPointerProperties(i3, pointerProperties);
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoordsArr[i3] = pointerCoords;
            motionEvent.getPointerCoords(i3, pointerCoords);
            MotionEvent.PointerCoords pointerCoords2 = pointerCoordsArr[i3];
            pointerCoords2.x = fArr[i3];
            pointerCoords2.y = fArr2[i3];
        }
        return MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), 0);
    }

    public static Point a0(Context context) {
        if (context == null) {
            return new Point();
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            return new Point(bounds.width(), bounds.height() - windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.displayCutout()).top);
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point;
    }

    public static double a1(Size size) {
        return Math.sqrt(W0(size) / W0(new Size(3840, 2160))) * 4.0d;
    }

    public static void a2(AbstractActivityC0157u abstractActivityC0157u) {
        if (abstractActivityC0157u == null) {
            return;
        }
        f6920n.clear();
        Point pointQ0 = Q0(abstractActivityC0157u);
        int i2 = pointQ0.x;
        int i3 = pointQ0.y;
        Rect rect = new Rect(0, 0, (int) y(100.0f), i3);
        Rect rect2 = new Rect(i2 - ((int) y(100.0f)), 0, i2, i3);
        Rect rect3 = new Rect(0, 0, i2, (int) y(100.0f));
        Rect rect4 = new Rect(0, i3 - ((int) y(100.0f)), i2, i3);
        f6920n.add(rect);
        f6920n.add(rect2);
        f6920n.add(rect3);
        f6920n.add(rect4);
        abstractActivityC0157u.getWindow().setSystemGestureExclusionRects(f6920n);
    }

    public static String b0(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("WTF", "couldn't find package name");
            return "";
        }
    }

    public static Point b1(View view, ViewGroup viewGroup) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        viewGroup.offsetDescendantRectToMyCoords(view, rect);
        return new Point(rect.top, rect.left);
    }

    public static Bitmap b2(Bitmap bitmap, int i2) {
        int iS0 = s0(i2);
        Matrix matrix = new Matrix();
        matrix.postRotate(iS0);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Range c0(Range[] rangeArr, int i2) {
        for (Range range : rangeArr) {
            int iIntValue = ((Integer) range.getLower()).intValue();
            int iIntValue2 = ((Integer) range.getUpper()).intValue();
            if (iIntValue2 >= i2 && iIntValue == iIntValue2) {
                return range;
            }
        }
        return w0(rangeArr, i2);
    }

    public static boolean c1(float f2, float f3) {
        return Math.floor((double) (f2 * 1000.0f)) == Math.floor((double) (f3 * 1000.0f));
    }

    public static boolean c2() {
        return t1();
    }

    public static Matrix d0(int i2, int i3, boolean z2) {
        if (i2 == 90 && i3 == 1) {
            Matrix matrix = new Matrix();
            matrix.postRotate(90);
            return matrix;
        }
        if ((i2 == 90 || i2 == 270) && i3 == 8) {
            Matrix matrix2 = new Matrix();
            matrix2.postRotate((i2 == 270 && z2) ? 180 : 0);
            return matrix2;
        }
        if (i2 == 270 && i3 == 0 && !z2) {
            Matrix matrix3 = new Matrix();
            matrix3.postRotate(180);
            return matrix3;
        }
        if (i2 != 270 || i3 != 1) {
            return null;
        }
        Matrix matrix4 = new Matrix();
        matrix4.postRotate(-90);
        return matrix4;
    }

    public static boolean d1(CameraManager cameraManager, String str) throws CameraAccessException {
        String strE0 = E0(cameraManager);
        if (strE0 == null) {
            return false;
        }
        if (strE0.equals(str)) {
            return true;
        }
        try {
            Iterator<String> it = cameraManager.getCameraCharacteristics(strE0).getPhysicalCameraIds().iterator();
            while (it.hasNext()) {
                if (it.next().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean d2() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        if (Arrays.stream(C0286o.f5571G0).anyMatch(new Predicate() { // from class: q0.Q
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.G1(str, (String) obj);
            }
        })) {
            return true;
        }
        return C0286o.f5642m.b("BRACKETING_PATCH");
    }

    public static int e0(int i2, int i3) {
        if (i2 == 90 && i3 == 1) {
            return 90;
        }
        if ((i2 == 90 || i2 == 270) && i3 == 8) {
            return 180;
        }
        return (i2 == 270 && i3 == 1) ? -90 : 0;
    }

    public static boolean e1() {
        int i2 = C0286o.f5574I;
        return i2 == 1 || i2 == 2 || (i2 == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1);
    }

    public static void e2(View view, Context context, boolean z2, boolean z3) {
        if (context == null) {
            return;
        }
        if (!z2 || z3) {
            int iE = C0286o.f5642m.e("USER_PREFS_APP_SOUNDS_VIBRATE_SILENT");
            if (z3) {
                iE = 2;
            }
            if (iE == 1) {
                view.playSoundEffect(0);
            } else if (iE == 2 && view != null) {
                view.performHapticFeedback(8);
            }
        }
    }

    public static CameraCharacteristics f0(String str) {
        j jVarB0 = B0(str);
        if (jVarB0 == null) {
            return null;
        }
        return jVarB0.f6951d;
    }

    public static boolean f1() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(C0286o.f5577J0).anyMatch(new Predicate() { // from class: q0.K
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.A1(str, (String) obj);
            }
        });
    }

    public static C0272a g0(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? new C0272a() : C0286o.f5642m.c("USER_PREFS_CUSTOM2_CAMERA_MODE_SETTINGS_LIST") : C0286o.f5642m.c("USER_PREFS_CUSTOM1_CAMERA_MODE_SETTINGS_LIST") : C0286o.f5642m.c("USER_PREFS_MANUAL_MODE_SETTINGS_LIST") : C0286o.f5642m.c("USER_PREFS_PROGRAM_MODE_SETTINGS_LIST") : C0286o.f5642m.c("USER_PREFS_AUTO_MODE_SETTINGS_LIST");
    }

    public static boolean g1() {
        final String str = Build.MODEL;
        if (Arrays.stream(C0286o.f5669z0).anyMatch(new Predicate() { // from class: q0.J
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.B1(str, (String) obj);
            }
        })) {
            return true;
        }
        return q1() && !p1();
    }

    public static ArrayList h0(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            arrayList2.add(viewGroup.getChildAt(i2));
        }
        return arrayList2;
    }

    public static boolean h1() {
        TotalCaptureResult totalCaptureResult;
        long jS0 = S0(g0(C0286o.f5572H).f5522c);
        if (jS0 == 0 && (totalCaptureResult = C0286o.f5591Q0) != null) {
            CaptureResult.Key key = CaptureResult.SENSOR_EXPOSURE_TIME;
            if (totalCaptureResult.get(key) != null) {
                TotalCaptureResult totalCaptureResult2 = C0286o.f5591Q0;
                CaptureResult.Key key2 = CaptureResult.SENSOR_SENSITIVITY;
                if (totalCaptureResult2.get(key2) != null) {
                    Integer num = (Integer) C0286o.f5591Q0.get(key2);
                    jS0 = (C0286o.f5572H < 1 || k0().f5521b <= 0) ? ((Long) C0286o.f5591Q0.get(key)).longValue() : (long) Math.min(((Long) f6907a.d().getUpper()).longValue(), r1.longValue() / (A0(k0().f5521b) / num.intValue()));
                }
            }
        }
        return jS0 >= 66000000;
    }

    public static ArrayList i0(CameraManager cameraManager, int i2) throws CameraAccessException {
        j jVar;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = X(cameraManager, true).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    if (num != null && num.intValue() == C0286o.f5576J && streamConfigurationMap.isOutputSupportedFor(i2)) {
                        arrayList.add(str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                j jVarC0 = C0((String) it2.next(), i2);
                if (jVarC0.f6956i.getWidth() * jVarC0.f6956i.getHeight() >= 921600 && (!jVarC0.f6955h || jVarC0.f6956i.getWidth() * jVarC0.f6956i.getHeight() >= 3145728)) {
                    if (jVarC0.f6952e > 1 && (C0286o.f5642m.e("LENS_MODE") != C0286o.f.LEGACY.d() || jVarC0.f6959l)) {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            jVar = null;
                            if (!it3.hasNext()) {
                                z2 = false;
                                break;
                            }
                            j jVar2 = (j) it3.next();
                            if (jVar2.f6952e == jVarC0.f6952e) {
                                if (W0(jVarC0.f6956i) > W0(jVar2.f6956i) && !jVar2.f6957j) {
                                    arrayList2.add(jVarC0);
                                } else if (W0(jVarC0.f6956i) < W0(jVar2.f6956i) || !jVarC0.f6957j) {
                                    z2 = true;
                                } else {
                                    arrayList2.add(jVarC0);
                                }
                                z2 = true;
                                jVar = jVar2;
                            }
                        }
                        if (jVar != null) {
                            arrayList2.remove(jVar);
                        }
                        if (!z2) {
                            arrayList2.add(jVarC0);
                        }
                    }
                }
            }
            arrayList.clear();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList.add(((j) it4.next()).f6949b);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return arrayList;
    }

    public static boolean i1() {
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        return str.toUpperCase().contains("GOOGLE") && str.toUpperCase().contains("PIXEL");
    }

    public static float j0(boolean z2) {
        float fD;
        int iE = C0286o.f5642m.e("SELECTED_ASPECT_RATIO");
        if (iE == 0) {
            fD = C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_WIDTH") / C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_HEIGHT");
        } else if (iE != 1) {
            fD = 1.33f;
            if (iE != 2 && iE == 3) {
                fD = 1.0f;
            }
        } else {
            fD = 1.78f;
        }
        if (z2) {
            return 1.78f;
        }
        return fD;
    }

    public static boolean j1(CameraCharacteristics cameraCharacteristics) {
        if (cameraCharacteristics == null) {
            return false;
        }
        return Y0() > (S1(cameraCharacteristics) ? 30 : 60);
    }

    public static boolean k() {
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        for (int i2 = 0; i2 < codecInfos.length; i2++) {
            if (codecInfos[i2].isEncoder()) {
                for (String str : codecInfos[i2].getSupportedTypes()) {
                    if (str.equals("video/hevc")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static C0272a k0() {
        return g0(C0286o.f5642m.e("CurrentCameraMode"));
    }

    public static boolean k1() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(C0286o.f5575I0).anyMatch(new Predicate() { // from class: q0.S
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.C1(str, (String) obj);
            }
        });
    }

    public static void l(final View view, final int i2, final int i3, long j2) {
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (j2 == 0) {
            layoutParams.width = i2;
            layoutParams.height = i3;
            view.setLayoutParams(layoutParams);
            view.requestLayout();
            return;
        }
        final int width = view.getWidth();
        final int height = view.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.25f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q0.P
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                T.y1(width, i2, height, i3, layoutParams, view, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public static double l0(boolean z2) {
        int iE = C0286o.f5642m.e("USER_PREFS_IMAGE_RESOLUTION_REDUCED_MODE");
        if (z2) {
            iE = 0;
        }
        return y0(iE);
    }

    public static boolean l1() {
        if (!C0286o.f5642m.b("DEVELOPER_CONTROL_LENS_HACK")) {
            return true;
        }
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        return Arrays.stream(C0286o.f5667y0).anyMatch(new Predicate() { // from class: q0.M
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.D1(str, (String) obj);
            }
        });
    }

    public static boolean m(int[] iArr, int i2) {
        if (iArr == null) {
            return false;
        }
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static String m0(Context context) {
        int iA0 = A0(g0(C0286o.f5572H).f5521b);
        if (iA0 == 0) {
            return context.getString(com.riseupgames.proshot2.R.string.auto);
        }
        return "" + iA0;
    }

    public static boolean m1(int i2) {
        return i2 == 0 || i2 == 8;
    }

    public static Bitmap n(RenderScript renderScript, Bitmap bitmap, float f2, Context context) {
        if (renderScript != null && bitmap != null) {
            try {
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap);
                Allocation allocationCreateTyped = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                scriptIntrinsicBlurCreate.setRadius(f2);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
                allocationCreateTyped.copyTo(bitmapCopy);
                allocationCreateFromBitmap.destroy();
                allocationCreateTyped.destroy();
                scriptIntrinsicBlurCreate.destroy();
                return bitmapCopy;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static long n0() {
        TotalCaptureResult totalCaptureResult;
        long jS0 = S0(g0(C0286o.f5572H).f5522c);
        if (jS0 != 0 || (totalCaptureResult = C0286o.f5591Q0) == null) {
            return jS0;
        }
        CaptureResult.Key key = CaptureResult.SENSOR_EXPOSURE_TIME;
        if (totalCaptureResult.get(key) == null) {
            return jS0;
        }
        TotalCaptureResult totalCaptureResult2 = C0286o.f5591Q0;
        CaptureResult.Key key2 = CaptureResult.SENSOR_SENSITIVITY;
        if (totalCaptureResult2.get(key2) == null) {
            return jS0;
        }
        Integer num = (Integer) C0286o.f5591Q0.get(key2);
        return (C0286o.f5572H < 1 || k0().f5521b <= 0) ? ((Long) C0286o.f5591Q0.get(key)).longValue() : (long) Math.min(((Long) f6907a.d().getUpper()).longValue(), r1.longValue() / (A0(k0().f5521b) / num.intValue()));
    }

    public static boolean n1() {
        return n0() >= 500000000;
    }

    public static void o(View view, Bitmap bitmap, int i2, float f2) {
        new Handler().postDelayed(new b(view, bitmap, f2), i2);
    }

    public static String o0(Context context) {
        long jS0 = S0(k0().f5522c);
        return jS0 == 0 ? context.getString(com.riseupgames.proshot2.R.string.auto) : x(jS0 / 1.0E9d);
    }

    public static boolean o1() {
        final String str = Build.MANUFACTURER + " " + Build.MODEL;
        if (Arrays.stream(C0286o.f5573H0).anyMatch(new Predicate() { // from class: q0.O
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return T.E1(str, (String) obj);
            }
        })) {
            return true;
        }
        return s1();
    }

    public static void p(CameraManager cameraManager) throws CameraAccessException {
        ArrayList arrayListX = X(cameraManager, false);
        f6909c.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(256);
        if (Build.VERSION.SDK_INT >= 34) {
            arrayList.add(4101);
        }
        arrayList.add(35);
        arrayList.add(1212500294);
        arrayList.add(32);
        arrayList.add(37);
        arrayList.add(38);
        arrayList.add(36);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            f6909c.put(num, new ArrayList());
            Iterator it2 = arrayListX.iterator();
            while (it2.hasNext()) {
                ((ArrayList) f6909c.get(num)).add(new j((String) it2.next(), cameraManager, num.intValue()));
            }
        }
    }

    public static String p0(Context context) {
        int i2 = k0().f5523d;
        if (i2 == 1) {
            return context.getString(com.riseupgames.proshot2.R.string.auto);
        }
        if (i2 == 2) {
            return "3000K";
        }
        if (i2 == 3) {
            return "4200K";
        }
        if (i2 == 5) {
            return "5200K";
        }
        if (i2 == 6 || i2 == 8) {
            return "6000K";
        }
        if (i2 != 6500) {
            return context.getString(com.riseupgames.proshot2.R.string.auto);
        }
        int iIntValue = k0().f5524e;
        if (iIntValue < ((Integer) f6907a.f7069e0.getLower()).intValue()) {
            iIntValue = ((Integer) f6907a.f7069e0.getLower()).intValue();
        } else if (iIntValue > ((Integer) f6907a.f7069e0.getUpper()).intValue()) {
            iIntValue = ((Integer) f6907a.f7069e0.getUpper()).intValue();
        }
        return iIntValue + "K";
    }

    private static boolean p1() {
        return (Build.MANUFACTURER + " " + Build.MODEL).contains("OnePlus ONEPLUS A6003");
    }

    public static int q(int i2, int i3, int i4, int i5) {
        int i6 = 1;
        if (i2 > i4 || i3 > i5) {
            int i7 = i2 / 2;
            int i8 = i3 / 2;
            while (i7 / i6 >= i4 && i8 / i6 >= i5) {
                i6 *= 2;
            }
        }
        return i6;
    }

    public static int q0() {
        return AbstractC0630a.j(C0286o.f5650q, 127);
    }

    public static boolean q1() {
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        return str.toUpperCase().contains("ONEPLUS") || str.toUpperCase().contains("ONE PLUS") || str.toUpperCase().contains("ONE-PLUS") || str.toUpperCase().contains("ONE_PLUS") || str.toUpperCase().contains("ONE+");
    }

    public static boolean r(CameraCharacteristics cameraCharacteristics, int i2) {
        Range<Integer>[] highSpeedVideoFpsRangesFor;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        for (Size size : streamConfigurationMap.getOutputSizes(MediaRecorder.class)) {
            if (size.getWidth() == 3840 && size.getHeight() == 2160 && (highSpeedVideoFpsRangesFor = streamConfigurationMap.getHighSpeedVideoFpsRangesFor(new Size(3840, 2160))) != null && highSpeedVideoFpsRangesFor.length > 0) {
                int iIntValue = 0;
                for (Range<Integer> range : highSpeedVideoFpsRangesFor) {
                    if (iIntValue < ((Integer) range.getUpper()).intValue()) {
                        iIntValue = ((Integer) range.getUpper()).intValue();
                    }
                }
                if (iIntValue >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int r0(float f2) {
        float[] fArr = {0.0f, 0.0f, f};
        AbstractC0630a.d(C0286o.f5650q, fArr);
        float f3 = fArr[2] * f2;
        fArr[2] = Math.max(0.0f, Math.min(1.0f, f3));
        fArr[1] = fArr[1] * f2;
        return AbstractC0630a.a(fArr);
    }

    public static boolean r1(View view, View view2, Point point) {
        Rect rect = new Rect();
        view2.getGlobalVisibleRect(rect);
        return ((float) Math.hypot((double) (((float) point.x) - (((float) rect.left) + (((float) rect.width()) / 2.0f))), (double) (((float) point.y) - (((float) rect.top) + (((float) rect.height()) / 2.0f))))) <= ((float) view.getWidth()) / 2.0f;
    }

    public static boolean s(CameraCharacteristics cameraCharacteristics, int i2) {
        Range<Integer>[] highSpeedVideoFpsRangesFor;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        for (Size size : streamConfigurationMap.getOutputSizes(MediaRecorder.class)) {
            if (size.getWidth() == 7680 && size.getHeight() == 4320 && (highSpeedVideoFpsRangesFor = streamConfigurationMap.getHighSpeedVideoFpsRangesFor(new Size(7680, 4320))) != null && highSpeedVideoFpsRangesFor.length > 0) {
                int iIntValue = 0;
                for (Range<Integer> range : highSpeedVideoFpsRangesFor) {
                    if (iIntValue < ((Integer) range.getUpper()).intValue()) {
                        iIntValue = ((Integer) range.getUpper()).intValue();
                    }
                }
                if (iIntValue >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int s0(int i2) {
        if (i2 == 6) {
            return 90;
        }
        if (i2 == 3) {
            return 180;
        }
        return i2 == 8 ? -90 : 0;
    }

    public static boolean s1() {
        return (Build.MANUFACTURER + " " + Build.MODEL).toUpperCase().contains("SAMSUNG");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean t(android.view.View r6, int r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.T.t(android.view.View, int, int, int):boolean");
    }

    public static h t0(int i2) {
        h hVar = h.FLASH_OFF;
        if (hVar.d() == i2) {
            return hVar;
        }
        h hVar2 = h.FLASH_AUTO;
        if (hVar2.d() == i2) {
            return hVar2;
        }
        h hVar3 = h.FLASH_ON;
        if (hVar3.d() == i2) {
            return hVar3;
        }
        h hVar4 = h.FLASH_TORCH;
        return hVar4.d() == i2 ? hVar4 : hVar;
    }

    public static boolean t1() {
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        return str.toUpperCase().contains("SAMSUNG") && str.toUpperCase().contains("SM-G92");
    }

    public static boolean u(View view, int i2, int i3, Point point) {
        h0(view);
        Rect rect = new Rect();
        View viewFindViewById = view.findViewById(com.riseupgames.proshot2.R.id.uiButtons);
        if (viewFindViewById == null) {
            return false;
        }
        viewFindViewById.getGlobalVisibleRect(rect);
        return rect.contains(i2, i3) && rect.contains(point.x, point.y);
    }

    public static int u0(CameraCharacteristics cameraCharacteristics) {
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS;
        if (cameraCharacteristics.get(key) == null || ((float[]) cameraCharacteristics.get(key)).length <= 0) {
            return 0;
        }
        float[] fArr = (float[]) cameraCharacteristics.get(key);
        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE;
        if (key2 == null) {
            return 0;
        }
        return U(fArr[0], (SizeF) cameraCharacteristics.get(key2));
    }

    public static boolean u1() {
        String str = Build.MANUFACTURER + " " + Build.MODEL;
        return str.toUpperCase().contains("SAMSUNG") && str.toUpperCase().contains("SM-G93");
    }

    public static Size v(Size[] sizeArr, int i2, int i3, int i4, int i5, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<Size> arrayList3 = new ArrayList();
        float width = size.getWidth() / size.getHeight();
        for (Size size2 : sizeArr) {
            float width2 = size2.getWidth() / size2.getHeight();
            if (size2.getWidth() <= i4 && size2.getHeight() <= i5 && Math.abs(width2 - width) <= 0.0875f) {
                if (size2.getWidth() < i2 || size2.getHeight() < i3) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
            if (Math.abs(width2 - width) <= 0.0875f) {
                arrayList3.add(size2);
            }
        }
        if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
            arrayList3.sort(new g());
            for (Size size3 : arrayList3) {
                if (W0(size3) >= 691200) {
                    return size3;
                }
            }
            Size size4 = (Size) Collections.min(arrayList3, new g());
            if (W0(size4) >= 691200) {
                return size4;
            }
        }
        return arrayList.size() > 0 ? (Size) Collections.max(arrayList, new g()) : arrayList2.size() > 0 ? (Size) Collections.max(arrayList2, new g()) : sizeArr[0];
    }

    public static Short4 v0() {
        int iV = V();
        return new Short4((short) Color.red(iV), (short) Color.green(iV), (short) Color.blue(iV), (short) 255);
    }

    public static boolean v1() {
        return C0286o.f5574I == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 0;
    }

    public static String w(double d2) {
        if (d2 == 0.0d) {
            return "0/0";
        }
        if (d2 < 3.3333333333333335E-5d) {
            return d2 > 2.5E-5d ? "1/32000" : "1/~";
        }
        Rational rationalP = P(d2);
        double dDoubleValue = rationalP.doubleValue();
        if (dDoubleValue >= 1.0d) {
            return new DecimalFormat("#.##").format(dDoubleValue);
        }
        return rationalP.getNumerator() + "/" + rationalP.getDenominator();
    }

    private static Range w0(Range[] rangeArr, int i2) {
        boolean z2;
        Range rangeCreate = Range.create((Integer) rangeArr[0].getLower(), (Integer) rangeArr[0].getUpper());
        ArrayList arrayList = new ArrayList();
        for (Range range : rangeArr) {
            if (((Integer) range.getUpper()).intValue() >= i2) {
                arrayList.add(range);
            }
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            int i3 = 9999;
            z2 = false;
            int i4 = 9999;
            while (it.hasNext()) {
                Range range2 = (Range) it.next();
                if (((Integer) range2.getLower()).intValue() <= i3 && ((Integer) range2.getUpper()).intValue() <= i4) {
                    Integer num = (Integer) range2.getLower();
                    int iIntValue = num.intValue();
                    int iIntValue2 = ((Integer) range2.getUpper()).intValue();
                    rangeCreate.extend(num, (Integer) range2.getUpper());
                    z2 = true;
                    i3 = iIntValue;
                    i4 = iIntValue2;
                }
            }
        } else {
            z2 = false;
        }
        if (arrayList.size() == 0 || !z2) {
            for (Range range3 : rangeArr) {
                if (((Integer) range3.getUpper()).intValue() > ((Integer) rangeCreate.getUpper()).intValue()) {
                    rangeCreate.extend(0, (Integer) range3.getUpper());
                }
            }
            for (Range range4 : rangeArr) {
                if (range4.getUpper() == rangeCreate.getUpper() && ((Integer) range4.getLower()).intValue() < ((Integer) rangeCreate.getLower()).intValue()) {
                    rangeCreate.extend((Integer) range4.getLower(), (Integer) rangeCreate.getUpper());
                }
            }
        }
        return rangeCreate;
    }

    public static boolean w1() {
        return C0286o.f5574I == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1;
    }

    public static String x(double d2) {
        double d3;
        double d4;
        double d5;
        if (d2 == 0.0d) {
            return "0/0";
        }
        if (d2 >= 1.0d) {
            return "" + ((int) Math.round(d2));
        }
        if (d2 < 3.3333333333333335E-5d) {
            return d2 > 2.5E-5d ? "1/32000" : "1/~";
        }
        double d6 = d2;
        double d7 = 0.0d;
        double d8 = 0.0d;
        double d9 = 1.0d;
        double d10 = 1.0d;
        while (true) {
            double dFloor = Math.floor(d6);
            d3 = (dFloor * d9) + d7;
            d4 = (dFloor * d8) + d10;
            d6 = 1.0d / (d6 - dFloor);
            d5 = d3 / d4;
            if (Math.abs(d2 - d5) <= 1.0E-24d * d2) {
                break;
            }
            d10 = d8;
            d8 = d4;
            d7 = d9;
            d9 = d3;
        }
        double d11 = d4 / d3;
        int i2 = (int) d11;
        if (i2 == 1) {
            return d5 < 1.0d ? d2 < 0.65d ? "1/2" : d2 < 0.85d ? "3/4" : "1" : new DecimalFormat("#.##").format(d2);
        }
        if (Math.abs((1.0d / d11) - d2) >= 0.01d) {
            return new DecimalFormat("#.##").format(d2);
        }
        return "1/" + i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Size x0(android.hardware.camera2.CameraCharacteristics r7, n0.C0286o.e r8, int r9) {
        /*
            android.util.Size r0 = F0(r7, r9)
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
            java.lang.Object r7 = r7.get(r1)
            android.hardware.camera2.params.StreamConfigurationMap r7 = (android.hardware.camera2.params.StreamConfigurationMap) r7
            java.util.List r7 = O0(r7, r9)
            int r9 = r7.size()
            r1 = 0
            if (r9 != 0) goto L1d
            android.util.Size r7 = new android.util.Size
            r7.<init>(r1, r1)
            return r7
        L1d:
            float r9 = j0(r1)
            n0.T r2 = n0.C0286o.f5642m
            java.lang.String r3 = "SELECTED_ASPECT_RATIO"
            int r2 = r2.e(r3)
            if (r2 == 0) goto L34
            n0.T r2 = n0.C0286o.f5642m
            int r2 = r2.e(r3)
            r3 = 3
            if (r2 != r3) goto L64
        L34:
            int r2 = n0.C0286o.f5574I
            r3 = 1
            if (r2 == r3) goto L64
            r4 = 2
            if (r2 == r4) goto L64
            n0.o$e r9 = n0.C0286o.e.HIGH
            r2 = 1068121457(0x3faa3d71, float:1.33)
            android.util.Size r4 = T(r7, r0, r2, r9)
            r5 = 1071896330(0x3fe3d70a, float:1.78)
            android.util.Size r9 = T(r7, r0, r5, r9)
            int r6 = r4.getWidth()
            int r4 = r4.getHeight()
            int r6 = r6 * r4
            int r4 = r9.getWidth()
            int r9 = r9.getHeight()
            int r4 = r4 * r9
            if (r6 <= r4) goto L62
            r9 = r2
            goto L65
        L62:
            r9 = r5
            goto L65
        L64:
            r3 = r1
        L65:
            n0.o$e r2 = n0.C0286o.e.HIGH
            android.util.Size r0 = T(r7, r0, r9, r2)
            android.util.Size r7 = T(r7, r0, r9, r8)
            if (r3 == 0) goto La6
            float r8 = j0(r1)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L90
            float r8 = j0(r1)
            float r8 = r8 / r9
            android.util.Size r9 = new android.util.Size
            int r0 = r7.getWidth()
            int r7 = r7.getHeight()
            float r7 = (float) r7
            float r7 = r7 / r8
            int r7 = (int) r7
            r9.<init>(r0, r7)
            r7 = r9
            goto La6
        L90:
            float r8 = j0(r1)
            float r9 = r9 / r8
            android.util.Size r8 = new android.util.Size
            int r0 = r7.getWidth()
            float r0 = (float) r0
            float r0 = r0 / r9
            int r9 = (int) r0
            int r7 = r7.getHeight()
            r8.<init>(r9, r7)
            r7 = r8
        La6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.T.x0(android.hardware.camera2.CameraCharacteristics, n0.o$e, int):android.util.Size");
    }

    public static boolean x1() {
        if (C0286o.f5595S0) {
            return true;
        }
        j jVar = f6907a.f7086m0;
        if ((jVar == null || !jVar.f6957j || O(jVar)) && !f6907a.f7068e) {
            int iY0 = Y0();
            int i2 = C0286o.f5574I;
            if (i2 == 1) {
                int iE = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA");
                if (iE != 0) {
                    if (iE != 1) {
                        if (iE != 2) {
                            if (iE == 3 && iY0 == 60 && C0286o.f5642m.b("CAN_FORCE_8K_60")) {
                                return true;
                            }
                        } else if (iY0 == 60 && C0286o.f5642m.b("CAN_FORCE_4K_60")) {
                            return true;
                        }
                    } else if (iY0 == 60 && C0286o.f5642m.b("CAN_FORCE_1080P_60")) {
                        return true;
                    }
                } else if (iY0 == 60 && C0286o.f5642m.b("CAN_FORCE_720P_60")) {
                    return true;
                }
            } else if (i2 == 2) {
                int iE2 = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA");
                if (iE2 != 0) {
                    if (iE2 != 1) {
                        if (iE2 == 2) {
                            if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_4K_120")) {
                                return true;
                            }
                            if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_4K_240")) {
                                return true;
                            }
                        }
                    } else {
                        if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_1080P_120")) {
                            return true;
                        }
                        if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_1080P_240")) {
                            return true;
                        }
                    }
                } else {
                    if (iY0 == 120 && C0286o.f5642m.b("CAN_FORCE_720P_120")) {
                        return true;
                    }
                    if (iY0 == 240 && C0286o.f5642m.b("CAN_FORCE_720P_240")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static float y(float f2) {
        return C0286o.f5578K * f2;
    }

    public static double y0(int i2) {
        C0569f c0569f = f6907a;
        return z0(new Size[]{c0569f.f7036Q, c0569f.f7038R, c0569f.f7040S, c0569f.f7042T, c0569f.f7044U}[i2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y1(int i2, int i3, int i4, int i5, ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        layoutParams.width = (int) (i2 + ((i3 - i2) * fFloatValue));
        layoutParams.height = (int) (i4 + ((i5 - i4) * fFloatValue));
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public static float z(float f2, Context context) {
        if (context == null) {
            return 0.0f;
        }
        return f2 * context.getResources().getDisplayMetrics().density;
    }

    public static double z0(Size size) {
        long jRound;
        double dW0 = W0(size) / 1000000.0d;
        if (dW0 <= 10.0d) {
            return dW0;
        }
        if (dW0 < 20.0d) {
            double d2 = dW0 - ((int) dW0);
            if (d2 >= 0.4d && d2 <= 0.6d) {
                return O1(dW0, 1);
            }
            jRound = Math.round(dW0);
        } else {
            jRound = Math.round(dW0);
        }
        return jRound;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int z1(Size size, Size size2) {
        return Double.compare(size.getWidth() * size.getHeight(), size2.getWidth() * size2.getHeight());
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        public boolean f6948a;

        /* renamed from: b, reason: collision with root package name */
        public String f6949b;

        /* renamed from: c, reason: collision with root package name */
        public String f6950c;

        /* renamed from: d, reason: collision with root package name */
        public CameraCharacteristics f6951d;

        /* renamed from: e, reason: collision with root package name */
        public int f6952e;

        /* renamed from: f, reason: collision with root package name */
        public float f6953f;

        /* renamed from: h, reason: collision with root package name */
        public boolean f6955h;

        /* renamed from: i, reason: collision with root package name */
        public Size f6956i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f6957j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f6958k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f6959l;

        /* renamed from: g, reason: collision with root package name */
        public int f6954g = 1;

        /* renamed from: m, reason: collision with root package name */
        public boolean f6960m = false;

        public j(String str, CameraManager cameraManager) throws CameraAccessException {
            b(str, cameraManager, 256);
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void b(java.lang.String r8, android.hardware.camera2.CameraManager r9, int r10) throws android.hardware.camera2.CameraAccessException {
            /*
                Method dump skipped, instructions count: 332
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: q0.T.j.b(java.lang.String, android.hardware.camera2.CameraManager, int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean d(int i2) {
            return i2 == 1144402265 || i2 == 1768253795 || i2 == 257;
        }

        public boolean c() {
            return this.f6957j && this.f6949b == this.f6950c && this.f6954g == C0286o.f5576J;
        }

        public j(String str, CameraManager cameraManager, int i2) throws CameraAccessException {
            b(str, cameraManager, i2);
        }
    }
}
