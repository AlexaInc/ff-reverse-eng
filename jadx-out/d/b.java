package d;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {
    private b() {
    }

    public static boolean a() {
        return false;
    }

    public void b(int i9) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, start with loop");
    }

    public void c(int i9, int i10, int i11) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, start with loop & interval & amplitude");
    }

    public void d(int i9, int i10, int i11, int i12) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, start with loop & interval & amplitude & freq");
    }

    public void e() {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, stop");
    }

    public void f(int i9) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, updateAmplitude with amplitude");
    }

    public void g(int i9) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, updateFrequency with freq");
    }

    public void h(int i9) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, updateInterval with interval");
    }

    public void i(int i9, int i10, int i11) {
        android.util.Log.e("HapticPlayer", "not support Haptic player api, updateParameter with interval/amplitude/freq");
    }

    public b(d.AbstractC1892a abstractC1892a) {
        this();
        android.util.Log.d("HapticPlayer", "new player");
    }
}
