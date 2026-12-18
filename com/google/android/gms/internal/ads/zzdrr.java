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
public final class zzdrr implements SensorEventListener {

    @Nullable
    private final SensorManager zza;

    @Nullable
    private final Sensor zzb;
    private float zzc = 0.0f;
    private Float zzd = Float.valueOf(0.0f);
    private long zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    @Nullable
    private zzdrq zzi;

    @GuardedBy("this")
    private boolean zzj;

    public zzdrr(Context context) {
        q.B.f17166j.getClass();
        this.zze = System.currentTimeMillis();
        this.zzf = 0;
        this.zzg = false;
        this.zzh = false;
        this.zzi = null;
        this.zzj = false;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.zza = sensorManager;
        if (sensorManager != null) {
            this.zzb = sensorManager.getDefaultSensor(4);
        } else {
            this.zzb = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        zzbaj zzbajVar = zzbar.zzio;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = this.zze;
            zzbaj zzbajVar2 = zzbar.zziq;
            zzbap zzbapVar = uVar.f17802c;
            if (j10 + ((long) ((Integer) zzbapVar.zzb(zzbajVar2)).intValue()) < jCurrentTimeMillis) {
                this.zzf = 0;
                this.zze = jCurrentTimeMillis;
                this.zzg = false;
                this.zzh = false;
                this.zzc = this.zzd.floatValue();
            }
            Float fValueOf = Float.valueOf(this.zzd.floatValue() + (sensorEvent.values[1] * 4.0f));
            this.zzd = fValueOf;
            float fFloatValue = fValueOf.floatValue();
            float f10 = this.zzc;
            zzbaj zzbajVar3 = zzbar.zzip;
            if (fFloatValue > ((Float) zzbapVar.zzb(zzbajVar3)).floatValue() + f10) {
                this.zzc = this.zzd.floatValue();
                this.zzh = true;
            } else if (this.zzd.floatValue() < this.zzc - ((Float) zzbapVar.zzb(zzbajVar3)).floatValue()) {
                this.zzc = this.zzd.floatValue();
                this.zzg = true;
            }
            if (this.zzd.isInfinite()) {
                this.zzd = Float.valueOf(0.0f);
                this.zzc = 0.0f;
            }
            if (this.zzg && this.zzh) {
                x0.a("Flick detected.");
                this.zze = jCurrentTimeMillis;
                int i10 = this.zzf + 1;
                this.zzf = i10;
                this.zzg = false;
                this.zzh = false;
                zzdrq zzdrqVar = this.zzi;
                if (zzdrqVar == null || i10 != ((Integer) zzbapVar.zzb(zzbar.zzir)).intValue()) {
                    return;
                }
                zzdsf zzdsfVar = (zzdsf) zzdrqVar;
                zzdsfVar.zzh(new zzdsd(zzdsfVar), zzdse.GESTURE);
            }
        }
    }

    public final void zza() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            if (this.zzj && (sensorManager = this.zza) != null && (sensor = this.zzb) != null) {
                sensorManager.unregisterListener(this, sensor);
                this.zzj = false;
                x0.a("Stopped listening for flick gestures.");
            }
        }
    }

    public final void zzb() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzio)).booleanValue()) {
                if (!this.zzj && (sensorManager = this.zza) != null && (sensor = this.zzb) != null) {
                    sensorManager.registerListener(this, sensor, 2);
                    this.zzj = true;
                    x0.a("Listening for flick gestures.");
                }
                if (this.zza == null || this.zzb == null) {
                    zzbza.zzj("Flick detection failed to initialize. Failed to obtain gyroscope.");
                }
            }
        }
    }

    public final void zzc(zzdrq zzdrqVar) {
        this.zzi = zzdrqVar;
    }
}
