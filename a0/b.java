package a0;

import a.i;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.debug.g;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.IInterface;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.drojian.pdfscanner.baselib.data.LanCode;
import com.drojian.pdfscanner.baselib.utils.d;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import i3.m;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Locale;
import ka.q;
import kotlin.jvm.internal.f;
import l6.d0;
import u9.z;
import wa.b2;
import wb.u2;
import wb.w2;

/* JADX INFO: loaded from: classes.dex */
public class b implements g.a, m, d0, z, zzbzc, u2, zb.a {
    public static LanCode D;
    public static boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f87a = {R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f89b = {android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f91c = {android.R.attr.minWidth};
    public static final int[] d = {R.attr.background, R.attr.backgroundSplit, R.attr.closeItemLayout, R.attr.height, R.attr.subtitleTextStyle, R.attr.titleTextStyle};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f92e = {R.attr.expandActivityOverflowButtonDrawable, R.attr.initialActivityCount};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f93f = {android.R.attr.layout, R.attr.buttonIconDimen, R.attr.buttonPanelSideLayout, R.attr.listItemLayout, R.attr.listLayout, R.attr.multiChoiceItemLayout, R.attr.showTitle, R.attr.singleChoiceItemLayout};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f94g = {android.R.attr.src, R.attr.srcCompat, R.attr.tint, R.attr.tintMode};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f95h = {android.R.attr.thumb, R.attr.tickMark, R.attr.tickMarkTint, R.attr.tickMarkTintMode};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f96i = {android.R.attr.textAppearance, android.R.attr.drawableTop, android.R.attr.drawableBottom, android.R.attr.drawableLeft, android.R.attr.drawableRight, android.R.attr.drawableStart, android.R.attr.drawableEnd};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f97j = {android.R.attr.textAppearance, R.attr.autoSizeMaxTextSize, R.attr.autoSizeMinTextSize, R.attr.autoSizePresetSizes, R.attr.autoSizeStepGranularity, R.attr.autoSizeTextType, R.attr.drawableBottomCompat, R.attr.drawableEndCompat, R.attr.drawableLeftCompat, R.attr.drawableRightCompat, R.attr.drawableStartCompat, R.attr.drawableTint, R.attr.drawableTintMode, R.attr.drawableTopCompat, R.attr.firstBaselineToTopHeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.lastBaselineToBottomHeight, R.attr.lineHeight, R.attr.textAllCaps, R.attr.textLocale};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f98k = {android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f99l = {R.attr.allowStacking};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f100m = {android.R.attr.button, R.attr.buttonCompat, R.attr.buttonTint, R.attr.buttonTintMode};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f101n = {android.R.attr.gravity, android.R.attr.orientation, android.R.attr.baselineAligned, android.R.attr.baselineAlignedChildIndex, android.R.attr.weightSum, R.attr.divider, R.attr.dividerPadding, R.attr.measureWithLargestChild, R.attr.showDividers};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f102o = {android.R.attr.layout_gravity, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_weight};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f103p = {android.R.attr.dropDownHorizontalOffset, android.R.attr.dropDownVerticalOffset};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f104q = {android.R.attr.enabled, android.R.attr.id, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.checkableBehavior};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f105r = {android.R.attr.icon, android.R.attr.enabled, android.R.attr.id, android.R.attr.checked, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.title, android.R.attr.titleCondensed, android.R.attr.alphabeticShortcut, android.R.attr.numericShortcut, android.R.attr.checkable, android.R.attr.onClick, R.attr.actionLayout, R.attr.actionProviderClass, R.attr.actionViewClass, R.attr.alphabeticModifiers, R.attr.contentDescription, R.attr.iconTint, R.attr.iconTintMode, R.attr.numericModifiers, R.attr.showAsAction, R.attr.tooltipText};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f106s = {android.R.attr.windowAnimationStyle, android.R.attr.itemTextAppearance, android.R.attr.horizontalDivider, android.R.attr.verticalDivider, android.R.attr.headerBackground, android.R.attr.itemBackground, android.R.attr.itemIconDisabledAlpha, R.attr.preserveIconSpacing, R.attr.subMenuArrow};
    public static final int[] t = {android.R.attr.popupBackground, android.R.attr.popupAnimationStyle, R.attr.overlapAnchor};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f107u = {R.attr.paddingBottomNoButtons, R.attr.paddingTopNoTitle};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f108v = {android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.voiceIcon};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f109w = {android.R.attr.entries, android.R.attr.popupBackground, android.R.attr.prompt, android.R.attr.dropDownWidth, R.attr.popupTheme};
    public static final int[] x = {android.R.attr.textOn, android.R.attr.textOff, android.R.attr.thumb, R.attr.showText, R.attr.splitTrack, R.attr.switchMinWidth, R.attr.switchPadding, R.attr.switchTextAppearance, R.attr.thumbTextPadding, R.attr.thumbTint, R.attr.thumbTintMode, R.attr.track, R.attr.trackTint, R.attr.trackTintMode};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f110y = {android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.textAllCaps, R.attr.textLocale};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f111z = {android.R.attr.gravity, android.R.attr.minHeight, R.attr.buttonGravity, R.attr.collapseContentDescription, R.attr.collapseIcon, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.logo, R.attr.logoDescription, R.attr.maxButtonHeight, R.attr.menu, R.attr.navigationContentDescription, R.attr.navigationIcon, R.attr.popupTheme, R.attr.subtitle, R.attr.subtitleTextAppearance, R.attr.subtitleTextColor, R.attr.title, R.attr.titleMargin, R.attr.titleMarginBottom, R.attr.titleMarginEnd, R.attr.titleMarginStart, R.attr.titleMarginTop, R.attr.titleMargins, R.attr.titleTextAppearance, R.attr.titleTextColor};
    public static final int[] A = {android.R.attr.theme, android.R.attr.focusable, R.attr.paddingEnd, R.attr.paddingStart, R.attr.theme};
    public static final int[] B = {android.R.attr.background, R.attr.backgroundTint, R.attr.backgroundTintMode};
    public static final int[] C = {android.R.attr.id, android.R.attr.layout, android.R.attr.inflatedId};
    public static final float[][] E = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] F = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] G = {95.047f, 100.0f, 108.883f};
    public static final float[][] H = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final int[] I = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static final b J = new b();
    public static final int[] K = {R.attr.adSize, R.attr.adSizes, R.attr.adUnitId};
    public static final byte[] L = {Field.SECTION, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMTEXT, Field.FORMCHECKBOX, Field.NOTEREF, Field.TOA, 74, Field.MERGESEQ, 76, 77, 78, Field.AUTOTEXT, 80, Field.ADDIN, 82, Field.FORMDROPDOWN, Field.ADVANCE, Field.DOCPROPERTY, 86, Field.CONTROL, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.LISTNUM, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, Field.EQ, Field.GOTOBUTTON, Field.MACROBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUM, Field.IMPORT, 56, Field.SYMBOL, 43, Field.GLOSSARY};
    public static final byte[] M = {Field.SECTION, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMTEXT, Field.FORMCHECKBOX, Field.NOTEREF, Field.TOA, 74, Field.MERGESEQ, 76, 77, 78, Field.AUTOTEXT, 80, Field.ADDIN, 82, Field.FORMDROPDOWN, Field.ADVANCE, Field.DOCPROPERTY, 86, Field.CONTROL, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.LISTNUM, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, Field.EQ, Field.GOTOBUTTON, Field.MACROBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUM, Field.IMPORT, 56, Field.SYMBOL, Field.DDE, Field.SHAPE};
    public static final b O = new b();
    public static final /* synthetic */ b P = new b();
    public static final /* synthetic */ b X = new b();
    public static final String[] Y = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] Z = {"ad_impression"};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String[] f88a0 = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String[] f90b0 = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    public static int f(double d10, int i10) {
        if (d10 > 0.0d) {
            i10 = (int) ((((double) (255 - i10)) * d10) + ((double) i10));
        } else if (d10 < 0.0d) {
            i10 = (int) ((d10 + 1.0d) * ((double) i10));
        }
        return i10 > 255 ? FunctionEval.FunctionID.EXTERNAL_FUNC : i10;
    }

