package C0;

import B0.i;
import java.util.Random;

/* loaded from: classes.dex */
public final class b extends C0.a {

    /* renamed from: c, reason: collision with root package name */
    private final a f182c = new a();

    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // C0.a
    public Random e() {
        Object obj = this.f182c.get();
        i.d(obj, "get(...)");
        return (Random) obj;
    }
}
