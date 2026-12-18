package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzauk {
    public static int zza(String str) {
        byte[] bytes;
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        int length = bytes.length;
        int i10 = 0;
        int i11 = (length & (-4)) + 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13 += 4) {
            int i14 = ((bytes[i13] & 255) | ((bytes[i13 + 1] & 255) << 8) | ((bytes[i13 + 2] & 255) << 16) | (bytes[i13 + 3] << 24)) * (-862048943);
            int i15 = i12 ^ (((i14 << 15) | (i14 >>> 17)) * 461845907);
            i12 = (((i15 >>> 19) | (i15 << 13)) * 5) - 430675100;
        }
        int i16 = length & 3;
        if (i16 == 1) {
            int i17 = ((bytes[i11] & 255) | i10) * (-862048943);
            i12 ^= ((i17 >>> 17) | (i17 << 15)) * 461845907;
        } else {
            if (i16 != 2) {
                i10 = i16 == 3 ? (bytes[i11 + 2] & 255) << 16 : 0;
            }
            i10 |= (bytes[i11 + 1] & 255) << 8;
            int i18 = ((bytes[i11] & 255) | i10) * (-862048943);
            i12 ^= ((i18 >>> 17) | (i18 << 15)) * 461845907;
        }
        int i19 = i12 ^ length;
        int i20 = (i19 ^ (i19 >>> 16)) * (-2048144789);
        int i21 = (i20 ^ (i20 >>> 13)) * (-1028477387);
        return i21 ^ (i21 >>> 16);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    public static String[] zzb(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int i10 = 0;
        boolean z11 = false;
        int i11 = 0;
        while (i10 < str.length()) {
            int iCodePointAt = Character.codePointAt(charArray, i10);
            int iCharCount = Character.charCount(iCodePointAt);
            if (Character.isLetter(iCodePointAt)) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                if (unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO) || unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || unicodeBlockOf.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_JAMO) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIRAGANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) || ((iCodePointAt >= 65382 && iCodePointAt <= 65437) || (iCodePointAt >= 65441 && iCodePointAt <= 65500))) {
                    if (z11) {
                        arrayList.add(new String(charArray, i11, i10 - i11));
                    }
                    arrayList.add(new String(charArray, i10, iCharCount));
                } else if (!Character.isLetterOrDigit(iCodePointAt) || Character.getType(iCodePointAt) == 6 || Character.getType(iCodePointAt) == 8) {
                    if (true != z11) {
                        i11 = i10;
                    }
                    z11 = true;
                } else if (z10 && Character.charCount(iCodePointAt) == 1 && Character.toChars(iCodePointAt)[0] == '\'') {
                    if (true != z11) {
                        i11 = i10;
                    }
                    z11 = true;
                } else if (z11) {
                    arrayList.add(new String(charArray, i11, i10 - i11));
                }
                z11 = false;
            } else if (Character.isLetterOrDigit(iCodePointAt)) {
                if (true != z11) {
                    i11 = i10;
                }
                z11 = true;
            } else {
                if (true != z11) {
                    i11 = i10;
                }
                z11 = true;
            }
            i10 += iCharCount;
        }
        if (z11) {
            arrayList.add(new String(charArray, i11, i10 - i11));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
