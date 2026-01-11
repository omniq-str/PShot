package b0;

import android.app.PendingIntent;

/* renamed from: b0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0173e extends AbstractC0170b {

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f3492a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3493b;

    C0173e(PendingIntent pendingIntent, boolean z2) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f3492a = pendingIntent;
        this.f3493b = z2;
    }

    @Override // b0.AbstractC0170b
    final PendingIntent a() {
        return this.f3492a;
    }

    @Override // b0.AbstractC0170b
    final boolean b() {
        return this.f3493b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0170b) {
            AbstractC0170b abstractC0170b = (AbstractC0170b) obj;
            if (this.f3492a.equals(abstractC0170b.a()) && this.f3493b == abstractC0170b.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f3493b ? 1237 : 1231) ^ ((this.f3492a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f3492a.toString() + ", isNoOp=" + this.f3493b + "}";
    }
}
