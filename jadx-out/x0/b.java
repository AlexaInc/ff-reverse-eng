package x0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.File f32123a;

    /* renamed from: b, reason: collision with root package name */
    private final long f32124b;

    /* renamed from: c, reason: collision with root package name */
    private final java.io.File f32125c;

    /* renamed from: d, reason: collision with root package name */
    private final java.io.RandomAccessFile f32126d;

    /* renamed from: e, reason: collision with root package name */
    private final java.nio.channels.FileChannel f32127e;

    /* renamed from: f, reason: collision with root package name */
    private final java.nio.channels.FileLock f32128f;

    class a implements java.io.FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(java.io.File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* renamed from: x0.b$b, reason: collision with other inner class name */
    private static class C0402b extends java.io.File {

        /* renamed from: a, reason: collision with root package name */
        public long f32130a;

        public C0402b(java.io.File file, java.lang.String str) {
            super(file, str);
            this.f32130a = -1L;
        }
    }

    b(java.io.File file, java.io.File file2) {
        android.util.Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f32123a = file;
        this.f32125c = file2;
        this.f32124b = f(file);
        java.io.File file3 = new java.io.File(file2, "MultiDex.lock");
        java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file3, "rw");
        this.f32126d = randomAccessFile;
        try {
            java.nio.channels.FileChannel channel = randomAccessFile.getChannel();
            this.f32127e = channel;
            try {
                android.util.Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f32128f = channel.lock();
                android.util.Log.i("MultiDex", file3.getPath() + " locked");
            } catch (java.io.IOException e9) {
                e = e9;
                b(this.f32127e);
                throw e;
            } catch (java.lang.Error e10) {
                e = e10;
                b(this.f32127e);
                throw e;
            } catch (java.lang.RuntimeException e11) {
                e = e11;
                b(this.f32127e);
                throw e;
            }
        } catch (java.io.IOException e12) {
            e = e12;
            b(this.f32126d);
            throw e;
        } catch (java.lang.Error e13) {
            e = e13;
            b(this.f32126d);
            throw e;
        } catch (java.lang.RuntimeException e14) {
            e = e14;
            b(this.f32126d);
            throw e;
        }
    }

    private void a() {
        java.io.File[] listFiles = this.f32125c.listFiles(new x0.b.a());
        if (listFiles == null) {
            android.util.Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f32125c.getPath() + ").");
            return;
        }
        for (java.io.File file : listFiles) {
            android.util.Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                android.util.Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                android.util.Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(java.io.Closeable closeable) {
        try {
            closeable.close();
        } catch (java.io.IOException e9) {
            android.util.Log.w("MultiDex", "Failed to close resource", e9);
        }
    }

    private static void c(java.util.zip.ZipFile zipFile, java.util.zip.ZipEntry zipEntry, java.io.File file, java.lang.String str) {
        java.io.InputStream inputStream = zipFile.getInputStream(zipEntry);
        java.io.File createTempFile = java.io.File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        android.util.Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            java.util.zip.ZipOutputStream zipOutputStream = new java.util.zip.ZipOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(createTempFile)));
            try {
                java.util.zip.ZipEntry zipEntry2 = new java.util.zip.ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!createTempFile.setReadOnly()) {
                    throw new java.io.IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                android.util.Log.i("MultiDex", "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    b(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new java.io.IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (java.lang.Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            b(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static android.content.SharedPreferences d(android.content.Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long e(java.io.File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    private static long f(java.io.File file) {
        long c9 = x0.c.c(file);
        return c9 == -1 ? c9 - 1 : c9;
    }

    private static boolean g(android.content.Context context, java.io.File file, long j9, java.lang.String str) {
        android.content.SharedPreferences d9 = d(context);
        if (d9.getLong(str + "timestamp", -1L) != e(file)) {
            return true;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append("crc");
        return d9.getLong(sb.toString(), -1L) != j9;
    }

    private java.util.List i(android.content.Context context, java.lang.String str) {
        android.util.Log.i("MultiDex", "loading existing secondary dex files");
        java.lang.String str2 = this.f32123a.getName() + ".classes";
        android.content.SharedPreferences d9 = d(context);
        int i9 = d9.getInt(str + "dex.number", 1);
        java.util.ArrayList arrayList = new java.util.ArrayList(i9 + (-1));
        int i10 = 2;
        while (i10 <= i9) {
            x0.b.C0402b c0402b = new x0.b.C0402b(this.f32125c, str2 + i10 + ".zip");
            if (!c0402b.isFile()) {
                throw new java.io.IOException("Missing extracted secondary dex file '" + c0402b.getPath() + "'");
            }
            c0402b.f32130a = f(c0402b);
            long j9 = d9.getLong(str + "dex.crc." + i10, -1L);
            long j10 = d9.getLong(str + "dex.time." + i10, -1L);
            long lastModified = c0402b.lastModified();
            if (j10 == lastModified) {
                java.lang.String str3 = str2;
                android.content.SharedPreferences sharedPreferences = d9;
                if (j9 == c0402b.f32130a) {
                    arrayList.add(c0402b);
                    i10++;
                    d9 = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new java.io.IOException("Invalid extracted dex: " + c0402b + " (key \"" + str + "\"), expected modification time: " + j10 + ", modification time: " + lastModified + ", expected crc: " + j9 + ", file crc: " + c0402b.f32130a);
        }
        return arrayList;
    }

    private java.util.List j() {
        boolean z9;
        java.lang.String str = this.f32123a.getName() + ".classes";
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(this.f32123a);
        try {
            java.util.zip.ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i9 = 2;
            while (entry != null) {
                x0.b.C0402b c0402b = new x0.b.C0402b(this.f32125c, str + i9 + ".zip");
                arrayList.add(c0402b);
                android.util.Log.i("MultiDex", "Extraction is needed for file " + c0402b);
                int i10 = 0;
                boolean z10 = false;
                while (i10 < 3 && !z10) {
                    int i11 = i10 + 1;
                    c(zipFile, entry, c0402b, str);
                    try {
                        c0402b.f32130a = f(c0402b);
                        z9 = true;
                    } catch (java.io.IOException e9) {
                        android.util.Log.w("MultiDex", "Failed to read crc from " + c0402b.getAbsolutePath(), e9);
                        z9 = false;
                    }
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z9 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c0402b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c0402b.length());
                    sb.append(" - crc: ");
                    sb.append(c0402b.f32130a);
                    android.util.Log.i("MultiDex", sb.toString());
                    if (!z9) {
                        c0402b.delete();
                        if (c0402b.exists()) {
                            android.util.Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0402b.getPath() + "'");
                        }
                    }
                    z10 = z9;
                    i10 = i11;
                }
                if (!z10) {
                    throw new java.io.IOException("Could not create zip file " + c0402b.getAbsolutePath() + " for secondary dex (" + i9 + ")");
                }
                i9++;
                entry = zipFile.getEntry("classes" + i9 + ".dex");
            }
            try {
                zipFile.close();
            } catch (java.io.IOException e10) {
                android.util.Log.w("MultiDex", "Failed to close resource", e10);
            }
            return arrayList;
        } finally {
        }
    }

    private static void k(android.content.Context context, java.lang.String str, long j9, long j10, java.util.List list) {
        android.content.SharedPreferences.Editor edit = d(context).edit();
        edit.putLong(str + "timestamp", j9);
        edit.putLong(str + "crc", j10);
        edit.putInt(str + "dex.number", list.size() + 1);
        java.util.Iterator it = list.iterator();
        int i9 = 2;
        while (it.hasNext()) {
            x0.b.C0402b c0402b = (x0.b.C0402b) it.next();
            edit.putLong(str + "dex.crc." + i9, c0402b.f32130a);
            edit.putLong(str + "dex.time." + i9, c0402b.lastModified());
            i9++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32128f.release();
        this.f32127e.close();
        this.f32126d.close();
    }

    java.util.List h(android.content.Context context, java.lang.String str, boolean z9) {
        java.util.List j9;
        java.util.List list;
        android.util.Log.i("MultiDex", "MultiDexExtractor.load(" + this.f32123a.getPath() + ", " + z9 + ", " + str + ")");
        if (!this.f32128f.isValid()) {
            throw new java.lang.IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z9 && !g(context, this.f32123a, this.f32124b, str)) {
            try {
                list = i(context, str);
            } catch (java.io.IOException e9) {
                android.util.Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e9);
                j9 = j();
                k(context, str, e(this.f32123a), this.f32124b, j9);
            }
            android.util.Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        if (z9) {
            android.util.Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            android.util.Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        j9 = j();
        k(context, str, e(this.f32123a), this.f32124b, j9);
        list = j9;
        android.util.Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
        return list;
    }
}
