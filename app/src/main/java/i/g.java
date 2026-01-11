package I;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f256a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f257b;

    /* renamed from: c, reason: collision with root package name */
    private e.f f258c;

    /* renamed from: d, reason: collision with root package name */
    private int f259d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f260e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f261f = true;

    private static class a extends e.f {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f262a;

        a(EditText editText) {
            this.f262a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            super.b();
            g.b((EditText) this.f262a.get(), 1);
        }
    }

    g(EditText editText, boolean z2) {
        this.f256a = editText;
        this.f257b = z2;
    }

    private e.f a() {
        if (this.f258c == null) {
            this.f258c = new a(this.f256a);
        }
        return this.f258c;
    }

    static void b(EditText editText, int i2) {
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        return (this.f261f && (this.f257b || androidx.emoji2.text.e.i())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    public void c(boolean z2) {
        if (this.f261f != z2) {
            if (this.f258c != null) {
                androidx.emoji2.text.e.c().u(this.f258c);
            }
            this.f261f = z2;
            if (z2) {
                b(this.f256a, androidx.emoji2.text.e.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        if (this.f256a.isInEditMode() || d() || i3 > i4 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iE = androidx.emoji2.text.e.c().e();
        if (iE != 0) {
            if (iE == 1) {
                androidx.emoji2.text.e.c().s((Spannable) charSequence, i2, i2 + i4, this.f259d, this.f260e);
                return;
            } else if (iE != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.c().t(a());
    }
}
