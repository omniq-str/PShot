package q0;

import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import java.util.Arrays;

/* renamed from: q0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0580q extends AbstractCursor {

    /* renamed from: a, reason: collision with root package name */
    private final Cursor f7154a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f7155b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7156c;

    public C0580q(Cursor cursor) {
        this.f7154a = cursor;
        String[] columnNames = cursor.getColumnNames();
        this.f7155b = new String[columnNames.length];
        int columnIndex = cursor.getColumnIndex("document_id");
        this.f7156c = columnIndex;
        if (columnIndex == -1) {
            throw new IllegalStateException("document_id not found in original Cursor: " + Arrays.toString(columnNames));
        }
        for (int i2 = 0; i2 < columnNames.length; i2++) {
            if (i2 == this.f7156c) {
                this.f7155b[i2] = "_id";
            } else {
                this.f7155b[i2] = columnNames[i2];
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7154a.close();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7154a.getBlob(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getColumnIndex(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = this.f7155b;
            if (i2 >= strArr.length) {
                return -1;
            }
            if (strArr[i2].equals(str)) {
                return i2;
            }
            i2++;
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f7155b;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.f7154a.getCount();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7154a.getDouble(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7154a.getFloat(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7155b[i2].equals("_id") ? this.f7154a.getInt(this.f7156c) : this.f7154a.getInt(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7155b[i2].equals("_id") ? this.f7154a.getLong(this.f7156c) : this.f7154a.getLong(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7154a.getShort(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        int position = getPosition();
        this.f7154a.getPosition();
        if (position == -1 || position >= getCount()) {
            throw new CursorIndexOutOfBoundsException("Cursor position invalid: " + position + ", count: " + getCount());
        }
        if (this.f7154a.moveToPosition(position)) {
            return this.f7155b[i2].equals("_id") ? this.f7154a.getString(this.f7156c) : this.f7154a.getString(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + position);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getType(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7154a.getType(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i2) {
        if (i2 < 0 || i2 >= this.f7155b.length) {
            throw new CursorIndexOutOfBoundsException("Invalid column index: " + i2);
        }
        if (this.f7154a.moveToPosition(getPosition())) {
            return this.f7155b[i2].equals("_id") ? this.f7154a.isNull(this.f7156c) : this.f7154a.isNull(i2);
        }
        throw new IllegalStateException("Failed to sync wrapped cursor to position: " + getPosition());
    }
}
