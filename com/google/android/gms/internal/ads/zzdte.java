package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdte implements SensorEventListener {
    private final Context zza;

    @Nullable
    private SensorManager zzb;
    private Sensor zzc;
    private long zzd;
    private int zze;
    private zzdtd zzf;

    @GuardedBy("this")
    private boolean zzg;

    public zzdte(Context context) {
        this.zza = context;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        zzbaj zzbajVar = zzbar.zzij;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0] / 9.80665f;
            float f11 = fArr[1] / 9.80665f;
            float f12 = fArr[2] / 9.80665f;
            float fSqrt = (float) Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10));
            zzbaj zzbajVar2 = zzbar.zzik;
            zzbap zzbapVar = uVar.f17802c;
            if (fSqrt < ((Float) zzbapVar.zzb(zzbajVar2)).floatValue()) {
                return;
            }
            q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.zzd + ((long) ((Integer) zzbapVar.zzb(zzbar.zzil)).intValue()) > jCurrentTimeMillis) {
                return;
            }
            if (this.zzd + ((long) ((Integer) zzbapVar.zzb(zzbar.zzim)).intValue()) < jCurrentTimeMillis) {
                this.zze = 0;
            }
            x0.a("Shake detected.");
            this.zzd = jCurrentTimeMillis;
            int i10 = this.zze + 1;
            this.zze = i10;
            zzdtd zzdtdVar = this.zzf;
            if (zzdtdVar == null || i10 != ((Integer) zzbapVar.zzb(zzbar.zzin)).intValue()) {
                return;
            }
            zzdsf zzdsfVar = (zzdsf) zzdtdVar;
            zzdsfVar.zzh(new zzdsc(zzdsfVar), zzdse.GESTURE);
        }
    }

    public final void zza() {
        synchronized (this) {
            if (this.zzg) {
                SensorManager sensorManager = this.zzb;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this, this.zzc);
                    x0.a("Stopped listening for shake gestures.");
                }
                this.zzg = false;
            }
        }
    }

    public final void zzb() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            zzbaj zzbajVar = zzbar.zzij;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                if (this.zzb == null) {
                    SensorManager sensorManager2 = (SensorManager) this.zza.getSystemService("sensor");
                    this.zzb = sensorManager2;
                    if (sensorManager2 == null) {
                        zzbza.zzj("Shake detection failed to initialize. Failed to obtain accelerometer.");
                        return;
                    }
                    this.zzc = sensorManager2.getDefaultSensor(1);
                }
                if (!this.zzg && (sensorManager = this.zzb) != null && (sensor = this.zzc) != null) {
                    sensorManager.registerListener(this, sensor, 2);
                    q.B.f17166j.getClass();
                    this.zzd = System.currentTimeMillis() - ((long) ((Integer) uVar.f17802c.zzb(zzbar.zzil)).intValue());
                    this.zzg = true;
                    x0.a("Listening for shake gestures.");
                }
            }
        }
    }

    public final void zzc(zzdtd zzdtdVar) {
        this.zzf = zzdtdVar;
    }
}
