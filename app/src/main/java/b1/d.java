package b1;

import d1.C0196c;
import d1.x;
import d1.y;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0196c f3519a;

    /* renamed from: b, reason: collision with root package name */
    public static final y f3520b;

    /* renamed from: c, reason: collision with root package name */
    public static final y f3521c;

    /* renamed from: d, reason: collision with root package name */
    public static final x f3522d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f3523e;

    static {
        q qVar = q.EXIF_DIRECTORY_INTEROP_IFD;
        C0196c c0196c = new C0196c("RelatedImageFileFormat", 4096, -1, qVar);
        f3519a = c0196c;
        y yVar = new y("RelatedImageWidth", 4097, 1, qVar);
        f3520b = yVar;
        y yVar2 = new y("RelatedImageLength", 4098, 1, qVar);
        f3521c = yVar2;
        x xVar = new x("ColorSpace", 40961, q.EXIF_DIRECTORY_EXIF_IFD);
        f3522d = xVar;
        f3523e = Collections.unmodifiableList(Arrays.asList(c0196c, yVar, yVar2, xVar));
    }
}
