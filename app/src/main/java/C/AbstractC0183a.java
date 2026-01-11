package c;

import B0.i;
import android.content.Context;
import android.content.Intent;

/* renamed from: c.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0183a {

    /* renamed from: c.a$a, reason: collision with other inner class name */
    public static final class C0045a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f3994a;

        public C0045a(Object obj) {
            this.f3994a = obj;
        }

        public final Object a() {
            return this.f3994a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0045a b(Context context, Object obj) {
        i.e(context, "context");
        return null;
    }

    public abstract Object c(int i2, Intent intent);
}
