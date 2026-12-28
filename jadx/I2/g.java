package I2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface g {

    public interface a {
        void a(g gVar, String str, int i5);

        void b(g gVar, int i5);

        void c(g gVar, String str, int i5);

        void d(g gVar, String str, int i5);
    }

    void a();

    boolean b();

    void c(int i5);

    boolean d(int i5);

    void e(int i5);

    void f();

    boolean g();

    boolean h();

    void i(IntentFilter intentFilter);

    boolean j(AudioDeviceInfo[] audioDeviceInfoArr);

    boolean k(Context context, Intent intent, int i5);
}
