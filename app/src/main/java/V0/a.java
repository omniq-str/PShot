package V0;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public enum a {
    IHDR,
    PLTE,
    IDAT,
    IEND,
    tRNS,
    cHRM,
    gAMA,
    iCCP,
    sBIT,
    sRGB,
    tEXt,
    zTXt,
    iTXt,
    bKGD,
    hIST,
    pHYs,
    sCAL,
    sPLT,
    tIME;


    /* renamed from: a, reason: collision with root package name */
    final byte[] f952a;

    /* renamed from: b, reason: collision with root package name */
    final int f953b;

    a() {
        char[] charArray = name().toCharArray();
        this.f952a = name().getBytes(StandardCharsets.UTF_8);
        this.f953b = J0.c.a(charArray[0], charArray[1], charArray[2], charArray[3]);
    }
}
