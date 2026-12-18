package alldocumentreader.office.viewer.filereader.splash;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import fd.b;
import h.j;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class DarkBlankActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f927b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f928a;

    public DarkBlankActivity() {
        new LinkedHashMap();
        this.f928a = new Handler();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        char c4;
        super.onCreate(bundle);
        this.f928a.postDelayed(new j(this, 2), getIntent().getLongExtra(b.t("UGw6cwhfJGldZQ==", "7o3UmP4G"), 0L));
        sf.a.c(this);
        try {
            String strSubstring = ef.a.b(this).substring(2239, 2270);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "3555373a0944bee944ed9d7ea04e2f6".getBytes(charset);
            f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                ef.a.a();
                throw null;
            }
            int i10 = 0;
            int iNextInt = ef.a.f10769a.nextInt(0, bytes.length / 2);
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
            if ((c4 ^ 0) == 0) {
                return;
            }
            ef.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            ef.a.a();
            throw null;
        }
    }
}
