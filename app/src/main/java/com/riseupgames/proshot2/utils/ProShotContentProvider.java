package com.riseupgames.proshot2.utils;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;

/* loaded from: classes.dex */
public class ProShotContentProvider extends ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f4299a = Uri.parse("content://com.riseupgames.proshot2.utils.ProShotContentProvider/country");

    /* renamed from: b, reason: collision with root package name */
    private static final UriMatcher f4300b;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f4300b = uriMatcher;
        uriMatcher.addURI("com.riseupgames.proshot2.utils.ProShotContentProvider", "countries", 1);
    }

    public static Uri a(String str) {
        Uri uriFromFile = Uri.fromFile(new File(str));
        return new Uri.Builder().authority("com.riseupgames.proshot2.utils.ProShotContentProvider").scheme("file").path(uriFromFile.getPath()).query(uriFromFile.getQuery()).fragment(uriFromFile.getFragment()).build();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
