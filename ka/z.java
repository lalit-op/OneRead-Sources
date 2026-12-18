package ka;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f13456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f13458c;
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f13459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f13460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f13461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f13462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HashMap<String, String> f13463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f13464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f13465k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f13466l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f13467m;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f13456a = i10;
        String str = Build.DEVICE;
        f13457b = str;
        String str2 = Build.MANUFACTURER;
        f13458c = str2;
        String str3 = Build.MODEL;
        d = str3;
        StringBuilder sbF = a.a.f(a.j.f(str2, a.j.f(str3, a.j.f(str, 17))), str, ", ", str3, ", ");
        sbF.append(str2);
        sbF.append(", ");
        sbF.append(i10);
        f13459e = sbF.toString();
        f13460f = new byte[0];
        f13461g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        f13462h = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f13464j = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", FacebookMediationAdapter.KEY_ID, "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f13465k = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f13466l = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f13467m = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, ShapeTypes.BORDER_CALLOUT_2, ShapeTypes.WEDGE_ELLIPSE_CALLOUT, ShapeTypes.LEFT_RIGHT_RIBBON, ShapeTypes.CLOUD, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, UnknownRecord.BITMAP_00E9, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, ShapeTypes.FLOW_CHART_MERGE, ShapeTypes.FLOW_CHART_DELAY, 153, ShapeTypes.FLOW_CHART_PREPARATION, ShapeTypes.FLOW_CHART_TERMINATOR, ShapeTypes.DOUBLE_WAVE, ShapeTypes.FLOW_CHART_DECISION, ShapeTypes.ACTION_BUTTON_BEGINNING, ShapeTypes.FUNNEL, ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, ShapeTypes.ACTION_BUTTON_BLANK, ShapeTypes.MATH_EQUAL, ShapeTypes.MATH_DIVIDE, ShapeTypes.CHART_STAR, 189, 199, 192, 201, 206, 219, 220, 213, 210, FunctionEval.FunctionID.EXTERNAL_FUNC, 248, 241, 246, 227, 228, 237, 234, ShapeTypes.SQUARE_TABS, ShapeTypes.MATH_PLUS, ShapeTypes.CHART_X, 190, ShapeTypes.ACTION_BUTTON_SOUND, ShapeTypes.ACTION_BUTTON_MOVIE, ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, ShapeTypes.ACTION_BUTTON_HOME, ShapeTypes.FLOW_CHART_CONNECTOR, ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 129, ShapeTypes.FLOW_CHART_INPUT_OUTPUT, ShapeTypes.FLOW_CHART_OR, 148, ShapeTypes.FLOW_CHART_DISPLAY, ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, ShapeTypes.ACCENT_BORDER_CALLOUT_2, ShapeTypes.ACCENT_BORDER_CALLOUT_3, ShapeTypes.ELLIPSE_RIBBON_2, ShapeTypes.RIBBON, ShapeTypes.FLOW_CHART_DOCUMENT, ShapeTypes.FLOW_CHART_MANUAL_OPERATION, ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 128, ShapeTypes.FLOW_CHART_SORT, ShapeTypes.FLOW_CHART_SUMMING_JUNCTION, ShapeTypes.FLOW_CHART_MAGNETIC_DISK, ShapeTypes.FLOW_CHART_MAGNETIC_DRUM, ShapeTypes.MATH_MINUS, ShapeTypes.CORNER_TABS, 191, ShapeTypes.PLAQUE_TABS, ShapeTypes.GEAR_6, ShapeTypes.ACTION_BUTTON_DOCUMENT, ShapeTypes.ACTION_BUTTON_HELP, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, ShapeTypes.WEDGE_RECT_CALLOUT, ShapeTypes.ACCENT_BORDER_CALLOUT_1, ShapeTypes.RIBBON_2, ShapeTypes.ELLIPSE_RIBBON, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.BORDER_CALLOUT_3, ShapeTypes.CLOUD_CALLOUT, ShapeTypes.VERTICAL_SCROLL, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, ShapeTypes.GEAR_9, ShapeTypes.ACTION_BUTTON_RETURN, 160, ShapeTypes.ACTION_BUTTON_END, ShapeTypes.MATH_MULTIPLY, ShapeTypes.MATH_NOT_EQUAL, 188, ShapeTypes.CHART_PLUS, ShapeTypes.FLOW_CHART_EXTRACT, ShapeTypes.FLOW_CHART_PUNCHED_TAPE, ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, ShapeTypes.FLOW_CHART_MULTIDOCUMENT, ShapeTypes.FLOW_CHART_MANUAL_INPUT, ShapeTypes.FLOW_CHART_PROCESS, ShapeTypes.PLUS, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, UnknownRecord.PHONETICPR_00EF, 250, 253, 244, 243};
    }

    public static long A(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    public static String B(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strQ = a0.a.Q(str);
        int i10 = 0;
        String str2 = strQ.split("-", 2)[0];
        if (f13463i == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f13464j;
            HashMap<String, String> map = new HashMap<>(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i11 = 0; i11 < strArr.length; i11 += 2) {
                map.put(strArr[i11], strArr[i11 + 1]);
            }
            f13463i = map;
        }
        String str4 = f13463i.get(str2);
        if (str4 != null) {
            String strValueOf = String.valueOf(strQ.substring(str2.length()));
            strQ = strValueOf.length() != 0 ? str4.concat(strValueOf) : new String(str4);
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strQ;
        }
        while (true) {
            String[] strArr2 = f13465k;
            if (i10 >= strArr2.length) {
                return strQ;
            }
            if (strQ.startsWith(strArr2[i10])) {
                String strValueOf2 = String.valueOf(strArr2[i10 + 1]);
                String strValueOf3 = String.valueOf(strQ.substring(strArr2[i10].length()));
                return strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
            }
            i10 += 2;
        }
    }

    public static Object[] C(int i10, Object[] objArr) {
        a.c(i10 <= objArr.length);
        return Arrays.copyOf(objArr, i10);
    }

    public static void D(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static long E(long j10, long j11, long j12) {
        if (j12 >= j11 && j12 % j11 == 0) {
            return j10 / (j12 / j11);
        }
        if (j12 < j11 && j11 % j12 == 0) {
            return (j11 / j12) * j10;
        }
        return (long) (j10 * (j11 / j12));
    }

    public static void F(long[] jArr, long j10) {
        int i10 = 0;
        if (j10 >= 1000000 && j10 % 1000000 == 0) {
            long j11 = j10 / 1000000;
            while (i10 < jArr.length) {
                jArr[i10] = jArr[i10] / j11;
                i10++;
            }
            return;
        }
        if (j10 >= 1000000 || 1000000 % j10 != 0) {
            double d10 = 1000000 / j10;
            while (i10 < jArr.length) {
                jArr[i10] = (long) (jArr[i10] * d10);
                i10++;
            }
            return;
        }
        long j12 = 1000000 / j10;
        while (i10 < jArr.length) {
            jArr[i10] = jArr[i10] * j12;
            i10++;
        }
    }

    public static String[] G(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
    }

    public static long H(long j10) {
        return (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int b(long[] jArr, long j10, boolean z10) {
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
        return z10 ? iBinarySearch - 1 : iBinarySearch;
    }

    public static int c(d9.e eVar, long j10) {
        int i10 = eVar.f10318a - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            if (eVar.b(i12) < j10) {
                i11 = i12 + 1;
            } else {
                i10 = i12 - 1;
            }
        }
        int i13 = i10 + 1;
        if (i13 < eVar.f10318a && eVar.b(i13) == j10) {
            return i13;
        }
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    public static int d(List list, Long l10, boolean z10) {
        int i10;
        int iBinarySearch = Collections.binarySearch(list, l10);
        if (iBinarySearch < 0) {
            i10 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (((Comparable) list.get(iBinarySearch)).compareTo(l10) == 0);
            i10 = iBinarySearch + 1;
        }
        return z10 ? Math.max(0, i10) : i10;
    }

    public static int e(int[] iArr, int i10) {
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            return -(iBinarySearch + 2);
        }
        do {
            iBinarySearch--;
            if (iBinarySearch < 0) {
                break;
            }
        } while (iArr[iBinarySearch] == i10);
        return iBinarySearch;
    }

    public static int f(long[] jArr, long j10, boolean z10) {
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
        return z10 ? Math.max(0, i10) : i10;
    }

    public static float g(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    public static int h(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    public static long i(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    public static boolean j(Object obj, Object[] objArr) {
        for (Object obj2 : objArr) {
            if (a(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static Handler k(Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        a.f(looperMyLooper);
        return new Handler(looperMyLooper, callback);
    }

    public static String l(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String m(int i10, int i11, byte[] bArr) {
        return new String(bArr, i10, i11, com.google.common.base.b.f8160c);
    }

    public static int n(int i10) {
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
                int i11 = f13456a;
                return (i11 < 23 && i11 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static int o(int i10, String str) {
        int i11 = 0;
        for (String str2 : G(str)) {
            if (i10 == n.h(n.d(str2))) {
                i11++;
            }
        }
        return i11;
    }

    public static String p(int i10, String str) {
        String[] strArrG = G(str);
        if (strArrG.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrG) {
            if (i10 == n.h(n.d(str2))) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    public static int q(int i10) {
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

    public static long r(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    public static int s(int i10) {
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

    public static int t(int i10, int i11) {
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
        return i11 * 2;
    }

    public static long u(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    public static int v(int i10) {
        if (i10 == 13) {
            return 1;
        }
        switch (i10) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static byte[] w(String str) {
        return str.getBytes(com.google.common.base.b.f8160c);
    }

    public static boolean x(q qVar, q qVar2, Inflater inflater) {
        int i10 = qVar.f13438c - qVar.f13437b;
        if (i10 <= 0) {
            return false;
        }
        if (qVar2.f13436a.length < i10) {
            qVar2.a(i10 * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        byte[] bArr = qVar.f13436a;
        int i11 = qVar.f13437b;
        inflater.setInput(bArr, i11, qVar.f13438c - i11);
        int iInflate = 0;
        while (true) {
            try {
                byte[] bArr2 = qVar2.f13436a;
                iInflate += inflater.inflate(bArr2, iInflate, bArr2.length - iInflate);
                if (inflater.finished()) {
                    qVar2.A(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    byte[] bArr3 = qVar2.f13436a;
                    if (iInflate == bArr3.length) {
                        qVar2.a(bArr3.length * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th2) {
                inflater.reset();
                throw th2;
            }
        }
    }

    public static boolean y(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4;
    }

    public static boolean z(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }
}
