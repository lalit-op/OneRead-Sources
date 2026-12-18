package a0;

import alldocumentreader.office.viewer.filereader.utils.debug.j;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.drojian.pdfscanner.baselib.utils.d;
import com.google.ads.ADRequestList;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import ka.z;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.text.i;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.n;
import l6.d0;
import m3.k;
import m3.l;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import og.c;
import org.json.JSONArray;
import p7.g;
import p7.m;
import rb.a;
import w1.p;
import wa.i1;
import wb.e;
import wb.u2;
import wb.w2;
import zb.f;

/* JADX INFO: loaded from: classes.dex */
public class a implements s.a.b, d8.a, g, ud.a, wh.b, d0, o7.b, m, mb.m, zzbzc, e, u2, f {
    public static final a A0;
    public static final char[] B0;
    public static final char[] C0;
    public static final int[] D0;
    public static final /* synthetic */ a E0;
    public static final /* synthetic */ a F0;
    public static final /* synthetic */ a G0;
    public static fd.b H0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f44b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static boolean f45b0;
    public static boolean c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static boolean f47d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static boolean f49e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static boolean f51f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static boolean f53g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static boolean f55h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static boolean f57i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static boolean f59j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static boolean f61k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static Integer f63l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static boolean f65m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static boolean f67n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static boolean f69o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static boolean f71p0;
    public static final String[] q0;
    public static boolean r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final byte[] f75s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String[] f76t0;
    public static final int[] u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final xg.b f79v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final a f81w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int[] f82x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int[] f84y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int[] f86z0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f46c = {R.attr.background, R.attr.touchscreenBlocksFocus, R.attr.keyboardNavigationCluster, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.expanded, alldocumentreader.office.viewer.filereader.R.attr.liftOnScroll, alldocumentreader.office.viewer.filereader.R.attr.liftOnScrollTargetViewId, alldocumentreader.office.viewer.filereader.R.attr.statusBarForeground};
    public static final int[] d = {alldocumentreader.office.viewer.filereader.R.attr.layout_scrollFlags, alldocumentreader.office.viewer.filereader.R.attr.layout_scrollInterpolator};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f48e = {alldocumentreader.office.viewer.filereader.R.attr.backgroundColor, alldocumentreader.office.viewer.filereader.R.attr.badgeGravity, alldocumentreader.office.viewer.filereader.R.attr.badgeTextColor, alldocumentreader.office.viewer.filereader.R.attr.horizontalOffset, alldocumentreader.office.viewer.filereader.R.attr.maxCharacterCount, alldocumentreader.office.viewer.filereader.R.attr.number, alldocumentreader.office.viewer.filereader.R.attr.verticalOffset};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f50f = {alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.fabAlignmentMode, alldocumentreader.office.viewer.filereader.R.attr.fabAnimationMode, alldocumentreader.office.viewer.filereader.R.attr.fabCradleMargin, alldocumentreader.office.viewer.filereader.R.attr.fabCradleRoundedCornerRadius, alldocumentreader.office.viewer.filereader.R.attr.fabCradleVerticalOffset, alldocumentreader.office.viewer.filereader.R.attr.hideOnScroll, alldocumentreader.office.viewer.filereader.R.attr.paddingBottomSystemWindowInsets, alldocumentreader.office.viewer.filereader.R.attr.paddingLeftSystemWindowInsets, alldocumentreader.office.viewer.filereader.R.attr.paddingRightSystemWindowInsets};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f52g = {alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.itemBackground, alldocumentreader.office.viewer.filereader.R.attr.itemHorizontalTranslationEnabled, alldocumentreader.office.viewer.filereader.R.attr.itemIconSize, alldocumentreader.office.viewer.filereader.R.attr.itemIconTint, alldocumentreader.office.viewer.filereader.R.attr.itemRippleColor, alldocumentreader.office.viewer.filereader.R.attr.itemTextAppearanceActive, alldocumentreader.office.viewer.filereader.R.attr.itemTextAppearanceInactive, alldocumentreader.office.viewer.filereader.R.attr.itemTextColor, alldocumentreader.office.viewer.filereader.R.attr.labelVisibilityMode, alldocumentreader.office.viewer.filereader.R.attr.menu};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f54h = {R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.behavior_draggable, alldocumentreader.office.viewer.filereader.R.attr.behavior_expandedOffset, alldocumentreader.office.viewer.filereader.R.attr.behavior_fitToContents, alldocumentreader.office.viewer.filereader.R.attr.behavior_halfExpandedRatio, alldocumentreader.office.viewer.filereader.R.attr.behavior_hideable, alldocumentreader.office.viewer.filereader.R.attr.behavior_peekHeight, alldocumentreader.office.viewer.filereader.R.attr.behavior_saveFlags, alldocumentreader.office.viewer.filereader.R.attr.behavior_skipCollapsed, alldocumentreader.office.viewer.filereader.R.attr.gestureInsetBottomIgnored, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f56i = {R.attr.minWidth, R.attr.minHeight, alldocumentreader.office.viewer.filereader.R.attr.cardBackgroundColor, alldocumentreader.office.viewer.filereader.R.attr.cardCornerRadius, alldocumentreader.office.viewer.filereader.R.attr.cardElevation, alldocumentreader.office.viewer.filereader.R.attr.cardMaxElevation, alldocumentreader.office.viewer.filereader.R.attr.cardPreventCornerOverlap, alldocumentreader.office.viewer.filereader.R.attr.cardUseCompatPadding, alldocumentreader.office.viewer.filereader.R.attr.contentPadding, alldocumentreader.office.viewer.filereader.R.attr.contentPaddingBottom, alldocumentreader.office.viewer.filereader.R.attr.contentPaddingLeft, alldocumentreader.office.viewer.filereader.R.attr.contentPaddingRight, alldocumentreader.office.viewer.filereader.R.attr.contentPaddingTop};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f58j = {R.attr.textAppearance, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, alldocumentreader.office.viewer.filereader.R.attr.checkedIcon, alldocumentreader.office.viewer.filereader.R.attr.checkedIconEnabled, alldocumentreader.office.viewer.filereader.R.attr.checkedIconTint, alldocumentreader.office.viewer.filereader.R.attr.checkedIconVisible, alldocumentreader.office.viewer.filereader.R.attr.chipBackgroundColor, alldocumentreader.office.viewer.filereader.R.attr.chipCornerRadius, alldocumentreader.office.viewer.filereader.R.attr.chipEndPadding, alldocumentreader.office.viewer.filereader.R.attr.chipIcon, alldocumentreader.office.viewer.filereader.R.attr.chipIconEnabled, alldocumentreader.office.viewer.filereader.R.attr.chipIconSize, alldocumentreader.office.viewer.filereader.R.attr.chipIconTint, alldocumentreader.office.viewer.filereader.R.attr.chipIconVisible, alldocumentreader.office.viewer.filereader.R.attr.chipMinHeight, alldocumentreader.office.viewer.filereader.R.attr.chipMinTouchTargetSize, alldocumentreader.office.viewer.filereader.R.attr.chipStartPadding, alldocumentreader.office.viewer.filereader.R.attr.chipStrokeColor, alldocumentreader.office.viewer.filereader.R.attr.chipStrokeWidth, alldocumentreader.office.viewer.filereader.R.attr.chipSurfaceColor, alldocumentreader.office.viewer.filereader.R.attr.closeIcon, alldocumentreader.office.viewer.filereader.R.attr.closeIconEnabled, alldocumentreader.office.viewer.filereader.R.attr.closeIconEndPadding, alldocumentreader.office.viewer.filereader.R.attr.closeIconSize, alldocumentreader.office.viewer.filereader.R.attr.closeIconStartPadding, alldocumentreader.office.viewer.filereader.R.attr.closeIconTint, alldocumentreader.office.viewer.filereader.R.attr.closeIconVisible, alldocumentreader.office.viewer.filereader.R.attr.ensureMinTouchTargetSize, alldocumentreader.office.viewer.filereader.R.attr.hideMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.iconEndPadding, alldocumentreader.office.viewer.filereader.R.attr.iconStartPadding, alldocumentreader.office.viewer.filereader.R.attr.rippleColor, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.showMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.textEndPadding, alldocumentreader.office.viewer.filereader.R.attr.textStartPadding};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f60k = {alldocumentreader.office.viewer.filereader.R.attr.checkedChip, alldocumentreader.office.viewer.filereader.R.attr.chipSpacing, alldocumentreader.office.viewer.filereader.R.attr.chipSpacingHorizontal, alldocumentreader.office.viewer.filereader.R.attr.chipSpacingVertical, alldocumentreader.office.viewer.filereader.R.attr.selectionRequired, alldocumentreader.office.viewer.filereader.R.attr.singleLine, alldocumentreader.office.viewer.filereader.R.attr.singleSelection};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f62l = {alldocumentreader.office.viewer.filereader.R.attr.collapsedTitleGravity, alldocumentreader.office.viewer.filereader.R.attr.collapsedTitleTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.contentScrim, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleGravity, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleMargin, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleMarginBottom, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleMarginEnd, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleMarginStart, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleMarginTop, alldocumentreader.office.viewer.filereader.R.attr.expandedTitleTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.maxLines, alldocumentreader.office.viewer.filereader.R.attr.scrimAnimationDuration, alldocumentreader.office.viewer.filereader.R.attr.scrimVisibleHeightTrigger, alldocumentreader.office.viewer.filereader.R.attr.statusBarScrim, alldocumentreader.office.viewer.filereader.R.attr.title, alldocumentreader.office.viewer.filereader.R.attr.titleEnabled, alldocumentreader.office.viewer.filereader.R.attr.toolbarId};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f64m = {alldocumentreader.office.viewer.filereader.R.attr.layout_collapseMode, alldocumentreader.office.viewer.filereader.R.attr.layout_collapseParallaxMultiplier};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f66n = {alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.extendMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.hideMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.showMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.shrinkMotionSpec};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f68o = {alldocumentreader.office.viewer.filereader.R.attr.behavior_autoHide, alldocumentreader.office.viewer.filereader.R.attr.behavior_autoShrink};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f70p = {R.attr.enabled, alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.backgroundTintMode, alldocumentreader.office.viewer.filereader.R.attr.borderWidth, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.ensureMinTouchTargetSize, alldocumentreader.office.viewer.filereader.R.attr.fabCustomSize, alldocumentreader.office.viewer.filereader.R.attr.fabSize, alldocumentreader.office.viewer.filereader.R.attr.hideMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.hoveredFocusedTranslationZ, alldocumentreader.office.viewer.filereader.R.attr.maxImageSize, alldocumentreader.office.viewer.filereader.R.attr.pressedTranslationZ, alldocumentreader.office.viewer.filereader.R.attr.rippleColor, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.showMotionSpec, alldocumentreader.office.viewer.filereader.R.attr.useCompatPadding};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f72q = {alldocumentreader.office.viewer.filereader.R.attr.behavior_autoHide};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f73r = {R.attr.gravity, alldocumentreader.office.viewer.filereader.R.attr.flChildSpacing, alldocumentreader.office.viewer.filereader.R.attr.flChildSpacingForLastRow, alldocumentreader.office.viewer.filereader.R.attr.flFlow, alldocumentreader.office.viewer.filereader.R.attr.flMaxRows, alldocumentreader.office.viewer.filereader.R.attr.flMinChildSpacing, alldocumentreader.office.viewer.filereader.R.attr.flRowSpacing, alldocumentreader.office.viewer.filereader.R.attr.flRowVerticalGravity, alldocumentreader.office.viewer.filereader.R.attr.flRtl, alldocumentreader.office.viewer.filereader.R.attr.itemSpacing, alldocumentreader.office.viewer.filereader.R.attr.lineSpacing};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f74s = {R.attr.foreground, R.attr.foregroundGravity, alldocumentreader.office.viewer.filereader.R.attr.foregroundInsidePadding};
    public static final int[] t = {alldocumentreader.office.viewer.filereader.R.attr.paddingBottomSystemWindowInsets, alldocumentreader.office.viewer.filereader.R.attr.paddingLeftSystemWindowInsets, alldocumentreader.office.viewer.filereader.R.attr.paddingRightSystemWindowInsets};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f77u = {R.attr.inputType};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f78v = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.backgroundTintMode, alldocumentreader.office.viewer.filereader.R.attr.cornerRadius, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.icon, alldocumentreader.office.viewer.filereader.R.attr.iconGravity, alldocumentreader.office.viewer.filereader.R.attr.iconPadding, alldocumentreader.office.viewer.filereader.R.attr.iconSize, alldocumentreader.office.viewer.filereader.R.attr.iconTint, alldocumentreader.office.viewer.filereader.R.attr.iconTintMode, alldocumentreader.office.viewer.filereader.R.attr.rippleColor, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.strokeColor, alldocumentreader.office.viewer.filereader.R.attr.strokeWidth};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f80w = {alldocumentreader.office.viewer.filereader.R.attr.checkedButton, alldocumentreader.office.viewer.filereader.R.attr.selectionRequired, alldocumentreader.office.viewer.filereader.R.attr.singleSelection};
    public static final int[] x = {R.attr.windowFullscreen, alldocumentreader.office.viewer.filereader.R.attr.dayInvalidStyle, alldocumentreader.office.viewer.filereader.R.attr.daySelectedStyle, alldocumentreader.office.viewer.filereader.R.attr.dayStyle, alldocumentreader.office.viewer.filereader.R.attr.dayTodayStyle, alldocumentreader.office.viewer.filereader.R.attr.rangeFillColor, alldocumentreader.office.viewer.filereader.R.attr.yearSelectedStyle, alldocumentreader.office.viewer.filereader.R.attr.yearStyle, alldocumentreader.office.viewer.filereader.R.attr.yearTodayStyle};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f83y = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, alldocumentreader.office.viewer.filereader.R.attr.itemFillColor, alldocumentreader.office.viewer.filereader.R.attr.itemShapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.itemShapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.itemStrokeColor, alldocumentreader.office.viewer.filereader.R.attr.itemStrokeWidth, alldocumentreader.office.viewer.filereader.R.attr.itemTextColor};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f85z = {R.attr.checkable, alldocumentreader.office.viewer.filereader.R.attr.cardForegroundColor, alldocumentreader.office.viewer.filereader.R.attr.checkedIcon, alldocumentreader.office.viewer.filereader.R.attr.checkedIconTint, alldocumentreader.office.viewer.filereader.R.attr.rippleColor, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.state_dragged, alldocumentreader.office.viewer.filereader.R.attr.strokeColor, alldocumentreader.office.viewer.filereader.R.attr.strokeWidth};
    public static final int[] A = {alldocumentreader.office.viewer.filereader.R.attr.buttonTint, alldocumentreader.office.viewer.filereader.R.attr.useMaterialThemeColors};
    public static final int[] B = {alldocumentreader.office.viewer.filereader.R.attr.buttonTint, alldocumentreader.office.viewer.filereader.R.attr.useMaterialThemeColors};
    public static final int[] C = {alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay};
    public static final int[] D = {R.attr.lineHeight, alldocumentreader.office.viewer.filereader.R.attr.lineHeight};
    public static final int[] E = {R.attr.textAppearance, R.attr.lineHeight, alldocumentreader.office.viewer.filereader.R.attr.lineHeight};
    public static final int[] F = {R.attr.background, R.attr.fitsSystemWindows, R.attr.maxWidth, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.headerLayout, alldocumentreader.office.viewer.filereader.R.attr.itemBackground, alldocumentreader.office.viewer.filereader.R.attr.itemHorizontalPadding, alldocumentreader.office.viewer.filereader.R.attr.itemIconPadding, alldocumentreader.office.viewer.filereader.R.attr.itemIconSize, alldocumentreader.office.viewer.filereader.R.attr.itemIconTint, alldocumentreader.office.viewer.filereader.R.attr.itemMaxLines, alldocumentreader.office.viewer.filereader.R.attr.itemShapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.itemShapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.itemShapeFillColor, alldocumentreader.office.viewer.filereader.R.attr.itemShapeInsetBottom, alldocumentreader.office.viewer.filereader.R.attr.itemShapeInsetEnd, alldocumentreader.office.viewer.filereader.R.attr.itemShapeInsetStart, alldocumentreader.office.viewer.filereader.R.attr.itemShapeInsetTop, alldocumentreader.office.viewer.filereader.R.attr.itemTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.itemTextColor, alldocumentreader.office.viewer.filereader.R.attr.menu};
    public static final int[] G = {alldocumentreader.office.viewer.filereader.R.attr.insetForeground};
    public static final int[] H = {alldocumentreader.office.viewer.filereader.R.attr.behavior_overlapTop};
    public static final int[] I = {alldocumentreader.office.viewer.filereader.R.attr.cornerFamily, alldocumentreader.office.viewer.filereader.R.attr.cornerFamilyBottomLeft, alldocumentreader.office.viewer.filereader.R.attr.cornerFamilyBottomRight, alldocumentreader.office.viewer.filereader.R.attr.cornerFamilyTopLeft, alldocumentreader.office.viewer.filereader.R.attr.cornerFamilyTopRight, alldocumentreader.office.viewer.filereader.R.attr.cornerSize, alldocumentreader.office.viewer.filereader.R.attr.cornerSizeBottomLeft, alldocumentreader.office.viewer.filereader.R.attr.cornerSizeBottomRight, alldocumentreader.office.viewer.filereader.R.attr.cornerSizeTopLeft, alldocumentreader.office.viewer.filereader.R.attr.cornerSizeTopRight};
    public static final int[] J = {alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.strokeColor, alldocumentreader.office.viewer.filereader.R.attr.strokeWidth};
    public static final int[] K = {R.attr.enabled, R.attr.value, R.attr.stepSize, R.attr.valueFrom, R.attr.valueTo, alldocumentreader.office.viewer.filereader.R.attr.haloColor, alldocumentreader.office.viewer.filereader.R.attr.haloRadius, alldocumentreader.office.viewer.filereader.R.attr.labelBehavior, alldocumentreader.office.viewer.filereader.R.attr.labelStyle, alldocumentreader.office.viewer.filereader.R.attr.thumbColor, alldocumentreader.office.viewer.filereader.R.attr.thumbElevation, alldocumentreader.office.viewer.filereader.R.attr.thumbRadius, alldocumentreader.office.viewer.filereader.R.attr.tickColor, alldocumentreader.office.viewer.filereader.R.attr.tickColorActive, alldocumentreader.office.viewer.filereader.R.attr.tickColorInactive, alldocumentreader.office.viewer.filereader.R.attr.trackColor, alldocumentreader.office.viewer.filereader.R.attr.trackColorActive, alldocumentreader.office.viewer.filereader.R.attr.trackColorInactive, alldocumentreader.office.viewer.filereader.R.attr.trackHeight};
    public static final int[] L = {R.attr.maxWidth, alldocumentreader.office.viewer.filereader.R.attr.actionTextColorAlpha, alldocumentreader.office.viewer.filereader.R.attr.animationMode, alldocumentreader.office.viewer.filereader.R.attr.backgroundOverlayColorAlpha, alldocumentreader.office.viewer.filereader.R.attr.backgroundTint, alldocumentreader.office.viewer.filereader.R.attr.backgroundTintMode, alldocumentreader.office.viewer.filereader.R.attr.elevation, alldocumentreader.office.viewer.filereader.R.attr.maxActionInlineWidth};
    public static final int[] M = {alldocumentreader.office.viewer.filereader.R.attr.useMaterialThemeColors};
    public static final int[] N = {R.attr.icon, R.attr.layout, R.attr.text};
    public static final int[] O = {alldocumentreader.office.viewer.filereader.R.attr.tabBackground, alldocumentreader.office.viewer.filereader.R.attr.tabContentStart, alldocumentreader.office.viewer.filereader.R.attr.tabGravity, alldocumentreader.office.viewer.filereader.R.attr.tabIconTint, alldocumentreader.office.viewer.filereader.R.attr.tabIconTintMode, alldocumentreader.office.viewer.filereader.R.attr.tabIndicator, alldocumentreader.office.viewer.filereader.R.attr.tabIndicatorAnimationDuration, alldocumentreader.office.viewer.filereader.R.attr.tabIndicatorColor, alldocumentreader.office.viewer.filereader.R.attr.tabIndicatorFullWidth, alldocumentreader.office.viewer.filereader.R.attr.tabIndicatorGravity, alldocumentreader.office.viewer.filereader.R.attr.tabIndicatorHeight, alldocumentreader.office.viewer.filereader.R.attr.tabInlineLabel, alldocumentreader.office.viewer.filereader.R.attr.tabMaxWidth, alldocumentreader.office.viewer.filereader.R.attr.tabMinWidth, alldocumentreader.office.viewer.filereader.R.attr.tabMode, alldocumentreader.office.viewer.filereader.R.attr.tabPadding, alldocumentreader.office.viewer.filereader.R.attr.tabPaddingBottom, alldocumentreader.office.viewer.filereader.R.attr.tabPaddingEnd, alldocumentreader.office.viewer.filereader.R.attr.tabPaddingStart, alldocumentreader.office.viewer.filereader.R.attr.tabPaddingTop, alldocumentreader.office.viewer.filereader.R.attr.tabRippleColor, alldocumentreader.office.viewer.filereader.R.attr.tabSelectedTextColor, alldocumentreader.office.viewer.filereader.R.attr.tabTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.tabTextColor, alldocumentreader.office.viewer.filereader.R.attr.tabUnboundedRipple};
    public static final int[] P = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, alldocumentreader.office.viewer.filereader.R.attr.fontFamily, alldocumentreader.office.viewer.filereader.R.attr.fontVariationSettings, alldocumentreader.office.viewer.filereader.R.attr.textAllCaps, alldocumentreader.office.viewer.filereader.R.attr.textLocale};
    public static final int[] X = {alldocumentreader.office.viewer.filereader.R.attr.textInputLayoutFocusedRectEnabled};
    public static final int[] Y = {R.attr.enabled, R.attr.textColorHint, R.attr.hint, alldocumentreader.office.viewer.filereader.R.attr.boxBackgroundColor, alldocumentreader.office.viewer.filereader.R.attr.boxBackgroundMode, alldocumentreader.office.viewer.filereader.R.attr.boxCollapsedPaddingTop, alldocumentreader.office.viewer.filereader.R.attr.boxCornerRadiusBottomEnd, alldocumentreader.office.viewer.filereader.R.attr.boxCornerRadiusBottomStart, alldocumentreader.office.viewer.filereader.R.attr.boxCornerRadiusTopEnd, alldocumentreader.office.viewer.filereader.R.attr.boxCornerRadiusTopStart, alldocumentreader.office.viewer.filereader.R.attr.boxStrokeColor, alldocumentreader.office.viewer.filereader.R.attr.boxStrokeErrorColor, alldocumentreader.office.viewer.filereader.R.attr.boxStrokeWidth, alldocumentreader.office.viewer.filereader.R.attr.boxStrokeWidthFocused, alldocumentreader.office.viewer.filereader.R.attr.counterEnabled, alldocumentreader.office.viewer.filereader.R.attr.counterMaxLength, alldocumentreader.office.viewer.filereader.R.attr.counterOverflowTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.counterOverflowTextColor, alldocumentreader.office.viewer.filereader.R.attr.counterTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.counterTextColor, alldocumentreader.office.viewer.filereader.R.attr.endIconCheckable, alldocumentreader.office.viewer.filereader.R.attr.endIconContentDescription, alldocumentreader.office.viewer.filereader.R.attr.endIconDrawable, alldocumentreader.office.viewer.filereader.R.attr.endIconMode, alldocumentreader.office.viewer.filereader.R.attr.endIconTint, alldocumentreader.office.viewer.filereader.R.attr.endIconTintMode, alldocumentreader.office.viewer.filereader.R.attr.errorContentDescription, alldocumentreader.office.viewer.filereader.R.attr.errorEnabled, alldocumentreader.office.viewer.filereader.R.attr.errorIconDrawable, alldocumentreader.office.viewer.filereader.R.attr.errorIconTint, alldocumentreader.office.viewer.filereader.R.attr.errorIconTintMode, alldocumentreader.office.viewer.filereader.R.attr.errorTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.errorTextColor, alldocumentreader.office.viewer.filereader.R.attr.helperText, alldocumentreader.office.viewer.filereader.R.attr.helperTextEnabled, alldocumentreader.office.viewer.filereader.R.attr.helperTextTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.helperTextTextColor, alldocumentreader.office.viewer.filereader.R.attr.hintAnimationEnabled, alldocumentreader.office.viewer.filereader.R.attr.hintEnabled, alldocumentreader.office.viewer.filereader.R.attr.hintTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.hintTextColor, alldocumentreader.office.viewer.filereader.R.attr.passwordToggleContentDescription, alldocumentreader.office.viewer.filereader.R.attr.passwordToggleDrawable, alldocumentreader.office.viewer.filereader.R.attr.passwordToggleEnabled, alldocumentreader.office.viewer.filereader.R.attr.passwordToggleTint, alldocumentreader.office.viewer.filereader.R.attr.passwordToggleTintMode, alldocumentreader.office.viewer.filereader.R.attr.placeholderText, alldocumentreader.office.viewer.filereader.R.attr.placeholderTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.placeholderTextColor, alldocumentreader.office.viewer.filereader.R.attr.prefixText, alldocumentreader.office.viewer.filereader.R.attr.prefixTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.prefixTextColor, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearance, alldocumentreader.office.viewer.filereader.R.attr.shapeAppearanceOverlay, alldocumentreader.office.viewer.filereader.R.attr.startIconCheckable, alldocumentreader.office.viewer.filereader.R.attr.startIconContentDescription, alldocumentreader.office.viewer.filereader.R.attr.startIconDrawable, alldocumentreader.office.viewer.filereader.R.attr.startIconTint, alldocumentreader.office.viewer.filereader.R.attr.startIconTintMode, alldocumentreader.office.viewer.filereader.R.attr.suffixText, alldocumentreader.office.viewer.filereader.R.attr.suffixTextAppearance, alldocumentreader.office.viewer.filereader.R.attr.suffixTextColor};
    public static final int[] Z = {R.attr.textAppearance, alldocumentreader.office.viewer.filereader.R.attr.enforceMaterialTheme, alldocumentreader.office.viewer.filereader.R.attr.enforceTextAppearance};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int[] f43a0 = {R.attr.textAppearance, R.attr.padding, R.attr.layout_margin, R.attr.minWidth, R.attr.minHeight, R.attr.text, alldocumentreader.office.viewer.filereader.R.attr.backgroundTint};

    static {
        String[] strArr = new String[256];
        q0 = strArr;
        strArr[0] = "1252";
        strArr[1] = null;
        strArr[2] = "1252";
        strArr[77] = "10000";
        strArr[78] = "10001";
        strArr[79] = "10003";
        strArr[80] = "10008";
        strArr[81] = "10002";
        strArr[82] = null;
        strArr[83] = "10005";
        strArr[84] = "10004";
        strArr[85] = "10006";
        strArr[86] = "10081";
        strArr[87] = "10021";
        strArr[88] = "10029";
        strArr[89] = "10007";
        strArr[128] = "932";
        strArr[129] = "949";
        strArr[130] = "1361";
        strArr[134] = "936";
        strArr[136] = "950";
        strArr[161] = "1253";
        strArr[162] = "1254";
        strArr[163] = "1258";
        strArr[177] = "1255";
        strArr[178] = "1256";
        strArr[179] = null;
        strArr[180] = null;
        strArr[181] = null;
        strArr[186] = "1257";
        strArr[204] = "1251";
        strArr[222] = "874";
        strArr[238] = "1250";
        strArr[254] = "437";
        strArr[255] = "850";
        f75s0 = new byte[]{0, 0, 0, 1};
        f76t0 = new String[]{"", "A", "B", "C"};
        u0 = new int[]{alldocumentreader.office.viewer.filereader.R.attr.buttonSize, alldocumentreader.office.viewer.filereader.R.attr.colorScheme, alldocumentreader.office.viewer.filereader.R.attr.scopeUris};
        f79v0 = new xg.b("NO_DECISION");
        f81w0 = new a();
        f82x0 = new int[]{R.attr.orientation};
        f84y0 = new int[]{alldocumentreader.office.viewer.filereader.R.attr.alignContent, alldocumentreader.office.viewer.filereader.R.attr.alignItems, alldocumentreader.office.viewer.filereader.R.attr.dividerDrawable, alldocumentreader.office.viewer.filereader.R.attr.dividerDrawableHorizontal, alldocumentreader.office.viewer.filereader.R.attr.dividerDrawableVertical, alldocumentreader.office.viewer.filereader.R.attr.flexDirection, alldocumentreader.office.viewer.filereader.R.attr.flexWrap, alldocumentreader.office.viewer.filereader.R.attr.justifyContent, alldocumentreader.office.viewer.filereader.R.attr.maxLine, alldocumentreader.office.viewer.filereader.R.attr.showDivider, alldocumentreader.office.viewer.filereader.R.attr.showDividerHorizontal, alldocumentreader.office.viewer.filereader.R.attr.showDividerVertical};
        f86z0 = new int[]{alldocumentreader.office.viewer.filereader.R.attr.layout_alignSelf, alldocumentreader.office.viewer.filereader.R.attr.layout_flexBasisPercent, alldocumentreader.office.viewer.filereader.R.attr.layout_flexGrow, alldocumentreader.office.viewer.filereader.R.attr.layout_flexShrink, alldocumentreader.office.viewer.filereader.R.attr.layout_maxHeight, alldocumentreader.office.viewer.filereader.R.attr.layout_maxWidth, alldocumentreader.office.viewer.filereader.R.attr.layout_minHeight, alldocumentreader.office.viewer.filereader.R.attr.layout_minWidth, alldocumentreader.office.viewer.filereader.R.attr.layout_order, alldocumentreader.office.viewer.filereader.R.attr.layout_wrapBefore};
        A0 = new a();
        B0 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        C0 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        D0 = new int[]{alldocumentreader.office.viewer.filereader.R.attr.sliderHorizontalSpacing, alldocumentreader.office.viewer.filereader.R.attr.sliderVerticalSpacing};
        E0 = new a();
        F0 = new a();
        G0 = new a();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    public static v1.b A(Element element) {
        boolean z10;
        Element element2;
        String strAttributeValue;
        v1.b bVar = new v1.b();
        Element element3 = element.element("srcRect");
        boolean z11 = true;
        if (element3 == null) {
            z10 = false;
        } else {
            String strAttributeValue2 = element3.attributeValue("l");
            float f10 = strAttributeValue2 != null ? Integer.parseInt(strAttributeValue2) / 100000.0f : 0.0f;
            String strAttributeValue3 = element3.attributeValue("t");
            float f11 = strAttributeValue3 != null ? Integer.parseInt(strAttributeValue3) / 100000.0f : 0.0f;
            String strAttributeValue4 = element3.attributeValue(ADRequestList.ORDER_R);
            float f12 = strAttributeValue4 != null ? Integer.parseInt(strAttributeValue4) / 100000.0f : 0.0f;
            String strAttributeValue5 = element3.attributeValue("b");
            float f13 = strAttributeValue5 != null ? Integer.parseInt(strAttributeValue5) / 100000.0f : 0.0f;
            if (f10 == 0.0f && f11 == 0.0f && f12 == 0.0f && f13 == 0.0f) {
                z10 = false;
            } else {
                bVar.f16806a = new v1.a(f10, f11, f12, f13);
                z10 = true;
            }
        }
        Element element4 = element.element("blip");
        if (element4.element("grayscl") != null) {
            bVar.f16807b = Boolean.TRUE;
            z10 = true;
        }
        Element element5 = element4.element("biLevel");
        if (element5 != null && (strAttributeValue = element5.attributeValue("thresh")) != null) {
            bVar.f16808c = Float.valueOf((Integer.parseInt(strAttributeValue) / 100000.0f) * 255.0f);
            z10 = true;
        }
        Element element6 = element4.element("lum");
        if (element6 != null) {
            String strAttributeValue6 = element6.attributeValue("bright");
            if (strAttributeValue6 != null) {
                bVar.d = Float.valueOf((Integer.parseInt(strAttributeValue6) / 100000.0f) * 255.0f);
                z10 = true;
            }
            String strAttributeValue7 = element6.attributeValue("contrast");
            if (strAttributeValue7 != null) {
                float f14 = Integer.parseInt(strAttributeValue7) / 100000.0f;
                if (f14 > 0.0f) {
                    f14 *= 9.0f;
                }
                bVar.a(f14 + 1.0f);
                z10 = true;
            }
        }
        Element element7 = element4.element("clrChange");
        if (element7 == null || (element2 = element7.element("clrFrom")) == null) {
            z11 = z10;
        } else {
            bVar.f16810f = Integer.valueOf(ReaderKit.instance().getColor(null, element2));
        }
        if (z11) {
            return bVar;
        }
        return null;
    }

    public static v1.b B(Element element) {
        boolean z10;
        v1.b bVar = new v1.b();
        String strAttributeValue = element.attributeValue("cropleft");
        float f10 = strAttributeValue != null ? Float.parseFloat(strAttributeValue) / 65535.0f : 0.0f;
        String strAttributeValue2 = element.attributeValue("croptop");
        float f11 = strAttributeValue2 != null ? Float.parseFloat(strAttributeValue2) / 65535.0f : 0.0f;
        String strAttributeValue3 = element.attributeValue("cropright");
        float f12 = strAttributeValue3 != null ? Float.parseFloat(strAttributeValue3) / 65535.0f : 0.0f;
        String strAttributeValue4 = element.attributeValue("cropbottom");
        float f13 = strAttributeValue4 != null ? Float.parseFloat(strAttributeValue4) / 65535.0f : 0.0f;
        boolean z11 = true;
        if (f10 == 0.0f && f11 == 0.0f && f12 == 0.0f && f13 == 0.0f) {
            z10 = false;
        } else {
            bVar.f16806a = new v1.a(f10, f11, f12, f13);
            z10 = true;
        }
        String strAttributeValue5 = element.attributeValue("blacklevel");
        if (strAttributeValue5 != null) {
            bVar.d = Float.valueOf((strAttributeValue5.contains("f") ? Float.parseFloat(strAttributeValue5) / 65535.0f : Float.parseFloat(strAttributeValue5)) * 2.0f * 255.0f);
            z10 = true;
        }
        String strAttributeValue6 = element.attributeValue("gain");
        if (strAttributeValue6 != null) {
            bVar.a(strAttributeValue6.contains("f") ? Float.parseFloat(strAttributeValue6) / 65535.0f : Float.parseFloat(strAttributeValue6));
            z10 = true;
        }
        String strAttributeValue7 = element.attributeValue("grayscale");
        if (strAttributeValue7 != null && (strAttributeValue7.equalsIgnoreCase("t") || strAttributeValue7.equalsIgnoreCase("true"))) {
            String strAttributeValue8 = element.attributeValue("bilevel");
            if (strAttributeValue8 == null || !(strAttributeValue8.equalsIgnoreCase("t") || strAttributeValue8.equalsIgnoreCase("true"))) {
                bVar.f16807b = Boolean.TRUE;
            } else {
                bVar.f16808c = Float.valueOf(128.0f);
            }
            z10 = true;
        }
        String strAttributeValue9 = element.attributeValue("chromakey");
        if (strAttributeValue9 != null) {
            bVar.f16810f = Integer.valueOf(Color.parseColor(strAttributeValue9));
        } else {
            z11 = z10;
        }
        if (z11) {
            return bVar;
        }
        return null;
    }

    public static int C(Element element) {
        if (element != null) {
            String strAttributeValue = element.attributeValue("l");
            String strAttributeValue2 = element.attributeValue("t");
            String strAttributeValue3 = element.attributeValue(ADRequestList.ORDER_R);
            String strAttributeValue4 = element.attributeValue("b");
            if ("100000".equalsIgnoreCase(strAttributeValue3) && "100000".equalsIgnoreCase(strAttributeValue4)) {
                return 0;
            }
            if ("100000".equalsIgnoreCase(strAttributeValue) && "100000".equalsIgnoreCase(strAttributeValue4)) {
                return 1;
            }
            if ("100000".equalsIgnoreCase(strAttributeValue3) && "100000".equalsIgnoreCase(strAttributeValue2)) {
                return 2;
            }
            if ("100000".equalsIgnoreCase(strAttributeValue) && "100000".equalsIgnoreCase(strAttributeValue2)) {
                return 3;
            }
            if ("50000".equalsIgnoreCase(strAttributeValue) && "50000".equalsIgnoreCase(strAttributeValue2) && "50000".equalsIgnoreCase(strAttributeValue3) && "50000".equalsIgnoreCase(strAttributeValue4)) {
                return 4;
            }
        }
        return 0;
    }

    public static c D(String str, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f15091a.equals(str)) {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                String str3 = cVar.f15093c;
                if (zIsEmpty && TextUtils.isEmpty(str3)) {
                    return cVar;
                }
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && (str2.equals(str3) || ADRequestList.ORDER_NULL.equals(str3))) {
                    return cVar;
                }
            }
        }
        return null;
    }

    public static final kotlin.coroutines.c E(kotlin.coroutines.c cVar) {
        kotlin.coroutines.c<Object> cVarIntercepted;
        kotlin.jvm.internal.f.f(cVar, "<this>");
        ContinuationImpl continuationImpl = cVar instanceof ContinuationImpl ? (ContinuationImpl) cVar : null;
        return (continuationImpl == null || (cVarIntercepted = continuationImpl.intercepted()) == null) ? cVar : cVarIntercepted;
    }

    public static GuideLayout F(Activity activity, View view, GuideLayout.a aVar) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "IjXBEm8D"));
        kotlin.jvm.internal.f.f(view, fd.b.t("DGkqaChpKmhEViRldw==", "1tPj3Phz"));
        try {
            alldocumentreader.office.viewer.filereader.data.b.a aVar2 = alldocumentreader.office.viewer.filereader.data.b.x;
            alldocumentreader.office.viewer.filereader.data.b bVarA = aVar2.a(activity);
            Long l10 = bVarA.f384f;
            d.a aVar3 = d.f5680b;
            if (l10 == null) {
                bVarA.f384f = Long.valueOf(aVar3.a(bVarA.f380a).c(0L, alldocumentreader.office.viewer.filereader.data.b.F));
            }
            Long l11 = bVarA.f384f;
            if ((l11 != null && l11.longValue() > 0) && !j.f998e.a(activity).f1009c) {
                return null;
            }
            GuideLayout guideLayout = new GuideLayout(activity, aVar);
            fd.b.t("UWkVaBlpBWhEViNldw==", "so9rubhR");
            guideLayout.d = view;
            guideLayout.f1090h = GuideLayout.Shape.ROUND_RECTANGLE;
            guideLayout.setPadding(activity.getResources().getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.cm_dp_6));
            guideLayout.setRound(activity.getResources().getDimensionPixelSize(alldocumentreader.office.viewer.filereader.R.dimen.cm_dp_10));
            guideLayout.c();
            alldocumentreader.office.viewer.filereader.data.b bVarA2 = aVar2.a(activity);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            bVarA2.f384f = Long.valueOf(jCurrentTimeMillis);
            d.g(aVar3.a(bVarA2.f380a), alldocumentreader.office.viewer.filereader.data.b.F, jCurrentTimeMillis);
            return guideLayout;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:6:0x000c, B:7:0x0017, B:9:0x001d, B:11:0x0029, B:21:0x0054, B:34:0x007f, B:35:0x0082, B:12:0x002e, B:14:0x0036, B:15:0x003b, B:17:0x0043, B:18:0x0048, B:20:0x0050, B:22:0x0059, B:24:0x0061, B:32:0x0079, B:25:0x0064, B:27:0x006c, B:31:0x0077, B:36:0x0085), top: B:41:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0082 A[SYNTHETIC] */
    public static void G(String str, ArrayList arrayList) {
        String str2;
        c cVarD;
        String str3;
        String str4;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (string.equals(ADRequestList.ADMOB_I_H)) {
                    str3 = mg.a.d;
                    str4 = ADRequestList.ORDER_H;
                } else if (string.equals(ADRequestList.ADMOB_I_M)) {
                    str3 = mg.a.d;
                    str4 = ADRequestList.ORDER_M;
                } else if (string.equals(ADRequestList.ADMOB_I_R)) {
                    str3 = mg.a.d;
                    str4 = ADRequestList.ORDER_R;
                } else {
                    if (string.equals(ADRequestList.VK)) {
                        str3 = zg.a.d;
                        str4 = ADRequestList.ORDER_NULL;
                    } else {
                        if (string.startsWith("vk-i-")) {
                            str2 = zg.a.d;
                        } else if (string.startsWith("am1-i-") || string.startsWith("admob-i-")) {
                            str2 = mg.a.d;
                        } else {
                            cVarD = null;
                        }
                        cVarD = D(str2, string, arrayList);
                    }
                    if (cVarD != null) {
                        arrayList2.add(cVarD);
                    }
                }
                cVarD = D(str3, str4, arrayList);
                if (cVarD != null) {
                    arrayList2.add(cVarD);
                }
            }
            arrayList.clear();
            arrayList.addAll(arrayList2);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void H(int i10, byte[] bArr) {
        bArr[0] = (byte) i10;
        bArr[1] = (byte) (i10 >> 8);
        bArr[2] = (byte) (i10 >> 16);
        bArr[3] = (byte) (i10 >> 24);
        for (int i11 = 4; i11 <= 15; i11++) {
            bArr[i11] = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:141:0x023f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0243  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x011e  */
    public static void I(m3.f fVar, p pVar, j2.f fVar2) {
        j2.e eVar;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        j2.e eVar2;
        int i15;
        j2.e eVar3;
        int i16;
        int i17;
        int i18;
        int i19;
        j2.e eVar4;
        int i20;
        int i21;
        j2.e eVar5;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        j2.e eVar6;
        int i29;
        j2.e eVar7;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        j2.e eVar8;
        int iRound;
        int i38;
        float f10;
        int i39;
        int iRound2;
        int iRound3;
        int i40;
        float f11;
        int i41;
        int iRound4;
        byte b10 = pVar.f17442q;
        byte b11 = pVar.f17443r;
        int i42 = 0;
        if (b10 == 1) {
            float f12 = pVar.f17444s / 1000.0f;
            if (b11 == 2) {
                i41 = fVar2.f12687a;
            } else {
                if (b11 == 1) {
                    i40 = fVar2.f12690e;
                    f11 = (fVar2.f12687a - i40) - fVar2.f12691f;
                } else if (b11 == 4) {
                    i41 = fVar2.f12690e;
                } else if (b11 == 5) {
                    int i43 = fVar2.f12687a;
                    int i44 = fVar2.f12691f;
                    i40 = i43 - i44;
                    f11 = i44;
                } else if (b11 == 9) {
                    j2.e eVar9 = fVar.f12669l;
                    if (eVar9 != null && eVar9.h() != null && fVar.f12669l.h().h() != null) {
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            int i45 = fVar2.f12687a;
                            int i46 = fVar2.f12691f;
                            iRound3 = Math.round(i46 * f12) + (i45 - i46);
                        } else {
                            iRound3 = Math.round(fVar2.f12690e * f12);
                        }
                        fVar.f12660b = iRound3;
                    }
                } else if (b11 == 8) {
                    if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                        iRound3 = Math.round(fVar2.f12690e * f12);
                    } else {
                        int i47 = fVar2.f12687a;
                        int i48 = fVar2.f12691f;
                        iRound3 = Math.round(i48 * f12) + (i47 - i48);
                    }
                    fVar.f12660b = iRound3;
                }
                iRound4 = Math.round(f11 * f12) + i40;
                fVar.f12660b = iRound4;
            }
            iRound4 = Math.round(i41 * f12);
            fVar.f12660b = iRound4;
        } else {
            byte b12 = pVar.t;
            if (b12 == 0) {
                Rectangle bounds = pVar.getBounds();
                byte b13 = pVar.f17443r;
                if (b13 == 1 || b13 == 10 || b13 == 0 || b13 == 3) {
                    i20 = fVar2.f12690e;
                } else if (b13 == 2 || b13 == 4) {
                    i21 = bounds.x;
                    fVar.f12660b = i21;
                } else if (b13 == 5) {
                    i20 = fVar2.f12687a - fVar2.f12691f;
                } else if (b13 == 9) {
                    j2.e eVar10 = fVar.f12669l;
                    if (eVar10 != null && eVar10.h() != null && fVar.f12669l.h().h() != null) {
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            i22 = bounds.x + (fVar2.f12687a - fVar2.f12691f);
                        } else {
                            i22 = bounds.x;
                        }
                        fVar.f12660b = i22;
                    }
                } else if (b13 == 8 && (eVar5 = fVar.f12669l) != null && eVar5.h() != null && fVar.f12669l.h().h() != null) {
                    if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                        i22 = bounds.x;
                    } else {
                        i22 = bounds.x + (fVar2.f12687a - fVar2.f12691f);
                    }
                    fVar.f12660b = i22;
                }
                i21 = bounds.x + i20;
                fVar.f12660b = i21;
            } else if (b12 == 1) {
                pVar.getBounds();
                byte b14 = pVar.f17443r;
                if (b14 == 1 || b14 == 10 || b14 == 0 || b14 == 3) {
                    i19 = fVar2.f12690e;
                } else if (b14 == 2 || b14 == 4) {
                    fVar.f12660b = 0;
                } else if (b14 == 5) {
                    i19 = fVar2.f12687a - fVar2.f12691f;
                } else if (b14 == 9) {
                    j2.e eVar11 = fVar.f12669l;
                    if (eVar11 != null && eVar11.h() != null && fVar.f12669l.h().h() != null) {
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            fVar.f12660b = fVar2.f12687a - fVar2.f12691f;
                        } else {
                            fVar.f12660b = 0;
                        }
                    }
                } else if (b14 == 8 && (eVar4 = fVar.f12669l) != null && eVar4.h() != null && fVar.f12669l.h().h() != null) {
                    if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                        fVar.f12660b = 0;
                    } else {
                        fVar.f12660b = fVar2.f12687a - fVar2.f12691f;
                    }
                }
                fVar.f12660b = i19;
            } else if (b12 == 2) {
                int i49 = pVar.getBounds().width / 2;
                byte b15 = pVar.f17443r;
                if (b15 == 2) {
                    i18 = fVar2.f12687a;
                } else if (b15 == 1 || b15 == 0) {
                    int i50 = fVar2.f12690e;
                    fVar.f12660b = ((((fVar2.f12687a - i50) - fVar2.f12691f) / 2) + i50) - i49;
                } else {
                    if (b15 == 3) {
                        i17 = fVar2.f12690e;
                    } else if (b15 == 4) {
                        i18 = fVar2.f12690e;
                    } else if (b15 == 5) {
                        i17 = fVar2.f12687a - (fVar2.f12691f / 2);
                    } else if (b15 == 9) {
                        j2.e eVar12 = fVar.f12669l;
                        if (eVar12 != null && eVar12.h() != null && fVar.f12669l.h().h() != null) {
                            if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                                i16 = fVar2.f12687a - (fVar2.f12691f / 2);
                            } else {
                                i16 = fVar2.f12690e / 2;
                            }
                            fVar.f12660b = i16 - i49;
                        }
                    } else if (b15 == 8 && (eVar3 = fVar.f12669l) != null && eVar3.h() != null && fVar.f12669l.h().h() != null) {
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            i16 = fVar2.f12690e / 2;
                        } else {
                            i16 = fVar2.f12687a - (fVar2.f12691f / 2);
                        }
                        fVar.f12660b = i16 - i49;
                    }
                    fVar.f12660b = i17 - i49;
                }
                i17 = i18 / 2;
                fVar.f12660b = i17 - i49;
            } else if (b12 == 3) {
                Rectangle bounds2 = pVar.getBounds();
                byte b16 = pVar.f17443r;
                if (b16 == 2 || b16 == 5) {
                    i14 = fVar2.f12687a;
                } else if (b16 == 1 || b16 == 0) {
                    i14 = fVar2.f12687a - fVar2.f12691f;
                } else if (b16 == 3 || b16 == 4) {
                    i14 = fVar2.f12690e;
                } else if (b16 == 9) {
                    j2.e eVar13 = fVar.f12669l;
                    if (eVar13 != null && eVar13.h() != null && fVar.f12669l.h().h() != null) {
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            i15 = fVar2.f12687a;
                        } else {
                            i15 = fVar2.f12690e;
                        }
                        fVar.f12660b = i15 - bounds2.width;
                    }
                } else if (b16 == 8 && (eVar2 = fVar.f12669l) != null && eVar2.h() != null && fVar.f12669l.h().h() != null) {
                    if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                        i15 = fVar2.f12690e;
                    } else {
                        i15 = fVar2.f12687a;
                    }
                    fVar.f12660b = i15 - bounds2.width;
                }
                fVar.f12660b = i14 - bounds2.width;
            } else if (b12 == 6) {
                j2.e eVar14 = fVar.f12669l;
                if (eVar14 != null && eVar14.h() != null && fVar.f12669l.h().h() != null) {
                    k kVar = (k) fVar.f12669l.h().h();
                    Rectangle bounds3 = pVar.getBounds();
                    byte b17 = pVar.f17443r;
                    if (kVar.f14326q % 2 == 1) {
                        if (b17 == 2) {
                            i13 = 0;
                        } else if (b17 == 1) {
                            i13 = fVar2.f12690e;
                        }
                        fVar.f12660b = i13;
                    } else {
                        if (b17 == 2) {
                            i12 = fVar2.f12687a;
                        } else if (b17 == 1) {
                            i12 = fVar2.f12687a - fVar2.f12691f;
                        }
                        i13 = i12 - bounds3.width;
                        fVar.f12660b = i13;
                    }
                }
            } else if (b12 == 7 && (eVar = fVar.f12669l) != null && eVar.h() != null && fVar.f12669l.h().h() != null) {
                k kVar2 = (k) fVar.f12669l.h().h();
                Rectangle bounds4 = pVar.getBounds();
                byte b18 = pVar.f17443r;
                if (kVar2.f14326q % 2 == 1) {
                    if (b18 == 2) {
                        i11 = fVar2.f12687a;
                    } else if (b18 == 1) {
                        i11 = fVar2.f12687a - fVar2.f12691f;
                    }
                    i10 = i11 - bounds4.width;
                    fVar.f12660b = i10;
                } else {
                    if (b18 == 2) {
                        i10 = 0;
                    } else if (b18 == 1) {
                        i10 = fVar2.f12690e;
                    }
                    fVar.f12660b = i10;
                }
            }
        }
        byte b19 = pVar.f17445u;
        byte b20 = pVar.f17446v;
        if (b19 == 1) {
            float f13 = pVar.f17447w / 1000.0f;
            if (b20 != 2) {
                if (b20 == 1) {
                    i38 = fVar2.f12689c;
                    f10 = (fVar2.f12688b - i38) - fVar2.d;
                } else if (b20 == 6) {
                    i39 = fVar2.f12689c;
                } else {
                    if (b20 != 7) {
                        if ((b20 != 9 && b20 != 8) || (eVar8 = fVar.f12669l) == null || eVar8.h() == null || fVar.f12669l.h().h() == null) {
                            return;
                        }
                        if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                            iRound = Math.round(fVar2.f12689c * f13);
                        } else {
                            int i51 = fVar2.f12688b;
                            int i52 = fVar2.d;
                            iRound = Math.round(i52 * f13) + (i51 - i52);
                        }
                        fVar.f12661c = iRound;
                        return;
                    }
                    int i53 = fVar2.f12688b;
                    int i54 = fVar2.d;
                    i38 = i53 - i54;
                    f10 = i54;
                }
                iRound2 = Math.round(f10 * f13) + i38;
                fVar.f12661c = iRound2;
                return;
            }
            i39 = fVar2.f12688b;
            iRound2 = Math.round(i39 * f13);
            fVar.f12661c = iRound2;
            return;
        }
        byte b21 = pVar.x;
        if (b21 == 0) {
            Rectangle bounds5 = pVar.getBounds();
            byte b22 = pVar.f17446v;
            if (b22 != 2 && b22 != 6) {
                if (b22 == 8 || b22 == 9) {
                    j2.e eVar15 = fVar.f12669l;
                    if (eVar15 == null || eVar15.h() == null || fVar.f12669l.h().h() == null) {
                        return;
                    }
                    if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                        i36 = bounds5.f2535y;
                    } else {
                        i35 = fVar2.f12688b - fVar2.d;
                    }
                    fVar.f12661c = i36;
                    return;
                }
                if (b22 == 1) {
                    i37 = fVar2.f12689c;
                } else if (b22 == 10 || b22 == 11) {
                    j2.e eVar16 = fVar.f12669l;
                    if (eVar16 == null || !(eVar16.h() instanceof l)) {
                        return;
                    } else {
                        i35 = ((l) fVar.f12669l.h()).f12661c;
                    }
                } else if (b22 != 7) {
                    return;
                } else {
                    i37 = fVar2.f12688b - fVar2.d;
                }
                i34 = i37 + bounds5.f2535y;
                i36 = i35 + bounds5.f2535y;
                fVar.f12661c = i36;
                return;
            }
            i34 = bounds5.f2535y;
            fVar.f12661c = i34;
            return;
        }
        if (b21 == 4) {
            pVar.getBounds();
            byte b23 = pVar.f17446v;
            if (b23 == 2 || b23 == 6) {
                fVar.f12661c = 0;
                return;
            }
            if (b23 != 8 && b23 != 9) {
                if (b23 == 1) {
                    i33 = fVar2.f12689c;
                } else if (b23 == 10 || b23 == 11) {
                    j2.e eVar17 = fVar.f12669l;
                    if (eVar17 == null || !(eVar17.h() instanceof l)) {
                        return;
                    } else {
                        i32 = ((l) fVar.f12669l.h()).f12661c;
                    }
                } else if (b23 != 7) {
                    return;
                } else {
                    i33 = fVar2.f12688b - fVar2.d;
                }
                fVar.f12661c = i33;
                return;
            }
            j2.e eVar18 = fVar.f12669l;
            if (eVar18 == null || eVar18.h() == null || fVar.f12669l.h().h() == null) {
                return;
            }
            if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                fVar.f12661c = 0;
                return;
            }
            i32 = fVar2.f12688b - fVar2.d;
            fVar.f12661c = i32;
            return;
        }
        if (b21 == 2) {
            Rectangle bounds6 = pVar.getBounds();
            byte b24 = pVar.f17446v;
            int i55 = bounds6.height / 2;
            if (b24 != 2) {
                if (b24 == 1) {
                    int i56 = fVar2.f12689c;
                    fVar.f12661c = ((((fVar2.f12688b - i56) - fVar2.d) / 2) + i56) - i55;
                    return;
                }
                if (b24 != 6) {
                    if (b24 == 8 || b24 == 9) {
                        j2.e eVar19 = fVar.f12669l;
                        if (eVar19 == null || eVar19.h() == null || fVar.f12669l.h().h() == null) {
                            return;
                        } else {
                            i29 = ((k) fVar.f12669l.h().h()).f14326q % 2 == 1 ? fVar2.f12689c / 2 : fVar2.f12688b - (fVar2.d / 2);
                        }
                    } else if (b24 == 7) {
                        i30 = fVar2.f12688b - (fVar2.d / 2);
                    } else if ((b24 != 10 && b24 != 11) || (eVar7 = fVar.f12669l) == null || !(eVar7.h() instanceof l)) {
                        return;
                    } else {
                        i29 = ((l) fVar.f12669l.h()).f12661c;
                    }
                    fVar.f12661c = i29 - i55;
                    return;
                }
                i31 = fVar2.f12689c;
                fVar.f12661c = i30 - i55;
                return;
            }
            i31 = fVar2.f12688b;
            i30 = i31 / 2;
            fVar.f12661c = i30 - i55;
            return;
        }
        if (b21 == 5) {
            Rectangle bounds7 = pVar.getBounds();
            byte b25 = pVar.f17446v;
            if (b25 == 2 || b25 == 7) {
                i28 = fVar2.f12688b;
            } else if (b25 == 1) {
                i28 = fVar2.f12688b - fVar2.d;
            } else {
                if (b25 == 10 || b25 == 11) {
                    j2.e eVar20 = fVar.f12669l;
                    if (eVar20 == null || !(eVar20.h() instanceof l)) {
                        return;
                    }
                    l lVar = (l) fVar.f12669l.h();
                    fVar.f12661c = (lVar.f12661c + lVar.f12662e) - bounds7.height;
                    return;
                }
                if (b25 != 6) {
                    if ((b25 != 8 && b25 != 9) || (eVar6 = fVar.f12669l) == null || eVar6.h() == null || fVar.f12669l.h().h() == null) {
                        return;
                    }
                    fVar.f12661c = (((k) fVar.f12669l.h().h()).f14326q % 2 == 1 ? fVar2.f12689c : fVar2.f12688b) - bounds7.height;
                    return;
                }
                i28 = fVar2.f12689c;
            }
            fVar.f12661c = i28 - bounds7.height;
            return;
        }
        if (b21 == 6) {
            Rectangle bounds8 = pVar.getBounds();
            byte b26 = pVar.f17446v;
            j2.e eVar21 = fVar.f12669l;
            if (eVar21 == null || eVar21.h() == null || fVar.f12669l.h().h() == null) {
                return;
            }
            if (((k) fVar.f12669l.h().h()).f14326q % 2 == 1) {
                if (b26 == 2) {
                    i27 = fVar2.f12694i / 2;
                } else if (b26 == 1) {
                    i27 = fVar2.f12689c;
                } else {
                    if (b26 != 10 && b26 != 11) {
                        if (b26 != 6) {
                            if (b26 == 7) {
                                i25 = fVar2.f12688b;
                                i26 = fVar2.d;
                            } else if (b26 != 8 && b26 != 9) {
                                return;
                            }
                        }
                        fVar.f12661c = 0;
                        return;
                    }
                    i27 = ((l) fVar.f12669l.h()).f12661c;
                }
                fVar.f12661c = i27;
                return;
            }
            if (b26 == 2) {
                i25 = fVar2.f12688b;
                i26 = fVar2.f12695j;
            } else {
                if (b26 == 1) {
                    i25 = fVar2.f12688b - fVar2.d;
                } else if (b26 == 10 || b26 == 11) {
                    l lVar2 = (l) fVar.f12669l.h();
                    fVar.f12661c = (lVar2.f12661c + lVar2.f12662e) - bounds8.height;
                    return;
                } else if (b26 == 6) {
                    i25 = fVar2.f12689c;
                } else if (b26 != 7 && b26 != 8 && b26 != 9) {
                    return;
                } else {
                    i25 = fVar2.f12688b;
                }
                i26 = bounds8.height;
            }
            i27 = i25 - i26;
            fVar.f12661c = i27;
            return;
        }
        if (b21 == 7) {
            Rectangle bounds9 = pVar.getBounds();
            byte b27 = pVar.f17446v;
            j2.e eVar22 = fVar.f12669l;
            if (eVar22 == null || eVar22.h() == null || fVar.f12669l.h().h() == null) {
                return;
            }
            if (((k) fVar.f12669l.h().h()).f14326q % 2 != 1) {
                if (b27 == 2) {
                    i42 = fVar2.f12694i / 2;
                } else if (b27 == 1) {
                    i42 = fVar2.f12689c;
                } else if (b27 == 10 || b27 == 11) {
                    i42 = ((l) fVar.f12669l.h()).f12661c;
                } else if (b27 != 6) {
                    if (b27 != 7 && b27 != 8 && b27 != 9) {
                        return;
                    }
                    i23 = fVar2.f12688b;
                    i24 = fVar2.d;
                }
                fVar.f12661c = i42;
            }
            if (b27 == 2) {
                i23 = fVar2.f12688b;
                i24 = fVar2.f12695j;
            } else {
                if (b27 == 1) {
                    i23 = fVar2.f12688b - fVar2.d;
                } else if (b27 == 10 || b27 == 11) {
                    l lVar3 = (l) fVar.f12669l.h();
                    fVar.f12661c = (lVar3.f12661c + lVar3.f12662e) - bounds9.height;
                    return;
                } else if (b27 == 6) {
                    i23 = fVar2.f12689c;
                } else if (b27 == 7) {
                    i23 = fVar2.f12688b;
                } else {
                    if (b27 != 8 && b27 != 9) {
                        return;
                    }
                    i23 = fVar2.f12689c;
                }
                i24 = bounds9.height;
            }
            i42 = i23 - i24;
            fVar.f12661c = i42;
        }
    }

    public static void J(Bundle bundle, String str, com.google.android.exoplayer2.g gVar) {
        String str2;
        if (z.f13456a >= 18) {
            bundle.putBinder(str, gVar);
            return;
        }
        Method method = f42a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f42a = method2;
                method2.setAccessible(true);
                method = f42a;
            } catch (NoSuchMethodException e4) {
                e = e4;
                str2 = "Failed to retrieve putIBinder method";
                ka.a.h(str2, e);
            }
        }
        try {
            method.invoke(bundle, str, gVar);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            e = e10;
            str2 = "Failed to invoke putIBinder via reflection";
            ka.a.h(str2, e);
        }
    }

    public static p1.c K(Map map, Element element) {
        List listElements = element.element("gsLst").elements("gs");
        if (listElements == null || listElements.size() == 0) {
            return null;
        }
        int size = listElements.size();
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            Element element2 = (Element) listElements.get(i10);
            fArr[i10] = Integer.parseInt(element2.attributeValue("pos")) / 100000.0f;
            iArr[i10] = a.m.R(map, element2);
        }
        Element element3 = element.element("lin");
        if (element3 != null) {
            return new p1.d(Integer.parseInt(element3.attributeValue("ang")) / 60000, iArr, fArr);
        }
        Element element4 = element.element("path");
        if (element4 == null) {
            return new p1.d(270.0f, iArr, fArr);
        }
        byte bY = y(element);
        int iC = C(element4.element("fillToRect"));
        if (bY == 4 || bY == 5 || bY == 6) {
            return new p1.f(iC, iArr, fArr);
        }
        return null;
    }

    public static p1.g L(u1.a aVar, Element element) {
        int i10;
        String strAttributeValue = element.attributeValue("flip");
        if ("x".equalsIgnoreCase(strAttributeValue)) {
            i10 = 1;
        } else if ("y".equalsIgnoreCase(strAttributeValue)) {
            i10 = 2;
        } else {
            i10 = "xy".equalsIgnoreCase(strAttributeValue) ? 3 : 0;
        }
        float f10 = Integer.parseInt(element.attributeValue("sx")) / 100000.0f;
        float f11 = Integer.parseInt(element.attributeValue("sy")) / 100000.0f;
        float f12 = Integer.parseInt(element.attributeValue("tx"));
        boolean z10 = x1.a.f18666a;
        return new p1.g(aVar, i10, f10, f11, Math.round((f12 * 96.0f) / 914400.0f), Math.round((Integer.parseInt(element.attributeValue("ty")) * 96.0f) / 914400.0f));
    }

    public static final Object M(Object obj) {
        if (obj instanceof n) {
            obj = rb.a.s(((n) obj).f13613a);
        }
        return Result.m11constructorimpl(obj);
    }

    public static boolean N(Context context, String fileName, File file) {
        File parentFile;
        kotlin.jvm.internal.f.f(context, "context");
        kotlin.jvm.internal.f.f(fileName, "fileName");
        if (!file.exists() || (parentFile = file.getParentFile()) == null) {
            return false;
        }
        boolean zRenameTo = file.renameTo(new File(parentFile, fileName));
        if (zRenameTo) {
            return zRenameTo;
        }
        s4.a aVarW = w(context, file);
        if (aVarW == null) {
            return false;
        }
        try {
            return aVarW.h(fileName);
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static final void O(kotlinx.coroutines.z zVar, kotlin.coroutines.c cVar, boolean z10) {
        Object objG = zVar.g();
        Throwable thD = zVar.d(objG);
        Object objM11constructorimpl = Result.m11constructorimpl(thD != null ? rb.a.s(thD) : zVar.e(objG));
        if (!z10) {
            cVar.resumeWith(objM11constructorimpl);
            return;
        }
        kotlinx.coroutines.internal.c cVar2 = (kotlinx.coroutines.internal.c) cVar;
        kotlin.coroutines.c<T> cVar3 = cVar2.f13580e;
        CoroutineContext context = cVar3.getContext();
        Object objB = ThreadContextKt.b(context, cVar2.f13582g);
        e1<?> e1VarC = objB != ThreadContextKt.f13574a ? CoroutineContextKt.c(cVar3, context, objB) : null;
        try {
            cVar2.f13580e.resumeWith(objM11constructorimpl);
            eh.d dVar = eh.d.f10775a;
        } finally {
            if (e1VarC == null || e1VarC.W()) {
                ThreadContextKt.a(context, objB);
            }
        }
    }

    public static byte[] P(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Hex string has odd number of characters");
        }
        byte[] bArr = new byte[length / 2];
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 2;
            bArr[i10 / 2] = (byte) Integer.parseInt(str.substring(i10, i11), 16);
            i10 = i11;
        }
        return bArr;
    }

    public static String Q(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c4 = charArray[i10];
                    if (c4 >= 'A' && c4 <= 'Z') {
                        charArray[i10] = (char) (c4 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static String R(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c4 = charArray[i10];
                    if (c4 >= 'a' && c4 <= 'z') {
                        charArray[i10] = (char) (c4 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static Object S(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), obj2.getClass().getCanonicalName()));
    }

    public static /* synthetic */ boolean T(String str, Object obj) {
        return str == obj || (str != null && str.equals(obj));
    }

    public static void U(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static String f(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static String g(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        Object[] objArr = new Object[5];
        objArr[0] = f76t0[i10];
        objArr[1] = Integer.valueOf(i11);
        objArr[2] = Integer.valueOf(i12);
        objArr[3] = Character.valueOf(z10 ? 'H' : 'L');
        objArr[4] = Integer.valueOf(i13);
        StringBuilder sb2 = new StringBuilder(z.l("hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    public static String k(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = b10 & 255;
            int i12 = i10 + 1;
            char[] cArr2 = C0;
            cArr[i10] = cArr2[i11 >>> 4];
            i10 = i12 + 1;
            cArr[i12] = cArr2[i11 & 15];
        }
        return new String(cArr);
    }

    public static String l(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (int i10 = 0; i10 < length; i10++) {
            char[] cArr = B0;
            sb2.append(cArr[(bArr[i10] & 240) >>> 4]);
            sb2.append(cArr[bArr[i10] & 15]);
        }
        return sb2.toString();
    }

    public static void m(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static int n(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static final void o(Closeable closeable, Throwable th2) throws IOException {
        if (th2 == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th3) {
            rb.a.g(th2, th3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kotlin.coroutines.c p(final lh.l lVar, final kotlin.coroutines.c completion) {
        kotlin.jvm.internal.f.f(lVar, "<this>");
        kotlin.jvm.internal.f.f(completion, "completion");
        if (lVar instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) lVar).create(completion);
        }
        final CoroutineContext context = completion.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(completion, lVar) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
            final /* synthetic */ lh.l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion);
                this.$this_createCoroutineUnintercepted$inlined = lVar;
                kotlin.jvm.internal.f.d(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) {
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    a.n0(obj);
                    return obj;
                }
                this.label = 1;
                a.n0(obj);
                kotlin.jvm.internal.f.d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-0>, kotlin.Any?>");
                lh.l lVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.j.a(1, lVar2);
                return lVar2.invoke(this);
            }
        } : new ContinuationImpl(completion, context, lVar) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2
            final /* synthetic */ lh.l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion, context);
                this.$this_createCoroutineUnintercepted$inlined = lVar;
                kotlin.jvm.internal.f.d(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) {
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    a.n0(obj);
                    return obj;
                }
                this.label = 1;
                a.n0(obj);
                kotlin.jvm.internal.f.d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-0>, kotlin.Any?>");
                lh.l lVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.j.a(1, lVar2);
                return lVar2.invoke(this);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kotlin.coroutines.c r(final lh.p pVar, final Object obj, final kotlin.coroutines.c completion) {
        kotlin.jvm.internal.f.f(pVar, "<this>");
        kotlin.jvm.internal.f.f(completion, "completion");
        if (pVar instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) pVar).create(obj, completion);
        }
        final CoroutineContext context = completion.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(completion, pVar, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ lh.p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion);
                this.$this_createCoroutineUnintercepted$inlined = pVar;
                this.$receiver$inlined = obj;
                kotlin.jvm.internal.f.d(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj2) {
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    a.n0(obj2);
                    return obj2;
                }
                this.label = 1;
                a.n0(obj2);
                kotlin.jvm.internal.f.d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1>, kotlin.Any?>");
                lh.p pVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.j.a(2, pVar2);
                return pVar2.invoke(this.$receiver$inlined, this);
            }
        } : new ContinuationImpl(completion, context, pVar, obj) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ lh.p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(completion, context);
                this.$this_createCoroutineUnintercepted$inlined = pVar;
                this.$receiver$inlined = obj;
                kotlin.jvm.internal.f.d(completion, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj2) {
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                    }
                    this.label = 2;
                    a.n0(obj2);
                    return obj2;
                }
                this.label = 1;
                a.n0(obj2);
                kotlin.jvm.internal.f.d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1>, kotlin.Any?>");
                lh.p pVar2 = this.$this_createCoroutineUnintercepted$inlined;
                kotlin.jvm.internal.j.a(2, pVar2);
                return pVar2.invoke(this.$receiver$inlined, this);
            }
        };
    }

    public static String s(String str, Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        String fileName = stackTrace[1].getFileName();
        return stackTrace[1].getMethodName() + '(' + fileName + ':' + stackTrace[1].getLineNumber() + ')' + str;
    }

    public static void t(Context context, File file) {
        s4.a aVarW;
        kotlin.jvm.internal.f.f(context, "context");
        if (!file.exists() || file.delete() || (aVarW = w(context, file)) == null) {
            return;
        }
        try {
            aVarW.d();
        } catch (SecurityException unused) {
        }
    }

    public static byte[] u(byte[] bArr, char[] cArr, AesKeyStrength aesKeyStrength) throws ZipException {
        int keyLength = aesKeyStrength.getKeyLength();
        int macLength = aesKeyStrength.getMacLength();
        int i10 = keyLength + macLength + 2;
        cArr.getClass();
        byte[] bArrO = rb.a.o(cArr);
        s2.b bVar = new s2.b("HmacSHA1");
        try {
            ((Mac) bVar.f15975c).init(new SecretKeySpec(bArrO, (String) bVar.d));
            int i11 = i10 == 0 ? bVar.f15974b : i10;
            int i12 = bVar.f15974b;
            int i13 = 0;
            int i14 = (i11 / i12) + (i11 % i12 > 0 ? 1 : 0);
            int i15 = i11 - ((i14 - 1) * i12);
            byte[] bArr2 = new byte[i14 * i12];
            int i16 = 1;
            int i17 = 0;
            while (i16 <= i14) {
                int i18 = bVar.f15974b;
                byte[] bArr3 = new byte[i18];
                byte[] bArrDoFinal = new byte[bArr.length + 4];
                int i19 = i14;
                System.arraycopy(bArr, i13, bArrDoFinal, i13, bArr.length);
                int length = bArr.length;
                bArrDoFinal[length] = (byte) (i16 / 16777216);
                bArrDoFinal[length + 1] = (byte) (i16 / 65536);
                bArrDoFinal[length + 2] = (byte) (i16 / 256);
                bArrDoFinal[length + 3] = (byte) i16;
                for (int i20 = 0; i20 < 1000; i20++) {
                    bArrDoFinal = ((Mac) bVar.f15975c).doFinal(bArrDoFinal);
                    for (int i21 = 0; i21 < i18; i21++) {
                        bArr3[i21] = (byte) (bArr3[i21] ^ bArrDoFinal[i21]);
                    }
                }
                System.arraycopy(bArr3, 0, bArr2, i17, i18);
                i17 += i12;
                i16++;
                i14 = i19;
                i13 = 0;
            }
            if (i15 < i12) {
                byte[] bArr4 = new byte[i11];
                System.arraycopy(bArr2, 0, bArr4, 0, i11);
                bArr2 = bArr4;
            }
            if (bArr2.length == i10) {
                return bArr2;
            }
            throw new ZipException(String.format("Derived Key invalid for Key Length [%d] MAC Length [%d]", Integer.valueOf(keyLength), Integer.valueOf(macLength)));
        } catch (InvalidKeyException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static void v(String msg) {
        String strS;
        kotlin.jvm.internal.f.f(msg, "msg");
        if (r0) {
            if (msg.length() > 1000) {
                for (int i10 = 1; i10 < 101; i10++) {
                    int i11 = i10 * 1000;
                    if (i11 > msg.length()) {
                        Throwable th2 = new Throwable();
                        String strSubstring = msg.substring((i10 - 1) * 1000, msg.length());
                        kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        strS = s(strSubstring, th2);
                    } else {
                        Throwable th3 = new Throwable();
                        String strSubstring2 = msg.substring((i10 - 1) * 1000, i11);
                        kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        Log.e("AiScanner", s(strSubstring2, th3));
                    }
                }
                return;
            }
            strS = s(msg, new Throwable());
            Log.e("AiScanner", strS);
        }
    }

    public static s4.a w(Context context, File file) {
        String strSubstring;
        s4.a aVar;
        String strD = d.f5680b.a(context).d("tree_uri_all_reader", "");
        Uri uri = strD.length() > 0 ? Uri.parse(strD) : null;
        if (uri == null) {
            return null;
        }
        s4.a cVar = new s4.c(context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        String strT = a.m.T(context);
        if (strT == null) {
            return null;
        }
        String path = file.getPath();
        kotlin.jvm.internal.f.e(path, "file.path");
        if (kotlin.text.j.g0(path, strT, 0, false, 6) != -1) {
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.f.e(absolutePath, "file.absolutePath");
            strSubstring = absolutePath.substring(strT.length());
            kotlin.jvm.internal.f.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        } else {
            strSubstring = null;
        }
        if (strSubstring == null) {
            Log.d("getDocumentFile", "unable to find the document file, filePath:" + ((Object) file.getPath()) + " root: " + strT);
            return null;
        }
        String separator = File.separator;
        kotlin.jvm.internal.f.e(separator, "separator");
        if (i.b0(strSubstring, separator)) {
            strSubstring = strSubstring.substring(1);
            kotlin.jvm.internal.f.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        Object[] array = kotlin.text.j.m0(strSubstring, new String[]{PackagingURIHelper.FORWARD_SLASH_STRING}).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length - 1;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                String str = strArr[i10];
                if (str == null) {
                    cVar = null;
                    break;
                }
                s4.a[] aVarArrG = cVar.g();
                int length2 = aVarArrG.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrG[i12];
                    if (str.equals(aVar.e())) {
                        break;
                    }
                    i12++;
                }
                if (aVar == null) {
                    s4.a[] aVarArrG2 = cVar.g();
                    kotlin.jvm.internal.f.e(aVarArrG2, "document.listFiles()");
                    int length3 = aVarArrG2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length3) {
                            cVar = null;
                            break;
                        }
                        s4.a aVar2 = aVarArrG2[i13];
                        i13++;
                        if (aVar2 != null && i.W(str, aVar2.e(), true)) {
                            cVar = aVar2;
                            break;
                        }
                    }
                } else {
                    cVar = aVar;
                }
                if (cVar == null) {
                    return null;
                }
                if (i11 <= length) {
                    i10 = i11;
                }
            }
        }
        return cVar;
    }

    public static EscherProperty x(EscherOptRecord escherOptRecord, int i10) {
        if (escherOptRecord == null) {
            return null;
        }
        for (EscherProperty escherProperty : escherOptRecord.getEscherProperties()) {
            if (escherProperty.getPropertyNumber() == i10) {
                return escherProperty;
            }
        }
        return null;
    }

    public static byte y(Element element) {
        Element element2;
        if (element.element("lin") == null && (element2 = element.element("path")) != null) {
            String strAttributeValue = element2.attributeValue("path");
            if ("circle".equalsIgnoreCase(strAttributeValue)) {
                return (byte) 4;
            }
            if ("rect".equalsIgnoreCase(strAttributeValue)) {
                return (byte) 5;
            }
            if ("shape".equalsIgnoreCase(strAttributeValue)) {
                return (byte) 6;
            }
        }
        return (byte) 7;
    }

    public static v1.b z(EscherOptRecord escherOptRecord) {
        boolean z10;
        if (escherOptRecord == null) {
            return null;
        }
        v1.b bVar = new v1.b();
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) x(escherOptRecord, 258);
        float propertyValue = escherSimpleProperty == null ? 0.0f : escherSimpleProperty.getPropertyValue() / 65536.0f;
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) x(escherOptRecord, 256);
        float propertyValue2 = escherSimpleProperty2 == null ? 0.0f : escherSimpleProperty2.getPropertyValue() / 65536.0f;
        EscherSimpleProperty escherSimpleProperty3 = (EscherSimpleProperty) x(escherOptRecord, 259);
        float propertyValue3 = escherSimpleProperty3 == null ? 0.0f : escherSimpleProperty3.getPropertyValue() / 65536.0f;
        EscherSimpleProperty escherSimpleProperty4 = (EscherSimpleProperty) x(escherOptRecord, 257);
        float propertyValue4 = escherSimpleProperty4 == null ? 0.0f : escherSimpleProperty4.getPropertyValue() / 65536.0f;
        boolean z11 = true;
        if (propertyValue == 0.0f && propertyValue2 == 0.0f && propertyValue3 == 0.0f && propertyValue4 == 0.0f) {
            z10 = false;
        } else {
            bVar.f16806a = new v1.a(propertyValue, propertyValue2, propertyValue3, propertyValue4);
            z10 = true;
        }
        EscherSimpleProperty escherSimpleProperty5 = (EscherSimpleProperty) x(escherOptRecord, 319);
        if (escherSimpleProperty5 != null) {
            int propertyValue5 = escherSimpleProperty5.getPropertyValue() & 15;
            if (propertyValue5 == 4) {
                bVar.f16807b = Boolean.TRUE;
            } else if (propertyValue5 == 6) {
                bVar.f16808c = Float.valueOf(128.0f);
            }
            z10 = true;
        }
        EscherSimpleProperty escherSimpleProperty6 = (EscherSimpleProperty) x(escherOptRecord, 265);
        if (escherSimpleProperty6 != null) {
            bVar.d = Float.valueOf((escherSimpleProperty6.getPropertyValue() / 32768.0f) * 255.0f);
            z10 = true;
        }
        EscherSimpleProperty escherSimpleProperty7 = (EscherSimpleProperty) x(escherOptRecord, 264);
        if (escherSimpleProperty7 != null) {
            bVar.a(Math.min(escherSimpleProperty7.getPropertyValue() / 65536.0f, 10.0f));
            z10 = true;
        }
        EscherSimpleProperty escherSimpleProperty8 = (EscherSimpleProperty) x(escherOptRecord, 263);
        if (escherSimpleProperty8 != null) {
            int propertyValue6 = escherSimpleProperty8.getPropertyValue();
            bVar.f16810f = Integer.valueOf(Color.rgb(propertyValue6 & FunctionEval.FunctionID.EXTERNAL_FUNC, (65280 & propertyValue6) >> 8, (propertyValue6 & 16711680) >> 16));
        } else {
            z11 = z10;
        }
        if (z11) {
            return bVar;
        }
        return null;
    }

    @Override // d8.a
    public void a() {
    }

    @Override // s.a.b
    public void b() {
    }

    @Override // p7.g
    public void c() {
    }

    @Override // wb.e
    public String d(String str, String str2) {
        return null;
    }

    @Override // ud.a
    public void e(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    @Override // zb.f
    public zb.g h(Object obj) {
        return zb.j.e(Boolean.TRUE);
    }

    @Override // o7.b
    public c7.l i(c7.l lVar, a7.e eVar) {
        return lVar;
    }

    @Override // l6.d0
    public Object j(JsonReader jsonReader, float f10) {
        return Integer.valueOf(Math.round(l6.m.d(jsonReader) * f10));
    }

    @Override // s.a.b
    public void onCancel() {
    }

    @Override // d8.a
    public void q() {
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzm());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
        return iInterfaceQueryLocalInterface instanceof i1 ? (i1) iInterfaceQueryLocalInterface : new i1(obj);
    }
}
