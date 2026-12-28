package com.facebook;

import R1.E;
import com.facebook.g;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k extends FilterOutputStream implements E, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final g f11181a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f11182b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11183c;

    /* renamed from: d, reason: collision with root package name */
    private final long f11184d;

    /* renamed from: e, reason: collision with root package name */
    private long f11185e;

    /* renamed from: f, reason: collision with root package name */
    private long f11186f;

    /* renamed from: g, reason: collision with root package name */
    private l f11187g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(OutputStream outputStream, g gVar, Map map, long j5) {
        super(outputStream);
        Intrinsics.checkNotNullParameter(outputStream, "out");
        Intrinsics.checkNotNullParameter(gVar, "requests");
        Intrinsics.checkNotNullParameter(map, "progressMap");
        this.f11181a = gVar;
        this.f11182b = map;
        this.f11183c = j5;
        this.f11184d = e.A();
    }

    private final void b(long j5) {
        l lVar = this.f11187g;
        if (lVar != null) {
            lVar.a(j5);
        }
        long j6 = this.f11185e + j5;
        this.f11185e = j6;
        if (j6 >= this.f11186f + this.f11184d || j6 >= this.f11183c) {
            c();
        }
    }

    private final void c() {
        if (this.f11185e > this.f11186f) {
            for (g.a aVar : this.f11181a.n()) {
            }
            this.f11186f = this.f11185e;
        }
    }

    @Override // R1.E
    public void a(GraphRequest graphRequest) {
        this.f11187g = graphRequest != null ? (l) this.f11182b.get(graphRequest) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        Iterator it = this.f11182b.values().iterator();
        while (it.hasNext()) {
            ((l) it.next()).c();
        }
        c();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr);
        b(bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i5, int i6) {
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr, i5, i6);
        b(i6);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i5) {
        ((FilterOutputStream) this).out.write(i5);
        b(1L);
    }
}
