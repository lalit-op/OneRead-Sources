package la;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Surface {
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f13812e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f13814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13815c;

    public static class a extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EGLSurfaceTexture f13816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Handler f13817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Error f13818c;
        public RuntimeException d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f13819e;

        public a() {
            super("ExoPlayer:DummySurface");
        }

        public final void a(int i10) {
            EGLConfig eGLConfig;
            EGLSurface eGLSurfaceEglCreatePbufferSurface;
            this.f13816a.getClass();
            EGLSurfaceTexture eGLSurfaceTexture = this.f13816a;
            eGLSurfaceTexture.getClass();
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            if (eGLDisplayEglGetDisplay == null) {
                throw new EGLSurfaceTexture.GlException("eglGetDisplay failed", null);
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                throw new EGLSurfaceTexture.GlException("eglInitialize failed", null);
            }
            eGLSurfaceTexture.f6827c = eGLDisplayEglGetDisplay;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, EGLSurfaceTexture.f6824g, 0, eGLConfigArr, 0, 1, iArr2, 0);
            if (!zEglChooseConfig || iArr2[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
                throw new EGLSurfaceTexture.GlException(z.l("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]), null);
            }
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLSurfaceTexture.f6827c, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
            if (eGLContextEglCreateContext == null) {
                throw new EGLSurfaceTexture.GlException("eglCreateContext failed", null);
            }
            eGLSurfaceTexture.d = eGLContextEglCreateContext;
            EGLDisplay eGLDisplay = eGLSurfaceTexture.f6827c;
            if (i10 == 1) {
                eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
            } else {
                eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
                if (eGLSurfaceEglCreatePbufferSurface == null) {
                    throw new EGLSurfaceTexture.GlException("eglCreatePbufferSurface failed", null);
                }
            }
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                throw new EGLSurfaceTexture.GlException("eglMakeCurrent failed", null);
            }
            eGLSurfaceTexture.f6828e = eGLSurfaceEglCreatePbufferSurface;
            int[] iArr3 = eGLSurfaceTexture.f6826b;
            GLES20.glGenTextures(1, iArr3, 0);
            ka.i.b();
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
            eGLSurfaceTexture.f6829f = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(eGLSurfaceTexture);
            SurfaceTexture surfaceTexture2 = this.f13816a.f6829f;
            surfaceTexture2.getClass();
            this.f13819e = new d(this, surfaceTexture2, i10 != 0);
        }

        public final void b() {
            this.f13816a.getClass();
            EGLSurfaceTexture eGLSurfaceTexture = this.f13816a;
            eGLSurfaceTexture.f6825a.removeCallbacks(eGLSurfaceTexture);
            try {
                SurfaceTexture surfaceTexture = eGLSurfaceTexture.f6829f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, eGLSurfaceTexture.f6826b, 0);
                }
            } finally {
                EGLDisplay eGLDisplay = eGLSurfaceTexture.f6827c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = eGLSurfaceTexture.f6827c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = eGLSurfaceTexture.f6828e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(eGLSurfaceTexture.f6827c, eGLSurfaceTexture.f6828e);
                }
                EGLContext eGLContext = eGLSurfaceTexture.d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(eGLSurfaceTexture.f6827c, eGLContext);
                }
                if (z.f13456a >= 19) {
                    EGL14.eglReleaseThread();
                }
                EGLDisplay eGLDisplay3 = eGLSurfaceTexture.f6827c;
                if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(eGLSurfaceTexture.f6827c);
                }
                eGLSurfaceTexture.f6827c = null;
                eGLSurfaceTexture.d = null;
                eGLSurfaceTexture.f6828e = null;
                eGLSurfaceTexture.f6829f = null;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        b();
                    } catch (Throwable th2) {
                        try {
                            ka.a.g("DummySurface", "Failed to release dummy surface", th2);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e4) {
                    ka.a.g("DummySurface", "Failed to initialize dummy surface", e4);
                    this.f13818c = e4;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e10) {
                    ka.a.g("DummySurface", "Failed to initialize dummy surface", e10);
                    this.d = e10;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th3) {
                synchronized (this) {
                    notify();
                    throw th3;
                }
            }
        }
    }

    public d(a aVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f13814b = aVar;
        this.f13813a = z10;
    }

    public static int l(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i10 = z.f13456a;
        boolean z10 = false;
        if (!(i10 >= 24 && (i10 >= 26 || !("samsung".equals(z.f13458c) || "XT1650".equals(z.d))) && ((i10 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_EXT_protected_content")))) {
            return 0;
        }
        if (i10 >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context")) {
            z10 = true;
        }
        return z10 ? 1 : 2;
    }

    public static synchronized boolean s(Context context) {
        if (!f13812e) {
            d = l(context);
            f13812e = true;
        }
        return d != 0;
    }

    public static d t(Context context, boolean z10) {
        boolean z11 = false;
        ka.a.e(!z10 || s(context));
        a aVar = new a();
        int i10 = z10 ? d : 0;
        aVar.start();
        Handler handler = new Handler(aVar.getLooper(), aVar);
        aVar.f13817b = handler;
        aVar.f13816a = new EGLSurfaceTexture(handler);
        synchronized (aVar) {
            aVar.f13817b.obtainMessage(1, i10, 0).sendToTarget();
            while (aVar.f13819e == null && aVar.d == null && aVar.f13818c == null) {
                try {
                    aVar.wait();
                } catch (InterruptedException unused) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = aVar.d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = aVar.f13818c;
        if (error != null) {
            throw error;
        }
        d dVar = aVar.f13819e;
        dVar.getClass();
        return dVar;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f13814b) {
            if (!this.f13815c) {
                a aVar = this.f13814b;
                aVar.f13817b.getClass();
                aVar.f13817b.sendEmptyMessage(2);
                this.f13815c = true;
            }
        }
    }
}
