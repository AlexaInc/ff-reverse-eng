package com.google.android.play.deku;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m extends SQLiteOpenHelper {
    public m(Context context) {
        super(context, "sidekick_experiment_info.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private final void d(String str, int i5) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(str, Integer.valueOf(i5));
            writableDatabase.beginTransaction();
            try {
                if (writableDatabase.update("experiment_info", contentValues, "_id = ?", new String[]{"1"}) == 0) {
                    writableDatabase.insert("experiment_info", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                StringBuilder sb = new StringBuilder(str.length() + 40 + String.valueOf(i5).length());
                sb.append("Updated table successfully, column: ");
                sb.append(str);
                sb.append(" to ");
                sb.append(i5);
                Log.i("SidekickExperimentInfoM", sb.toString());
            } catch (Throwable th) {
                try {
                    StringBuilder sb2 = new StringBuilder(str.length() + 35);
                    sb2.append("Failed during transaction, column: ");
                    sb2.append(str);
                    Log.e("SidekickExperimentInfoM", sb2.toString(), th);
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (Throwable th2) {
            Log.e("SidekickExperimentInfoM", "Failed to update column: ".concat(str), th2);
        }
    }

    private final int e(String str) {
        Cursor cursor;
        try {
            try {
                cursor = getReadableDatabase().query("experiment_info", new String[]{str}, "_id = ?", new String[]{"1"}, null, null, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            int i5 = cursor.getInt(0);
                            cursor.close();
                            return i5;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            StringBuilder sb = new StringBuilder(str.length() + 35);
                            sb.append("Failed to get column during query: ");
                            sb.append(str);
                            Log.e("SidekickExperimentInfoM", sb.toString(), th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return 0;
                        } catch (Throwable th2) {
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
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            Log.e("SidekickExperimentInfoM", "Failed to get column: ".concat(str), th4);
            return 0;
        }
    }

    public final void a(int i5) {
        if (i5 == 1 || i5 == 2 || i5 == 0) {
            d("treatment_info", i5);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 26);
        sb.append("Unknown experiment state: ");
        sb.append(i5);
        Log.e("SidekickExperimentInfoM", sb.toString());
    }

    public final void b(boolean z5) {
        d("sidekick_rendered", z5 ? 1 : 0);
    }

    public final Cursor c(String[] strArr) {
        char c5;
        try {
            int e5 = e("treatment_info");
            int i5 = e("sidekick_rendered") == 1 ? 1 : 0;
            String[] strArr2 = strArr == null ? new String[]{"in_treatment", "in_control", "sidekick_rendered"} : strArr;
            String arrays = Arrays.toString(strArr2);
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 16);
            sb.append("Sidekick query: ");
            sb.append(arrays);
            Log.i("SidekickExperimentInfoM", sb.toString());
            MatrixCursor matrixCursor = new MatrixCursor(strArr2);
            MatrixCursor.RowBuilder newRow = matrixCursor.newRow();
            for (String str : strArr2) {
                int hashCode = str.hashCode();
                if (hashCode == -1395776445) {
                    if (str.equals("in_control")) {
                        c5 = 1;
                    }
                    c5 = 65535;
                } else if (hashCode != -979626530) {
                    if (hashCode == 1728261783 && str.equals("sidekick_rendered")) {
                        c5 = 2;
                    }
                    c5 = 65535;
                } else {
                    if (str.equals("in_treatment")) {
                        c5 = 0;
                    }
                    c5 = 65535;
                }
                if (c5 == 0) {
                    newRow.add(Integer.valueOf(e5 == 1 ? 1 : 0));
                } else if (c5 == 1) {
                    newRow.add(Integer.valueOf(e5 == 2 ? 1 : 0));
                } else if (c5 != 2) {
                    StringBuilder sb2 = new StringBuilder(str.length() + 16);
                    sb2.append("Unknown column: ");
                    sb2.append(str);
                    Log.w("SidekickExperimentInfoM", sb2.toString());
                } else {
                    newRow.add(Integer.valueOf(i5));
                }
            }
            return matrixCursor;
        } catch (Throwable th) {
            Log.e("SidekickExperimentInfoM", "query failed.", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE experiment_info (_id INTEGER PRIMARY KEY, treatment_info INTEGER NOT NULL DEFAULT 0, sidekick_rendered INTEGER NOT NULL DEFAULT 0)");
        } catch (Throwable th) {
            Log.e("SidekickExperimentInfoM", "Failed to create table", th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS experiment_info");
            onCreate(sQLiteDatabase);
        } catch (Throwable th) {
            Log.e("SidekickExperimentInfoM", "Failed to upgrade table", th);
        }
    }
}
