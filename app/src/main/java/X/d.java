package x;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
final class d implements InterfaceC0672c {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f7459a;

    d(Object obj) {
        this.f7459a = (LocaleList) obj;
    }

    @Override // x.InterfaceC0672c
    public Object a() {
        return this.f7459a;
    }

    @Override // x.InterfaceC0672c
    public String b() {
        return this.f7459a.toLanguageTags();
    }

    public boolean equals(Object obj) {
        return this.f7459a.equals(((InterfaceC0672c) obj).a());
    }

    @Override // x.InterfaceC0672c
    public Locale get(int i2) {
        return this.f7459a.get(i2);
    }

    public int hashCode() {
        return this.f7459a.hashCode();
    }

    @Override // x.InterfaceC0672c
    public boolean isEmpty() {
        return this.f7459a.isEmpty();
    }

    @Override // x.InterfaceC0672c
    public int size() {
        return this.f7459a.size();
    }

    public String toString() {
        return this.f7459a.toString();
    }
}
