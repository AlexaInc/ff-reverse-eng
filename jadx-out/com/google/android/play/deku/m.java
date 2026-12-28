package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class m extends android.database.sqlite.SQLiteOpenHelper {
    public m(android.content.Context context) {
        super(context, "sidekick_experiment_info.db", (android.database.sqlite.SQLiteDatabase.CursorFactory) null, 1);
    }

    private final void d(java.lang.String str, int i9) {
        try {
            android.database.sqlite.SQLiteDatabase writableDatabase = getWritableDatabase();
            android.content.ContentValues contentValues = new android.content.ContentValues();
            contentValues.put(str, java.lang.Integer.valueOf(i9));
            writableDatabase.beginTransaction();
            try {
                if (writableDatabase.update("experiment_info", contentValues, "_id = ?", new java.lang.String[]{"1"}) == 0) {
                    writableDatabase.insert("experiment_info", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + 40 + java.lang.String.valueOf(i9).length());
                sb.append("Updated table successfully, column: ");
                sb.append(str);
                sb.append(" to ");
                sb.append(i9);
                android.util.Log.i("SidekickExperimentInfoM", sb.toString());
            } catch (java.lang.Throwable th) {
                try {
                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder(str.length() + 35);
                    sb2.append("Failed during transaction, column: ");
                    sb2.append(str);
                    android.util.Log.e("SidekickExperimentInfoM", sb2.toString(), th);
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (java.lang.Throwable th2) {
            android.util.Log.e("SidekickExperimentInfoM", "Failed to update column: ".concat(str), th2);
        }
    }

    private final int e(java.lang.String str) {
        android.database.Cursor cursor;
        try {
            try {
                cursor = getReadableDatabase().query("experiment_info", new java.lang.String[]{str}, "_id = ?", new java.lang.String[]{"1"}, null, null, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            int i9 = cursor.getInt(0);
                            cursor.close();
                            return i9;
                        }
                    } catch (java.lang.Throwable th) {
                        th = th;
                        try {
                            java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + 35);
                            sb.append("Failed to get column during query: ");
                            sb.append(str);
                            android.util.Log.e("SidekickExperimentInfoM", sb.toString(), th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return 0;
                        } catch (java.lang.Throwable th2) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th2;
                        }
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
                return 0;
            } catch (java.lang.Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (java.lang.Throwable th4) {
            android.util.Log.e("SidekickExperimentInfoM", "Failed to get column: ".concat(str), th4);
            return 0;
        }
    }

    public final void a(int i9) {
        if (i9 == 1 || i9 == 2 || i9 == 0) {
            d("treatment_info", i9);
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i9).length() + 26);
        sb.append("Unknown experiment state: ");
        sb.append(i9);
        android.util.Log.e("SidekickExperimentInfoM", sb.toString());
    }

    public final void b(boolean z9) {
        d("sidekick_rendered", z9 ? 1 : 0);
    }

    public final android.database.Cursor c(java.lang.String[] strArr) {
        char c9;
        try {
            int e9 = e("treatment_info");
            int i9 = e("sidekick_rendered") == 1 ? 1 : 0;
            java.lang.String[] strArr2 = strArr == null ? new java.lang.String[]{"in_treatment", "in_control", "sidekick_rendered"} : strArr;
            java.lang.String arrays = java.util.Arrays.toString(strArr2);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(arrays).length() + 16);
            sb.append("Sidekick query: ");
            sb.append(arrays);
            android.util.Log.i("SidekickExperimentInfoM", sb.toString());
            android.database.MatrixCursor matrixCursor = new android.database.MatrixCursor(strArr2);
            android.database.MatrixCursor.RowBuilder newRow = matrixCursor.newRow();
            for (java.lang.String str : strArr2) {
                int hashCode = str.hashCode();
                if (hashCode == -1395776445) {
                    if (str.equals("in_control")) {
                        c9 = 1;
                    }
                    c9 = 65535;
                } else if (hashCode != -979626530) {
                    if (hashCode == 1728261783 && str.equals("sidekick_rendered")) {
                        c9 = 2;
                    }
                    c9 = 65535;
                } else {
                    if (str.equals("in_treatment")) {
                        c9 = 0;
                    }
                    c9 = 65535;
                }
                if (c9 == 0) {
                    newRow.add(java.lang.Integer.valueOf(e9 == 1 ? 1 : 0));
                } else if (c9 == 1) {
                    newRow.add(java.lang.Integer.valueOf(e9 == 2 ? 1 : 0));
                } else if (c9 != 2) {
                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder(str.length() + 16);
                    sb2.append("Unknown column: ");
                    sb2.append(str);
                    android.util.Log.w("SidekickExperimentInfoM", sb2.toString());
                } else {
                    newRow.add(java.lang.Integer.valueOf(i9));
                }
            }
            return matrixCursor;
        } catch (java.lang.Throwable th) {
            android.util.Log.e("SidekickExperimentInfoM", "query failed.", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE experiment_info (_id INTEGER PRIMARY KEY, treatment_info INTEGER NOT NULL DEFAULT 0, sidekick_rendered INTEGER NOT NULL DEFAULT 0)");
        } catch (java.lang.Throwable th) {
            android.util.Log.e("SidekickExperimentInfoM", "Failed to create table", th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS experiment_info");
            onCreate(sQLiteDatabase);
        } catch (java.lang.Throwable th) {
            android.util.Log.e("SidekickExperimentInfoM", "Failed to upgrade table", th);
        }
    }
}
