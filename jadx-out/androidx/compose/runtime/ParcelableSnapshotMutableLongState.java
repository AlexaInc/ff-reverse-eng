package androidx.compose.runtime;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParcelableSnapshotMutableLongState extends androidx.compose.runtime.d implements android.os.Parcelable {

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.ParcelableSnapshotMutableLongState.b f8369c = new androidx.compose.runtime.ParcelableSnapshotMutableLongState.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.runtime.ParcelableSnapshotMutableLongState> CREATOR = new androidx.compose.runtime.ParcelableSnapshotMutableLongState.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableLongState createFromParcel(android.os.Parcel parcel) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableLongState(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableLongState[] newArray(int i9) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableLongState[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableLongState(long j9) {
        super(j9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeLong(l());
    }
}
