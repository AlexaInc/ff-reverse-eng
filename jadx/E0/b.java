package E0;

import C0.r;
import G0.g;
import G0.j;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static final void a(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        List c5 = CollectionsKt.c();
        Cursor U02 = gVar.U0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (U02.moveToNext()) {
            try {
                c5.add(U02.getString(0));
            } finally {
            }
        }
        Unit unit = Unit.a;
        C7.b.a(U02, (Throwable) null);
        for (String str : CollectionsKt.a(c5)) {
            Intrinsics.checkNotNullExpressionValue(str, "triggerName");
            if (StringsKt.J(str, "room_fts_content_sync_", false, 2, (Object) null)) {
                gVar.J("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static final Cursor b(r rVar, j jVar, boolean z5, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(rVar, "db");
        Intrinsics.checkNotNullParameter(jVar, "sqLiteQuery");
        Cursor z6 = rVar.z(jVar, cancellationSignal);
        if (!z5 || !(z6 instanceof AbstractWindowedCursor)) {
            return z6;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) z6;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? a.a(z6) : z6;
    }

    public static final int c(File file) {
        Intrinsics.checkNotNullParameter(file, "databaseFile");
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            allocate.rewind();
            int i5 = allocate.getInt();
            C7.b.a(channel, (Throwable) null);
            return i5;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C7.b.a(channel, th);
                throw th2;
            }
        }
    }
}
