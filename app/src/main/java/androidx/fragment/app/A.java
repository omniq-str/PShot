package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import q.AbstractC0559a;
import r.AbstractC0588a;

/* loaded from: classes.dex */
public abstract class A extends AbstractC0159w {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f2749a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f2750b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f2751c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2752d;

    /* renamed from: e, reason: collision with root package name */
    private final J f2753e;

    public A(Activity activity, Context context, Handler handler, int i2) {
        B0.i.e(context, "context");
        B0.i.e(handler, "handler");
        this.f2749a = activity;
        this.f2750b = context;
        this.f2751c = handler;
        this.f2752d = i2;
        this.f2753e = new K();
    }

    public final Activity e() {
        return this.f2749a;
    }

    public final Context f() {
        return this.f2750b;
    }

    public final J g() {
        return this.f2753e;
    }

    public final Handler h() {
        return this.f2751c;
    }

    public abstract void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object j();

    public abstract LayoutInflater k();

    public void l(Fragment fragment, String[] strArr, int i2) {
        B0.i.e(fragment, "fragment");
        B0.i.e(strArr, "permissions");
    }

    public void m(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        B0.i.e(fragment, "fragment");
        B0.i.e(intent, "intent");
        if (i2 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        AbstractC0588a.h(this.f2750b, intent, bundle);
    }

    public void n(Fragment fragment, IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        B0.i.e(fragment, "fragment");
        B0.i.e(intentSender, "intent");
        if (i2 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        Activity activity = this.f2749a;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        AbstractC0559a.m(activity, intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public abstract void o();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public A(AbstractActivityC0157u abstractActivityC0157u) {
        this(abstractActivityC0157u, abstractActivityC0157u, new Handler(), 0);
        B0.i.e(abstractActivityC0157u, "activity");
    }
}
