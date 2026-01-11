package c;

import B0.e;
import B0.i;
import E0.d;
import android.content.Context;
import android.content.Intent;
import c.AbstractC0183a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import r.AbstractC0588a;
import t0.AbstractC0646g;
import t0.C0644e;
import u0.AbstractC0651A;
import u0.AbstractC0657e;
import u0.k;

/* renamed from: c.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0184b extends AbstractC0183a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3995a = new a(null);

    /* renamed from: c.b$a */
    public static final class a {
        public /* synthetic */ a(e eVar) {
            this();
        }

        public final Intent a(String[] strArr) {
            i.e(strArr, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            i.d(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // c.AbstractC0183a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        i.e(context, "context");
        i.e(strArr, "input");
        return f3995a.a(strArr);
    }

    @Override // c.AbstractC0183a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC0183a.C0045a b(Context context, String[] strArr) {
        i.e(context, "context");
        i.e(strArr, "input");
        if (strArr.length == 0) {
            return new AbstractC0183a.C0045a(AbstractC0651A.d());
        }
        for (String str : strArr) {
            if (AbstractC0588a.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.a(AbstractC0651A.a(strArr.length), 16));
        for (String str2 : strArr) {
            C0644e c0644eA = AbstractC0646g.a(str2, Boolean.TRUE);
            linkedHashMap.put(c0644eA.e(), c0644eA.f());
        }
        return new AbstractC0183a.C0045a(linkedHashMap);
    }

    @Override // c.AbstractC0183a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i2, Intent intent) {
        if (i2 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                return AbstractC0651A.d();
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i3 : intArrayExtra) {
                arrayList.add(Boolean.valueOf(i3 == 0));
            }
            return AbstractC0651A.g(k.u(AbstractC0657e.k(stringArrayExtra), arrayList));
        }
        return AbstractC0651A.d();
    }
}