    public static String i(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int i12 = i10 + 1;
            bArr3[i10] = bArr2[(bArr[i11] & 255) >> 2];
            int i13 = i12 + 1;
            int i14 = i11 + 1;
            bArr3[i12] = bArr2[((bArr[i11] & 3) << 4) | ((bArr[i14] & 255) >> 4)];
            int i15 = i13 + 1;
            int i16 = (bArr[i14] & 15) << 2;
            int i17 = i11 + 2;
            bArr3[i13] = bArr2[i16 | ((bArr[i17] & 255) >> 6)];
            i10 = i15 + 1;
            bArr3[i15] = bArr2[bArr[i17] & Field.BARCODE];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            int i18 = i10 + 1;
            bArr3[i10] = bArr2[(bArr[length] & 255) >> 2];
            int i19 = i18 + 1;
            bArr3[i18] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i19] = 61;
            bArr3[i19 + 1] = 61;
        } else if (length2 == 2) {
            int i20 = i10 + 1;
            bArr3[i10] = bArr2[(bArr[length] & 255) >> 2];
            int i21 = i20 + 1;
            int i22 = (bArr[length] & 3) << 4;
            int i23 = length + 1;
            bArr3[i20] = bArr2[((bArr[i23] & 255) >> 4) | i22];
            bArr3[i21] = bArr2[(bArr[i23] & 15) << 2];
            bArr3[i21 + 1] = 61;
        }
        try {
            return new String(bArr3, CharEncoding.US_ASCII);
        } catch (UnsupportedEncodingException e4) {
            throw new AssertionError(e4);
        }
    }

    public static int k(double d10, int i10) {
        return Color.rgb(f(d10, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), f(d10, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), f(d10, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
    }

    public static LanCode l(Context context) {
        f.f(context, "context");
        if (D == null) {
            String strD = d.f5680b.a(context).d("ps_lc_code", "");
            if (!(strD.length() > 0)) {
                try {
                    Locale locale = Locale.getDefault();
                    f.e(locale, "getDefault()");
                    return e8.a.a(locale);
                } catch (Throwable th2) {
                    fd.b.P("lugclc", th2);
                    int i10 = Build.VERSION.SDK_INT;
                    Configuration configuration = context.getResources().getConfiguration();
                    Locale locale2 = i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale;
                    String language = locale2.getLanguage();
                    f.e(language, "locale.language");
                    Locale ROOT = Locale.ROOT;
                    f.e(ROOT, "ROOT");
                    String lowerCase = language.toLowerCase(ROOT);
                    f.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String country = locale2.getCountry();
                    f.e(country, "locale.country");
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
                        if (f.a(lowerCase, "zh") && f.a(lowerCase2, "tw")) {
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
            }
            D = LanCode.valueOf(strD);
        }
        LanCode lanCode = D;
        f.c(lanCode);
        return lanCode;
    }

    public static boolean m(Context context) {
        f.f(context, "context");
        return f.a(l(context).getLocalName(), LanCode.AR.getLocalName());
    }

    public static boolean n(Context context) {
        f.f(context, "context");
        return f.a(l(context).getLocalName(), LanCode.IN.getLocalName());
    }

    public static float o(int i10) {
        float f10 = i10 / 255.0f;
        return (f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static boolean p(Activity activity, int i10, int i11) {
        f.f(activity, fd.b.t("FWMuaSxpBnk=", "7stZZrCL"));
        if (i10 != 3245 || i11 != -1) {
            return false;
        }
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FGUPdBByZQ==", "uLN8OczS"), i.j("NmUtdE1yP19EaCtuOHNuczJvAF8WZVNk", "DsPL8ZM7", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
        int i12 = h.f.f11673l;
        h.f.a.a(activity, null).show();
        return true;
    }

    public static int q(byte b10, byte b11, byte b12) {
        return ((b10 << 16) & 16711680) | (-16777216) | ((b11 << 8) & 65280) | (b12 & 255);
    }

    public static int r(int i10, int i11, int i12) {
        return ((i10 << 16) & 16711680) | (-16777216) | ((i11 << 8) & 65280) | (i12 & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static boolean s(y8.i iVar, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        long jK;
        int i10;
        boolean z14;
        long length = iVar.getLength();
        long j10 = 4096;
        long j11 = -1;
        if (length != -1 && length <= 4096) {
            j10 = length;
        }
        int i11 = (int) j10;
        q qVar = new q(64);
        boolean z15 = false;
        int i12 = 0;
        boolean z16 = false;
        while (true) {
            if (i12 < i11) {
                qVar.y(8);
                if (iVar.e(qVar.f13436a, z15 ? 1 : 0, 8, true)) {
                    long jS = qVar.s();
                    int iC = qVar.c();
                    if (jS == 1) {
                        iVar.a(8, 8, qVar.f13436a);
                        i10 = 16;
                        qVar.A(16);
                        jK = qVar.k();
                    } else {
                        if (jS == 0) {
                            long length2 = iVar.getLength();
                            if (length2 != j11) {
                                jS = (length2 - iVar.f()) + ((long) 8);
                            }
                        }
                        jK = jS;
                        i10 = 8;
                    }
                    long j12 = i10;
                    if (jK < j12) {
                        return z15;
                    }
                    i12 += i10;
                    if (iC == 1836019574) {
                        i11 += (int) jK;
                        if (length != -1 && i11 > length) {
                            i11 = (int) length;
                        }
                        j11 = -1;
                    } else {
                        if (iC == 1836019558 || iC == 1836475768) {
                            z12 = true;
                            z13 = true;
                            if (z16 || z10 != z13) {
                                return false;
                            }
                            return z12;
                        }
                        if ((((long) i12) + jK) - j12 < i11) {
                            int i13 = (int) (jK - j12);
                            i12 += i13;
                            if (iC == 1718909296) {
                                if (i13 < 8) {
                                    return false;
                                }
                                qVar.y(i13);
                                iVar.a(0, i13, qVar.f13436a);
                                int i14 = i13 / 4;
                                for (int i15 = 0; i15 < i14; i15++) {
                                    if (i15 != 1) {
                                        int iC2 = qVar.c();
                                        if ((iC2 >>> 8) == 3368816 || (iC2 == 1751476579 && z11)) {
                                            z14 = true;
                                            break;
                                        }
                                        int[] iArr = I;
                                        int i16 = 0;
                                        while (true) {
                                            if (i16 >= 29) {
                                                z14 = false;
                                                break;
                                            }
                                            if (iArr[i16] == iC2) {
                                                z14 = true;
                                                break;
                                            }
                                            i16++;
                                        }
                                        if (z14) {
                                            z16 = true;
                                            break;
                                        }
                                    } else {
                                        qVar.C(4);
                                    }
                                }
                                if (!z16) {
                                    return false;
                                }
                            } else if (i13 != 0) {
                                iVar.g(i13);
                            }
                            j11 = -1;
                            z15 = false;
                        }
                    }
                }
            }
            z12 = true;
            z13 = false;
            if (z16) {
            }
            return false;
        }
    }

    public static String t(String str) {
        f.f(str, fd.b.t("BXJs", "gNpZeqyM"));
        try {
            Uri uri = Uri.parse(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(uri.getScheme());
            sb2.append(fd.b.t("Xi8v", "1hNmnTl8"));
            sb2.append(uri.getHost());
            sb2.append(TextUtils.isEmpty(uri.getPath()) ? "" : fd.b.t("XC4u", "is5kBBwH"));
            return sb2.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return str;
        }
    }

    public static Context v(Context context) {
        f.f(context, "<this>");
        try {
            LanCode lanCodeL = l(context);
            if (context.getApplicationContext() instanceof c8.a) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.drojian.pdfscanner.baselib.BaseApplication");
                }
                if (!((c8.a) applicationContext).a().contains(lanCodeL)) {
                    lanCodeL = LanCode.EN;
                }
            }
            Configuration configuration = context.getResources().getConfiguration();
            configuration.setLocale(e8.a.b(lanCodeL));
            if (Build.VERSION.SDK_INT < 24) {
                context.getResources().updateConfiguration(configuration, null);
                return context;
            }
            context.getResources().updateConfiguration(configuration, null);
            Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
            f.e(contextCreateConfigurationContext, "newContext.createConfigurationContext(configuration)");
            return contextCreateConfigurationContext;
        } catch (Exception e4) {
            e4.printStackTrace();
            return context;
        }
    }

    public static float y() {
        return ((float) Math.pow((((double) 50.0f) + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    @Override // u9.z
    public boolean a() {
        return true;
    }

    @Override // u9.z
    public int b(t1.b bVar, DecoderInputBuffer decoderInputBuffer, int i10) {
        decoderInputBuffer.f17580a = 4;
        return -4;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.debug.g.a
    public void c(e0.d dVar, String str) {
        fd.b.t("FmUjYQllC2lcZQBvMGVs", "GlIdyQVm");
        f.f(str, fd.b.t("CmU6TgVtZQ==", "D1fj1T6h"));
    }

    @Override // u9.z
    public void d() {
    }

    @Override // u9.z
    public int e(long j10) {
        return 0;
    }

    public boolean g(int i10) {
        return 4 <= i10 || Log.isLoggable("FirebaseCrashlytics", i10);
    }

    public void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // l6.d0
    public Object j(JsonReader jsonReader, float f10) {
        return l6.m.b(jsonReader, f10);
    }

    @Override // zb.a
    public /* bridge */ /* synthetic */ Object then(zb.g gVar) {
        return null;
    }

    public void u() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public void w(String str) {
        if (g(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void x(String str, Exception exc) {
        if (g(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzw());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
        return iInterfaceQueryLocalInterface instanceof b2 ? (b2) iInterfaceQueryLocalInterface : new b2(obj);
    }
}
