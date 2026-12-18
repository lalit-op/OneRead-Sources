package fd;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.permission.ReadPermissionChecker$startPermissionChecker$1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.wp.control.Word;
import c7.l;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.bumptech.glide.load.EncodeStrategy;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.android.gms.internal.ads.zzbir;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import ei.k;
import industries.deepthought.decode.Decoder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.zip.GZIPOutputStream;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.y;
import kotlinx.coroutines.z0;
import l6.d0;
import lh.p;
import m3.j;
import net.lingala.zip4j.exception.ZipException;
import vc.n;
import wb.u2;
import wb.w2;

/* JADX INFO: loaded from: classes2.dex */
public class b implements s.b.InterfaceC0192b, d8.a, d0, le.f, o.c, a7.g, af.a, zb.a, zzbzc, u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Timer f11328a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ReadPermissionChecker$startPermissionChecker$1 f11329b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f11330c = "20";
    public static String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f11331e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f11332f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Application f11333g = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f11340n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static b f11341o = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f11344r = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f11334h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final xg.b f11335i = new xg.b("REMOVED_TASK");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final xg.b f11336j = new xg.b("CLOSED_EMPTY");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final xg.b f11337k = new xg.b("CONDITION_FALSE");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f11338l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f11339m = {R.attr.border_color, R.attr.border_width, R.attr.circle, R.attr.radius};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ b f11342p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ b f11343q = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f11345s = {R.attr.sb_background, R.attr.sb_border_width, R.attr.sb_button_color, R.attr.sb_checked, R.attr.sb_checked_color, R.attr.sb_checkedbutton_color, R.attr.sb_checkline_color, R.attr.sb_checkline_width, R.attr.sb_effect_duration, R.attr.sb_enable_effect, R.attr.sb_shadow_color, R.attr.sb_shadow_effect, R.attr.sb_shadow_offset, R.attr.sb_shadow_radius, R.attr.sb_show_indicator, R.attr.sb_uncheck_color, R.attr.sb_uncheckbutton_color, R.attr.sb_uncheckcircle_color, R.attr.sb_uncheckcircle_radius, R.attr.sb_uncheckcircle_width};

    public /* synthetic */ b() {
    }

    public /* synthetic */ b(int i10) {
    }

    public static ei.f A(k kVar, String str) throws ZipException {
        ei.f fVarB = B(kVar, str);
        if (fVarB != null) {
            return fVarB;
        }
        String strReplaceAll = str.replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
        ei.f fVarB2 = B(kVar, strReplaceAll);
        return fVarB2 == null ? B(kVar, strReplaceAll.replaceAll(PackagingURIHelper.FORWARD_SLASH_STRING, "\\\\")) : fVarB2;
    }

    public static ei.f B(k kVar, String str) throws ZipException {
        if (kVar == null) {
            throw new ZipException(a.a.d("zip model is null, cannot determine file header with exact match for fileName: ", str));
        }
        if (!rb.a.N(str)) {
            throw new ZipException(a.a.d("file name is null, cannot determine file header with exact match for fileName: ", str));
        }
        t1.b bVar = kVar.f10823b;
        if (bVar == null) {
            throw new ZipException(a.a.d("central directory is null, cannot determine file header with exact match for fileName: ", str));
        }
        Object obj = bVar.f16148b;
        if (((List) obj) == null) {
            throw new ZipException(a.a.d("file Headers are null, cannot determine file header with exact match for fileName: ", str));
        }
        if (((List) obj).size() == 0) {
            return null;
        }
        for (ei.f fVar : (List) kVar.f10823b.f16148b) {
            String str2 = fVar.f10788l;
            if (rb.a.N(str2) && str.equalsIgnoreCase(str2)) {
                return fVar;
            }
        }
        return null;
    }

    public static b C() {
        if (f11341o == null) {
            f11341o = new b();
        }
        return f11341o;
    }

    public static Object D(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static final int E(List list) {
        kotlin.jvm.internal.f.f(list, "<this>");
        return list.size() - 1;
    }

    public static String F(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(), 0, str.getBytes().length);
            byte[] bArrDigest = messageDigest.digest();
            if (bArrDigest == null) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                stringBuffer.append("0123456789abcdef".charAt((b10 >> 4) & 15));
                stringBuffer.append("0123456789abcdef".charAt(b10 & 15));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e4) {
            e4.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    public static void G(Word word, long j10) {
        Rectangle rectangle = new Rectangle();
        boolean z10 = false;
        if (word.getCurrentRootType() != 2) {
            rectangle.setBounds(0, 0, 0, 0);
            word.b(j10, rectangle);
            Rectangle visibleRect = word.getVisibleRect();
            float zoom = word.getZoom();
            int wordWidth = (int) (rectangle.x * zoom);
            int wordHeight = (int) (rectangle.f2535y * zoom);
            if (visibleRect.contains(wordWidth, wordHeight)) {
                word.postInvalidate();
            } else {
                if (visibleRect.width + wordWidth > word.getWordWidth() * zoom) {
                    wordWidth = ((int) (word.getWordWidth() * zoom)) - visibleRect.width;
                }
                if (visibleRect.height + wordHeight > word.getWordHeight() * zoom) {
                    wordHeight = ((int) (word.getWordHeight() * zoom)) - visibleRect.height;
                }
                word.scrollTo(wordWidth, wordHeight);
            }
            word.getControl().h(20, null);
            if (word.getCurrentRootType() != 2) {
                word.getControl().h(536870922, null);
                return;
            }
            return;
        }
        j jVar = word.f2906p;
        if (jVar != null) {
            j2.e eVarD = jVar.t.d(j10);
            while (eVarD != null && eVarD.getType() != 4) {
                eVarD = eVarD.h();
            }
            if (eVarD == null) {
                z10 = true;
            } else {
                int i10 = ((m3.k) eVarD).f14326q - 1;
                if (i10 != word.getCurrentPageNumber() - 1) {
                    word.d(i10, -1);
                } else {
                    rectangle.setBounds(0, 0, 0, 0);
                    word.b(j10, rectangle);
                    rectangle.x -= eVarD.getX();
                    rectangle.f2535y -= eVarD.getY();
                    if (word.getPrintWord().getListView().k(rectangle.x, rectangle.f2535y)) {
                        word.getPrintWord().g(word.getPrintWord().getListView().getCurrentPageView(), null);
                        z10 = true;
                    } else {
                        word.getPrintWord().getListView().q(rectangle.x, rectangle.f2535y);
                    }
                }
            }
        } else {
            z10 = true;
        }
        if (z10) {
            word.postInvalidate();
        }
    }

    public static void H(File file, InputStream inputStream) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] bArr = new byte[8192];
        try {
            gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        gZIPOutputStream.finish();
                        try {
                            gZIPOutputStream.close();
                            return;
                        } catch (RuntimeException e4) {
                            throw e4;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    gZIPOutputStream.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (RuntimeException e10) {
                            throw e10;
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }

    public static final void I(CoroutineContext coroutineContext, Throwable th2) {
        try {
            r rVar = (r) coroutineContext.get(r.a.f13618a);
            if (rVar != null) {
                rVar.R(coroutineContext, th2);
            } else {
                s.a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                rb.a.g(runtimeException, th2);
                th2 = runtimeException;
            }
            s.a(coroutineContext, th2);
        }
    }

    public static void J(View view, lh.a aVar, lh.a aVar2) {
        t("BGkLdw==", "8TjugVKS");
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, t("BnIPbhZsO3Q5bxZZ", "GQTJ4cK0"), 0.0f, view.getHeight());
            kotlin.jvm.internal.f.e(objectAnimatorOfFloat, t("CW4FZSBBJWldYT5vcg==", "oClqRKmO"));
            objectAnimatorOfFloat.addListener(new r.b(view, aVar2, view, aVar2, aVar));
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static final boolean K(char c4) {
        return Character.isWhitespace(c4) || Character.isSpaceChar(c4);
    }

    public static z0 L(t tVar, CoroutineDispatcher coroutineDispatcher, p pVar, int i10) {
        CoroutineContext coroutineContext = coroutineDispatcher;
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineStart coroutineStart = (i10 & 2) != 0 ? CoroutineStart.DEFAULT : null;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(tVar.v(), coroutineContext, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, pVar) : new z0(coroutineContextA, true);
        coroutineStart.invoke(pVar, s0Var, s0Var);
        return s0Var;
    }

    public static final List M(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.f.e(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static final List N(Object... objArr) {
        if (objArr.length <= 0) {
            return EmptyList.INSTANCE;
        }
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.f.e(listAsList, "asList(this)");
        return listAsList;
    }

    public static void O(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (m.x) {
                    Log.e("ad_log", str);
                } else {
                    FirebaseCrashlytics.getInstance().log(str);
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void P(String tag, Throwable th2) {
        StringBuilder sb2;
        kotlin.jvm.internal.f.f(tag, "tag");
        th2.printStackTrace();
        if (th2 instanceof Error) {
            sb2 = new StringBuilder("Error : ");
        } else {
            sb2 = th2 instanceof Exception ? new StringBuilder("Exception : ") : new StringBuilder("Throwable : ");
        }
        sb2.append(tag);
        sb2.append(' ');
        sb2.append(th2);
        a0.a.v(sb2.toString());
        Application application = f11333g;
        if (application == null) {
            FirebaseCrashlytics.getInstance().recordException(th2);
            return;
        }
        LogFileHelper.e(application, tag + ' ' + th2);
        FirebaseCrashlytics.getInstance().recordException(th2);
    }

    public static void Q(Throwable th2) {
        try {
            th2.printStackTrace();
            if (m.x) {
                return;
            }
            FirebaseCrashlytics.getInstance().recordException(th2);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static final int R(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        return i10 < 1073741824 ? (int) ((i10 / 0.75f) + 1.0f) : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
    }

    public static void S(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = (Animator) arrayList.get(i10);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void T(Context context, String str, String[] strArr, Object[] objArr) {
        if (context == null) {
            return;
        }
        if (f11344r == -1) {
            f11344r = tg.e.b(1, context, null, "enable_analytics");
        }
        if (f11344r == 1) {
            try {
                Bundle bundle = new Bundle();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    Object obj = objArr[i10];
                    if (obj instanceof String) {
                        bundle.putString(strArr[i10], (String) obj);
                    } else if (obj instanceof Long) {
                        bundle.putLong(strArr[i10], ((Long) obj).longValue());
                    }
                }
                FirebaseAnalytics.getInstance(context).f8388a.zzy(str, bundle);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [alldocumentreader.office.viewer.filereader.permission.ReadPermissionChecker$startPermissionChecker$1, java.util.TimerTask] */
    public static void U(final androidx.fragment.app.e eVar) {
        kotlin.jvm.internal.f.f(eVar, t("VmNHaQJpNnk=", "xR73tBpG"));
        try {
            Timer timer = f11328a;
            if (timer != null || f11329b != null) {
                if (timer != null) {
                    timer.cancel();
                    f11328a = null;
                }
                ReadPermissionChecker$startPermissionChecker$1 readPermissionChecker$startPermissionChecker$1 = f11329b;
                if (readPermissionChecker$startPermissionChecker$1 != null) {
                    readPermissionChecker$startPermissionChecker$1.cancel();
                    f11329b = null;
                }
            }
            f11328a = new Timer();
            ?? r3 = new TimerTask() { // from class: alldocumentreader.office.viewer.filereader.permission.ReadPermissionChecker$startPermissionChecker$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                    t0 t0Var = i.f13595a;
                    ReadPermissionChecker$startPermissionChecker$1$run$1 readPermissionChecker$startPermissionChecker$1$run$1 = new ReadPermissionChecker$startPermissionChecker$1$run$1(eVar, null);
                    CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                    CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, t0Var, true);
                    kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
                    if (coroutineContextA != bVar2 && coroutineContextA.get(d.a.f13502a) == null) {
                        coroutineContextA = coroutineContextA.plus(bVar2);
                    }
                    CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, readPermissionChecker$startPermissionChecker$1$run$1) : new z0(coroutineContextA, true);
                    coroutineStart.invoke(readPermissionChecker$startPermissionChecker$1$run$1, s0Var, s0Var);
                }
            };
            f11329b = r3;
            Timer timer2 = f11328a;
            if (timer2 != 0) {
                timer2.schedule((TimerTask) r3, 1000L, 500L);
            }
        } catch (Throwable th2) {
            P(t("FnAucxRj", "BknujEQw"), th2);
        }
    }

    public static final void V() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static final Object W(CoroutineDispatcher coroutineDispatcher, p pVar, kotlin.coroutines.c cVar) {
        CoroutineContext context = cVar.getContext();
        CoroutineContext coroutineContextPlus = !CoroutineContextKt.b(coroutineDispatcher) ? context.plus(coroutineDispatcher) : CoroutineContextKt.a(context, coroutineDispatcher, false);
        n0 n0Var = (n0) coroutineContextPlus.get(n0.b.f13614a);
        if (n0Var != null && !n0Var.a()) {
            throw n0Var.q();
        }
        if (coroutineContextPlus == context) {
            kotlinx.coroutines.internal.m mVar = new kotlinx.coroutines.internal.m(cVar, coroutineContextPlus);
            return rb.a.k0(mVar, mVar, pVar);
        }
        kotlin.coroutines.d.a aVar = kotlin.coroutines.d.a.f13502a;
        if (!kotlin.jvm.internal.f.a(coroutineContextPlus.get(aVar), context.get(aVar))) {
            y yVar = new y(cVar, coroutineContextPlus);
            rb.a.j0(pVar, yVar, yVar);
            return yVar.W();
        }
        e1 e1Var = new e1(cVar, coroutineContextPlus);
        Object objB = ThreadContextKt.b(coroutineContextPlus, null);
        try {
            return rb.a.k0(e1Var, e1Var, pVar);
        } finally {
            ThreadContextKt.a(coroutineContextPlus, objB);
        }
    }

    public static final boolean X() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static final ArrayList r(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new fh.a(objArr));
    }

    public static String s(byte[] bArr, boolean z10, Charset charset) {
        if (charset != null) {
            return new String(bArr, charset);
        }
        if (z10) {
            return new String(bArr, gi.c.f11651b);
        }
        try {
            return new String(bArr, "Cp437");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static String t(String str, String str2) {
        return new String(!Decoder.f12639a ? str.getBytes() : Decoder.decodeBytesNative(str, str2), StandardCharsets.UTF_8);
    }

    public static float u(float f10, float f11, float f12, float f13) {
        double d10 = 0.0f - f10;
        double d11 = 0.0f - f11;
        float fHypot = (float) Math.hypot(d10, d11);
        double d12 = f12 - f10;
        float fHypot2 = (float) Math.hypot(d12, d11);
        double d13 = f13 - f11;
        float fHypot3 = (float) Math.hypot(d12, d13);
        float fHypot4 = (float) Math.hypot(d10, d13);
        if (fHypot > fHypot2 && fHypot > fHypot3 && fHypot > fHypot4) {
            return fHypot;
        }
        if (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) {
            return fHypot3 > fHypot4 ? fHypot3 : fHypot4;
        }
        return fHypot2;
    }

    public static void v() {
        int i10 = f11332f;
        if (i10 > 0) {
            f11332f = i10 - 1;
        }
    }

    public static final boolean w(char c4, char c10, boolean z10) {
        if (c4 == c10) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c4);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static int x(String str) {
        if (str.equals("line")) {
            return 20;
        }
        if (str.equals("straightConnector1")) {
            return 32;
        }
        if (str.equals("bentConnector2")) {
            return 33;
        }
        if (str.equals("bentConnector3")) {
            return 34;
        }
        if (str.equals("curvedConnector2")) {
            return 37;
        }
        if (str.equals("curvedConnector3")) {
            return 38;
        }
        if (str.equals("curvedConnector4")) {
            return 39;
        }
        if (str.equals("curvedConnector5")) {
            return 40;
        }
        if (str.equals("rect") || str.equals("Rect")) {
            return 1;
        }
        if (str.equals("roundRect")) {
            return 2;
        }
        if (str.equals("round1Rect")) {
            return 210;
        }
        if (str.equals("round2SameRect")) {
            return 211;
        }
        if (str.equals("round2DiagRect")) {
            return 212;
        }
        if (str.equals("snip1Rect")) {
            return 213;
        }
        if (str.equals("snip2SameRect")) {
            return 214;
        }
        if (str.equals("snip2DiagRect")) {
            return 215;
        }
        if (str.equals("snipRoundRect")) {
            return 216;
        }
        if (str.equals("ellipse")) {
            return 3;
        }
        if (str.equals("triangle")) {
            return 5;
        }
        if (str.equals("rtTriangle")) {
            return 6;
        }
        if (str.equals("parallelogram")) {
            return 7;
        }
        if (str.equals("trapezoid")) {
            return 8;
        }
        if (str.equals("diamond")) {
            return 4;
        }
        if (str.equals("pentagon")) {
            return 56;
        }
        if (str.equals("hexagon")) {
            return 9;
        }
        if (str.equals("heptagon")) {
            return 217;
        }
        if (str.equals("octagon")) {
            return 10;
        }
        if (str.equals("decagon")) {
            return 218;
        }
        if (str.equals("dodecagon")) {
            return 219;
        }
        if (str.equals("pie")) {
            return 220;
        }
        if (str.equals("chord")) {
            return 221;
        }
        if (str.equals("teardrop")) {
            return 222;
        }
        if (str.equals("frame")) {
            return 223;
        }
        if (str.equals("halfFrame")) {
            return 224;
        }
        if (str.equals("corner")) {
            return 225;
        }
        if (str.equals("diagStripe")) {
            return 226;
        }
        if (str.equals("plus")) {
            return 11;
        }
        if (str.equals("plaque")) {
            return 21;
        }
        if (str.equals("can")) {
            return 22;
        }
        if (str.equals("cube")) {
            return 16;
        }
        if (str.equals("bevel")) {
            return 84;
        }
        if (str.equals("donut")) {
            return 23;
        }
        if (str.equals("noSmoking")) {
            return 57;
        }
        if (str.equals("blockArc")) {
            return 95;
        }
        if (str.equals("foldedCorner")) {
            return 65;
        }
        if (str.equals("smileyFace")) {
            return 96;
        }
        if (str.equals("heart")) {
            return 74;
        }
        if (str.equals("lightningBolt")) {
            return 73;
        }
        if (str.equals("sun")) {
            return ShapeTypes.SQUARE_TABS;
        }
        if (str.equals("moon")) {
            return ShapeTypes.PLAQUE_TABS;
        }
        if (str.equals("cloud")) {
            return 234;
        }
        if (str.equals("arc")) {
            return 19;
        }
        if (str.equals("bracketPair")) {
            return ShapeTypes.CHART_X;
        }
        if (str.equals("bracePair")) {
            return ShapeTypes.CHART_STAR;
        }
        if (str.equals("leftBracket")) {
            return 85;
        }
        if (str.equals("rightBracket")) {
            return 86;
        }
        if (str.equals("leftBrace")) {
            return 87;
        }
        if (str.equals("rightBrace")) {
            return 88;
        }
        if (str.equals("mathPlus")) {
            return 227;
        }
        if (str.equals("mathMinus")) {
            return 228;
        }
        if (str.equals("mathMultiply")) {
            return 229;
        }
        if (str.equals("mathDivide")) {
            return 230;
        }
        if (str.equals("mathEqual")) {
            return 231;
        }
        if (str.equals("mathNotEqual")) {
            return 232;
        }
        if (str.equals("rightArrow")) {
            return 13;
        }
        if (str.equals("leftArrow")) {
            return 66;
        }
        if (str.equals("upArrow")) {
            return 68;
        }
        if (str.equals("downArrow")) {
            return 67;
        }
        if (str.equals("leftRightArrow")) {
            return 69;
        }
        if (str.equals("upDownArrow") || str.equals("upDownArrow")) {
            return 70;
        }
        if (str.equals("quadArrow")) {
            return 76;
        }
        if (str.equals("leftRightUpArrow")) {
            return ShapeTypes.CORNER_TABS;
        }
        if (str.equals("bentArrow")) {
            return 91;
        }
        if (str.equals("uturnArrow")) {
            return 101;
        }
        if (str.equals("leftUpArrow")) {
            return 89;
        }
        if (str.equals("bentUpArrow")) {
            return 90;
        }
        if (str.equals("curvedRightArrow")) {
            return 102;
        }
        if (str.equals("curvedLeftArrow")) {
            return 103;
        }
        if (str.equals("curvedUpArrow")) {
            return 104;
        }
        if (str.equals("curvedDownArrow")) {
            return 105;
        }
        if (str.equals("stripedRightArrow")) {
            return 93;
        }
        if (str.equals("notchedRightArrow")) {
            return 94;
        }
        if (str.equals("homePlate")) {
            return 15;
        }
        if (str.equals("chevron")) {
            return 55;
        }
        if (str.equals("rightArrowCallout")) {
            return 78;
        }
        if (str.equals("leftArrowCallout")) {
            return 77;
        }
        if (str.equals("downArrowCallout")) {
            return 80;
        }
        if (str.equals("upArrowCallout")) {
            return 79;
        }
        if (str.equals("leftRightArrowCallout")) {
            return 81;
        }
        if (str.equals("quadArrowCallout")) {
            return 83;
        }
        if (str.equals("circularArrow")) {
            return 99;
        }
        if (str.equals("flowChartProcess")) {
            return 109;
        }
        if (str.equals("flowChartAlternateProcess")) {
            return ShapeTypes.MATH_PLUS;
        }
        if (str.equals("flowChartDecision")) {
            return 110;
        }
        if (str.equals("flowChartInputOutput")) {
            return 111;
        }
        if (str.equals("flowChartPredefinedProcess")) {
            return ShapeTypes.BORDER_CALLOUT_2;
        }
        if (str.equals("flowChartInternalStorage")) {
            return ShapeTypes.BORDER_CALLOUT_3;
        }
        if (str.equals("flowChartDocument")) {
            return ShapeTypes.ACCENT_BORDER_CALLOUT_1;
        }
        if (str.equals("flowChartMultidocument")) {
            return ShapeTypes.ACCENT_BORDER_CALLOUT_2;
        }
        if (str.equals("flowChartTerminator")) {
            return ShapeTypes.ACCENT_BORDER_CALLOUT_3;
        }
        if (str.equals("flowChartPreparation")) {
            return ShapeTypes.WEDGE_RECT_CALLOUT;
        }
        if (str.equals("flowChartManualInput")) {
            return ShapeTypes.WEDGE_ROUND_RECT_CALLOUT;
        }
        if (str.equals("flowChartManualOperation")) {
            return ShapeTypes.WEDGE_ELLIPSE_CALLOUT;
        }
        if (str.equals("flowChartConnector")) {
            return ShapeTypes.CLOUD_CALLOUT;
        }
        if (str.equals("flowChartOffpageConnector")) {
            return ShapeTypes.MATH_MINUS;
        }
        if (str.equals("flowChartPunchedCard")) {
            return ShapeTypes.CLOUD;
        }
        if (str.equals("flowChartPunchedTape")) {
            return ShapeTypes.RIBBON;
        }
        if (str.equals("flowChartSummingJunction")) {
            return ShapeTypes.RIBBON_2;
        }
        if (str.equals("flowChartOr")) {
            return ShapeTypes.ELLIPSE_RIBBON;
        }
        if (str.equals("flowChartCollate")) {
            return ShapeTypes.ELLIPSE_RIBBON_2;
        }
        if (str.equals("flowChartSort")) {
            return ShapeTypes.LEFT_RIGHT_RIBBON;
        }
        if (str.equals("flowChartExtract")) {
            return ShapeTypes.VERTICAL_SCROLL;
        }
        if (str.equals("flowChartMerge")) {
            return 128;
        }
        if (str.equals("flowChartOnlineStorage")) {
            return ShapeTypes.DOUBLE_WAVE;
        }
        if (str.equals("flowChartDelay")) {
            return ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
        }
        if (str.equals("flowChartMagneticTape")) {
            return ShapeTypes.PLUS;
        }
        if (str.equals("flowChartMagneticDisk")) {
            return ShapeTypes.FLOW_CHART_PROCESS;
        }
        if (str.equals("flowChartMagneticDrum")) {
            return ShapeTypes.FLOW_CHART_DECISION;
        }
        if (str.equals("flowChartDisplay")) {
            return ShapeTypes.FLOW_CHART_INPUT_OUTPUT;
        }
        if (str.equals("wedgeRectCallout")) {
            return 61;
        }
        if (str.equals("wedgeRoundRectCallout")) {
            return 62;
        }
        if (str.equals("wedgeEllipseCallout")) {
            return 63;
        }
        if (str.equals("cloudCallout")) {
            return 106;
        }
        if (str.equals("borderCallout1")) {
            return ShapeTypes.MATH_EQUAL;
        }
        if (str.equals("borderCallout2")) {
            return 47;
        }
        if (str.equals("borderCallout3")) {
            return 48;
        }
        if (str.equals("accentCallout1")) {
            return ShapeTypes.MATH_DIVIDE;
        }
        if (str.equals("accentCallout2")) {
            return 44;
        }
        if (str.equals("accentCallout3")) {
            return 45;
        }
        if (str.equals("callout1")) {
            return ShapeTypes.MATH_MULTIPLY;
        }
        if (str.equals("callout2")) {
            return 41;
        }
        if (str.equals("callout3")) {
            return 42;
        }
        if (str.equals("accentBorderCallout1")) {
            return ShapeTypes.MATH_NOT_EQUAL;
        }
        if (str.equals("accentBorderCallout2")) {
            return 50;
        }
        if (str.equals("accentBorderCallout3")) {
            return 51;
        }
        if (str.equals("actionButtonBackPrevious")) {
            return 194;
        }
        if (str.equals("actionButtonForwardNext")) {
            return 193;
        }
        if (str.equals("actionButtonBeginning")) {
            return 196;
        }
        if (str.equals("actionButtonEnd")) {
            return 195;
        }
        if (str.equals("actionButtonHome")) {
            return 190;
        }
        if (str.equals("actionButtonInformation")) {
            return 192;
        }
        if (str.equals("actionButtonReturn")) {
            return 197;
        }
        if (str.equals("actionButtonMovie")) {
            return 200;
        }
        if (str.equals("actionButtonDocument")) {
            return 198;
        }
        if (str.equals("actionButtonSound")) {
            return 199;
        }
        if (str.equals("actionButtonHelp")) {
            return 191;
        }
        if (str.equals("actionButtonBlank")) {
            return 189;
        }
        if (str.equals("irregularSeal1")) {
            return 71;
        }
        if (str.equals("irregularSeal2")) {
            return 72;
        }
        if (str.equals("star4")) {
            return ShapeTypes.CHART_PLUS;
        }
        if (str.equals("star5")) {
            return 235;
        }
        if (str.equals("star6")) {
            return 236;
        }
        if (str.equals("star7")) {
            return 237;
        }
        if (str.equals("star8")) {
            return 58;
        }
        if (str.equals("star10")) {
            return 238;
        }
        if (str.equals("star12")) {
            return UnknownRecord.PHONETICPR_00EF;
        }
        if (str.equals("star16")) {
            return 59;
        }
        if (str.equals("star24")) {
            return 92;
        }
        if (str.equals("star32")) {
            return 60;
        }
        if (str.equals("ribbon2")) {
            return 54;
        }
        if (str.equals("ribbon")) {
            return 53;
        }
        if (str.equals("ellipseRibbon2")) {
            return 108;
        }
        if (str.equals("ellipseRibbon")) {
            return 107;
        }
        if (str.equals("verticalScroll")) {
            return 97;
        }
        if (str.equals("horizontalScroll")) {
            return 98;
        }
        if (str.equals("wave")) {
            return 64;
        }
        if (str.equals("doubleWave")) {
            return 188;
        }
        if (str.equals("funnel")) {
            return 240;
        }
        if (str.equals("gear6")) {
            return 241;
        }
        if (str.equals("gear9")) {
            return 242;
        }
        if (str.equals("leftCircularArrow")) {
            return 243;
        }
        if (str.equals("leftRightRibbon")) {
            return 244;
        }
        if (str.equals("pieWedge")) {
            return 245;
        }
        return str.equals("swooshArrow") ? 246 : 0;
    }

    public static byte[] y(String str, Charset charset) {
        return charset == null ? str.getBytes(gi.c.f11652c) : str.getBytes(charset);
    }

    @Override // d8.a
    public void a() {
    }

    @Override // a7.g
    public EncodeStrategy b(a7.e eVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // af.a
    public void c(byte[] bArr) {
    }

    @Override // s.b.InterfaceC0192b
    public void d(int i10) {
    }

    @Override // af.a
    public void e() {
    }

    @Override // o.c
    public void f(Bitmap bitmap, Bitmap bitmap2) {
    }

    @Override // o.c
    public boolean g(Context context, Bitmap bitmap, float f10) {
        return false;
    }

    @Override // s.b.InterfaceC0192b
    public void i() {
    }

    @Override // l6.d0
    public Object j(JsonReader jsonReader, float f10) {
        return Float.valueOf(l6.m.d(jsonReader) * f10);
    }

    @Override // a7.a
    public boolean n(Object obj, File file, a7.e eVar) {
        try {
            w7.a.b(((n7.c) ((l) obj).get()).f14809a.f14818a.f14820a.getData().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e4) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e4);
            }
            return false;
        }
    }

    public void o() {
    }

    @Override // af.a
    public void p(byte[] bArr) {
    }

    @Override // d8.a
    public void q() {
    }

    @Override // o.c
    public void release() {
    }

    @Override // zb.a
    public Object then(zb.g gVar) {
        if (gVar.o()) {
            return null;
        }
        Log.e("FirebaseCrashlytics", "Error fetching settings.", gVar.k());
        return null;
    }

    public void z(float f10, float f11, n nVar) {
        throw null;
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        return zzbir.zzb(obj);
    }
}
