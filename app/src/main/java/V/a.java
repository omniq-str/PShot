package V;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class a extends Exception {

    /* renamed from: a, reason: collision with root package name */
    protected final Status f931a;

    public a(Status status) {
        super(status.b() + ": " + (status.c() != null ? status.c() : ""));
        this.f931a = status;
    }
}
