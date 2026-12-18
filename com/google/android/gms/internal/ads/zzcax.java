package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.l;
import java.util.HashMap;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;
import wa.u;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzcax extends FrameLayout implements zzcao {
    final zzcbl zza;
    private final zzcbj zzb;
    private final FrameLayout zzc;
    private final View zzd;
    private final zzbbj zze;
    private final long zzf;
    private final zzcap zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String[] zzo;
    private Bitmap zzp;
    private final ImageView zzq;
    private boolean zzr;
    private final Integer zzs;

    public zzcax(Context context, zzcbj zzcbjVar, int i10, boolean z10, zzbbj zzbbjVar, zzcbi zzcbiVar, Integer num) {
        super(context);
        this.zzb = zzcbjVar;
        this.zze = zzbbjVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.zzc = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        l.h(zzcbjVar.zzj());
        zzcaq zzcaqVar = zzcbjVar.zzj().f17109a;
        zzcap zzccbVar = i10 == 2 ? new zzccb(context, new zzcbk(context, zzcbjVar.zzn(), zzcbjVar.zzbm(), zzbbjVar, zzcbjVar.zzk()), zzcbjVar, z10, zzcaq.zza(zzcbjVar), zzcbiVar, num) : new zzcan(context, zzcbjVar, z10, zzcaq.zza(zzcbjVar), zzcbiVar, new zzcbk(context, zzcbjVar.zzn(), zzcbjVar.zzbm(), zzbbjVar, zzcbjVar.zzk()), num);
        this.zzg = zzccbVar;
        this.zzs = num;
        View view = new View(context);
        this.zzd = view;
        view.setBackgroundColor(0);
        frameLayout.addView(zzccbVar, new FrameLayout.LayoutParams(-1, -1, 17));
        zzbaj zzbajVar = zzbar.zzD;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzA)).booleanValue()) {
            zzn();
        }
        this.zzq = new ImageView(context);
        this.zzf = ((Long) uVar.f17802c.zzb(zzbar.zzF)).longValue();
        boolean zBooleanValue = ((Boolean) uVar.f17802c.zzb(zzbar.zzC)).booleanValue();
        this.zzk = zBooleanValue;
        if (zzbbjVar != null) {
            zzbbjVar.zzd("spinner_used", true != zBooleanValue ? "0" : "1");
        }
        this.zza = new zzcbl(this);
        zzccbVar.zzr(this);
    }

    private final void zzJ() {
        if (this.zzb.zzi() == null || !this.zzi || this.zzj) {
            return;
        }
        this.zzb.zzi().getWindow().clearFlags(128);
        this.zzi = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzK(String str, String... strArr) {
        HashMap map = new HashMap();
        Integer numZzl = zzl();
        if (numZzl != null) {
            map.put("playerId", numZzl.toString());
        }
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.zzb.zzd("onVideoEvent", map);
    }

    private final boolean zzL() {
        return this.zzq.getParent() != null;
    }

    public final void finalize() throws Throwable {
        try {
            this.zza.zza();
            final zzcap zzcapVar = this.zzg;
            if (zzcapVar != null) {
                zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcar
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzcapVar.zzt();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z10) {
        super.onWindowFocusChanged(z10);
        zzcbl zzcblVar = this.zza;
        if (z10) {
            zzcblVar.zzb();
        } else {
            zzcblVar.zza();
            this.zzm = this.zzl;
        }
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcas
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzq(z10);
            }
        });
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcao
    public final void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            this.zza.zzb();
            z10 = true;
        } else {
            this.zza.zza();
            this.zzm = this.zzl;
            z10 = false;
        }
        h1.f19160i.post(new zzcaw(this, z10));
    }

    public final void zzA(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzy(i10);
    }

    public final void zzB(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzz(i10);
    }

    public final void zzC(int i10) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzD)).booleanValue()) {
            this.zzc.setBackgroundColor(i10);
            this.zzd.setBackgroundColor(i10);
        }
    }

    public final void zzD(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzA(i10);
    }

    public final void zzE(String str, String[] strArr) {
        this.zzn = str;
        this.zzo = strArr;
    }

    public final void zzF(int i10, int i11, int i12, int i13) {
        if (x0.c()) {
            StringBuilder sbJ = a.a.j("Set video bounds to x:", i10, ";y:", i11, ";w:");
            sbJ.append(i12);
            sbJ.append(";h:");
            sbJ.append(i13);
            x0.a(sbJ.toString());
        }
        if (i12 == 0 || i13 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
        layoutParams.setMargins(i10, i11, 0, 0);
        this.zzc.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void zzG(float f10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzb.zze(f10);
        zzcapVar.zzn();
    }

    public final void zzH(float f10, float f11) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar != null) {
            zzcapVar.zzu(f10, f11);
        }
    }

    public final void zzI() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzb.zzd(false);
        zzcapVar.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zza() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbI)).booleanValue()) {
            this.zza.zza();
        }
        zzK("ended", new String[0]);
        zzJ();
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzb(String str, String str2) {
        zzK("error", "what", str, "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzc(String str, String str2) {
        zzK("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzd() {
        zzK("pause", new String[0]);
        zzJ();
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zze() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbI)).booleanValue()) {
            this.zza.zzb();
        }
        if (this.zzb.zzi() != null && !this.zzi) {
            boolean z10 = (this.zzb.zzi().getWindow().getAttributes().flags & 128) != 0;
            this.zzj = z10;
            if (!z10) {
                this.zzb.zzi().getWindow().addFlags(128);
                this.zzi = true;
            }
        }
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzf() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar != null && this.zzm == 0) {
            zzK("canplaythrough", "duration", String.valueOf(zzcapVar.zzc() / 1000.0f), "videoWidth", String.valueOf(this.zzg.zze()), "videoHeight", String.valueOf(this.zzg.zzd()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzg() {
        this.zzd.setVisibility(4);
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcat
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzp();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzh() {
        this.zza.zzb();
        h1.f19160i.post(new zzcau(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzi() {
        if (this.zzr && this.zzp != null && !zzL()) {
            this.zzq.setImageBitmap(this.zzp);
            this.zzq.invalidate();
            this.zzc.addView(this.zzq, new FrameLayout.LayoutParams(-1, -1));
            this.zzc.bringChildToFront(this.zzq);
        }
        this.zza.zza();
        this.zzm = this.zzl;
        h1.f19160i.post(new zzcav(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzj(int i10, int i11) {
        if (this.zzk) {
            zzbaj zzbajVar = zzbar.zzE;
            u uVar = u.d;
            int iMax = Math.max(i10 / ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue(), 1);
            int iMax2 = Math.max(i11 / ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue(), 1);
            Bitmap bitmap = this.zzp;
            if (bitmap != null && bitmap.getWidth() == iMax && this.zzp.getHeight() == iMax2) {
                return;
            }
            this.zzp = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.zzr = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcao
    public final void zzk() {
        if (this.zzh && zzL()) {
            this.zzc.removeView(this.zzq);
        }
        if (this.zzg == null || this.zzp == null) {
            return;
        }
        q qVar = q.B;
        qVar.f17166j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzg.getBitmap(this.zzp) != null) {
            this.zzr = true;
        }
        qVar.f17166j.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (x0.c()) {
            x0.a("Spinner frame grab took " + jElapsedRealtime2 + "ms");
        }
        if (jElapsedRealtime2 > this.zzf) {
            zzbza.zzj("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.zzk = false;
            this.zzp = null;
            zzbbj zzbbjVar = this.zze;
            if (zzbbjVar != null) {
                zzbbjVar.zzd("spinner_jank", Long.toString(jElapsedRealtime2));
            }
        }
    }

    public final Integer zzl() {
        zzcap zzcapVar = this.zzg;
        return zzcapVar != null ? zzcapVar.zzc : this.zzs;
    }

    public final void zzn() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        TextView textView = new TextView(zzcapVar.getContext());
        Resources resourcesZzd = q.B.f17163g.zzd();
        textView.setText(String.valueOf(resourcesZzd == null ? "AdMob - " : resourcesZzd.getString(R.string.watermark_label_prefix)).concat(this.zzg.zzj()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        this.zzc.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        this.zzc.bringChildToFront(textView);
    }

    public final void zzo() {
        this.zza.zza();
        zzcap zzcapVar = this.zzg;
        if (zzcapVar != null) {
            zzcapVar.zzt();
        }
        zzJ();
    }

    public final /* synthetic */ void zzp() {
        zzK("firstFrameRendered", new String[0]);
    }

    public final /* synthetic */ void zzq(boolean z10) {
        zzK("windowFocusChanged", "hasWindowFocus", String.valueOf(z10));
    }

    public final void zzr() {
        if (this.zzg == null) {
            return;
        }
        if (TextUtils.isEmpty(this.zzn)) {
            zzK("no_src", new String[0]);
        } else {
            this.zzg.zzB(this.zzn, this.zzo);
        }
    }

    public final void zzs() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzb.zzd(true);
        zzcapVar.zzn();
    }

    public final void zzt() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        long jZza = zzcapVar.zza();
        if (this.zzl == jZza || jZza <= 0) {
            return;
        }
        float f10 = jZza / 1000.0f;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue()) {
            q.B.f17166j.getClass();
            zzK("timeupdate", "time", String.valueOf(f10), "totalBytes", String.valueOf(this.zzg.zzh()), "qoeCachedBytes", String.valueOf(this.zzg.zzf()), "qoeLoadedBytes", String.valueOf(this.zzg.zzg()), "droppedFrames", String.valueOf(this.zzg.zzb()), "reportTime", String.valueOf(System.currentTimeMillis()));
        } else {
            zzK("timeupdate", "time", String.valueOf(f10));
        }
        this.zzl = jZza;
    }

    public final void zzu() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzo();
    }

    public final void zzv() {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzp();
    }

    public final void zzw(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzq(i10);
    }

    public final void zzx(MotionEvent motionEvent) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.dispatchTouchEvent(motionEvent);
    }

    public final void zzy(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzw(i10);
    }

    public final void zzz(int i10) {
        zzcap zzcapVar = this.zzg;
        if (zzcapVar == null) {
            return;
        }
        zzcapVar.zzx(i10);
    }
}
