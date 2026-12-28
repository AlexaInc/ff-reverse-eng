package android.support.v4.media.session;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class PlaybackStateCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat> CREATOR = new android.support.v4.media.session.PlaybackStateCompat.a();

    /* renamed from: a, reason: collision with root package name */
    final int f6967a;

    /* renamed from: b, reason: collision with root package name */
    final long f6968b;

    /* renamed from: c, reason: collision with root package name */
    final long f6969c;

    /* renamed from: d, reason: collision with root package name */
    final float f6970d;

    /* renamed from: e, reason: collision with root package name */
    final long f6971e;

    /* renamed from: f, reason: collision with root package name */
    final int f6972f;

    /* renamed from: g, reason: collision with root package name */
    final java.lang.CharSequence f6973g;

    /* renamed from: h, reason: collision with root package name */
    final long f6974h;

    /* renamed from: i, reason: collision with root package name */
    java.util.List f6975i;

    /* renamed from: j, reason: collision with root package name */
    final long f6976j;

    /* renamed from: k, reason: collision with root package name */
    final android.os.Bundle f6977k;

    public static final class CustomAction implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.PlaybackStateCompat.CustomAction> CREATOR = new android.support.v4.media.session.PlaybackStateCompat.CustomAction.a();

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6978a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.CharSequence f6979b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6980c;

        /* renamed from: d, reason: collision with root package name */
        private final android.os.Bundle f6981d;

        static class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.PlaybackStateCompat.CustomAction createFromParcel(android.os.Parcel parcel) {
                return new android.support.v4.media.session.PlaybackStateCompat.CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.PlaybackStateCompat.CustomAction[] newArray(int i9) {
                return new android.support.v4.media.session.PlaybackStateCompat.CustomAction[i9];
            }
        }

        CustomAction(android.os.Parcel parcel) {
            this.f6978a = parcel.readString();
            this.f6979b = (java.lang.CharSequence) android.text.TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f6980c = parcel.readInt();
            this.f6981d = parcel.readBundle(android.support.v4.media.session.MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public java.lang.String toString() {
            return "Action:mName='" + ((java.lang.Object) this.f6979b) + ", mIcon=" + this.f6980c + ", mExtras=" + this.f6981d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeString(this.f6978a);
            android.text.TextUtils.writeToParcel(this.f6979b, parcel, i9);
            parcel.writeInt(this.f6980c);
            parcel.writeBundle(this.f6981d);
        }
    }

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.session.PlaybackStateCompat createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.media.session.PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.session.PlaybackStateCompat[] newArray(int i9) {
            return new android.support.v4.media.session.PlaybackStateCompat[i9];
        }
    }

    PlaybackStateCompat(android.os.Parcel parcel) {
        this.f6967a = parcel.readInt();
        this.f6968b = parcel.readLong();
        this.f6970d = parcel.readFloat();
        this.f6974h = parcel.readLong();
        this.f6969c = parcel.readLong();
        this.f6971e = parcel.readLong();
        this.f6973g = (java.lang.CharSequence) android.text.TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f6975i = parcel.createTypedArrayList(android.support.v4.media.session.PlaybackStateCompat.CustomAction.CREATOR);
        this.f6976j = parcel.readLong();
        this.f6977k = parcel.readBundle(android.support.v4.media.session.MediaSessionCompat.class.getClassLoader());
        this.f6972f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String toString() {
        return "PlaybackState {state=" + this.f6967a + ", position=" + this.f6968b + ", buffered position=" + this.f6969c + ", speed=" + this.f6970d + ", updated=" + this.f6974h + ", actions=" + this.f6971e + ", error code=" + this.f6972f + ", error message=" + this.f6973g + ", custom actions=" + this.f6975i + ", active item id=" + this.f6976j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f6967a);
        parcel.writeLong(this.f6968b);
        parcel.writeFloat(this.f6970d);
        parcel.writeLong(this.f6974h);
        parcel.writeLong(this.f6969c);
        parcel.writeLong(this.f6971e);
        android.text.TextUtils.writeToParcel(this.f6973g, parcel, i9);
        parcel.writeTypedList(this.f6975i);
        parcel.writeLong(this.f6976j);
        parcel.writeBundle(this.f6977k);
        parcel.writeInt(this.f6972f);
    }
}
