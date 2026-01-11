package C0;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class a extends c {
    @Override // C0.c
    public int d(int i2) {
        return e().nextInt(i2);
    }

    public abstract Random e();
}
