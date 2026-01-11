package n0;

import android.content.Context;
import android.content.SharedPreferences;
import e0.C0204d;

/* loaded from: classes.dex */
public class T {

    /* renamed from: b, reason: collision with root package name */
    public static T f5513b;

    /* renamed from: a, reason: collision with root package name */
    private Context f5514a = null;

    private T() {
    }

    public static T a() {
        if (f5513b == null) {
            f5513b = new T();
        }
        return f5513b;
    }

    public boolean b(String str) {
        return this.f5514a.getSharedPreferences("UserPrefsFile", 0).getBoolean(str, false);
    }

    public C0272a c(String str) {
        String string = this.f5514a.getSharedPreferences("UserPrefsFile", 0).getString(str, "");
        if (string.equals("")) {
            return null;
        }
        return (C0272a) new C0204d().h(string, C0272a.class);
    }

    public float d(String str) {
        return this.f5514a.getSharedPreferences("UserPrefsFile", 0).getFloat(str, 0.0f);
    }

    public int e(String str) {
        return this.f5514a.getSharedPreferences("UserPrefsFile", 0).getInt(str, 0);
    }

    public long f(String str) {
        return this.f5514a.getSharedPreferences("UserPrefsFile", 0).getLong(str, 0L);
    }

    public String g(String str) {
        return this.f5514a.getSharedPreferences("UserPrefsFile", 0).getString(str, "");
    }

    public void h(Context context) {
        this.f5514a = context;
    }

    public void i(String str, boolean z2) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putBoolean(str, z2);
        editorEdit.commit();
    }

    public void j(String str, C0272a c0272a) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putString(str, new C0204d().r(c0272a));
        editorEdit.commit();
    }

    public void k(String str, float f2) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putFloat(str, f2);
        editorEdit.commit();
    }

    public void l(String str, int i2) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putInt(str, i2);
        editorEdit.commit();
    }

    public void m(String str, long j2) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putLong(str, j2);
        editorEdit.commit();
    }

    public void n(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f5514a.getSharedPreferences("UserPrefsFile", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
