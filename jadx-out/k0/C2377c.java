package k0;

/* renamed from: k0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C2377c extends k0.AbstractC2375a {

    /* renamed from: b, reason: collision with root package name */
    private android.content.Context f26147b;

    /* renamed from: c, reason: collision with root package name */
    private android.net.Uri f26148c;

    C2377c(k0.AbstractC2375a abstractC2375a, android.content.Context context, android.net.Uri uri) {
        super(abstractC2375a);
        this.f26147b = context;
        this.f26148c = uri;
    }

    private static void g(java.lang.AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                S.g.a(autoCloseable);
            } catch (java.lang.RuntimeException e9) {
                throw e9;
            } catch (java.lang.Exception unused) {
            }
        }
    }

    private static android.net.Uri h(android.content.Context context, android.net.Uri uri, java.lang.String str, java.lang.String str2) {
        try {
            return android.provider.DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @Override // k0.AbstractC2375a
    public k0.AbstractC2375a a(java.lang.String str, java.lang.String str2) {
        android.net.Uri h9 = h(this.f26147b, this.f26148c, str, str2);
        if (h9 != null) {
            return new k0.C2377c(this, this.f26147b, h9);
        }
        return null;
    }

    @Override // k0.AbstractC2375a
    public java.lang.String c() {
        return k0.AbstractC2376b.b(this.f26147b, this.f26148c);
    }

    @Override // k0.AbstractC2375a
    public android.net.Uri d() {
        return this.f26148c;
    }

    @Override // k0.AbstractC2375a
    public boolean e() {
        return k0.AbstractC2376b.d(this.f26147b, this.f26148c);
    }

    @Override // k0.AbstractC2375a
    public k0.AbstractC2375a[] f() {
        android.content.ContentResolver contentResolver = this.f26147b.getContentResolver();
        android.net.Uri uri = this.f26148c;
        android.net.Uri buildChildDocumentsUriUsingTree = android.provider.DocumentsContract.buildChildDocumentsUriUsingTree(uri, android.provider.DocumentsContract.getDocumentId(uri));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        android.database.Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new java.lang.String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(android.provider.DocumentsContract.buildDocumentUriUsingTree(this.f26148c, cursor.getString(0)));
                }
            } catch (java.lang.Exception e9) {
                android.util.Log.w("DocumentFile", "Failed query: " + e9);
            }
            android.net.Uri[] uriArr = (android.net.Uri[]) arrayList.toArray(new android.net.Uri[0]);
            k0.AbstractC2375a[] abstractC2375aArr = new k0.AbstractC2375a[uriArr.length];
            for (int i9 = 0; i9 < uriArr.length; i9++) {
                abstractC2375aArr[i9] = new k0.C2377c(this, this.f26147b, uriArr[i9]);
            }
            return abstractC2375aArr;
        } finally {
            g(cursor);
        }
    }
}
