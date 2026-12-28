package androidx.compose.runtime;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ParcelableSnapshotMutableState<T> extends androidx.compose.runtime.e implements android.os.Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.ParcelableSnapshotMutableState.b f8370d = new androidx.compose.runtime.ParcelableSnapshotMutableState.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.compose.runtime.ParcelableSnapshotMutableState<java.lang.Object>> CREATOR = new androidx.compose.runtime.ParcelableSnapshotMutableState.a();

    public static final class a implements android.os.Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableState createFromParcel(android.os.Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableState createFromParcel(android.os.Parcel parcel, java.lang.ClassLoader classLoader) {
            A.i a9;
            if (classLoader == null) {
                classLoader = androidx.compose.runtime.ParcelableSnapshotMutableState.a.class.getClassLoader();
            }
            java.lang.Object readValue = parcel.readValue(classLoader);
            int readInt = parcel.readInt();
            if (readInt == 0) {
                a9 = A.j.a();
            } else if (readInt == 1) {
                a9 = A.j.c();
            } else {
                if (readInt != 2) {
                    throw new java.lang.IllegalStateException("Unsupported MutableState policy " + readInt + " was restored");
                }
                a9 = A.j.b();
            }
            return new androidx.compose.runtime.ParcelableSnapshotMutableState(readValue, a9);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.compose.runtime.ParcelableSnapshotMutableState[] newArray(int i9) {
            return new androidx.compose.runtime.ParcelableSnapshotMutableState[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public ParcelableSnapshotMutableState(java.lang.Object obj, A.i iVar) {
        super(obj, iVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10;
        parcel.writeValue(m());
        A.i l9 = l();
        if (kotlin.jvm.internal.Intrinsics.a(l9, A.j.a())) {
            i10 = 0;
        } else if (kotlin.jvm.internal.Intrinsics.a(l9, A.j.c())) {
            i10 = 1;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.a(l9, A.j.b())) {
                throw new java.lang.IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i10 = 2;
        }
        parcel.writeInt(i10);
    }
}
