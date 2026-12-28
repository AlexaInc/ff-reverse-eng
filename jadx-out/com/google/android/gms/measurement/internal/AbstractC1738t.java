package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1738t {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r0 == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[Catch: SQLiteException -> 0x00a4, TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[Catch: SQLiteException -> 0x00a4, LOOP:1: B:28:0x00a9->B:34:0x00bb, LOOP_START, PHI: r0
      0x00a9: PHI (r0v11 int) = (r0v10 int), (r0v12 int) binds: [B:27:0x00a7, B:34:0x00bb] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: SQLiteException -> 0x00a4, TryCatch #3 {SQLiteException -> 0x00a4, blocks: (B:14:0x0046, B:17:0x006c, B:19:0x007a, B:21:0x0082, B:23:0x0085, B:24:0x00a3, B:28:0x00a9, B:30:0x00ac, B:32:0x00b4, B:34:0x00bb, B:37:0x00be, B:39:0x00c4, B:44:0x00d5, B:45:0x00d9, B:16:0x0065), top: B:13:0x0046, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void a(com.google.android.gms.measurement.internal.C1741t2 r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AbstractC1738t.a(com.google.android.gms.measurement.internal.t2, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    static void b(com.google.android.gms.measurement.internal.C1741t2 c1741t2, android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        if (c1741t2 == null) {
            throw new java.lang.IllegalArgumentException("Monitor must not be null");
        }
        com.google.android.gms.internal.measurement.AbstractC1266a0.a();
        java.lang.String path = sQLiteDatabase.getPath();
        int i9 = com.google.android.gms.internal.measurement.AbstractC1320g0.f17712b;
        java.io.File file = new java.io.File(path);
        if (!file.setReadable(false, false)) {
            c1741t2.w().a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            c1741t2.w().a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            c1741t2.w().a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        c1741t2.w().a("Failed to turn on database write permission for owner");
    }
}
