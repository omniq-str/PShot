package L;

import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class l extends j {

    /* renamed from: b, reason: collision with root package name */
    private final Fragment f461b;

    /* renamed from: c, reason: collision with root package name */
    private final int f462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment, Fragment fragment2, int i2) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + fragment2 + " via container with ID " + i2 + " without using parent's childFragmentManager");
        B0.i.e(fragment, "fragment");
        B0.i.e(fragment2, "expectedParentFragment");
        this.f461b = fragment2;
        this.f462c = i2;
    }
}
