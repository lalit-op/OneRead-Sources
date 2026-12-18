package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import va.q;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccb extends zzcap implements TextureView.SurfaceTextureListener, zzcaz {
    private final zzcbj zzd;
    private final zzcbk zze;
    private final zzcbi zzf;
    private zzcao zzg;
    private Surface zzh;
    private zzcba zzi;
    private String zzj;
    private String[] zzk;
    private boolean zzl;
    private int zzm;
    private zzcbh zzn;
    private final boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private float zzt;

    public zzccb(Context context, zzcbk zzcbkVar, zzcbj zzcbjVar, boolean z10, boolean z11, zzcbi zzcbiVar, Integer num) {
        super(context, num);
        this.zzm = 1;
        this.zzd = zzcbjVar;
        this.zze = zzcbkVar;
        this.zzo = z10;
        this.zzf = zzcbiVar;
        setSurfaceTextureListener(this);
        zzcbkVar.zza(this);
    }

    private static String zzS(String str, Exception exc) {
        return str + PackagingURIHelper.FORWARD_SLASH_STRING + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    private final void zzT() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzO(true);
        }
    }

    private final void zzU() {
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbw
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzH();
            }
        });
        zzn();
        this.zze.zzb();
        if (this.zzq) {
            zzp();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[LOOP:0: B:35:0x009b->B:37:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab A[EDGE_INSN: B:45:0x00ab->B:38:0x00ab BREAK  A[LOOP:0: B:35:0x009b->B:37:0x00a0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    private final void zzV(boolean z10) {
        Uri[] uriArr;
        int i10;
        String[] strArr;
        int iZzt;
        zzccu zzccuVarZzp;
        String strConcat;
        String strZzE;
        ByteBuffer byteBufferZzk;
        boolean zZzl;
        String strZzi;
        zzcba zzcbaVarZza;
        zzcba zzcbaVar = this.zzi;
        if ((zzcbaVar != null && !z10) || this.zzj == null || this.zzh == null) {
            return;
        }
        if (!z10) {
            if (this.zzj.startsWith("cache:")) {
                zzccuVarZzp = this.zzd.zzp(this.zzj);
                if (zzccuVarZzp instanceof zzcdd) {
                    zzcbaVarZza = ((zzcdd) zzccuVarZzp).zza();
                    this.zzi = zzcbaVarZza;
                    if (!zzcbaVarZza.zzT()) {
                        strConcat = "Precached video player has been released.";
                    }
                } else if (zzccuVarZzp instanceof zzcda) {
                    zzcda zzcdaVar = (zzcda) zzccuVarZzp;
                    strZzE = zzE();
                    byteBufferZzk = zzcdaVar.zzk();
                    zZzl = zzcdaVar.zzl();
                    strZzi = zzcdaVar.zzi();
                    if (strZzi == null) {
                        strConcat = "Stream cache URL is null.";
                    } else {
                        zzcba zzcbaVarZzD = zzD();
                        this.zzi = zzcbaVarZzD;
                        zzcbaVarZzD.zzF(new Uri[]{Uri.parse(strZzi)}, strZzE, byteBufferZzk, zZzl);
                    }
                } else {
                    strConcat = "Stream cache miss: ".concat(String.valueOf(this.zzj));
                }
            } else {
                this.zzi = zzD();
                String strZzE2 = zzE();
                uriArr = new Uri[this.zzk.length];
                i10 = 0;
                while (true) {
                    strArr = this.zzk;
                    if (i10 < strArr.length) {
                        break;
                    }
                    uriArr[i10] = Uri.parse(strArr[i10]);
                    i10++;
                }
                this.zzi.zzE(uriArr, strZzE2);
            }
            this.zzi.zzK(this);
            zzY(this.zzh, false);
            if (this.zzi.zzT()) {
                iZzt = this.zzi.zzt();
                this.zzm = iZzt;
                if (iZzt == 3) {
                    zzU();
                    return;
                }
                return;
            }
            return;
        }
        if (zzac()) {
            zzcbaVar.zzS();
            zzX();
            if (this.zzj.startsWith("cache:")) {
                zzccuVarZzp = this.zzd.zzp(this.zzj);
                if (zzccuVarZzp instanceof zzcdd) {
                    zzcbaVarZza = ((zzcdd) zzccuVarZzp).zza();
                    this.zzi = zzcbaVarZza;
                    if (!zzcbaVarZza.zzT()) {
                        strConcat = "Precached video player has been released.";
                    }
                } else if (zzccuVarZzp instanceof zzcda) {
                    zzcda zzcdaVar2 = (zzcda) zzccuVarZzp;
                    strZzE = zzE();
                    byteBufferZzk = zzcdaVar2.zzk();
                    zZzl = zzcdaVar2.zzl();
                    strZzi = zzcdaVar2.zzi();
                    if (strZzi == null) {
                        strConcat = "Stream cache URL is null.";
                    } else {
                        zzcba zzcbaVarZzD2 = zzD();
                        this.zzi = zzcbaVarZzD2;
                        zzcbaVarZzD2.zzF(new Uri[]{Uri.parse(strZzi)}, strZzE, byteBufferZzk, zZzl);
                    }
                } else {
                    strConcat = "Stream cache miss: ".concat(String.valueOf(this.zzj));
                }
            } else {
                this.zzi = zzD();
                String strZzE3 = zzE();
                uriArr = new Uri[this.zzk.length];
                i10 = 0;
                while (true) {
                    strArr = this.zzk;
                    if (i10 < strArr.length) {
                        break;
                        break;
                    } else {
                        uriArr[i10] = Uri.parse(strArr[i10]);
                        i10++;
                    }
                }
                this.zzi.zzE(uriArr, strZzE3);
            }
            this.zzi.zzK(this);
            zzY(this.zzh, false);
            if (this.zzi.zzT()) {
                iZzt = this.zzi.zzt();
                this.zzm = iZzt;
                if (iZzt == 3) {
                    zzU();
                    return;
                }
                return;
            }
            return;
        }
        strConcat = "No valid ExoPlayerAdapter exists when switch source.";
        zzbza.zzj(strConcat);
    }

    private final void zzW() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzO(false);
        }
    }

    private final void zzX() {
        if (this.zzi != null) {
            zzY(null, true);
            zzcba zzcbaVar = this.zzi;
            if (zzcbaVar != null) {
                zzcbaVar.zzK(null);
                this.zzi.zzG();
                this.zzi = null;
            }
            this.zzm = 1;
            this.zzl = false;
            this.zzp = false;
            this.zzq = false;
        }
    }

    private final void zzY(Surface surface, boolean z10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar == null) {
            zzbza.zzj("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzcbaVar.zzQ(surface, z10);
        } catch (IOException e4) {
            zzbza.zzk("", e4);
        }
    }

    private final void zzZ() {
        zzaa(this.zzr, this.zzs);
    }

    private final void zzaa(int i10, int i11) {
        float f10 = i11 > 0 ? i10 / i11 : 1.0f;
        if (this.zzt != f10) {
            this.zzt = f10;
            requestLayout();
        }
    }

    private final boolean zzab() {
        return zzac() && this.zzm != 1;
    }

    private final boolean zzac() {
        zzcba zzcbaVar = this.zzi;
        return (zzcbaVar == null || !zzcbaVar.zzT() || this.zzl) ? false : true;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f10 = this.zzt;
        if (f10 != 0.0f && this.zzn == null) {
            float f11 = measuredWidth;
            float f12 = f11 / measuredHeight;
            if (f10 > f12) {
                measuredHeight = (int) (f11 / f10);
            }
            if (f10 < f12) {
                measuredWidth = (int) (measuredHeight * f10);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcbh zzcbhVar = this.zzn;
        if (zzcbhVar != null) {
            zzcbhVar.zzc(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (this.zzo) {
            zzcbh zzcbhVar = new zzcbh(getContext());
            this.zzn = zzcbhVar;
            zzcbhVar.zzd(surfaceTexture, i10, i11);
            this.zzn.start();
            SurfaceTexture surfaceTextureZzb = this.zzn.zzb();
            if (surfaceTextureZzb != null) {
                surfaceTexture = surfaceTextureZzb;
            } else {
                this.zzn.zze();
                this.zzn = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzh = surface;
        if (this.zzi == null) {
            zzV(false);
        } else {
            zzY(surface, true);
            if (!this.zzf.zza) {
                zzT();
            }
        }
        if (this.zzr == 0 || this.zzs == 0) {
            zzaa(i10, i11);
        } else {
            zzZ();
        }
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbv
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzL();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzo();
        zzcbh zzcbhVar = this.zzn;
        if (zzcbhVar != null) {
            zzcbhVar.zze();
            this.zzn = null;
        }
        if (this.zzi != null) {
            zzW();
            Surface surface = this.zzh;
            if (surface != null) {
                surface.release();
            }
            this.zzh = null;
            zzY(null, true);
        }
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbz
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzM();
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i10, final int i11) {
        zzcbh zzcbhVar = this.zzn;
        if (zzcbhVar != null) {
            zzcbhVar.zzc(i10, i11);
        }
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbp
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzN(i10, i11);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zze.zzf(this);
        this.zza.zza(surfaceTexture, this.zzg);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i10) {
        x0.a("AdExoPlayerView3 window visibility changed to " + i10);
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcby
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzP(i10);
            }
        });
        super.onWindowVisibilityChanged(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzA(int i10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzP(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzB(String str, String[] strArr) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.zzk = new String[]{str};
        } else {
            this.zzk = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.zzj;
        boolean z10 = this.zzf.zzl && str2 != null && !str.equals(str2) && this.zzm == 4;
        this.zzj = str;
        zzV(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzC(int i10, int i11) {
        this.zzr = i10;
        this.zzs = i11;
        zzZ();
    }

    public final zzcba zzD() {
        zzcdv zzcdvVar = new zzcdv(this.zzd.getContext(), this.zzf, this.zzd);
        zzbza.zzi("ExoPlayerAdapter initialized.");
        return zzcdvVar;
    }

    public final String zzE() {
        return q.B.f17160c.t(this.zzd.getContext(), this.zzd.zzn().zza);
    }

    public final /* synthetic */ void zzF(String str) {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzb("ExoPlayerAdapter error", str);
        }
    }

    public final /* synthetic */ void zzG() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zza();
        }
    }

    public final /* synthetic */ void zzH() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzf();
        }
    }

    public final /* synthetic */ void zzI(boolean z10, long j10) {
        this.zzd.zzv(z10, j10);
    }

    public final /* synthetic */ void zzJ(String str) {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzc("ExoPlayerAdapter exception", str);
        }
    }

    public final /* synthetic */ void zzK() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzg();
        }
    }

    public final /* synthetic */ void zzL() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzh();
        }
    }

    public final /* synthetic */ void zzM() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzi();
        }
    }

    public final /* synthetic */ void zzN(int i10, int i11) {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzj(i10, i11);
        }
    }

    public final /* synthetic */ void zzO() {
        float fZza = this.zzb.zza();
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar == null) {
            zzbza.zzj("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzcbaVar.zzR(fZza, false);
        } catch (IOException e4) {
            zzbza.zzk("", e4);
        }
    }

    public final /* synthetic */ void zzP(int i10) {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.onWindowVisibilityChanged(i10);
        }
    }

    public final /* synthetic */ void zzQ() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zzd();
        }
    }

    public final /* synthetic */ void zzR() {
        zzcao zzcaoVar = this.zzg;
        if (zzcaoVar != null) {
            zzcaoVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final int zza() {
        if (zzab()) {
            return (int) this.zzi.zzy();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final int zzb() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            return zzcbaVar.zzr();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final int zzc() {
        if (zzab()) {
            return (int) this.zzi.zzz();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final int zzd() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final int zze() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final long zzf() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            return zzcbaVar.zzx();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final long zzg() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            return zzcbaVar.zzA();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final long zzh() {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            return zzcbaVar.zzB();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzi(final boolean z10, final long j10) {
        if (this.zzd != null) {
            zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbx
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzI(z10, j10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final String zzj() {
        return "ExoPlayer/2".concat(true != this.zzo ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzk(String str, Exception exc) {
        final String strZzS = zzS(str, exc);
        zzbza.zzj("ExoPlayerAdapter error: ".concat(strZzS));
        this.zzl = true;
        if (this.zzf.zza) {
            zzW();
        }
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbo
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzF(strZzS);
            }
        });
        q.B.f17163g.zzt(exc, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzl(String str, Exception exc) {
        final String strZzS = zzS("onLoadException", exc);
        zzbza.zzj("ExoPlayerAdapter exception: ".concat(strZzS));
        q.B.f17163g.zzt(exc, "AdExoPlayerView.onException");
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbr
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzJ(strZzS);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzm(int i10) {
        if (this.zzm != i10) {
            this.zzm = i10;
            if (i10 == 3) {
                zzU();
                return;
            }
            if (i10 != 4) {
                return;
            }
            if (this.zzf.zza) {
                zzW();
            }
            this.zze.zze();
            this.zzb.zzc();
            h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbu
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzG();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap, com.google.android.gms.internal.ads.zzcbm
    public final void zzn() {
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbs
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzO();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzo() {
        if (zzab()) {
            if (this.zzf.zza) {
                zzW();
            }
            this.zzi.zzN(false);
            this.zze.zze();
            this.zzb.zzc();
            h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbt
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzQ();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzp() {
        if (!zzab()) {
            this.zzq = true;
            return;
        }
        if (this.zzf.zza) {
            zzT();
        }
        this.zzi.zzN(true);
        this.zze.zzc();
        this.zzb.zzb();
        this.zza.zzb();
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcbq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzR();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzq(int i10) {
        if (zzab()) {
            this.zzi.zzH(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzr(zzcao zzcaoVar) {
        this.zzg = zzcaoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzs(String str) {
        if (str != null) {
            zzB(str, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzt() {
        if (zzac()) {
            this.zzi.zzS();
            zzX();
        }
        this.zze.zze();
        this.zzb.zzc();
        this.zze.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzu(float f10, float f11) {
        zzcbh zzcbhVar = this.zzn;
        if (zzcbhVar != null) {
            zzcbhVar.zzf(f10, f11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaz
    public final void zzv() {
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcca
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzK();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzw(int i10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzI(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzx(int i10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzJ(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzy(int i10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzL(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcap
    public final void zzz(int i10) {
        zzcba zzcbaVar = this.zzi;
        if (zzcbaVar != null) {
            zzcbaVar.zzM(i10);
        }
    }
}
