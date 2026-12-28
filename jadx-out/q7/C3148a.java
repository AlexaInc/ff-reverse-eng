package q7;

/* renamed from: q7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3148a {

    /* renamed from: n, reason: collision with root package name */
    private static java.lang.String f30296n = "FilterFBOTexture";

    /* renamed from: o, reason: collision with root package name */
    static float[] f30297o = {-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f};

    /* renamed from: p, reason: collision with root package name */
    static float[] f30298p = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: c, reason: collision with root package name */
    private final java.nio.FloatBuffer f30301c;

    /* renamed from: d, reason: collision with root package name */
    private final java.nio.FloatBuffer f30302d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30303e;

    /* renamed from: f, reason: collision with root package name */
    private final int f30304f;

    /* renamed from: g, reason: collision with root package name */
    private final int f30305g;

    /* renamed from: h, reason: collision with root package name */
    private final int f30306h;

    /* renamed from: j, reason: collision with root package name */
    private final int f30308j;

    /* renamed from: k, reason: collision with root package name */
    private final int f30309k;

    /* renamed from: l, reason: collision with root package name */
    private final int f30310l;

    /* renamed from: m, reason: collision with root package name */
    private final int f30311m;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30299a = "attribute vec4 av_Position; \nattribute vec2 af_Position; \nvarying vec2 v_texPo; \nvoid main() { \n   gl_Position = av_Position; \n   v_texPo = af_Position; \n}";

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30300b = "#extension GL_OES_EGL_image_external : require \nprecision mediump float; \nvarying vec2 v_texPo;\nuniform samplerExternalOES s_Texture;\nvoid main() { \n   gl_FragColor = texture2D(s_Texture, v_texPo);\n}";

    /* renamed from: i, reason: collision with root package name */
    private final int f30307i = p7.AbstractC3123b.c();

    public C3148a(int i9, int i10, int i11, int i12) {
        this.f30308j = i9;
        this.f30309k = i10;
        this.f30311m = i11;
        this.f30310l = i12;
        java.nio.FloatBuffer put = java.nio.ByteBuffer.allocateDirect(f30297o.length * 4).order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer().put(f30297o);
        this.f30301c = put;
        put.position(0);
        java.nio.FloatBuffer put2 = java.nio.ByteBuffer.allocateDirect(f30298p.length * 4).order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer().put(f30298p);
        this.f30302d = put2;
        put2.position(0);
        int a9 = p7.AbstractC3123b.a("attribute vec4 av_Position; \nattribute vec2 af_Position; \nvarying vec2 v_texPo; \nvoid main() { \n   gl_Position = av_Position; \n   v_texPo = af_Position; \n}", "#extension GL_OES_EGL_image_external : require \nprecision mediump float; \nvarying vec2 v_texPo;\nuniform samplerExternalOES s_Texture;\nvoid main() { \n   gl_FragColor = texture2D(s_Texture, v_texPo);\n}");
        this.f30306h = a9;
        this.f30303e = android.opengl.GLES20.glGetAttribLocation(a9, "av_Position");
        this.f30304f = android.opengl.GLES20.glGetAttribLocation(a9, "af_Position");
        this.f30305g = android.opengl.GLES20.glGetUniformLocation(a9, "s_Texture");
    }

    public void a() {
        android.opengl.GLES20.glViewport(0, 0, this.f30308j, this.f30309k);
        android.opengl.GLES20.glClearColor(1.0f, 1.0f, 1.0f, 0.0f);
        android.opengl.GLES20.glClear(16384);
        android.opengl.GLES20.glBindFramebuffer(36160, this.f30307i);
        android.opengl.GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f30311m, 0);
        if (android.opengl.GLES20.glCheckFramebufferStatus(36160) != 36053) {
            android.util.Log.d(f30296n, "FrameBuffer error");
            return;
        }
        android.opengl.GLES20.glBindBuffer(34962, 0);
        android.opengl.GLES20.glBindBuffer(34963, 0);
        android.opengl.GLES20.glUseProgram(this.f30306h);
        android.opengl.GLES20.glEnableVertexAttribArray(this.f30303e);
        android.opengl.GLES20.glVertexAttribPointer(this.f30303e, 2, 5126, false, 8, (java.nio.Buffer) this.f30301c);
        android.opengl.GLES20.glEnableVertexAttribArray(this.f30304f);
        android.opengl.GLES20.glVertexAttribPointer(this.f30304f, 2, 5126, false, 8, (java.nio.Buffer) this.f30302d);
        android.opengl.GLES20.glActiveTexture(33991);
        android.opengl.GLES20.glBindTexture(36197, this.f30310l);
        android.opengl.GLES20.glUniform1i(this.f30305g, 7);
        android.opengl.GLES20.glDrawArrays(5, 0, 4);
        android.opengl.GLES20.glDisableVertexAttribArray(this.f30303e);
        android.opengl.GLES20.glDisableVertexAttribArray(this.f30304f);
        android.opengl.GLES20.glBindTexture(36197, 0);
        android.opengl.GLES20.glBindFramebuffer(36160, 0);
    }
}
