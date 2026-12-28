package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f4024a;

    /* renamed from: b, reason: collision with root package name */
    final long f4025b;

    /* renamed from: c, reason: collision with root package name */
    final long f4026c;

    /* renamed from: d, reason: collision with root package name */
    final float f4027d;

    /* renamed from: e, reason: collision with root package name */
    final long f4028e;

    /* renamed from: f, reason: collision with root package name */
    final int f4029f;

    /* renamed from: g, reason: collision with root package name */
    final CharSequence f4030g;

    /* renamed from: h, reason: collision with root package name */
    final long f4031h;

    /* renamed from: i, reason: collision with root package name */
    List f4032i;

    /* renamed from: j, reason: collision with root package name */
    final long f4033j;

    /* renamed from: k, reason: collision with root package name */
    final Bundle f4034k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final String f4035a;

        /* renamed from: b, reason: collision with root package name */
        private final CharSequence f4036b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4037c;

        /* renamed from: d, reason: collision with root package name */
        private final Bundle f4038d;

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
            public CustomAction[] newArray(int i5) {
                return new CustomAction[i5];
            }
        }

        CustomAction(Parcel parcel) {
            this.f4035a = parcel.readString();
            this.f4036b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f4037c = parcel.readInt();
            this.f4038d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f4036b) + ", mIcon=" + this.f4037c + ", mExtras=" + this.f4038d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f4035a);
            TextUtils.writeToParcel(this.f4036b, parcel, i5);
            parcel.writeInt(this.f4037c);
            parcel.writeBundle(this.f4038d);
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
        public PlaybackStateCompat[] newArray(int i5) {
            return new PlaybackStateCompat[i5];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f4024a = parcel.readInt();
        this.f4025b = parcel.readLong();
        this.f4027d = parcel.readFloat();
        this.f4031h = parcel.readLong();
        this.f4026c = parcel.readLong();
        this.f4028e = parcel.readLong();
        this.f4030g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f4032i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f4033j = parcel.readLong();
        this.f4034k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f4029f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f4024a + ", position=" + this.f4025b + ", buffered position=" + this.f4026c + ", speed=" + this.f4027d + ", updated=" + this.f4031h + ", actions=" + this.f4028e + ", error code=" + this.f4029f + ", error message=" + this.f4030g + ", custom actions=" + this.f4032i + ", active item id=" + this.f4033j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f4024a);
        parcel.writeLong(this.f4025b);
        parcel.writeFloat(this.f4027d);
        parcel.writeLong(this.f4031h);
        parcel.writeLong(this.f4026c);
        parcel.writeLong(this.f4028e);
        TextUtils.writeToParcel(this.f4030g, parcel, i5);
        parcel.writeTypedList(this.f4032i);
        parcel.writeLong(this.f4033j);
        parcel.writeBundle(this.f4034k);
        parcel.writeInt(this.f4029f);
    }
}
