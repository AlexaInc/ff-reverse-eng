package d;

import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {
    private b() {
    }

    public static boolean a() {
        return false;
    }

    public void b(int i5) {
        Log.e("HapticPlayer", "not support Haptic player api, start with loop");
    }

    public void c(int i5, int i6, int i7) {
        Log.e("HapticPlayer", "not support Haptic player api, start with loop & interval & amplitude");
    }

    public void d(int i5, int i6, int i7, int i8) {
        Log.e("HapticPlayer", "not support Haptic player api, start with loop & interval & amplitude & freq");
    }

    public void e() {
        Log.e("HapticPlayer", "not support Haptic player api, stop");
    }

    public void f(int i5) {
        Log.e("HapticPlayer", "not support Haptic player api, updateAmplitude with amplitude");
    }

    public void g(int i5) {
        Log.e("HapticPlayer", "not support Haptic player api, updateFrequency with freq");
    }

    public void h(int i5) {
        Log.e("HapticPlayer", "not support Haptic player api, updateInterval with interval");
    }

    public void i(int i5, int i6, int i7) {
        Log.e("HapticPlayer", "not support Haptic player api, updateParameter with interval/amplitude/freq");
    }

    public b(AbstractC1451a abstractC1451a) {
        this();
        Log.d("HapticPlayer", "new player");
    }
}
