package r;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import q.h;
import s.f;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0588a {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f7181a = new Object();

    /* renamed from: r.a$a, reason: collision with other inner class name */
    static class C0062a {
        static Drawable a(Context context, int i2) {
            return context.getDrawable(i2);
        }
    }

    /* renamed from: r.a$b */
    static class b {
        static int a(Context context, int i2) {
            return context.getColor(i2);
        }
    }

    public static int a(Context context, String str) {
        A.c.c(str, "permission must be non-null");
        return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : h.b(context).a() ? 0 : -1;
    }

    public static int b(Context context, int i2) {
        return b.a(context, i2);
    }

    public static ColorStateList c(Context context, int i2) {
        return f.c(context.getResources(), i2, context.getTheme());
    }

    public static Drawable d(Context context, int i2) {
        return C0062a.a(context, i2);
    }

    public static File[] e(Context context) {
        return context.getExternalCacheDirs();
    }

    public static File[] f(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    public static boolean g(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    public static void h(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }
}
