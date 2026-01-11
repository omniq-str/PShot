package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* loaded from: classes.dex */
class q implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2747a = false;

    /* renamed from: b, reason: collision with root package name */
    private Spannable f2748b;

    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    static class b {
        b() {
        }

        abstract boolean a(CharSequence charSequence);
    }

    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.q.b
        boolean a(CharSequence charSequence) {
            return charSequence instanceof PrecomputedText;
        }
    }

    q(Spannable spannable) {
        this.f2748b = spannable;
    }

    private void a() {
        Spannable spannable = this.f2748b;
        if (!this.f2747a && c().a(spannable)) {
            this.f2748b = new SpannableString(spannable);
        }
        this.f2747a = true;
    }

    static b c() {
        return new c();
    }

    Spannable b() {
        return this.f2748b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i2) {
        return this.f2748b.charAt(i2);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f2748b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f2748b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f2748b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f2748b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f2748b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i2, int i3, Class cls) {
        return this.f2748b.getSpans(i2, i3, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f2748b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i2, int i3, Class cls) {
        return this.f2748b.nextSpanTransition(i2, i3, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f2748b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i2, int i3, int i4) {
        a();
        this.f2748b.setSpan(obj, i2, i3, i4);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i2, int i3) {
        return this.f2748b.subSequence(i2, i3);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f2748b.toString();
    }

    q(CharSequence charSequence) {
        this.f2748b = new SpannableString(charSequence);
    }
}
