package com.google.firebase;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Timestamp implements java.lang.Comparable<com.google.firebase.Timestamp>, android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final long f21811a;

    /* renamed from: b, reason: collision with root package name */
    private final int f21812b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.firebase.Timestamp.b f21810c = new com.google.firebase.Timestamp.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.google.firebase.Timestamp> CREATOR = new com.google.firebase.Timestamp.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.firebase.Timestamp createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.google.firebase.Timestamp(source.readLong(), source.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.firebase.Timestamp[] newArray(int i9) {
            return new com.google.firebase.Timestamp[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j9, int i9) {
            if (i9 < 0 || i9 >= 1000000000) {
                throw new java.lang.IllegalArgumentException(("Timestamp nanoseconds out of range: " + i9).toString());
            }
            if (-62135596800L > j9 || j9 >= 253402300800L) {
                throw new java.lang.IllegalArgumentException(("Timestamp seconds out of range: " + j9).toString());
            }
        }

        private b() {
        }
    }

    public Timestamp(long j9, int i9) {
        f21810c.b(j9, i9);
        this.f21811a = j9;
        this.f21812b = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != this) {
            return (obj instanceof com.google.firebase.Timestamp) && compareTo((com.google.firebase.Timestamp) obj) == 0;
        }
        return true;
    }

    public int hashCode() {
        long j9 = this.f21811a;
        return (((((int) j9) * 1369) + ((int) (j9 >> 32))) * 37) + this.f21812b;
    }

    @Override // java.lang.Comparable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public int compareTo(com.google.firebase.Timestamp other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return u7.AbstractC3329a.b(this, other, new G7.v() { // from class: com.google.firebase.Timestamp.c
            @Override // G7.v, L7.g
            public java.lang.Object get(java.lang.Object obj) {
                return java.lang.Long.valueOf(((com.google.firebase.Timestamp) obj).q());
            }
        }, new G7.v() { // from class: com.google.firebase.Timestamp.d
            @Override // G7.v, L7.g
            public java.lang.Object get(java.lang.Object obj) {
                return java.lang.Integer.valueOf(((com.google.firebase.Timestamp) obj).m());
            }
        });
    }

    public final int m() {
        return this.f21812b;
    }

    public final long q() {
        return this.f21811a;
    }

    public java.lang.String toString() {
        return "Timestamp(seconds=" + this.f21811a + ", nanoseconds=" + this.f21812b + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f21811a);
        dest.writeInt(this.f21812b);
    }
}
