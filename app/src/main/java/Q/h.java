package q;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f6844c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static Set f6845d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    private static final Object f6846e = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final Context f6847a;

    /* renamed from: b, reason: collision with root package name */
    private final NotificationManager f6848b;

    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    private h(Context context) {
        this.f6847a = context;
        this.f6848b = (NotificationManager) context.getSystemService("notification");
    }

    public static h b(Context context) {
        return new h(context);
    }

    public boolean a() {
        return a.a(this.f6848b);
    }
}
