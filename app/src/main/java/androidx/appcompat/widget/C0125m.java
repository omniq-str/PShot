package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0125m {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f2328a;

    /* renamed from: b, reason: collision with root package name */
    private final I.a f2329b;

    C0125m(EditText editText) {
        this.f2328a = editText;
        this.f2329b = new I.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f2329b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.f2328a.getContext().obtainStyledAttributes(attributeSet, d.j.f4674g0, i2, 0);
        try {
            int i3 = d.j.f4704u0;
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(i3) ? typedArrayObtainStyledAttributes.getBoolean(i3, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f2329b.b(inputConnection, editorInfo);
    }

    void e(boolean z2) {
        this.f2329b.c(z2);
    }
}
