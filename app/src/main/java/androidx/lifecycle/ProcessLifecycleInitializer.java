package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.s;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements P.a {
    @Override // P.a
    public List a() {
        return u0.k.c();
    }

    @Override // P.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public k b(Context context) {
        B0.i.e(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        B0.i.d(aVarE, "getInstance(context)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        h.a(context);
        s.b bVar = s.f3268i;
        bVar.b(context);
        return bVar.a();
    }
}
