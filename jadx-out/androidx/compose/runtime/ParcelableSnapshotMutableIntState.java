package androidx.compose.runtime;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParcelableSnapshotMutableIntState extends androidx.compose.runtime.c implements android.os.Parcelable {

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.ParcelableSnapshotMutableIntState.b f8368c = new androidx.compose.runtime.ParcelableSnapshotMutableIntState.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.runtime.ParcelableSnapshotMutableIntState> CREATOR = new androidx.compose.runtime.ParcelableSnapshotMutableIntState.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableIntState createFromParcel(android.os.Parcel parcel) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableIntState(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableIntState[] newArray(int i9) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableIntState[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableIntState(int i9) {
        super(i9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(l());
    }
}
