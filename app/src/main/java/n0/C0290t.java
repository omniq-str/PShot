package n0;

import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.FieldPacker;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.Script;
import android.renderscript.ScriptC;

/* renamed from: n0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0290t extends ScriptC {

    /* renamed from: a, reason: collision with root package name */
    private Element f5778a;

    /* renamed from: b, reason: collision with root package name */
    private Element f5779b;

    /* renamed from: c, reason: collision with root package name */
    private Element f5780c;

    /* renamed from: d, reason: collision with root package name */
    private Element f5781d;

    /* renamed from: e, reason: collision with root package name */
    private FieldPacker f5782e;

    /* renamed from: f, reason: collision with root package name */
    private long f5783f;

    /* renamed from: g, reason: collision with root package name */
    private long f5784g;

    /* renamed from: h, reason: collision with root package name */
    private long f5785h;

    /* renamed from: i, reason: collision with root package name */
    private Allocation f5786i;

    /* renamed from: j, reason: collision with root package name */
    private Allocation f5787j;

    /* renamed from: k, reason: collision with root package name */
    private Allocation f5788k;

    public C0290t(RenderScript renderScript) {
        super(renderScript, "yuv420888", W.a(), W.c());
        this.f5779b = Element.I32(renderScript);
        this.f5780c = Element.U32(renderScript);
        this.f5778a = Element.ALLOCATION(renderScript);
        this.f5781d = Element.U8_4(renderScript);
    }

    public void a(Allocation allocation, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.f5781d)) {
            throw new RSRuntimeException("Type mismatch with U8_4!");
        }
        forEach(1, (Allocation) null, allocation, (FieldPacker) null, launchOptions);
    }

    public synchronized void b(long j2) {
        try {
            FieldPacker fieldPacker = this.f5782e;
            if (fieldPacker != null) {
                fieldPacker.reset();
            } else {
                this.f5782e = new FieldPacker(4);
            }
            this.f5782e.addU32(j2);
            setVar(2, this.f5782e);
            this.f5783f = j2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c(Allocation allocation) {
        setVar(6, allocation);
        this.f5787j = allocation;
    }

    public synchronized void d(long j2) {
        try {
            FieldPacker fieldPacker = this.f5782e;
            if (fieldPacker != null) {
                fieldPacker.reset();
            } else {
                this.f5782e = new FieldPacker(4);
            }
            this.f5782e.addU32(j2);
            setVar(3, this.f5782e);
            this.f5784g = j2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(long j2) {
        try {
            FieldPacker fieldPacker = this.f5782e;
            if (fieldPacker != null) {
                fieldPacker.reset();
            } else {
                this.f5782e = new FieldPacker(4);
            }
            this.f5782e.addU32(j2);
            setVar(4, this.f5782e);
            this.f5785h = j2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f(Allocation allocation) {
        setVar(7, allocation);
        this.f5788k = allocation;
    }

    public synchronized void g(Allocation allocation) {
        setVar(5, allocation);
        this.f5786i = allocation;
    }
}
