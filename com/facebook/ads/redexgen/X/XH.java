package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XH implements InterfaceC04217d {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{0, 5, 16, 5, Field.NUMWORDS, 20, 22, 11, 7, 1, 23, 23, 13, 10, 3, Field.NUMWORDS, 11, 20, 16, 13, 11, 10, 23, Field.NUMWORDS, 7, 11, 17, 10, 16, 22, 29, Field.NUMWORDS, 15, 1, 29, Field.FILLIN, 34, Field.IMPORT, 34, 60, Field.MACROBUTTON, Field.EQ, 44, 32, Field.ASK, 48, 48, 42, Field.DDE, 36, 60, 44, Field.MACROBUTTON, Field.IMPORT, 42, 44, Field.DDE, 48, 60, Field.DATA, Field.ASK, 58, 36, 33, Field.AUTONUMOUT, 33, Field.BARCODE, 48, Field.GOTOBUTTON, Field.GLOSSARY, Field.QUOTE, Field.PAGEREF, Field.MACROBUTTON, Field.MACROBUTTON, 41, Field.DDEAUTO, Field.FILLIN, Field.BARCODE, Field.GLOSSARY, 48, Field.AUTONUMOUT, 41, Field.GLOSSARY, Field.DDEAUTO, Field.MACROBUTTON, Field.BARCODE, Field.MACROBUTTON, Field.AUTONUMOUT, 33, Field.AUTONUMOUT, Field.PAGEREF, Field.BARCODE, 43, Field.PAGEREF, Field.SYMBOL};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04217d
    public final void A9n(InterfaceC04207c interfaceC04207c) {
        String[] stringArray;
        Integer integer;
        Integer integer2;
        if (!AdInternalSettings.sDataProcessingOptionsUpdate.getAndSet(false)) {
            return;
        }
        synchronized (AdInternalSettings.sSettingsBundle) {
            stringArray = AdInternalSettings.sSettingsBundle.getStringArray(A00(35, 27, 93));
            integer = AdInternalSettings.sSettingsBundle.getInteger(A00(0, 35, ShapeTypes.RIBBON));
            integer2 = AdInternalSettings.sSettingsBundle.getInteger(A00(62, 33, 94));
        }
        interfaceC04207c.ACX(stringArray, integer, integer2);
    }
}
