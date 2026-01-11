package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0161y {

    /* renamed from: a, reason: collision with root package name */
    private final A f3200a;

    private C0161y(A a2) {
        this.f3200a = a2;
    }

    public static C0161y b(A a2) {
        return new C0161y((A) A.e.g(a2, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        J jG = this.f3200a.g();
        A a2 = this.f3200a;
        jG.p(a2, a2, fragment);
    }

    public void c() {
        this.f3200a.g().B();
    }

    public boolean d(MenuItem menuItem) {
        return this.f3200a.g().E(menuItem);
    }

    public void e() {
        this.f3200a.g().F();
    }

    public void f() {
        this.f3200a.g().H();
    }

    public void g() {
        this.f3200a.g().Q();
    }

    public void h() {
        this.f3200a.g().U();
    }

    public void i() {
        this.f3200a.g().V();
    }

    public void j() {
        this.f3200a.g().X();
    }

    public boolean k() {
        return this.f3200a.g().e0(true);
    }

    public J l() {
        return this.f3200a.g();
    }

    public void m() {
        this.f3200a.g().f1();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3200a.g().B0().onCreateView(view, str, context, attributeSet);
    }
}
