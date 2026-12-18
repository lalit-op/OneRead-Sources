package alldocumentreader.office.viewer.filereader.viewer.notsupport;

import a.e;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.c;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.i;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class NotSupportFileActivity extends f8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1232e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f1233c;
    public AppCompatTextView d;

    public static final class a implements c.a {
        public a() {
        }

        @Override // alldocumentreader.office.viewer.filereader.pages.dialog.c.a
        public final void a() {
            NotSupportFileActivity.this.finish();
        }

        @Override // alldocumentreader.office.viewer.filereader.pages.dialog.c.a
        public final void b() {
            NotSupportFileActivity.this.finish();
        }
    }

    static {
        b.t("AXMSZnU=", "RWowhhIP");
    }

    public NotSupportFileActivity() {
        new LinkedHashMap();
        this.f1233c = new Handler(Looper.getMainLooper());
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_not_support_file;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
        this.d = (AppCompatTextView) findViewById(R.id.tv_name);
        findViewById(R.id.iv_close).setOnClickListener(new e(this, 16));
        String stringExtra = getIntent().getStringExtra(b.t("DnMcbBdw", "4ikCqPxQ"));
        if (stringExtra == null) {
            stringExtra = "";
        }
        if ((stringExtra.length() == 0) && (stringExtra = getIntent().getStringExtra(b.t("AXMSdBRmOHM=", "zxCD1ROt"))) == null) {
            stringExtra = "";
        }
        String strA = com.drojian.pdfscanner.baselib.utils.a.a(this, Uri.parse(stringExtra));
        String str = strA != null ? strA : "";
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        }
        this.f1233c.postDelayed(new defpackage.a(this, 6), 2000L);
        a aVar = new a();
        c cVar = new c();
        cVar.f648l0 = aVar;
        i supportFragmentManager = getSupportFragmentManager();
        f.e(supportFragmentManager, b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "wr04SScV"));
        cVar.y0(supportFragmentManager);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f1233c.removeCallbacksAndMessages(null);
    }
}
