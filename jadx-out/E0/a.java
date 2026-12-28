package E0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {
    public static final android.database.Cursor a(android.database.Cursor c9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c9, "c");
        try {
            android.database.MatrixCursor matrixCursor = new android.database.MatrixCursor(c9.getColumnNames(), c9.getCount());
            while (c9.moveToNext()) {
                java.lang.Object[] objArr = new java.lang.Object[c9.getColumnCount()];
                int columnCount = c9.getColumnCount();
                for (int i9 = 0; i9 < columnCount; i9++) {
                    int type = c9.getType(i9);
                    if (type == 0) {
                        objArr[i9] = null;
                    } else if (type == 1) {
                        objArr[i9] = java.lang.Long.valueOf(c9.getLong(i9));
                    } else if (type == 2) {
                        objArr[i9] = java.lang.Double.valueOf(c9.getDouble(i9));
                    } else if (type == 3) {
                        objArr[i9] = c9.getString(i9);
                    } else {
                        if (type != 4) {
                            throw new java.lang.IllegalStateException();
                        }
                        objArr[i9] = c9.getBlob(i9);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            C7.b.a(c9, null);
            return matrixCursor;
        } finally {
        }
    }

    private static final int b(android.database.Cursor cursor, java.lang.String str) {
        if (android.os.Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        java.lang.String[] columnNames = cursor.getColumnNames();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(columnNames, "columnNames");
        return c(columnNames, str);
    }

    public static final int c(java.lang.String[] columnNames, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(columnNames, "columnNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.lang.String str = io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + name;
        java.lang.String str2 = io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + name + '`';
        int length = columnNames.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            java.lang.String str3 = columnNames[i9];
            int i11 = i10 + 1;
            if (str3.length() >= name.length() + 2 && (kotlin.text.StringsKt.x(str3, str, false, 2, null) || (str3.charAt(0) == '`' && kotlin.text.StringsKt.x(str3, str2, false, 2, null)))) {
                return i10;
            }
            i9++;
            i10 = i11;
        }
        return -1;
    }

    public static final int d(android.database.Cursor c9, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c9, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        int columnIndex = c9.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c9.getColumnIndex('`' + name + '`');
        return columnIndex2 >= 0 ? columnIndex2 : b(c9, name);
    }

    public static final int e(android.database.Cursor c9, java.lang.String name) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c9, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        int d9 = d(c9, name);
        if (d9 >= 0) {
            return d9;
        }
        try {
            java.lang.String[] columnNames = c9.getColumnNames();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(columnNames, "c.columnNames");
            str = kotlin.collections.AbstractC2701j.L(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (java.lang.Exception e9) {
            android.util.Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e9);
            str = "unknown";
        }
        throw new java.lang.IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + str);
    }
}
