package com.google.android.gms.common.api;

import V.b;
import X.a;
import Y.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public final class Status extends Y.a implements ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final int f4061a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4062b;

    /* renamed from: c, reason: collision with root package name */
    private final PendingIntent f4063c;

    /* renamed from: d, reason: collision with root package name */
    private final U.a f4064d;

    /* renamed from: e, reason: collision with root package name */
    public static final Status f4053e = new Status(-1);

    /* renamed from: f, reason: collision with root package name */
    public static final Status f4054f = new Status(0);

    /* renamed from: g, reason: collision with root package name */
    public static final Status f4055g = new Status(14);

    /* renamed from: h, reason: collision with root package name */
    public static final Status f4056h = new Status(8);

    /* renamed from: i, reason: collision with root package name */
    public static final Status f4057i = new Status(15);

    /* renamed from: j, reason: collision with root package name */
    public static final Status f4058j = new Status(16);

    /* renamed from: l, reason: collision with root package name */
    public static final Status f4060l = new Status(17);

    /* renamed from: k, reason: collision with root package name */
    public static final Status f4059k = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new a();

    Status(int i2, String str, PendingIntent pendingIntent, U.a aVar) {
        this.f4061a = i2;
        this.f4062b = str;
        this.f4063c = pendingIntent;
        this.f4064d = aVar;
    }

    public U.a a() {
        return this.f4064d;
    }

    public int b() {
        return this.f4061a;
    }

    public String c() {
        return this.f4062b;
    }

    public final String d() {
        String str = this.f4062b;
        return str != null ? str : b.a(this.f4061a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f4061a == status.f4061a && X.a.a(this.f4062b, status.f4062b) && X.a.a(this.f4063c, status.f4063c) && X.a.a(this.f4064d, status.f4064d);
    }

    public int hashCode() {
        return X.a.b(Integer.valueOf(this.f4061a), this.f4062b, this.f4063c, this.f4064d);
    }

    public String toString() {
        a.C0013a c0013aC = X.a.c(this);
        c0013aC.a("statusCode", d());
        c0013aC.a("resolution", this.f4063c);
        return c0013aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = c.a(parcel);
        c.c(parcel, 1, b());
        c.e(parcel, 2, c(), false);
        c.d(parcel, 3, this.f4063c, i2, false);
        c.d(parcel, 4, a(), i2, false);
        c.b(parcel, iA);
    }

    public Status(int i2) {
        this(i2, null);
    }

    public Status(int i2, String str) {
        this(i2, str, null);
    }

    public Status(int i2, String str, PendingIntent pendingIntent) {
        this(i2, str, pendingIntent, null);
    }
}
