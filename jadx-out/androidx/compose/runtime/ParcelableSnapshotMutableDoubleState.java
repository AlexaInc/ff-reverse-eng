package androidx.compose.runtime;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParcelableSnapshotMutableDoubleState extends androidx.compose.runtime.a implements android.os.Parcelable {

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.ParcelableSnapshotMutableDoubleState.b f8366c = new androidx.compose.runtime.ParcelableSnapshotMutableDoubleState.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.runtime.ParcelableSnapshotMutableDoubleState> CREATOR = new androidx.compose.runtime.ParcelableSnapshotMutableDoubleState.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableDoubleState createFromParcel(android.os.Parcel parcel) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableDoubleState(parcel.readDouble());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableDoubleState[] newArray(int i9) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableDoubleState[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableDoubleState(double d9) {
        super(d9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeDouble(l());
    }
}
