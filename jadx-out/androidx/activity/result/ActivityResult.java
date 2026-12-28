package androidx.activity.result;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ActivityResult implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final int f6992a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Intent f6993b;

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.activity.result.ActivityResult.b f6991c = new androidx.activity.result.ActivityResult.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.activity.result.ActivityResult> CREATOR = new androidx.activity.result.ActivityResult.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.ActivityResult createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new androidx.activity.result.ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.ActivityResult[] newArray(int i9) {
            return new androidx.activity.result.ActivityResult[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.lang.String a(int i9) {
            return i9 != -1 ? i9 != 0 ? java.lang.String.valueOf(i9) : "RESULT_CANCELED" : "RESULT_OK";
        }

        private b() {
        }
    }

    public ActivityResult(int i9, android.content.Intent intent) {
        this.f6992a = i9;
        this.f6993b = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final android.content.Intent i() {
        return this.f6993b;
    }

    public final int l() {
        return this.f6992a;
    }

    public java.lang.String toString() {
        return "ActivityResult{resultCode=" + f6991c.a(this.f6992a) + ", data=" + this.f6993b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.f6992a);
        dest.writeInt(this.f6993b == null ? 0 : 1);
        android.content.Intent intent = this.f6993b;
        if (intent != null) {
            intent.writeToParcel(dest, i9);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityResult(android.os.Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (android.content.Intent) android.content.Intent.CREATOR.createFromParcel(parcel));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
