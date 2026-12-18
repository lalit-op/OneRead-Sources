package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
public final class zzrp {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap zzc = new HashMap();
    private static int zzd = -1;

    public static int zza() {
        int i10;
        int iMax = zzd;
        if (iMax == -1) {
            zzqx zzqxVarZzc = zzc("video/avc", false, false);
            if (zzqxVarZzc != null) {
                int iMax2 = 0;
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzqxVarZzc.zzh()) {
                    int i11 = codecProfileLevel.level;
                    if (i11 != 1 && i11 != 2) {
                        switch (i11) {
                            case 8:
                            case 16:
                            case 32:
                                i10 = 101376;
                                break;
                            case 64:
                                i10 = 202752;
                                break;
                            case 128:
                            case 256:
                                i10 = 414720;
                                break;
                            case 512:
                                i10 = 921600;
                                break;
                            case 1024:
                                i10 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i10 = 2097152;
                                break;
                            case 8192:
                                i10 = 2228224;
                                break;
                            case 16384:
                                i10 = 5652480;
                                break;
                            case Variant.VT_RESERVED /* 32768 */:
                            case 65536:
                                i10 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i10 = 35651584;
                                break;
                            default:
                                i10 = -1;
                                break;
                        }
                    } else {
                        i10 = 25344;
                    }
                    iMax2 = Math.max(i10, iMax2);
                }
                iMax = Math.max(iMax2, zzew.zza >= 21 ? 345600 : 172800);
            } else {
                iMax = 0;
            }
            zzd = iMax;
        }
        return iMax;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:142:0x0228  */
    /* JADX WARN: Code duplicated, block: B:179:0x029e A[Catch: NumberFormatException -> 0x02ad, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x02ad, blocks: (B:150:0x0239, B:152:0x024b, B:163:0x0267, B:179:0x029e), top: B:495:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:333:0x0500  */
    /* JADX WARN: Code duplicated, block: B:363:0x0569  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v186 int, still in use, count: 1, list:
  (r1v186 int) from 0x010e: SWITCH (r1v186 int)
 case 1567: goto B:109:0x01b2
 case 1568: goto B:105:0x01a3
 case 1569: goto B:102:0x0198
 case 1570: goto B:99:0x018d
 default: goto B:112:0x01bf A[RegionRef:SW:70]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair zzb(zzaf zzafVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        String strB;
        int i14;
        int i15;
        String strB2;
        String strValueOf;
        String str;
        int i16;
        Integer numValueOf;
        int i17;
        int i18;
        int i19;
        int i20;
        StringBuilder sb2;
        int i21;
        String string;
        int i22;
        int i23;
        String strValueOf2;
        String str2;
        Integer num;
        Integer numValueOf2;
        int i24;
        String str3 = zzafVar.zzj;
        if (str3 == null) {
            return null;
        }
        String[] strArrSplit = str3.split("\\.");
        int i25 = 2;
        if ("video/dolby-vision".equals(zzafVar.zzm)) {
            String str4 = zzafVar.zzj;
            if (strArrSplit.length < 3) {
                strValueOf2 = String.valueOf(str4);
                str2 = "Ignoring malformed Dolby Vision codec string: ";
            } else {
                Matcher matcher = zzb.matcher(strArrSplit[1]);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null) {
                        switch (strGroup) {
                            case "00":
                                num = 1;
                                break;
                            case "01":
                                num = 2;
                                break;
                            case "02":
                                num = 4;
                                break;
                            case "03":
                                num = 8;
                                break;
                            case "04":
                                num = 16;
                                break;
                            case "05":
                                num = 32;
                                break;
                            case "06":
                                num = 64;
                                break;
                            case "07":
                                num = 128;
                                break;
                            case "08":
                                num = 256;
                                break;
                            case "09":
                                num = 512;
                                break;
                            default:
                                num = null;
                                break;
                        }
                    } else {
                        num = null;
                    }
                    if (num == null) {
                        strValueOf2 = String.valueOf(strGroup);
                        str2 = "Unknown Dolby Vision profile string: ";
                    } else {
                        String str5 = strArrSplit[2];
                        if (str5 != null) {
                            switch (str5) {
                                case "01":
                                    numValueOf2 = 1;
                                    break;
                                case "02":
                                    numValueOf2 = 2;
                                    break;
                                case "03":
                                    numValueOf2 = 4;
                                    break;
                                case "04":
                                    numValueOf2 = 8;
                                    break;
                                case "05":
                                    numValueOf2 = 16;
                                    break;
                                case "06":
                                    numValueOf2 = 32;
                                    break;
                                case "07":
                                    numValueOf2 = 64;
                                    break;
                                case "08":
                                    numValueOf2 = 128;
                                    break;
                                case "09":
                                    numValueOf2 = 256;
                                    break;
                                default:
                                    switch (str5) {
                                        case 1567:
                                            if (!str5.equals("10")) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = 512;
                                            }
                                            break;
                                        case 1568:
                                            if (!str5.equals("11")) {
                                                numValueOf2 = null;
                                            } else {
                                                i24 = 1024;
                                                numValueOf2 = Integer.valueOf(i24);
                                            }
                                            break;
                                        case 1569:
                                            if (!str5.equals("12")) {
                                                numValueOf2 = null;
                                            } else {
                                                i24 = 2048;
                                                numValueOf2 = Integer.valueOf(i24);
                                            }
                                            break;
                                        case 1570:
                                            if (!str5.equals("13")) {
                                                numValueOf2 = null;
                                            } else {
                                                i24 = 4096;
                                                numValueOf2 = Integer.valueOf(i24);
                                            }
                                            break;
                                        default:
                                            numValueOf2 = null;
                                            break;
                                    }
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            return new Pair(num, numValueOf2);
                        }
                        strValueOf2 = String.valueOf(str5);
                        str2 = "Unknown Dolby Vision level string: ";
                    }
                } else {
                    strValueOf2 = String.valueOf(str4);
                    str2 = "Ignoring malformed Dolby Vision codec string: ";
                }
            }
            zzee.zze("MediaCodecUtil", str2.concat(strValueOf2));
            return null;
        }
        switch (strArrSplit[0]) {
            case "avc1":
            case "avc2":
                String str6 = zzafVar.zzj;
                int length = strArrSplit.length;
                if (length < 2) {
                    strB = "Ignoring malformed AVC codec string: ".concat(String.valueOf(str6));
                    zzee.zze("MediaCodecUtil", strB);
                } else {
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i10 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i11 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else if (length >= 3) {
                            i10 = Integer.parseInt(strArrSplit[1]);
                            i11 = Integer.parseInt(strArrSplit[2]);
                        } else {
                            zzee.zze("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str6);
                        }
                        if (i10 == 66) {
                            i12 = -1;
                            i25 = 1;
                        } else if (i10 == 77) {
                            i12 = -1;
                        } else if (i10 == 88) {
                            i12 = -1;
                            i25 = 4;
                        } else if (i10 == 100) {
                            i12 = -1;
                            i25 = 8;
                        } else if (i10 == 110) {
                            i12 = -1;
                            i25 = 16;
                        } else if (i10 == 122) {
                            i12 = -1;
                            i25 = 32;
                        } else if (i10 != 244) {
                            i12 = -1;
                            i25 = -1;
                        } else {
                            i12 = -1;
                            i25 = 64;
                        }
                        if (i25 == i12) {
                            strB = alldocumentreader.office.viewer.filereader.utils.d.b("Unknown AVC profile: ", i10);
                        } else {
                            switch (i11) {
                                case 10:
                                    i13 = 1;
                                    break;
                                case 11:
                                    i13 = 4;
                                    break;
                                case 12:
                                    i13 = 8;
                                    break;
                                case 13:
                                    i13 = 16;
                                    break;
                                default:
                                    switch (i11) {
                                        case 20:
                                            i13 = 32;
                                            break;
                                        case 21:
                                            i13 = 64;
                                            break;
                                        case 22:
                                            i13 = 128;
                                            break;
                                        default:
                                            switch (i11) {
                                                case 30:
                                                    i13 = 256;
                                                    break;
                                                case 31:
                                                    i13 = 512;
                                                    break;
                                                case 32:
                                                    i13 = 1024;
                                                    break;
                                                default:
                                                    switch (i11) {
                                                        case 40:
                                                            i13 = 2048;
                                                            break;
                                                        case 41:
                                                            i13 = 4096;
                                                            break;
                                                        case 42:
                                                            i13 = 8192;
                                                            break;
                                                        default:
                                                            switch (i11) {
                                                                case 50:
                                                                    i13 = 16384;
                                                                    break;
                                                                case 51:
                                                                    i13 = Variant.VT_RESERVED;
                                                                    break;
                                                                case 52:
                                                                    i13 = 65536;
                                                                    break;
                                                                default:
                                                                    i13 = -1;
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            if (i13 != -1) {
                                return new Pair(Integer.valueOf(i25), Integer.valueOf(i13));
                            }
                            strB = alldocumentreader.office.viewer.filereader.utils.d.b("Unknown AVC level: ", i11);
                        }
                    } catch (NumberFormatException unused) {
                        strB = "Ignoring malformed AVC codec string: ".concat(String.valueOf(str6));
                    }
                    zzee.zze("MediaCodecUtil", strB);
                }
                return null;
            case "vp09":
                int i26 = 2048;
                String str7 = zzafVar.zzj;
                if (strArrSplit.length < 3) {
                    strB2 = "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str7));
                } else {
                    try {
                        int i27 = Integer.parseInt(strArrSplit[1]);
                        int i28 = Integer.parseInt(strArrSplit[2]);
                        if (i27 == 0) {
                            i14 = 1;
                        } else if (i27 == 1) {
                            i14 = 2;
                        } else if (i27 != 2) {
                            i14 = i27 != 3 ? -1 : 8;
                        } else {
                            i14 = 4;
                        }
                        if (i14 == -1) {
                            strB2 = alldocumentreader.office.viewer.filereader.utils.d.b("Unknown VP9 profile: ", i27);
                        } else {
                            if (i28 == 10) {
                                i15 = -1;
                                i26 = 1;
                            } else if (i28 == 11) {
                                i15 = -1;
                                i26 = 2;
                            } else if (i28 == 20) {
                                i15 = -1;
                                i26 = 4;
                            } else if (i28 == 21) {
                                i15 = -1;
                                i26 = 8;
                            } else if (i28 == 30) {
                                i15 = -1;
                                i26 = 16;
                            } else if (i28 == 31) {
                                i15 = -1;
                                i26 = 32;
                            } else if (i28 == 40) {
                                i15 = -1;
                                i26 = 64;
                            } else if (i28 == 41) {
                                i15 = -1;
                                i26 = 128;
                            } else if (i28 == 50) {
                                i15 = -1;
                                i26 = 256;
                            } else if (i28 != 51) {
                                i15 = -1;
                                switch (i28) {
                                    case 60:
                                        break;
                                    case 61:
                                        i26 = 4096;
                                        break;
                                    case 62:
                                        i26 = 8192;
                                        break;
                                    default:
                                        i26 = -1;
                                        break;
                                }
                            } else {
                                i15 = -1;
                                i26 = 512;
                            }
                            if (i26 != i15) {
                                return new Pair(Integer.valueOf(i14), Integer.valueOf(i26));
                            }
                            strB2 = alldocumentreader.office.viewer.filereader.utils.d.b("Unknown VP9 level: ", i28);
                        }
                    } catch (NumberFormatException unused2) {
                        strB2 = "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str7));
                    }
                }
                zzee.zze("MediaCodecUtil", strB2);
                return null;
            case "hev1":
            case "hvc1":
                String str8 = zzafVar.zzj;
                if (strArrSplit.length < 4) {
                    strValueOf = String.valueOf(str8);
                    str = "Ignoring malformed HEVC codec string: ";
                } else {
                    Matcher matcher2 = zzb.matcher(strArrSplit[1]);
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        if ("1".equals(strGroup2)) {
                            i16 = 1;
                        } else if ("2".equals(strGroup2)) {
                            i16 = 2;
                        } else {
                            strValueOf = String.valueOf(strGroup2);
                            str = "Unknown HEVC profile string: ";
                        }
                        String str9 = strArrSplit[3];
                        if (str9 != null) {
                            switch (str9) {
                                case "L30":
                                    numValueOf = 1;
                                    break;
                                case "L60":
                                    numValueOf = 4;
                                    break;
                                case "L63":
                                    i17 = 16;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L90":
                                    i17 = 64;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L93":
                                    i17 = 256;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L120":
                                    i17 = 1024;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L123":
                                    i17 = 4096;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L150":
                                    i17 = 16384;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L153":
                                    i17 = 65536;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L156":
                                    i17 = 262144;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L180":
                                    i17 = 1048576;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L183":
                                    i17 = 4194304;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "L186":
                                    i17 = 16777216;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H30":
                                    numValueOf = 2;
                                    break;
                                case "H60":
                                    numValueOf = 8;
                                    break;
                                case "H63":
                                    numValueOf = 32;
                                    break;
                                case "H90":
                                    numValueOf = 128;
                                    break;
                                case "H93":
                                    numValueOf = 512;
                                    break;
                                case "H120":
                                    i17 = 2048;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H123":
                                    numValueOf = 8192;
                                    break;
                                case "H150":
                                    i17 = Variant.VT_RESERVED;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H153":
                                    i17 = 131072;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H156":
                                    i17 = 524288;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H180":
                                    i17 = 2097152;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H183":
                                    i17 = 8388608;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                case "H186":
                                    i17 = 33554432;
                                    numValueOf = Integer.valueOf(i17);
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return new Pair(Integer.valueOf(i16), numValueOf);
                        }
                        strValueOf = String.valueOf(str9);
                        str = "Unknown HEVC level string: ";
                    } else {
                        strValueOf = String.valueOf(str8);
                        str = "Ignoring malformed HEVC codec string: ";
                    }
                }
                zzee.zze("MediaCodecUtil", str.concat(strValueOf));
                return null;
            case "av01":
                String str10 = zzafVar.zzj;
                zzq zzqVar = zzafVar.zzy;
                if (strArrSplit.length < 4) {
                    string = "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str10));
                } else {
                    try {
                        int i29 = Integer.parseInt(strArrSplit[1]);
                        int i30 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i31 = Integer.parseInt(strArrSplit[3]);
                        if (i29 != 0) {
                            sb2 = new StringBuilder("Unknown AV1 profile: ");
                            sb2.append(i29);
                        } else {
                            if (i31 == 8) {
                                i18 = 1;
                            } else if (i31 != 10) {
                                sb2 = new StringBuilder("Unknown AV1 bit depth: ");
                                sb2.append(i31);
                            } else {
                                i18 = (zzqVar == null || !(zzqVar.zzf != null || (i21 = zzqVar.zze) == 7 || i21 == 6)) ? 2 : 4096;
                            }
                            switch (i30) {
                                case 0:
                                    i19 = -1;
                                    i20 = 1;
                                    break;
                                case 1:
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 2:
                                    i19 = -1;
                                    i20 = 4;
                                    break;
                                case 3:
                                    i19 = -1;
                                    i20 = 8;
                                    break;
                                case 4:
                                    i19 = -1;
                                    i20 = 16;
                                    break;
                                case 5:
                                    i19 = -1;
                                    i20 = 32;
                                    break;
                                case 6:
                                    i19 = -1;
                                    i20 = 64;
                                    break;
                                case 7:
                                    i19 = -1;
                                    i20 = 128;
                                    break;
                                case 8:
                                    i19 = -1;
                                    i20 = 256;
                                    break;
                                case 9:
                                    i19 = -1;
                                    i20 = 512;
                                    break;
                                case 10:
                                    i19 = -1;
                                    i20 = 1024;
                                    break;
                                case 11:
                                    i19 = -1;
                                    i20 = 2048;
                                    break;
                                case 12:
                                    i19 = -1;
                                    i20 = 4096;
                                    break;
                                case 13:
                                    i19 = -1;
                                    i20 = 8192;
                                    break;
                                case 14:
                                    i25 = 16384;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 15:
                                    i25 = Variant.VT_RESERVED;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 16:
                                    i25 = 65536;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 17:
                                    i25 = 131072;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 18:
                                    i25 = 262144;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 19:
                                    i25 = 524288;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 20:
                                    i25 = 1048576;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 21:
                                    i25 = 2097152;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 22:
                                    i25 = 4194304;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                case 23:
                                    i25 = 8388608;
                                    i19 = -1;
                                    i20 = i25;
                                    break;
                                default:
                                    i19 = -1;
                                    i20 = -1;
                                    break;
                            }
                            if (i20 != i19) {
                                return new Pair(Integer.valueOf(i18), Integer.valueOf(i20));
                            }
                            sb2 = new StringBuilder("Unknown AV1 level: ");
                            sb2.append(i30);
                        }
                        string = sb2.toString();
                    } catch (NumberFormatException unused3) {
                        string = "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str10));
                    }
                }
                zzee.zze("MediaCodecUtil", string);
                return null;
            case "mp4a":
                String str11 = zzafVar.zzj;
                if (strArrSplit.length != 3) {
                    zzee.zze("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str11)));
                } else {
                    try {
                        if ("audio/mp4a-latm".equals(zzbt.zzd(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i32 = Integer.parseInt(strArrSplit[2]);
                            if (i32 != 17) {
                                if (i32 == 20) {
                                    i23 = -1;
                                    i22 = 20;
                                } else if (i32 == 23) {
                                    i22 = 23;
                                } else if (i32 == 29) {
                                    i22 = 29;
                                } else if (i32 == 39) {
                                    i22 = 39;
                                } else if (i32 != 42) {
                                    switch (i32) {
                                        case 1:
                                            i23 = -1;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i23 = -1;
                                            i22 = 2;
                                            break;
                                        case 3:
                                            i23 = -1;
                                            i22 = 3;
                                            break;
                                        case 4:
                                            i23 = -1;
                                            i22 = 4;
                                            break;
                                        case 5:
                                            i23 = -1;
                                            i22 = 5;
                                            break;
                                        case 6:
                                            i23 = -1;
                                            i22 = 6;
                                            break;
                                        default:
                                            i23 = -1;
                                            i22 = -1;
                                            break;
                                    }
                                } else {
                                    i22 = 42;
                                }
                                if (i22 != i23) {
                                    return new Pair(Integer.valueOf(i22), 0);
                                }
                            } else {
                                i22 = 17;
                            }
                            i23 = -1;
                            if (i22 != i23) {
                                return new Pair(Integer.valueOf(i22), 0);
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        zzee.zze("MediaCodecUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str11)));
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static zzqx zzc(String str, boolean z10, boolean z11) {
        List listZzf = zzf(str, false, false);
        if (listZzf.isEmpty()) {
            return null;
        }
        return (zzqx) listZzf.get(0);
    }

    public static zzqx zzd() {
        return zzc("audio/raw", false, false);
    }

    public static String zze(zzaf zzafVar) {
        Pair pairZzb;
        if ("audio/eac3-joc".equals(zzafVar.zzm)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(zzafVar.zzm) || (pairZzb = zzb(zzafVar)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairZzb.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    public static synchronized List zzf(String str, boolean z10, boolean z11) {
        zzrh zzrhVar = new zzrh(str, z10, z11);
        HashMap map = zzc;
        List list = (List) map.get(zzrhVar);
        if (list != null) {
            return list;
        }
        int i10 = zzew.zza;
        ArrayList arrayListZzh = zzh(zzrhVar, i10 >= 21 ? new zzrn(z10, z11) : new zzrm(null));
        if (z10 && arrayListZzh.isEmpty() && i10 >= 21 && i10 <= 23) {
            arrayListZzh = zzh(zzrhVar, new zzrm(null));
            if (!arrayListZzh.isEmpty()) {
                zzee.zze("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((zzqx) arrayListZzh.get(0)).zza);
            }
        }
        if ("audio/raw".equals(str)) {
            if (i10 < 26 && zzew.zzb.equals("R9") && arrayListZzh.size() == 1 && ((zzqx) arrayListZzh.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListZzh.add(zzqx.zzc("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            zzi(arrayListZzh, new zzro() { // from class: com.google.android.gms.internal.ads.zzrf
                @Override // com.google.android.gms.internal.ads.zzro
                public final int zza(Object obj) {
                    int i11 = zzrp.zza;
                    String str2 = ((zzqx) obj).zza;
                    if (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) {
                        return 1;
                    }
                    return (zzew.zza >= 26 || !str2.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
                }
            });
        }
        if (i10 < 21 && arrayListZzh.size() > 1) {
            String str2 = ((zzqx) arrayListZzh.get(0)).zza;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                zzi(arrayListZzh, new zzro() { // from class: com.google.android.gms.internal.ads.zzrg
                    @Override // com.google.android.gms.internal.ads.zzro
                    public final int zza(Object obj) {
                        int i11 = zzrp.zza;
                        return ((zzqx) obj).zza.startsWith("OMX.google") ? 1 : 0;
                    }
                });
            }
        }
        if (i10 < 32 && arrayListZzh.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzqx) arrayListZzh.get(0)).zza)) {
            arrayListZzh.add((zzqx) arrayListZzh.remove(0));
        }
        zzfqk zzfqkVarZzm = zzfqk.zzm(arrayListZzh);
        map.put(zzrhVar, zzfqkVarZzm);
        return zzfqkVarZzm;
    }

    public static List zzg(List list, final zzaf zzafVar) {
        ArrayList arrayList = new ArrayList(list);
        zzi(arrayList, new zzro() { // from class: com.google.android.gms.internal.ads.zzrd
            @Override // com.google.android.gms.internal.ads.zzro
            public final int zza(Object obj) {
                zzaf zzafVar2 = zzafVar;
                int i10 = zzrp.zza;
                return ((zzqx) obj).zzd(zzafVar2) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018d A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0195 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a0 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01a8 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3 A[EDGE_INSN: B:113:0x01b3->B:114:0x01b4 BREAK  A[LOOP:1: B:82:0x0146->B:86:0x0151]] */
    /* JADX WARN: Code duplicated, block: B:117:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cd A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:125:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e7 A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x0201 A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0206 A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0216 A[Catch: Exception -> 0x029e, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0228  */
    /* JADX WARN: Code duplicated, block: B:146:0x022b A[Catch: Exception -> 0x029e, TRY_LEAVE, TryCatch #1 {Exception -> 0x029e, blocks: (B:115:0x01b6, B:121:0x01cd, B:127:0x01e1, B:129:0x01e7, B:134:0x01f9, B:136:0x0201, B:146:0x022b, B:137:0x0206, B:139:0x0216, B:141:0x021e, B:130:0x01ee), top: B:187:0x01b6 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0235  */
    /* JADX WARN: Code duplicated, block: B:157:0x0265  */
    /* JADX WARN: Code duplicated, block: B:159:0x0271 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x02b0 A[Catch: Exception -> 0x02ff, TRY_ENTER, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x02d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:71:0x011c A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0151 A[Catch: Exception -> 0x02ff, LOOP:1: B:82:0x0146->B:86:0x0151, LOOP_END, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x015c A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0164 A[EDGE_INSN: B:91:0x0164->B:114:0x01b4 BREAK  A[LOOP:1: B:82:0x0146->B:86:0x0151]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0167 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x016f A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x017a A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0182 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:3:0x0008, B:5:0x001c, B:7:0x0026, B:10:0x0034, B:14:0x0042, B:18:0x004c, B:20:0x0054, B:22:0x005c, B:24:0x0064, B:26:0x006c, B:28:0x0074, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:38:0x009a, B:40:0x00a4, B:42:0x00ac, B:44:0x00b4, B:46:0x00bc, B:48:0x00c4, B:50:0x00cc, B:52:0x00d4, B:56:0x00e2, B:58:0x00ea, B:60:0x00f2, B:62:0x00fc, B:64:0x0104, B:66:0x010a, B:68:0x0112, B:71:0x011c, B:73:0x0124, B:77:0x0130, B:79:0x0138, B:81:0x0140, B:83:0x0148, B:172:0x02a8, B:175:0x02b0, B:177:0x02b6, B:178:0x02d0, B:179:0x02f3, B:86:0x0151, B:87:0x0154, B:89:0x015c, B:92:0x0167, B:94:0x016f, B:97:0x017a, B:99:0x0182, B:102:0x018d, B:104:0x0195, B:107:0x01a0, B:109:0x01a8), top: B:185:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    private static ArrayList zzh(zzrh zzrhVar, zzrk zzrkVar) throws zzrj {
        String[] supportedTypes;
        int length;
        int i10;
        String str;
        String str2;
        String str3;
        int i11;
        int i12;
        String str4;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean zZzd;
        boolean zZzc;
        boolean zZzd2;
        boolean zZzc2;
        int i13;
        boolean zIsHardwareAccelerated;
        boolean zZzj;
        String strZza;
        boolean zIsVendor;
        zzrh zzrhVar2 = zzrhVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str5 = zzrhVar2.zza;
            int iZza = zzrkVar.zza();
            boolean zZze = zzrkVar.zze();
            int i14 = 0;
            while (i14 < iZza) {
                MediaCodecInfo mediaCodecInfoZzb = zzrkVar.zzb(i14);
                int i15 = zzew.zza;
                if (i15 < 29 || !mediaCodecInfoZzb.isAlias()) {
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || ((!zZze && name.endsWith(".secure")) || (i15 < 21 && ("CIPAACDecoder".equals(name) || "CIPMP3Decoder".equals(name) || "CIPVorbisDecoder".equals(name) || "CIPAMRNBDecoder".equals(name) || "AACDecoder".equals(name) || "MP3Decoder".equals(name))))) {
                        i11 = i14;
                        i12 = iZza;
                        str4 = str5;
                    } else if (i15 < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(zzew.zzc))) {
                        String str6 = zzew.zzb;
                        if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                            i11 = i14;
                            i12 = iZza;
                            str4 = str5;
                        } else if (i15 > 19) {
                            if (i15 > 19) {
                                supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                                length = supportedTypes.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 >= length) {
                                        if (!str5.equals("video/dolby-vision")) {
                                            if (!str5.equals("audio/alac")) {
                                                if (!str5.equals("audio/flac")) {
                                                    if (!str5.equals("audio/ac3")) {
                                                        str = null;
                                                        break;
                                                    }
                                                    str = null;
                                                    break;
                                                }
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                            if ("OMX.RTK.video.decoder".equals(name)) {
                                            }
                                            str = "video/dv_hevc";
                                            break;
                                        }
                                        str = "video/hevcdv";
                                        break;
                                    }
                                    str = supportedTypes[i10];
                                    if (str.equalsIgnoreCase(str5)) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                }
                                if (str != null) {
                                    capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                    zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                    zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzc) {
                                        if (zZzd) {
                                            zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                            zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                            if (zzrhVar2.zzb) {
                                                if (zZzd2) {
                                                    zZzd2 = true;
                                                    i13 = zzew.zza;
                                                    if (i13 >= 29) {
                                                        zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                    } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                        zIsHardwareAccelerated = false;
                                                    } else {
                                                        zIsHardwareAccelerated = true;
                                                    }
                                                    zZzj = zzj(mediaCodecInfoZzb, str5);
                                                    if (i13 >= 29) {
                                                        zIsVendor = mediaCodecInfoZzb.isVendor();
                                                    } else {
                                                        strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                        if (strZza.startsWith("omx.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = false;
                                                        }
                                                    }
                                                    if (!zZze) {
                                                        if (!zZze) {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            if (!zZze) {
                                                                continue;
                                                            }
                                                        } else if (zzrhVar2.zzb) {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            if (!zZze) {
                                                                continue;
                                                            }
                                                        } else {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                        }
                                                    } else if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    i11 = i14;
                                    i12 = iZza;
                                    str4 = str5;
                                } else {
                                    i11 = i14;
                                    i12 = iZza;
                                    str4 = str5;
                                }
                            } else {
                                supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                                length = supportedTypes.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 >= length) {
                                        if (!str5.equals("video/dolby-vision")) {
                                            if (!str5.equals("audio/alac")) {
                                                if (!str5.equals("audio/flac")) {
                                                    if (!str5.equals("audio/ac3")) {
                                                        str = null;
                                                        break;
                                                    }
                                                    str = null;
                                                    break;
                                                }
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                            if ("OMX.RTK.video.decoder".equals(name)) {
                                            }
                                            str = "video/dv_hevc";
                                            break;
                                        }
                                        str = "video/hevcdv";
                                        break;
                                    }
                                    str = supportedTypes[i10];
                                    if (str.equalsIgnoreCase(str5)) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                }
                                if (str != null) {
                                    capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                    zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                    zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzc) {
                                        if (!zZzc) {
                                            zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                            zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                            if (zzrhVar2.zzb) {
                                                if (!zZzc2) {
                                                    i13 = zzew.zza;
                                                    if (i13 >= 29) {
                                                        zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                    } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                        zIsHardwareAccelerated = true;
                                                    } else {
                                                        zIsHardwareAccelerated = false;
                                                    }
                                                    zZzj = zzj(mediaCodecInfoZzb, str5);
                                                    if (i13 >= 29) {
                                                        zIsVendor = mediaCodecInfoZzb.isVendor();
                                                    } else {
                                                        strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                        if (strZza.startsWith("omx.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = false;
                                                        }
                                                    }
                                                    if (!zZze) {
                                                        if (!zZze) {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            if (!zZze) {
                                                                continue;
                                                            }
                                                        } else if (zzrhVar2.zzb) {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                        } else {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            if (!zZze) {
                                                                continue;
                                                            }
                                                        }
                                                    } else if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else if (zZzd2) {
                                                zZzd2 = true;
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (zZzd) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    i11 = i14;
                                    i12 = iZza;
                                    str4 = str5;
                                } else {
                                    i11 = i14;
                                    i12 = iZza;
                                    str4 = str5;
                                }
                            }
                        } else if (i15 > 19) {
                            supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                            length = supportedTypes.length;
                            i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("audio/alac")) {
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/flac")) {
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/ac3")) {
                                            str = null;
                                            break;
                                        }
                                        str = null;
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str = "video/dv_hevc";
                                        break;
                                    }
                                    str = "video/hevcdv";
                                    break;
                                }
                                str = supportedTypes[i10];
                                if (str.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                            if (str != null) {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzrhVar2.zzc) {
                                    if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zZzd) {
                                    zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzb) {
                                        if (!zZzc2) {
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd2) {
                                        zZzd2 = true;
                                        i13 = zzew.zza;
                                        if (i13 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (i13 >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzrhVar2.zzb) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            } else {
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            }
                        } else {
                            supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                            length = supportedTypes.length;
                            i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("audio/alac")) {
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/flac")) {
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/ac3")) {
                                            str = null;
                                            break;
                                        }
                                        str = null;
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str = "video/dv_hevc";
                                        break;
                                    }
                                    str = "video/hevcdv";
                                    break;
                                }
                                str = supportedTypes[i10];
                                if (str.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                            if (str != null) {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzrhVar2.zzc) {
                                    if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zZzd) {
                                    zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzb) {
                                        if (!zZzc2) {
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd2) {
                                        zZzd2 = true;
                                        i13 = zzew.zza;
                                        if (i13 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (i13 >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzrhVar2.zzb) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            } else {
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            }
                        }
                    } else if (i15 > 19 && "OMX.SEC.vp8.dec".equals(name) && "samsung".equals(zzew.zzc)) {
                        String str7 = zzew.zzb;
                        if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                            i11 = i14;
                            i12 = iZza;
                            str4 = str5;
                        } else if (i15 > 19) {
                            supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                            length = supportedTypes.length;
                            i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("audio/alac")) {
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/flac")) {
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/ac3")) {
                                            str = null;
                                            break;
                                        }
                                        str = null;
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str = "video/dv_hevc";
                                        break;
                                    }
                                    str = "video/hevcdv";
                                    break;
                                }
                                str = supportedTypes[i10];
                                if (str.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                            if (str != null) {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzrhVar2.zzc) {
                                    if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zZzd) {
                                    zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzb) {
                                        if (!zZzc2) {
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd2) {
                                        zZzd2 = true;
                                        i13 = zzew.zza;
                                        if (i13 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (i13 >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzrhVar2.zzb) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            } else {
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            }
                        } else {
                            supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                            length = supportedTypes.length;
                            i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("audio/alac")) {
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str = null;
                                                    break;
                                                }
                                                str = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/flac")) {
                                            if (!str5.equals("audio/ac3")) {
                                                str = null;
                                                break;
                                            }
                                            str = null;
                                            break;
                                        }
                                        if (!str5.equals("audio/ac3")) {
                                            str = null;
                                            break;
                                        }
                                        str = null;
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str = "video/dv_hevc";
                                        break;
                                    }
                                    str = "video/hevcdv";
                                    break;
                                }
                                str = supportedTypes[i10];
                                if (str.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                            if (str != null) {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzrhVar2.zzc) {
                                    if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (!zZze) {
                                                    if (!zZze) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    } else if (zzrhVar2.zzb) {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                    } else {
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        if (!zZze) {
                                                            continue;
                                                        }
                                                    }
                                                } else if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zZzd) {
                                    zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzb) {
                                        if (!zZzc2) {
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd2) {
                                        zZzd2 = true;
                                        i13 = zzew.zza;
                                        if (i13 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (i13 >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzrhVar2.zzb) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            } else {
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            }
                        }
                    } else if ((i15 > 19 && zzew.zzb.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(name)) || (i15 <= 23 && "audio/eac3-joc".equals(str5) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name))) {
                        i11 = i14;
                        i12 = iZza;
                        str4 = str5;
                    } else {
                        supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        length = supportedTypes.length;
                        i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                if (!str5.equals("video/dolby-vision")) {
                                    if (!str5.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                        str = "audio/x-lg-alac";
                                        break;
                                    }
                                    if (!str5.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                        str = "audio/x-lg-flac";
                                        break;
                                    }
                                    if (!str5.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                        str = "audio/lg-ac3";
                                        break;
                                    }
                                    str = null;
                                    break;
                                }
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if ("OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str = null;
                                        break;
                                    }
                                    str = "video/dv_hevc";
                                    break;
                                }
                                str = "video/hevcdv";
                                break;
                            }
                            str = supportedTypes[i10];
                            if (str.equalsIgnoreCase(str5)) {
                                break;
                            }
                            i10++;
                        }
                        if (str != null) {
                            try {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str);
                                zZzd = zzrkVar.zzd("tunneled-playback", str, capabilitiesForType);
                                zZzc = zzrkVar.zzc("tunneled-playback", str, capabilitiesForType);
                                if (zzrhVar2.zzc) {
                                    if (!zZzc) {
                                        zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                        zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                        if (zzrhVar2.zzb) {
                                            if (!zZzc2) {
                                                i13 = zzew.zza;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                                } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                zZzj = zzj(mediaCodecInfoZzb, str5);
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoZzb.isVendor();
                                                } else {
                                                    strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                    if (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = true;
                                                    }
                                                }
                                                if (!zZze && zzrhVar2.zzb == zZzd2) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else if (!zZze) {
                                                    try {
                                                        if (zzrhVar2.zzb) {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            try {
                                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                str3 = name;
                                                                if (zzew.zza <= 23) {
                                                                }
                                                                zzee.zzb("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                                throw e;
                                                            }
                                                        } else {
                                                            str2 = str;
                                                            i11 = i14;
                                                            i12 = iZza;
                                                            str4 = str5;
                                                            if (!zZze && zZzd2) {
                                                                StringBuilder sb2 = new StringBuilder();
                                                                try {
                                                                    sb2.append(name);
                                                                    sb2.append(".secure");
                                                                    str3 = name;
                                                                    try {
                                                                        arrayList.add(zzqx.zzc(sb2.toString(), str4, str2, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, true));
                                                                        return arrayList;
                                                                    } catch (Exception e10) {
                                                                        e = e10;
                                                                        if (zzew.zza <= 23) {
                                                                        }
                                                                        zzee.zzb("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                                        throw e;
                                                                    }
                                                                } catch (Exception e11) {
                                                                    e = e11;
                                                                    str3 = name;
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        str2 = str;
                                                        i11 = i14;
                                                        i12 = iZza;
                                                        str4 = str5;
                                                        str3 = name;
                                                        if (zzew.zza <= 23 || arrayList.isEmpty()) {
                                                            zzee.zzb("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                            throw e;
                                                        }
                                                        zzee.zzb("MediaCodecUtil", "Skipping codec " + str3 + " (failed to query capabilities)");
                                                        i14 = i11 + 1;
                                                        zzrhVar2 = zzrhVar;
                                                        iZza = i12;
                                                        str5 = str4;
                                                    }
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zZzd2) {
                                            zZzd2 = true;
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zZzd) {
                                    zZzd2 = zzrkVar.zzd("secure-playback", str, capabilitiesForType);
                                    zZzc2 = zzrkVar.zzc("secure-playback", str, capabilitiesForType);
                                    if (zzrhVar2.zzb) {
                                        if (!zZzc2) {
                                            i13 = zzew.zza;
                                            if (i13 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            } else if (zzj(mediaCodecInfoZzb, str5)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            zZzj = zzj(mediaCodecInfoZzb, str5);
                                            if (i13 >= 29) {
                                                zIsVendor = mediaCodecInfoZzb.isVendor();
                                            } else {
                                                strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zIsVendor = false;
                                                } else {
                                                    zIsVendor = false;
                                                }
                                            }
                                            if (!zZze) {
                                                if (!zZze) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                } else if (zzrhVar2.zzb) {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                                } else {
                                                    str2 = str;
                                                    i11 = i14;
                                                    i12 = iZza;
                                                    str4 = str5;
                                                    if (!zZze) {
                                                        continue;
                                                    }
                                                }
                                            } else if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zZzd2) {
                                        zZzd2 = true;
                                        i13 = zzew.zza;
                                        if (i13 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                        } else if (zzj(mediaCodecInfoZzb, str5)) {
                                            zIsHardwareAccelerated = true;
                                        } else {
                                            zIsHardwareAccelerated = false;
                                        }
                                        zZzj = zzj(mediaCodecInfoZzb, str5);
                                        if (i13 >= 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            strZza = zzfnb.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.")) {
                                                zIsVendor = false;
                                            } else {
                                                zIsVendor = false;
                                            }
                                        }
                                        if (!zZze) {
                                            if (!zZze) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            } else if (zzrhVar2.zzb) {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                            } else {
                                                str2 = str;
                                                i11 = i14;
                                                i12 = iZza;
                                                str4 = str5;
                                                if (!zZze) {
                                                    continue;
                                                }
                                            }
                                        } else if (!zZze) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        } else if (zzrhVar2.zzb) {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            arrayList.add(zzqx.zzc(name, str5, str, capabilitiesForType, zIsHardwareAccelerated, zZzj, zIsVendor, false, false));
                                        } else {
                                            str2 = str;
                                            i11 = i14;
                                            i12 = iZza;
                                            str4 = str5;
                                            if (!zZze) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            } catch (Exception e13) {
                                e = e13;
                                str2 = str;
                                str3 = name;
                                i11 = i14;
                                i12 = iZza;
                                str4 = str5;
                            }
                        } else {
                            i11 = i14;
                            i12 = iZza;
                            str4 = str5;
                        }
                    }
                } else {
                    i11 = i14;
                    i12 = iZza;
                    str4 = str5;
                }
                i14 = i11 + 1;
                zzrhVar2 = zzrhVar;
                iZza = i12;
                str5 = str4;
            }
            return arrayList;
        } catch (Exception e14) {
            throw new zzrj(e14, null);
        }
    }

    private static void zzi(List list, final zzro zzroVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzre
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                zzro zzroVar2 = zzroVar;
                int i10 = zzrp.zza;
                return zzroVar2.zza(obj2) - zzroVar2.zza(obj);
            }
        });
    }

    private static boolean zzj(MediaCodecInfo mediaCodecInfo, String str) {
        if (zzew.zza >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzbt.zzg(str)) {
            return true;
        }
        String strZza = zzfnb.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }
}
