package d1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: d1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0194a {

    /* renamed from: a, reason: collision with root package name */
    public final String f4717a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4718b;

    /* renamed from: c, reason: collision with root package name */
    public final List f4719c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4720d;

    /* renamed from: e, reason: collision with root package name */
    public final b1.q f4721e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f4722f;

    public AbstractC0194a(String str, int i2, c1.a aVar, int i3, b1.q qVar) {
        this(str, i2, Arrays.asList(aVar), i3, qVar);
    }

    public String a() {
        return this.f4718b + " (0x" + Integer.toHexString(this.f4718b) + ": " + this.f4717a + "): ";
    }

    public Object b(a1.f fVar) {
        return fVar.g().e(fVar);
    }

    public String toString() {
        return "[TagInfo. tag: " + this.f4718b + " (0x" + Integer.toHexString(this.f4718b) + ", name: " + this.f4717a + "]";
    }

    public AbstractC0194a(String str, int i2, c1.a aVar, int i3, b1.q qVar, boolean z2) {
        this(str, i2, Arrays.asList(aVar), i3, qVar, z2);
    }

    public AbstractC0194a(String str, int i2, List list, int i3, b1.q qVar) {
        this(str, i2, list, i3, qVar, false);
    }

    public AbstractC0194a(String str, int i2, List list, int i3, b1.q qVar, boolean z2) {
        this.f4717a = str;
        this.f4718b = i2;
        this.f4719c = Collections.unmodifiableList(new ArrayList(list));
        this.f4720d = i3;
        this.f4721e = qVar;
        this.f4722f = z2;
    }
}
