package t;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import s.d;
import y.k;

/* renamed from: t.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0638i {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f7434a = new ConcurrentHashMap();

    AbstractC0638i() {
    }

    public abstract Typeface a(Context context, d.c cVar, Resources resources, int i2);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, k.b[] bVarArr, int i2);

    public abstract Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i2);

    public abstract Typeface d(Context context, Resources resources, int i2, String str, int i3);
}
