package androidx.compose.runtime;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParcelableSnapshotMutableFloatState extends androidx.compose.runtime.b implements android.os.Parcelable {

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.ParcelableSnapshotMutableFloatState.b f8367c = new androidx.compose.runtime.ParcelableSnapshotMutableFloatState.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.runtime.ParcelableSnapshotMutableFloatState> CREATOR = new androidx.compose.runtime.ParcelableSnapshotMutableFloatState.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableFloatState createFromParcel(android.os.Parcel parcel) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableFloatState(parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableFloatState[] newArray(int i9) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableFloatState[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableFloatState(float f9) {
        super(f9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeFloat(l());
    }
}
