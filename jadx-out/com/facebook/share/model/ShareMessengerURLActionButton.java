package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ShareMessengerURLActionButton extends com.facebook.share.model.ShareMessengerActionButton {

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f14601b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f14602c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14603d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14604e;

    /* renamed from: f, reason: collision with root package name */
    private final com.facebook.share.model.ShareMessengerURLActionButton.c f14605f;

    /* renamed from: g, reason: collision with root package name */
    public static final com.facebook.share.model.ShareMessengerURLActionButton.b f14600g = new com.facebook.share.model.ShareMessengerURLActionButton.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.ShareMessengerURLActionButton> CREATOR = new com.facebook.share.model.ShareMessengerURLActionButton.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareMessengerURLActionButton createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.ShareMessengerURLActionButton(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.ShareMessengerURLActionButton[] newArray(int i9) {
            return new com.facebook.share.model.ShareMessengerURLActionButton[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMessengerURLActionButton.c f14606a = new com.facebook.share.model.ShareMessengerURLActionButton.c("WebviewHeightRatioFull", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMessengerURLActionButton.c f14607b = new com.facebook.share.model.ShareMessengerURLActionButton.c("WebviewHeightRatioTall", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final com.facebook.share.model.ShareMessengerURLActionButton.c f14608c = new com.facebook.share.model.ShareMessengerURLActionButton.c("WebviewHeightRatioCompact", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.share.model.ShareMessengerURLActionButton.c[] f14609d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14610e;

        static {
            com.facebook.share.model.ShareMessengerURLActionButton.c[] a9 = a();
            f14609d = a9;
            f14610e = y7.AbstractC3489b.a(a9);
        }

        private c(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.share.model.ShareMessengerURLActionButton.c[] a() {
            return new com.facebook.share.model.ShareMessengerURLActionButton.c[]{f14606a, f14607b, f14608c};
        }

        public static com.facebook.share.model.ShareMessengerURLActionButton.c valueOf(java.lang.String str) {
            return (com.facebook.share.model.ShareMessengerURLActionButton.c) java.lang.Enum.valueOf(com.facebook.share.model.ShareMessengerURLActionButton.c.class, str);
        }

        public static com.facebook.share.model.ShareMessengerURLActionButton.c[] values() {
            return (com.facebook.share.model.ShareMessengerURLActionButton.c[]) f14609d.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessengerURLActionButton(android.os.Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14601b = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f14603d = parcel.readByte() != 0;
        this.f14602c = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f14605f = (com.facebook.share.model.ShareMessengerURLActionButton.c) parcel.readSerializable();
        this.f14604e = parcel.readByte() != 0;
    }

    @Override // com.facebook.share.model.ShareMessengerActionButton, android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i9);
        dest.writeParcelable(this.f14601b, 0);
        dest.writeByte(this.f14603d ? (byte) 1 : (byte) 0);
        dest.writeParcelable(this.f14602c, 0);
        dest.writeSerializable(this.f14605f);
        dest.writeByte(this.f14603d ? (byte) 1 : (byte) 0);
    }
}
