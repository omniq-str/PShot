package B0;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class j implements f, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final int f122a;

    public j(int i2) {
        this.f122a = i2;
    }

    public String toString() {
        String strD = m.d(this);
        i.d(strD, "renderLambdaToString(...)");
        return strD;
    }
}
