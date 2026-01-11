package I;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f235a;

    /* renamed from: b, reason: collision with root package name */
    private int f236b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private int f237c = 0;

    /* renamed from: I.a$a, reason: collision with other inner class name */
    private static class C0009a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final EditText f238a;

        /* renamed from: b, reason: collision with root package name */
        private final g f239b;

        C0009a(EditText editText, boolean z2) {
            this.f238a = editText;
            g gVar = new g(editText, z2);
            this.f239b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(I.b.getInstance());
        }

        @Override // I.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // I.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f238a, inputConnection, editorInfo);
        }

        @Override // I.a.b
        void c(boolean z2) {
            this.f239b.c(z2);
        }
    }

    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z2);
    }

    public a(EditText editText, boolean z2) {
        A.e.g(editText, "editText cannot be null");
        this.f235a = new C0009a(editText, z2);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f235a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f235a.b(inputConnection, editorInfo);
    }

    public void c(boolean z2) {
        this.f235a.c(z2);
    }
}
