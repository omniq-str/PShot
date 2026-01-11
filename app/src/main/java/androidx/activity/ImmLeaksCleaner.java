package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.f;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.i {

    /* renamed from: b, reason: collision with root package name */
    private static int f1193b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f1194c;

    /* renamed from: d, reason: collision with root package name */
    private static Field f1195d;

    /* renamed from: e, reason: collision with root package name */
    private static Field f1196e;

    /* renamed from: a, reason: collision with root package name */
    private Activity f1197a;

    private static void h() throws NoSuchFieldException, SecurityException {
        try {
            f1193b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f1195d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f1196e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f1194c = declaredField3;
            declaredField3.setAccessible(true);
            f1193b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.i
    public void d(androidx.lifecycle.k kVar, f.a aVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (aVar != f.a.ON_DESTROY) {
            return;
        }
        if (f1193b == 0) {
            h();
        }
        if (f1193b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f1197a.getSystemService("input_method");
            try {
                Object obj = f1194c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f1195d.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f1196e.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
