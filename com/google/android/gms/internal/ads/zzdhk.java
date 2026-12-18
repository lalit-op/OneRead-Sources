package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdhk implements GestureDetector.OnGestureListener {
    private final zzdgd zza;
    private final zzdhe zzb;

    public zzdhk(zzdgd zzdgdVar, zzdhe zzdheVar) {
        this.zza = zzdgdVar;
        this.zzb = zzdheVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        int y7;
        if (this.zza == null) {
            return false;
        }
        int i10 = -1;
        if (Math.abs(f10) > Math.abs(f11)) {
            if (f10 > 0.0f) {
                y7 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                i10 = 1;
            } else if (f10 < 0.0f) {
                y7 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                i10 = 2;
            } else {
                y7 = 0;
            }
        } else if (f11 > 0.0f) {
            y7 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
            i10 = 8;
        } else if (f11 < 0.0f) {
            y7 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
            i10 = 4;
        } else {
            y7 = 0;
        }
        if (i10 != this.zza.zza()) {
            return false;
        }
        this.zza.zzD(this.zzb.zzr(), y7);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
