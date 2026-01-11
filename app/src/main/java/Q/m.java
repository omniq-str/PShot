package q;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import r.AbstractC0588a;

/* loaded from: classes.dex */
public final class m implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f6851a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Context f6852b;

    public interface a {
        Intent f0();
    }

    private m(Context context) {
        this.f6852b = context;
    }

    public static m d(Context context) {
        return new m(context);
    }

    public m a(Intent intent) {
        this.f6851a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m b(Activity activity) {
        Intent intentF0 = activity instanceof a ? ((a) activity).f0() : null;
        if (intentF0 == null) {
            intentF0 = g.a(activity);
        }
        if (intentF0 != null) {
            ComponentName component = intentF0.getComponent();
            if (component == null) {
                component = intentF0.resolveActivity(this.f6852b.getPackageManager());
            }
            c(component);
            a(intentF0);
        }
        return this;
    }

    public m c(ComponentName componentName) {
        int size = this.f6851a.size();
        try {
            Intent intentB = g.b(this.f6852b, componentName);
            while (intentB != null) {
                this.f6851a.add(size, intentB);
                intentB = g.b(this.f6852b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e2);
        }
    }

    public void e() {
        f(null);
    }

    public void f(Bundle bundle) {
        if (this.f6851a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f6851a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (AbstractC0588a.g(this.f6852b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f6852b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f6851a.iterator();
    }
}
