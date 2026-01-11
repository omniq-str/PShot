package q0;

import android.hardware.camera2.params.RggbChannelVector;
import w.AbstractC0666a;

/* renamed from: q0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0570g {
    public static RggbChannelVector a(double d2) {
        float f2 = ((float) d2) / 100.0f;
        float fA = 0.0f;
        float fA2 = f2 <= 66.0f ? 255.0f : AbstractC0666a.a((float) (Math.pow(f2 - 60.0f, -0.1332047592d) * 329.698727446d), 0.0f, 255.0f);
        float fA3 = f2 <= 66.0f ? AbstractC0666a.a((float) ((Math.log(f2) * 99.4708025861d) - 161.1195681661d), 0.0f, 255.0f) : AbstractC0666a.a((float) (Math.pow(f2 - 60.0f, -0.0755148492d) * 288.1221695283d), 0.0f, 255.0f);
        if (f2 >= 66.0f) {
            fA = 255.0f;
        } else if (f2 > 19.0f) {
            fA = AbstractC0666a.a((float) ((Math.log(f2 - 10.0f) * 138.5177312231d) - 305.0447927307d), 0.0f, 255.0f);
        }
        float f3 = fA3 / 255.0f;
        return new RggbChannelVector((fA2 / 255.0f) * 2.0f, f3, f3, (fA / 255.0f) * 2.0f);
    }

    private static int b(float[] fArr) {
        int iPow;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3] * 127.5f;
        float fA = AbstractC0666a.a(f2 * 127.5f, 0.0f, 255.0f);
        float fA2 = AbstractC0666a.a((f3 + f4) * 255.0f, 0.0f, 255.0f);
        float fA3 = AbstractC0666a.a(f5, 0.0f, 255.0f);
        int i2 = (int) (fA + 0.5f);
        int i3 = (int) (fA2 + 0.5f);
        int i4 = (int) (fA3 + 0.5f);
        if (i2 == i4) {
            iPow = 6600;
        } else if (i2 > i4) {
            float fExp = (float) (Math.exp((fA2 + 161.1195681661d) / 99.4708025861d) * 100.0d);
            if (i4 != 0) {
                fExp = (fExp + ((float) ((Math.exp((fA3 + 305.0447927307d) / 138.5177312231d) + 10.0d) * 100.0d))) * 0.5f;
            }
            iPow = (int) (fExp + 0.5f);
        } else {
            iPow = (i2 <= 1 || i3 <= 1) ? 9900 : (int) (((((float) ((Math.pow(fA / 329.698727446d, -7.507239275877164d) + 60.0d) * 100.0d)) + ((float) ((Math.pow(fA2 / 288.1221695283d, -13.24242861627803d) + 60.0d) * 100.0d))) * 0.5f) + 0.5f);
        }
        return Math.min(Math.max(11400 - iPow, 1000), 9900);
    }

    public static int c(RggbChannelVector rggbChannelVector) {
        return b(new float[]{rggbChannelVector.getRed(), rggbChannelVector.getGreenEven(), rggbChannelVector.getGreenOdd(), rggbChannelVector.getBlue()});
    }
}
