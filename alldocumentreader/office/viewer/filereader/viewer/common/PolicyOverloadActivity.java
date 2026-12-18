package alldocumentreader.office.viewer.filereader.viewer.common;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import ltd.sd.common.core.activity.PolicyActivity;
import n4.w;
import n4.y;

/* JADX INFO: loaded from: classes.dex */
public final class PolicyOverloadActivity extends PolicyActivity {
    public PolicyOverloadActivity() {
        new LinkedHashMap();
    }

    @Override // ltd.sd.common.core.activity.PolicyActivity, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        char c4;
        y yVarA;
        k.a.d.a(this);
        boolean zB = k.a.b(this);
        getIntent().putExtra(fd.b.t("FmEcaw==", "wPr9956p"), zB);
        getIntent().putExtra(fd.b.t("EW8Cb3I=", "N5Zlb6bQ"), androidx.core.content.a.b(this, R.color.colorPolicyToolBar));
        super.onCreate(bundle);
        int i10 = 0;
        m.z0(false, this);
        if (!zB && (yVarA = w.a(getWindow(), getWindow().getDecorView())) != null) {
            yVarA.f14775a.a(true);
        }
        Window window = getWindow();
        if (window != null) {
            window.setNavigationBarColor(androidx.core.content.a.b(this, R.color.colorPolicyNav));
        }
        View viewFindViewById = findViewById(R.id.ad_consent_webview);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(androidx.core.content.a.b(this, R.color.colorPolicyBg));
        }
        try {
            String strSubstring = kf.a.b(this).substring(1056, 1087);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "d4c5130432aef58e09e1d02df8a0611".getBytes(charset);
            f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) == 0) {
                int iNextInt = kf.a.f13479a.nextInt(0, bytes.length / 2);
                while (true) {
                    if (i10 > iNextInt) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes[i10] != bytes2[i10]) {
                            c4 = 16;
                            break;
                        }
                        i10++;
                    }
                }
                if ((c4 ^ 0) != 0) {
                    kf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                kf.a.a();
                throw null;
            }
            p000if.a.c(this);
        } catch (Exception e4) {
            e4.printStackTrace();
            kf.a.a();
            throw null;
        }
    }
}
