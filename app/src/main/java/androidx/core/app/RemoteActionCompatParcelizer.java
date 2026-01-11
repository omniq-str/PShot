package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2556a = (IconCompat) aVar.v(remoteActionCompat.f2556a, 1);
        remoteActionCompat.f2557b = aVar.l(remoteActionCompat.f2557b, 2);
        remoteActionCompat.f2558c = aVar.l(remoteActionCompat.f2558c, 3);
        remoteActionCompat.f2559d = (PendingIntent) aVar.r(remoteActionCompat.f2559d, 4);
        remoteActionCompat.f2560e = aVar.h(remoteActionCompat.f2560e, 5);
        remoteActionCompat.f2561f = aVar.h(remoteActionCompat.f2561f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f2556a, 1);
        aVar.D(remoteActionCompat.f2557b, 2);
        aVar.D(remoteActionCompat.f2558c, 3);
        aVar.H(remoteActionCompat.f2559d, 4);
        aVar.z(remoteActionCompat.f2560e, 5);
        aVar.z(remoteActionCompat.f2561f, 6);
    }
}
