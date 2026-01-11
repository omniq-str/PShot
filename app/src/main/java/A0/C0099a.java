package a0;

/* renamed from: a0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099a extends IllegalStateException {
    private C0099a(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC0102d abstractC0102d) {
        if (!abstractC0102d.e()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excB = abstractC0102d.b();
        return new C0099a("Complete with: ".concat(excB != null ? "failure" : abstractC0102d.f() ? "result ".concat(String.valueOf(abstractC0102d.c())) : abstractC0102d.d() ? "cancellation" : "unknown issue"), excB);
    }
}
