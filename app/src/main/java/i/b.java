package I;

import android.text.Editable;
import androidx.emoji2.text.n;

/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f240a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f241b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f242c;

    private b() {
        try {
            f242c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f241b == null) {
            synchronized (f240a) {
                try {
                    if (f241b == null) {
                        f241b = new b();
                    }
                } finally {
                }
            }
        }
        return f241b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f242c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
