package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class J5 implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C7N A00;
    public final /* synthetic */ J8 A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.CLOUD);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{3, Field.NUMWORDS, 5, 60, 61, Field.FILLIN, 32, 59, Field.ASK, Field.DDE, Field.AUTOTEXTLIST, 78, Field.HTMLCONTROL, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.SHAPE, Field.SECTIONPAGES, Field.FILESIZE, 76, Field.AUTONUM, 33, Field.AUTONUMLGL, Field.EQ, 33, Field.IMPORT, 48, Field.NUMWORDS, Field.DDE, 32};
    }

    public J5(J8 j10, String str, C7N c7n) {
        this.A01 = j10;
        this.A02 = str;
        this.A00 = c7n;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList<J7> arrayList;
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            C04357t c04357t = new C04357t(A00(0, 3, 52));
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(A00(3, 7, 45), jSONArray);
            jSONObject.put(A00(19, 10, 61), this.A02);
            synchronized (this.A01.A0D) {
                arrayList = new ArrayList(this.A01.A0D);
                this.A01.A0D.clear();
            }
            for (J7 r3 : arrayList) {
                jSONArray.put(A00(0, 0, 60) + r3.A00 + ';' + r3.A02 + ';' + r3.A01);
            }
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            this.A00.A07().A9D(A00(10, 9, 82), C04347s.A2Q, c04357t);
        } catch (JSONException unused) {
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
