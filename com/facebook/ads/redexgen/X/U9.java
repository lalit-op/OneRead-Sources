package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U9 extends K1 {
    public static byte[] A01;
    public final /* synthetic */ C7N A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{111, 99, 97, 34, 106, 109, 111, 105, 110, 99, 99, 103, 34, 109, 104, 127, 34, 64, Field.INCLUDEPICTURE, Field.AUTOTEXT, 77, 64, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.AUTOTEXTLIST, Field.SECTIONPAGES, Field.HYPERLINK, Field.TOA, Field.GREETINGLINE, Field.SHAPE, Field.HYPERLINK, Field.HTMLCONTROL, Field.CONTROL, Field.DOCPROPERTY, Field.HYPERLINK, 107, Field.CONTROL, Field.HTMLCONTROL, Field.SECTION, Field.LISTNUM, 64, Field.ADDIN, Field.FORMTEXT, Field.FORMCHECKBOX, Field.ADVANCE, Field.BIDIOUTLINE, Field.HYPERLINK, 74, 76, Field.MERGESEQ, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 102, 74, Field.BIDIOUTLINE, 74, 74, 80, 86, Field.CONTROL, 102, 80, Field.ADDRESSBLOCK, 108, 100, 96, 114, 116, 115, 100, 101, Field.GREETINGLINE, 114, 100, 114, 114, 104, 110, 111, Field.GREETINGLINE, 117, 104, 108, 100};
    }

    public U9(C7N c7n) {
        this.A00 = c7n;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = this.A00.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A00(0, 31, 63), this.A00), 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all.size() > 1) {
                C0688Il.A06(this.A00, QY.A00(this.A00), all);
            }
            sharedPreferences.edit().clear().apply();
            sharedPreferences.edit().putString(A00(45, 19, 10), this.A00.A08().A02()).putString(A00(64, 21, 50), LC.A02(this.A00.A08().A01())).apply();
        } catch (JSONException t) {
            this.A00.A07().A9C(A00(31, 14, 7), 3502, new C04357t(t));
            sharedPreferences.edit().clear().apply();
        }
        synchronized (C0688Il.class) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry : C0688Il.A02().entrySet()) {
                editorEdit.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
            }
            editorEdit.apply();
            C0688Il.A04.set(2);
        }
    }
}
