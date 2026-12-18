package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqx {
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    private final boolean zzh;

    public zzqx(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z10;
        this.zze = z13;
        this.zzf = z15;
        this.zzh = zzbt.zzh(str2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    public static zzqx zzc(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        if (codecCapabilities != null) {
            int i10 = zzew.zza;
            if (codecCapabilities.isFeatureSupported("adaptive-playback")) {
                if (zzew.zza <= 22) {
                    String str4 = zzew.zzd;
                    z15 = (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) ? false : true;
                }
            }
        }
        return new zzqx(str, str2, str3, codecCapabilities, z10, z11, z12, z15, codecCapabilities != null && zzew.zza >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback"), z14 || (codecCapabilities != null && zzew.zza >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    private static Point zzi(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(zzew.zze(i10, widthAlignment) * widthAlignment, zzew.zze(i11, heightAlignment) * heightAlignment);
    }

    private final void zzj(String str) {
        String str2 = this.zza;
        String str3 = this.zzb;
        String str4 = zzew.zze;
        StringBuilder sbL = a.a.l("NoSupport [", str, "] [", str2, ", ");
        sbL.append(str3);
        sbL.append("] [");
        sbL.append(str4);
        sbL.append("]");
        zzee.zza("MediaCodecInfo", sbL.toString());
    }

    private static boolean zzk(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d) {
        Point pointZzi = zzi(videoCapabilities, i10, i11);
        int i12 = pointZzi.x;
        int i13 = pointZzi.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d));
    }

    private final boolean zzl(zzaf zzafVar, boolean z10) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pairZzb = zzrp.zzb(zzafVar);
        if (pairZzb == null) {
            return true;
        }
        int iIntValue = ((Integer) pairZzb.first).intValue();
        int iIntValue2 = ((Integer) pairZzb.second).intValue();
        int i10 = 8;
        if ("video/dolby-vision".equals(zzafVar.zzm)) {
            if ("video/avc".equals(this.zzb)) {
                iIntValue2 = 0;
                iIntValue = 8;
            } else if ("video/hevc".equals(this.zzb)) {
                iIntValue2 = 0;
                iIntValue = 2;
            }
        }
        if (!this.zzh && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzh = zzh();
        if (zzew.zza <= 23 && "video/x-vnd.on2.vp9".equals(this.zzb) && codecProfileLevelArrZzh.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
            if (iIntValue3 >= 180000000) {
                i10 = 1024;
            } else if (iIntValue3 >= 120000000) {
                i10 = 512;
            } else if (iIntValue3 >= 60000000) {
                i10 = 256;
            } else if (iIntValue3 >= 30000000) {
                i10 = 128;
            } else if (iIntValue3 >= 18000000) {
                i10 = 64;
            } else if (iIntValue3 >= 12000000) {
                i10 = 32;
            } else if (iIntValue3 >= 7200000) {
                i10 = 16;
            } else if (iIntValue3 < 3600000) {
                i10 = iIntValue3 >= 1800000 ? 4 : iIntValue3 >= 800000 ? 2 : 1;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i10;
            codecProfileLevelArrZzh = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArrZzh) {
            if (codecProfileLevel2.profile == iIntValue && (codecProfileLevel2.level >= iIntValue2 || !z10)) {
                if ("video/hevc".equals(this.zzb) && iIntValue == 2) {
                    String str = zzew.zzb;
                    if ("sailfish".equals(str) || "marlin".equals(str)) {
                    }
                }
                return true;
            }
        }
        zzj("codec.profileLevel, " + zzafVar.zzj + ", " + this.zzc);
        return false;
    }

    private final boolean zzm(zzaf zzafVar) {
        return this.zzb.equals(zzafVar.zzm) || this.zzb.equals(zzrp.zze(zzafVar));
    }

    public final String toString() {
        return this.zza;
    }

    public final Point zza(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzi(videoCapabilities, i10, i11);
    }

    public final zzhc zzb(zzaf zzafVar, zzaf zzafVar2) {
        int i10 = true != zzew.zzU(zzafVar.zzm, zzafVar2.zzm) ? 8 : 0;
        if (this.zzh) {
            if (zzafVar.zzu != zzafVar2.zzu) {
                i10 |= 1024;
            }
            if (!this.zze && (zzafVar.zzr != zzafVar2.zzr || zzafVar.zzs != zzafVar2.zzs)) {
                i10 |= 512;
            }
            if (!zzew.zzU(zzafVar.zzy, zzafVar2.zzy)) {
                i10 |= 2048;
            }
            String str = this.zza;
            if (zzew.zzd.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzafVar.zze(zzafVar2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new zzhc(this.zza, zzafVar, zzafVar2, true != zzafVar.zze(zzafVar2) ? 2 : 3, 0);
            }
        } else {
            if (zzafVar.zzz != zzafVar2.zzz) {
                i10 |= 4096;
            }
            if (zzafVar.zzA != zzafVar2.zzA) {
                i10 |= 8192;
            }
            if (zzafVar.zzB != zzafVar2.zzB) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.zzb)) {
                Pair pairZzb = zzrp.zzb(zzafVar);
                Pair pairZzb2 = zzrp.zzb(zzafVar2);
                if (pairZzb != null && pairZzb2 != null) {
                    int iIntValue = ((Integer) pairZzb.first).intValue();
                    int iIntValue2 = ((Integer) pairZzb2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new zzhc(this.zza, zzafVar, zzafVar2, 3, 0);
                    }
                }
            }
            if (!zzafVar.zze(zzafVar2)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(this.zzb)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new zzhc(this.zza, zzafVar, zzafVar2, 1, 0);
            }
        }
        return new zzhc(this.zza, zzafVar, zzafVar2, 0, i10);
    }

    public final boolean zzd(zzaf zzafVar) {
        return zzm(zzafVar) && zzl(zzafVar, false);
    }

    public final boolean zze(zzaf zzafVar) {
        String strB;
        int i10;
        String strB2;
        int i11;
        if (!zzm(zzafVar) || !zzl(zzafVar, true)) {
            return false;
        }
        if (this.zzh) {
            int i12 = zzafVar.zzr;
            if (i12 <= 0 || (i11 = zzafVar.zzs) <= 0) {
                return true;
            }
            if (zzew.zza >= 21) {
                return zzg(i12, i11, zzafVar.zzt);
            }
            boolean z10 = i12 * i11 <= zzrp.zza();
            if (!z10) {
                zzj(alldocumentreader.office.viewer.filereader.utils.d.c("legacyFrameSize, ", zzafVar.zzr, "x", zzafVar.zzs));
            }
            return z10;
        }
        int i13 = zzew.zza;
        if (i13 >= 21) {
            int i14 = zzafVar.zzA;
            if (i14 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
                if (codecCapabilities == null) {
                    strB2 = "sampleRate.caps";
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        strB2 = "sampleRate.aCaps";
                    } else if (!audioCapabilities.isSampleRateSupported(i14)) {
                        strB2 = alldocumentreader.office.viewer.filereader.utils.d.b("sampleRate.support, ", i14);
                    }
                }
                zzj(strB2);
                return false;
            }
            int i15 = zzafVar.zzz;
            if (i15 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
                if (codecCapabilities2 == null) {
                    strB = "channelCount.caps";
                } else {
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        strB = "channelCount.aCaps";
                    } else {
                        String str = this.zza;
                        String str2 = this.zzb;
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && ((i13 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                            if ("audio/ac3".equals(str2)) {
                                i10 = 6;
                            } else {
                                i10 = "audio/eac3".equals(str2) ? 16 : 30;
                            }
                            zzee.zze("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i10 + "]");
                            maxInputChannelCount = i10;
                        }
                        if (maxInputChannelCount < i15) {
                            strB = alldocumentreader.office.viewer.filereader.utils.d.b("channelCount.support, ", i15);
                        }
                    }
                }
                zzj(strB);
                return false;
            }
        }
        return true;
    }

    public final boolean zzf(zzaf zzafVar) {
        if (this.zzh) {
            return this.zze;
        }
        Pair pairZzb = zzrp.zzb(zzafVar);
        return pairZzb != null && ((Integer) pairZzb.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    public final boolean zzg(int i10, int i11, double d) {
        StringBuilder sb2;
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            string = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                string = "sizeAndRate.vCaps";
            } else {
                if (zzew.zza < 29) {
                    if (!zzk(videoCapabilities, i10, i11, d)) {
                        if (i10 < i11 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.zza) && "mcv5a".equals(zzew.zzb)) || !zzk(videoCapabilities, i11, i10, d))) {
                            sb2 = new StringBuilder("sizeAndRate.support, ");
                        } else {
                            StringBuilder sbJ = a.a.j("sizeAndRate.rotated, ", i10, "x", i11, "@");
                            sbJ.append(d);
                            String string2 = sbJ.toString();
                            String str = this.zza;
                            String str2 = this.zzb;
                            String str3 = zzew.zze;
                            StringBuilder sbL = a.a.l("AssumedSupport [", string2, "] [", str, ", ");
                            sbL.append(str2);
                            sbL.append("] [");
                            sbL.append(str3);
                            sbL.append("]");
                            zzee.zza("MediaCodecInfo", sbL.toString());
                        }
                    }
                    return true;
                }
                int iZza = zzqw.zza(videoCapabilities, i10, i11, d);
                if (iZza == 2) {
                    return true;
                }
                if (iZza != 1) {
                    if (!zzk(videoCapabilities, i10, i11, d)) {
                        if (i10 < i11) {
                        }
                        sb2 = new StringBuilder("sizeAndRate.support, ");
                    }
                    return true;
                }
                sb2 = new StringBuilder("sizeAndRate.cover, ");
                sb2.append(i10);
                sb2.append("x");
                sb2.append(i11);
                sb2.append("@");
                sb2.append(d);
                string = sb2.toString();
            }
        }
        zzj(string);
        return false;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzh() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }
}
