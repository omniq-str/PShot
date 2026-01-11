package B;

import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* renamed from: B.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0089s {

    /* renamed from: B.s$a */
    public interface a {
        boolean c0(KeyEvent keyEvent);
    }

    public static boolean a(View view, KeyEvent keyEvent) {
        return L.f(view, keyEvent);
    }

    public static boolean b(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return aVar.c0(keyEvent);
    }
}
