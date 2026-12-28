package bitter.jnibridge;

/* loaded from: /home/user/ff_apk/classes.dex */
public class JNIBridge {
    static void disableInterfaceProxy(java.lang.Object obj) {
        if (obj != null) {
            bitter.jnibridge.a aVar = (bitter.jnibridge.a) java.lang.reflect.Proxy.getInvocationHandler(obj);
            synchronized (aVar.f12060a) {
                aVar.f12061b = 0L;
            }
        }
    }

    static native java.lang.Object invoke(long j9, java.lang.Class cls, java.lang.reflect.Method method, java.lang.Object[] objArr);

    static java.lang.Object newInterfaceProxy(long j9, java.lang.Class[] clsArr) {
        return java.lang.reflect.Proxy.newProxyInstance(bitter.jnibridge.JNIBridge.class.getClassLoader(), clsArr, new bitter.jnibridge.a(j9));
    }
}
