package I0;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final C0025a f917e = new C0025a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final Map f918f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f919a;

    /* renamed from: b, reason: collision with root package name */
    private final File f920b;

    /* renamed from: c, reason: collision with root package name */
    private final Lock f921c;

    /* renamed from: d, reason: collision with root package name */
    private FileChannel f922d;

    /* renamed from: I0.a$a, reason: collision with other inner class name */
    public static final class C0025a {
        public /* synthetic */ C0025a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock b(String str) {
            Lock lock;
            synchronized (a.f918f) {
                try {
                    Map map = a.f918f;
                    Object obj = map.get(str);
                    if (obj == null) {
                        obj = new ReentrantLock();
                        map.put(str, obj);
                    }
                    lock = (Lock) obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private C0025a() {
        }
    }

    public a(String str, File file, boolean z5) {
        File file2;
        Intrinsics.checkNotNullParameter(str, "name");
        this.f919a = z5;
        if (file != null) {
            file2 = new File(file, str + ".lck");
        } else {
            file2 = null;
        }
        this.f920b = file2;
        this.f921c = f917e.b(str);
    }

    public static /* synthetic */ void c(a aVar, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z5 = aVar.f919a;
        }
        aVar.b(z5);
    }

    public final void b(boolean z5) {
        this.f921c.lock();
        if (z5) {
            try {
                File file = this.f920b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f920b).getChannel();
                channel.lock();
                this.f922d = channel;
            } catch (IOException e5) {
                this.f922d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e5);
            }
        }
    }

    public final void d() {
        try {
            FileChannel fileChannel = this.f922d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f921c.unlock();
    }
}
