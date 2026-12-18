package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahk implements zzaiy {
    private final List zza;

    public zzahk() {
        this(0);
    }

    public zzahk(int i10) {
        this.zza = zzfqk.zzo();
    }

    public zzahk(int i10, List list) {
        this.zza = list;
    }

    private final zzaio zzb(zzaix zzaixVar) {
        return new zzaio(zzd(zzaixVar));
    }

    private final zzajc zzc(zzaix zzaixVar) {
        return new zzajc(zzd(zzaixVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    private final List zzd(zzaix zzaixVar) {
        String str;
        int i10;
        zzen zzenVar = new zzen(zzaixVar.zzd);
        ArrayList arrayList = this.zza;
        while (zzenVar.zza() > 0) {
            int iZzk = zzenVar.zzk();
            int iZzc = zzenVar.zzc() + zzenVar.zzk();
            if (iZzk == 134) {
                arrayList = new ArrayList();
                int iZzk2 = zzenVar.zzk() & 31;
                for (int i11 = 0; i11 < iZzk2; i11++) {
                    String strZzx = zzenVar.zzx(3, zzfnh.zzc);
                    int iZzk3 = zzenVar.zzk();
                    boolean z10 = (iZzk3 & 128) != 0;
                    if (z10) {
                        i10 = iZzk3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bZzk = (byte) zzenVar.zzk();
                    zzenVar.zzG(1);
                    List listSingletonList = z10 ? Collections.singletonList((bZzk & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    zzad zzadVar = new zzad();
                    zzadVar.zzS(str);
                    zzadVar.zzK(strZzx);
                    zzadVar.zzu(i10);
                    zzadVar.zzI(listSingletonList);
                    arrayList.add(zzadVar.zzY());
                }
            }
            zzenVar.zzF(iZzc);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzaiy
    public final zzaja zza(int i10, zzaix zzaixVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new zzaie(new zzaib(zzaixVar.zzb));
            }
            if (i10 == 21) {
                return new zzaie(new zzahz());
            }
            if (i10 == 27) {
                return new zzaie(new zzahw(zzb(zzaixVar), false, false));
            }
            if (i10 == 36) {
                return new zzaie(new zzahy(zzb(zzaixVar)));
            }
            if (i10 == 89) {
                return new zzaie(new zzahm(zzaixVar.zzc));
            }
            if (i10 == 138) {
                return new zzaie(new zzahl(zzaixVar.zzb));
            }
            if (i10 == 172) {
                return new zzaie(new zzahg(zzaixVar.zzb));
            }
            if (i10 == 257) {
                return new zzain(new zzaid("application/vnd.dvb.ait"));
            }
            if (i10 != 128) {
                if (i10 != 129) {
                    if (i10 == 134) {
                        return new zzain(new zzaid("application/x-scte35"));
                    }
                    if (i10 != 135) {
                        switch (i10) {
                            case 15:
                                return new zzaie(new zzahj(false, zzaixVar.zzb));
                            case 16:
                                return new zzaie(new zzahs(zzc(zzaixVar)));
                            case 17:
                                return new zzaie(new zzaia(zzaixVar.zzb));
                            default:
                                return null;
                        }
                    }
                }
                return new zzaie(new zzahd(zzaixVar.zzb));
            }
        }
        return new zzaie(new zzahp(zzc(zzaixVar)));
    }
}
