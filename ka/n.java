package ka;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<a> f13403a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f13404b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static final class a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13406b;

        public b(int i10, int i11) {
            this.f13405a = i10;
            this.f13406b = i11;
        }

        public final int a() {
            int i10 = this.f13406b;
            if (i10 == 2) {
                return 10;
            }
            if (i10 == 5) {
                return 11;
            }
            if (i10 == 29) {
                return 12;
            }
            if (i10 == 42) {
                return 16;
            }
            if (i10 != 22) {
                return i10 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    public static boolean a(String str, String str2) {
        b bVarF;
        int iA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (bVarF = f(str2)) == null || (iA = bVarF.a()) == 0 || iA == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] strArrG = z.G(str);
        StringBuilder sb2 = new StringBuilder();
        for (String str3 : strArrG) {
            if (str2.equals(d(str3))) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str3);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    public static int c(String str, String str2) {
        b bVarF;
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarF = f(str2)) == null) {
                    return 0;
                }
                return bVarF.a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String d(String str) {
        b bVarF;
        String strE = null;
        if (str == null) {
            return null;
        }
        String strQ = a0.a.Q(str.trim());
        if (strQ.startsWith("avc1") || strQ.startsWith("avc3")) {
            return "video/avc";
        }
        if (strQ.startsWith("hev1") || strQ.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strQ.startsWith("dvav") || strQ.startsWith("dva1") || strQ.startsWith("dvhe") || strQ.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strQ.startsWith("av01")) {
            return "video/av01";
        }
        if (strQ.startsWith("vp9") || strQ.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strQ.startsWith("vp8") || strQ.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strQ.startsWith("mp4a")) {
            if (strQ.startsWith("mp4a.") && (bVarF = f(strQ)) != null) {
                strE = e(bVarF.f13405a);
            }
            return strE == null ? "audio/mp4a-latm" : strE;
        }
        if (strQ.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strQ.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strQ.startsWith("ac-3") || strQ.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strQ.startsWith("ec-3") || strQ.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strQ.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strQ.startsWith("ac-4") || strQ.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strQ.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strQ.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strQ.startsWith("dtsh") || strQ.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strQ.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strQ.startsWith("opus")) {
            return "audio/opus";
        }
        if (strQ.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strQ.startsWith("flac")) {
            return "audio/flac";
        }
        if (strQ.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strQ.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strQ.contains("cea708")) {
            return "application/cea-708";
        }
        if (strQ.contains("eia608") || strQ.contains("cea608")) {
            return "application/cea-608";
        }
        ArrayList<a> arrayList = f13403a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (strQ.startsWith(null)) {
                break;
            }
        }
        return null;
    }

    public static String e(int i10) {
        if (i10 == 32) {
            return "video/mp4v-es";
        }
        if (i10 == 33) {
            return "video/avc";
        }
        if (i10 == 35) {
            return "video/hevc";
        }
        if (i10 == 64) {
            return "audio/mp4a-latm";
        }
        if (i10 == 163) {
            return "video/wvc1";
        }
        if (i10 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i10 == 165) {
            return "audio/ac3";
        }
        if (i10 == 166) {
            return "audio/eac3";
        }
        switch (i10) {
            case 96:
            case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
            case ShapeTypes.BENT_CONNECTOR_3 /* 98 */:
            case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i10) {
                    case ShapeTypes.ACTION_BUTTON_RETURN /* 169 */:
                    case ShapeTypes.ACTION_BUTTON_MOVIE /* 172 */:
                        return "audio/vnd.dts";
                    case ShapeTypes.ACTION_BUTTON_DOCUMENT /* 170 */:
                    case ShapeTypes.ACTION_BUTTON_SOUND /* 171 */:
                        return "audio/vnd.dts.hd";
                    case ShapeTypes.GEAR_6 /* 173 */:
                        return "audio/opus";
                    case ShapeTypes.GEAR_9 /* 174 */:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static b f(String str) {
        Matcher matcher = f13404b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new b(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (k(str)) {
            return 2;
        }
        if (j(str)) {
            return 3;
        }
        if ("image".equals(g(str))) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList<a> arrayList = f13403a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    public static boolean i(String str) {
        return "audio".equals(g(str));
    }

    public static boolean j(String str) {
        return "text".equals(g(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean k(String str) {
        return "video".equals(g(str));
    }
}
