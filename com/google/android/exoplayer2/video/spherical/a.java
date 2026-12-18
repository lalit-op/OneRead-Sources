package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import ma.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f6885a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f6886b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f6887c = new float[16];
    public final float[] d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Display f6888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0065a[] f6889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6890g;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.video.spherical.a$a, reason: collision with other inner class name */
    public interface InterfaceC0065a {
        void a(float f10, float[] fArr);
    }

    public a(Display display, InterfaceC0065a... interfaceC0065aArr) {
        this.f6888e = display;
        this.f6889f = interfaceC0065aArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f6885a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f6888e.getRotation();
        float[] fArr3 = this.f6886b;
        if (rotation != 0) {
            int i11 = 129;
            if (rotation != 1) {
                i10 = ShapeTypes.DOUBLE_WAVE;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i11 = ShapeTypes.DOUBLE_WAVE;
                    i10 = 1;
                }
            } else {
                i11 = 2;
                i10 = 129;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i11, i10, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, ShapeTypes.PLUS, fArr3);
        float[] fArr4 = this.d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f10 = fArr4[2];
        Matrix.rotateM(this.f6885a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr5 = this.f6885a;
        if (!this.f6890g) {
            c.a(this.f6887c, fArr5);
            this.f6890g = true;
        }
        System.arraycopy(fArr5, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr5, 0, this.f6886b, 0, this.f6887c, 0);
        for (InterfaceC0065a interfaceC0065a : this.f6889f) {
            interfaceC0065a.a(f10, fArr2);
        }
    }
}
