package e8;

import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e8.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0109a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10726a;

        static {
            int[] iArr = new int[LanCode.values().length];
            iArr[LanCode.EN.ordinal()] = 1;
            iArr[LanCode.AR.ordinal()] = 2;
            iArr[LanCode.ES.ordinal()] = 3;
            iArr[LanCode.FR.ordinal()] = 4;
            iArr[LanCode.IN.ordinal()] = 5;
            iArr[LanCode.IT.ordinal()] = 6;
            iArr[LanCode.MS.ordinal()] = 7;
            iArr[LanCode.PT_BR.ordinal()] = 8;
            iArr[LanCode.RU.ordinal()] = 9;
            iArr[LanCode.TR.ordinal()] = 10;
            iArr[LanCode.ZH_CN.ordinal()] = 11;
            iArr[LanCode.ZH_TW.ordinal()] = 12;
            iArr[LanCode.KO.ordinal()] = 13;
            iArr[LanCode.DE.ordinal()] = 14;
            iArr[LanCode.JA.ordinal()] = 15;
            iArr[LanCode.VI.ordinal()] = 16;
            iArr[LanCode.FA.ordinal()] = 17;
            iArr[LanCode.UK.ordinal()] = 18;
            iArr[LanCode.FIL.ordinal()] = 19;
            iArr[LanCode.UR.ordinal()] = 20;
            iArr[LanCode.UZ.ordinal()] = 21;
            iArr[LanCode.TH.ordinal()] = 22;
            f10726a = iArr;
        }
    }

    public static final LanCode a(Locale locale) {
        String language = locale.getLanguage();
        f.e(language, "language");
        Locale ROOT = Locale.ROOT;
        f.e(ROOT, "ROOT");
        String lowerCase = language.toLowerCase(ROOT);
        f.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        String country = locale.getCountry();
        f.e(country, "country");
        String lowerCase2 = country.toLowerCase(ROOT);
        f.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
        if (!f.a(lowerCase, "en")) {
            if (f.a(lowerCase, "ar")) {
                return LanCode.AR;
            }
            if (f.a(lowerCase, "es")) {
                return LanCode.ES;
            }
            if (f.a(lowerCase, "fr")) {
                return LanCode.FR;
            }
            if (f.a(lowerCase, "in")) {
                return LanCode.IN;
            }
            if (f.a(lowerCase, "it") && f.a(lowerCase2, "it")) {
                return LanCode.IT;
            }
            if (f.a(lowerCase, "ms")) {
                return LanCode.MS;
            }
            if (f.a(lowerCase, "pt") && f.a(lowerCase2, "br")) {
                return LanCode.PT_BR;
            }
            if (f.a(lowerCase, "ru")) {
                return LanCode.RU;
            }
            if (f.a(lowerCase, "tr")) {
                return LanCode.TR;
            }
            if (f.a(lowerCase, "zh") && f.a(lowerCase2, "cn")) {
                return LanCode.ZH_CN;
            }
            if ((f.a(lowerCase, "zh") && f.a(lowerCase2, "tw")) || ((f.a(lowerCase, "zh") && f.a(lowerCase2, "hk")) || (f.a(lowerCase, "zh") && f.a(lowerCase2, "mo")))) {
                return LanCode.ZH_TW;
            }
            if (f.a(lowerCase, "ko")) {
                return LanCode.KO;
            }
            if (f.a(lowerCase, "de")) {
                return LanCode.DE;
            }
            if (f.a(lowerCase, "ja")) {
                return LanCode.JA;
            }
            if (f.a(lowerCase, "vi")) {
                return LanCode.VI;
            }
            if (f.a(lowerCase, "fa")) {
                return LanCode.FA;
            }
            if (f.a(lowerCase, "uk")) {
                return LanCode.UK;
            }
            if (f.a(lowerCase, "fil")) {
                return LanCode.FIL;
            }
            if (f.a(lowerCase, "ur")) {
                return LanCode.UR;
            }
            if (f.a(lowerCase, "uz")) {
                return LanCode.UZ;
            }
            if (f.a(lowerCase, "th")) {
                return LanCode.TH;
            }
        }
        return LanCode.EN;
    }

    public static final Locale b(LanCode lanCode) {
        Locale locale;
        String str;
        f.f(lanCode, "<this>");
        switch (C0109a.f10726a[lanCode.ordinal()]) {
            case 1:
                locale = Locale.ENGLISH;
                str = "ENGLISH";
                break;
            case 2:
                return new Locale("ar");
            case 3:
                return new Locale("es");
            case 4:
                locale = Locale.FRENCH;
                str = "FRENCH";
                break;
            case 5:
                return new Locale("in");
            case 6:
                locale = Locale.ITALY;
                str = "ITALY";
                break;
            case 7:
                return new Locale("ms");
            case 8:
                return new Locale("pt", "BR");
            case 9:
                return new Locale("ru");
            case 10:
                return new Locale("tr");
            case 11:
                locale = Locale.SIMPLIFIED_CHINESE;
                str = "SIMPLIFIED_CHINESE";
                break;
            case 12:
                locale = Locale.TAIWAN;
                str = "TAIWAN";
                break;
            case 13:
                locale = Locale.KOREAN;
                str = "KOREAN";
                break;
            case 14:
                locale = Locale.GERMAN;
                str = "GERMAN";
                break;
            case 15:
                locale = Locale.JAPAN;
                str = "JAPAN";
                break;
            case 16:
                return new Locale("vi");
            case 17:
                return new Locale("fa");
            case 18:
                return new Locale("uk");
            case 19:
                return new Locale("fil");
            case 20:
                return new Locale("ur");
            case 21:
                return new Locale("uz");
            case 22:
                return new Locale("th");
            default:
                throw new NoWhenBranchMatchedException();
        }
        f.e(locale, str);
        return locale;
    }
}
