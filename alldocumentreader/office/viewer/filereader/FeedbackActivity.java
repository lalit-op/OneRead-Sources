package alldocumentreader.office.viewer.filereader;

import a.m;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import g0.b;
import g0.c;
import i0.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import kotlin.text.i;

/* JADX INFO: loaded from: classes.dex */
public class FeedbackActivity extends b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Boolean f299w;
    public final a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f295y = fd.b.t("AXMSZmU=", "CegMWT6W");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f296z = fd.b.t("AXMScGE=", "Pz31UkGj");
    public static final String A = fd.b.t("F3MCX3I=", "ViJ26aeD");
    public static final String B = fd.b.t("F3MxZnI=", "AHlYHm0W");
    public static final String C = fd.b.t("AWISZmQ=", "21sBxVTK");
    public static final String D = fd.b.t("HGlpZlRwcw==", "qmy69nQ8");

    public FeedbackActivity() {
        new LinkedHashMap();
        this.f297u = "";
        this.f298v = "";
        a aVar = new a();
        aVar.f12258a = 4;
        aVar.f12259b = false;
        aVar.f12260c = true;
        this.x = aVar;
    }

    @Override // g0.b
    public final void N() {
        Uri uriForFile;
        Exception e4;
        Uri uri = null;
        File file = null;
        try {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(getPackageManager()) != null) {
                try {
                    File fileCreateTempFile = File.createTempFile("IMG", ".jpg", getFilesDir());
                    uriForFile = Build.VERSION.SDK_INT >= 24 ? FileProvider.getUriForFile(this, this.f298v, fileCreateTempFile) : Uri.fromFile(fileCreateTempFile);
                    file = fileCreateTempFile;
                } catch (IOException unused) {
                    uriForFile = null;
                }
                if (file != null) {
                    try {
                        intent.putExtra("output", FileProvider.getUriForFile(this, this.f298v, file));
                        try {
                            startActivityForResult(intent, 1001);
                        } catch (ActivityNotFoundException e10) {
                            m.j0(e10);
                        }
                    } catch (Exception e11) {
                        e4 = e11;
                        m.j0(e4);
                    }
                }
                uri = uriForFile;
            }
        } catch (Exception e12) {
            uriForFile = null;
            e4 = e12;
        }
        this.f11405r = uri;
    }

    @Override // g0.b
    public final String O() {
        return this.f298v;
    }

    @Override // g0.b
    public final a P() {
        return this.x;
    }

    @Override // g0.b
    public final void Q(String str, ArrayList arrayList, ArrayList arrayList2) {
        c.a aVar = c.f11409b;
        c cVar = c.f11410c;
        if (cVar == null) {
            synchronized (aVar) {
                cVar = c.f11410c;
                if (cVar == null) {
                    cVar = new c();
                    c.f11410c = cVar;
                }
            }
        }
        k0.a aVar2 = cVar.f11411a;
        if (aVar2 != null) {
            aVar2.a(6);
        }
        String strConcat = str.concat("\n\n");
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i0.b bVar = (i0.b) it.next();
                StringBuilder sbH = a.a.h(strConcat);
                sbH.append(fd.b.t("blQsZzo=", "IgbhXkBG"));
                sbH.append(bVar.f12261a);
                strConcat = sbH.toString();
            }
        }
        String str2 = strConcat;
        ArrayList arrayList3 = new ArrayList();
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(FileProvider.getUriForFile(this, this.f298v, new File((String) it2.next())));
            }
        }
        String str3 = this.f297u;
        String string = getString(R.string.fb_feedback_email_title, getString(R.string.app_name));
        f.e(string, fd.b.t("EmU+UxhyMG5XKBguIHRDaTRnWWYSX1BlpIDNdDRpFmddUmRzGHIwblcuK3AjX19hN2VeKQ==", "v7uJlY4B"));
        rb.a.f0(this, str3, string, str2, "", arrayList3);
        setResult(-1);
        finish();
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onCreate(Bundle bundle) {
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(A);
        String stringExtra = getIntent().getStringExtra(f295y);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f297u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(f296z);
        this.f298v = stringExtra2 != null ? stringExtra2 : "";
        this.f11406s = getIntent().getIntExtra(B, 0);
        this.f299w = Boolean.valueOf(getIntent().getBooleanExtra(C, false));
        this.x.f12258a = getIntent().getIntExtra(D, 4);
        Boolean bool = this.f299w;
        if (bool != null && bool.booleanValue()) {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-8193));
        }
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            throw new RuntimeException(fd.b.t("P2UIcyJuaExZcz4gPnVCdHpiEiADZUIh", "txmiMHP8"));
        }
        if (i.Y(this.f297u)) {
            throw new RuntimeException(fd.b.t("NEUrRCdBGUsPRTVBGkxIbUZzRiAhZW1zVnQh", "3BGMaikr"));
        }
        if (i.Y(this.f298v)) {
            throw new RuntimeException(fd.b.t("BlImVghEDlJvQR9UG09jSQ5ZV20Fc0IgJGVLcyN0IQ==", "7AViAKze"));
        }
        for (String str : stringArrayListExtra) {
            ArrayList<i0.b> arrayList = this.d;
            f.e(str, fd.b.t("G3Q=", "uCK4a23e"));
            arrayList.add(new i0.b(str));
        }
        super.onCreate(bundle);
    }
}
