package I0;

/* loaded from: classes.dex */
public enum c implements b {
    UNKNOWN(new String[0]),
    BMP("bmp", "dib"),
    DCX("dcx"),
    GIF("gif"),
    ICNS("icns"),
    ICO("ico"),
    JBIG2(new String[0]),
    JPEG("jpg", "jpeg"),
    PAM("pam"),
    PSD("psd"),
    PBM("pbm"),
    PGM("pgm"),
    PNM("pnm"),
    PPM("ppm"),
    PCX("pcx", "pcc"),
    PNG("png"),
    RGBE("hdr", "pic"),
    TGA(new String[0]),
    TIFF("tif", "tiff"),
    WBMP("wbmp"),
    XBM("xbm"),
    XPM("xpm");


    /* renamed from: a, reason: collision with root package name */
    private final String[] f291a;

    c(String... strArr) {
        this.f291a = strArr;
    }

    public String a() {
        String[] strArr = this.f291a;
        if (strArr != null) {
            return strArr[0];
        }
        return null;
    }

    public String[] d() {
        return (String[]) this.f291a.clone();
    }
}
