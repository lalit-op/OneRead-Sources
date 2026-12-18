package p6;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.beta.encryptlib.EncryptNative;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer[] f15220a = {44, 41, 31, Integer.valueOf(ShapeTypes.ACCENT_BORDER_CALLOUT_1), 104, 20, 10, 23, 15, 5, 7, 87};

    public static String a(Context context) {
        f.f(context, "context");
        Integer[] numArr = f15220a;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 12; i10++) {
            sb2.append((char) numArr[i10].intValue());
        }
        String string = sb2.toString();
        f.e(string, "stringBuilder.toString()");
        String strDecryptString = EncryptNative.decryptString(context, string);
        f.e(strDecryptString, "decryptString(context, encryptString)");
        return strDecryptString;
    }
}
