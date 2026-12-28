package h0;

import f0.r;
import kotlin.jvm.internal.Intrinsics;
import o8.Q;
import o8.k;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1520b implements r {

    /* renamed from: a, reason: collision with root package name */
    private final k f18994a;

    /* renamed from: b, reason: collision with root package name */
    private final Q f18995b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1521c f18996c;

    /* renamed from: d, reason: collision with root package name */
    private final C1519a f18997d;

    /* renamed from: h0.b$a */
    static final class a extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18998a;

        /* renamed from: b, reason: collision with root package name */
        Object f18999b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f19000c;

        /* renamed from: e, reason: collision with root package name */
        int f19002e;

        a(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19000c = obj;
            this.f19002e |= Integer.MIN_VALUE;
            return C1520b.j(C1520b.this, this);
        }
    }

    public C1520b(k kVar, Q q5, InterfaceC1521c interfaceC1521c) {
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        Intrinsics.checkNotNullParameter(q5, "path");
        Intrinsics.checkNotNullParameter(interfaceC1521c, "serializer");
        this.f18994a = kVar;
        this.f18995b = q5;
        this.f18996c = interfaceC1521c;
        this.f18997d = new C1519a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091 A[Catch: FileNotFoundException -> 0x008a, TryCatch #9 {FileNotFoundException -> 0x008a, blocks: (B:40:0x0091, B:42:0x0095, B:55:0x0086, B:52:0x0081), top: B:51:0x0081, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[Catch: FileNotFoundException -> 0x008a, TRY_LEAVE, TryCatch #9 {FileNotFoundException -> 0x008a, blocks: (B:40:0x0091, B:42:0x0095, B:55:0x0086, B:52:0x0081), top: B:51:0x0081, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object j(h0.C1520b r7, v7.c r8) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1520b.j(h0.b, v7.c):java.lang.Object");
    }

    @Override // f0.r
    public Object a(v7.c cVar) {
        return j(this, cVar);
    }

    @Override // f0.InterfaceC1475b
    public void close() {
        this.f18997d.b(true);
    }

    protected final void f() {
        if (this.f18997d.a()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    protected final k g() {
        return this.f18994a;
    }

    protected final Q h() {
        return this.f18995b;
    }

    protected final InterfaceC1521c i() {
        return this.f18996c;
    }
}
