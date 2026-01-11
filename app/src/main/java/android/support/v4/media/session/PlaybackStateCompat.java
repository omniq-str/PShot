package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f1142a;

    /* renamed from: b, reason: collision with root package name */
    final long f1143b;

    /* renamed from: c, reason: collision with root package name */
    final long f1144c;

    /* renamed from: d, reason: collision with root package name */
    final float f1145d;

    /* renamed from: e, reason: collision with root package name */
    final long f1146e;

    /* renamed from: f, reason: collision with root package name */
    final int f1147f;

    /* renamed from: g, reason: collision with root package name */
    final CharSequence f1148g;

    /* renamed from: h, reason: collision with root package name */
    final long f1149h;

    /* renamed from: i, reason: collision with root package name */
    List f1150i;

    /* renamed from: j, reason: collision with root package name */
    final long f1151j;

    /* renamed from: k, reason: collision with root package name */
    final Bundle f1152k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final String f1153a;

        /* renamed from: b, reason: collision with root package name */
        private final CharSequence f1154b;

        /* renamed from: c, reason: collision with root package name */
        private final int f1155c;

        /* renamed from: d, reason: collision with root package name */
        private final Bundle f1156d;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i2) {
                return new CustomAction[i2];
            }
        }

        CustomAction(Parcel parcel) {
            this.f1153a = parcel.readString();
            this.f1154b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f1155c = parcel.readInt();
            this.f1156d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f1154b) + ", mIcon=" + this.f1155c + ", mExtras=" + this.f1156d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f1153a);
            TextUtils.writeToParcel(this.f1154b, parcel, i2);
            parcel.writeInt(this.f1155c);
            parcel.writeBundle(this.f1156d);
        }
    }

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i2) {
            return new PlaybackStateCompat[i2];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f1142a = parcel.readInt();
        this.f1143b = parcel.readLong();
        this.f1145d = parcel.readFloat();
        this.f1149h = parcel.readLong();
        this.f1144c = parcel.readLong();
        this.f1146e = parcel.readLong();
        this.f1148g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1150i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f1151j = parcel.readLong();
        this.f1152k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f1147f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f1142a + ", position=" + this.f1143b + ", buffered position=" + this.f1144c + ", speed=" + this.f1145d + ", updated=" + this.f1149h + ", actions=" + this.f1146e + ", error code=" + this.f1147f + ", error message=" + this.f1148g + ", custom actions=" + this.f1150i + ", active item id=" + this.f1151j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1142a);
        parcel.writeLong(this.f1143b);
        parcel.writeFloat(this.f1145d);
        parcel.writeLong(this.f1149h);
        parcel.writeLong(this.f1144c);
        parcel.writeLong(this.f1146e);
        TextUtils.writeToParcel(this.f1148g, parcel, i2);
        parcel.writeTypedList(this.f1150i);
        parcel.writeLong(this.f1151j);
        parcel.writeBundle(this.f1152k);
        parcel.writeInt(this.f1147f);
    }
}
