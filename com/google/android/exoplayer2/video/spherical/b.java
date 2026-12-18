package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class b extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, com.google.android.exoplayer2.video.spherical.a.InterfaceC0065a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6893c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GestureDetector f6894e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f6891a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f6892b = new PointF();
    public final float d = 25.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f6895f = 3.1415927f;

    public interface a {
    }

    public b(Context context, SphericalGLSurfaceView.a aVar) {
        this.f6893c = aVar;
        this.f6894e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.a.InterfaceC0065a
    public final void a(float f10, float[] fArr) {
        this.f6895f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f6891a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x = (motionEvent2.getX() - this.f6891a.x) / this.d;
        float y7 = motionEvent2.getY();
        PointF pointF = this.f6891a;
        float f12 = (y7 - pointF.y) / this.d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f6895f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        PointF pointF2 = this.f6892b;
        pointF2.x -= (fCos * x) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        a aVar = this.f6893c;
        PointF pointF3 = this.f6892b;
        SphericalGLSurfaceView.a aVar2 = (SphericalGLSurfaceView.a) aVar;
        synchronized (aVar2) {
            float f14 = pointF3.y;
            aVar2.f6880g = f14;
            Matrix.setRotateM(aVar2.f6878e, 0, -f14, (float) Math.cos(aVar2.f6881h), (float) Math.sin(aVar2.f6881h), 0.0f);
            Matrix.setRotateM(aVar2.f6879f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return SphericalGLSurfaceView.this.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f6894e.onTouchEvent(motionEvent);
    }
}
