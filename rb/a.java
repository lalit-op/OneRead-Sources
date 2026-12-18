package rb;

import a.i;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.FileMimeTypeEnum;
import alldocumentreader.office.viewer.filereader.utils.d;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.reader.BackgroundReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.r;
import androidx.appcompat.widget.wps.wp.control.Word;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.ads.ADRequestList;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzbqx;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.ads.zzdcc;
import com.google.android.gms.internal.measurement.zzoj;
import com.google.common.collect.Ordering;
import com.google.common.collect.f0;
import j2.e;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.SortedSet;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.f;
import kotlin.random.XorWowRandom;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.w;
import kotlinx.coroutines.x;
import l6.o;
import l6.s;
import lh.p;
import m3.j;
import m3.l;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import qb.h;
import va.q;
import wb.u2;
import wb.w2;
import ya.h1;

/* JADX INFO: loaded from: classes.dex */
public class a implements androidx.appcompat.app.d.b.InterfaceC0012b, d8.a, e7.a, a7.a, fb.b, zzbzc, u2 {
    public static a A;
    public static Method B;
    public static boolean C;
    public static Field D;
    public static boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f15825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f15827b;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static long f15849z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f15829c = {R.attr.cdProgressColor, R.attr.cdProgressWidth};
    public static final int[] d = {R.attr.maxProgress, R.attr.progress, R.attr.progressBackgroundColor, R.attr.progressColor};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f15830e = {R.attr.arcColor, R.attr.arcWidth};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f15831f = {R.attr.clickable, R.attr.hl_angle, R.attr.hl_bindTextView, R.attr.hl_centerColor, R.attr.hl_cornerRadius, R.attr.hl_cornerRadius_leftBottom, R.attr.hl_cornerRadius_leftTop, R.attr.hl_cornerRadius_rightBottom, R.attr.hl_cornerRadius_rightTop, R.attr.hl_endColor, R.attr.hl_layoutBackground, R.attr.hl_layoutBackground_clickFalse, R.attr.hl_layoutBackground_true, R.attr.hl_shadowColor, R.attr.hl_shadowHidden, R.attr.hl_shadowHiddenBottom, R.attr.hl_shadowHiddenLeft, R.attr.hl_shadowHiddenRight, R.attr.hl_shadowHiddenTop, R.attr.hl_shadowLimit, R.attr.hl_shadowOffsetX, R.attr.hl_shadowOffsetY, R.attr.hl_shadowSymmetry, R.attr.hl_shapeMode, R.attr.hl_startColor, R.attr.hl_strokeColor, R.attr.hl_strokeColor_true, R.attr.hl_strokeWith, R.attr.hl_stroke_dashGap, R.attr.hl_stroke_dashWidth, R.attr.hl_text, R.attr.hl_textColor, R.attr.hl_textColor_true, R.attr.hl_text_true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f15832g = {R.attr.blur_border_color, R.attr.blur_border_width, R.attr.blur_corner_radius, R.attr.blur_corner_radius_bottom_left, R.attr.blur_corner_radius_bottom_right, R.attr.blur_corner_radius_top_left, R.attr.blur_corner_radius_top_right, R.attr.blur_down_sample, R.attr.blur_mode, R.attr.blur_overlay_color, R.attr.blur_radius};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f15833h = {R.attr.keylines, R.attr.statusBarBackground};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f15834i = {android.R.attr.layout_gravity, R.attr.layout_anchor, R.attr.layout_anchorGravity, R.attr.layout_behavior, R.attr.layout_dodgeInsetEdges, R.attr.layout_insetEdge, R.attr.layout_keyline};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f15835j = {".pdf"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f15836k = {".txt"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f15837l = {".rtf"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f15838m = {".doc", ".docx", ".dot", ".dotx", ".dotm"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f15839n = {".ppt", ".pptx", ".pot", ".pptm", ".potx", ".potm"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f15840o = {".xls", ".xlsx", ".xlt", ".xltx", ".xlsm", ".xltm"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f15841p = {".pdf"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f15842q = {".txt", ".doc", ".docx", ".dot", ".dotx", ".dotm", ".java", ".cpp", ".rtf", ".kt", ".htm", ".html", ".json", ".log"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f15843r = {".ppt", ".pptx", ".pot", ".pptm", ".potx", ".potm"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f15844s = {".xls", ".xlsx", ".xlt", ".xltx", ".xlsm", ".xltm"};
    public static final String[] t = {".jpg", ".jpeg", ".jpe", ".jps", ".png", ".webp"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f15845u = {android.R.attr.color, android.R.attr.alpha, android.R.attr.lStar, R.attr.alpha, R.attr.lStar};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f15846v = {R.attr.fontProviderAuthority, R.attr.fontProviderCerts, R.attr.fontProviderFetchStrategy, R.attr.fontProviderFetchTimeout, R.attr.fontProviderPackage, R.attr.fontProviderQuery, R.attr.fontProviderSystemFontFamily};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f15847w = {android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, android.R.attr.ttcIndex, android.R.attr.fontVariationSettings, R.attr.font, R.attr.fontStyle, R.attr.fontVariationSettings, R.attr.fontWeight, R.attr.ttcIndex};
    public static final int[] x = {android.R.attr.startColor, android.R.attr.endColor, android.R.attr.type, android.R.attr.centerX, android.R.attr.centerY, android.R.attr.gradientRadius, android.R.attr.tileMode, android.R.attr.centerColor, android.R.attr.startX, android.R.attr.startY, android.R.attr.endX, android.R.attr.endY};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f15848y = {android.R.attr.color, android.R.attr.offset};
    public static final int[] F = {android.R.attr.minWidth, android.R.attr.minHeight, R.attr.cardBackgroundColor, R.attr.cardCornerRadius, R.attr.cardElevation, R.attr.cardMaxElevation, R.attr.cardPreventCornerOverlap, R.attr.cardUseCompatPadding, R.attr.contentPadding, R.attr.contentPaddingBottom, R.attr.contentPaddingLeft, R.attr.contentPaddingRight, R.attr.contentPaddingTop};
    public static final char[] G = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    public static final String[] H = {ADRequestList.ORDER_M, "cm", "d", "cd", "c", "xc", "l", "xl", "x", "ix", "v", "iv", "i"};
    public static final int[] I = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    public static final char[] J = {38646, 22777, 36144, 21441, 32902, 20237, 38470, 26578, 25420, 29590};
    public static final char[] K = {25342, 20336, 20191, 33836};
    public static final char[] L = {12295, 19968, 20108, 19977, 22235, 20116, 20845, 19971, 20843, 20061, 21313};
    public static final char[] M = {21313, 30334, 21315, 19975};
    public static final String[] N = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
    public static final String[] O = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};
    public static final int[] P = {android.R.attr.dither, android.R.attr.visible, android.R.attr.variablePadding, android.R.attr.constantSize, android.R.attr.enterFadeDuration, android.R.attr.exitFadeDuration};
    public static final int[] X = {android.R.attr.id, android.R.attr.drawable};
    public static final int[] Y = {android.R.attr.drawable, android.R.attr.toId, android.R.attr.fromId, android.R.attr.reversible};
    public static final /* synthetic */ a Z = new a();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ a f15826a0 = new a();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String[] f15828b0 = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] c0 = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public static int A(int i10, View view) {
        return sc.b.b(i10, view.getClass().getCanonicalName(), view.getContext());
    }

    public static int B(String str) {
        int i10 = 0;
        while (i10 < str.length() && (str.charAt(i10) < '0' || str.charAt(i10) > '9')) {
            i10++;
        }
        String strSubstring = str.substring(0, i10);
        int iCharAt = 0;
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            iCharAt = (strSubstring.charAt(i11) - 'A') + (iCharAt * 26) + 1;
        }
        return iCharAt - 1;
    }

    public static CompressionMethod C(ei.b bVar) {
        CompressionMethod compressionMethod = bVar.f10781e;
        if (compressionMethod != CompressionMethod.AES_INTERNAL_ONLY) {
            return compressionMethod;
        }
        ei.a aVar = bVar.f10793q;
        if (aVar != null) {
            return aVar.f10779g;
        }
        throw new RuntimeException("AesExtraDataRecord not present in local header for aes encrypted data");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x0160  */
    public static String D(Context context, long j10) {
        String str;
        f.f(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        Configuration configuration = context.getResources().getConfiguration();
        Locale locale = i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale;
        f.e(locale, "context.getLocale()");
        String language = locale.getLanguage();
        if (language != null) {
            switch (language.hashCode()) {
                case 3121:
                    if (!language.equals("ar")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM، yyyy";
                    }
                    break;
                case 3141:
                    if (!language.equals("bg")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d.MM.yyyy 'г.'";
                    }
                    break;
                case 3184:
                    if (!language.equals("cs")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. M. yyyy";
                    }
                    break;
                case 3197:
                    if (!language.equals("da")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy";
                    }
                    break;
                case 3201:
                    if (!language.equals("de")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy";
                    }
                    break;
                case 3239:
                    if (!language.equals("el")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3241:
                    language.equals("en");
                    str = "HH:mm, MMM d, yyyy";
                    break;
                case 3246:
                    if (!language.equals("es")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3259:
                    if (!language.equals("fa")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3267:
                    if (!language.equals("fi")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy";
                    }
                    break;
                case 3276:
                    if (!language.equals("fr")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, d MMM yyyy";
                    }
                    break;
                case 3329:
                    if (!language.equals("hi")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3338:
                    if (!language.equals("hr")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy.";
                    }
                    break;
                case 3341:
                    if (!language.equals("hu")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "yyyy. MMM d. HH:mm";
                    }
                    break;
                case 3365:
                    if (!language.equals("in")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, d MMM yyyy";
                    }
                    break;
                case 3371:
                    if (!language.equals("it")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, d MMM yyyy";
                    }
                    break;
                case 3374:
                    if (!language.equals("iw")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3383:
                    if (!language.equals("ja")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "yyyy年M月d日 HH:mm";
                    }
                    break;
                case 3428:
                    if (!language.equals("ko")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "yyyy년 M월 d일 HH:mm";
                    }
                    break;
                case 3486:
                    if (!language.equals("mk")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, d MMM yyyy 'г.'";
                    }
                    break;
                case 3500:
                    if (!language.equals("my")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3508:
                    if (!language.equals("nb")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy";
                    }
                    break;
                case 3518:
                    if (!language.equals("nl")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3580:
                    if (!language.equals("pl")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d.MM.yyyy";
                    }
                    break;
                case 3588:
                    if (!language.equals("pt")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else if (!f.a(locale.getCountry(), "PT")) {
                        str = "HH:mm d 'de' MMM 'de' yyyy";
                    } else {
                        str = "HH:mm d/MM/yyyy";
                    }
                    break;
                case 3645:
                    if (!language.equals("ro")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3651:
                    if (!language.equals("ru")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy 'г.'";
                    }
                    break;
                case 3672:
                    if (!language.equals("sk")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. M. yyyy";
                    }
                    break;
                case 3678:
                    if (!language.equals("sq")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3679:
                    if (!language.equals("sr")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm. d. MMM yyyy.";
                    }
                    break;
                case 3683:
                    if (!language.equals("sv")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3700:
                    if (!language.equals("th")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3710:
                    if (!language.equals("tr")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, dd MMM yyyy";
                    }
                    break;
                case 3734:
                    if (!language.equals("uk")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM yyyy";
                    }
                    break;
                case 3741:
                    if (!language.equals("ur")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm d MMM، yyyy";
                    }
                    break;
                case 3763:
                    if (!language.equals("vi")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "HH:mm, dd MMM, yyyy";
                    }
                    break;
                case 3886:
                    if (!language.equals("zh")) {
                        str = "HH:mm, MMM d, yyyy";
                    } else {
                        str = "yyyy年M月d日 HH:mm";
                    }
                    break;
                default:
                    str = "HH:mm, MMM d, yyyy";
                    break;
            }
        } else {
            str = "HH:mm, MMM d, yyyy";
        }
        String str2 = new SimpleDateFormat(str, locale).format(Long.valueOf(j10));
        f.e(str2, "simpleDateFormat.format(timestamp)");
        return str2;
    }

    public static String E(String str) {
        fd.b.t("BmlbZQ55F2U=", "7Kk6ZgtH");
        for (FileMimeTypeEnum fileMimeTypeEnum : FileMimeTypeEnum.values()) {
            String mimeType = fileMimeTypeEnum.getMimeType();
            Locale locale = Locale.ROOT;
            f.e(locale, fd.b.t("Nk8CVA==", "3bzVinkt"));
            String lowerCase = str.toLowerCase(locale);
            f.e(lowerCase, fd.b.t("EGgkc0RhPiBaYTthemwrbgEuBXQwaR1nQy4Sby9vMWUWQyxzASghb1NhIWUp", "6fAFjfcF"));
            if (f.a(mimeType, lowerCase)) {
                return fileMimeTypeEnum.getNameSuffix();
            }
        }
        return "";
    }

    public static final Class F(qh.c cVar) {
        f.f(cVar, "<this>");
        Class<?> clsA = ((kotlin.jvm.internal.b) cVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static String G(int i10) {
        char c4;
        char[] cArr = G;
        if (i10 <= 0 || i10 > 780) {
            c4 = cArr[0];
        } else {
            if (i10 > 26) {
                StringBuilder sb2 = new StringBuilder();
                int i11 = i10 / 26;
                int i12 = i10 % 26;
                int i13 = i12 != 0 ? i12 : 26;
                for (int i14 = 0; i14 < i11; i14++) {
                    sb2.append(cArr[i13 - 1]);
                }
                return sb2.toString();
            }
            c4 = cArr[i10 - 1];
        }
        return String.valueOf(c4);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00bd, please report this as an issue */
    public static String H(int i10, int i11) {
        char c4;
        char c10;
        String str;
        int i12;
        String strE;
        String strE0;
        StringBuilder sb2;
        String strQ0;
        String str2 = "0";
        if (i11 == 22) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i10 < 10 ? "0" : "");
            sb3.append(String.valueOf(i10));
            return sb3.toString();
        }
        if (i11 == 30) {
            return i10 <= 10 ? N[i10 - 1] : String.valueOf(i10);
        }
        if (i11 == 31) {
            return i10 <= 12 ? O[i10 - 1] : String.valueOf(i10);
        }
        if (i11 == 38) {
            char[] cArr = J;
            if (i10 <= 0 || i10 > 99999) {
                c4 = cArr[0];
            } else {
                if (i10 > 9) {
                    StringBuilder sb4 = new StringBuilder();
                    String strValueOf = String.valueOf(i10);
                    int length = strValueOf.length();
                    boolean z10 = false;
                    for (int i13 = 0; i13 < length; i13++) {
                        int iCharAt = strValueOf.charAt(i13) - '0';
                        if (iCharAt > 0) {
                            sb4.append(cArr[iCharAt]);
                            int i14 = (length - i13) - 2;
                            if (i14 >= 0) {
                                sb4.append(K[i14]);
                            }
                            z10 = true;
                        } else if (z10 && i13 != length - 1) {
                            sb4.append(cArr[0]);
                            z10 = false;
                        }
                    }
                    if (sb4.charAt(sb4.length() - 1) == cArr[0]) {
                        sb4.deleteCharAt(sb4.length() - 1);
                    }
                    return sb4.toString();
                }
                c4 = cArr[i10];
            }
            return String.valueOf(c4);
        }
        if (i11 == 39) {
            char[] cArr2 = L;
            if (i10 <= 0 || i10 > 99999) {
                c10 = cArr2[0];
            } else {
                if (i10 > 9) {
                    StringBuilder sb5 = new StringBuilder();
                    String strValueOf2 = String.valueOf(i10);
                    int length2 = strValueOf2.length();
                    boolean z11 = false;
                    for (int i15 = 0; i15 < length2; i15++) {
                        int iCharAt2 = strValueOf2.charAt(i15) - '0';
                        if (iCharAt2 > 0) {
                            sb5.append(cArr2[iCharAt2]);
                            int i16 = (length2 - i15) - 2;
                            if (i16 >= 0) {
                                sb5.append(M[i16]);
                            }
                            z11 = true;
                        } else if (z11 && i15 != length2 - 1) {
                            sb5.append(cArr2[0]);
                            z11 = false;
                        }
                    }
                    if (sb5.charAt(sb5.length() - 1) == cArr2[0]) {
                        sb5.deleteCharAt(sb5.length() - 1);
                    }
                    if (i10 > 10 && i10 < 20 && sb5.charAt(0) == cArr2[1]) {
                        sb5.deleteCharAt(0);
                    }
                    return sb5.toString();
                }
                c10 = cArr2[i10];
            }
            return String.valueOf(c10);
        }
        switch (i11) {
            case 1:
                return I(i10).toUpperCase();
            case 2:
                return I(i10);
            case 3:
                return G(i10).toUpperCase();
            case 4:
                return G(i10);
            case 5:
                int i17 = i10 % 10;
                if (i17 == 1) {
                    str = "st";
                } else if (i17 == 2) {
                    str = "nd";
                } else {
                    str = i17 == 3 ? "rd" : "th";
                }
                return String.valueOf(i10) + str;
            case 6:
                String strE1 = e0(String.valueOf(i10));
                String[] strArr = new String[5];
                int length3 = strE1.length() % 3;
                if (length3 != 1) {
                    if (length3 == 2) {
                    }
                    strE = "";
                    for (i12 = 0; i12 <= (strE1.length() / 3) - 1; i12++) {
                        int i18 = i12 * 3;
                        strE0 = e0(strE1.substring(i18, i18 + 3));
                        strArr[i12] = strE0;
                        if (strE0.equals("000")) {
                            sb2 = new StringBuilder();
                            strQ0 = q0(strArr[i12]);
                        } else {
                            if (i12 != 0) {
                                sb2 = new StringBuilder();
                                sb2.append(q0(strArr[i12]));
                                strQ0 = " ";
                                sb2.append(" ");
                                String strValueOf3 = String.valueOf(i12);
                                String[] strArr2 = new String[5];
                                strArr2[0] = "";
                                strArr2[1] = "thousand";
                                strArr2[2] = "million";
                                strArr2[3] = "billion";
                                sb2.append(strArr2[Integer.parseInt(strValueOf3)]);
                            } else {
                                strE = q0(strArr[i12]);
                            }
                        }
                        strE = d.e(sb2, strQ0, strE);
                    }
                    if (strE.equals("")) {
                        return String.valueOf(0);
                    }
                    return Character.toUpperCase(strE.charAt(0)) + strE.substring(1);
                }
                str2 = "00";
                strE1 = strE1.concat(str2);
                strE = "";
                while (i12 <= (strE1.length() / 3) - 1) {
                    int i19 = i12 * 3;
                    strE0 = e0(strE1.substring(i19, i19 + 3));
                    strArr[i12] = strE0;
                    if (strE0.equals("000")) {
                        if (i12 != 0) {
                            sb2 = new StringBuilder();
                            sb2.append(q0(strArr[i12]));
                            strQ0 = " ";
                            sb2.append(" ");
                            String strValueOf4 = String.valueOf(i12);
                            String[] strArr3 = new String[5];
                            strArr3[0] = "";
                            strArr3[1] = "thousand";
                            strArr3[2] = "million";
                            strArr3[3] = "billion";
                            sb2.append(strArr3[Integer.parseInt(strValueOf4)]);
                        } else {
                            strE = q0(strArr[i12]);
                        }
                    } else {
                        sb2 = new StringBuilder();
                        strQ0 = q0(strArr[i12]);
                    }
                    strE = d.e(sb2, strQ0, strE);
                }
                if (strE.equals("")) {
                    return String.valueOf(0);
                }
                return Character.toUpperCase(strE.charAt(0)) + strE.substring(1);
            default:
                return String.valueOf(i10);
        }
    }

    public static String I(int i10) {
        String[] strArr = H;
        if (i10 <= 0) {
            return strArr[12];
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 13; i11++) {
            String str = strArr[i11];
            int i12 = I[i11];
            while (i10 >= i12) {
                i10 -= i12;
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    public static int J(String str) {
        int i10 = 0;
        if (str.indexOf(":") > 0) {
            str = str.substring(0, str.indexOf(":"));
        }
        while (i10 < str.length() && (str.charAt(i10) < '0' || str.charAt(i10) > '9')) {
            i10++;
        }
        return Integer.parseInt(str.substring(i10, str.length())) - 1;
    }

    public static boolean K(Comparator comparator, Iterable iterable) {
        Object objComparator;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            objComparator = ((SortedSet) iterable).comparator();
            if (objComparator == null) {
                objComparator = Ordering.natural();
            }
        } else {
            if (!(iterable instanceof f0)) {
                return false;
            }
            objComparator = ((f0) iterable).comparator();
        }
        return comparator.equals(objComparator);
    }

    public static boolean L(byte b10, int i10) {
        return ((1 << i10) & ((long) b10)) != 0;
    }

    public static synchronized boolean M(Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f15825a;
        if (context2 != null && (bool = f15827b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f15827b = null;
        if (!h.a()) {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f15827b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
                f15827b = boolValueOf;
            }
            f15825a = applicationContext;
            return f15827b.booleanValue();
        }
        boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f15827b = boolValueOf;
        f15825a = applicationContext;
        return f15827b.booleanValue();
    }

    public static boolean N(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static int O(int i10, float f10, int i11) {
        return g4.a.b(g4.a.d(i11, Math.round(Color.alpha(i11) * f10)), i10);
    }

    public static void P(j jVar, float f10) {
        e eVarL;
        if (jVar == null || (eVarL = jVar.f12670m) == null) {
            return;
        }
        Word word = jVar.f14322r;
        int width = eVarL.getWidth();
        int width2 = word.getWidth();
        if (width2 == 0) {
            width2 = word.getWordWidth();
        }
        float f11 = width2;
        float f12 = width;
        int i10 = f11 > f12 * f10 ? (((int) (((f11 / f10) - f12) - 10.0f)) / 2) + 5 : 5;
        int height = 5;
        while (eVarL != null) {
            eVarL.m(i10, height);
            height += eVarL.getHeight() + 5;
            eVarL = eVarL.l();
        }
        int i11 = width + 10;
        jVar.d = i11;
        jVar.f12662e = height;
        Word word2 = jVar.f14322r;
        word2.f2896f = i11;
        word2.f2897g = height;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x023d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0249  */
    /* JADX WARN: Code duplicated, block: B:134:0x0269  */
    /* JADX WARN: Code duplicated, block: B:164:0x0307  */
    /* JADX WARN: Code duplicated, block: B:172:0x0256 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x011e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [j2.a] */
    /* JADX WARN: Type inference failed for: r3v21, types: [j2.a] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r45v0, types: [j2.a, m3.l] */
    /* JADX WARN: Type inference failed for: r9v0, types: [j2.a] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static int Q(g gVar, i2.f fVar, j2.c cVar, j2.f fVar2, j2.g gVar2, l lVar, long j10, int i10, int i11, int i12) {
        int i13;
        int i14;
        long j11;
        int i15;
        ?? r3;
        int i16;
        m3.g gVar3;
        i2.a aVar;
        i2.g gVar4;
        long j12;
        m3.a aVarP;
        int i17;
        m3.a aVar2;
        int i18;
        long j13;
        i2.g gVar5;
        boolean z10;
        boolean z11;
        int i19;
        int i20;
        int i21;
        int i22;
        long j14;
        m3.a aVar3;
        long j15;
        int i23;
        int iG;
        int iA;
        long j16;
        i2.g gVar6;
        m3.g gVar7;
        String text;
        long j17;
        String strSubstring;
        h2.b bVar;
        int i24;
        int iPrevious;
        long j18;
        e eVarF;
        int width;
        byte b10;
        long j19;
        int i25;
        boolean z12;
        boolean z13;
        int iB;
        int i26;
        j2.g gVar8 = gVar2;
        ?? r10 = lVar;
        long j20 = j10;
        int i27 = gVar8.f12698a;
        int i28 = (i10 - i27) - gVar8.f12699b;
        int i29 = i28 < 0 ? i10 : i28;
        int i30 = ((i12 >>> 3) & 1) == 1 ? 0 : i10;
        i2.g gVar9 = r10.f12659a;
        i2.a aVar4 = (i2.a) gVar9;
        long j21 = aVar4.f12265b;
        e eVar = r10.f12671n;
        if (eVar == null) {
            int i31 = gVar8.f12702f;
            i14 = i11 - i31;
            r10.f12663f = i31;
            r10.f12664g = gVar8.f12703g;
            r10.f12661c += i31;
        } else {
            int i32 = gVar8.f12702f;
            if (i32 > 0) {
                int iMax = Math.max(0, i32 - eVar.t());
                i13 = i11 - iMax;
                r10.f12663f = iMax;
                r10.f12661c += iMax;
            } else {
                i13 = i11;
            }
            int i33 = gVar8.f12703g;
            i14 = i13 - i33;
            r10.f12664g = i33;
        }
        int i34 = i12 >>> 0;
        boolean z14 = (i34 & 1) == 1;
        if (i14 < 0 && !z14) {
            return 1;
        }
        m3.g gVar10 = (m3.g) m.y(gVar, gVar9, gVar9, 6);
        gVar10.f12667j = j20;
        r10.D(gVar10);
        int i35 = i27;
        int i36 = i12 | ((i34 | 1) << 0);
        boolean z15 = ((i36 >>> 1) & 1) == 1;
        int i37 = i30;
        int i38 = i14;
        boolean z16 = z14;
        m3.g gVar11 = gVar10;
        int i39 = -1;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        boolean z17 = true;
        long j22 = j20;
        ?? r11 = r10;
        while (true) {
            if (i38 > 0 && j22 < j21) {
                j11 = j22;
                if (i40 == 3) {
                    break;
                }
                if (z17 && j20 == aVar4.f12264a) {
                    i16 = i41;
                    gVar3 = gVar11;
                    i42 = i42;
                    j12 = j21;
                    gVar4 = gVar9;
                    aVar = aVar4;
                    aVarP = p(gVar, fVar, cVar, gVar2, lVar, i35, i16);
                    if (aVarP != null) {
                        aVar2 = aVarP;
                        i17 = aVarP.d;
                    }
                    if (z17) {
                        if (i17 <= 0) {
                            i18 = 0;
                        } else {
                            i18 = i17;
                        }
                        i26 = gVar8.f12700c;
                        if (i26 > 0) {
                            i18 += i26;
                        }
                    } else if (!z17 || gVar8.f12700c >= 0) {
                        i18 = 0;
                    } else {
                        i18 = (i17 <= 0 || gVar.g() != 2) ? -gVar8.f12700c : i17;
                    }
                    if (aVar2 != null && gVar8.f12698a + i18 == gVar8.f12709m) {
                        if (((i2.b) aVar.f12266c).b((short) 4104, true) != Integer.MIN_VALUE) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            iB = ((i2.b) aVar.f12266c).b((short) 4104, true);
                            if (iB == Integer.MIN_VALUE) {
                                iB = 0;
                            }
                            if (iB >= 0) {
                                if (((i2.b) aVar.f12266c).b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    aVar2.f12660b = 0;
                                    i18 = i17;
                                    i35 = 0;
                                }
                            } else {
                                aVar2.f12660b = 0;
                                i18 = i17;
                                i35 = 0;
                            }
                        } else {
                            if (((i2.b) aVar.f12266c).b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                aVar2.f12660b = 0;
                                i18 = i17;
                                i35 = 0;
                            }
                        }
                    }
                    gVar3.f12665h = i18;
                    gVar3.f12660b = i35 + i18;
                    gVar3.f12661c = i16;
                    int i43 = i29 - i18;
                    j13 = gVar3.f12667j;
                    gVar5 = gVar3.f12659a;
                    if (((i36 >>> 0) & 1) == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z10;
                    i2.a aVar5 = aVar;
                    int i44 = i29;
                    int i45 = i16;
                    i19 = i36;
                    i20 = i43;
                    int iMax2 = 0;
                    int iMax3 = 0;
                    int i46 = 0;
                    i21 = 0;
                    i22 = 0;
                    j14 = j13;
                    while (true) {
                        if ((i20 <= 0 && j14 < j12) || z11) {
                            aVar3 = aVar2;
                            i2.g gVarG = fVar.g(j14);
                            if (gVarG != null) {
                                m3.f fVar3 = (m3.f) m.y(gVar, gVarG, gVar5, 7);
                                gVar3.D(fVar3);
                                fVar3.f12667j = j14;
                                fVar3.f12660b = i46;
                                fVar3.f12661c = 0;
                                j15 = j14;
                                iG = fVar3.G(cVar, fVar2, i20, i19);
                                if (fVar3.getType() == 8 || fVar3.getType() == 13) {
                                    b10 = 1;
                                    if (iG == 1) {
                                        gVar3.E(fVar3);
                                        j12 = j12;
                                        i23 = i21;
                                        iG = 0;
                                        break;
                                    }
                                } else {
                                    b10 = 1;
                                }
                                j19 = fVar3.f12668k;
                                gVar3.f12668k = j19;
                                int iA2 = fVar3.a((byte) 0);
                                i21 += iA2;
                                i46 += iA2;
                                iMax3 = Math.max(iMax3, fVar3.a(b10));
                                if (fVar3.getType() == 8 || fVar3.getType() == 13) {
                                    i25 = 1;
                                } else {
                                    i25 = 1;
                                    iMax2 = Math.max(iMax2, fVar3.a((byte) 1));
                                }
                                i20 -= iA2;
                                if (iG == i25 || iG == 2 || iG == 3) {
                                    j15 = j19;
                                    i23 = i21;
                                    break;
                                }
                                i19 &= ~((((~i19) >>> 0) | i25) << 0);
                                i22 = iG;
                                j14 = j19;
                                aVar2 = aVar3;
                                j12 = j12;
                                z11 = false;
                            } else if (gVar3.f12668k != j12) {
                                gVar3.f12668k = j12;
                            }
                        }
                        j15 = j14;
                        j12 = j12;
                        i23 = i21;
                        iG = i22;
                        break;
                    }
                    gVar3.d = i23;
                    gVar3.f12662e = iMax3;
                    gVar3.f14304p = iMax2;
                    if (iG == 1) {
                        text = gVar5.getText();
                        j17 = ((i2.a) gVar5).f12264a;
                        if (j13 >= j17) {
                            strSubstring = text.substring((int) (j13 - j17));
                            bVar = h2.b.f11744b;
                            i24 = (int) (j15 - j13);
                            synchronized (bVar) {
                                bVar.f11745a.setText(strSubstring);
                                bVar.f11745a.following(i24);
                                iPrevious = bVar.f11745a.previous();
                                if (iPrevious != 0) {
                                    i24 = iPrevious;
                                }
                            }
                            j18 = ((long) i24) + j13;
                            eVarF = gVar3.F();
                            width = gVar3.d;
                            while (eVarF != null && eVarF.r() >= j18) {
                                e eVarA = eVarF.A();
                                width -= eVarF.getWidth();
                                gVar3.E(eVarF);
                                eVarF = eVarA;
                            }
                            if (eVarF != null && eVarF.b() > j18) {
                                eVarF.g(j18);
                                int width2 = width - eVarF.getWidth();
                                int iK = (int) ((m3.f) eVarF).K();
                                eVarF.u(iK);
                                width = width2 + iK;
                            }
                            gVar3.f12668k = j18;
                            gVar3.d = width;
                        }
                    }
                    gVar3.G(fVar2, gVar2, aVar3, i43, i19, true);
                    iA = gVar3.a((byte) 1);
                    if (!z15 || z16 || (i38 - iA >= 0 && gVar3.f12670m != null && i43 > 0)) {
                        int i47 = i42 + iA;
                        int i48 = i45 + iA;
                        i38 -= iA;
                        j16 = gVar3.f12668k;
                        int iMax4 = Math.max(i37, gVar3.a((byte) 0));
                        if (j16 < j12 || i38 <= 0) {
                            gVar6 = gVar4;
                            gVar7 = gVar3;
                        } else {
                            gVar6 = gVar4;
                            gVar7 = (m3.g) m.y(gVar, gVar6, gVar6, 6);
                            gVar7.f12667j = j16;
                            lVar.D(gVar7);
                        }
                        i41 = i48;
                        i37 = iMax4;
                        gVar9 = gVar6;
                        i40 = iG;
                        i39 = i17;
                        i29 = i44;
                        z16 = false;
                        z17 = false;
                        gVar8 = gVar2;
                        j20 = j10;
                        j22 = j16;
                        aVar4 = aVar5;
                        j21 = j12;
                        m3.g gVar12 = gVar7;
                        r11 = lVar;
                        i42 = i47;
                        gVar11 = gVar12;
                    } else {
                        ?? r12 = lVar;
                        r12.E(gVar3);
                        i15 = 1;
                        r3 = r12;
                    }
                } else {
                    i16 = i41;
                    i42 = i42;
                    gVar3 = gVar11;
                    aVar = aVar4;
                    gVar4 = gVar9;
                    j12 = j21;
                    aVarP = null;
                }
                i17 = i39;
                aVar2 = aVarP;
                if (z17) {
                    if (i17 <= 0) {
                        i18 = 0;
                    } else {
                        i18 = i17;
                    }
                    i26 = gVar8.f12700c;
                    if (i26 > 0) {
                        i18 += i26;
                    }
                } else if (z17) {
                    i18 = 0;
                } else {
                    i18 = 0;
                }
                if (aVar2 != null) {
                    if (((i2.b) aVar.f12266c).b((short) 4104, true) != Integer.MIN_VALUE) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        if (((i2.b) aVar.f12266c).b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            aVar2.f12660b = 0;
                            i18 = i17;
                            i35 = 0;
                        }
                    } else {
                        iB = ((i2.b) aVar.f12266c).b((short) 4104, true);
                        if (iB == Integer.MIN_VALUE) {
                            iB = 0;
                        }
                        if (iB >= 0) {
                            if (((i2.b) aVar.f12266c).b(UnitsRecord.sid, true) != Integer.MIN_VALUE) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                aVar2.f12660b = 0;
                                i18 = i17;
                                i35 = 0;
                            }
                        } else {
                            aVar2.f12660b = 0;
                            i18 = i17;
                            i35 = 0;
                        }
                    }
                }
                gVar3.f12665h = i18;
                gVar3.f12660b = i35 + i18;
                gVar3.f12661c = i16;
                int i49 = i29 - i18;
                j13 = gVar3.f12667j;
                gVar5 = gVar3.f12659a;
                if (((i36 >>> 0) & 1) == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z10;
                i2.a aVar6 = aVar;
                int i410 = i29;
                int i411 = i16;
                i19 = i36;
                i20 = i49;
                int iMax5 = 0;
                int iMax6 = 0;
                int i412 = 0;
                i21 = 0;
                i22 = 0;
                j14 = j13;
                while (true) {
                    aVar3 = i20 <= 0 ? aVar2 : aVar2;
                    j15 = j14;
                    j12 = j12;
                    i23 = i21;
                    iG = i22;
                    i19 &= ~((((~i19) >>> 0) | i25) << 0);
                    i22 = iG;
                    j14 = j19;
                    aVar2 = aVar3;
                    j12 = j12;
                    z11 = false;
                }
                gVar3.d = i23;
                gVar3.f12662e = iMax6;
                gVar3.f14304p = iMax5;
                if (iG == 1) {
                    text = gVar5.getText();
                    j17 = ((i2.a) gVar5).f12264a;
                    if (j13 >= j17) {
                        strSubstring = text.substring((int) (j13 - j17));
                        bVar = h2.b.f11744b;
                        i24 = (int) (j15 - j13);
                        synchronized (bVar) {
                            bVar.f11745a.setText(strSubstring);
                            bVar.f11745a.following(i24);
                            iPrevious = bVar.f11745a.previous();
                            if (iPrevious != 0) {
                                i24 = iPrevious;
                            }
                            j18 = ((long) i24) + j13;
                            eVarF = gVar3.F();
                            width = gVar3.d;
                            while (eVarF != null) {
                                e eVarA2 = eVarF.A();
                                width -= eVarF.getWidth();
                                gVar3.E(eVarF);
                                eVarF = eVarA2;
                            }
                            if (eVarF != null) {
                                eVarF.g(j18);
                                int width3 = width - eVarF.getWidth();
                                int iK2 = (int) ((m3.f) eVarF).K();
                                eVarF.u(iK2);
                                width = width3 + iK2;
                            }
                            gVar3.f12668k = j18;
                            gVar3.d = width;
                        }
                    }
                }
                gVar3.G(fVar2, gVar2, aVar3, i49, i19, true);
                iA = gVar3.a((byte) 1);
                if (z15) {
                }
                int i413 = i42 + iA;
                int i414 = i411 + iA;
                i38 -= iA;
                j16 = gVar3.f12668k;
                int iMax7 = Math.max(i37, gVar3.a((byte) 0));
                if (j16 < j12) {
                    gVar6 = gVar4;
                    gVar7 = gVar3;
                } else {
                    gVar6 = gVar4;
                    gVar7 = gVar3;
                }
                i41 = i414;
                i37 = iMax7;
                gVar9 = gVar6;
                i40 = iG;
                i39 = i17;
                i29 = i410;
                z16 = false;
                z17 = false;
                gVar8 = gVar2;
                j20 = j10;
                j22 = j16;
                aVar4 = aVar6;
                j21 = j12;
                m3.g gVar13 = gVar7;
                r11 = lVar;
                i42 = i413;
                gVar11 = gVar13;
            } else {
                j11 = j22;
                break;
            }
            r3.d = i37;
            r3.f12662e = i42;
            r3.f12668k = j11;
            return i15;
        }
        i15 = i40;
        r3 = r11;
        r3.d = i37;
        r3.f12662e = i42;
        r3.f12668k = j11;
        return i15;
    }

    public static void R(String str, String str2) {
        fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
        f.f(str2, fd.b.t("G3QLbSxk", "LJW00fLs"));
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, str, str2);
    }

    public static void S(String str) {
        fd.b.t("DXQobS1k", "iF6WQeUe");
        R(fd.b.t("AGUNeQZsPyAyaW4=", "b5xU59li"), str);
    }

    public static String T(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public static String U(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING) && !str.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING) && !str.contains("//")) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : str.split(PackagingURIHelper.FORWARD_SLASH_STRING, -1)) {
            if (!TextUtils.isEmpty(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(PackagingURIHelper.FORWARD_SLASH_STRING);
                }
                sb2.append(str2);
            }
        }
        return sb2.toString();
    }

    public static void V(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof j1) {
                editorInfo.hintText = ((j1) parent).a();
                return;
            }
        }
    }

    public static String W(String str, double d10) {
        StringBuilder sb2;
        String strSubstring;
        String[] strArrSplit = str.split(";");
        int iIndexOf = str.indexOf("*");
        if (Math.abs(d10) >= 1.0E-6d || strArrSplit.length != 1) {
            DecimalFormat decimalFormat = new DecimalFormat(str.replace("*", ""));
            decimalFormat.format(Double.valueOf(d10));
            if (d10 > 0.0d) {
                d10 += 1.0E-9d;
            } else if (d10 < 0.0d) {
                d10 -= 1.0E-9d;
            }
            String str2 = decimalFormat.format(Double.valueOf(d10));
            sb2 = new StringBuilder();
            sb2.append(str2.substring(0, iIndexOf));
            sb2.append("*");
            strSubstring = str2.substring(iIndexOf, str2.length());
        } else {
            String strSubstring2 = str.substring(0, iIndexOf + 1);
            int iIndexOf2 = str.indexOf(45);
            String strReplace = str.replace("#", "").replace("?", " ");
            sb2 = a.a.h(strSubstring2);
            strSubstring = strReplace.substring(iIndexOf2 - 1, strReplace.length());
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static i6.a X(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        return new i6.a(o.a(1.0f, eVar, l6.e.f13756a, aVar), 0);
    }

    public static i6.b Y(JsonReader jsonReader, c6.e eVar, boolean z10) {
        return new i6.b(o.a(z10 ? m6.g.c() : 1.0f, eVar, fd.b.f11338l, jsonReader));
    }

    public static i6.d Z(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        return new i6.d(o.a(1.0f, eVar, a0.a.f81w0, aVar));
    }

    public static i6.e a0(com.airbnb.lottie.parser.moshi.a aVar, c6.e eVar) {
        return new i6.e(o.a(m6.g.c(), eVar, s.f13783a, aVar));
    }

    public static int b0(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("Negative offset");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        if (i10 + i11 > bArr.length) {
            throw new IllegalArgumentException("Length greater than buffer size");
        }
        while (i12 != i11) {
            int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (i13 == -1) {
                if (i12 == 0) {
                    return -1;
                }
                return i12;
            }
            i12 += i13;
        }
        return i12;
    }

    public static int c0(PushbackInputStream pushbackInputStream, byte[] bArr) throws IOException {
        int i10 = pushbackInputStream.read(bArr);
        if (i10 != bArr.length) {
            int length = bArr.length - i10;
            int i11 = 0;
            for (int i12 = 1; i10 < bArr.length && i11 != -1 && i12 < 15; i12++) {
                i11 = pushbackInputStream.read(bArr, i10, length);
                if (i11 > 0) {
                    i10 += i11;
                    length -= i11;
                }
            }
            if (i10 != bArr.length) {
                throw new IOException("Cannot read fully into byte buffer");
            }
        }
        return i10;
    }

    public static fa.f d0(fa.f fVar, String[] strArr, Map map) {
        int i10 = 0;
        if (fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (fa.f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                fa.f fVar2 = new fa.f();
                int length = strArr.length;
                while (i10 < length) {
                    fVar2.a((fa.f) map.get(strArr[i10]));
                    i10++;
                }
                return fVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                fVar.a((fa.f) map.get(strArr[0]));
                return fVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    fVar.a((fa.f) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return fVar;
    }

    public static final XorWowRandom e(long j10) {
        return new XorWowRandom((int) j10, (int) (j10 >> 32));
    }

    public static String e0(String str) {
        int length = str.length();
        String[] strArr = new String[str.length()];
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            strArr[i10] = str.substring(i10, i11);
            i10 = i11;
        }
        String string = "";
        for (int i12 = length - 1; i12 >= 0; i12--) {
            StringBuilder sbH = a.a.h(string);
            sbH.append(strArr[i12]);
            string = sbH.toString();
        }
        return string;
    }

    public static void f(ArrayList arrayList, w2.e eVar, String str, com.google.android.gms.ads.nonagon.signalgeneration.e eVar2, yg.a aVar) {
        if (TextUtils.isEmpty((String) eVar.f17468a)) {
            return;
        }
        og.a aVar2 = new og.a((String) eVar.f17468a);
        String str2 = (String) eVar.f17469b;
        Bundle bundle = aVar2.f15087b;
        bundle.putString("adh_id", str2);
        bundle.putString("ads_id", (String) eVar.f17470c);
        bundle.putString("ad_position_key", eVar2.f7135a);
        xg.a aVar3 = aVar.f19611a;
        if (aVar3 != null) {
            bundle.putBoolean("skip_init", aVar3.f18812a);
        }
        arrayList.add(new og.c(mg.a.d, str, aVar2));
    }

    public static void f0(Activity activity, String email, String subjectString, String content, String str, ArrayList arrayList) {
        String str2;
        boolean z10;
        f.f(activity, "activity");
        f.f(email, "email");
        f.f(subjectString, "subjectString");
        f.f(content, "content");
        StringBuilder sb2 = new StringBuilder(content);
        sb2.append("\n\n\n");
        boolean z11 = false;
        try {
            Properties properties = new Properties();
            properties.load(activity.getAssets().open("config.properties"));
            if (properties.containsKey("version")) {
                str2 = "v" + ((Object) activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName) + ((Object) properties.getProperty("version"));
            } else {
                str2 = "";
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        sb2.append(f.j(str2, "(App "));
        sb2.append(", Model " + ((Object) Build.BRAND) + ' ' + ((Object) Build.MODEL));
        sb2.append(f.j(Build.VERSION.RELEASE, ", OS v"));
        sb2.append(", Screen ");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(activity.getResources().getDisplayMetrics().widthPixels);
        sb3.append('x');
        sb3.append(activity.getResources().getDisplayMetrics().heightPixels);
        sb2.append(sb3.toString());
        sb2.append(", ");
        int i10 = Build.VERSION.SDK_INT;
        Configuration configuration = activity.getResources().getConfiguration();
        sb2.append((i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale).getLanguage());
        sb2.append(", ");
        Context applicationContext = activity.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = activity;
        }
        Configuration configuration2 = applicationContext.getResources().getConfiguration();
        Locale locale = i10 >= 24 ? configuration2.getLocales().get(0) : configuration2.locale;
        sb2.append(locale.getLanguage() + '_' + ((Object) locale.getCountry()));
        sb2.append(", ");
        sb2.append(TimeZone.getDefault().getDisplayName(false, 0));
        if (!(str == null || str.length() == 0)) {
            sb2.append(", ");
            sb2.append(str);
        }
        sb2.append(")");
        try {
            Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
            intent.setType("application/octet-stream");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
            intent.putExtra("android.intent.extra.SUBJECT", subjectString);
            intent.putExtra("android.intent.extra.TEXT", sb2.toString());
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((Uri) it.next());
                }
            }
            File fileC = LogFileHelper.c(activity);
            if (fileC.exists() && fileC.length() > 0) {
                arrayList2.add(FileProvider.getUriForFile(activity, f.j(".provider", activity.getApplication().getPackageName()), fileC));
            }
            if (!arrayList2.isEmpty()) {
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList2);
            }
            try {
                z10 = activity.getPackageManager().getPackageInfo("com.google.android.gm", 8192) != null;
            } catch (Throwable th3) {
                fd.b.P("auistsi", th3);
            }
            if (z10) {
                intent.setPackage("com.google.android.gm");
            } else {
                try {
                    if (activity.getPackageManager().getPackageInfo("com.android.email", 8192) != null) {
                        z11 = true;
                    }
                } catch (Throwable th4) {
                    fd.b.P("auistsi", th4);
                }
                if (z11) {
                    intent.setPackage("com.android.email");
                }
            }
            activity.startActivityForResult(intent, 651);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
    }

    public static final void g(Throwable th2, Throwable exception) {
        f.f(th2, "<this>");
        f.f(exception, "exception");
        if (th2 != exception) {
            hh.b.f12245a.a(th2, exception);
        }
    }

    public static final String h(Number from, Number until) {
        f.f(from, "from");
        f.f(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static void i(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            String strValueOf = String.valueOf(obj);
            throw new NullPointerException(i.f(strValueOf.length() + 26, "null value in entry: ", strValueOf, "=null"));
        }
        String strValueOf2 = String.valueOf(obj2);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
        sb2.append("null key in entry: null=");
        sb2.append(strValueOf2);
        throw new NullPointerException(sb2.toString());
    }

    public static void j(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static void j0(p pVar, Object obj, kotlin.coroutines.c cVar) {
        try {
            m.o0(a0.a.E(a0.a.r(pVar, obj, cVar)), Result.m11constructorimpl(eh.d.f10775a), null);
        } catch (Throwable th2) {
            cVar.resumeWith(Result.m11constructorimpl(s(th2)));
            throw th2;
        }
    }

    public static void k(boolean z10) {
        com.google.common.base.f.j("no calls to next() since the last call to remove()", z10);
    }

    public static final Object k0(kotlinx.coroutines.internal.m mVar, kotlinx.coroutines.internal.m mVar2, p pVar) throws Throwable {
        Object nVar;
        Object objB;
        j0 j0Var;
        try {
            kotlin.jvm.internal.j.a(2, pVar);
            nVar = pVar.invoke(mVar2, mVar);
        } catch (Throwable th2) {
            nVar = new n(false, th2);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (nVar == coroutineSingletons || (objB = mVar.B(nVar)) == m.f33p) {
            return coroutineSingletons;
        }
        if (objB instanceof n) {
            throw ((n) objB).f13613a;
        }
        k0 k0Var = objB instanceof k0 ? (k0) objB : null;
        return (k0Var == null || (j0Var = k0Var.f13604a) == null) ? objB : j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[ORIG_RETURN, RETURN] */
    public static int l(Context context, String str) {
        int iA;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        int i10 = Build.VERSION.SDK_INT;
        String strPermissionToOp = i10 >= 23 ? AppOpsManager.permissionToOp(str) : null;
        if (strPermissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iNoteProxyOpNoThrow = 1;
            if (Process.myUid() == iMyUid && Objects.equals(context.getPackageName(), packageName)) {
                if (i10 >= 29) {
                    AppOpsManager appOpsManagerC = d4.f.c(context);
                    iA = d4.f.a(appOpsManagerC, strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iA == 0) {
                        iA = d4.f.a(appOpsManagerC, strPermissionToOp, iMyUid, d4.f.b(context));
                    }
                } else if (i10 >= 23) {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iA == 0) {
                    return -2;
                }
            } else if (i10 >= 23) {
                iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
            }
            iA = iNoteProxyOpNoThrow;
            if (iA == 0) {
                return -2;
            }
        }
        return 0;
    }

    public static final long l0(String str, long j10, long j11, long j12) {
        String property;
        int i10 = kotlinx.coroutines.internal.n.f13598a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j10;
        }
        Long lV = kotlin.text.h.V(property);
        if (lV == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lV.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    public static String m(Context context, String sourcePath) {
        f.f(sourcePath, "sourcePath");
        f.f(context, "context");
        String strA = p6.a.a(context);
        File file = new File(sourcePath);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getParent());
        String str = File.separator;
        File file2 = new File(d.e(sb2, str, "zip"));
        file2.mkdir();
        String fileName = file.getName();
        f.e(fileName, "fileName");
        String strSubstring = fileName.substring(0, kotlin.text.j.j0(fileName, ".", 6));
        f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String str2 = file2.getAbsolutePath() + str + strSubstring + ".zip";
        File file3 = new File(str2);
        ZipParameters zipParameters = new ZipParameters();
        zh.a aVar = new zh.a(file3);
        if (!kotlin.text.i.Y(strA)) {
            zipParameters.f14896c = true;
            zipParameters.d = EncryptionMethod.AES;
            zipParameters.f14897e = AesKeyStrength.KEY_STRENGTH_256;
            char[] charArray = strA.toCharArray();
            f.e(charArray, "this as java.lang.String).toCharArray()");
            aVar.f19970e = charArray;
        }
        try {
            aVar.a(file, zipParameters);
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int m0(String str, int i10, int i11, int i12, int i13) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        return (int) l0(str, i10, i11, i12);
    }

    public static final void n0(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }

    public static byte[] o(char[] cArr) {
        try {
            ByteBuffer byteBufferEncode = gi.c.f11651b.encode(CharBuffer.wrap(cArr));
            byte[] bArr = new byte[byteBufferEncode.limit()];
            byteBufferEncode.get(bArr);
            return bArr;
        } catch (Exception unused) {
            byte[] bArr2 = new byte[cArr.length];
            for (int i10 = 0; i10 < cArr.length; i10++) {
                bArr2[i10] = (byte) cArr[i10];
            }
            return bArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[Catch: all -> 0x01e5, PHI: r13
  0x0083: PHI (r13v18 s1.a) = (r13v17 s1.a), (r13v17 s1.a), (r13v25 s1.a) binds: [B:16:0x0049, B:18:0x0051, B:25:0x007f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4 A[Catch: all -> 0x01e5, LOOP:1: B:88:0x01b2->B:89:0x01b4, LOOP_END, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c4 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:10:0x0016, B:12:0x0027, B:15:0x0047, B:17:0x004b, B:19:0x0053, B:22:0x0060, B:24:0x007c, B:27:0x0083, B:30:0x0099, B:32:0x00a3, B:34:0x00a8, B:36:0x00ac, B:39:0x00b1, B:41:0x00b5, B:43:0x00c2, B:42:0x00bc, B:53:0x00e2, B:55:0x00e6, B:57:0x00f9, B:76:0x0149, B:77:0x0156, B:79:0x015c, B:81:0x0160, B:83:0x016b, B:87:0x017c, B:89:0x01b4, B:90:0x01ba, B:92:0x01c4, B:93:0x01c7, B:84:0x0171, B:86:0x0175, B:56:0x00f0, B:45:0x00c7, B:46:0x00c8, B:48:0x00cc, B:50:0x00d4, B:52:0x00df, B:51:0x00da, B:33:0x00a6, B:58:0x00fd, B:60:0x0101, B:62:0x0116, B:63:0x011d, B:65:0x0123, B:68:0x012e, B:69:0x013a), top: B:101:0x0016 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static m3.a p(g gVar, i2.f fVar, j2.c cVar, j2.g gVar2, l lVar, int i10, int i11) {
        String str;
        int length;
        float[] fArr;
        float f10;
        float f11;
        int i12;
        s1.b bVarA;
        byte b10;
        byte b11;
        int i13;
        s1.b bVarA2;
        int i14;
        i2.l lVarA;
        Object objG = null;
        if ((gVar2.f12705i < 0 || gVar2.f12706j < 0) && gVar2.f12708l < 0) {
            return null;
        }
        m3.a aVar = (m3.a) m.y(gVar, null, null, 13);
        synchronized (aVar) {
            aVar.f12660b = gVar2.f12707k + i10;
            aVar.f12661c = i11;
            i2.g gVar3 = lVar.f12659a;
            String str2 = "";
            if (gVar2.f12705i >= 0) {
                s1.a aVar2 = (s1.a) ((LinkedHashMap) lVar.getControl().c().e().f13798a).get(Integer.valueOf(gVar2.f12705i));
                if (aVar2 != null) {
                    short s10 = aVar2.f15950b;
                    if (s10 < 0 || (lVarA = i2.m.f12281b.a(s10)) == null) {
                        objG = fVar.g(((i2.a) gVar3).f12265b - 1);
                        bVarA = aVar2.a(gVar2.f12706j);
                        if (bVarA == null) {
                            String strZ = z(aVar2, bVarA, cVar, gVar2.f12706j);
                            if (cVar.f12686a == 1) {
                                b10 = aVar2.f15952e;
                            } else {
                                b10 = aVar2.d;
                            }
                            b11 = gVar2.f12706j;
                            if (b11 < b10) {
                                for (i14 = b11 + 1; i14 < 9; i14++) {
                                    if (cVar.f12686a == 1) {
                                        aVar2.a(i14).f15959h = 0;
                                    } else {
                                        aVar2.a(i14).f15958g = 0;
                                    }
                                }
                            } else if (b11 > b10) {
                                for (i13 = b10 + 1; i13 < gVar2.f12706j; i13++) {
                                    bVarA2 = aVar2.a(i13);
                                    if (cVar.f12686a == 1) {
                                        bVarA2.f15959h++;
                                    } else {
                                        bVarA2.f15958g++;
                                    }
                                }
                            }
                            if (cVar.f12686a == 1) {
                                bVarA.f15959h++;
                                aVar2.f15952e = gVar2.f12706j;
                            } else {
                                bVarA.f15958g++;
                                aVar2.d = gVar2.f12706j;
                            }
                            aVar.f14288s = bVarA;
                            str = strZ;
                        }
                    } else {
                        int iB = lVarA.f12280c.b(SeriesTextRecord.sid, true);
                        if (iB == Integer.MIN_VALUE) {
                            iB = -1;
                        }
                        aVar2 = (s1.a) ((LinkedHashMap) lVar.getControl().c().e().f13798a).get(Integer.valueOf(iB));
                        if (aVar2 != null && aVar2.f15951c.length != 0) {
                            objG = fVar.g(((i2.a) gVar3).f12265b - 1);
                            bVarA = aVar2.a(gVar2.f12706j);
                            if (bVarA == null) {
                                String strZ2 = z(aVar2, bVarA, cVar, gVar2.f12706j);
                                if (cVar.f12686a == 1) {
                                    b10 = aVar2.f15952e;
                                } else {
                                    b10 = aVar2.d;
                                }
                                b11 = gVar2.f12706j;
                                if (b11 < b10) {
                                    while (i14 < 9) {
                                        if (cVar.f12686a == 1) {
                                            aVar2.a(i14).f15959h = 0;
                                        } else {
                                            aVar2.a(i14).f15958g = 0;
                                        }
                                    }
                                } else if (b11 > b10) {
                                    while (i13 < gVar2.f12706j) {
                                        bVarA2 = aVar2.a(i13);
                                        if (cVar.f12686a == 1) {
                                            bVarA2.f15959h++;
                                        } else {
                                            bVarA2.f15958g++;
                                        }
                                    }
                                }
                                if (cVar.f12686a == 1) {
                                    bVarA.f15959h++;
                                    aVar2.f15952e = gVar2.f12706j;
                                } else {
                                    bVarA.f15958g++;
                                    aVar2.d = gVar2.f12706j;
                                }
                                aVar.f14288s = bVarA;
                                str = strZ2;
                            }
                        }
                    }
                }
            } else {
                str = str2;
                if (gVar2.f12708l >= 0) {
                    Object objG2 = fVar.g(((i2.a) gVar3).f12264a);
                    r rVarC = lVar.getControl().c();
                    if (rVarC.f2865e == null) {
                        rVarC.f2865e = new c2.a(0);
                    }
                    c2.a aVar3 = rVarC.f2865e;
                    int i15 = gVar2.f12708l;
                    if (i15 < 0) {
                        aVar3.getClass();
                    } else if (i15 < ((List) aVar3.f4824a).size()) {
                        objG = (String) ((List) aVar3.f4824a).get(i15);
                    }
                    Object obj = objG == null ? "" : objG;
                    objG = objG2;
                    str = obj;
                }
            }
            if (gVar3 != null && objG != null) {
                m.H(aVar.f14287r, ((i2.a) gVar3).f12266c, ((i2.a) objG).f12266c);
            }
            j2.b bVar = aVar.f14287r;
            boolean z10 = bVar.f12676e;
            if (z10 && bVar.f12677f) {
                aVar.f14286q.setTextSkewX(-0.2f);
            } else {
                if (!z10) {
                    if (bVar.f12677f) {
                        aVar.f14286q.setTextSkewX(-0.25f);
                    }
                }
                aVar.f14286q.setTypeface(Typeface.create(Typeface.SERIF, 0));
                Paint paint = aVar.f14286q;
                j2.b bVar2 = aVar.f14287r;
                paint.setTextSize((bVar2.f12675c / 100.0f) * bVar2.f12673a * x1.a.f18670f);
                aVar.f14286q.setColor(aVar.f14287r.d);
                length = str.length();
                fArr = new float[length];
                aVar.f14286q.getTextWidths(str, fArr);
                f10 = 0.0f;
                for (int i16 = 0; i16 < length; i16++) {
                    f10 += fArr[i16];
                }
                float f12 = aVar.f12660b + f10;
                f11 = x1.a.f18674j;
                i12 = (int) (f12 % f11);
                if (i12 > 0) {
                    f10 += f11 - i12;
                }
                int iCeil = (int) Math.ceil(aVar.f14286q.descent() - aVar.f14286q.ascent());
                aVar.d = (int) f10;
                aVar.f12662e = iCeil;
                aVar.f14285p = str;
            }
            aVar.f14286q.setFakeBoldText(true);
            aVar.f14286q.setTypeface(Typeface.create(Typeface.SERIF, 0));
            Paint paint2 = aVar.f14286q;
            j2.b bVar3 = aVar.f14287r;
            paint2.setTextSize((bVar3.f12675c / 100.0f) * bVar3.f12673a * x1.a.f18670f);
            aVar.f14286q.setColor(aVar.f14287r.d);
            length = str.length();
            fArr = new float[length];
            aVar.f14286q.getTextWidths(str, fArr);
            f10 = 0.0f;
            while (i16 < length) {
                f10 += fArr[i16];
            }
            float f13 = aVar.f12660b + f10;
            f11 = x1.a.f18674j;
            i12 = (int) (f13 % f11);
            if (i12 > 0) {
                f10 += f11 - i12;
            }
            int iCeil2 = (int) Math.ceil(aVar.f14286q.descent() - aVar.f14286q.ascent());
            aVar.d = (int) f10;
            aVar.f12662e = iCeil2;
            aVar.f14285p = str;
        }
        lVar.f14329p = aVar;
        return aVar;
    }

    public static String p0(String str) {
        if (str.substring(1, 2).equals("0")) {
            return s0(str);
        }
        if (!str.substring(1, 2).equals("1")) {
            if (str.substring(2, 3).equals("0")) {
                return r0(str);
            }
            return r0(str) + "-" + s0(str);
        }
        String[] strArr = new String[20];
        strArr[10] = "ten";
        strArr[11] = "eleven";
        strArr[12] = "twelve";
        strArr[13] = "thirteen";
        strArr[14] = "fourteen";
        strArr[15] = "fifteen";
        strArr[16] = "sixteen";
        strArr[17] = "seventeen";
        strArr[18] = "eighteen";
        strArr[19] = "nineteen";
        return strArr[Integer.parseInt(str.substring(1, 3))];
    }

    public static String q0(String str) {
        StringBuilder sb2;
        String strP0;
        if (str.substring(0, 1).equals("0")) {
            return p0(str);
        }
        if (str.substring(1, 3).equals("00")) {
            sb2 = new StringBuilder();
            sb2.append(t0(str));
            strP0 = " hundred";
        } else {
            sb2 = new StringBuilder();
            sb2.append(t0(str));
            sb2.append(" hundred ");
            strP0 = p0(str);
        }
        sb2.append(strP0);
        return sb2.toString();
    }

    public static r1.c r(g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element, Map map) {
        int iRound;
        p1.b bVarN0;
        boolean z10 = false;
        if (element == null) {
            r1.c cVar = new r1.c();
            p1.b bVar = new p1.b();
            bVar.f15138c = (byte) 0;
            bVar.d = -9145228;
            cVar.f15682b = bVar;
            cVar.f15680a = 1;
            return cVar;
        }
        if (element.attributeValue("w") != null) {
            float f10 = Integer.parseInt(element.attributeValue("w"));
            boolean z11 = x1.a.f18666a;
            iRound = Math.round((f10 * 96.0f) / 914400.0f);
        } else {
            iRound = 1;
        }
        Element element2 = element.element("prstDash");
        if (element2 != null && !"solid".equalsIgnoreCase(element2.attributeValue("val"))) {
            z10 = true;
        }
        if (element.element("noFill") != null || (bVarN0 = m.n0(gVar, zipPackage, packagePart, element, map)) == null) {
            return null;
        }
        r1.c cVar2 = new r1.c();
        cVar2.f15682b = bVarN0;
        cVar2.f15680a = iRound;
        cVar2.f15683c = z10;
        return cVar2;
    }

    public static String r0(String str) {
        String[] strArr = new String[10];
        strArr[1] = "ten";
        strArr[2] = "twenty";
        strArr[3] = "thirty";
        strArr[4] = "forty";
        strArr[5] = "fifty";
        strArr[6] = "sixty";
        strArr[7] = "seventy";
        strArr[8] = "eighty";
        strArr[9] = "ninety";
        return strArr[Integer.parseInt(str.substring(1, 2))];
    }

    public static final Result.Failure s(Throwable exception) {
        f.f(exception, "exception");
        return new Result.Failure(exception);
    }

    public static String s0(String str) {
        return new String[]{"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"}[Integer.parseInt(str.substring(2, 3))];
    }

    public static r1.c t(g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element, Map map) {
        p1.b bVarN0;
        int iRound;
        int i10 = 1;
        boolean z10 = false;
        if (element != null) {
            if (element.attributeValue("w") != null) {
                float f10 = Integer.parseInt(element.attributeValue("w"));
                boolean z11 = x1.a.f18666a;
                iRound = Math.round((f10 * 96.0f) / 914400.0f);
            } else {
                iRound = 1;
            }
            Element element2 = element.element("prstDash");
            z10 = (element2 == null || "solid".equalsIgnoreCase(element2.attributeValue("val"))) ? false : true;
            bVarN0 = element.element("noFill") == null ? m.n0(gVar, zipPackage, packagePart, element, map) : null;
            i10 = iRound;
        } else {
            bVarN0 = null;
        }
        if (bVarN0 == null) {
            return null;
        }
        r1.c cVar = new r1.c();
        cVar.f15682b = bVarN0;
        cVar.f15680a = i10;
        cVar.f15683c = z10;
        return cVar;
    }

    public static String t0(String str) {
        return new String[]{"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"}[Integer.parseInt(str.substring(0, 1))];
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    public static r1.c u(g gVar, ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, Element element) {
        p1.b bVarProcessBackground;
        int iRound;
        Element element2 = element.element("spPr").element("ln");
        Element element3 = element.element("style");
        int i10 = 1;
        boolean z10 = 0;
        z10 = 0;
        if (element2 != null) {
            if (element2.element("noFill") == null) {
                if (element2.attributeValue("w") != null) {
                    float f10 = Integer.parseInt(element2.attributeValue("w"));
                    boolean z11 = x1.a.f18666a;
                    iRound = Math.round((f10 * 96.0f) / 914400.0f);
                } else {
                    iRound = 1;
                }
                Element element4 = element2.element("prstDash");
                i10 = (element4 == null || "solid".equalsIgnoreCase(element4.attributeValue("val"))) ? 0 : 1;
                bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element2);
                if (bVarProcessBackground == null && element3 != null && element3.element("lnRef") != null) {
                    bVarProcessBackground = new p1.b();
                    bVarProcessBackground.f15138c = (byte) 0;
                    bVarProcessBackground.d = ReaderKit.instance().getColor(cVar, element3.element("lnRef"));
                }
                z10 = i10;
                i10 = iRound;
            } else {
                bVarProcessBackground = null;
            }
        } else if (element3 == null || element3.element("lnRef") == null) {
            bVarProcessBackground = null;
        } else {
            int color = ReaderKit.instance().getColor(cVar, element3.element("lnRef"));
            if ((16777215 & color) != 0) {
                p1.b bVar = new p1.b();
                bVar.f15138c = (byte) 0;
                bVar.d = color;
                bVarProcessBackground = bVar;
            } else {
                bVarProcessBackground = null;
            }
        }
        if (bVarProcessBackground == null) {
            return null;
        }
        r1.c cVar2 = new r1.c();
        cVar2.f15682b = bVarProcessBackground;
        cVar2.f15680a = i10;
        cVar2.f15683c = z10;
        return cVar2;
    }

    public static int u0(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    public static final Object v(long j10, kotlin.coroutines.c cVar) {
        if (j10 <= 0) {
            return eh.d.f10775a;
        }
        kotlinx.coroutines.g gVar = new kotlinx.coroutines.g(a0.a.E(cVar));
        gVar.n();
        if (j10 < Long.MAX_VALUE) {
            CoroutineContext.a aVar = gVar.f13563e.get(kotlin.coroutines.d.a.f13502a);
            x xVar = aVar instanceof x ? (x) aVar : null;
            if (xVar == null) {
                xVar = w.f13668a;
            }
            xVar.r(j10, gVar);
        }
        Object objM = gVar.m();
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : eh.d.f10775a;
    }

    public static final void v0(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z10) {
        if (adOverlayInfoParcel.f7042k != 4 || adOverlayInfoParcel.f7035c != null) {
            Intent intent = new Intent();
            intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
            intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.f7044m.zzd);
            intent.putExtra("shouldCallOnOverlayOpened", z10);
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
            intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            h1 h1Var = q.B.f17160c;
            h1.n(context, intent);
            return;
        }
        wa.a aVar = adOverlayInfoParcel.f7034b;
        if (aVar != null) {
            aVar.onAdClicked();
        }
        zzdcc zzdccVar = adOverlayInfoParcel.f7054y;
        if (zzdccVar != null) {
            zzdccVar.zzr();
        }
        Activity activityZzi = adOverlayInfoParcel.d.zzi();
        xa.g gVar = adOverlayInfoParcel.f7033a;
        if (gVar != null && gVar.f18754j && activityZzi != null) {
            context = activityZzi;
        }
        xa.a aVar2 = q.B.f17158a;
        xa.a.b(context, gVar, adOverlayInfoParcel.f7040i, gVar != null ? gVar.f18753i : null);
    }

    public static long w(long j10) {
        int i10 = (int) ((j10 >> 5) & 63);
        int i11 = (int) ((j10 >> 11) & 31);
        int i12 = (int) ((j10 >> 16) & 31);
        int i13 = (int) (((j10 >> 21) & 15) - 1);
        int i14 = (int) (((j10 >> 25) & 127) + 1980);
        Calendar calendar = Calendar.getInstance();
        calendar.set(i14, i13, i12, i11, i10, (int) ((j10 << 1) & 62));
        calendar.set(14, 0);
        return calendar.getTime().getTime() + (j10 >> 32);
    }

    public static long x(long j10) {
        long j11;
        if (j10 < 0) {
            return 2162688L;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        int i10 = calendar.get(1);
        if (i10 < 1980) {
            j11 = 2162688;
        } else {
            j11 = (calendar.get(13) >> 1) | ((i10 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
        }
        if (j11 != 2162688) {
            return j11 + ((j10 % 2000) << 32);
        }
        return 2162688L;
    }

    public static String y(String str, double d10) {
        String string;
        StringBuilder sb2;
        String str2;
        String[] strArrSplit = str.split(";");
        int length = strArrSplit.length;
        if (length != 1) {
            if (length == 2) {
                sb2 = new StringBuilder();
                sb2.append(strArrSplit[0]);
                sb2.append(";");
                str2 = strArrSplit[1];
            } else {
                if (length != 3 && length != 4) {
                    return "";
                }
                if (Math.abs(d10) > 1.0E-6d) {
                    sb2 = new StringBuilder();
                    sb2.append(strArrSplit[0]);
                    sb2.append(";");
                    str2 = strArrSplit[1];
                } else {
                    string = strArrSplit[2];
                    d10 = 0.0d;
                }
            }
            sb2.append(str2);
            string = sb2.toString();
        } else {
            string = strArrSplit[0];
        }
        return W(string, d10);
    }

    public static String z(s1.a aVar, s1.b bVar, j2.c cVar, int i10) {
        if (bVar.f15955c == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (char c4 : bVar.f15955c) {
            if (c4 < 0 || c4 >= '\t') {
                stringBuffer.append(c4);
            } else {
                s1.b bVarA = aVar.a(c4);
                int i11 = bVarA.f15953a;
                int i12 = (cVar.f12686a == 1 ? bVarA.f15959h : bVarA.f15958g) + i11;
                if (c4 < i10 && i12 > i11) {
                    i12--;
                }
                stringBuffer.append(H(i12, bVarA.f15954b));
            }
        }
        if (bVar.d == 1) {
            stringBuffer.append(" ");
        }
        return stringBuffer.toString();
    }

    @Override // d8.a
    public void a() {
    }

    @Override // e7.a
    public File c(a7.b bVar) {
        return null;
    }

    @Override // e7.a
    public void d(a7.b bVar, c7.d dVar) {
    }

    public void g0(View view, int i10, int i11, int i12, int i13) {
        if (!C) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                B = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e4) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e4);
            }
            C = true;
        }
        Method method = B;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    @Override // fb.b
    public int getAmount() {
        return 1;
    }

    @Override // fb.b
    public String getType() {
        return "";
    }

    public void h0(s3.a aVar, float f10) {
        CardView.a aVar2 = (CardView.a) aVar;
        s3.b bVar = (s3.b) aVar2.f2953a;
        boolean useCompatPadding = aVar2.f2954b.getUseCompatPadding();
        boolean preventCornerOverlap = aVar2.f2954b.getPreventCornerOverlap();
        if (f10 != bVar.f15997e || bVar.f15998f != useCompatPadding || bVar.f15999g != preventCornerOverlap) {
            bVar.f15997e = f10;
            bVar.f15998f = useCompatPadding;
            bVar.f15999g = preventCornerOverlap;
            bVar.c(null);
            bVar.invalidateSelf();
        }
        o0(aVar2);
    }

    public void i0(int i10, View view) {
        if (!E) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                D = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            E = true;
        }
        Field field = D;
        if (field != null) {
            try {
                D.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    @Override // a7.a
    public boolean n(Object obj, File file, a7.e eVar) {
        try {
            w7.a.b((ByteBuffer) obj, file);
            return true;
        } catch (IOException e4) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e4);
            }
            return false;
        }
    }

    public void o0(s3.a aVar) {
        float f10;
        CardView.a aVar2 = (CardView.a) aVar;
        if (!aVar2.f2954b.getUseCompatPadding()) {
            aVar2.a(0, 0, 0, 0);
            return;
        }
        Drawable drawable = aVar2.f2953a;
        float f11 = ((s3.b) drawable).f15997e;
        float f12 = ((s3.b) drawable).f15994a;
        CardView cardView = aVar2.f2954b;
        if (cardView.getPreventCornerOverlap()) {
            f10 = (float) (((1.0d - s3.c.f16004a) * ((double) f12)) + ((double) f11));
        } else {
            int i10 = s3.c.f16005b;
            f10 = f11;
        }
        int iCeil = (int) Math.ceil(f10);
        int iCeil2 = (int) Math.ceil(s3.c.a(f11, f12, cardView.getPreventCornerOverlap()));
        aVar2.a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.appcompat.app.d.b.InterfaceC0012b
    public void onClick() {
    }

    @Override // d8.a
    public void q() {
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzo());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        return zzbqx.zzb(obj);
    }
}
