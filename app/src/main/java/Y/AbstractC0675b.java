package y;

import android.os.Handler;
import android.os.Looper;

/* renamed from: y.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0675b {
    static Handler a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
