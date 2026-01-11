package q;

import B.AbstractC0089s;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.f;
import androidx.lifecycle.t;

/* loaded from: classes.dex */
public abstract class e extends Activity implements androidx.lifecycle.k, AbstractC0089s.a {

    /* renamed from: a, reason: collision with root package name */
    private final k.i f6840a = new k.i(0, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.l f6841b = new androidx.lifecycle.l(this);

    private final boolean l1(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        String str = strArr[0];
        switch (str.hashCode()) {
            case -645125871:
                return str.equals("--translation") && Build.VERSION.SDK_INT >= 31;
            case 100470631:
                if (!str.equals("--dump-dumpable")) {
                    return false;
                }
                break;
            case 472614934:
                if (!str.equals("--list-dumpables")) {
                    return false;
                }
                break;
            case 1159329357:
                return str.equals("--contentcapture");
            case 1455016274:
                return str.equals("--autofill");
            default:
                return false;
        }
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // B.AbstractC0089s.a
    public boolean c0(KeyEvent keyEvent) {
        B0.i.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        B0.i.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        B0.i.d(decorView, "window.decorView");
        if (AbstractC0089s.a(decorView, keyEvent)) {
            return true;
        }
        return AbstractC0089s.b(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        B0.i.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        B0.i.d(decorView, "window.decorView");
        if (AbstractC0089s.a(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    protected final boolean k1(String[] strArr) {
        return !l1(strArr);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t.f3280b.b(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        B0.i.e(bundle, "outState");
        this.f6841b.m(f.b.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
