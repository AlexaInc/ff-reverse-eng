package S;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final y.h f3979a = new y.h(2);

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Comparator f3980b = new java.util.Comparator() { // from class: S.d
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return S.f.a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        android.database.Cursor a(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2, android.os.CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements S.f.a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.ContentProviderClient f3981a;

        b(android.content.Context context, android.net.Uri uri) {
            this.f3981a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // S.f.a
        public android.database.Cursor a(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2, android.os.CancellationSignal cancellationSignal) {
            android.content.ContentProviderClient contentProviderClient = this.f3981a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (android.os.RemoteException e9) {
                android.util.Log.w("FontsProvider", "Unable to query the content provider", e9);
                return null;
            }
        }

        @Override // S.f.a
        public void close() {
            android.content.ContentProviderClient contentProviderClient = this.f3981a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements S.f.a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.ContentProviderClient f3982a;

        c(android.content.Context context, android.net.Uri uri) {
            this.f3982a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // S.f.a
        public android.database.Cursor a(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2, android.os.CancellationSignal cancellationSignal) {
            android.content.ContentProviderClient contentProviderClient = this.f3982a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (android.os.RemoteException e9) {
                android.util.Log.w("FontsProvider", "Unable to query the content provider", e9);
                return null;
            }
        }

        @Override // S.f.a
        public void close() {
            android.content.ContentProviderClient contentProviderClient = this.f3982a;
            if (contentProviderClient != null) {
                S.g.a(contentProviderClient);
            }
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        java.lang.String f3983a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.String f3984b;

        /* renamed from: c, reason: collision with root package name */
        java.util.List f3985c;

        d(java.lang.String str, java.lang.String str2, java.util.List list) {
            this.f3983a = str;
            this.f3984b = str2;
            this.f3985c = list;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof S.f.d)) {
                return false;
            }
            S.f.d dVar = (S.f.d) obj;
            return j$.util.Objects.equals(this.f3983a, dVar.f3983a) && j$.util.Objects.equals(this.f3984b, dVar.f3984b) && j$.util.Objects.equals(this.f3985c, dVar.f3985c);
        }

        public int hashCode() {
            return j$.util.Objects.hash(this.f3983a, this.f3984b, this.f3985c);
        }
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b9 = bArr[i9];
            byte b10 = bArr2[i9];
            if (b9 != b10) {
                return b9 - b10;
            }
        }
        return 0;
    }

    private static java.util.List b(android.content.pm.Signature[] signatureArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.content.pm.Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(java.util.List list, java.util.List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!java.util.Arrays.equals((byte[]) list.get(i9), (byte[]) list2.get(i9))) {
                return false;
            }
        }
        return true;
    }

    private static java.util.List d(S.j jVar, android.content.res.Resources resources) {
        return jVar.b() != null ? jVar.b() : L.e.c(resources, jVar.c());
    }

    static S.l.a e(android.content.Context context, java.util.List list, android.os.CancellationSignal cancellationSignal) {
        K0.a.c("FontProvider.getFontFamilyResult");
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < list.size(); i9++) {
                S.j jVar = (S.j) list.get(i9);
                android.content.pm.ProviderInfo f9 = f(context.getPackageManager(), jVar, context.getResources());
                if (f9 == null) {
                    return S.l.a.b(1, null);
                }
                arrayList.add(g(context, jVar, f9.authority, cancellationSignal));
            }
            return S.l.a.a(0, arrayList);
        } finally {
            K0.a.f();
        }
    }

    static android.content.pm.ProviderInfo f(android.content.pm.PackageManager packageManager, S.j jVar, android.content.res.Resources resources) {
        K0.a.c("FontProvider.getProvider");
        try {
            java.util.List d9 = d(jVar, resources);
            S.f.d dVar = new S.f.d(jVar.e(), jVar.f(), d9);
            android.content.pm.ProviderInfo providerInfo = (android.content.pm.ProviderInfo) f3979a.c(dVar);
            if (providerInfo != null) {
                return providerInfo;
            }
            java.lang.String e9 = jVar.e();
            android.content.pm.ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(e9, 0);
            if (resolveContentProvider == null) {
                throw new android.content.pm.PackageManager.NameNotFoundException("No package found for authority: " + e9);
            }
            if (!resolveContentProvider.packageName.equals(jVar.f())) {
                throw new android.content.pm.PackageManager.NameNotFoundException("Found content provider " + e9 + ", but package was not " + jVar.f());
            }
            java.util.List b9 = b(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            java.util.Collections.sort(b9, f3980b);
            for (int i9 = 0; i9 < d9.size(); i9++) {
                java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) d9.get(i9));
                java.util.Collections.sort(arrayList, f3980b);
                if (c(b9, arrayList)) {
                    f3979a.d(dVar, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            K0.a.f();
            return null;
        } finally {
            K0.a.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2, types: [S.f$a] */
    static S.l.b[] g(android.content.Context context, S.j jVar, java.lang.String str, android.os.CancellationSignal cancellationSignal) {
        ?? r16;
        S.f.a aVar;
        S.f.a aVar2;
        android.net.Uri withAppendedId;
        boolean z9;
        K0.a.c("FontProvider.query");
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            android.net.Uri build = new android.net.Uri.Builder().scheme("content").authority(str).build();
            android.net.Uri build2 = new android.net.Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            S.f.a a9 = S.e.a(context, build);
            android.database.Cursor cursor = null;
            try {
                java.lang.String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                K0.a.c("ContentQueryWrapper.query");
                try {
                    try {
                        cursor = a9.a(build, strArr, "query = ?", new java.lang.String[]{jVar.g()}, null, cancellationSignal);
                        if (cursor == null || cursor.getCount() <= 0) {
                            aVar = a9;
                        } else {
                            int columnIndex = cursor.getColumnIndex("result_code");
                            java.util.ArrayList arrayList2 = new java.util.ArrayList();
                            int columnIndex2 = cursor.getColumnIndex("_id");
                            int columnIndex3 = cursor.getColumnIndex("file_id");
                            int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursor.getColumnIndex("font_weight");
                            int columnIndex6 = cursor.getColumnIndex("font_italic");
                            while (cursor.moveToNext()) {
                                int i9 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                                int i10 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                                if (columnIndex3 == -1) {
                                    aVar2 = a9;
                                    withAppendedId = android.content.ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                                } else {
                                    aVar2 = a9;
                                    withAppendedId = android.content.ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                                }
                                int i11 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME;
                                if (columnIndex6 != -1) {
                                    z9 = true;
                                    if (cursor.getInt(columnIndex6) == 1) {
                                        arrayList2.add(S.l.b.a(withAppendedId, i10, i11, z9, i9));
                                        a9 = aVar2;
                                    }
                                }
                                z9 = false;
                                arrayList2.add(S.l.b.a(withAppendedId, i10, i11, z9, i9));
                                a9 = aVar2;
                            }
                            aVar = a9;
                            arrayList = arrayList2;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        aVar.close();
                        return (S.l.b[]) arrayList.toArray(new S.l.b[0]);
                    } finally {
                    }
                } catch (java.lang.Throwable th) {
                    th = th;
                    r16 = context;
                    if (cursor != null) {
                        cursor.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                r16 = a9;
            }
        } finally {
            K0.a.f();
        }
    }
}
