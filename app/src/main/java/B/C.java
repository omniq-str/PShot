package B;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private int f2a;

    /* renamed from: b, reason: collision with root package name */
    private int f3b;

    public C(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f3b | this.f2a;
    }

    public void b(View view, View view2, int i2) {
        c(view, view2, i2, 0);
    }

    public void c(View view, View view2, int i2, int i3) {
        if (i3 == 1) {
            this.f3b = i2;
        } else {
            this.f2a = i2;
        }
    }

    public void d(View view, int i2) {
        if (i2 == 1) {
            this.f3b = 0;
        } else {
            this.f2a = 0;
        }
    }
}
