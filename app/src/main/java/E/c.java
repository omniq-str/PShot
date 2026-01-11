package E;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: j, reason: collision with root package name */
    private int f202j;

    /* renamed from: k, reason: collision with root package name */
    private int f203k;

    /* renamed from: l, reason: collision with root package name */
    private LayoutInflater f204l;

    public c(Context context, int i2, Cursor cursor, int i3) {
        super(context, cursor, i3);
        this.f203k = i2;
        this.f202j = i2;
        this.f204l = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // E.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f204l.inflate(this.f203k, viewGroup, false);
    }

    @Override // E.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f204l.inflate(this.f202j, viewGroup, false);
    }
}
