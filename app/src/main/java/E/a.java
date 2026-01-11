package E;

import E.b;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f190a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f191b;

    /* renamed from: c, reason: collision with root package name */
    protected Cursor f192c;

    /* renamed from: d, reason: collision with root package name */
    protected Context f193d;

    /* renamed from: e, reason: collision with root package name */
    protected int f194e;

    /* renamed from: f, reason: collision with root package name */
    protected C0005a f195f;

    /* renamed from: g, reason: collision with root package name */
    protected DataSetObserver f196g;

    /* renamed from: h, reason: collision with root package name */
    protected E.b f197h;

    /* renamed from: i, reason: collision with root package name */
    protected FilterQueryProvider f198i;

    /* renamed from: E.a$a, reason: collision with other inner class name */
    private class C0005a extends ContentObserver {
        C0005a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f190a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f190a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, int i2) {
        f(context, cursor, i2);
    }

    @Override // E.b.a
    public CharSequence a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // E.b.a
    public void b(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // E.b.a
    public Cursor c() {
        return this.f192c;
    }

    @Override // E.b.a
    public Cursor d(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f198i;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f192c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i2) {
        if ((i2 & 1) == 1) {
            i2 |= 2;
            this.f191b = true;
        } else {
            this.f191b = false;
        }
        boolean z2 = cursor != null;
        this.f192c = cursor;
        this.f190a = z2;
        this.f193d = context;
        this.f194e = z2 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i2 & 2) == 2) {
            this.f195f = new C0005a();
            this.f196g = new b();
        } else {
            this.f195f = null;
            this.f196g = null;
        }
        if (z2) {
            C0005a c0005a = this.f195f;
            if (c0005a != null) {
                cursor.registerContentObserver(c0005a);
            }
            DataSetObserver dataSetObserver = this.f196g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f190a || (cursor = this.f192c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f190a) {
            return null;
        }
        this.f192c.moveToPosition(i2);
        if (view == null) {
            view = g(this.f193d, this.f192c, viewGroup);
        }
        e(view, this.f193d, this.f192c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f197h == null) {
            this.f197h = new E.b(this);
        }
        return this.f197h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        Cursor cursor;
        if (!this.f190a || (cursor = this.f192c) == null) {
            return null;
        }
        cursor.moveToPosition(i2);
        return this.f192c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        Cursor cursor;
        if (this.f190a && (cursor = this.f192c) != null && cursor.moveToPosition(i2)) {
            return this.f192c.getLong(this.f194e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f190a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f192c.moveToPosition(i2)) {
            if (view == null) {
                view = h(this.f193d, this.f192c, viewGroup);
            }
            e(view, this.f193d, this.f192c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i2);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    protected void i() {
        Cursor cursor;
        if (!this.f191b || (cursor = this.f192c) == null || cursor.isClosed()) {
            return;
        }
        this.f190a = this.f192c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f192c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0005a c0005a = this.f195f;
            if (c0005a != null) {
                cursor2.unregisterContentObserver(c0005a);
            }
            DataSetObserver dataSetObserver = this.f196g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f192c = cursor;
        if (cursor != null) {
            C0005a c0005a2 = this.f195f;
            if (c0005a2 != null) {
                cursor.registerContentObserver(c0005a2);
            }
            DataSetObserver dataSetObserver2 = this.f196g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f194e = cursor.getColumnIndexOrThrow("_id");
            this.f190a = true;
            notifyDataSetChanged();
        } else {
            this.f194e = -1;
            this.f190a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
