package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.e;
import androidx.emoji2.text.m;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    private final e.j f2695a;

    /* renamed from: b, reason: collision with root package name */
    private final m f2696b;

    /* renamed from: c, reason: collision with root package name */
    private e.InterfaceC0032e f2697c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f2698d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f2699e;

    private static final class a {
        static int a(CharSequence charSequence, int i2, int i3) {
            int length = charSequence.length();
            if (i2 < 0 || length < i2 || i3 < 0) {
                return -1;
            }
            while (true) {
                boolean z2 = false;
                while (i3 != 0) {
                    i2--;
                    if (i2 < 0) {
                        return z2 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i2);
                    if (z2) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i3--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i3--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z2 = true;
                    }
                }
                return i2;
            }
        }

        static int b(CharSequence charSequence, int i2, int i3) {
            int length = charSequence.length();
            if (i2 < 0 || length < i2 || i3 < 0) {
                return -1;
            }
            while (true) {
                boolean z2 = false;
                while (i3 != 0) {
                    if (i2 >= length) {
                        if (z2) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i2);
                    if (z2) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i3--;
                        i2++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i3--;
                        i2++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2++;
                        z2 = true;
                    }
                }
                return i2;
            }
        }
    }

    private static class b implements c {

        /* renamed from: a, reason: collision with root package name */
        public q f2700a;

        /* renamed from: b, reason: collision with root package name */
        private final e.j f2701b;

        b(q qVar, e.j jVar) {
            this.f2700a = qVar;
            this.f2701b = jVar;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean b(CharSequence charSequence, int i2, int i3, o oVar) {
            if (oVar.k()) {
                return true;
            }
            if (this.f2700a == null) {
                this.f2700a = new q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f2700a.setSpan(this.f2701b.a(oVar), i2, i3, 33);
            return true;
        }

        @Override // androidx.emoji2.text.h.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public q a() {
            return this.f2700a;
        }
    }

    private interface c {
        Object a();

        boolean b(CharSequence charSequence, int i2, int i3, o oVar);
    }

    private static class d implements c {

        /* renamed from: a, reason: collision with root package name */
        private final String f2702a;

        d(String str) {
            this.f2702a = str;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean b(CharSequence charSequence, int i2, int i3, o oVar) {
            if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f2702a)) {
                return true;
            }
            oVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.h.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public d a() {
            return this;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        private int f2703a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final m.a f2704b;

        /* renamed from: c, reason: collision with root package name */
        private m.a f2705c;

        /* renamed from: d, reason: collision with root package name */
        private m.a f2706d;

        /* renamed from: e, reason: collision with root package name */
        private int f2707e;

        /* renamed from: f, reason: collision with root package name */
        private int f2708f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f2709g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f2710h;

        e(m.a aVar, boolean z2, int[] iArr) {
            this.f2704b = aVar;
            this.f2705c = aVar;
            this.f2709g = z2;
            this.f2710h = iArr;
        }

        private static boolean d(int i2) {
            return i2 == 65039;
        }

        private static boolean f(int i2) {
            return i2 == 65038;
        }

        private int g() {
            this.f2703a = 1;
            this.f2705c = this.f2704b;
            this.f2708f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f2705c.b().j() || d(this.f2707e)) {
                return true;
            }
            if (this.f2709g) {
                if (this.f2710h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f2710h, this.f2705c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i2) {
            m.a aVarA = this.f2705c.a(i2);
            int iG = 2;
            if (this.f2703a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f2703a = 2;
                    this.f2705c = aVarA;
                    this.f2708f = 1;
                }
            } else if (aVarA != null) {
                this.f2705c = aVarA;
                this.f2708f++;
            } else if (f(i2)) {
                iG = g();
            } else if (!d(i2)) {
                if (this.f2705c.b() != null) {
                    iG = 3;
                    if (this.f2708f != 1 || h()) {
                        this.f2706d = this.f2705c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f2707e = i2;
            return iG;
        }

        o b() {
            return this.f2705c.b();
        }

        o c() {
            return this.f2706d.b();
        }

        boolean e() {
            return this.f2703a == 2 && this.f2705c.b() != null && (this.f2708f > 1 || h());
        }
    }

    h(m mVar, e.j jVar, e.InterfaceC0032e interfaceC0032e, boolean z2, int[] iArr, Set set) {
        this.f2695a = jVar;
        this.f2696b = mVar;
        this.f2697c = interfaceC0032e;
        this.f2698d = z2;
        this.f2699e = iArr;
        g(set);
    }

    private static boolean a(Editable editable, KeyEvent keyEvent, boolean z2) {
        i[] iVarArr;
        if (f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!e(selectionStart, selectionEnd) && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = editable.getSpanStart(iVar);
                int spanEnd = editable.getSpanEnd(iVar);
                if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean b(InputConnection inputConnection, Editable editable, int i2, int i3, boolean z2) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i2 >= 0 && i3 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z2) {
                iMax = a.a(editable, selectionStart, Math.max(i2, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i3, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i2, 0);
                iMin = Math.min(selectionEnd + i3, editable.length());
            }
            i[] iVarArr = (i[]) editable.getSpans(iMax, iMin, i.class);
            if (iVarArr != null && iVarArr.length > 0) {
                for (i iVar : iVarArr) {
                    int spanStart = editable.getSpanStart(iVar);
                    int spanEnd = editable.getSpanEnd(iVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean c(Editable editable, int i2, KeyEvent keyEvent) {
        if (!(i2 != 67 ? i2 != 112 ? false : a(editable, keyEvent, true) : a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean d(CharSequence charSequence, int i2, int i3, o oVar) {
        if (oVar.d() == 0) {
            oVar.m(this.f2697c.a(charSequence, i2, i3, oVar.h()));
        }
        return oVar.d() == 2;
    }

    private static boolean e(int i2, int i3) {
        return i2 == -1 || i3 == -1 || i2 != i3;
    }

    private static boolean f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void g(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    private Object i(CharSequence charSequence, int i2, int i3, int i4, boolean z2, c cVar) {
        int iCharCount;
        e eVar = new e(this.f2696b.f(), this.f2698d, this.f2699e);
        int i5 = 0;
        boolean zB = true;
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        loop0: while (true) {
            iCharCount = i2;
            while (i2 < i3 && i5 < i4 && zB) {
                int iA = eVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i2 = iCharCount;
                } else if (iA == 2) {
                    i2 += Character.charCount(iCodePointAt);
                    if (i2 < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, i2);
                    }
                } else if (iA == 3) {
                    if (z2 || !d(charSequence, iCharCount, i2, eVar.c())) {
                        zB = cVar.b(charSequence, iCharCount, i2, eVar.c());
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (eVar.e() && i5 < i4 && zB && (z2 || !d(charSequence, iCharCount, i2, eVar.b()))) {
            cVar.b(charSequence, iCharCount, i2, eVar.b());
        }
        return cVar.a();
    }

    CharSequence h(CharSequence charSequence, int i2, int i3, int i4, boolean z2) {
        q qVar;
        i[] iVarArr;
        boolean z3 = charSequence instanceof n;
        if (z3) {
            ((n) charSequence).a();
        }
        if (!z3) {
            try {
                qVar = charSequence instanceof Spannable ? new q((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i2 + (-1), i3 + 1, i.class) > i3) ? null : new q(charSequence);
            } finally {
                if (z3) {
                    ((n) charSequence).d();
                }
            }
        }
        if (qVar != null && (iVarArr = (i[]) qVar.getSpans(i2, i3, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = qVar.getSpanStart(iVar);
                int spanEnd = qVar.getSpanEnd(iVar);
                if (spanStart != i3) {
                    qVar.removeSpan(iVar);
                }
                i2 = Math.min(spanStart, i2);
                i3 = Math.max(spanEnd, i3);
            }
        }
        int i5 = i3;
        if (i2 != i5 && i2 < charSequence.length()) {
            if (i4 != Integer.MAX_VALUE && qVar != null) {
                i4 -= ((i[]) qVar.getSpans(0, qVar.length(), i.class)).length;
            }
            q qVar2 = (q) i(charSequence, i2, i5, i4, z2, new b(qVar, this.f2695a));
            if (qVar2 == null) {
                if (z3) {
                    ((n) charSequence).d();
                }
                return charSequence;
            }
            Spannable spannableB = qVar2.b();
            if (z3) {
                ((n) charSequence).d();
            }
            return spannableB;
        }
        return charSequence;
    }
}
