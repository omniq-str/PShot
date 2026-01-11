package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: classes.dex */
class v {

    /* renamed from: d, reason: collision with root package name */
    private static v f1525d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f1526a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f1527b;

    /* renamed from: c, reason: collision with root package name */
    private final a f1528c = new a();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f1529a;

        /* renamed from: b, reason: collision with root package name */
        long f1530b;

        a() {
        }
    }

    v(Context context, LocationManager locationManager) {
        this.f1526a = context;
        this.f1527b = locationManager;
    }

    static v a(Context context) {
        if (f1525d == null) {
            Context applicationContext = context.getApplicationContext();
            f1525d = new v(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1525d;
    }

    private Location b() {
        Location locationC = r.d.b(this.f1526a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = r.d.b(this.f1526a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f1527b.isProviderEnabled(str)) {
                return this.f1527b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }

    private boolean e() {
        return this.f1528c.f1530b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j2;
        a aVar = this.f1528c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        u uVarB = u.b();
        uVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        uVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z2 = uVarB.f1524c == 1;
        long j3 = uVarB.f1523b;
        long j4 = uVarB.f1522a;
        uVarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j5 = uVarB.f1523b;
        if (j3 == -1 || j4 == -1) {
            j2 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j4) {
                j3 = j5;
            } else if (jCurrentTimeMillis > j3) {
                j3 = j4;
            }
            j2 = j3 + 60000;
        }
        aVar.f1529a = z2;
        aVar.f1530b = j2;
    }

    boolean d() {
        a aVar = this.f1528c;
        if (e()) {
            return aVar.f1529a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f1529a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i2 = Calendar.getInstance().get(11);
        return i2 < 6 || i2 >= 22;
    }
}
