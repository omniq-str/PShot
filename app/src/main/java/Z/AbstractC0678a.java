package z;

import A.c;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* renamed from: z.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0678a implements Spannable {

    /* renamed from: z.a$a, reason: collision with other inner class name */
    public static final class C0071a {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f7515a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f7516b;

        /* renamed from: c, reason: collision with root package name */
        private final int f7517c;

        /* renamed from: d, reason: collision with root package name */
        private final int f7518d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f7519e;

        public C0071a(PrecomputedText.Params params) {
            this.f7515a = params.getTextPaint();
            this.f7516b = params.getTextDirection();
            this.f7517c = params.getBreakStrategy();
            this.f7518d = params.getHyphenationFrequency();
            this.f7519e = params;
        }

        public boolean a(C0071a c0071a) {
            if (this.f7517c == c0071a.b() && this.f7518d == c0071a.c() && this.f7515a.getTextSize() == c0071a.e().getTextSize() && this.f7515a.getTextScaleX() == c0071a.e().getTextScaleX() && this.f7515a.getTextSkewX() == c0071a.e().getTextSkewX() && this.f7515a.getLetterSpacing() == c0071a.e().getLetterSpacing() && TextUtils.equals(this.f7515a.getFontFeatureSettings(), c0071a.e().getFontFeatureSettings()) && this.f7515a.getFlags() == c0071a.e().getFlags() && this.f7515a.getTextLocales().equals(c0071a.e().getTextLocales())) {
                return this.f7515a.getTypeface() == null ? c0071a.e().getTypeface() == null : this.f7515a.getTypeface().equals(c0071a.e().getTypeface());
            }
            return false;
        }

        public int b() {
            return this.f7517c;
        }

        public int c() {
            return this.f7518d;
        }

        public TextDirectionHeuristic d() {
            return this.f7516b;
        }

        public TextPaint e() {
            return this.f7515a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0071a)) {
                return false;
            }
            C0071a c0071a = (C0071a) obj;
            return a(c0071a) && this.f7516b == c0071a.d();
        }

        public int hashCode() {
            return c.b(Float.valueOf(this.f7515a.getTextSize()), Float.valueOf(this.f7515a.getTextScaleX()), Float.valueOf(this.f7515a.getTextSkewX()), Float.valueOf(this.f7515a.getLetterSpacing()), Integer.valueOf(this.f7515a.getFlags()), this.f7515a.getTextLocales(), this.f7515a.getTypeface(), Boolean.valueOf(this.f7515a.isElegantTextHeight()), this.f7516b, Integer.valueOf(this.f7517c), Integer.valueOf(this.f7518d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f7515a.getTextSize());
            sb.append(", textScaleX=" + this.f7515a.getTextScaleX());
            sb.append(", textSkewX=" + this.f7515a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f7515a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f7515a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f7515a.getTextLocales());
            sb.append(", typeface=" + this.f7515a.getTypeface());
            sb.append(", variationSettings=" + this.f7515a.getFontVariationSettings());
            sb.append(", textDir=" + this.f7516b);
            sb.append(", breakStrategy=" + this.f7517c);
            sb.append(", hyphenationFrequency=" + this.f7518d);
            sb.append("}");
            return sb.toString();
        }
    }
}
