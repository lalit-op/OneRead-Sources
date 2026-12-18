package com.facebook.ads.internal.util.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;
import com.facebook.ads.redexgen.X.C04347s;
import com.facebook.ads.redexgen.X.C04357t;
import com.facebook.ads.redexgen.X.C1058Xb;
import com.facebook.ads.redexgen.X.C1059Xc;
import com.facebook.ads.redexgen.X.IK;
import com.facebook.ads.redexgen.X.KF;
import com.facebook.ads.redexgen.X.KH;
import com.facebook.ads.redexgen.X.KI;
import com.facebook.ads.redexgen.X.KM;
import com.facebook.ads.redexgen.X.LF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ActivityUtils implements Application.ActivityLifecycleCallbacks {
    public static Context A01;
    public static C1058Xb A02;
    public static byte[] A03;
    public static String[] A04 = {"ouMPsLdF8VOzsynXqmRiTnVq9sCULlEK", "RDluICFSUJyOT3sC2lXOFgStPQc7gg7Y", "UmtUlnThENixw5hdz8sG1KFdsGmJDk97", "fTn296Ch3TXxkAVBDyGQxp9TrJ", "IUqXVRs0X8uhoFuXuWrDHC", "AqSoSQ8lTXl56yd6tw1FPxb5AEpw6", "5ylHfIThOZnGyEtaFkstDkkPbeVs18fd", "i0x"};
    public static final KM A05;
    public static final List<KI> A06;
    public static final List<Runnable> A07;
    public static final Map<Activity, Integer> A08;
    public final Class<? extends Activity> A00;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A04;
            if (strArr[4].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "4AKSMNDzmxTAf23dNNcZP8";
            strArr2[7] = "cH1";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 12);
            i13++;
        }
    }

    public static void A02() {
        A03 = new byte[]{Field.AUTONUM, 58, Field.HTMLCONTROL, 121, 110, 115, 108, 115, 110, 99, 32, 58, Field.BIDIOUTLINE, 80, 2, 21, 22, 74, 80, 115, Field.ADDIN, Field.FORMTEXT, Field.HTMLCONTROL, Field.INCLUDETEXT, Field.HTMLCONTROL, Field.FORMTEXT, Field.MERGESEQ, 18, 86, Field.HTMLCONTROL, Field.SECTION, Field.ADDIN, 64, Field.CONTROL, Field.SECTIONPAGES, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.ADDIN, Field.HTMLCONTROL, Field.CONTROL, Field.SECTION, Field.NUMCHARS, Field.IMPORT, 6, 6, Field.AUTONUMLGL, 25, 24, 2, 19, 14, 2, 86, 31, 5, 86, 24, 25, 2, 86, Field.IMPORT, 6, 6, 26, 31, 21, 23, 2, 31, 25, 24, Field.HYPERLINK, Field.DATA, 4, 5, 8, 30, 25, 25, 14, 5, 31, Field.MERGESEQ, 6, 4, 15, 2, 13, 2, 8, 10, 31, 2, 4, 5, Field.MERGESEQ, 14, 19, 8, 14, Field.NUMWORDS, 31, 2, 4, 5, Field.MERGESEQ, 31, 3, 25, 4, Field.NUMCHARS, 5, 15, 30, 25, 2, 5, 12, Field.MERGESEQ, 25, 14, 12, 2, 24, 31, 14, 25, 42, 8, 31, 2, 29, 2, 31, 18, Field.DATA, 10, 7, 7, 9, 10, 8, 0, 24, Field.FILLIN, 2, 24, 31, 14, 5, 14, 25, 10, 41, 33, 101, 36, Field.ASK, Field.EQ, 44, Field.MACROBUTTON, 44, Field.EQ, 60, 101, Field.AUTONUM, Field.EQ, 36, Field.EQ, 32, 127, 101, 115, Field.SECTIONPAGES, 86, 80, Field.FORMTEXT, Field.FORMCHECKBOX, 3, Field.SECTIONPAGES, 64, Field.CONTROL, 74, Field.DOCPROPERTY, 74, Field.CONTROL, Field.LISTNUM, 3, 74, 80, 3, 77, 76, Field.CONTROL, 3, Field.ADDIN, Field.FORMTEXT, 80, 86, 78, Field.FORMTEXT, Field.FORMCHECKBOX, 13, 74, 125, 107, 34, 56, 31, 29, 10, 33, 11, 10, 23, 18, 4, 21, 12, Field.ADDIN, 80, 127, Field.ADDRESSBLOCK, 74, Field.CONTROL, Field.NOTEREF, Field.CONTROL, 74, Field.FORMCHECKBOX, 125, 76, Field.HTMLCONTROL, Field.SHAPE, 74, Field.HTMLCONTROL, Field.LISTNUM};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static synchronized void A04(C1058Xb c1058Xb, Class<? extends Activity> cls) {
        A02 = c1058Xb;
        A01 = c1058Xb.getApplicationContext();
        if (A01 instanceof Application) {
            ANActivityLifecycleCallbacksListener aNActivityLifecycleCallbacksListener = ANActivityLifecycleCallbacksListener.getANActivityLifecycleCallbacksListener();
            if (aNActivityLifecycleCallbacksListener != null) {
                Map<Activity, Integer> activityStateMap = aNActivityLifecycleCallbacksListener.getActivityStateMap();
                synchronized (activityStateMap) {
                    try {
                        A08.putAll(activityStateMap);
                    } catch (ConcurrentModificationException unused) {
                        c1058Xb.A07().A9C(A01(208, 8, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C04347s.A02, new C04357t(A01(72, 80, 103)));
                    }
                }
                ANActivityLifecycleCallbacksListener.unregisterActivityCallbacks(c1058Xb);
            }
            ((Application) A01).registerActivityLifecycleCallbacks(new ActivityUtils(cls));
        } else {
            c1058Xb.A07().A9C(A01(216, 3, 105), C04347s.A0d, new C04357t(A01(42, 30, ShapeTypes.RIBBON)));
        }
    }

    static {
        A02();
        A08 = Collections.synchronizedMap(new WeakHashMap());
        A06 = Collections.synchronizedList(new ArrayList());
        A07 = new ArrayList();
        A05 = KM.A00();
    }

    public ActivityUtils(Class<? extends Activity> adsActivityClass) {
        this.A00 = adsActivityClass;
    }

    @Nullable
    public static synchronized Activity A00() {
        Activity key = null;
        for (Map.Entry<Activity, Integer> entry : A08.entrySet()) {
            if (entry.getValue().intValue() == 3) {
                key = entry.getKey();
                break;
            }
        }
        Activity activityA00 = null;
        boolean z10 = key == null || Build.VERSION.SDK_INT < 28;
        if (z10) {
            activityA00 = KF.A00();
        }
        if (A02 != null && z10 && key != activityA00) {
            C04357t c04357t = new C04357t(A01(19, 23, 62), A01(203, 5, 20) + key + A01(12, 7, ShapeTypes.ELLIPSE_RIBBON) + activityA00);
            c04357t.A03(1);
            A02.A07().A9C(A01(208, 8, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C04347s.A03, c04357t);
        }
        return key != null ? key : activityA00;
    }

    public static void A03(@NonNull C1059Xc c1059Xc) {
        if (!IK.A1H(c1059Xc) || Build.VERSION.SDK_INT >= 29) {
            return;
        }
        KH kh2 = new KH(c1059Xc);
        synchronized (A07) {
            A07.add(kh2);
        }
        LF.A01.A01().postDelayed(kh2, 2000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        A08.put(activity, 1);
        Iterator<KI> it = A06.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A01(219, 17, 50));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        A08.put(activity, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ArrayList arrayList;
        Integer num = A08.get(activity);
        if (num == null || num.intValue() != 3) {
            C04357t c04357t = new C04357t(A01(ShapeTypes.ACTION_BUTTON_MOVIE, 31, 47), A01(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 20, 73) + num + A01(0, 12, 22) + activity);
            c04357t.A03(0);
            A02.A07().A9C(A01(208, 8, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C04347s.A03, c04357t);
        }
        A08.put(activity, 4);
        if (activity.getClass() != this.A00) {
            synchronized (A07) {
                arrayList = new ArrayList(A07);
                A07.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LF.A01.A01().removeCallbacks((Runnable) it.next());
            }
        }
        A05.A01();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        A08.put(activity, 3);
        A05.A02();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        A08.put(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        A08.put(activity, 5);
    }
}
