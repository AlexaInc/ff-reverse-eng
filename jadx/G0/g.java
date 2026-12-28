package G0;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface g extends Closeable {
    List D();

    void F0();

    void H0(String str, Object[] objArr);

    void I0();

    boolean I1();

    void J(String str);

    int J0(String str, int i5, ContentValues contentValues, String str2, Object[] objArr);

    k T(String str);

    Cursor U0(String str);

    boolean a2();

    void b1();

    Cursor f2(j jVar, CancellationSignal cancellationSignal);

    String getPath();

    boolean isOpen();

    Cursor j0(j jVar);

    void v();
}
