package b3;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class j {
    static Executor a() {
        return new n(Executors.newSingleThreadExecutor());
    }
}
