package c;

import B0.e;
import B0.i;
import android.content.Context;
import android.content.Intent;

/* renamed from: c.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185c extends AbstractC0183a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3996a = new a(null);

    /* renamed from: c.c$a */
    public static final class a {
        public /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
        }
    }

    @Override // c.AbstractC0183a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Intent intent) {
        i.e(context, "context");
        i.e(intent, "input");
        return intent;
    }

    @Override // c.AbstractC0183a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.activity.result.a c(int i2, Intent intent) {
        return new androidx.activity.result.a(i2, intent);
    }
}
