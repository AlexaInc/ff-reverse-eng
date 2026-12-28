package bitter.jnibridge;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class JNIBridge {
    static void disableInterfaceProxy(Object obj) {
        if (obj != null) {
            a aVar = (a) Proxy.getInvocationHandler(obj);
            synchronized (aVar.f9068a) {
                aVar.f9069b = 0L;
            }
        }
    }

    static native Object invoke(long j5, Class cls, Method method, Object[] objArr);

    static Object newInterfaceProxy(long j5, Class[] clsArr) {
        return Proxy.newProxyInstance(JNIBridge.class.getClassLoader(), clsArr, new a(j5));
    }
}
