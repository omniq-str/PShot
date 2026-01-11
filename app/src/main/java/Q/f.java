package q;

import android.content.res.Configuration;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f6842a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f6843b;

    public f(boolean z2) {
        this.f6842a = z2;
    }

    public final boolean a() {
        return this.f6842a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(boolean z2, Configuration configuration) {
        this(z2);
        B0.i.e(configuration, "newConfig");
        this.f6843b = configuration;
    }
}
