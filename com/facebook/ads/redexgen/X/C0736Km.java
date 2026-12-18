package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0736Km implements InvocationHandler {
    public static byte[] A03;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C7N A01;
    public final /* synthetic */ LinkedBlockingQueue A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{16, 14, 23, 14, Field.NUMWORDS, 18, 12, 21, 19, 34, 1, 30, 26, 23, 34, -4, 15, Field.NUMWORDS, 19, 29, Field.NUMWORDS, 42, 10, Field.GLOSSARY, Field.ASK, Field.NUMWORDS, -75, -77, -62, -92, -81, -70, -61, -77, Field.DATA, Field.FILLIN, -4, 33, 30, Field.NUMCHARS, 36, 44, Field.DDEAUTO, Field.ASK, 44, 11, 30, 26, 29, Field.GOTOBUTTON};
    }

    public C0736Km(int i10, LinkedBlockingQueue linkedBlockingQueue, C7N c7n) {
        this.A00 = i10;
        this.A02 = linkedBlockingQueue;
        this.A01 = c7n;
    }

    @Override // java.lang.reflect.InvocationHandler
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            if (method.getName().equals(A00(34, 16, ShapeTypes.RIBBON)) && objArr.length == 1 && (objArr[0] instanceof List)) {
                for (Object c4 : (List) objArr[0]) {
                    String str = (String) c4.getClass().getMethod(A00(7, 12, 111), new Class[0]).invoke(c4, new Object[0]);
                    int iIntValue = ((Integer) c4.getClass().getMethod(A00(19, 7, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), new Class[0]).invoke(c4, new Object[0])).intValue();
                    if (str == null && iIntValue == this.A00) {
                        byte[] value = (byte[]) c4.getClass().getMethod(A00(26, 8, 15), new Class[0]).invoke(c4, new Object[0]);
                        this.A02.put(value);
                        return null;
                    }
                }
                this.A02.put(null);
            }
        } catch (Throwable t) {
            this.A01.A07().A9C(A00(0, 7, 106), C04347s.A1G, new C04357t(t));
        }
        return null;
    }
}
