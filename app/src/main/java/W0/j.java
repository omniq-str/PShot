package W0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class j extends l {

    /* renamed from: n, reason: collision with root package name */
    private static final Logger f1006n = Logger.getLogger(j.class.getName());

    /* renamed from: l, reason: collision with root package name */
    public final String f1007l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1008m;

    public j(int i2, int i3, int i4, byte[] bArr) throws I0.e {
        super(i2, i3, i4, bArr);
        int iD = J0.c.d(bArr);
        if (iD < 0) {
            throw new I0.e("PNG tEXt chunk keyword is not terminated.");
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        String str = new String(bArr, 0, iD, charset);
        this.f1007l = str;
        int i5 = iD + 1;
        String str2 = new String(bArr, i5, bArr.length - i5, charset);
        this.f1008m = str2;
        Logger logger = f1006n;
        if (logger.isLoggable(Level.FINEST)) {
            logger.finest("Keyword: " + str);
            logger.finest("Text: " + str2);
        }
    }

    @Override // W0.l
    public String e() {
        return this.f1007l;
    }

    @Override // W0.l
    public String f() {
        return this.f1008m;
    }
}
