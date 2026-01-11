package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.b;
import android.support.v4.media.session.MediaSessionCompat;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f1106a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f1107b;

    /* renamed from: c, reason: collision with root package name */
    private final CharSequence f1108c;

    /* renamed from: d, reason: collision with root package name */
    private final CharSequence f1109d;

    /* renamed from: e, reason: collision with root package name */
    private final Bitmap f1110e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f1111f;

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f1112g;

    /* renamed from: h, reason: collision with root package name */
    private final Uri f1113h;

    /* renamed from: i, reason: collision with root package name */
    private Object f1114i;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i2) {
            return new MediaDescriptionCompat[i2];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f1115a;

        /* renamed from: b, reason: collision with root package name */
        private CharSequence f1116b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f1117c;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f1118d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f1119e;

        /* renamed from: f, reason: collision with root package name */
        private Uri f1120f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f1121g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f1122h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f1115a, this.f1116b, this.f1117c, this.f1118d, this.f1119e, this.f1120f, this.f1121g, this.f1122h);
        }

        public b b(CharSequence charSequence) {
            this.f1118d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f1121g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f1119e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f1120f = uri;
            return this;
        }

        public b f(String str) {
            this.f1115a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f1122h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f1117c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f1116b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f1106a = str;
        this.f1107b = charSequence;
        this.f1108c = charSequence2;
        this.f1109d = charSequence3;
        this.f1110e = bitmap;
        this.f1111f = uri;
        this.f1112g = bundle;
        this.f1113h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        bVar.f(android.support.v4.media.a.f(obj));
        bVar.i(android.support.v4.media.a.h(obj));
        bVar.h(android.support.v4.media.a.g(obj));
        bVar.b(android.support.v4.media.a.b(obj));
        bVar.d(android.support.v4.media.a.d(obj));
        bVar.e(android.support.v4.media.a.e(obj));
        Bundle bundleC = android.support.v4.media.a.c(obj);
        if (bundleC != null) {
            MediaSessionCompat.a(bundleC);
            uri = (Uri) bundleC.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleC;
        } else if (!bundleC.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleC.size() != 2) {
            bundleC.remove("android.support.v4.media.description.MEDIA_URI");
            bundleC.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleC;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else {
            bVar.g(android.support.v4.media.b.a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.f1114i = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f1114i;
        if (obj != null) {
            return obj;
        }
        Object objB = a.C0017a.b();
        a.C0017a.g(objB, this.f1106a);
        a.C0017a.i(objB, this.f1107b);
        a.C0017a.h(objB, this.f1108c);
        a.C0017a.c(objB, this.f1109d);
        a.C0017a.e(objB, this.f1110e);
        a.C0017a.f(objB, this.f1111f);
        a.C0017a.d(objB, this.f1112g);
        b.a.a(objB, this.f1113h);
        Object objA = a.C0017a.a(objB);
        this.f1114i = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f1107b) + ", " + ((Object) this.f1108c) + ", " + ((Object) this.f1109d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        android.support.v4.media.a.i(b(), parcel, i2);
    }
}
