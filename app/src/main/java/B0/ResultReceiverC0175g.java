package b0;

import a0.C0103e;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* renamed from: b0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ResultReceiverC0175g extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0103e f3494a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResultReceiverC0175g(C0176h c0176h, Handler handler, C0103e c0103e) {
        super(handler);
        this.f3494a = c0103e;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i2, Bundle bundle) {
        this.f3494a.c(null);
    }
}
