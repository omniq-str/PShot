package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.widget.TextView;
import z.AbstractC0678a;

/* loaded from: classes.dex */
public abstract class h {

    static class a {
        static void a(TextView textView, int i2) {
            textView.setBreakStrategy(i2);
        }

        static void b(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        static void c(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        static void d(TextView textView, int i2) {
            textView.setHyphenationFrequency(i2);
        }
    }

    static class b {
        static PrecomputedText.Params a(TextView textView) {
            return textView.getTextMetricsParams();
        }

        static void b(TextView textView, int i2) {
            textView.setFirstBaselineToTopHeight(i2);
        }
    }

    static class c {
        public static void a(TextView textView, int i2, float f2) {
            textView.setLineHeight(i2, f2);
        }
    }

    private static class d implements ActionMode.Callback {
        abstract ActionMode.Callback a();
    }

    public static int a(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int b(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    private static int c(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    public static AbstractC0678a.C0071a d(TextView textView) {
        return new AbstractC0678a.C0071a(b.a(textView));
    }

    public static void e(TextView textView, ColorStateList colorStateList) {
        A.e.f(textView);
        a.b(textView, colorStateList);
    }

    public static void f(TextView textView, PorterDuff.Mode mode) {
        A.e.f(textView);
        a.c(textView, mode);
    }

    public static void g(TextView textView, int i2) {
        A.e.c(i2);
        b.b(textView, i2);
    }

    public static void h(TextView textView, int i2) {
        A.e.c(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void i(TextView textView, int i2) {
        A.e.c(i2);
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    public static void j(TextView textView, int i2, float f2) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.a(textView, i2, f2);
        } else {
            i(textView, Math.round(TypedValue.applyDimension(i2, f2, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void k(TextView textView, AbstractC0678a abstractC0678a) {
        throw null;
    }

    public static void l(TextView textView, AbstractC0678a.C0071a c0071a) {
        textView.setTextDirection(c(c0071a.d()));
        textView.getPaint().set(c0071a.e());
        a.a(textView, c0071a.b());
        a.d(textView, c0071a.c());
    }

    public static ActionMode.Callback m(ActionMode.Callback callback) {
        return callback instanceof d ? ((d) callback).a() : callback;
    }

    public static ActionMode.Callback n(TextView textView, ActionMode.Callback callback) {
        return callback;
    }
}
