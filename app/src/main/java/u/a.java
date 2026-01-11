package U;

import X.a;
import Y.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class a extends Y.a {

    /* renamed from: a, reason: collision with root package name */
    final int f925a;

    /* renamed from: b, reason: collision with root package name */
    private final int f926b;

    /* renamed from: c, reason: collision with root package name */
    private final PendingIntent f927c;

    /* renamed from: d, reason: collision with root package name */
    private final String f928d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f924e = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new b();

    a(int i2, int i3, PendingIntent pendingIntent, String str) {
        this.f925a = i2;
        this.f926b = i3;
        this.f927c = pendingIntent;
        this.f928d = str;
    }

    static String d(int i2) {
        if (i2 == 99) {
            return "UNFINISHED";
        }
        if (i2 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i2) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i2) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i2 + ")";
                }
        }
    }

    public int a() {
        return this.f926b;
    }

    public String b() {
        return this.f928d;
    }

    public PendingIntent c() {
        return this.f927c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f926b == aVar.f926b && X.a.a(this.f927c, aVar.f927c) && X.a.a(this.f928d, aVar.f928d);
    }

    public int hashCode() {
        return X.a.b(Integer.valueOf(this.f926b), this.f927c, this.f928d);
    }

    public String toString() {
        a.C0013a c0013aC = X.a.c(this);
        c0013aC.a("statusCode", d(this.f926b));
        c0013aC.a("resolution", this.f927c);
        c0013aC.a("message", this.f928d);
        return c0013aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.f925a;
        int iA = c.a(parcel);
        c.c(parcel, 1, i3);
        c.c(parcel, 2, a());
        c.d(parcel, 3, c(), i2, false);
        c.e(parcel, 4, b(), false);
        c.b(parcel, iA);
    }

    public a(int i2) {
        this(i2, null, null);
    }

    public a(int i2, PendingIntent pendingIntent, String str) {
        this(1, i2, pendingIntent, str);
    }
}
