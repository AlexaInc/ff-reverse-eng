package x0;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b implements Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final File f23858a;

    /* renamed from: b, reason: collision with root package name */
    private final long f23859b;

    /* renamed from: c, reason: collision with root package name */
    private final File f23860c;

    /* renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f23861d;

    /* renamed from: e, reason: collision with root package name */
    private final FileChannel f23862e;

    /* renamed from: f, reason: collision with root package name */
    private final FileLock f23863f;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* renamed from: x0.b$b, reason: collision with other inner class name */
    private static class C0260b extends File {

        /* renamed from: a, reason: collision with root package name */
        public long f23865a;

        public C0260b(File file, String str) {
            super(file, str);
            this.f23865a = -1L;
        }
    }

    b(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f23858a = file;
        this.f23860c = file2;
        this.f23859b = f(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f23861d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f23862e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f23863f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e5) {
                e = e5;
                b(this.f23862e);
                throw e;
            } catch (Error e6) {
                e = e6;
                b(this.f23862e);
                throw e;
            } catch (RuntimeException e7) {
                e = e7;
                b(this.f23862e);
                throw e;
            }
        } catch (IOException e8) {
            e = e8;
            b(this.f23861d);
            throw e;
        } catch (Error e9) {
            e = e9;
            b(this.f23861d);
            throw e;
        } catch (RuntimeException e10) {
            e = e10;
            b(this.f23861d);
            throw e;
        }
    }

    private void a() {
        File[] listFiles = this.f23860c.listFiles(new a());
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f23860c.getPath() + ").");
            return;
        }
        for (File file : listFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e5) {
            Log.w("MultiDex", "Failed to close resource", e5);
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!createTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    b(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long e(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    private static long f(File file) {
        long c5 = c.c(file);
        return c5 == -1 ? c5 - 1 : c5;
    }

    private static boolean g(Context context, File file, long j5, String str) {
        SharedPreferences d5 = d(context);
        if (d5.getLong(str + "timestamp", -1L) != e(file)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("crc");
        return d5.getLong(sb.toString(), -1L) != j5;
    }

    private List i(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f23858a.getName() + ".classes";
        SharedPreferences d5 = d(context);
        int i5 = d5.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i5 + (-1));
        int i6 = 2;
        while (i6 <= i5) {
            C0260b c0260b = new C0260b(this.f23860c, str2 + i6 + ".zip");
            if (!c0260b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c0260b.getPath() + "'");
            }
            c0260b.f23865a = f(c0260b);
            long j5 = d5.getLong(str + "dex.crc." + i6, -1L);
            long j6 = d5.getLong(str + "dex.time." + i6, -1L);
            long lastModified = c0260b.lastModified();
            if (j6 == lastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = d5;
                if (j5 == c0260b.f23865a) {
                    arrayList.add(c0260b);
                    i6++;
                    d5 = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c0260b + " (key \"" + str + "\"), expected modification time: " + j6 + ", modification time: " + lastModified + ", expected crc: " + j5 + ", file crc: " + c0260b.f23865a);
        }
        return arrayList;
    }

    private List j() {
        boolean z5;
        String str = this.f23858a.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f23858a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i5 = 2;
            while (entry != null) {
                C0260b c0260b = new C0260b(this.f23860c, str + i5 + ".zip");
                arrayList.add(c0260b);
                Log.i("MultiDex", "Extraction is needed for file " + c0260b);
                int i6 = 0;
                boolean z6 = false;
                while (i6 < 3 && !z6) {
                    int i7 = i6 + 1;
                    c(zipFile, entry, c0260b, str);
                    try {
                        c0260b.f23865a = f(c0260b);
                        z5 = true;
                    } catch (IOException e5) {
                        Log.w("MultiDex", "Failed to read crc from " + c0260b.getAbsolutePath(), e5);
                        z5 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z5 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c0260b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c0260b.length());
                    sb.append(" - crc: ");
                    sb.append(c0260b.f23865a);
                    Log.i("MultiDex", sb.toString());
                    if (!z5) {
                        c0260b.delete();
                        if (c0260b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0260b.getPath() + "'");
                        }
                    }
                    z6 = z5;
                    i6 = i7;
                }
                if (!z6) {
                    throw new IOException("Could not create zip file " + c0260b.getAbsolutePath() + " for secondary dex (" + i5 + ")");
                }
                i5++;
                entry = zipFile.getEntry("classes" + i5 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e6) {
                Log.w("MultiDex", "Failed to close resource", e6);
            }
            return arrayList;
        } finally {
        }
    }

    private static void k(Context context, String str, long j5, long j6, List list) {
        SharedPreferences.Editor edit = d(context).edit();
        edit.putLong(str + "timestamp", j5);
        edit.putLong(str + "crc", j6);
        edit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i5 = 2;
        while (it.hasNext()) {
            C0260b c0260b = (C0260b) it.next();
            edit.putLong(str + "dex.crc." + i5, c0260b.f23865a);
            edit.putLong(str + "dex.time." + i5, c0260b.lastModified());
            i5++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23863f.release();
        this.f23862e.close();
        this.f23861d.close();
    }

    List h(Context context, String str, boolean z5) {
        List j5;
        List list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f23858a.getPath() + ", " + z5 + ", " + str + ")");
        if (!this.f23863f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z5 && !g(context, this.f23858a, this.f23859b, str)) {
            try {
                list = i(context, str);
            } catch (IOException e5) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e5);
                j5 = j();
                k(context, str, e(this.f23858a), this.f23859b, j5);
            }
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        if (z5) {
            Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        j5 = j();
        k(context, str, e(this.f23858a), this.f23859b, j5);
        list = j5;
        Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
        return list;
    }
}
