package androidx.activity;

import android.view.View;

/* loaded from: classes.dex */
public abstract class t {
    public static final void a(View view, q qVar) {
        B0.i.e(view, "<this>");
        B0.i.e(qVar, "onBackPressedDispatcherOwner");
        view.setTag(r.f1252b, qVar);
    }
}
