package com.beetalk.sdk.vk;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VkShareDialogParam implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f13963a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13964b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f13965c;

    /* renamed from: d, reason: collision with root package name */
    private final android.net.Uri f13966d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.beetalk.sdk.vk.VkShareDialogParam.a f13962e = new com.beetalk.sdk.vk.VkShareDialogParam.a(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.vk.VkShareDialogParam> CREATOR = new com.beetalk.sdk.vk.VkShareDialogParam.b();

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.beetalk.sdk.vk.VkShareDialogParam c(com.beetalk.sdk.vk.e item, g2.o oVar, g2.o it) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
            java.lang.String message = item.f13983a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(message, "message");
            return new com.beetalk.sdk.vk.VkShareDialogParam(message, item.f13984b, oVar != null ? (android.net.Uri) oVar.r() : null, null);
        }

        public final g2.o b(final com.beetalk.sdk.vk.e item) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "item");
            com.garena.android.share.model.ShareImageContent shareImageContent = item.f13985c;
            final g2.o d9 = shareImageContent != null ? H2.b.d(shareImageContent, "vk_share_image") : null;
            return g2.o.f24091j.t(kotlin.collections.CollectionsKt.o(d9)).v(new g2.f() { // from class: com.beetalk.sdk.vk.j
                @Override // g2.f
                public final java.lang.Object a(g2.o oVar) {
                    com.beetalk.sdk.vk.VkShareDialogParam c9;
                    c9 = com.beetalk.sdk.vk.VkShareDialogParam.a.c(com.beetalk.sdk.vk.e.this, d9, oVar);
                    return c9;
                }
            });
        }

        private a() {
        }
    }

    @kotlin.Metadata
    public static final class b implements android.os.Parcelable.Creator<com.beetalk.sdk.vk.VkShareDialogParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.vk.VkShareDialogParam createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.beetalk.sdk.vk.VkShareDialogParam(parcel.readString(), parcel.readString(), (android.net.Uri) parcel.readParcelable(com.beetalk.sdk.vk.VkShareDialogParam.class.getClassLoader()), (android.net.Uri) parcel.readParcelable(com.beetalk.sdk.vk.VkShareDialogParam.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.vk.VkShareDialogParam[] newArray(int i9) {
            return new com.beetalk.sdk.vk.VkShareDialogParam[i9];
        }
    }

    public VkShareDialogParam(@org.jetbrains.annotations.NotNull java.lang.String text, java.lang.String str, android.net.Uri uri, android.net.Uri uri2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        this.f13963a = text;
        this.f13964b = str;
        this.f13965c = uri;
        this.f13966d = uri2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer p(com.beetalk.sdk.vk.VkShareDialogParam this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        android.net.Uri uri = this$0.f13965c;
        return (java.lang.Integer) H6.i.j(com.vk.id.vksdksupport.WithVKIDTokenKt.withVKIDToken$default(new com.beetalk.sdk.plugin.impl.vk.share.api.b(this$0.f13963a, uri != null ? new com.beetalk.sdk.plugin.impl.vk.share.api.VKPhotoAttachments(new android.net.Uri[]{uri}) : null, this$0.f13964b, 0, false, false, 56, null), null, 1, null));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.beetalk.sdk.vk.VkShareDialogParam)) {
            return false;
        }
        com.beetalk.sdk.vk.VkShareDialogParam vkShareDialogParam = (com.beetalk.sdk.vk.VkShareDialogParam) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f13963a, vkShareDialogParam.f13963a) && kotlin.jvm.internal.Intrinsics.a(this.f13964b, vkShareDialogParam.f13964b) && kotlin.jvm.internal.Intrinsics.a(this.f13965c, vkShareDialogParam.f13965c) && kotlin.jvm.internal.Intrinsics.a(this.f13966d, vkShareDialogParam.f13966d);
    }

    public int hashCode() {
        int hashCode = this.f13963a.hashCode() * 31;
        java.lang.String str = this.f13964b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        android.net.Uri uri = this.f13965c;
        int hashCode3 = (hashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        android.net.Uri uri2 = this.f13966d;
        return hashCode3 + (uri2 != null ? uri2.hashCode() : 0);
    }

    public final android.net.Uri l() {
        return this.f13965c;
    }

    public final java.lang.String m() {
        return this.f13964b;
    }

    public final java.lang.String n() {
        return this.f13963a;
    }

    public final g2.o o() {
        return g2.o.f24091j.j(new java.util.concurrent.Callable() { // from class: com.beetalk.sdk.vk.i
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                java.lang.Integer p9;
                p9 = com.beetalk.sdk.vk.VkShareDialogParam.p(com.beetalk.sdk.vk.VkShareDialogParam.this);
                return p9;
            }
        });
    }

    public java.lang.String toString() {
        return "VkShareDialogParam(text=" + this.f13963a + ", link=" + this.f13964b + ", imageUri=" + this.f13965c + ", videoUri=" + this.f13966d + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f13963a);
        out.writeString(this.f13964b);
        out.writeParcelable(this.f13965c, i9);
        out.writeParcelable(this.f13966d, i9);
    }
}
