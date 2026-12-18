package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KB {
    public static byte[] A00;
    public static String[] A01 = {"4Hyw1ld0", "fEzx6YE0SeCvem7jc58qc1uowK5CeHyF", "mKjUZIiYyhCBAWVMkGfhIPNFhY8yjY7b", "XoO13E9Z", "T5DEyuoaMCuUHewoghibS1K19XR2WHTa", "iIUB3596vuf", "PRfLmBQ8OOom6oFwc8jxiiNxNKuVVsiK", "TWoMGSFYHQz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static KA A00() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName(A03(8, 26, 93));
        Object objInvoke = cls.getMethod(A03(66, 21, 92), new Class[0]).invoke(null, new Object[0]);
        Field declaredField = cls.getDeclaredField(A03(87, 11, 69));
        declaredField.setAccessible(true);
        Map map = (Map) declaredField.get(objInvoke);
        if (map == null) {
            return KA.A0B;
        }
        for (Object obj : map.values()) {
            Field declaredField2 = obj.getClass().getDeclaredField(A03(0, 8, 87));
            declaredField2.setAccessible(true);
            Activity activity = (Activity) declaredField2.get(obj);
            if (activity.isTaskRoot() && activity.getIntent().getCategories().contains(A03(34, 32, 84))) {
                return KA.A06;
            }
        }
        return KA.A09;
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A01[4].charAt(13) == '3') {
                throw new RuntimeException();
            }
            A01[2] = "lr9od7US3THgayVRC3YximplGEeGYREs";
            bArrCopyOfRange[i13] = (byte) (i14 ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{60, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.USERADDRESS, 41, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUMOUT, 43, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUMOUT, 41, 36, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUM, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.SYMBOL, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.PAGEREF, 56, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.USERADDRESS, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, 121, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUM, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.FILLIN, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.FILLIN, 121, 22, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUMOUT, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.QUOTE, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.USERADDRESS, 33, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.USERADDRESS, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.QUOTE, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.DDEAUTO, 3, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.BARCODE, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.PAGEREF, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.GOTOBUTTON, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUM, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.BARCODE, 48, 58, 44, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.EQ, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.IMPORT, 58, 112, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.IMPORT, 48, 42, 59, 48, 42, 112, 61, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.BARCODE, 42, 59, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.SYMBOL, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.EQ, 44, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.FILLIN, 112, 18, 31, 11, 16, 29, 22, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.NUMWORDS, 12, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUMLGL, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.QUOTE, 36, 36, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, 56, 34, 23, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUMLGL, 34, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.BARCODE, 32, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.BARCODE, 34, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.GLOSSARY, 2, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.USERADDRESS, 36, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.IMPORT, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.GOTOBUTTON, 34, 14, 44, 59, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ASK, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.SYMBOL, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ASK, 59, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ASK, 42, 60};
    }

    static {
        A04();
    }

    public static KA A01(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                return A02(context);
            }
            return A00();
        } catch (Exception unused) {
            return KA.A04;
        }
    }

    @RequiresApi(api = 21)
    public static KA A02(Context context) {
        if (context == null) {
            return KA.A0C;
        }
        ActivityManager mgr = (ActivityManager) context.getSystemService(A03(0, 8, 87));
        if (mgr == null) {
            return KA.A07;
        }
        List<ActivityManager.AppTask> tasks = mgr.getAppTasks();
        if (tasks.isEmpty()) {
            return KA.A0A;
        }
        Iterator<ActivityManager.AppTask> it = tasks.iterator();
        while (it.hasNext()) {
            ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
            if (taskInfo != null && taskInfo.baseIntent != null) {
                Set<String> categories = taskInfo.baseIntent.getCategories();
                if (A01[4].charAt(13) == '3') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[7] = "rbRaEFWiZz7";
                strArr[5] = "WgbgXmtUXm5";
                if (categories != null && taskInfo.baseIntent.getCategories().contains(A03(34, 32, 84))) {
                    return KA.A05;
                }
            }
        }
        return KA.A08;
    }
}
