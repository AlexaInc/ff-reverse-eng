package android.support.v4.media.session;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class MediaSessionCompat {

    public static final class QueueItem implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.QueueItem> CREATOR = new android.support.v4.media.session.MediaSessionCompat.QueueItem.a();

        /* renamed from: a, reason: collision with root package name */
        private final android.support.v4.media.MediaDescriptionCompat f6956a;

        /* renamed from: b, reason: collision with root package name */
        private final long f6957b;

        static class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.QueueItem createFromParcel(android.os.Parcel parcel) {
                return new android.support.v4.media.session.MediaSessionCompat.QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.QueueItem[] newArray(int i9) {
                return new android.support.v4.media.session.MediaSessionCompat.QueueItem[i9];
            }
        }

        QueueItem(android.os.Parcel parcel) {
            this.f6956a = android.support.v4.media.MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f6957b = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public java.lang.String toString() {
            return "MediaSession.QueueItem {Description=" + this.f6956a + ", Id=" + this.f6957b + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            this.f6956a.writeToParcel(parcel, i9);
            parcel.writeLong(this.f6957b);
        }
    }

    public static final class ResultReceiverWrapper implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper> CREATOR = new android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper.a();

        /* renamed from: a, reason: collision with root package name */
        android.os.ResultReceiver f6958a;

        static class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper createFromParcel(android.os.Parcel parcel) {
                return new android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper[] newArray(int i9) {
                return new android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper[i9];
            }
        }

        ResultReceiverWrapper(android.os.Parcel parcel) {
            this.f6958a = (android.os.ResultReceiver) android.os.ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            this.f6958a.writeToParcel(parcel, i9);
        }
    }

    public static final class Token implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<android.support.v4.media.session.MediaSessionCompat.Token> CREATOR = new android.support.v4.media.session.MediaSessionCompat.Token.a();

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Object f6959a;

        /* renamed from: b, reason: collision with root package name */
        private android.support.v4.media.session.a f6960b;

        /* renamed from: c, reason: collision with root package name */
        private android.os.Bundle f6961c;

        static class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.Token createFromParcel(android.os.Parcel parcel) {
                return new android.support.v4.media.session.MediaSessionCompat.Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public android.support.v4.media.session.MediaSessionCompat.Token[] newArray(int i9) {
                return new android.support.v4.media.session.MediaSessionCompat.Token[i9];
            }
        }

        Token(java.lang.Object obj) {
            this(obj, null, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof android.support.v4.media.session.MediaSessionCompat.Token)) {
                return false;
            }
            android.support.v4.media.session.MediaSessionCompat.Token token = (android.support.v4.media.session.MediaSessionCompat.Token) obj;
            java.lang.Object obj2 = this.f6959a;
            if (obj2 == null) {
                return token.f6959a == null;
            }
            java.lang.Object obj3 = token.f6959a;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            java.lang.Object obj = this.f6959a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeParcelable((android.os.Parcelable) this.f6959a, i9);
        }

        Token(java.lang.Object obj, android.support.v4.media.session.a aVar, android.os.Bundle bundle) {
            this.f6959a = obj;
            this.f6960b = aVar;
            this.f6961c = bundle;
        }
    }

    public static void a(android.os.Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(android.support.v4.media.session.MediaSessionCompat.class.getClassLoader());
        }
    }
}
