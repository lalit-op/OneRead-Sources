package com.facebook.ads.redexgen.X;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OH extends WebChromeClient {
    public static byte[] A01;
    public final /* synthetic */ OM A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-41, -44, -39, -48, -71, -32, -40, -51, -48, -35, Field.FORMDROPDOWN, Field.MERGESEQ, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, Field.FORMCHECKBOX, 77, Field.MERGESEQ, Field.INCLUDETEXT, 64, Field.FORMTEXT, Field.INCLUDEPICTURE, Field.AUTONUMOUT, Field.AUTONUM, 26, Field.AUTONUMLGL};
    }

    public OH(OM om) {
        this.A00 = om;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A00(10, 7, ShapeTypes.RIBBON_2), consoleMessage.message());
                jSONObject.put(A00(0, 10, 0), consoleMessage.lineNumber());
                jSONObject.put(A00(17, 8, 102), consoleMessage.sourceId());
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            this.A00.A0D.A04(EnumC0684Ih.A0N, null);
            this.A00.A0E.A04(C04347s.A14, string);
            this.A00.A0B.A0E().A52(string);
        }
        return super.onConsoleMessage(consoleMessage);
    }
}
