package l4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* renamed from: l4.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2083o {

    /* renamed from: a, reason: collision with root package name */
    private final Map f21511a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f21512b;

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f21513c;

    C2083o(Map map, Map map2, G5.d dVar) {
        this.f21511a = map;
        this.f21512b = map2;
        this.f21513c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new C2062l(byteArrayOutputStream, this.f21511a, this.f21512b, this.f21513c).k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
