package b;

import alldocumentreader.office.viewer.filereader.base.EntranceCrashHandleActivity;
import android.content.Intent;
import android.os.Bundle;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends f8.a {
    public a() {
        new LinkedHashMap();
    }

    public abstract void M();

    public abstract String N();

    @Override // f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
        } catch (Throwable unused) {
            LogFileHelper.e(this, fd.b.t("MGEdZUVlNHQiYRZjNiAYYVRlEm8tQz9lFnQLIAVyO3MaIQ==", "wnfZgSBU"));
            M();
            String emailSubject = N();
            kotlin.jvm.internal.f.f(emailSubject, "emailSubject");
            Intent intent = new Intent(this, (Class<?>) EntranceCrashHandleActivity.class);
            intent.putExtra("es_e", "allreaderfeedback@gmail.com");
            intent.putExtra("es_es", emailSubject);
            startActivity(intent);
            finish();
        }
    }
}
