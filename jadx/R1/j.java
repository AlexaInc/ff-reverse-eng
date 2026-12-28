package R1;

import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n2.C2231s;
import t2.C2375e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2253a = new a(null);
    public static final long serialVersionUID = 1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, boolean z5) {
        if (z5) {
            try {
                C2375e.g(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public j(final String str) {
        super(str);
        Random random = new Random();
        if (str == null || !com.facebook.e.F() || random.nextInt(100) <= 50) {
            return;
        }
        C2231s.a(C2231s.b.f22587b1, new C2231s.a() { // from class: R1.i
            @Override // n2.C2231s.a
            public final void a(boolean z5) {
                j.b(str, z5);
            }
        });
    }

    public j(String str, Throwable th) {
        super(str, th);
    }

    public j(Throwable th) {
        super(th);
    }
}
