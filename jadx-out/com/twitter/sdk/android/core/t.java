package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
class t extends android.content.ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22822a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22823b;

    t(android.content.Context context, java.lang.String str, java.lang.String str2) {
        super(context);
        this.f22823b = str;
        this.f22822a = str2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.io.File getCacheDir() {
        return new java.io.File(super.getCacheDir(), this.f22822a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.io.File getDatabasePath(java.lang.String str) {
        java.io.File file = new java.io.File(super.getDatabasePath(str).getParentFile(), this.f22822a);
        file.mkdirs();
        return new java.io.File(file, str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.io.File getExternalCacheDir() {
        return new java.io.File(super.getExternalCacheDir(), this.f22822a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.io.File getExternalFilesDir(java.lang.String str) {
        return new java.io.File(super.getExternalFilesDir(str), this.f22822a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.io.File getFilesDir() {
        return new java.io.File(super.getFilesDir(), this.f22822a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.SharedPreferences getSharedPreferences(java.lang.String str, int i9) {
        return super.getSharedPreferences(this.f22823b + ":" + str, i9);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.database.sqlite.SQLiteDatabase openOrCreateDatabase(java.lang.String str, int i9, android.database.sqlite.SQLiteDatabase.CursorFactory cursorFactory) {
        return android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), cursorFactory);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.database.sqlite.SQLiteDatabase openOrCreateDatabase(java.lang.String str, int i9, android.database.sqlite.SQLiteDatabase.CursorFactory cursorFactory, android.database.DatabaseErrorHandler databaseErrorHandler) {
        return android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str).getPath(), cursorFactory, databaseErrorHandler);
    }
}
