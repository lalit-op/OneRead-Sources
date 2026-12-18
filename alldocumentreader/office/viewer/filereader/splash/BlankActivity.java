package alldocumentreader.office.viewer.filereader.splash;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import fd.b;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class BlankActivity extends Activity {
    public BlankActivity() {
        new LinkedHashMap();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b.t("EW8AdAB4dA==", "hqcL0zal");
        startActivity(new Intent(this, (Class<?>) SplashActivity.class));
        finish();
    }
}
