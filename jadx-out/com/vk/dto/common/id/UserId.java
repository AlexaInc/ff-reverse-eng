package com.vk.dto.common.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UserId implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final long f23024a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.vk.dto.common.id.UserId.b f23022b = new com.vk.dto.common.id.UserId.b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final com.vk.dto.common.id.UserId f23023c = new com.vk.dto.common.id.UserId(0);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.vk.dto.common.id.UserId> CREATOR = new com.vk.dto.common.id.UserId.a();

    @kotlin.Metadata
    public static final class GsonSerializer implements com.google.gson.JsonSerializer<com.vk.dto.common.id.UserId>, com.google.gson.JsonDeserializer<com.vk.dto.common.id.UserId> {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f23025a;

        public GsonSerializer() {
            this(false, 1, null);
        }

        @Override // com.google.gson.JsonDeserializer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.vk.dto.common.id.UserId deserialize(com.google.gson.JsonElement jsonElement, java.lang.reflect.Type type, com.google.gson.JsonDeserializationContext jsonDeserializationContext) {
            if (jsonElement == null || jsonElement.isJsonNull()) {
                return null;
            }
            long asLong = jsonElement.getAsLong();
            if (!this.f23025a) {
                return new com.vk.dto.common.id.UserId(asLong);
            }
            boolean z9 = asLong < 0;
            long abs = java.lang.Math.abs(asLong);
            if (abs < 2147483647L) {
                throw new java.lang.IllegalStateException("abs of owner id should be >= MAX_INT");
            }
            long j9 = abs - com.google.protobuf.Reader.READ_DONE;
            if (z9) {
                j9 = -j9;
            }
            return new com.vk.dto.common.id.UserId(j9);
        }

        @Override // com.google.gson.JsonSerializer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.gson.JsonElement serialize(com.vk.dto.common.id.UserId userId, java.lang.reflect.Type type, com.google.gson.JsonSerializationContext jsonSerializationContext) {
            return new com.google.gson.JsonPrimitive(java.lang.Long.valueOf(userId == null ? -1L : !this.f23025a ? userId.getValue() : userId.getValue() < 0 ? userId.getValue() - com.google.protobuf.Reader.READ_DONE : userId.getValue() + com.google.protobuf.Reader.READ_DONE));
        }

        public GsonSerializer(boolean z9) {
            this.f23025a = z9;
        }

        public /* synthetic */ GsonSerializer(boolean z9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? false : z9);
        }
    }

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.vk.dto.common.id.UserId createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.vk.dto.common.id.UserId(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.vk.dto.common.id.UserId[] newArray(int i9) {
            return new com.vk.dto.common.id.UserId[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public UserId(long j9) {
        this.f23024a = j9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.vk.dto.common.id.UserId) && this.f23024a == ((com.vk.dto.common.id.UserId) obj).f23024a;
    }

    public final long getValue() {
        return this.f23024a;
    }

    public int hashCode() {
        return Y0.u.a(this.f23024a);
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(this.f23024a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f23024a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserId(android.os.Parcel parcel) {
        this(parcel.readLong());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
