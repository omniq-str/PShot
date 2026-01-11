package L;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public abstract class j extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final Fragment f459a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment, String str) {
        super(str);
        B0.i.e(fragment, "fragment");
        this.f459a = fragment;
    }

    public final Fragment a() {
        return this.f459a;
    }
}
