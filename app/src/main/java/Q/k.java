package q;

import android.content.res.Configuration;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f6849a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f6850b;

    public k(boolean z2) {
        this.f6849a = z2;
    }

    public final boolean a() {
        return this.f6849a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(boolean z2, Configuration configuration) {
        this(z2);
        B0.i.e(configuration, "newConfig");
        this.f6850b = configuration;
    }
}
