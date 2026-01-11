package b0;

import a0.C0103e;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Map;

/* renamed from: b0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0178j extends c0.j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0103e f3497b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0181m f3498c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0178j(C0181m c0181m, C0103e c0103e, C0103e c0103e2) {
        super(c0103e);
        this.f3497b = c0103e2;
        this.f3498c = c0181m;
    }

    @Override // c0.j
    protected final void a() {
        try {
            c0.f fVar = (c0.f) this.f3498c.f3503a.e();
            String str = this.f3498c.f3504b;
            Bundle bundle = new Bundle();
            Map mapA = AbstractC0182n.a();
            bundle.putInt("playcore_version_code", ((Integer) mapA.get("java")).intValue());
            if (mapA.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapA.get("native")).intValue());
            }
            if (mapA.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapA.get("unity")).intValue());
            }
            C0181m c0181m = this.f3498c;
            fVar.a(str, bundle, new BinderC0180l(c0181m, this.f3497b, c0181m.f3504b));
        } catch (RemoteException e2) {
            C0181m.f3502c.b(e2, "error requesting in-app review for %s", this.f3498c.f3504b);
            this.f3497b.b(new RuntimeException(e2));
        }
    }
}
