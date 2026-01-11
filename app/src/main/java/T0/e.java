package T0;

import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class e extends g {
    public e(int i2, byte[] bArr) {
        super(i2, bArr);
    }

    @Override // T0.i
    public String e() {
        String strH;
        try {
            strH = h("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            strH = "";
        }
        return "COM (" + strH + ")";
    }
}
