package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import h.j;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import ka.z;
import la.i;
import ma.h;

/* JADX INFO: loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f6865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f6866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sensor f6867c;
    public final com.google.android.exoplayer2.video.spherical.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f6868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f6869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceTexture f6870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f6871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6874k;

    public final class a implements GLSurfaceView.Renderer, com.google.android.exoplayer2.video.spherical.b.a, com.google.android.exoplayer2.video.spherical.a.InterfaceC0065a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f6875a;
        public final float[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float[] f6878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float[] f6879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f6880g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f6881h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f6876b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f6877c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float[] f6882i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f6883j = new float[16];

        public a(h hVar) {
            float[] fArr = new float[16];
            this.d = fArr;
            float[] fArr2 = new float[16];
            this.f6878e = fArr2;
            float[] fArr3 = new float[16];
            this.f6879f = fArr3;
            this.f6875a = hVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f6881h = 3.1415927f;
        }

        @Override // com.google.android.exoplayer2.video.spherical.a.InterfaceC0065a
        public final synchronized void a(float f10, float[] fArr) {
            float[] fArr2 = this.d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f11 = -f10;
            this.f6881h = f11;
            Matrix.setRotateM(this.f6878e, 0, -this.f6880g, (float) Math.cos(f11), (float) Math.sin(this.f6881h), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f6883j, 0, this.d, 0, this.f6879f, 0);
                Matrix.multiplyMM(this.f6882i, 0, this.f6878e, 0, this.f6883j, 0);
            }
            Matrix.multiplyMM(this.f6877c, 0, this.f6876b, 0, this.f6882i, 0);
            this.f6875a.a(this.f6877c);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f6876b, 0, f10 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d) : 90.0f, f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView sphericalGLSurfaceView = SphericalGLSurfaceView.this;
            sphericalGLSurfaceView.f6868e.post(new alldocumentreader.office.viewer.filereader.main.a(8, sphericalGLSurfaceView, this.f6875a.c()));
        }
    }

    public interface b {
        void v();

        void w(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6865a = new CopyOnWriteArrayList<>();
        this.f6868e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f6866b = sensorManager;
        Sensor defaultSensor = z.f13456a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f6867c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        h hVar = new h();
        this.f6869f = hVar;
        a aVar = new a(hVar);
        View.OnTouchListener bVar = new com.google.android.exoplayer2.video.spherical.b(context, aVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.d = new com.google.android.exoplayer2.video.spherical.a(windowManager.getDefaultDisplay(), bVar, aVar);
        this.f6872i = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(bVar);
    }

    public final void a() {
        boolean z10 = this.f6872i && this.f6873j;
        Sensor sensor = this.f6867c;
        if (sensor == null || z10 == this.f6874k) {
            return;
        }
        com.google.android.exoplayer2.video.spherical.a aVar = this.d;
        SensorManager sensorManager = this.f6866b;
        if (z10) {
            sensorManager.registerListener(aVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(aVar);
        }
        this.f6874k = z10;
    }

    public ma.a getCameraMotionListener() {
        return this.f6869f;
    }

    public i getVideoFrameMetadataListener() {
        return this.f6869f;
    }

    public Surface getVideoSurface() {
        return this.f6871h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6868e.post(new j(this, 13));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f6873j = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f6873j = true;
        a();
    }

    public void setDefaultStereoMode(int i10) {
        this.f6869f.f14449k = i10;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f6872i = z10;
        a();
    }
}
