package com.google.android.exoplayer2.mediacodec;

import a.j;
import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import ka.n;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f6311a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<b, List<com.google.android.exoplayer2.mediacodec.d>> f6312b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f6313c = -1;

    public static class DecoderQueryException extends Exception {
        public DecoderQueryException(Throwable th2, a aVar) {
            super("Failed to query underlying media codecs", th2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6316c;

        public b(String str, boolean z10, boolean z11) {
            this.f6314a = str;
            this.f6315b = z10;
            this.f6316c = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f6314a, bVar.f6314a) && this.f6315b == bVar.f6315b && this.f6316c == bVar.f6316c;
        }

        public final int hashCode() {
            return ((j.g(this.f6314a, 31, 31) + (this.f6315b ? 1231 : 1237)) * 31) + (this.f6316c ? 1231 : 1237);
        }
    }

    public interface c {
        MediaCodecInfo a(int i10);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    public static final class d implements c {
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final MediaCodecInfo a(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean e() {
            return false;
        }
    }

    public static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaCodecInfo[] f6318b;

        public e(boolean z10, boolean z11) {
            this.f6317a = (z10 || z11) ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final MediaCodecInfo a(int i10) {
            if (this.f6318b == null) {
                this.f6318b = new MediaCodecList(this.f6317a).getCodecInfos();
            }
            return this.f6318b[i10];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final int d() {
            if (this.f6318b == null) {
                this.f6318b = new MediaCodecList(this.f6317a).getCodecInfos();
            }
            return this.f6318b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.c
        public final boolean e() {
            return true;
        }
    }

    public interface f<T> {
        int d(T t);
    }

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (z.f13456a < 26 && z.f13457b.equals("R9") && arrayList.size() == 1 && ((com.google.android.exoplayer2.mediacodec.d) arrayList.get(0)).f6331a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(com.google.android.exoplayer2.mediacodec.d.g("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new j9.j(new a5.c(6)));
        }
        int i10 = z.f13456a;
        if (i10 < 21 && arrayList.size() > 1) {
            String str2 = ((com.google.android.exoplayer2.mediacodec.d) arrayList.get(0)).f6331a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new j9.j(new h8.b(9)));
            }
        }
        if (i10 >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((com.google.android.exoplayer2.mediacodec.d) arrayList.get(0)).f6331a)) {
            return;
        }
        arrayList.add((com.google.android.exoplayer2.mediacodec.d) arrayList.remove(0));
    }

    public static String b(j0 j0Var) {
        Pair<Integer, Integer> pairD;
        if ("audio/eac3-joc".equals(j0Var.f6183l)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(j0Var.f6183l) || (pairD = d(j0Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairD.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:144:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0206 A[PHI: r0 r2
  0x0206: PHI (r0v36 java.lang.String) = (r0v34 java.lang.String), (r0v39 java.lang.String) binds: [B:164:0x0204, B:82:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x0206: PHI (r2v126 java.lang.String) = (r2v125 java.lang.String), (r2v128 java.lang.String) binds: [B:164:0x0204, B:82:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[PHI: r0
  0x0050: PHI (r0v43 java.lang.String) = (r0v41 java.lang.String), (r0v46 java.lang.String) binds: [B:16:0x004e, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:201:0x0276  */
    /* JADX WARN: Code duplicated, block: B:266:0x0356 A[PHI: r1
  0x0356: PHI (r1v110 java.lang.String) = (r1v101 java.lang.String), (r1v113 java.lang.String) binds: [B:265:0x0354, B:208:0x028b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:307:0x03e9 A[Catch: NumberFormatException -> 0x03f9, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x03f9, blocks: (B:277:0x037f, B:279:0x0393, B:291:0x03b1, B:307:0x03e9), top: B:627:0x037f }] */
    /* JADX WARN: Code duplicated, block: B:443:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:473:0x0627  */
    /* JADX WARN: Code duplicated, block: B:482:0x0653 A[PHI: r1 r3
  0x0653: PHI (r1v71 java.lang.String) = (r1v63 java.lang.String), (r1v67 java.lang.String), (r1v69 java.lang.String), (r1v74 java.lang.String) binds: [B:481:0x0651, B:476:0x0634, B:324:0x0442, B:318:0x0420] A[DONT_GENERATE, DONT_INLINE]
  0x0653: PHI (r3v174 java.lang.String) = (r3v60 java.lang.String), (r3v64 java.lang.String), (r3v54 java.lang.String), (r3v54 java.lang.String) binds: [B:481:0x0651, B:476:0x0634, B:324:0x0442, B:318:0x0420] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:557:0x0782 A[PHI: r1
  0x0782: PHI (r1v58 java.lang.String) = (r1v42 java.lang.String), (r1v61 java.lang.String) binds: [B:556:0x0780, B:489:0x066f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:620:0x088e A[PHI: r0
  0x088e: PHI (r0v15 java.lang.String) = (r0v1 java.lang.String), (r0v18 java.lang.String) binds: [B:619:0x088c, B:564:0x079e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:635:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x010c  */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x022f, code lost:
    
        if (r2.equals("vp09") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0232, code lost:
    
        r2 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x023a, code lost:
    
        if (r2.equals("mp4a") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x023d, code lost:
    
        r2 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0245, code lost:
    
        if (r2.equals("hvc1") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0248, code lost:
    
        r2 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0250, code lost:
    
        if (r2.equals("hev1") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0253, code lost:
    
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x025b, code lost:
    
        if (r2.equals("avc2") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x025e, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0266, code lost:
    
        if (r2.equals("avc1") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0269, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0271, code lost:
    
        if (r2.equals("av01") != true) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0274, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0276, code lost:
    
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0277, code lost:
    
        switch(r2) {
            case 0: goto L561;
            case 1: goto L486;
            case 2: goto L486;
            case 3: goto L315;
            case 4: goto L315;
            case 5: goto L270;
            case 6: goto L205;
            default: goto L203;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x047b, code lost:
    
        if (r1.equals("L186") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x047f, code lost:
    
        r3 = 25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0489, code lost:
    
        if (r1.equals("L183") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x048d, code lost:
    
        r3 = 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0497, code lost:
    
        if (r1.equals("L180") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x049b, code lost:
    
        r3 = 23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x04a5, code lost:
    
        if (r1.equals("L156") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x04a9, code lost:
    
        r3 = 22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x04b3, code lost:
    
        if (r1.equals("L153") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x04b7, code lost:
    
        r3 = 21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x04c1, code lost:
    
        if (r1.equals("L150") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x04c5, code lost:
    
        r3 = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x04cf, code lost:
    
        if (r1.equals("L123") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x04d3, code lost:
    
        r3 = 19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x04dd, code lost:
    
        if (r1.equals("L120") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x04e1, code lost:
    
        r3 = 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x04eb, code lost:
    
        if (r1.equals("H186") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x04ef, code lost:
    
        r3 = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x04f9, code lost:
    
        if (r1.equals("H183") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x04fd, code lost:
    
        r3 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0507, code lost:
    
        if (r1.equals("H180") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x050b, code lost:
    
        r3 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0515, code lost:
    
        if (r1.equals("H156") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0519, code lost:
    
        r3 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0523, code lost:
    
        if (r1.equals("H153") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0527, code lost:
    
        r3 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0531, code lost:
    
        if (r1.equals("H150") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0535, code lost:
    
        r3 = 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x053f, code lost:
    
        if (r1.equals("H123") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0543, code lost:
    
        r3 = 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x054d, code lost:
    
        if (r1.equals("H120") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0551, code lost:
    
        r3 = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x055b, code lost:
    
        if (r1.equals("L93") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x055f, code lost:
    
        r3 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0569, code lost:
    
        if (r1.equals("L90") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x056d, code lost:
    
        r3 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0577, code lost:
    
        if (r1.equals("L63") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x057a, code lost:
    
        r3 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0582, code lost:
    
        if (r1.equals("L60") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0585, code lost:
    
        r3 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x058d, code lost:
    
        if (r1.equals("L30") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0590, code lost:
    
        r3 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0598, code lost:
    
        if (r1.equals("H93") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x059b, code lost:
    
        r3 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x05a3, code lost:
    
        if (r1.equals("H90") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x05a6, code lost:
    
        r3 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x05ae, code lost:
    
        if (r1.equals("H63") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x05b1, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x05b9, code lost:
    
        if (r1.equals("H60") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x05bc, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x05c4, code lost:
    
        if (r1.equals("H30") != true) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x05c7, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x05c9, code lost:
    
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x05ca, code lost:
    
        switch(r3) {
            case 0: goto L472;
            case 1: goto L471;
            case 2: goto L469;
            case 3: goto L468;
            case 4: goto L467;
            case 5: goto L466;
            case 6: goto L465;
            case 7: goto L464;
            case 8: goto L463;
            case 9: goto L462;
            case 10: goto L461;
            case 11: goto L460;
            case 12: goto L459;
            case 13: goto L458;
            case 14: goto L457;
            case 15: goto L456;
            case 16: goto L455;
            case 17: goto L454;
            case 18: goto L453;
            case 19: goto L452;
            case 20: goto L451;
            case 21: goto L450;
            case 22: goto L449;
            case 23: goto L448;
            case 24: goto L447;
            case 25: goto L446;
            default: goto L473;
        };
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v118 int, still in use, count: 1, list:
  (r1v118 int) from 0x012e: SWITCH (r1v118 int)
 case 1537: goto B:124:0x0189
 case 1538: goto B:120:0x0180
 case 1539: goto B:116:0x0177
 case 1540: goto B:112:0x016e
 case 1541: goto B:108:0x0163
 case 1542: goto B:104:0x0158
 case 1543: goto B:100:0x014d
 case 1544: goto B:96:0x0142
 case 1545: goto B:92:0x0136
 default: goto B:90:0x0131 A[RegionRef:SW:89]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v118 int, still in use, count: 1, list:
  (r1v118 int) from 0x012e: SWITCH (r1v118 int)
 case 1537: goto B:124:0x0189
 case 1538: goto B:120:0x0180
 case 1539: goto B:116:0x0177
 case 1540: goto B:112:0x016e
 case 1541: goto B:108:0x0163
 case 1542: goto B:104:0x0158
 case 1543: goto B:100:0x014d
 case 1544: goto B:96:0x0142
 case 1545: goto B:92:0x0136
 default: goto B:90:0x0131 A[RegionRef:SW:89]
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> d(com.google.android.exoplayer2.j0 r17) {
        /*
            Method dump skipped, instruction units count: 2656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.d(com.google.android.exoplayer2.j0):android.util.Pair");
    }

    public static synchronized List<com.google.android.exoplayer2.mediacodec.d> e(String str, boolean z10, boolean z11) {
        b bVar = new b(str, z10, z11);
        HashMap<b, List<com.google.android.exoplayer2.mediacodec.d>> map = f6312b;
        List<com.google.android.exoplayer2.mediacodec.d> list = map.get(bVar);
        if (list != null) {
            return list;
        }
        int i10 = z.f13456a;
        ArrayList<com.google.android.exoplayer2.mediacodec.d> arrayListF = f(bVar, i10 >= 21 ? new e(z10, z11) : new d());
        if (z10 && arrayListF.isEmpty() && 21 <= i10 && i10 <= 23) {
            arrayListF = f(bVar, new d());
            if (!arrayListF.isEmpty()) {
                String str2 = arrayListF.get(0).f6331a;
                StringBuilder sb2 = new StringBuilder(str.length() + 63 + String.valueOf(str2).length());
                sb2.append("MediaCodecList API didn't list secure decoder for: ");
                sb2.append(str);
                sb2.append(". Assuming: ");
                sb2.append(str2);
                Log.w("MediaCodecUtil", sb2.toString());
            }
        }
        a(str, arrayListF);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListF);
        map.put(bVar, immutableListCopyOf);
        return immutableListCopyOf;
    }

    public static ArrayList<com.google.android.exoplayer2.mediacodec.d> f(b bVar, c cVar) throws DecoderQueryException {
        String strC;
        String str;
        String str2;
        int i10;
        boolean z10;
        boolean z11;
        boolean zIsHardwareAccelerated;
        boolean zIsVendor;
        b bVar2 = bVar;
        try {
            ArrayList<com.google.android.exoplayer2.mediacodec.d> arrayList = new ArrayList<>();
            String str3 = bVar2.f6314a;
            int iD = cVar.d();
            boolean zE = cVar.e();
            int i11 = 0;
            while (i11 < iD) {
                MediaCodecInfo mediaCodecInfoA = cVar.a(i11);
                int i12 = z.f13456a;
                if (!(i12 >= 29 && mediaCodecInfoA.isAlias())) {
                    String name = mediaCodecInfoA.getName();
                    if (g(mediaCodecInfoA, name, zE, str3) && (strC = c(mediaCodecInfoA, name, str3)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA.getCapabilitiesForType(strC);
                            boolean zB = cVar.b("tunneled-playback", strC, capabilitiesForType);
                            boolean zC = cVar.c("tunneled-playback", capabilitiesForType);
                            boolean z12 = bVar2.f6316c;
                            if ((z12 || !zC) && (!z12 || zB)) {
                                boolean zB2 = cVar.b("secure-playback", strC, capabilitiesForType);
                                boolean zC2 = cVar.c("secure-playback", capabilitiesForType);
                                boolean z13 = bVar2.f6315b;
                                if ((z13 || !zC2) && (!z13 || zB2)) {
                                    if (i12 >= 29) {
                                        zIsHardwareAccelerated = mediaCodecInfoA.isHardwareAccelerated();
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                        zIsHardwareAccelerated = !h(mediaCodecInfoA, str3);
                                    }
                                    boolean zH = h(mediaCodecInfoA, str3);
                                    if (i12 >= 29) {
                                        zIsVendor = mediaCodecInfoA.isVendor();
                                    } else {
                                        String strQ = a0.a.Q(mediaCodecInfoA.getName());
                                        if (strQ.startsWith("omx.google.") || strQ.startsWith("c2.android.") || strQ.startsWith("c2.google.")) {
                                            z11 = false;
                                        }
                                        zIsVendor = z11;
                                    }
                                    if (!(zE && z13 == zB2) && (zE || z13)) {
                                        str = strC;
                                        str2 = name;
                                        i10 = i11;
                                        z10 = zE;
                                        if (!z10 && zB2) {
                                            try {
                                                arrayList.add(com.google.android.exoplayer2.mediacodec.d.g(String.valueOf(str2).concat(".secure"), str3, str, capabilitiesForType, zIsHardwareAccelerated, zH, zIsVendor, true));
                                                return arrayList;
                                            } catch (Exception e4) {
                                                e = e4;
                                                if (z.f13456a <= 23) {
                                                }
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 25 + str.length());
                                                sb2.append("Failed to query codec ");
                                                sb2.append(str2);
                                                sb2.append(" (");
                                                sb2.append(str);
                                                sb2.append(")");
                                                Log.e("MediaCodecUtil", sb2.toString());
                                                throw e;
                                            }
                                        }
                                    } else {
                                        str = strC;
                                        i10 = i11;
                                        z10 = zE;
                                        try {
                                            arrayList.add(com.google.android.exoplayer2.mediacodec.d.g(name, str3, strC, capabilitiesForType, zIsHardwareAccelerated, zH, zIsVendor, false));
                                        } catch (Exception e10) {
                                            e = e10;
                                            str2 = name;
                                            if (z.f13456a <= 23 || arrayList.isEmpty()) {
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 25 + str.length());
                                                sb3.append("Failed to query codec ");
                                                sb3.append(str2);
                                                sb3.append(" (");
                                                sb3.append(str);
                                                sb3.append(")");
                                                Log.e("MediaCodecUtil", sb3.toString());
                                                throw e;
                                            }
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 46);
                                            sb4.append("Skipping codec ");
                                            sb4.append(str2);
                                            sb4.append(" (failed to query capabilities)");
                                            Log.e("MediaCodecUtil", sb4.toString());
                                        }
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str = strC;
                            str2 = name;
                            i10 = i11;
                            z10 = zE;
                        }
                    }
                    i11 = i10 + 1;
                    bVar2 = bVar;
                    zE = z10;
                }
                i10 = i11;
                z10 = zE;
                i11 = i10 + 1;
                bVar2 = bVar;
                zE = z10;
            }
            return arrayList;
        } catch (Exception e12) {
            throw new DecoderQueryException(e12, null);
        }
    }

    public static boolean g(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = z.f13456a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = z.f13457b;
            if ("a70".equals(str3) || ("Xiaomi".equals(z.f13458c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = z.f13457b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = z.f13457b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(z.f13458c))) {
            String str6 = z.f13457b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i10 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(z.f13458c)) {
            String str7 = z.f13457b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i10 <= 19 && z.f13457b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (z.f13456a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (n.i(str)) {
            return true;
        }
        String strQ = a0.a.Q(mediaCodecInfo.getName());
        if (strQ.startsWith("arc.")) {
            return false;
        }
        if (strQ.startsWith("omx.google.") || strQ.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strQ.startsWith("omx.sec.") && strQ.contains(".sw.")) || strQ.equals("omx.qcom.video.decoder.hevcswvdec") || strQ.startsWith("c2.android.") || strQ.startsWith("c2.google.")) {
            return true;
        }
        return (strQ.startsWith("omx.") || strQ.startsWith("c2.")) ? false : true;
    }

    public static int i() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i10;
        if (f6313c == -1) {
            int iMax = 0;
            List<com.google.android.exoplayer2.mediacodec.d> listE = e("video/avc", false, false);
            com.google.android.exoplayer2.mediacodec.d dVar = listE.isEmpty() ? null : listE.get(0);
            if (dVar != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i11 = codecProfileLevelArr[iMax].level;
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
                    iMax++;
                }
                iMax = Math.max(iMax2, z.f13456a >= 21 ? 345600 : 172800);
            }
            f6313c = iMax;
        }
        return f6313c;
    }
}
