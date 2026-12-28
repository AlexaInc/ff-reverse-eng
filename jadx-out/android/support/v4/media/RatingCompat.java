package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class RatingCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.RatingCompat> CREATOR = new android.support.v4.media.RatingCompat.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f6953a;

    /* renamed from: b, reason: collision with root package name */
    private final float f6954b;

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.RatingCompat createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.media.RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.RatingCompat[] newArray(int i9) {
            return new android.support.v4.media.RatingCompat[i9];
        }
    }

    RatingCompat(int i9, float f9) {
        this.f6953a = i9;
        this.f6954b = f9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f6953a;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.f6953a);
        sb.append(" rating=");
        float f9 = this.f6954b;
        sb.append(f9 < 0.0f ? "unrated" : java.lang.String.valueOf(f9));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f6953a);
        parcel.writeFloat(this.f6954b);
    }
}
