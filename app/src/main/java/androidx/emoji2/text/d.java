package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.e;
import t.AbstractC0632c;

/* loaded from: classes.dex */
class d implements e.InterfaceC0032e {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f2656b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f2657a;

    d() {
        TextPaint textPaint = new TextPaint();
        this.f2657a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f2656b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.e.InterfaceC0032e
    public boolean a(CharSequence charSequence, int i2, int i3, int i4) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i2 < i3) {
            sbB.append(charSequence.charAt(i2));
            i2++;
        }
        return AbstractC0632c.a(this.f2657a, sbB.toString());
    }
}
