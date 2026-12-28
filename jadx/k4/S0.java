package k4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f20227a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f20228b;

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f20229c;

    S0(Map map, Map map2, G5.d dVar) {
        this.f20227a = map;
        this.f20228b = map2;
        this.f20229c = dVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new P0(byteArrayOutputStream, this.f20227a, this.f20228b, this.f20229c).k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
