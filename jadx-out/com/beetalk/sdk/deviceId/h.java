package com.beetalk.sdk.deviceId;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class h implements java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.UUID f13303a;

    /* renamed from: b, reason: collision with root package name */
    private final android.media.MediaDrm f13304b;

    @kotlin.Metadata
    static final class a extends G7.n implements kotlin.jvm.functions.Function1<java.lang.Byte, java.lang.CharSequence> {

        /* renamed from: b, reason: collision with root package name */
        public static final com.beetalk.sdk.deviceId.h.a f13305b = new com.beetalk.sdk.deviceId.h.a();

        a() {
            super(1);
        }

        public final java.lang.CharSequence a(byte b9) {
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format(com.beetalk.sdk.helper.A.d(), "%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b9 & 255)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return a(((java.lang.Number) obj).byteValue());
        }
    }

    public h() {
        android.media.MediaDrm mediaDrm;
        java.util.UUID fromString = java.util.UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed");
        this.f13303a = fromString;
        try {
            mediaDrm = new android.media.MediaDrm(fromString);
        } catch (java.lang.Exception unused) {
            mediaDrm = null;
        }
        this.f13304b = mediaDrm;
    }

    private final java.lang.String a(byte[] bArr) {
        return kotlin.collections.AbstractC2701j.K(bArr, "", null, null, 0, null, com.beetalk.sdk.deviceId.h.a.f13305b, 30, null);
    }

    private final android.media.MediaDrm b() {
        return this.f13304b;
    }

    public final java.lang.String c() {
        byte[] bArr;
        try {
            android.media.MediaDrm b9 = b();
            if (b9 == null || (bArr = b9.getPropertyByteArray("deviceUniqueId")) == null) {
                bArr = new byte[0];
            }
            return bArr.length == 0 ? "" : a(bArr);
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            android.media.MediaDrm b9 = b();
            if (b9 != null) {
                b9.release();
                return;
            }
            return;
        }
        android.media.MediaDrm b10 = b();
        if (b10 != null) {
            b10.release();
        }
    }

    public final java.lang.String d() {
        try {
            android.media.MediaDrm b9 = b();
            java.lang.String propertyString = b9 != null ? b9.getPropertyString("vendor") : null;
            return propertyString == null ? "" : propertyString;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }
}
