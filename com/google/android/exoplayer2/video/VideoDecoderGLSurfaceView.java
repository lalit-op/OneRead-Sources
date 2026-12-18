package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import ka.i;
import la.h;

/* JADX INFO: loaded from: classes.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6853a;

    public static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final float[] f6854j = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String[] f6855k = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FloatBuffer f6856l = i.c(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final GLSurfaceView f6857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f6858b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f6859c = new int[3];
        public final int[] d = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f6860e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<w8.i> f6861f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public i.b f6862g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6863h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public w8.i f6864i;

        public a(GLSurfaceView gLSurfaceView) {
            this.f6857a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.d;
                this.f6860e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            w8.i andSet = this.f6861f.getAndSet(null);
            if (andSet == null && this.f6864i == null) {
                return;
            }
            if (andSet != null) {
                w8.i iVar = this.f6864i;
                if (iVar != null) {
                    iVar.getClass();
                    throw null;
                }
                this.f6864i = andSet;
            }
            this.f6864i.getClass();
            GLES20.glUniformMatrix3fv(this.f6863h, 1, false, f6854j, 0);
            throw null;
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            i.b bVar = new i.b("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f6862g = bVar;
            GLES20.glVertexAttribPointer(bVar.a("in_pos"), 2, 5126, false, 0, (Buffer) f6856l);
            int iA = this.f6862g.a("in_tc_y");
            int[] iArr = this.f6859c;
            iArr[0] = iA;
            iArr[1] = this.f6862g.a("in_tc_u");
            iArr[2] = this.f6862g.a("in_tc_v");
            this.f6863h = GLES20.glGetUniformLocation(this.f6862g.f13389a, "mColorConversion");
            i.b();
            int[] iArr2 = this.f6858b;
            GLES20.glGenTextures(3, iArr2, 0);
            for (int i10 = 0; i10 < 3; i10++) {
                i.b bVar2 = this.f6862g;
                GLES20.glUniform1i(GLES20.glGetUniformLocation(bVar2.f13389a, f6855k[i10]), i10);
                GLES20.glActiveTexture(33984 + i10);
                GLES20.glBindTexture(3553, iArr2[i10]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            i.b();
            i.b();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f6853a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public h getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(w8.i iVar) {
        a aVar = this.f6853a;
        if (aVar.f6861f.getAndSet(iVar) != null) {
            throw null;
        }
        aVar.f6857a.requestRender();
    }
}
