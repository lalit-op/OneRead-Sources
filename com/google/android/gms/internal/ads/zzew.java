package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.exoplayer2.PlaybackException;
import com.my.target.ads.Reward;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzew {
    public static final int zza;
    public static final String zzb;
    public static final String zzc;
    public static final String zzd;
    public static final String zze;
    public static final byte[] zzf;
    private static final Pattern zzg;
    private static final Pattern zzh;
    private static final Pattern zzi;
    private static final Pattern zzj;
    private static HashMap zzk;
    private static final String[] zzl;
    private static final String[] zzm;
    private static final int[] zzn;
    private static final int[] zzo;

    static {
        int i10 = Build.VERSION.SDK_INT;
        zza = i10;
        String str = Build.DEVICE;
        zzb = str;
        String str2 = Build.MANUFACTURER;
        zzc = str2;
        String str3 = Build.MODEL;
        zzd = str3;
        zze = str + ", " + str3 + ", " + str2 + ", " + i10;
        zzf = new byte[0];
        zzg = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        zzh = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        zzi = Pattern.compile("%([A-Fa-f0-9]{2})");
        zzj = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        zzl = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", FacebookMediationAdapter.KEY_ID, "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        zzm = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        zzn = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        zzo = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, ShapeTypes.BORDER_CALLOUT_2, ShapeTypes.WEDGE_ELLIPSE_CALLOUT, ShapeTypes.LEFT_RIGHT_RIBBON, ShapeTypes.CLOUD, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, UnknownRecord.BITMAP_00E9, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, ShapeTypes.FLOW_CHART_MERGE, ShapeTypes.FLOW_CHART_DELAY, 153, ShapeTypes.FLOW_CHART_PREPARATION, ShapeTypes.FLOW_CHART_TERMINATOR, ShapeTypes.DOUBLE_WAVE, ShapeTypes.FLOW_CHART_DECISION, ShapeTypes.ACTION_BUTTON_BEGINNING, ShapeTypes.FUNNEL, ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, ShapeTypes.ACTION_BUTTON_BLANK, ShapeTypes.MATH_EQUAL, ShapeTypes.MATH_DIVIDE, ShapeTypes.CHART_STAR, 189, 199, 192, 201, 206, 219, 220, 213, 210, FunctionEval.FunctionID.EXTERNAL_FUNC, 248, 241, 246, 227, 228, 237, 234, ShapeTypes.SQUARE_TABS, ShapeTypes.MATH_PLUS, ShapeTypes.CHART_X, 190, ShapeTypes.ACTION_BUTTON_SOUND, ShapeTypes.ACTION_BUTTON_MOVIE, ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, ShapeTypes.ACTION_BUTTON_HOME, ShapeTypes.FLOW_CHART_CONNECTOR, ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 129, ShapeTypes.FLOW_CHART_INPUT_OUTPUT, ShapeTypes.FLOW_CHART_OR, 148, ShapeTypes.FLOW_CHART_DISPLAY, ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, ShapeTypes.ACCENT_BORDER_CALLOUT_2, ShapeTypes.ACCENT_BORDER_CALLOUT_3, ShapeTypes.ELLIPSE_RIBBON_2, ShapeTypes.RIBBON, ShapeTypes.FLOW_CHART_DOCUMENT, ShapeTypes.FLOW_CHART_MANUAL_OPERATION, ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 128, ShapeTypes.FLOW_CHART_SORT, ShapeTypes.FLOW_CHART_SUMMING_JUNCTION, ShapeTypes.FLOW_CHART_MAGNETIC_DISK, ShapeTypes.FLOW_CHART_MAGNETIC_DRUM, ShapeTypes.MATH_MINUS, ShapeTypes.CORNER_TABS, 191, ShapeTypes.PLAQUE_TABS, ShapeTypes.GEAR_6, ShapeTypes.ACTION_BUTTON_DOCUMENT, ShapeTypes.ACTION_BUTTON_HELP, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, ShapeTypes.WEDGE_RECT_CALLOUT, ShapeTypes.ACCENT_BORDER_CALLOUT_1, ShapeTypes.RIBBON_2, ShapeTypes.ELLIPSE_RIBBON, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.BORDER_CALLOUT_3, ShapeTypes.CLOUD_CALLOUT, ShapeTypes.VERTICAL_SCROLL, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, ShapeTypes.GEAR_9, ShapeTypes.ACTION_BUTTON_RETURN, 160, ShapeTypes.ACTION_BUTTON_END, ShapeTypes.MATH_MULTIPLY, ShapeTypes.MATH_NOT_EQUAL, 188, ShapeTypes.CHART_PLUS, ShapeTypes.FLOW_CHART_EXTRACT, ShapeTypes.FLOW_CHART_PUNCHED_TAPE, ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, ShapeTypes.FLOW_CHART_MULTIDOCUMENT, ShapeTypes.FLOW_CHART_MANUAL_INPUT, ShapeTypes.FLOW_CHART_PROCESS, ShapeTypes.PLUS, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, UnknownRecord.PHONETICPR_00EF, 250, 253, 244, 243};
    }

    public static Intent zzA(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return zza < 33 ? context.registerReceiver(broadcastReceiver, intentFilter) : context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    public static Point zzB(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && zzY(context)) {
            String strZzaj = zzaj(zza < 28 ? "sys.display-size" : "vendor.display-size");
            if (!TextUtils.isEmpty(strZzaj)) {
                try {
                    String[] strArrSplit = strZzaj.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                zzee.zzb("Util", "Invalid display size: ".concat(String.valueOf(strZzaj)));
            }
            if ("Sony".equals(zzc) && zzd.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        if (zza < 23) {
            display.getRealSize(point);
            return point;
        }
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
        return point;
    }

    public static Handler zzC(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static Handler zzD(Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        zzdl.zzb(looperMyLooper);
        return new Handler(looperMyLooper, null);
    }

    public static Looper zzE() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static zzaf zzF(int i10, int i11, int i12) {
        zzad zzadVar = new zzad();
        zzadVar.zzS("audio/raw");
        zzadVar.zzw(i11);
        zzadVar.zzT(i12);
        zzadVar.zzN(i10);
        return zzadVar.zzY();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:4:0x0018  */
    public static zzcc zzG(zzcg zzcgVar, zzcc zzccVar) {
        boolean z10;
        boolean z11;
        boolean zZzA = zzcgVar.zzA();
        boolean zZzd = zzcgVar.zzd();
        zzm zzmVar = (zzm) zzcgVar;
        zzcn zzcnVarZzq = zzmVar.zzq();
        if (zzcnVarZzq.zzo()) {
            z10 = false;
        } else {
            int iZzg = zzmVar.zzg();
            zzmVar.zzk();
            zzmVar.zzz();
            if (zzcnVarZzq.zzk(iZzg, 0, false) != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        zzcn zzcnVarZzq2 = zzmVar.zzq();
        if (zzcnVarZzq2.zzo()) {
            z11 = false;
        } else {
            int iZzg2 = zzmVar.zzg();
            zzmVar.zzk();
            zzmVar.zzz();
            if (zzcnVarZzq2.zzj(iZzg2, 0, false) != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        boolean zZzc = zzcgVar.zzc();
        boolean zZzb = zzcgVar.zzb();
        boolean zZzo = zzcgVar.zzq().zzo();
        zzca zzcaVar = new zzca();
        zzcaVar.zzb(zzccVar);
        boolean z12 = !zZzA;
        zzcaVar.zzd(4, z12);
        zzcaVar.zzd(5, zZzd && !zZzA);
        zzcaVar.zzd(6, z10 && !zZzA);
        zzcaVar.zzd(7, !zZzo && (z10 || !zZzc || zZzd) && !zZzA);
        zzcaVar.zzd(8, z11 && !zZzA);
        zzcaVar.zzd(9, !zZzo && (z11 || (zZzc && zZzb)) && !zZzA);
        zzcaVar.zzd(10, z12);
        zzcaVar.zzd(11, zZzd && !zZzA);
        zzcaVar.zzd(12, zZzd && !zZzA);
        return zzcaVar.zze();
    }

    @EnsuresNonNull({"#1"})
    public static Object zzH(Object obj) {
        return obj;
    }

    public static String zzI(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String zzJ(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, zzfnh.zzc);
    }

    public static String zzK(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (true) {
            int length = objArr.length;
            if (i10 >= length) {
                return sb2.toString();
            }
            sb2.append(objArr[i10].getClass().getSimpleName());
            if (i10 < length - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }

    public static String zzL(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return zzfnb.zzb(networkCountryIso);
            }
        }
        return zzfnb.zzb(Locale.getDefault().getCountry());
    }

    public static String zzM(int i10) {
        if (i10 == 0) {
            return "NO";
        }
        if (i10 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i10 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i10 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i10 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static String zzN(Locale locale) {
        return zza >= 21 ? locale.toLanguageTag() : locale.toString();
    }

    public static String zzO(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return Reward.DEFAULT;
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            default:
                return "camera motion";
        }
    }

    public static String zzP(int i10) {
        return Integer.toString(i10, 36);
    }

    public static String zzQ(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strZza = zzfnb.zza(str);
        int i10 = 0;
        String str2 = strZza.split("-", 2)[0];
        if (zzk == null) {
            zzk = zzak();
        }
        String str3 = (String) zzk.get(str2);
        if (str3 != null) {
            strZza = str3.concat(String.valueOf(strZza.substring(str2.length())));
            str2 = str3;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strZza;
        }
        while (true) {
            String[] strArr = zzm;
            int length = strArr.length;
            if (i10 >= 18) {
                return strZza;
            }
            if (strZza.startsWith(strArr[i10])) {
                return String.valueOf(strArr[i10 + 1]).concat(String.valueOf(strZza.substring(strArr[i10].length())));
            }
            i10 += 2;
        }
    }

    public static ExecutorService zzR(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.google.android.gms.internal.ads.zzev
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, str);
            }
        });
    }

    public static void zzS(long[] jArr, long j10, long j11) {
        int i10 = 0;
        if (j11 >= 1000000 && j11 % 1000000 == 0) {
            long j12 = j11 / 1000000;
            while (i10 < jArr.length) {
                jArr[i10] = jArr[i10] / j12;
                i10++;
            }
            return;
        }
        if (j11 < 1000000 && 1000000 % j11 == 0) {
            long j13 = 1000000 / j11;
            while (i10 < jArr.length) {
                jArr[i10] = jArr[i10] * j13;
                i10++;
            }
            return;
        }
        double d = j11;
        while (i10 < jArr.length) {
            jArr[i10] = (long) (jArr[i10] * (1000000.0d / d));
            i10++;
        }
    }

    public static void zzT(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static boolean zzU(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean zzV(int i10) {
        return i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    public static boolean zzW(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    public static boolean zzX(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static boolean zzY(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static boolean zzZ(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static float zza(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    public static boolean zzaa(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static byte[] zzab(String str) {
        return str.getBytes(zzfnh.zzc);
    }

    public static byte[] zzac(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    @EnsuresNonNull({"#1"})
    public static Object[] zzad(Object[] objArr) {
        return objArr;
    }

    public static Object[] zzae(Object[] objArr, Object[] objArr2) {
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
        return objArrCopyOf;
    }

    public static Object[] zzaf(Object[] objArr, int i10) {
        zzdl.zzd(i10 <= objArr.length);
        return Arrays.copyOf(objArr, i10);
    }

    public static String[] zzag() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = zza >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{zzN(configuration.locale)};
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            strArrSplit[i10] = zzQ(strArrSplit[i10]);
        }
        return strArrSplit;
    }

    public static String[] zzah(String str, String str2) {
        return str.split(str2, -1);
    }

    public static String[] zzai(String str, String str2) {
        return str.split(str2, 2);
    }

    private static String zzaj(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e4) {
            zzee.zzc("Util", "Failed to read system property ".concat(str), e4);
            return null;
        }
    }

    private static HashMap zzak() {
        String[] iSOLanguages = Locale.getISOLanguages();
        int length = iSOLanguages.length;
        int length2 = zzl.length;
        HashMap map = new HashMap(length + 88);
        int i10 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = zzl;
            int length3 = strArr.length;
            if (i10 >= 88) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    public static int zzb(long[] jArr, long j10, boolean z10, boolean z11) {
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        do {
            iBinarySearch++;
            if (iBinarySearch >= jArr.length) {
                break;
            }
        } while (jArr[iBinarySearch] == j10);
        return !z10 ? iBinarySearch : iBinarySearch - 1;
    }

    public static int zzc(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (iArr[iBinarySearch] == i10);
            i11 = z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    public static int zzd(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i10 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (jArr[iBinarySearch] == j10);
            i10 = iBinarySearch + 1;
        }
        return z11 ? Math.max(0, i10) : i10;
    }

    public static int zze(int i10, int i11) {
        return ((i10 + i11) - 1) / i11;
    }

    public static int zzf(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    public static int zzg(byte[] bArr, int i10, int i11, int i12) {
        int i13 = -1;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = zzn[(i13 >>> 24) ^ (bArr[i14] & 255)] ^ (i13 << 8);
        }
        return i13;
    }

    public static int zzh(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 < i11) {
            i13 = zzo[i13 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i13;
    }

    public static int zzi(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    @SuppressLint({"InlinedApi"})
    public static int zzj(int i10) {
        if (i10 == 12) {
            return 743676;
        }
        switch (i10) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    public static int zzk(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    public static int zzl(int i10) {
        if (i10 == 2 || i10 == 4) {
            return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i10 == 10) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i10 == 7) {
            return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i10 == 8) {
            return 6003;
        }
        switch (i10) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
            default:
                switch (i10) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
                }
        }
    }

    public static int zzm(String str) {
        String[] strArrSplit;
        int length;
        int i10 = 0;
        if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrSplit[length + (-2)]);
        str2.getClass();
        try {
            i10 = Integer.parseInt(str2);
            if (z10) {
                return -i10;
            }
        } catch (NumberFormatException unused) {
        }
        return i10;
    }

    public static int zzn(int i10) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 2;
        }
        if (i10 != 24) {
            return i10 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static int zzo(int i10, int i11) {
        if (i10 != 2) {
            if (i10 == 3) {
                return i11;
            }
            if (i10 != 4) {
                if (i10 != 268435456) {
                    if (i10 == 536870912) {
                        return i11 * 3;
                    }
                    if (i10 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i11 * 4;
        }
        return i11 + i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    public static int zzp(Uri uri) {
        byte b10;
        int i10;
        String scheme = uri.getScheme();
        if (scheme != null && zzfnb.zzc("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            switch (zzfnb.zza(lastPathSegment.substring(iLastIndexOf + 1))) {
                case "ism":
                    b10 = 2;
                    break;
                case "mpd":
                    b10 = 0;
                    break;
                case "isml":
                    b10 = 3;
                    break;
                case "m3u8":
                    b10 = 1;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                i10 = 0;
            } else if (b10 != 1) {
                i10 = (b10 == 2 || b10 == 3) ? 1 : 4;
            } else {
                i10 = 2;
            }
            if (i10 != 4) {
                return i10;
            }
        }
        Pattern pattern = zzj;
        String path = uri.getPath();
        path.getClass();
        Matcher matcher = pattern.matcher(path);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static long zzq(long j10, long j11, long j12) {
        long j13 = j10 + j11;
        if (((j10 ^ j13) & (j11 ^ j13)) < 0) {
            return Long.MAX_VALUE;
        }
        return j13;
    }

    public static long zzr(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    public static long zzs(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    public static long zzt(long j10) {
        return j10 == -9223372036854775807L ? System.currentTimeMillis() : j10 + SystemClock.elapsedRealtime();
    }

    public static long zzu(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    public static long zzv(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    public static long zzw(long j10, long j11, long j12) {
        if (j12 >= j11 && j12 % j11 == 0) {
            return j10 / (j12 / j11);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return (j11 / j12) * j10;
        }
        return (long) ((j11 / j12) * j10);
    }

    public static long zzx(long j10, long j11, long j12) {
        long j13 = j10 - j11;
        if (((j10 ^ j13) & (j11 ^ j10)) < 0) {
            return Long.MIN_VALUE;
        }
        return j13;
    }

    public static long zzy(int i10, int i11) {
        long j10 = ((long) i10) & 4294967295L;
        return (((long) i11) & 4294967295L) | (j10 << 32);
    }

    public static long zzz(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }
}
