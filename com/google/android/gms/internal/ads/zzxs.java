package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxs extends zzra {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private long zzA;
    private long zzB;
    private int zzC;
    private zzda zzD;
    private zzda zzE;
    private int zzF;
    private zzxw zzG;
    private final Context zze;
    private final zzyd zzf;
    private final zzyo zzg;
    private final zzxr zzh;
    private final boolean zzi;
    private zzxq zzj;
    private boolean zzk;
    private boolean zzl;
    private Surface zzm;
    private zzxv zzn;
    private boolean zzo;
    private int zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private long zzz;

    public zzxs(Context context, zzqt zzqtVar, zzrc zzrcVar, long j10, boolean z10, Handler handler, zzyp zzypVar, int i10, float f10) {
        super(2, zzqtVar, zzrcVar, false, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.zze = applicationContext;
        zzyd zzydVar = new zzyd(applicationContext);
        this.zzf = zzydVar;
        this.zzg = new zzyo(handler, zzypVar);
        this.zzh = new zzxr(zzydVar, this);
        this.zzi = "NVIDIA".equals(zzew.zzc);
        this.zzu = -9223372036854775807L;
        this.zzp = 1;
        this.zzD = zzda.zza;
        this.zzF = 0;
        this.zzE = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    public static int zzT(zzqx zzqxVar, zzaf zzafVar) {
        int iIntValue;
        int i10 = zzafVar.zzr;
        int i11 = zzafVar.zzs;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = zzafVar.zzm;
        if ("video/dolby-vision".equals(str)) {
            Pair pairZzb = zzrp.zzb(zzafVar);
            str = (pairZzb == null || !((iIntValue = ((Integer) pairZzb.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/av01":
            case "video/x-vnd.on2.vp8":
                return ((i10 * i11) * 3) / 4;
            case "video/hevc":
                return Math.max(2097152, ((i10 * i11) * 3) / 4);
            case "video/avc":
                String str2 = zzew.zzd;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(zzew.zzc) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && zzqxVar.zzf)))) {
                    return -1;
                }
                return ((zzew.zze(i11, 16) * zzew.zze(i10, 16)) * 768) / 4;
            case "video/x-vnd.on2.vp9":
                return ((i10 * i11) * 3) / 8;
            default:
                return -1;
        }
    }

    public static int zzU(zzqx zzqxVar, zzaf zzafVar) {
        if (zzafVar.zzn == -1) {
            return zzT(zzqxVar, zzafVar);
        }
        int size = zzafVar.zzo.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) zzafVar.zzo.get(i10)).length;
        }
        return zzafVar.zzn + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0148  */
    /* JADX WARN: Code duplicated, block: B:102:0x0150  */
    /* JADX WARN: Code duplicated, block: B:103:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0160  */
    /* JADX WARN: Code duplicated, block: B:108:0x0168  */
    /* JADX WARN: Code duplicated, block: B:109:0x016c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:114:0x0180  */
    /* JADX WARN: Code duplicated, block: B:115:0x0184  */
    /* JADX WARN: Code duplicated, block: B:117:0x018c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190  */
    /* JADX WARN: Code duplicated, block: B:120:0x0198  */
    /* JADX WARN: Code duplicated, block: B:121:0x019c  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:147:0x0204  */
    /* JADX WARN: Code duplicated, block: B:148:0x0208  */
    /* JADX WARN: Code duplicated, block: B:150:0x0210  */
    /* JADX WARN: Code duplicated, block: B:151:0x0214  */
    /* JADX WARN: Code duplicated, block: B:153:0x021c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0220  */
    /* JADX WARN: Code duplicated, block: B:156:0x0228  */
    /* JADX WARN: Code duplicated, block: B:157:0x022c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0234  */
    /* JADX WARN: Code duplicated, block: B:160:0x0238  */
    /* JADX WARN: Code duplicated, block: B:162:0x0240  */
    /* JADX WARN: Code duplicated, block: B:163:0x0244  */
    /* JADX WARN: Code duplicated, block: B:165:0x024c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0250  */
    /* JADX WARN: Code duplicated, block: B:168:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x025c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0264  */
    /* JADX WARN: Code duplicated, block: B:172:0x0268  */
    /* JADX WARN: Code duplicated, block: B:174:0x0270  */
    /* JADX WARN: Code duplicated, block: B:175:0x0274  */
    /* JADX WARN: Code duplicated, block: B:177:0x027c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0280  */
    /* JADX WARN: Code duplicated, block: B:180:0x0288  */
    /* JADX WARN: Code duplicated, block: B:181:0x028c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0294  */
    /* JADX WARN: Code duplicated, block: B:184:0x0298  */
    /* JADX WARN: Code duplicated, block: B:186:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:190:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:210:0x0300  */
    /* JADX WARN: Code duplicated, block: B:211:0x0304  */
    /* JADX WARN: Code duplicated, block: B:213:0x030c  */
    /* JADX WARN: Code duplicated, block: B:214:0x0310  */
    /* JADX WARN: Code duplicated, block: B:216:0x0318  */
    /* JADX WARN: Code duplicated, block: B:217:0x031c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0324  */
    /* JADX WARN: Code duplicated, block: B:220:0x0328  */
    /* JADX WARN: Code duplicated, block: B:222:0x0330  */
    /* JADX WARN: Code duplicated, block: B:223:0x0334  */
    /* JADX WARN: Code duplicated, block: B:225:0x033c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0340  */
    /* JADX WARN: Code duplicated, block: B:228:0x0348  */
    /* JADX WARN: Code duplicated, block: B:229:0x034c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0354  */
    /* JADX WARN: Code duplicated, block: B:232:0x0358  */
    /* JADX WARN: Code duplicated, block: B:234:0x0360  */
    /* JADX WARN: Code duplicated, block: B:235:0x0364  */
    /* JADX WARN: Code duplicated, block: B:237:0x036c  */
    /* JADX WARN: Code duplicated, block: B:238:0x0370  */
    /* JADX WARN: Code duplicated, block: B:240:0x0378  */
    /* JADX WARN: Code duplicated, block: B:241:0x037c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0384  */
    /* JADX WARN: Code duplicated, block: B:244:0x0388  */
    /* JADX WARN: Code duplicated, block: B:246:0x0390  */
    /* JADX WARN: Code duplicated, block: B:247:0x0394  */
    /* JADX WARN: Code duplicated, block: B:249:0x039c  */
    /* JADX WARN: Code duplicated, block: B:250:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:255:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:258:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:259:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:261:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:262:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:264:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:265:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:267:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:268:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:270:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:271:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:274:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:276:0x0405  */
    /* JADX WARN: Code duplicated, block: B:277:0x0409  */
    /* JADX WARN: Code duplicated, block: B:279:0x0411  */
    /* JADX WARN: Code duplicated, block: B:280:0x0415  */
    /* JADX WARN: Code duplicated, block: B:282:0x041d  */
    /* JADX WARN: Code duplicated, block: B:283:0x0421  */
    /* JADX WARN: Code duplicated, block: B:285:0x0429  */
    /* JADX WARN: Code duplicated, block: B:286:0x042d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0435  */
    /* JADX WARN: Code duplicated, block: B:289:0x0439  */
    /* JADX WARN: Code duplicated, block: B:291:0x0441  */
    /* JADX WARN: Code duplicated, block: B:292:0x0445  */
    /* JADX WARN: Code duplicated, block: B:294:0x044d  */
    /* JADX WARN: Code duplicated, block: B:295:0x0451  */
    /* JADX WARN: Code duplicated, block: B:297:0x0459  */
    /* JADX WARN: Code duplicated, block: B:298:0x045d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0465  */
    /* JADX WARN: Code duplicated, block: B:301:0x0469  */
    /* JADX WARN: Code duplicated, block: B:303:0x0471  */
    /* JADX WARN: Code duplicated, block: B:304:0x0475  */
    /* JADX WARN: Code duplicated, block: B:306:0x047d  */
    /* JADX WARN: Code duplicated, block: B:307:0x0481  */
    /* JADX WARN: Code duplicated, block: B:309:0x0489  */
    /* JADX WARN: Code duplicated, block: B:310:0x048d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0495  */
    /* JADX WARN: Code duplicated, block: B:313:0x0498  */
    /* JADX WARN: Code duplicated, block: B:315:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:316:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:318:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:319:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:321:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:322:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:325:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:327:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:328:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:330:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:331:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:333:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:334:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:336:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:337:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:339:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:340:0x0500  */
    /* JADX WARN: Code duplicated, block: B:342:0x0508  */
    /* JADX WARN: Code duplicated, block: B:343:0x050c  */
    /* JADX WARN: Code duplicated, block: B:345:0x0514  */
    /* JADX WARN: Code duplicated, block: B:346:0x0518  */
    /* JADX WARN: Code duplicated, block: B:348:0x0520  */
    /* JADX WARN: Code duplicated, block: B:349:0x0524  */
    /* JADX WARN: Code duplicated, block: B:351:0x052c  */
    /* JADX WARN: Code duplicated, block: B:352:0x0530  */
    /* JADX WARN: Code duplicated, block: B:354:0x0538  */
    /* JADX WARN: Code duplicated, block: B:355:0x053c  */
    /* JADX WARN: Code duplicated, block: B:357:0x0544  */
    /* JADX WARN: Code duplicated, block: B:358:0x0548  */
    /* JADX WARN: Code duplicated, block: B:360:0x0550  */
    /* JADX WARN: Code duplicated, block: B:361:0x0554  */
    /* JADX WARN: Code duplicated, block: B:363:0x055c  */
    /* JADX WARN: Code duplicated, block: B:364:0x0560  */
    /* JADX WARN: Code duplicated, block: B:366:0x0568  */
    /* JADX WARN: Code duplicated, block: B:367:0x056c  */
    /* JADX WARN: Code duplicated, block: B:369:0x0574  */
    /* JADX WARN: Code duplicated, block: B:370:0x0578  */
    /* JADX WARN: Code duplicated, block: B:372:0x0580  */
    /* JADX WARN: Code duplicated, block: B:373:0x0584  */
    /* JADX WARN: Code duplicated, block: B:375:0x058c  */
    /* JADX WARN: Code duplicated, block: B:376:0x0590  */
    /* JADX WARN: Code duplicated, block: B:378:0x0598  */
    /* JADX WARN: Code duplicated, block: B:379:0x059c  */
    /* JADX WARN: Code duplicated, block: B:381:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:382:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:384:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:385:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:387:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:388:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:390:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:391:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:393:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:394:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:396:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:397:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:399:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:400:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:402:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:403:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:405:0x0604  */
    /* JADX WARN: Code duplicated, block: B:406:0x0608  */
    /* JADX WARN: Code duplicated, block: B:408:0x0610  */
    /* JADX WARN: Code duplicated, block: B:409:0x0614  */
    /* JADX WARN: Code duplicated, block: B:411:0x061c  */
    /* JADX WARN: Code duplicated, block: B:412:0x0620  */
    /* JADX WARN: Code duplicated, block: B:414:0x0628  */
    /* JADX WARN: Code duplicated, block: B:415:0x062c  */
    /* JADX WARN: Code duplicated, block: B:417:0x0634  */
    /* JADX WARN: Code duplicated, block: B:418:0x0638  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:420:0x0640  */
    /* JADX WARN: Code duplicated, block: B:421:0x0644  */
    /* JADX WARN: Code duplicated, block: B:423:0x064c  */
    /* JADX WARN: Code duplicated, block: B:424:0x0650  */
    /* JADX WARN: Code duplicated, block: B:426:0x0658  */
    /* JADX WARN: Code duplicated, block: B:427:0x065b  */
    /* JADX WARN: Code duplicated, block: B:429:0x0663  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:430:0x0666  */
    /* JADX WARN: Code duplicated, block: B:432:0x066e  */
    /* JADX WARN: Code duplicated, block: B:433:0x0672  */
    /* JADX WARN: Code duplicated, block: B:435:0x067a  */
    /* JADX WARN: Code duplicated, block: B:436:0x067e  */
    /* JADX WARN: Code duplicated, block: B:438:0x0686  */
    /* JADX WARN: Code duplicated, block: B:439:0x068a  */
    /* JADX WARN: Code duplicated, block: B:441:0x0692  */
    /* JADX WARN: Code duplicated, block: B:442:0x0696  */
    /* JADX WARN: Code duplicated, block: B:444:0x069e  */
    /* JADX WARN: Code duplicated, block: B:445:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:447:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:448:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:450:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:451:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:453:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:454:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:456:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:457:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:459:0x06da  */
    /* JADX WARN: Code duplicated, block: B:460:0x06de  */
    /* JADX WARN: Code duplicated, block: B:462:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:463:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:465:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:466:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:468:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:469:0x0702  */
    /* JADX WARN: Code duplicated, block: B:471:0x070a  */
    /* JADX WARN: Code duplicated, block: B:472:0x070e  */
    /* JADX WARN: Code duplicated, block: B:474:0x0716  */
    /* JADX WARN: Code duplicated, block: B:475:0x071a  */
    /* JADX WARN: Code duplicated, block: B:477:0x0722  */
    /* JADX WARN: Code duplicated, block: B:478:0x0726  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 A[Catch: all -> 0x07aa, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:515:0x07a2, B:44:0x0087, B:47:0x0092, B:82:0x0101, B:507:0x078d, B:516:0x07a6), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:480:0x072e  */
    /* JADX WARN: Code duplicated, block: B:481:0x0731  */
    /* JADX WARN: Code duplicated, block: B:483:0x0739  */
    /* JADX WARN: Code duplicated, block: B:484:0x073c  */
    /* JADX WARN: Code duplicated, block: B:486:0x0744  */
    /* JADX WARN: Code duplicated, block: B:487:0x0747  */
    /* JADX WARN: Code duplicated, block: B:489:0x074f  */
    /* JADX WARN: Code duplicated, block: B:490:0x0752  */
    /* JADX WARN: Code duplicated, block: B:492:0x075a  */
    /* JADX WARN: Code duplicated, block: B:493:0x075d  */
    /* JADX WARN: Code duplicated, block: B:495:0x0765  */
    /* JADX WARN: Code duplicated, block: B:496:0x0768  */
    /* JADX WARN: Code duplicated, block: B:498:0x0770  */
    /* JADX WARN: Code duplicated, block: B:499:0x0773  */
    /* JADX WARN: Code duplicated, block: B:501:0x077b  */
    /* JADX WARN: Code duplicated, block: B:502:0x077e  */
    /* JADX WARN: Code duplicated, block: B:504:0x0786  */
    /* JADX WARN: Code duplicated, block: B:505:0x0789  */
    /* JADX WARN: Code duplicated, block: B:507:0x078d A[Catch: all -> 0x07aa, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:515:0x07a2, B:44:0x0087, B:47:0x0092, B:82:0x0101, B:507:0x078d, B:516:0x07a6), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:511:0x0797  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101 A[Catch: all -> 0x07aa, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:515:0x07a2, B:44:0x0087, B:47:0x0092, B:82:0x0101, B:507:0x078d, B:516:0x07a6), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:85:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:91:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0138  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final boolean zzaD(String str) {
        String str2;
        byte b10;
        String str3;
        byte b11;
        boolean z10 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzxs.class) {
            if (!zzc) {
                int i10 = zzew.zza;
                byte b12 = Field.NUMCHARS;
                byte b13 = -1;
                if (i10 <= 28) {
                    String str4 = zzew.zzb;
                    switch (str4.hashCode()) {
                        case -1339091551:
                            if (!str4.equals("dangal")) {
                                b11 = -1;
                            } else {
                                b11 = 1;
                            }
                            break;
                        case -1220081023:
                            if (!str4.equals("dangalFHD")) {
                                b11 = -1;
                            } else {
                                b11 = 3;
                            }
                            break;
                        case -1220066608:
                            if (!str4.equals("dangalUHD")) {
                                b11 = -1;
                            } else {
                                b11 = 2;
                            }
                            break;
                        case -1012436106:
                            if (!str4.equals("oneday")) {
                                b11 = -1;
                            } else {
                                b11 = 7;
                            }
                            break;
                        case -760312546:
                            if (!str4.equals("aquaman")) {
                                b11 = -1;
                            } else {
                                b11 = 0;
                            }
                            break;
                        case -64886864:
                            if (!str4.equals("magnolia")) {
                                b11 = -1;
                            } else {
                                b11 = 4;
                            }
                            break;
                        case 3415681:
                            if (!str4.equals("once")) {
                                b11 = -1;
                            } else {
                                b11 = 6;
                            }
                            break;
                        case 825323514:
                            if (!str4.equals("machuca")) {
                                b11 = -1;
                            } else {
                                b11 = 5;
                            }
                            break;
                        default:
                            b11 = -1;
                            break;
                    }
                    switch (b11) {
                        default:
                            if (i10 <= 27 || !"HWEML".equals(zzew.zzb)) {
                                str2 = zzew.zzd;
                                switch (str2.hashCode()) {
                                    case -349662828:
                                        if (!str2.equals("AFTJMST12")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 6;
                                        }
                                        break;
                                    case -321033677:
                                        if (!str2.equals("AFTKMST12")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 7;
                                        }
                                        break;
                                    case 2006354:
                                        if (!str2.equals("AFTA")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 0;
                                        }
                                        break;
                                    case 2006367:
                                        if (!str2.equals("AFTN")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 1;
                                        }
                                        break;
                                    case 2006371:
                                        if (!str2.equals("AFTR")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 2;
                                        }
                                        break;
                                    case 1785421873:
                                        if (!str2.equals("AFTEU011")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 3;
                                        }
                                        break;
                                    case 1785421876:
                                        if (!str2.equals("AFTEU014")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 4;
                                        }
                                        break;
                                    case 1798172390:
                                        if (!str2.equals("AFTSO001")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 8;
                                        }
                                        break;
                                    case 2119412532:
                                        if (!str2.equals("AFTEUFF014")) {
                                            b10 = -1;
                                        } else {
                                            b10 = 5;
                                        }
                                        break;
                                    default:
                                        b10 = -1;
                                        break;
                                }
                                switch (b10) {
                                    default:
                                        if (i10 <= 26) {
                                            str3 = zzew.zzb;
                                            switch (str3.hashCode()) {
                                                case -2144781245:
                                                    if (!str3.equals("GIONEE_SWW1609")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.AUTONUM;
                                                    }
                                                    break;
                                                case -2144781185:
                                                    if (!str3.equals("GIONEE_SWW1627")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.IMPORT;
                                                    }
                                                    break;
                                                case -2144781160:
                                                    if (!str3.equals("GIONEE_SWW1631")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 56;
                                                    }
                                                    break;
                                                case -2097309513:
                                                    if (!str3.equals("K50a40")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 74;
                                                    }
                                                    break;
                                                case -2022874474:
                                                    if (!str3.equals("CP8676_I02")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 22;
                                                    }
                                                    break;
                                                case -1978993182:
                                                    if (!str3.equals("NX541J")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.AUTOTEXTLIST;
                                                    }
                                                    break;
                                                case -1978990237:
                                                    if (!str3.equals("NX573J")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.LISTNUM;
                                                    }
                                                    break;
                                                case -1936688988:
                                                    if (!str3.equals("PGN528")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 101;
                                                    }
                                                    break;
                                                case -1936688066:
                                                    if (!str3.equals("PGN610")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 102;
                                                    }
                                                    break;
                                                case -1936688065:
                                                    if (!str3.equals("PGN611")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 103;
                                                    }
                                                    break;
                                                case -1931988508:
                                                    if (!str3.equals("AquaPowerM")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 13;
                                                    }
                                                    break;
                                                case -1885099851:
                                                    if (!str3.equals("RAIJIN")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 116;
                                                    }
                                                    break;
                                                case -1696512866:
                                                    if (!str3.equals("XT1663")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 137;
                                                    }
                                                    break;
                                                case -1680025915:
                                                    if (!str3.equals("ComioS1")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 21;
                                                    }
                                                    break;
                                                case -1615810839:
                                                    if (!str3.equals("Phantom6")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 104;
                                                    }
                                                    break;
                                                case -1600724499:
                                                    if (!str3.equals("pacificrim")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.SHAPE;
                                                    }
                                                    break;
                                                case -1554255044:
                                                    if (!str3.equals("vernee_M5")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 130;
                                                    }
                                                    break;
                                                case -1481772737:
                                                    if (!str3.equals("panell_dl")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 97;
                                                    }
                                                    break;
                                                case -1481772730:
                                                    if (!str3.equals("panell_ds")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 98;
                                                    }
                                                    break;
                                                case -1481772729:
                                                    if (!str3.equals("panell_dt")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 99;
                                                    }
                                                    break;
                                                case -1320080169:
                                                    if (!str3.equals("GiONEE_GBL7319")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.AUTONUMOUT;
                                                    }
                                                    break;
                                                case -1217592143:
                                                    if (!str3.equals("BRAVIA_ATV2")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 18;
                                                    }
                                                    break;
                                                case -1180384755:
                                                    if (!str3.equals("iris60")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.FORMTEXT;
                                                    }
                                                    break;
                                                case -1139198265:
                                                    if (!str3.equals("Slate_Pro")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 118;
                                                    }
                                                    break;
                                                case -1052835013:
                                                    if (!str3.equals("namath")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.CONTROL;
                                                    }
                                                    break;
                                                case -993250464:
                                                    if (!str3.equals("A10-70F")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 5;
                                                    }
                                                    break;
                                                case -993250458:
                                                    if (!str3.equals("A10-70L")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 6;
                                                    }
                                                    break;
                                                case -965403638:
                                                    if (!str3.equals("s905x018")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 120;
                                                    }
                                                    break;
                                                case -958336948:
                                                    if (!str3.equals("ELUGA_Ray_X")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 34;
                                                    }
                                                    break;
                                                case -879245230:
                                                    if (!str3.equals("tcl_eu")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 126;
                                                    }
                                                    break;
                                                case -842500323:
                                                    if (!str3.equals("nicklaus_f")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.HYPERLINK;
                                                    }
                                                    break;
                                                case -821392978:
                                                    if (!str3.equals("A7000-a")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 9;
                                                    }
                                                    break;
                                                case -797483286:
                                                    if (!str3.equals("SVP-DTV15")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 119;
                                                    }
                                                    break;
                                                case -794946968:
                                                    if (!str3.equals("watson")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 131;
                                                    }
                                                    break;
                                                case -788334647:
                                                    if (!str3.equals("whyred")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 132;
                                                    }
                                                    break;
                                                case -782144577:
                                                    if (!str3.equals("OnePlus5T")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.HTMLCONTROL;
                                                    }
                                                    break;
                                                case -575125681:
                                                    if (!str3.equals("GiONEE_CBL7513")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.MACROBUTTON;
                                                    }
                                                    break;
                                                case -521118391:
                                                    if (!str3.equals("GIONEE_GBL7360")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.AUTONUMLGL;
                                                    }
                                                    break;
                                                case -430914369:
                                                    if (!str3.equals("Pixi4-7_3G")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 105;
                                                    }
                                                    break;
                                                case -290434366:
                                                    if (!str3.equals("taido_row")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 121;
                                                    }
                                                    break;
                                                case -282781963:
                                                    if (!str3.equals("BLACK-1X")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 17;
                                                    }
                                                    break;
                                                case -277133239:
                                                    if (!str3.equals("Z12_PRO")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 138;
                                                    }
                                                    break;
                                                case -173639913:
                                                    if (!str3.equals("ELUGA_A3_Pro")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 31;
                                                    }
                                                    break;
                                                case -56598463:
                                                    if (!str3.equals("woods_fn")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 134;
                                                    }
                                                    break;
                                                case 2126:
                                                    if (!str3.equals("C1")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 20;
                                                    }
                                                    break;
                                                case 2564:
                                                    if (!str3.equals("Q5")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 113;
                                                    }
                                                    break;
                                                case 2715:
                                                    if (!str3.equals("V1")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 127;
                                                    }
                                                    break;
                                                case 2719:
                                                    if (!str3.equals("V5")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 129;
                                                    }
                                                    break;
                                                case 3091:
                                                    if (!str3.equals("b5")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 16;
                                                    }
                                                    break;
                                                case 3483:
                                                    if (!str3.equals("mh")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.ADVANCE;
                                                    }
                                                    break;
                                                case 73405:
                                                    if (!str3.equals("JGZ")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.TOA;
                                                    }
                                                    break;
                                                case 75537:
                                                    if (!str3.equals("M04")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.AUTOTEXT;
                                                    }
                                                    break;
                                                case 75739:
                                                    if (!str3.equals("M5c")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 80;
                                                    }
                                                    break;
                                                case 76779:
                                                    if (!str3.equals("MX6")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 86;
                                                    }
                                                    break;
                                                case 78669:
                                                    if (!str3.equals("P85")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.GREETINGLINE;
                                                    }
                                                    break;
                                                case 79305:
                                                    if (!str3.equals("PLE")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 107;
                                                    }
                                                    break;
                                                case 80618:
                                                    if (!str3.equals("QX1")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 115;
                                                    }
                                                    break;
                                                case 88274:
                                                    if (!str3.equals("Z80")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 139;
                                                    }
                                                    break;
                                                case 98846:
                                                    if (!str3.equals("cv1")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 26;
                                                    }
                                                    break;
                                                case 98848:
                                                    if (!str3.equals("cv3")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.NUMWORDS;
                                                    }
                                                    break;
                                                case 99329:
                                                    if (!str3.equals("deb")) {
                                                        b12 = -1;
                                                    }
                                                    break;
                                                case 101481:
                                                    if (!str3.equals("flo")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.EQ;
                                                    }
                                                    break;
                                                case 1513190:
                                                    if (!str3.equals("1601")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 0;
                                                    }
                                                    break;
                                                case 1514184:
                                                    if (!str3.equals("1713")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 1;
                                                    }
                                                    break;
                                                case 1514185:
                                                    if (!str3.equals("1714")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 2;
                                                    }
                                                    break;
                                                case 2133089:
                                                    if (!str3.equals("F01H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 36;
                                                    }
                                                    break;
                                                case 2133091:
                                                    if (!str3.equals("F01J")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.PAGEREF;
                                                    }
                                                    break;
                                                case 2133120:
                                                    if (!str3.equals("F02H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.ASK;
                                                    }
                                                    break;
                                                case 2133151:
                                                    if (!str3.equals("F03H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.FILLIN;
                                                    }
                                                    break;
                                                case 2133182:
                                                    if (!str3.equals("F04H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.DATA;
                                                    }
                                                    break;
                                                case 2133184:
                                                    if (!str3.equals("F04J")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 41;
                                                    }
                                                    break;
                                                case 2436959:
                                                    if (!str3.equals("P681")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.ADDRESSBLOCK;
                                                    }
                                                    break;
                                                case 2463773:
                                                    if (!str3.equals("Q350")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 109;
                                                    }
                                                    break;
                                                case 2464648:
                                                    if (!str3.equals("Q427")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 111;
                                                    }
                                                    break;
                                                case 2689555:
                                                    if (!str3.equals("XE2X")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 136;
                                                    }
                                                    break;
                                                case 3154429:
                                                    if (!str3.equals("fugu")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.GOTOBUTTON;
                                                    }
                                                    break;
                                                case 3284551:
                                                    if (!str3.equals("kate")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.MERGESEQ;
                                                    }
                                                    break;
                                                case 3351335:
                                                    if (!str3.equals("mido")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.DOCPROPERTY;
                                                    }
                                                    break;
                                                case 3386211:
                                                    if (!str3.equals("p212")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.BIDIOUTLINE;
                                                    }
                                                    break;
                                                case 41325051:
                                                    if (!str3.equals("MEIZU_M5")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.FORMDROPDOWN;
                                                    }
                                                    break;
                                                case 51349633:
                                                    if (!str3.equals("601LV")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 3;
                                                    }
                                                    break;
                                                case 51350594:
                                                    if (!str3.equals("602LV")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 4;
                                                    }
                                                    break;
                                                case 55178625:
                                                    if (!str3.equals("Aura_Note_2")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 15;
                                                    }
                                                    break;
                                                case 61542055:
                                                    if (!str3.equals("A1601")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 7;
                                                    }
                                                    break;
                                                case 65355429:
                                                    if (!str3.equals("E5643")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 30;
                                                    }
                                                    break;
                                                case 66214468:
                                                    if (!str3.equals("F3111")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 42;
                                                    }
                                                    break;
                                                case 66214470:
                                                    if (!str3.equals("F3113")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 43;
                                                    }
                                                    break;
                                                case 66214473:
                                                    if (!str3.equals("F3116")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 44;
                                                    }
                                                    break;
                                                case 66215429:
                                                    if (!str3.equals("F3211")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.DDE;
                                                    }
                                                    break;
                                                case 66215431:
                                                    if (!str3.equals("F3213")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.DDEAUTO;
                                                    }
                                                    break;
                                                case 66215433:
                                                    if (!str3.equals("F3215")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.GLOSSARY;
                                                    }
                                                    break;
                                                case 66216390:
                                                    if (!str3.equals("F3311")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 48;
                                                    }
                                                    break;
                                                case 76402249:
                                                    if (!str3.equals("PRO7S")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 108;
                                                    }
                                                    break;
                                                case 76404105:
                                                    if (!str3.equals("Q4260")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 110;
                                                    }
                                                    break;
                                                case 76404911:
                                                    if (!str3.equals("Q4310")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 112;
                                                    }
                                                    break;
                                                case 80963634:
                                                    if (!str3.equals("V23GB")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 128;
                                                    }
                                                    break;
                                                case 82882791:
                                                    if (!str3.equals("X3_HK")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 135;
                                                    }
                                                    break;
                                                case 98715550:
                                                    if (!str3.equals("i9031")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.INCLUDEPICTURE;
                                                    }
                                                    break;
                                                case 101370885:
                                                    if (!str3.equals("l5460")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 76;
                                                    }
                                                    break;
                                                case 102844228:
                                                    if (!str3.equals("le_x6")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 77;
                                                    }
                                                    break;
                                                case 165221241:
                                                    if (!str3.equals("A2016a40")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 8;
                                                    }
                                                    break;
                                                case 182191441:
                                                    if (!str3.equals("CPY83_I00")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 25;
                                                    }
                                                    break;
                                                case 245388979:
                                                    if (!str3.equals("marino_f")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 82;
                                                    }
                                                    break;
                                                case 287431619:
                                                    if (!str3.equals("griffin")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 60;
                                                    }
                                                    break;
                                                case 307593612:
                                                    if (!str3.equals("A7010a48")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 11;
                                                    }
                                                    break;
                                                case 308517133:
                                                    if (!str3.equals("A7020a48")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 12;
                                                    }
                                                    break;
                                                case 316215098:
                                                    if (!str3.equals("TB3-730F")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 122;
                                                    }
                                                    break;
                                                case 316215116:
                                                    if (!str3.equals("TB3-730X")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 123;
                                                    }
                                                    break;
                                                case 316246811:
                                                    if (!str3.equals("TB3-850F")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 124;
                                                    }
                                                    break;
                                                case 316246818:
                                                    if (!str3.equals("TB3-850M")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 125;
                                                    }
                                                    break;
                                                case 407160593:
                                                    if (!str3.equals("Pixi5-10_4G")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 106;
                                                    }
                                                    break;
                                                case 507412548:
                                                    if (!str3.equals("QM16XE_U")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 114;
                                                    }
                                                    break;
                                                case 793982701:
                                                    if (!str3.equals("GIONEE_WBL5708")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.SYMBOL;
                                                    }
                                                    break;
                                                case 794038622:
                                                    if (!str3.equals("GIONEE_WBL7365")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 58;
                                                    }
                                                    break;
                                                case 794040393:
                                                    if (!str3.equals("GIONEE_WBL7519")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 59;
                                                    }
                                                    break;
                                                case 835649806:
                                                    if (!str3.equals("manning")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.ADDIN;
                                                    }
                                                    break;
                                                case 917340916:
                                                    if (!str3.equals("A7000plus")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 10;
                                                    }
                                                    break;
                                                case 958008161:
                                                    if (!str3.equals("j2xlteins")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.NOTEREF;
                                                    }
                                                    break;
                                                case 1060579533:
                                                    if (!str3.equals("panell_d")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 96;
                                                    }
                                                    break;
                                                case 1150207623:
                                                    if (!str3.equals("LS-5017")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 78;
                                                    }
                                                    break;
                                                case 1176899427:
                                                    if (!str3.equals("itel_S41")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.FORMCHECKBOX;
                                                    }
                                                    break;
                                                case 1280332038:
                                                    if (!str3.equals("hwALE-H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.USERADDRESS;
                                                    }
                                                    break;
                                                case 1306947716:
                                                    if (!str3.equals("EverStar_S")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.QUOTE;
                                                    }
                                                    break;
                                                case 1349174697:
                                                    if (!str3.equals("htc_e56ml_dtul")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 61;
                                                    }
                                                    break;
                                                case 1522194893:
                                                    if (!str3.equals("woods_f")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 133;
                                                    }
                                                    break;
                                                case 1691543273:
                                                    if (!str3.equals("CPH1609")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 23;
                                                    }
                                                    break;
                                                case 1691544261:
                                                    if (!str3.equals("CPH1715")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 24;
                                                    }
                                                    break;
                                                case 1709443163:
                                                    if (!str3.equals("iball8735_9806")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.INCLUDETEXT;
                                                    }
                                                    break;
                                                case 1865889110:
                                                    if (!str3.equals("santoni")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 117;
                                                    }
                                                    break;
                                                case 1906253259:
                                                    if (!str3.equals("PB2-670M")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 100;
                                                    }
                                                    break;
                                                case 1977196784:
                                                    if (!str3.equals("Infinix-X572")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.FILESIZE;
                                                    }
                                                    break;
                                                case 2006372676:
                                                    if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 19;
                                                    }
                                                    break;
                                                case 2019281702:
                                                    if (!str3.equals("DM-01K")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 29;
                                                    }
                                                    break;
                                                case 2029784656:
                                                    if (!str3.equals("HWBLN-H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.BARCODE;
                                                    }
                                                    break;
                                                case 2030379515:
                                                    if (!str3.equals("HWCAM-H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 64;
                                                    }
                                                    break;
                                                case 2033393791:
                                                    if (!str3.equals("ASUS_X00AD_2")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 14;
                                                    }
                                                    break;
                                                case 2047190025:
                                                    if (!str3.equals("ELUGA_Note")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 32;
                                                    }
                                                    break;
                                                case 2047252157:
                                                    if (!str3.equals("ELUGA_Prim")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = 33;
                                                    }
                                                    break;
                                                case 2048319463:
                                                    if (!str3.equals("HWVNS-H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.SECTION;
                                                    }
                                                    break;
                                                case 2048855701:
                                                    if (!str3.equals("HWWAS-H")) {
                                                        b12 = -1;
                                                    } else {
                                                        b12 = Field.SECTIONPAGES;
                                                    }
                                                    break;
                                                default:
                                                    b12 = -1;
                                                    break;
                                            }
                                            switch (b12) {
                                                default:
                                                    if (str2.hashCode() == -594534941 && str2.equals("JSN-L21")) {
                                                        b13 = 0;
                                                    }
                                                    if (b13 == 0) {
                                                    }
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case 32:
                                                case 33:
                                                case 34:
                                                case 35:
                                                case 36:
                                                case 37:
                                                case 38:
                                                case 39:
                                                case 40:
                                                case 41:
                                                case 42:
                                                case 43:
                                                case 44:
                                                case 45:
                                                case 46:
                                                case 47:
                                                case 48:
                                                case 49:
                                                case 50:
                                                case 51:
                                                case 52:
                                                case 53:
                                                case 54:
                                                case 55:
                                                case 56:
                                                case 57:
                                                case 58:
                                                case 59:
                                                case 60:
                                                case 61:
                                                case 62:
                                                case 63:
                                                case 64:
                                                case 65:
                                                case 66:
                                                case 67:
                                                case 68:
                                                case 69:
                                                case 70:
                                                case 71:
                                                case 72:
                                                case 73:
                                                case 74:
                                                case 75:
                                                case 76:
                                                case 77:
                                                case 78:
                                                case 79:
                                                case 80:
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 84:
                                                case 85:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case 89:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case ShapeTypes.RIGHT_BRACE /* 93 */:
                                                case ShapeTypes.BRACKET_PAIR /* 94 */:
                                                case ShapeTypes.BRACE_PAIR /* 95 */:
                                                case 96:
                                                case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                                                case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                                                case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                                                case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                                                case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                                                case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                                                case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                                                case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                                                case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                                                case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                                                case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                                                case ShapeTypes.CLOUD /* 121 */:
                                                case ShapeTypes.RIBBON /* 122 */:
                                                case ShapeTypes.RIBBON_2 /* 123 */:
                                                case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                                                case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                                                case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                                                case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                                                case 128:
                                                case 129:
                                                case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                                case ShapeTypes.PLUS /* 131 */:
                                                case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                                                case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                                                case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                                                case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                                                case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                                case ShapeTypes.FLOW_CHART_DOCUMENT /* 137 */:
                                                case ShapeTypes.FLOW_CHART_MULTIDOCUMENT /* 138 */:
                                                case ShapeTypes.FLOW_CHART_TERMINATOR /* 139 */:
                                                    z10 = true;
                                                    break;
                                            }
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        z10 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            z10 = true;
                            break;
                    }
                } else if (i10 <= 27) {
                    str2 = zzew.zzd;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            if (i10 <= 26) {
                                str3 = zzew.zzb;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUM;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.IMPORT;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 22;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTOTEXTLIST;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.LISTNUM;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 13;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 21;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SHAPE;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUMOUT;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 18;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMTEXT;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.CONTROL;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.HYPERLINK;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.HTMLCONTROL;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.MACROBUTTON;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUMLGL;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 31;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 20;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 127;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 16;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADVANCE;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.TOA;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTOTEXT;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GREETINGLINE;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 26;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.NUMWORDS;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b12 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.EQ;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.PAGEREF;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ASK;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FILLIN;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DATA;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADDRESSBLOCK;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GOTOBUTTON;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.MERGESEQ;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DOCPROPERTY;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.BIDIOUTLINE;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMDROPDOWN;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 15;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 30;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DDE;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DDEAUTO;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GLOSSARY;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.INCLUDEPICTURE;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 25;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 11;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 12;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SYMBOL;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADDIN;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.NOTEREF;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMCHECKBOX;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.USERADDRESS;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.QUOTE;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 23;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 24;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.INCLUDETEXT;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FILESIZE;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 29;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.BARCODE;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 14;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SECTION;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SECTIONPAGES;
                                        }
                                        break;
                                    default:
                                        b12 = -1;
                                        break;
                                }
                                switch (b12) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            b13 = 0;
                                        }
                                        if (b13 == 0) {
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                    case 58:
                                    case 59:
                                    case 60:
                                    case 61:
                                    case 62:
                                    case 63:
                                    case 64:
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                    case 71:
                                    case 72:
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case 89:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case ShapeTypes.RIGHT_BRACE /* 93 */:
                                    case ShapeTypes.BRACKET_PAIR /* 94 */:
                                    case ShapeTypes.BRACE_PAIR /* 95 */:
                                    case 96:
                                    case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                                    case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                                    case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                                    case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                                    case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                                    case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                                    case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                                    case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                                    case ShapeTypes.CLOUD /* 121 */:
                                    case ShapeTypes.RIBBON /* 122 */:
                                    case ShapeTypes.RIBBON_2 /* 123 */:
                                    case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                                    case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                                    case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                                    case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                                    case 128:
                                    case 129:
                                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                    case ShapeTypes.PLUS /* 131 */:
                                    case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                                    case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                                    case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                                    case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                                    case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                    case ShapeTypes.FLOW_CHART_DOCUMENT /* 137 */:
                                    case ShapeTypes.FLOW_CHART_MULTIDOCUMENT /* 138 */:
                                    case ShapeTypes.FLOW_CHART_TERMINATOR /* 139 */:
                                        z10 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z10 = true;
                            break;
                    }
                } else {
                    str2 = zzew.zzd;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            if (i10 <= 26) {
                                str3 = zzew.zzb;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUM;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.IMPORT;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 22;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTOTEXTLIST;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.LISTNUM;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 13;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 21;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SHAPE;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUMOUT;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 18;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMTEXT;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.CONTROL;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.HYPERLINK;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.HTMLCONTROL;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.MACROBUTTON;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTONUMLGL;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 31;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 20;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 127;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 16;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADVANCE;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.TOA;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.AUTOTEXT;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GREETINGLINE;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 26;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.NUMWORDS;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b12 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.EQ;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.PAGEREF;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ASK;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FILLIN;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DATA;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADDRESSBLOCK;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GOTOBUTTON;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.MERGESEQ;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DOCPROPERTY;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.BIDIOUTLINE;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMDROPDOWN;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 15;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 30;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DDE;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.DDEAUTO;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.GLOSSARY;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.INCLUDEPICTURE;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 25;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 11;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 12;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SYMBOL;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.ADDIN;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.NOTEREF;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FORMCHECKBOX;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.USERADDRESS;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.QUOTE;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 23;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 24;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.INCLUDETEXT;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.FILESIZE;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 29;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.BARCODE;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 14;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b12 = -1;
                                        } else {
                                            b12 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SECTION;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b12 = -1;
                                        } else {
                                            b12 = Field.SECTIONPAGES;
                                        }
                                        break;
                                    default:
                                        b12 = -1;
                                        break;
                                }
                                switch (b12) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            b13 = 0;
                                        }
                                        if (b13 == 0) {
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                    case 58:
                                    case 59:
                                    case 60:
                                    case 61:
                                    case 62:
                                    case 63:
                                    case 64:
                                    case 65:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case 70:
                                    case 71:
                                    case 72:
                                    case 73:
                                    case 74:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case 89:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case ShapeTypes.RIGHT_BRACE /* 93 */:
                                    case ShapeTypes.BRACKET_PAIR /* 94 */:
                                    case ShapeTypes.BRACE_PAIR /* 95 */:
                                    case 96:
                                    case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                                    case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
                                    case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                                    case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                                    case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                                    case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                                    case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                                    case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                                    case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                                    case ShapeTypes.CLOUD /* 121 */:
                                    case ShapeTypes.RIBBON /* 122 */:
                                    case ShapeTypes.RIBBON_2 /* 123 */:
                                    case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                                    case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                                    case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                                    case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                                    case 128:
                                    case 129:
                                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                    case ShapeTypes.PLUS /* 131 */:
                                    case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                                    case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                                    case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                                    case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                                    case ShapeTypes.FLOW_CHART_INTERNAL_STORAGE /* 136 */:
                                    case ShapeTypes.FLOW_CHART_DOCUMENT /* 137 */:
                                    case ShapeTypes.FLOW_CHART_MULTIDOCUMENT /* 138 */:
                                    case ShapeTypes.FLOW_CHART_TERMINATOR /* 139 */:
                                        z10 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z10 = true;
                            break;
                    }
                }
                zzd = z10;
                zzc = true;
            }
        }
        return zzd;
    }

    private static List zzaE(Context context, zzrc zzrcVar, zzaf zzafVar, boolean z10, boolean z11) {
        String str = zzafVar.zzm;
        if (str == null) {
            return zzfqk.zzo();
        }
        List listZzf = zzrp.zzf(str, z10, z11);
        String strZze = zzrp.zze(zzafVar);
        if (strZze == null) {
            return zzfqk.zzm(listZzf);
        }
        List listZzf2 = zzrp.zzf(strZze, z10, z11);
        if (zzew.zza >= 26 && "video/dolby-vision".equals(zzafVar.zzm) && !listZzf2.isEmpty() && !zzxp.zza(context)) {
            return zzfqk.zzm(listZzf2);
        }
        zzfqh zzfqhVarZzi = zzfqk.zzi();
        zzfqhVarZzi.zzh(listZzf);
        zzfqhVarZzi.zzh(listZzf2);
        return zzfqhVarZzi.zzi();
    }

    private final void zzaF(zzda zzdaVar) {
        if (zzdaVar.equals(zzda.zza) || zzdaVar.equals(this.zzE)) {
            return;
        }
        this.zzE = zzdaVar;
        this.zzg.zzt(zzdaVar);
    }

    private final void zzaG() {
        zzda zzdaVar = this.zzE;
        if (zzdaVar != null) {
            this.zzg.zzt(zzdaVar);
        }
    }

    private final void zzaH() {
        Surface surface = this.zzm;
        zzxv zzxvVar = this.zzn;
        if (surface == zzxvVar) {
            this.zzm = null;
        }
        zzxvVar.release();
        this.zzn = null;
    }

    private static boolean zzaI(long j10) {
        return j10 < -30000;
    }

    private final boolean zzaJ(zzqx zzqxVar) {
        if (zzew.zza < 23 || zzaD(zzqxVar.zza)) {
            return false;
        }
        return !zzqxVar.zzf || zzxv.zzb(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzkn
    public final void zzD(float f10, float f11) throws zzhj {
        super.zzD(f10, f11);
        this.zzf.zze(f10);
    }

    @Override // com.google.android.gms.internal.ads.zzkn, com.google.android.gms.internal.ads.zzko
    public final String zzK() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzkn
    public final boolean zzN() {
        zzxv zzxvVar;
        if (super.zzN() && (this.zzq || (((zzxvVar = this.zzn) != null && this.zzm == zzxvVar) || zzaj() == null))) {
            this.zzu = -9223372036854775807L;
            return true;
        }
        if (this.zzu == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.zzu) {
            return true;
        }
        this.zzu = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final float zzP(float f10, zzaf zzafVar, zzaf[] zzafVarArr) {
        float fMax = -1.0f;
        for (zzaf zzafVar2 : zzafVarArr) {
            float f11 = zzafVar2.zzt;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final int zzQ(zzrc zzrcVar, zzaf zzafVar) {
        boolean z10;
        if (!zzbt.zzh(zzafVar.zzm)) {
            return 128;
        }
        int i10 = 0;
        boolean z11 = zzafVar.zzp != null;
        List listZzaE = zzaE(this.zze, zzrcVar, zzafVar, z11, false);
        if (z11 && listZzaE.isEmpty()) {
            listZzaE = zzaE(this.zze, zzrcVar, zzafVar, false, false);
        }
        if (listZzaE.isEmpty()) {
            return 129;
        }
        if (!zzra.zzaw(zzafVar)) {
            return ShapeTypes.DOUBLE_WAVE;
        }
        zzqx zzqxVar = (zzqx) listZzaE.get(0);
        boolean zZze = zzqxVar.zze(zzafVar);
        if (!zZze) {
            int i11 = 1;
            while (true) {
                if (i11 >= listZzaE.size()) {
                    z10 = true;
                    break;
                }
                zzqx zzqxVar2 = (zzqx) listZzaE.get(i11);
                if (zzqxVar2.zze(zzafVar)) {
                    zzqxVar = zzqxVar2;
                    z10 = false;
                    zZze = true;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = true != zZze ? 3 : 4;
        int i13 = true != zzqxVar.zzf(zzafVar) ? 8 : 16;
        int i14 = true != zzqxVar.zzg ? 0 : 64;
        int i15 = true != z10 ? 0 : 128;
        if (zzew.zza >= 26 && "video/dolby-vision".equals(zzafVar.zzm) && !zzxp.zza(this.zze)) {
            i15 = 256;
        }
        if (zZze) {
            List listZzaE2 = zzaE(this.zze, zzrcVar, zzafVar, z11, true);
            if (!listZzaE2.isEmpty()) {
                zzqx zzqxVar3 = (zzqx) zzrp.zzg(listZzaE2, zzafVar).get(0);
                if (zzqxVar3.zze(zzafVar) && zzqxVar3.zzf(zzafVar)) {
                    i10 = 32;
                }
            }
        }
        return i12 | i13 | i10 | i14 | i15;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final zzhc zzR(zzqx zzqxVar, zzaf zzafVar, zzaf zzafVar2) {
        int i10;
        int i11;
        zzhc zzhcVarZzb = zzqxVar.zzb(zzafVar, zzafVar2);
        int i12 = zzhcVarZzb.zze;
        int i13 = zzafVar2.zzr;
        zzxq zzxqVar = this.zzj;
        if (i13 > zzxqVar.zza || zzafVar2.zzs > zzxqVar.zzb) {
            i12 |= 256;
        }
        if (zzU(zzqxVar, zzafVar2) > this.zzj.zzc) {
            i12 |= 64;
        }
        String str = zzqxVar.zza;
        if (i12 != 0) {
            i11 = i12;
            i10 = 0;
        } else {
            i10 = zzhcVarZzb.zzd;
            i11 = 0;
        }
        return new zzhc(str, zzafVar, zzafVar2, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final zzhc zzS(zzjo zzjoVar) {
        zzhc zzhcVarZzS = super.zzS(zzjoVar);
        this.zzg.zzf(zzjoVar.zza, zzhcVarZzS);
        return zzhcVarZzS;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    @TargetApi(17)
    public final zzqs zzV(zzqx zzqxVar, zzaf zzafVar, MediaCrypto mediaCrypto, float f10) {
        String str;
        zzxq zzxqVar;
        Point point;
        int i10;
        Pair pairZzb;
        int iZzT;
        zzxv zzxvVar = this.zzn;
        if (zzxvVar != null && zzxvVar.zza != zzqxVar.zzf) {
            zzaH();
        }
        String str2 = zzqxVar.zzc;
        zzaf[] zzafVarArrZzJ = zzJ();
        int iMax = zzafVar.zzr;
        int iMax2 = zzafVar.zzs;
        int iZzU = zzU(zzqxVar, zzafVar);
        int length = zzafVarArrZzJ.length;
        if (length == 1) {
            if (iZzU != -1 && (iZzT = zzT(zzqxVar, zzafVar)) != -1) {
                iZzU = Math.min((int) (iZzU * 1.5f), iZzT);
            }
            zzxqVar = new zzxq(iMax, iMax2, iZzU);
            str = str2;
        } else {
            boolean z10 = false;
            for (int i11 = 0; i11 < length; i11++) {
                zzaf zzafVarZzY = zzafVarArrZzJ[i11];
                if (zzafVar.zzy != null && zzafVarZzY.zzy == null) {
                    zzad zzadVarZzb = zzafVarZzY.zzb();
                    zzadVarZzb.zzy(zzafVar.zzy);
                    zzafVarZzY = zzadVarZzb.zzY();
                }
                if (zzqxVar.zzb(zzafVar, zzafVarZzY).zzd != 0) {
                    int i12 = zzafVarZzY.zzr;
                    z10 |= i12 == -1 || zzafVarZzY.zzs == -1;
                    iMax = Math.max(iMax, i12);
                    iMax2 = Math.max(iMax2, zzafVarZzY.zzs);
                    iZzU = Math.max(iZzU, zzU(zzqxVar, zzafVarZzY));
                }
            }
            if (z10) {
                zzee.zze("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                int i13 = zzafVar.zzs;
                int i14 = zzafVar.zzr;
                boolean z11 = i13 > i14;
                int i15 = z11 ? i13 : i14;
                if (true == z11) {
                    i13 = i14;
                }
                int[] iArr = zzb;
                int i16 = 0;
                while (true) {
                    if (i16 < 9) {
                        float f11 = i13;
                        float f12 = i15;
                        str = str2;
                        int i17 = iArr[i16];
                        int[] iArr2 = iArr;
                        float f13 = i17;
                        if (i17 > i15 && (i10 = (int) ((f11 / f12) * f13)) > i13) {
                            if (zzew.zza < 21) {
                                try {
                                    int iZze = zzew.zze(i17, 16) * 16;
                                    int iZze2 = zzew.zze(i10, 16) * 16;
                                    if (iZze * iZze2 <= zzrp.zza()) {
                                        int i18 = true != z11 ? iZze : iZze2;
                                        if (true != z11) {
                                            iZze = iZze2;
                                        }
                                        point = new Point(i18, iZze);
                                        break;
                                    }
                                    i16++;
                                    str2 = str;
                                    iArr = iArr2;
                                } catch (zzrj unused) {
                                    point = null;
                                    break;
                                }
                            } else {
                                int i19 = true != z11 ? i17 : i10;
                                if (true != z11) {
                                    i17 = i10;
                                }
                                Point pointZza = zzqxVar.zza(i19, i17);
                                if (zzqxVar.zzg(pointZza.x, pointZza.y, zzafVar.zzt)) {
                                    point = pointZza;
                                    break;
                                }
                                i16++;
                                str2 = str;
                                iArr = iArr2;
                            }
                        }
                    } else {
                        str = str2;
                    }
                    point = null;
                    break;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    zzad zzadVarZzb2 = zzafVar.zzb();
                    zzadVarZzb2.zzX(iMax);
                    zzadVarZzb2.zzF(iMax2);
                    iZzU = Math.max(iZzU, zzT(zzqxVar, zzadVarZzb2.zzY()));
                    zzee.zze("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            } else {
                str = str2;
            }
            zzxqVar = new zzxq(iMax, iMax2, iZzU);
        }
        this.zzj = zzxqVar;
        boolean z12 = this.zzi;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", zzafVar.zzr);
        mediaFormat.setInteger("height", zzafVar.zzs);
        zzeg.zzb(mediaFormat, zzafVar.zzo);
        float f14 = zzafVar.zzt;
        if (f14 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f14);
        }
        zzeg.zza(mediaFormat, "rotation-degrees", zzafVar.zzu);
        zzq zzqVar = zzafVar.zzy;
        if (zzqVar != null) {
            zzeg.zza(mediaFormat, "color-transfer", zzqVar.zze);
            zzeg.zza(mediaFormat, "color-standard", zzqVar.zzc);
            zzeg.zza(mediaFormat, "color-range", zzqVar.zzd);
            byte[] bArr = zzqVar.zzf;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzafVar.zzm) && (pairZzb = zzrp.zzb(zzafVar)) != null) {
            zzeg.zza(mediaFormat, "profile", ((Integer) pairZzb.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzxqVar.zza);
        mediaFormat.setInteger("max-height", zzxqVar.zzb);
        zzeg.zza(mediaFormat, "max-input-size", zzxqVar.zzc);
        if (zzew.zza >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z12) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (this.zzm == null) {
            if (!zzaJ(zzqxVar)) {
                throw new IllegalStateException();
            }
            if (this.zzn == null) {
                this.zzn = zzxv.zza(this.zze, zzqxVar.zzf);
            }
            this.zzm = this.zzn;
        }
        return zzqs.zzb(zzqxVar, mediaFormat, zzafVar, this.zzm, null);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final List zzW(zzrc zzrcVar, zzaf zzafVar, boolean z10) {
        return zzrp.zzg(zzaE(this.zze, zzrcVar, zzafVar, false, false), zzafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzX(Exception exc) {
        zzee.zzc("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzY(String str, zzqs zzqsVar, long j10, long j11) {
        this.zzg.zza(str, j10, j11);
        this.zzk = zzaD(str);
        zzqx zzqxVarZzal = zzal();
        zzqxVarZzal.getClass();
        boolean z10 = false;
        if (zzew.zza >= 29 && "video/x-vnd.on2.vp9".equals(zzqxVarZzal.zzb)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzqxVarZzal.zzh()) {
                if (codecProfileLevel.profile == 16384) {
                    z10 = true;
                    break;
                }
            }
        }
        this.zzl = z10;
        this.zzh.zza(str);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzZ(String str) {
        this.zzg.zzb(str);
    }

    public final void zzaA(zzqu zzquVar, int i10, long j10) {
        int i11 = zzew.zza;
        Trace.beginSection("skipVideoBuffer");
        zzquVar.zzn(i10, false);
        Trace.endSection();
        ((zzra) this).zza.zzf++;
    }

    public final void zzaB(int i10, int i11) {
        zzhb zzhbVar = ((zzra) this).zza;
        zzhbVar.zzh += i10;
        int i12 = i10 + i11;
        zzhbVar.zzg += i12;
        this.zzw += i12;
        int i13 = this.zzx + i12;
        this.zzx = i13;
        zzhbVar.zzi = Math.max(i13, zzhbVar.zzi);
    }

    public final void zzaC(long j10) {
        zzhb zzhbVar = ((zzra) this).zza;
        zzhbVar.zzk += j10;
        zzhbVar.zzl++;
        this.zzB += j10;
        this.zzC++;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzaa(zzaf zzafVar, MediaFormat mediaFormat) {
        zzqu zzquVarZzaj = zzaj();
        if (zzquVarZzaj != null) {
            zzquVarZzaj.zzq(this.zzp);
        }
        mediaFormat.getClass();
        int i10 = 0;
        boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f10 = zzafVar.zzv;
        if (zzew.zza >= 21) {
            int i11 = zzafVar.zzu;
            if (i11 == 90 || i11 == 270) {
                f10 = 1.0f / f10;
                int i12 = integer2;
                integer2 = integer;
                integer = i12;
            }
        } else {
            i10 = zzafVar.zzu;
        }
        this.zzD = new zzda(integer, integer2, i10, f10);
        this.zzf.zzc(zzafVar.zzt);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzac() {
        this.zzq = false;
        int i10 = zzew.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzad(zzgr zzgrVar) {
        this.zzy++;
        int i10 = zzew.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final boolean zzaf(long j10, long j11, zzqu zzquVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, zzaf zzafVar) throws zzhj {
        boolean z12;
        int iZzd;
        zzquVar.getClass();
        if (this.zzt == -9223372036854775807L) {
            this.zzt = j10;
        }
        if (j12 != this.zzz) {
            this.zzf.zzd(j12);
            this.zzz = j12;
        }
        long jZzai = zzai();
        long j13 = j12 - jZzai;
        if (z10 && !z11) {
            zzaA(zzquVar, i10, j13);
            return true;
        }
        boolean z13 = zzbc() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long jZzah = (long) ((j12 - j10) / ((double) zzah()));
        if (z13) {
            jZzah -= jElapsedRealtime - j11;
        }
        if (this.zzm == this.zzn) {
            if (!zzaI(jZzah)) {
                return false;
            }
            zzaA(zzquVar, i10, j13);
            zzaC(jZzah);
            return true;
        }
        long j14 = jElapsedRealtime - this.zzA;
        boolean z14 = this.zzs ? !this.zzq : z13 || this.zzr;
        if (this.zzu == -9223372036854775807L && j10 >= jZzai && (z14 || (z13 && zzaI(jZzah) && j14 > 100000))) {
            long jNanoTime = System.nanoTime();
            if (zzew.zza >= 21) {
                zzaz(zzquVar, i10, j13, jNanoTime);
            } else {
                zzay(zzquVar, i10, j13);
            }
            zzaC(jZzah);
            return true;
        }
        if (!z13 || j10 == this.zzt) {
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        long jZza = this.zzf.zza((jZzah * 1000) + jNanoTime2);
        long j15 = (jZza - jNanoTime2) / 1000;
        long j16 = this.zzu;
        if (j15 < -500000 && !z11 && (iZzd = zzd(j10)) != 0) {
            if (j16 != -9223372036854775807L) {
                zzhb zzhbVar = ((zzra) this).zza;
                zzhbVar.zzd += iZzd;
                zzhbVar.zzf += this.zzy;
            } else {
                ((zzra) this).zza.zzj++;
                zzaB(iZzd, this.zzy);
            }
            zzat();
            return false;
        }
        if (zzaI(j15) && !z11) {
            if (j16 != -9223372036854775807L) {
                zzaA(zzquVar, i10, j13);
                z12 = true;
            } else {
                int i13 = zzew.zza;
                Trace.beginSection("dropVideoBuffer");
                zzquVar.zzn(i10, false);
                Trace.endSection();
                z12 = true;
                zzaB(0, 1);
            }
            zzaC(j15);
            return z12;
        }
        if (zzew.zza >= 21) {
            if (j15 >= 50000) {
                return false;
            }
            zzaz(zzquVar, i10, j13, jZza);
            zzaC(j15);
            return true;
        }
        if (j15 >= 30000) {
            return false;
        }
        if (j15 > 11000) {
            try {
                Thread.sleep(((-10000) + j15) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        zzay(zzquVar, i10, j13);
        zzaC(j15);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final zzqv zzak(Throwable th2, zzqx zzqxVar) {
        return new zzxo(th2, zzqxVar, this.zzm);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    @TargetApi(29)
    public final void zzam(zzgr zzgrVar) {
        if (this.zzl) {
            ByteBuffer byteBuffer = zzgrVar.zze;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zzqu zzquVarZzaj = zzaj();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zzquVarZzaj.zzp(bundle);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzao(long j10) {
        super.zzao(j10);
        this.zzy--;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzap(zzaf zzafVar) {
        this.zzh.zzb(zzafVar);
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final void zzar() {
        super.zzar();
        this.zzy = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzra
    public final boolean zzav(zzqx zzqxVar) {
        return this.zzm != null || zzaJ(zzqxVar);
    }

    public final void zzax() {
        this.zzs = true;
        if (this.zzq) {
            return;
        }
        this.zzq = true;
        this.zzg.zzq(this.zzm);
        this.zzo = true;
    }

    public final void zzay(zzqu zzquVar, int i10, long j10) {
        zzaF(this.zzD);
        int i11 = zzew.zza;
        Trace.beginSection("releaseOutputBuffer");
        zzquVar.zzn(i10, true);
        Trace.endSection();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        ((zzra) this).zza.zze++;
        this.zzx = 0;
        zzax();
    }

    public final void zzaz(zzqu zzquVar, int i10, long j10, long j11) {
        zzaF(this.zzD);
        int i11 = zzew.zza;
        Trace.beginSection("releaseOutputBuffer");
        zzquVar.zzm(i10, j11);
        Trace.endSection();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        ((zzra) this).zza.zze++;
        this.zzx = 0;
        zzax();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.gms.internal.ads.zzqu] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.google.android.gms.internal.ads.zzyd] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.google.android.gms.internal.ads.zzxv] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzha, com.google.android.gms.internal.ads.zzkj
    public final void zzp(int i10, Object obj) throws zzhj {
        if (i10 != 1) {
            if (i10 == 7) {
                this.zzG = (zzxw) obj;
                return;
            }
            if (i10 == 10) {
                int iIntValue = ((Integer) obj).intValue();
                if (this.zzF != iIntValue) {
                    this.zzF = iIntValue;
                    return;
                }
                return;
            }
            if (i10 == 13) {
                obj.getClass();
                return;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    return;
                }
                this.zzf.zzj(((Integer) obj).intValue());
                return;
            } else {
                int iIntValue2 = ((Integer) obj).intValue();
                this.zzp = iIntValue2;
                zzqu zzquVarZzaj = zzaj();
                if (zzquVarZzaj != null) {
                    zzquVarZzaj.zzq(iIntValue2);
                    return;
                }
                return;
            }
        }
        ?? Zza = obj instanceof Surface ? (Surface) obj : 0;
        if (Zza == 0) {
            zzxv zzxvVar = this.zzn;
            if (zzxvVar != null) {
                Zza = zzxvVar;
            } else {
                zzqx zzqxVarZzal = zzal();
                if (zzqxVarZzal != null && zzaJ(zzqxVarZzal)) {
                    Zza = zzxv.zza(this.zze, zzqxVarZzal.zzf);
                    this.zzn = Zza;
                }
            }
        }
        if (this.zzm == Zza) {
            if (Zza == 0 || Zza == this.zzn) {
                return;
            }
            zzaG();
            if (this.zzo) {
                this.zzg.zzq(this.zzm);
                return;
            }
            return;
        }
        this.zzm = Zza;
        this.zzf.zzi(Zza);
        this.zzo = false;
        int iZzbc = zzbc();
        ?? Zzaj = zzaj();
        if (Zzaj != 0) {
            if (zzew.zza < 23 || Zza == 0 || this.zzk) {
                zzaq();
                zzan();
            } else {
                Zzaj.zzo(Zza);
            }
        }
        if (Zza == 0 || Zza == this.zzn) {
            this.zzE = null;
            this.zzq = false;
            int i11 = zzew.zza;
        } else {
            zzaG();
            this.zzq = false;
            int i12 = zzew.zza;
            if (iZzbc == 2) {
                this.zzu = -9223372036854775807L;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzs() {
        this.zzE = null;
        this.zzq = false;
        int i10 = zzew.zza;
        this.zzo = false;
        try {
            super.zzs();
        } finally {
            this.zzg.zzc(((zzra) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzt(boolean z10, boolean z11) {
        super.zzt(z10, z11);
        zzk();
        this.zzg.zze(((zzra) this).zza);
        this.zzr = z11;
        this.zzs = false;
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    public final void zzu(long j10, boolean z10) {
        super.zzu(j10, z10);
        this.zzq = false;
        int i10 = zzew.zza;
        this.zzf.zzf();
        this.zzz = -9223372036854775807L;
        this.zzt = -9223372036854775807L;
        this.zzx = 0;
        this.zzu = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzra, com.google.android.gms.internal.ads.zzha
    @TargetApi(17)
    public final void zzv() {
        try {
            super.zzv();
            if (this.zzn != null) {
            }
        } finally {
            if (this.zzn != null) {
                zzaH();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final void zzw() {
        this.zzw = 0;
        this.zzv = SystemClock.elapsedRealtime();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        this.zzB = 0L;
        this.zzC = 0;
        this.zzf.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final void zzx() {
        this.zzu = -9223372036854775807L;
        if (this.zzw > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.zzg.zzd(this.zzw, jElapsedRealtime - this.zzv);
            this.zzw = 0;
            this.zzv = jElapsedRealtime;
        }
        int i10 = this.zzC;
        if (i10 != 0) {
            this.zzg.zzr(this.zzB, i10);
            this.zzB = 0L;
            this.zzC = 0;
        }
        this.zzf.zzh();
    }
}
