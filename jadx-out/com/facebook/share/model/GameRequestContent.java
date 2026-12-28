package com.facebook.share.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class GameRequestContent implements com.facebook.share.model.ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14539a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14540b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f14541c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f14542d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14543e;

    /* renamed from: f, reason: collision with root package name */
    private final com.facebook.share.model.GameRequestContent.a f14544f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f14545g;

    /* renamed from: h, reason: collision with root package name */
    private final com.facebook.share.model.GameRequestContent.e f14546h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.List f14547i;

    /* renamed from: j, reason: collision with root package name */
    public static final com.facebook.share.model.GameRequestContent.d f14538j = new com.facebook.share.model.GameRequestContent.d(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.share.model.GameRequestContent> CREATOR = new com.facebook.share.model.GameRequestContent.c();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.a f14548a = new com.facebook.share.model.GameRequestContent.a("SEND", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.a f14549b = new com.facebook.share.model.GameRequestContent.a("ASKFOR", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.a f14550c = new com.facebook.share.model.GameRequestContent.a("TURN", 2);

        /* renamed from: d, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.a f14551d = new com.facebook.share.model.GameRequestContent.a("INVITE", 3);

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.share.model.GameRequestContent.a[] f14552e;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14553f;

        static {
            com.facebook.share.model.GameRequestContent.a[] a9 = a();
            f14552e = a9;
            f14553f = y7.AbstractC3489b.a(a9);
        }

        private a(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.share.model.GameRequestContent.a[] a() {
            return new com.facebook.share.model.GameRequestContent.a[]{f14548a, f14549b, f14550c, f14551d};
        }

        public static com.facebook.share.model.GameRequestContent.a valueOf(java.lang.String str) {
            return (com.facebook.share.model.GameRequestContent.a) java.lang.Enum.valueOf(com.facebook.share.model.GameRequestContent.a.class, str);
        }

        public static com.facebook.share.model.GameRequestContent.a[] values() {
            return (com.facebook.share.model.GameRequestContent.a[]) f14552e.clone();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f14554a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f14555b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.List f14556c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f14557d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f14558e;

        /* renamed from: f, reason: collision with root package name */
        private com.facebook.share.model.GameRequestContent.a f14559f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f14560g;

        /* renamed from: h, reason: collision with root package name */
        private com.facebook.share.model.GameRequestContent.e f14561h;

        /* renamed from: i, reason: collision with root package name */
        private java.util.List f14562i;

        public com.facebook.share.model.GameRequestContent a() {
            return new com.facebook.share.model.GameRequestContent(this, null);
        }

        public final com.facebook.share.model.GameRequestContent.a b() {
            return this.f14559f;
        }

        public final java.lang.String c() {
            return this.f14555b;
        }

        public final java.lang.String d() {
            return this.f14557d;
        }

        public final com.facebook.share.model.GameRequestContent.e e() {
            return this.f14561h;
        }

        public final java.lang.String f() {
            return this.f14554a;
        }

        public final java.lang.String g() {
            return this.f14560g;
        }

        public final java.util.List h() {
            return this.f14556c;
        }

        public final java.util.List i() {
            return this.f14562i;
        }

        public final java.lang.String j() {
            return this.f14558e;
        }

        public final com.facebook.share.model.GameRequestContent.b k(java.lang.String str) {
            this.f14557d = str;
            return this;
        }

        public final com.facebook.share.model.GameRequestContent.b l(java.lang.String str) {
            this.f14554a = str;
            return this;
        }

        public final com.facebook.share.model.GameRequestContent.b m(java.util.List list) {
            this.f14556c = list;
            return this;
        }

        public final com.facebook.share.model.GameRequestContent.b n(java.lang.String str) {
            this.f14558e = str;
            return this;
        }
    }

    public static final class c implements android.os.Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.GameRequestContent createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.share.model.GameRequestContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.share.model.GameRequestContent[] newArray(int i9) {
            return new com.facebook.share.model.GameRequestContent[i9];
        }
    }

    public static final class d {
        public /* synthetic */ d(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.e f14563a = new com.facebook.share.model.GameRequestContent.e("APP_USERS", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.e f14564b = new com.facebook.share.model.GameRequestContent.e("APP_NON_USERS", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final com.facebook.share.model.GameRequestContent.e f14565c = new com.facebook.share.model.GameRequestContent.e("EVERYBODY", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.share.model.GameRequestContent.e[] f14566d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14567e;

        static {
            com.facebook.share.model.GameRequestContent.e[] a9 = a();
            f14566d = a9;
            f14567e = y7.AbstractC3489b.a(a9);
        }

        private e(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.share.model.GameRequestContent.e[] a() {
            return new com.facebook.share.model.GameRequestContent.e[]{f14563a, f14564b, f14565c};
        }

        public static com.facebook.share.model.GameRequestContent.e valueOf(java.lang.String str) {
            return (com.facebook.share.model.GameRequestContent.e) java.lang.Enum.valueOf(com.facebook.share.model.GameRequestContent.e.class, str);
        }

        public static com.facebook.share.model.GameRequestContent.e[] values() {
            return (com.facebook.share.model.GameRequestContent.e[]) f14566d.clone();
        }
    }

    public /* synthetic */ GameRequestContent(com.facebook.share.model.GameRequestContent.b bVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final java.lang.String getTitle() {
        return this.f14542d;
    }

    public final com.facebook.share.model.GameRequestContent.a i() {
        return this.f14544f;
    }

    public final java.lang.String l() {
        return this.f14540b;
    }

    public final java.lang.String m() {
        return this.f14543e;
    }

    public final com.facebook.share.model.GameRequestContent.e n() {
        return this.f14546h;
    }

    public final java.lang.String o() {
        return this.f14539a;
    }

    public final java.lang.String p() {
        return this.f14545g;
    }

    public final java.util.List q() {
        return this.f14541c;
    }

    public final java.util.List r() {
        return this.f14547i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f14539a);
        out.writeString(this.f14540b);
        out.writeStringList(this.f14541c);
        out.writeString(this.f14542d);
        out.writeString(this.f14543e);
        out.writeSerializable(this.f14544f);
        out.writeString(this.f14545g);
        out.writeSerializable(this.f14546h);
        out.writeStringList(this.f14547i);
    }

    private GameRequestContent(com.facebook.share.model.GameRequestContent.b bVar) {
        this.f14539a = bVar.f();
        this.f14540b = bVar.c();
        this.f14541c = bVar.h();
        this.f14542d = bVar.j();
        this.f14543e = bVar.d();
        this.f14544f = bVar.b();
        this.f14545g = bVar.g();
        this.f14546h = bVar.e();
        this.f14547i = bVar.i();
    }

    public GameRequestContent(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14539a = parcel.readString();
        this.f14540b = parcel.readString();
        this.f14541c = parcel.createStringArrayList();
        this.f14542d = parcel.readString();
        this.f14543e = parcel.readString();
        this.f14544f = (com.facebook.share.model.GameRequestContent.a) parcel.readSerializable();
        this.f14545g = parcel.readString();
        this.f14546h = (com.facebook.share.model.GameRequestContent.e) parcel.readSerializable();
        this.f14547i = parcel.createStringArrayList();
    }
}
