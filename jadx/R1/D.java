package R1;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D extends OutputStream implements E {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f2218a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f2219b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private GraphRequest f2220c;

    /* renamed from: d, reason: collision with root package name */
    private com.facebook.l f2221d;

    /* renamed from: e, reason: collision with root package name */
    private int f2222e;

    public D(Handler handler) {
        this.f2218a = handler;
    }

    @Override // R1.E
    public void a(GraphRequest graphRequest) {
        this.f2220c = graphRequest;
        this.f2221d = graphRequest != null ? (com.facebook.l) this.f2219b.get(graphRequest) : null;
    }

    public final void b(long j5) {
        GraphRequest graphRequest = this.f2220c;
        if (graphRequest == null) {
            return;
        }
        if (this.f2221d == null) {
            com.facebook.l lVar = new com.facebook.l(this.f2218a, graphRequest);
            this.f2221d = lVar;
            this.f2219b.put(graphRequest, lVar);
        }
        com.facebook.l lVar2 = this.f2221d;
        if (lVar2 != null) {
            lVar2.b(j5);
        }
        this.f2222e += (int) j5;
    }

    public final int c() {
        return this.f2222e;
    }

    public final Map d() {
        return this.f2219b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        b(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i5, int i6) {
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        b(i6);
    }

    @Override // java.io.OutputStream
    public void write(int i5) {
        b(1L);
    }
}
