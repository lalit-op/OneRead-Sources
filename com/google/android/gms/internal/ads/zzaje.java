package com.google.android.gms.internal.ads;

import a.j;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzaje implements zzajf {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.DOUBLE_WAVE, ShapeTypes.FLOW_CHART_CONNECTOR, ShapeTypes.FLOW_CHART_DISPLAY, ShapeTypes.GEAR_6, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzzx zzc;
    private final zzabb zzd;
    private final zzaji zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzen zzh;
    private final int zzi;
    private final zzaf zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzaje(zzzx zzzxVar, zzabb zzabbVar, zzaji zzajiVar) throws zzbu {
        this.zzc = zzzxVar;
        this.zzd = zzabbVar;
        this.zze = zzajiVar;
        int iMax = Math.max(1, zzajiVar.zzc / 10);
        this.zzi = iMax;
        zzen zzenVar = new zzen(zzajiVar.zzf);
        zzenVar.zzi();
        int iZzi = zzenVar.zzi();
        this.zzf = iZzi;
        int i10 = zzajiVar.zzb;
        int iD = j.d(zzajiVar.zzd - (i10 * 4), 8, zzajiVar.zze * i10, 1);
        if (iZzi != iD) {
            throw zzbu.zza("Expected frames per block: " + iD + "; got: " + iZzi, null);
        }
        int iZze = zzew.zze(iMax, iZzi);
        this.zzg = new byte[zzajiVar.zzd * iZze];
        this.zzh = new zzen((iZzi + iZzi) * i10 * iZze);
        int i11 = ((zzajiVar.zzc * zzajiVar.zzd) * 8) / iZzi;
        zzad zzadVar = new zzad();
        zzadVar.zzS("audio/raw");
        zzadVar.zzv(i11);
        zzadVar.zzO(i11);
        zzadVar.zzL((iMax + iMax) * i10);
        zzadVar.zzw(zzajiVar.zzb);
        zzadVar.zzT(zzajiVar.zzc);
        zzadVar.zzN(2);
        this.zzj = zzadVar.zzY();
    }

    private final int zzd(int i10) {
        int i11 = this.zze.zzb;
        return i10 / (i11 + i11);
    }

    private final int zze(int i10) {
        return (i10 + i10) * this.zze.zzb;
    }

    private final void zzf(int i10) {
        long jZzw = this.zzl + zzew.zzw(this.zzn, 1000000L, this.zze.zzc);
        int iZze = zze(i10);
        this.zzd.zzs(jZzw, 1, iZze, this.zzm - iZze, null);
        this.zzn += (long) i10;
        this.zzm -= iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzajf
    public final void zza(int i10, long j10) {
        this.zzc.zzN(new zzajl(this.zze, this.zzf, i10, j10));
        this.zzd.zzk(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzajf
    public final void zzb(long j10) {
        this.zzk = 0;
        this.zzl = j10;
        this.zzm = 0;
        this.zzn = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[LOOP:0: B:6:0x0022->B:12:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:4:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.google.android.gms.internal.ads.zzajf
    public final boolean zzc(com.google.android.gms.internal.ads.zzzv r21, long r22) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaje.zzc(com.google.android.gms.internal.ads.zzzv, long):boolean");
    }
}
