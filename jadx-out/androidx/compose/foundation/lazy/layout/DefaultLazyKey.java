package androidx.compose.foundation.lazy.layout;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
final class DefaultLazyKey implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final int f8365a;

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.compose.foundation.lazy.layout.DefaultLazyKey.b f8364b = new androidx.compose.foundation.lazy.layout.DefaultLazyKey.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.foundation.lazy.layout.DefaultLazyKey> CREATOR = new androidx.compose.foundation.lazy.layout.DefaultLazyKey.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.foundation.lazy.layout.DefaultLazyKey createFromParcel(android.os.Parcel parcel) {
            return new androidx.compose.foundation.lazy.layout.DefaultLazyKey(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.foundation.lazy.layout.DefaultLazyKey[] newArray(int i9) {
            return new androidx.compose.foundation.lazy.layout.DefaultLazyKey[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public DefaultLazyKey(int i9) {
        this.f8365a = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof androidx.compose.foundation.lazy.layout.DefaultLazyKey) && this.f8365a == ((androidx.compose.foundation.lazy.layout.DefaultLazyKey) obj).f8365a;
    }

    public int hashCode() {
        return this.f8365a;
    }

    public java.lang.String toString() {
        return "DefaultLazyKey(index=" + this.f8365a + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f8365a);
    }
}
