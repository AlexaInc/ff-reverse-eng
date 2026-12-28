package E0;

import E0.d;
import G0.g;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {
    private static final Map a(g gVar, String str) {
        Cursor U02 = gVar.U0("PRAGMA table_info(`" + str + "`)");
        try {
            if (U02.getColumnCount() <= 0) {
                Map i5 = F.i();
                C7.b.a(U02, (Throwable) null);
                return i5;
            }
            int columnIndex = U02.getColumnIndex("name");
            int columnIndex2 = U02.getColumnIndex("type");
            int columnIndex3 = U02.getColumnIndex("notnull");
            int columnIndex4 = U02.getColumnIndex("pk");
            int columnIndex5 = U02.getColumnIndex("dflt_value");
            Map c5 = F.c();
            while (U02.moveToNext()) {
                String string = U02.getString(columnIndex);
                String string2 = U02.getString(columnIndex2);
                boolean z5 = U02.getInt(columnIndex3) != 0;
                int i6 = U02.getInt(columnIndex4);
                String string3 = U02.getString(columnIndex5);
                Intrinsics.checkNotNullExpressionValue(string, "name");
                Intrinsics.checkNotNullExpressionValue(string2, "type");
                c5.put(string, new d.a(string, string2, z5, i6, string3, 2));
            }
            Map b5 = F.b(c5);
            C7.b.a(U02, (Throwable) null);
            return b5;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C7.b.a(U02, th);
                throw th2;
            }
        }
    }

    private static final List b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        List c5 = CollectionsKt.c();
        while (cursor.moveToNext()) {
            int i5 = cursor.getInt(columnIndex);
            int i6 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            c5.add(new d.C0014d(i5, i6, string, string2));
        }
        return CollectionsKt.h0(CollectionsKt.a(c5));
    }

    private static final Set c(g gVar, String str) {
        Cursor U02 = gVar.U0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = U02.getColumnIndex("id");
            int columnIndex2 = U02.getColumnIndex("seq");
            int columnIndex3 = U02.getColumnIndex("table");
            int columnIndex4 = U02.getColumnIndex("on_delete");
            int columnIndex5 = U02.getColumnIndex("on_update");
            List b5 = b(U02);
            U02.moveToPosition(-1);
            Set b6 = L.b();
            while (U02.moveToNext()) {
                if (U02.getInt(columnIndex2) == 0) {
                    int i5 = U02.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : b5) {
                        if (((d.C0014d) obj).c() == i5) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        d.C0014d c0014d = (d.C0014d) obj2;
                        arrayList.add(c0014d.b());
                        arrayList2.add(c0014d.d());
                    }
                    String string = U02.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(tableColumnIndex)");
                    String string2 = U02.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = U02.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onUpdateColumnIndex)");
                    b6.add(new d.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set a5 = L.a(b6);
            C7.b.a(U02, (Throwable) null);
            return a5;
        } finally {
        }
    }

    private static final d.e d(g gVar, String str, boolean z5) {
        Cursor U02 = gVar.U0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = U02.getColumnIndex("seqno");
            int columnIndex2 = U02.getColumnIndex("cid");
            int columnIndex3 = U02.getColumnIndex("name");
            int columnIndex4 = U02.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (U02.moveToNext()) {
                    if (U02.getInt(columnIndex2) >= 0) {
                        int i5 = U02.getInt(columnIndex);
                        String string = U02.getString(columnIndex3);
                        String str2 = U02.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i5);
                        Intrinsics.checkNotNullExpressionValue(string, "columnName");
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i5), str2);
                    }
                }
                Collection values = treeMap.values();
                Intrinsics.checkNotNullExpressionValue(values, "columnsMap.values");
                List m02 = CollectionsKt.m0(values);
                Collection values2 = treeMap2.values();
                Intrinsics.checkNotNullExpressionValue(values2, "ordersMap.values");
                d.e eVar = new d.e(str, z5, m02, CollectionsKt.m0(values2));
                C7.b.a(U02, (Throwable) null);
                return eVar;
            }
            C7.b.a(U02, (Throwable) null);
            return null;
        } finally {
        }
    }

    private static final Set e(g gVar, String str) {
        Cursor U02 = gVar.U0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = U02.getColumnIndex("name");
            int columnIndex2 = U02.getColumnIndex("origin");
            int columnIndex3 = U02.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set b5 = L.b();
                while (U02.moveToNext()) {
                    if (Intrinsics.a("c", U02.getString(columnIndex2))) {
                        String string = U02.getString(columnIndex);
                        boolean z5 = true;
                        if (U02.getInt(columnIndex3) != 1) {
                            z5 = false;
                        }
                        Intrinsics.checkNotNullExpressionValue(string, "name");
                        d.e d5 = d(gVar, string, z5);
                        if (d5 == null) {
                            C7.b.a(U02, (Throwable) null);
                            return null;
                        }
                        b5.add(d5);
                    }
                }
                Set a5 = L.a(b5);
                C7.b.a(U02, (Throwable) null);
                return a5;
            }
            C7.b.a(U02, (Throwable) null);
            return null;
        } finally {
        }
    }

    public static final d f(g gVar, String str) {
        Intrinsics.checkNotNullParameter(gVar, "database");
        Intrinsics.checkNotNullParameter(str, "tableName");
        return new d(str, a(gVar, str), c(gVar, str), e(gVar, str));
    }
}
