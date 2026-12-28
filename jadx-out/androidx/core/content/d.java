package androidx.core.content;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends android.content.ContentProvider {
    private static final java.lang.String ATTR_NAME = "name";
    private static final java.lang.String ATTR_PATH = "path";
    private static final java.lang.String DISPLAYNAME_FIELD = "displayName";
    private static final java.lang.String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    private static final java.lang.String TAG_CACHE_PATH = "cache-path";
    private static final java.lang.String TAG_EXTERNAL = "external-path";
    private static final java.lang.String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final java.lang.String TAG_EXTERNAL_FILES = "external-files-path";
    private static final java.lang.String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final java.lang.String TAG_FILES_PATH = "files-path";
    private static final java.lang.String TAG_ROOT_PATH = "root-path";
    private java.lang.String mAuthority;
    private androidx.core.content.d.b mLocalPathStrategy;
    private final java.lang.Object mLock;
    private final int mResourceId;
    private static final java.lang.String[] COLUMNS = {"_display_name", "_size"};
    private static final java.io.File DEVICE_ROOT = new java.io.File("/");
    private static final java.util.HashMap<java.lang.String, androidx.core.content.d.b> sCache = new java.util.HashMap<>();

    static class a {
        static java.io.File[] a(android.content.Context context) {
            return context.getExternalMediaDirs();
        }
    }

    interface b {
        java.io.File a(android.net.Uri uri);

        android.net.Uri b(java.io.File file);
    }

    static class c implements androidx.core.content.d.b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f9215a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.HashMap f9216b = new java.util.HashMap();

        c(java.lang.String str) {
            this.f9215a = str;
        }

        private boolean d(java.lang.String str, java.lang.String str2) {
            return androidx.core.content.d.h(str).startsWith(androidx.core.content.d.h(str2) + '/');
        }

        @Override // androidx.core.content.d.b
        public java.io.File a(android.net.Uri uri) {
            java.lang.String encodedPath = uri.getEncodedPath();
            int indexOf = encodedPath.indexOf(47, 1);
            if (indexOf == -1) {
                throw new java.lang.IllegalArgumentException("Unable to find path from root: " + uri);
            }
            java.lang.String decode = android.net.Uri.decode(encodedPath.substring(1, indexOf));
            java.lang.String decode2 = android.net.Uri.decode(encodedPath.substring(indexOf + 1));
            java.io.File file = (java.io.File) this.f9216b.get(decode);
            if (file == null) {
                throw new java.lang.IllegalArgumentException("Unable to find configured root for " + uri);
            }
            java.io.File file2 = new java.io.File(file, decode2);
            try {
                java.io.File canonicalFile = file2.getCanonicalFile();
                if (d(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new java.lang.SecurityException("Resolved path jumped beyond configured root");
            } catch (java.io.IOException unused) {
                throw new java.lang.IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // androidx.core.content.d.b
        public android.net.Uri b(java.io.File file) {
            try {
                java.lang.String canonicalPath = file.getCanonicalPath();
                java.util.Map.Entry entry = null;
                for (java.util.Map.Entry entry2 : this.f9216b.entrySet()) {
                    java.lang.String path = ((java.io.File) entry2.getValue()).getPath();
                    if (d(canonicalPath, path) && (entry == null || path.length() > ((java.io.File) entry.getValue()).getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new java.lang.IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                java.lang.String path2 = ((java.io.File) entry.getValue()).getPath();
                return new android.net.Uri.Builder().scheme("content").authority(this.f9215a).encodedPath(android.net.Uri.encode((java.lang.String) entry.getKey()) + '/' + android.net.Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (java.io.IOException unused) {
                throw new java.lang.IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        void c(java.lang.String str, java.io.File file) {
            if (android.text.TextUtils.isEmpty(str)) {
                throw new java.lang.IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f9216b.put(str, file.getCanonicalFile());
            } catch (java.io.IOException e9) {
                throw new java.lang.IllegalArgumentException("Failed to resolve canonical path for " + file, e9);
            }
        }
    }

    public d() {
        this(0);
    }

    private static java.io.File a(java.io.File file, java.lang.String... strArr) {
        for (java.lang.String str : strArr) {
            if (str != null) {
                file = new java.io.File(file, str);
            }
        }
        return file;
    }

    private static java.lang.Object[] b(java.lang.Object[] objArr, int i9) {
        java.lang.Object[] objArr2 = new java.lang.Object[i9];
        java.lang.System.arraycopy(objArr, 0, objArr2, 0, i9);
        return objArr2;
    }

    private static java.lang.String[] c(java.lang.String[] strArr, int i9) {
        java.lang.String[] strArr2 = new java.lang.String[i9];
        java.lang.System.arraycopy(strArr, 0, strArr2, 0, i9);
        return strArr2;
    }

    private androidx.core.content.d.b d() {
        androidx.core.content.d.b bVar;
        synchronized (this.mLock) {
            try {
                V.b.d(this.mAuthority, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.mLocalPathStrategy == null) {
                    this.mLocalPathStrategy = e(getContext(), this.mAuthority, this.mResourceId);
                }
                bVar = this.mLocalPathStrategy;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private static androidx.core.content.d.b e(android.content.Context context, java.lang.String str, int i9) {
        androidx.core.content.d.b bVar;
        java.util.HashMap<java.lang.String, androidx.core.content.d.b> hashMap = sCache;
        synchronized (hashMap) {
            try {
                bVar = hashMap.get(str);
                if (bVar == null) {
                    try {
                        try {
                            bVar = g(context, str, i9);
                            hashMap.put(str, bVar);
                        } catch (java.io.IOException e9) {
                            throw new java.lang.IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e9);
                        }
                    } catch (org.xmlpull.v1.XmlPullParserException e10) {
                        throw new java.lang.IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private static int f(java.lang.String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new java.lang.IllegalArgumentException("Invalid mode: " + str);
    }

    private static androidx.core.content.d.b g(android.content.Context context, java.lang.String str, int i9) {
        androidx.core.content.d.c cVar = new androidx.core.content.d.c(str);
        android.content.res.XmlResourceParser fileProviderPathsMetaData = getFileProviderPathsMetaData(context, str, context.getPackageManager().resolveContentProvider(str, 128), i9);
        while (true) {
            int next = fileProviderPathsMetaData.next();
            if (next == 1) {
                return cVar;
            }
            if (next == 2) {
                java.lang.String name = fileProviderPathsMetaData.getName();
                java.io.File file = null;
                java.lang.String attributeValue = fileProviderPathsMetaData.getAttributeValue(null, ATTR_NAME);
                java.lang.String attributeValue2 = fileProviderPathsMetaData.getAttributeValue(null, ATTR_PATH);
                if (TAG_ROOT_PATH.equals(name)) {
                    file = DEVICE_ROOT;
                } else if (TAG_FILES_PATH.equals(name)) {
                    file = context.getFilesDir();
                } else if (TAG_CACHE_PATH.equals(name)) {
                    file = context.getCacheDir();
                } else if (TAG_EXTERNAL.equals(name)) {
                    file = android.os.Environment.getExternalStorageDirectory();
                } else if (TAG_EXTERNAL_FILES.equals(name)) {
                    java.io.File[] h9 = androidx.core.content.b.h(context, null);
                    if (h9.length > 0) {
                        file = h9[0];
                    }
                } else if (TAG_EXTERNAL_CACHE.equals(name)) {
                    java.io.File[] g9 = androidx.core.content.b.g(context);
                    if (g9.length > 0) {
                        file = g9[0];
                    }
                } else if (TAG_EXTERNAL_MEDIA.equals(name)) {
                    java.io.File[] a9 = androidx.core.content.d.a.a(context);
                    if (a9.length > 0) {
                        file = a9[0];
                    }
                }
                if (file != null) {
                    cVar.c(attributeValue, a(file, attributeValue2));
                }
            }
        }
    }

    static android.content.res.XmlResourceParser getFileProviderPathsMetaData(android.content.Context context, java.lang.String str, android.content.pm.ProviderInfo providerInfo, int i9) {
        if (providerInfo == null) {
            throw new java.lang.IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i9 != 0) {
            android.os.Bundle bundle = new android.os.Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt(META_DATA_FILE_PROVIDER_PATHS, i9);
        }
        android.content.res.XmlResourceParser loadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), META_DATA_FILE_PROVIDER_PATHS);
        if (loadXmlMetaData != null) {
            return loadXmlMetaData;
        }
        throw new java.lang.IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    public static android.net.Uri getUriForFile(android.content.Context context, java.lang.String str, java.io.File file) {
        return e(context, str, 0).b(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String h(java.lang.String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(android.content.Context context, android.content.pm.ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new java.lang.SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new java.lang.SecurityException("Provider must grant uri permissions");
        }
        java.lang.String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new java.lang.SecurityException("Provider must have a non-empty authority");
        }
        java.lang.String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.mLock) {
            this.mAuthority = str2;
        }
        java.util.HashMap<java.lang.String, androidx.core.content.d.b> hashMap = sCache;
        synchronized (hashMap) {
            hashMap.remove(str2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(android.net.Uri uri, java.lang.String str, java.lang.String[] strArr) {
        return d().a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public java.lang.String getType(android.net.Uri uri) {
        java.io.File a9 = d().a(uri);
        int lastIndexOf = a9.getName().lastIndexOf(46);
        if (lastIndexOf < 0) {
            return "application/octet-stream";
        }
        java.lang.String mimeTypeFromExtension = android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(a9.getName().substring(lastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public java.lang.String getTypeAnonymous(android.net.Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        throw new java.lang.UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.os.ParcelFileDescriptor openFile(android.net.Uri uri, java.lang.String str) throws java.io.FileNotFoundException {
        return android.os.ParcelFileDescriptor.open(d().a(uri), f(str));
    }

    @Override // android.content.ContentProvider
    public android.database.Cursor query(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2) {
        int i9;
        java.io.File a9 = d().a(uri);
        java.lang.String queryParameter = uri.getQueryParameter(DISPLAYNAME_FIELD);
        if (strArr == null) {
            strArr = COLUMNS;
        }
        java.lang.String[] strArr3 = new java.lang.String[strArr.length];
        java.lang.Object[] objArr = new java.lang.Object[strArr.length];
        int i10 = 0;
        for (java.lang.String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i10] = "_display_name";
                i9 = i10 + 1;
                objArr[i10] = queryParameter == null ? a9.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i10] = "_size";
                i9 = i10 + 1;
                objArr[i10] = java.lang.Long.valueOf(a9.length());
            }
            i10 = i9;
        }
        java.lang.String[] c9 = c(strArr3, i10);
        java.lang.Object[] b9 = b(objArr, i10);
        android.database.MatrixCursor matrixCursor = new android.database.MatrixCursor(c9, 1);
        matrixCursor.addRow(b9);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(android.net.Uri uri, android.content.ContentValues contentValues, java.lang.String str, java.lang.String[] strArr) {
        throw new java.lang.UnsupportedOperationException("No external updates");
    }

    protected d(int i9) {
        this.mLock = new java.lang.Object();
        this.mResourceId = i9;
    }

    @android.annotation.SuppressLint({"StreamFiles"})
    public static android.net.Uri getUriForFile(android.content.Context context, java.lang.String str, java.io.File file, java.lang.String str2) {
        return getUriForFile(context, str, file).buildUpon().appendQueryParameter(DISPLAYNAME_FIELD, str2).build();
    }
}
