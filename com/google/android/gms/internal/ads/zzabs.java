package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzabs implements zzabk {
    public final zzfqk zza;
    private final int zzb;

    private zzabs(int i10, zzfqk zzfqkVar) {
        this.zzb = i10;
        this.zza = zzfqkVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static zzabs zzc(int i10, zzen zzenVar) {
        zzabk zzabtVar;
        String strConcat;
        int iZzi;
        String str;
        StringBuilder sb2;
        String str2;
        zzfqh zzfqhVar = new zzfqh();
        int iZzd = zzenVar.zzd();
        int i11 = -2;
        while (zzenVar.zza() > 8) {
            int iZzg = zzenVar.zzg();
            int iZzc = zzenVar.zzc() + zzenVar.zzg();
            zzenVar.zzE(iZzc);
            if (iZzg != 1414744396) {
                zzabt zzabtVar2 = null;
                switch (iZzg) {
                    case 1718776947:
                        if (i11 == 2) {
                            zzenVar.zzG(4);
                            int iZzg2 = zzenVar.zzg();
                            int iZzg3 = zzenVar.zzg();
                            zzenVar.zzG(4);
                            iZzi = zzenVar.zzg();
                            switch (iZzi) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                sb2 = new StringBuilder("Ignoring track with unsupported compression ");
                            } else {
                                zzad zzadVar = new zzad();
                                zzadVar.zzX(iZzg2);
                                zzadVar.zzF(iZzg3);
                                zzadVar.zzS(str2);
                                zzabtVar2 = new zzabt(zzadVar.zzY());
                            }
                            zzabtVar = zzabtVar2;
                        } else if (i11 != 1) {
                            strConcat = "Ignoring strf box for unsupported track type: ".concat(zzew.zzO(i11));
                            zzee.zze("StreamFormatChunk", strConcat);
                            zzabtVar = zzabtVar2;
                        } else {
                            iZzi = zzenVar.zzi();
                            if (iZzi == 1) {
                                str = "audio/raw";
                            } else if (iZzi == 85) {
                                str = "audio/mpeg";
                            } else if (iZzi == 255) {
                                str = "audio/mp4a-latm";
                            } else if (iZzi != 8192) {
                                str = iZzi != 8193 ? null : "audio/vnd.dts";
                            } else {
                                str = "audio/ac3";
                            }
                            if (str != null) {
                                int iZzi2 = zzenVar.zzi();
                                int iZzg4 = zzenVar.zzg();
                                zzenVar.zzG(6);
                                int iZzn = zzew.zzn(zzenVar.zzo());
                                int iZzi3 = zzenVar.zzi();
                                byte[] bArr = new byte[iZzi3];
                                zzenVar.zzB(bArr, 0, iZzi3);
                                zzad zzadVar2 = new zzad();
                                zzadVar2.zzS(str);
                                zzadVar2.zzw(iZzi2);
                                zzadVar2.zzT(iZzg4);
                                if ("audio/raw".equals(str) && iZzn != 0) {
                                    zzadVar2.zzN(iZzn);
                                }
                                if ("audio/mp4a-latm".equals(str) && iZzi3 > 0) {
                                    zzadVar2.zzI(zzfqk.zzp(bArr));
                                }
                                zzabtVar = new zzabt(zzadVar2.zzY());
                            } else {
                                sb2 = new StringBuilder("Ignoring track with unsupported format tag ");
                            }
                        }
                        sb2.append(iZzi);
                        strConcat = sb2.toString();
                        zzee.zze("StreamFormatChunk", strConcat);
                        zzabtVar = zzabtVar2;
                        break;
                    case 1751742049:
                        zzabtVar = zzabp.zzb(zzenVar);
                        break;
                    case 1752331379:
                        zzabtVar = zzabq.zzb(zzenVar);
                        break;
                    case 1852994675:
                        zzabtVar = zzabu.zzb(zzenVar);
                        break;
                    default:
                        zzabtVar = zzabtVar2;
                        break;
                }
            } else {
                zzabtVar = zzc(zzenVar.zzg(), zzenVar);
            }
            if (zzabtVar != null) {
                if (zzabtVar.zza() == 1752331379) {
                    int i12 = ((zzabq) zzabtVar).zza;
                    if (i12 == 1935960438) {
                        i11 = 2;
                    } else if (i12 == 1935963489) {
                        i11 = 1;
                    } else if (i12 != 1937012852) {
                        zzee.zze("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i12))));
                        i11 = -1;
                    } else {
                        i11 = 3;
                    }
                }
                zzfqhVar.zzf(zzabtVar);
            }
            zzenVar.zzF(iZzc);
            zzenVar.zzE(iZzd);
        }
        return new zzabs(i10, zzfqhVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzabk
    public final int zza() {
        return this.zzb;
    }

    public final zzabk zzb(Class cls) {
        zzfqk zzfqkVar = this.zza;
        int size = zzfqkVar.size();
        int i10 = 0;
        while (i10 < size) {
            zzabk zzabkVar = (zzabk) zzfqkVar.get(i10);
            i10++;
            if (zzabkVar.getClass() == cls) {
                return zzabkVar;
            }
        }
        return null;
    }
}
