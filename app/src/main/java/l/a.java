package L;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class a extends j {

    /* renamed from: b, reason: collision with root package name */
    private final String f438b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment, String str) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str);
        B0.i.e(fragment, "fragment");
        B0.i.e(str, "previousFragmentId");
        this.f438b = str;
    }
}
