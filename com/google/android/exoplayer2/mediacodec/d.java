package com.google.android.exoplayer2.mediacodec;

import a.j;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.j0;
import ka.n;
import ka.z;
import w8.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6333c;
    public final MediaCodecInfo.CodecCapabilities d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6337h;

    public d(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12) {
        str.getClass();
        this.f6331a = str;
        this.f6332b = str2;
        this.f6333c = str3;
        this.d = codecCapabilities;
        this.f6336g = z10;
        this.f6334e = z11;
        this.f6335f = z12;
        this.f6337h = n.k(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i12 = z.f13456a;
        Point point = new Point((((i10 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i11 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
        int i13 = point.x;
        int i14 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i13, i14) : videoCapabilities.areSizeAndRateSupported(i13, i14, Math.floor(d));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    public static d g(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15;
        boolean z16;
        if (codecCapabilities == null) {
            z14 = false;
        } else {
            int i10 = z.f13456a;
            if (i10 >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
                if (i10 <= 22) {
                    String str4 = z.d;
                    if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                if (z16) {
                    z14 = false;
                } else {
                    z14 = true;
                }
            } else {
                z14 = false;
            }
        }
        if (codecCapabilities != null && (z.f13456a >= 21 && !codecCapabilities.isFeatureSupported("tunneled-playback"))) {
        }
        if (!z13) {
            if (codecCapabilities != null) {
                z15 = z.f13456a >= 21 && codecCapabilities.isFeatureSupported("secure-playback");
            }
        }
        return new d(str, str2, str3, codecCapabilities, z10, z14, z15);
    }

    public final g b(j0 j0Var, j0 j0Var2) {
        boolean z10 = false;
        int i10 = !z.a(j0Var.f6183l, j0Var2.f6183l) ? 8 : 0;
        if (this.f6337h) {
            if (j0Var.t != j0Var2.t) {
                i10 |= 1024;
            }
            if (!this.f6334e && (j0Var.f6188q != j0Var2.f6188q || j0Var.f6189r != j0Var2.f6189r)) {
                i10 |= 512;
            }
            if (!z.a(j0Var.x, j0Var2.x)) {
                i10 |= 2048;
            }
            if (z.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f6331a)) {
                z10 = true;
            }
            if (z10 && !j0Var.b(j0Var2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new g(this.f6331a, j0Var, j0Var2, j0Var.b(j0Var2) ? 3 : 2, 0);
            }
        } else {
            if (j0Var.f6194y != j0Var2.f6194y) {
                i10 |= 4096;
            }
            if (j0Var.f6195z != j0Var2.f6195z) {
                i10 |= 8192;
            }
            if (j0Var.A != j0Var2.A) {
                i10 |= 16384;
            }
            String str = this.f6332b;
            if (i10 == 0 && "audio/mp4a-latm".equals(str)) {
                Pair<Integer, Integer> pairD = MediaCodecUtil.d(j0Var);
                Pair<Integer, Integer> pairD2 = MediaCodecUtil.d(j0Var2);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new g(this.f6331a, j0Var, j0Var2, 3, 0);
                    }
                }
            }
            if (!j0Var.b(j0Var2)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new g(this.f6331a, j0Var, j0Var2, 1, 0);
            }
        }
        return new g(this.f6331a, j0Var, j0Var2, 0, i10);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:158:0x022a  */
    /* JADX WARN: Code duplicated, block: B:159:0x022c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0235  */
    /* JADX WARN: Code duplicated, block: B:165:0x026d  */
    /* JADX WARN: Code duplicated, block: B:167:0x027a  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0105 A[EDGE_INSN: B:82:0x0105->B:85:0x0133 BREAK  A[LOOP:0: B:77:0x00f9->B:83:0x0107]] */
    public final boolean c(j0 j0Var) {
        boolean z10;
        int i10;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int maxInputChannelCount;
        boolean z11;
        String strA;
        boolean z12;
        String strA2;
        int i11;
        Pair<Integer, Integer> pairD;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        String str = j0Var.f6183l;
        String str2 = this.f6332b;
        boolean z13 = true;
        if (!(str2.equals(str) || str2.equals(MediaCodecUtil.b(j0Var)))) {
            return false;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        int i12 = 16;
        boolean z14 = this.f6337h;
        String str3 = j0Var.f6180i;
        if (str3 != null && (pairD = MediaCodecUtil.d(j0Var)) != null) {
            int iIntValue = ((Integer) pairD.first).intValue();
            int iIntValue2 = ((Integer) pairD.second).intValue();
            int i13 = 2;
            if ("video/dolby-vision".equals(j0Var.f6183l)) {
                if ("video/avc".equals(str2)) {
                    iIntValue2 = 0;
                    iIntValue = 8;
                } else if ("video/hevc".equals(str2)) {
                    iIntValue2 = 0;
                    iIntValue = 2;
                }
            }
            if (!z14 && iIntValue != 42) {
                z10 = true;
                break;
            }
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            if (z.f13456a <= 23 && "video/x-vnd.on2.vp9".equals(str2) && codecProfileLevelArr.length == 0) {
                int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                if (iIntValue3 >= 180000000) {
                    i13 = 1024;
                } else if (iIntValue3 >= 120000000) {
                    i13 = 512;
                } else if (iIntValue3 >= 60000000) {
                    i13 = 256;
                } else if (iIntValue3 >= 30000000) {
                    i13 = 128;
                } else if (iIntValue3 >= 18000000) {
                    i13 = 64;
                } else if (iIntValue3 >= 12000000) {
                    i13 = 32;
                } else if (iIntValue3 >= 7200000) {
                    i13 = 16;
                } else if (iIntValue3 >= 3600000) {
                    i13 = 8;
                } else if (iIntValue3 >= 1800000) {
                    i13 = 4;
                } else if (iIntValue3 < 800000) {
                    i13 = 1;
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                codecProfileLevel.profile = 1;
                codecProfileLevel.level = i13;
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
            }
            int length = codecProfileLevelArr.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    int length2 = str3.length() + 22;
                    String str4 = this.f6333c;
                    StringBuilder sb2 = new StringBuilder(j.f(str4, length2));
                    sb2.append("codec.profileLevel, ");
                    sb2.append(str3);
                    sb2.append(", ");
                    sb2.append(str4);
                    f(sb2.toString());
                    z10 = false;
                    break;
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i14];
                if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                    z10 = true;
                    break;
                }
                i14++;
            }
        } else {
            z10 = true;
            break;
        }
        if (!z10) {
            return false;
        }
        if (z14) {
            int i15 = j0Var.f6188q;
            if (i15 > 0 && (i11 = j0Var.f6189r) > 0) {
                if (z.f13456a >= 21) {
                    return e(i15, i11, j0Var.f6190s);
                }
                z13 = i15 * i11 <= MediaCodecUtil.i();
                if (!z13) {
                    StringBuilder sb3 = new StringBuilder(40);
                    sb3.append("legacyFrameSize, ");
                    sb3.append(i15);
                    sb3.append("x");
                    sb3.append(i11);
                    f(sb3.toString());
                }
            }
            return z13;
        }
        int i16 = z.f13456a;
        if (i16 < 21) {
            return true;
        }
        int i17 = j0Var.f6195z;
        if (i17 == -1) {
            i10 = j0Var.f6194y;
            if (i10 == -1) {
                return true;
            }
            if (codecCapabilities == null) {
                strA = "channelCount.caps";
            } else {
                audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    strA = "channelCount.aCaps";
                } else {
                    maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i16 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                        if ("audio/ac3".equals(str2)) {
                            i12 = 6;
                        } else if (!"audio/eac3".equals(str2)) {
                            i12 = 30;
                        }
                        String str5 = this.f6331a;
                        StringBuilder sb4 = new StringBuilder(j.f(str5, 59));
                        sb4.append("AssumedMaxChannelAdjustment: ");
                        sb4.append(str5);
                        sb4.append(", [");
                        sb4.append(maxInputChannelCount);
                        sb4.append(" to ");
                        sb4.append(i12);
                        sb4.append("]");
                        Log.w("MediaCodecInfo", sb4.toString());
                        maxInputChannelCount = i12;
                    }
                    if (maxInputChannelCount < i10) {
                        strA = alldocumentreader.office.viewer.filereader.utils.d.a(33, "channelCount.support, ", i10);
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        return true;
                    }
                }
            }
            f(strA);
            z11 = false;
            if (z11) {
                return true;
            }
        } else {
            if (codecCapabilities == null) {
                strA2 = "sampleRate.caps";
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    strA2 = "sampleRate.aCaps";
                } else {
                    if (audioCapabilities2.isSampleRateSupported(i17)) {
                        z12 = true;
                    } else {
                        strA2 = alldocumentreader.office.viewer.filereader.utils.d.a(31, "sampleRate.support, ", i17);
                    }
                    if (z12) {
                        i10 = j0Var.f6194y;
                        if (i10 == -1) {
                            return true;
                        }
                        if (codecCapabilities == null) {
                            strA = "channelCount.caps";
                        } else {
                            audioCapabilities = codecCapabilities.getAudioCapabilities();
                            if (audioCapabilities == null) {
                                strA = "channelCount.aCaps";
                            } else {
                                maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                                if (maxInputChannelCount <= 1) {
                                    if ("audio/ac3".equals(str2)) {
                                        i12 = 6;
                                    } else if (!"audio/eac3".equals(str2)) {
                                        i12 = 30;
                                    }
                                    String str6 = this.f6331a;
                                    StringBuilder sb5 = new StringBuilder(j.f(str6, 59));
                                    sb5.append("AssumedMaxChannelAdjustment: ");
                                    sb5.append(str6);
                                    sb5.append(", [");
                                    sb5.append(maxInputChannelCount);
                                    sb5.append(" to ");
                                    sb5.append(i12);
                                    sb5.append("]");
                                    Log.w("MediaCodecInfo", sb5.toString());
                                    maxInputChannelCount = i12;
                                }
                                if (maxInputChannelCount < i10) {
                                    strA = alldocumentreader.office.viewer.filereader.utils.d.a(33, "channelCount.support, ", i10);
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    return true;
                                }
                            }
                        }
                        f(strA);
                        z11 = false;
                        if (z11) {
                            return true;
                        }
                    }
                }
            }
            f(strA2);
            z12 = false;
            if (z12) {
                i10 = j0Var.f6194y;
                if (i10 == -1) {
                    return true;
                }
                if (codecCapabilities == null) {
                    strA = "channelCount.caps";
                } else {
                    audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        strA = "channelCount.aCaps";
                    } else {
                        maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1) {
                            if ("audio/ac3".equals(str2)) {
                                i12 = 6;
                            } else if (!"audio/eac3".equals(str2)) {
                                i12 = 30;
                            }
                            String str7 = this.f6331a;
                            StringBuilder sb6 = new StringBuilder(j.f(str7, 59));
                            sb6.append("AssumedMaxChannelAdjustment: ");
                            sb6.append(str7);
                            sb6.append(", [");
                            sb6.append(maxInputChannelCount);
                            sb6.append(" to ");
                            sb6.append(i12);
                            sb6.append("]");
                            Log.w("MediaCodecInfo", sb6.toString());
                            maxInputChannelCount = i12;
                        }
                        if (maxInputChannelCount < i10) {
                            strA = alldocumentreader.office.viewer.filereader.utils.d.a(33, "channelCount.support, ", i10);
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            return true;
                        }
                    }
                }
                f(strA);
                z11 = false;
                if (z11) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d(j0 j0Var) {
        if (this.f6337h) {
            return this.f6334e;
        }
        Pair<Integer, Integer> pairD = MediaCodecUtil.d(j0Var);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    public final boolean e(int i10, int i11, double d) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            string = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities != null) {
                if (!a(videoCapabilities, i10, i11, d)) {
                    if (i10 < i11) {
                        String str = this.f6331a;
                        if ((("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(z.f13457b)) ? false : true) && a(videoCapabilities, i11, i10, d)) {
                            StringBuilder sb2 = new StringBuilder(69);
                            sb2.append("sizeAndRate.rotated, ");
                            sb2.append(i10);
                            sb2.append("x");
                            sb2.append(i11);
                            sb2.append("x");
                            sb2.append(d);
                            String string2 = sb2.toString();
                            String str2 = z.f13459e;
                            int iF = j.f(str, j.f(string2, 25));
                            String str3 = this.f6332b;
                            StringBuilder sbF = a.a.f(j.f(str2, j.f(str3, iF)), "AssumedSupport [", string2, "] [", str);
                            sbF.append(", ");
                            sbF.append(str3);
                            sbF.append("] [");
                            sbF.append(str2);
                            sbF.append("]");
                            Log.d("MediaCodecInfo", sbF.toString());
                        }
                    }
                    StringBuilder sb3 = new StringBuilder(69);
                    sb3.append("sizeAndRate.support, ");
                    sb3.append(i10);
                    sb3.append("x");
                    sb3.append(i11);
                    sb3.append("x");
                    sb3.append(d);
                    string = sb3.toString();
                }
                return true;
            }
            string = "sizeAndRate.vCaps";
        }
        f(string);
        return false;
    }

    public final void f(String str) {
        String str2 = z.f13459e;
        int iF = j.f(str, 20);
        String str3 = this.f6331a;
        int iF2 = j.f(str3, iF);
        String str4 = this.f6332b;
        StringBuilder sbF = a.a.f(j.f(str2, j.f(str4, iF2)), "NoSupport [", str, "] [", str3);
        sbF.append(", ");
        sbF.append(str4);
        sbF.append("] [");
        sbF.append(str2);
        sbF.append("]");
        Log.d("MediaCodecInfo", sbF.toString());
    }

    public final String toString() {
        return this.f6331a;
    }
}
