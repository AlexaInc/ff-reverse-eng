package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class FacebookContentProvider extends android.content.ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.FacebookContentProvider.a f14103a = new com.facebook.FacebookContentProvider.a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f14104b = com.facebook.FacebookContentProvider.class.getName();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.lang.String a(java.lang.String str, java.util.UUID callId, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format("%s%s/%s/%s", java.util.Arrays.copyOf(new java.lang.Object[]{"content://com.facebook.app.FacebookContentProvider", str, callId.toString(), str2}, 4));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            return format;
        }

        private a() {
        }
    }

    private final android.util.Pair a(android.net.Uri uri) {
        try {
            java.lang.String path = uri.getPath();
            if (path == null) {
                throw new java.lang.IllegalStateException("Required value was null.");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(path, "checkNotNull(...)");
            java.lang.String substring = path.substring(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
            java.lang.String[] strArr = (java.lang.String[]) kotlin.text.StringsKt.split$default(substring, new java.lang.String[]{"/"}, false, 0, 6, null).toArray(new java.lang.String[0]);
            java.lang.String str = strArr[0];
            java.lang.String str2 = strArr[1];
            if ("..".contentEquals(str) || "..".contentEquals(str2)) {
                throw new java.lang.Exception();
            }
            return new android.util.Pair(java.util.UUID.fromString(str), str2);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(android.net.Uri uri, java.lang.String str, java.lang.String[] strArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public java.lang.String getType(android.net.Uri uri) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public android.os.ParcelFileDescriptor openFile(android.net.Uri uri, java.lang.String mode) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        android.util.Pair a9 = a(uri);
        if (a9 == null) {
            throw new java.io.FileNotFoundException();
        }
        try {
            java.io.File j9 = n2.C2982I.j((java.util.UUID) a9.first, (java.lang.String) a9.second);
            if (j9 != null) {
                return android.os.ParcelFileDescriptor.open(j9, 268435456);
            }
            throw new java.io.FileNotFoundException();
        } catch (java.io.FileNotFoundException e9) {
            android.util.Log.e(f14104b, "Got unexpected exception:" + e9);
            throw e9;
        }
    }

    @Override // android.content.ContentProvider
    public android.database.Cursor query(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(android.net.Uri uri, android.content.ContentValues contentValues, java.lang.String str, java.lang.String[] strArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
