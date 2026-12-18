package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.base.EntranceCrashHandleActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.view.CountDownProgressView;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.random.Random;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class TestDialogActivity extends f8.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f972i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.permission.b f973c;
    public alldocumentreader.office.viewer.filereader.permission.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.permission.c f974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.main.home.d f975f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f977h = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f976g = new Handler(Looper.getMainLooper());

    public static final class a implements s.d.b {
        @Override // s.d.b
        public final void a() {
        }
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_test_dialog;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
        char c4;
        final int i10 = 0;
        ((LinearLayout) M(R.id.ll_system_dialog)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1011b;

            {
                this.f1011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                TestDialogActivity testDialogActivity = this.f1011b;
                switch (i11) {
                    case 0:
                        int i12 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "xLFca4PP"));
                        if (testDialogActivity.f973c == null) {
                            int i13 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
                            testDialogActivity.f973c = alldocumentreader.office.viewer.filereader.permission.b.a.a(testDialogActivity, new fd.b());
                        }
                        alldocumentreader.office.viewer.filereader.permission.b bVar = testDialogActivity.f973c;
                        if (bVar != null) {
                            bVar.show();
                        }
                        break;
                    case 1:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EWhbc1Iw", "B6e2v9rx"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.file_not_exist));
                        break;
                    default:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "ob6T5Ej1"));
                        testDialogActivity.N(2);
                        break;
                }
            }
        });
        final int i11 = 1;
        ((LinearLayout) M(R.id.ll_system_dialog_2)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.p

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1021b;

            {
                this.f1021b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                TestDialogActivity testDialogActivity = this.f1021b;
                switch (i12) {
                    case 0:
                        int i13 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "Cfsw1hDu"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.unknow_error));
                        break;
                    case 1:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("LGgAcxMw", "nIXi7g7z"));
                        if (testDialogActivity.d == null) {
                            int i15 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                            testDialogActivity.d = alldocumentreader.office.viewer.filereader.permission.a.C0010a.a(testDialogActivity, new rb.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.a aVar = testDialogActivity.d;
                        if (aVar != null) {
                            aVar.show();
                        }
                        break;
                    default:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("Q2hYc0Ew", "cK71ehbd"));
                        testDialogActivity.N(1);
                        break;
                }
            }
        });
        final int i12 = 2;
        ((LinearLayout) M(R.id.ll_system_dialog_3)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1017b;

            {
                this.f1017b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                TestDialogActivity testDialogActivity = this.f1017b;
                switch (i13) {
                    case 0:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "G8Z8JLyQ"));
                        int i15 = s.a.f15898n;
                        s.a.C0191a.a(testDialogActivity, new a0.a()).show();
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgLc2cw", "7XUbCrFR"));
                        String strT = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuKW9t", "JsCen8qa");
                        String string = testDialogActivity.getString(R.string.fb_feedback_email_title, testDialogActivity.getString(R.string.app_name));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYgXxVltIDNdD9pXWdMUmNzEHIkblcuLHAkXyRhC2V/KQ==", "OmnPVkM3"));
                        Intent intent = new Intent(testDialogActivity, (Class<?>) EntranceCrashHandleActivity.class);
                        intent.putExtra("es_e", strT);
                        intent.putExtra("es_es", string);
                        testDialogActivity.startActivity(intent);
                        break;
                    case 2:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "F550HRMC"));
                        if (testDialogActivity.f974e == null) {
                            int i18 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                            testDialogActivity.f974e = alldocumentreader.office.viewer.filereader.permission.c.a.a(testDialogActivity, new a0.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.c cVar = testDialogActivity.f974e;
                        if (cVar != null) {
                            cVar.show();
                        }
                        break;
                    default:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "mMYySAd9"));
                        a.m mVar = new a.m();
                        alldocumentreader.office.viewer.filereader.pages.dialog.c cVar2 = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
                        cVar2.f648l0 = mVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("GnUKcB1yG0ZCYS1tNm5FTTtuFmcVcg==", "Ovizro98"));
                        cVar2.y0(supportFragmentManager);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_home_loading)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1019b;

            {
                this.f1019b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                TestDialogActivity testDialogActivity = this.f1019b;
                switch (i13) {
                    case 0:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("DGgZc14w", "Z7xpzl9l"));
                        alldocumentreader.office.viewer.filereader.pages.dialog.a aVar = new alldocumentreader.office.viewer.filereader.pages.dialog.a();
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "58m7hv0B"));
                        aVar.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "5Jwe4sHd"));
                        fd.b.t("KW8IdC14dA==", "b7JfHPIJ");
                        testDialogActivity.startActivity(new Intent(testDialogActivity, (Class<?>) DebugWPSLoadingActivity.class));
                        break;
                    case 2:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "J59x7dPJ"));
                        int i17 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
                        long jC = alldocumentreader.office.viewer.filereader.data.b.x.a(testDialogActivity).c();
                        alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
                        if (jC > 0) {
                            dVar.f476o0 = jC;
                        }
                        testDialogActivity.f975f = dVar;
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "wY3LfvXl"));
                        dVar.y0(supportFragmentManager2);
                        fd.b.L(testDialogActivity, a0.f13540b, new TestDialogActivity$initView$4$1(testDialogActivity, null), 2);
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "n4M8RhCC"));
                        int i19 = l.b.f13673o;
                        l.b.a.a(testDialogActivity, 0, new a.m()).show();
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_fail_1)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.p

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1021b;

            {
                this.f1021b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                TestDialogActivity testDialogActivity = this.f1021b;
                switch (i13) {
                    case 0:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "Cfsw1hDu"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.unknow_error));
                        break;
                    case 1:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("LGgAcxMw", "nIXi7g7z"));
                        if (testDialogActivity.d == null) {
                            int i16 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                            testDialogActivity.d = alldocumentreader.office.viewer.filereader.permission.a.C0010a.a(testDialogActivity, new rb.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.a aVar = testDialogActivity.d;
                        if (aVar != null) {
                            aVar.show();
                        }
                        break;
                    default:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("Q2hYc0Ew", "cK71ehbd"));
                        testDialogActivity.N(1);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_fail_2)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1011b;

            {
                this.f1011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                TestDialogActivity testDialogActivity = this.f1011b;
                switch (i13) {
                    case 0:
                        int i14 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "xLFca4PP"));
                        if (testDialogActivity.f973c == null) {
                            int i15 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
                            testDialogActivity.f973c = alldocumentreader.office.viewer.filereader.permission.b.a.a(testDialogActivity, new fd.b());
                        }
                        alldocumentreader.office.viewer.filereader.permission.b bVar = testDialogActivity.f973c;
                        if (bVar != null) {
                            bVar.show();
                        }
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EWhbc1Iw", "B6e2v9rx"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.file_not_exist));
                        break;
                    default:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "ob6T5Ej1"));
                        testDialogActivity.N(2);
                        break;
                }
            }
        });
        final int i13 = 3;
        ((LinearLayout) M(R.id.ll_fail_3)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1013b;

            {
                this.f1013b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                TestDialogActivity testDialogActivity = this.f1013b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "OqKlrSU6"));
                        int i16 = androidx.appcompat.app.d.b.f1689m;
                        androidx.appcompat.app.d.b.a.a(testDialogActivity, new rb.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "1CEAa8Ng"));
                        e0.d dVar = new e0.d();
                        dVar.f10475f = fd.b.t("Ti49ZGY=", "8hJdFsrD");
                        int i18 = g.f990s0;
                        a0.b bVar = new a0.b();
                        fd.b.t("AmkhZSlvKWVs", "GJ8CgZcm");
                        fd.b.t("CGk+dAFuKHI=", "xpLLnoNs");
                        g gVar = new g();
                        gVar.f995p0 = dVar;
                        gVar.q0 = bVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "G2dL7VSk"));
                        gVar.y0(supportFragmentManager);
                        break;
                    case 2:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgqc30w", "DzUCYOXH"));
                        Random.Default r10 = Random.Default;
                        long jNextLong = r10.nextLong(100L, 2147483648L);
                        String strL = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong) : a.m.U(testDialogActivity, jNextLong);
                        long jNextLong2 = r10.nextLong(1000L, 209715200L) + jNextLong;
                        String strL2 = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong2) : a.m.U(testDialogActivity, jNextLong2);
                        int i20 = z.f733o0;
                        z zVarA = z.a.a(strL, strL2);
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "rmFEvuRt"));
                        zVarA.y0(supportFragmentManager2);
                        break;
                    default:
                        int i21 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("E2hfc1Mw", "R8g6wy73"));
                        testDialogActivity.N(3);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_fail_4)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1015b;

            {
                this.f1015b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i12;
                TestDialogActivity testDialogActivity = this.f1015b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgmc2Ew", "K3UOEB89"));
                        int i16 = s.b.f15902v0;
                        s.b bVarA = s.b.a.a(100, new fd.b());
                        bVarA.z0(false);
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "vrrXFhEV"));
                        bVarA.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "n20MYQhb"));
                        testDialogActivity.N(5);
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "S5K9WBZ9"));
                        testDialogActivity.N(4);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_unsupport_file)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1017b;

            {
                this.f1017b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                TestDialogActivity testDialogActivity = this.f1017b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "G8Z8JLyQ"));
                        int i16 = s.a.f15898n;
                        s.a.C0191a.a(testDialogActivity, new a0.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgLc2cw", "7XUbCrFR"));
                        String strT = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuKW9t", "JsCen8qa");
                        String string = testDialogActivity.getString(R.string.fb_feedback_email_title, testDialogActivity.getString(R.string.app_name));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYgXxVltIDNdD9pXWdMUmNzEHIkblcuLHAkXyRhC2V/KQ==", "OmnPVkM3"));
                        Intent intent = new Intent(testDialogActivity, (Class<?>) EntranceCrashHandleActivity.class);
                        intent.putExtra("es_e", strT);
                        intent.putExtra("es_es", string);
                        testDialogActivity.startActivity(intent);
                        break;
                    case 2:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "F550HRMC"));
                        if (testDialogActivity.f974e == null) {
                            int i19 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                            testDialogActivity.f974e = alldocumentreader.office.viewer.filereader.permission.c.a.a(testDialogActivity, new a0.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.c cVar = testDialogActivity.f974e;
                        if (cVar != null) {
                            cVar.show();
                        }
                        break;
                    default:
                        int i110 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "mMYySAd9"));
                        a.m mVar = new a.m();
                        alldocumentreader.office.viewer.filereader.pages.dialog.c cVar2 = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
                        cVar2.f648l0 = mVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("GnUKcB1yG0ZCYS1tNm5FTTtuFmcVcg==", "Ovizro98"));
                        cVar2.y0(supportFragmentManager);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_request)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1019b;

            {
                this.f1019b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                TestDialogActivity testDialogActivity = this.f1019b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("DGgZc14w", "Z7xpzl9l"));
                        alldocumentreader.office.viewer.filereader.pages.dialog.a aVar = new alldocumentreader.office.viewer.filereader.pages.dialog.a();
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "58m7hv0B"));
                        aVar.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "5Jwe4sHd"));
                        fd.b.t("KW8IdC14dA==", "b7JfHPIJ");
                        testDialogActivity.startActivity(new Intent(testDialogActivity, (Class<?>) DebugWPSLoadingActivity.class));
                        break;
                    case 2:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "J59x7dPJ"));
                        int i18 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
                        long jC = alldocumentreader.office.viewer.filereader.data.b.x.a(testDialogActivity).c();
                        alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
                        if (jC > 0) {
                            dVar.f476o0 = jC;
                        }
                        testDialogActivity.f975f = dVar;
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "wY3LfvXl"));
                        dVar.y0(supportFragmentManager2);
                        fd.b.L(testDialogActivity, a0.f13540b, new TestDialogActivity$initView$4$1(testDialogActivity, null), 2);
                        break;
                    default:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "n4M8RhCC"));
                        int i110 = l.b.f13673o;
                        l.b.a.a(testDialogActivity, 0, new a.m()).show();
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_sd_permission)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1013b;

            {
                this.f1013b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                TestDialogActivity testDialogActivity = this.f1013b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "OqKlrSU6"));
                        int i16 = androidx.appcompat.app.d.b.f1689m;
                        androidx.appcompat.app.d.b.a.a(testDialogActivity, new rb.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "1CEAa8Ng"));
                        e0.d dVar = new e0.d();
                        dVar.f10475f = fd.b.t("Ti49ZGY=", "8hJdFsrD");
                        int i18 = g.f990s0;
                        a0.b bVar = new a0.b();
                        fd.b.t("AmkhZSlvKWVs", "GJ8CgZcm");
                        fd.b.t("CGk+dAFuKHI=", "xpLLnoNs");
                        g gVar = new g();
                        gVar.f995p0 = dVar;
                        gVar.q0 = bVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "G2dL7VSk"));
                        gVar.y0(supportFragmentManager);
                        break;
                    case 2:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgqc30w", "DzUCYOXH"));
                        Random.Default r10 = Random.Default;
                        long jNextLong = r10.nextLong(100L, 2147483648L);
                        String strL = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong) : a.m.U(testDialogActivity, jNextLong);
                        long jNextLong2 = r10.nextLong(1000L, 209715200L) + jNextLong;
                        String strL2 = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong2) : a.m.U(testDialogActivity, jNextLong2);
                        int i20 = z.f733o0;
                        z zVarA = z.a.a(strL, strL2);
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "rmFEvuRt"));
                        zVarA.y0(supportFragmentManager2);
                        break;
                    default:
                        int i21 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("E2hfc1Mw", "R8g6wy73"));
                        testDialogActivity.N(3);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_go_to_page)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1015b;

            {
                this.f1015b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                TestDialogActivity testDialogActivity = this.f1015b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgmc2Ew", "K3UOEB89"));
                        int i16 = s.b.f15902v0;
                        s.b bVarA = s.b.a.a(100, new fd.b());
                        bVarA.z0(false);
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "vrrXFhEV"));
                        bVarA.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "n20MYQhb"));
                        testDialogActivity.N(5);
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "S5K9WBZ9"));
                        testDialogActivity.N(4);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_dark_mode)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1017b;

            {
                this.f1017b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                TestDialogActivity testDialogActivity = this.f1017b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "G8Z8JLyQ"));
                        int i16 = s.a.f15898n;
                        s.a.C0191a.a(testDialogActivity, new a0.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgLc2cw", "7XUbCrFR"));
                        String strT = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuKW9t", "JsCen8qa");
                        String string = testDialogActivity.getString(R.string.fb_feedback_email_title, testDialogActivity.getString(R.string.app_name));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYgXxVltIDNdD9pXWdMUmNzEHIkblcuLHAkXyRhC2V/KQ==", "OmnPVkM3"));
                        Intent intent = new Intent(testDialogActivity, (Class<?>) EntranceCrashHandleActivity.class);
                        intent.putExtra("es_e", strT);
                        intent.putExtra("es_es", string);
                        testDialogActivity.startActivity(intent);
                        break;
                    case 2:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "F550HRMC"));
                        if (testDialogActivity.f974e == null) {
                            int i19 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                            testDialogActivity.f974e = alldocumentreader.office.viewer.filereader.permission.c.a.a(testDialogActivity, new a0.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.c cVar = testDialogActivity.f974e;
                        if (cVar != null) {
                            cVar.show();
                        }
                        break;
                    default:
                        int i110 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "mMYySAd9"));
                        a.m mVar = new a.m();
                        alldocumentreader.office.viewer.filereader.pages.dialog.c cVar2 = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
                        cVar2.f648l0 = mVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("GnUKcB1yG0ZCYS1tNm5FTTtuFmcVcg==", "Ovizro98"));
                        cVar2.y0(supportFragmentManager);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_favorite_error)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1019b;

            {
                this.f1019b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                TestDialogActivity testDialogActivity = this.f1019b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("DGgZc14w", "Z7xpzl9l"));
                        alldocumentreader.office.viewer.filereader.pages.dialog.a aVar = new alldocumentreader.office.viewer.filereader.pages.dialog.a();
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "58m7hv0B"));
                        aVar.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "5Jwe4sHd"));
                        fd.b.t("KW8IdC14dA==", "b7JfHPIJ");
                        testDialogActivity.startActivity(new Intent(testDialogActivity, (Class<?>) DebugWPSLoadingActivity.class));
                        break;
                    case 2:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "J59x7dPJ"));
                        int i18 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
                        long jC = alldocumentreader.office.viewer.filereader.data.b.x.a(testDialogActivity).c();
                        alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
                        if (jC > 0) {
                            dVar.f476o0 = jC;
                        }
                        testDialogActivity.f975f = dVar;
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "wY3LfvXl"));
                        dVar.y0(supportFragmentManager2);
                        fd.b.L(testDialogActivity, a0.f13540b, new TestDialogActivity$initView$4$1(testDialogActivity, null), 2);
                        break;
                    default:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "n4M8RhCC"));
                        int i110 = l.b.f13673o;
                        l.b.a.a(testDialogActivity, 0, new a.m()).show();
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_unknow_error)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.p

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1021b;

            {
                this.f1021b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                TestDialogActivity testDialogActivity = this.f1021b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "Cfsw1hDu"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.unknow_error));
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("LGgAcxMw", "nIXi7g7z"));
                        if (testDialogActivity.d == null) {
                            int i17 = alldocumentreader.office.viewer.filereader.permission.a.f914l;
                            testDialogActivity.d = alldocumentreader.office.viewer.filereader.permission.a.C0010a.a(testDialogActivity, new rb.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.a aVar = testDialogActivity.d;
                        if (aVar != null) {
                            aVar.show();
                        }
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("Q2hYc0Ew", "cK71ehbd"));
                        testDialogActivity.N(1);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_file_not_exist)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1011b;

            {
                this.f1011b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                TestDialogActivity testDialogActivity = this.f1011b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "xLFca4PP"));
                        if (testDialogActivity.f973c == null) {
                            int i16 = alldocumentreader.office.viewer.filereader.permission.b.f916m;
                            testDialogActivity.f973c = alldocumentreader.office.viewer.filereader.permission.b.a.a(testDialogActivity, new fd.b());
                        }
                        alldocumentreader.office.viewer.filereader.permission.b bVar = testDialogActivity.f973c;
                        if (bVar != null) {
                            bVar.show();
                        }
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EWhbc1Iw", "B6e2v9rx"));
                        n.l.g(testDialogActivity, testDialogActivity.getString(R.string.file_not_exist));
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "ob6T5Ej1"));
                        testDialogActivity.N(2);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_rename)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1013b;

            {
                this.f1013b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                TestDialogActivity testDialogActivity = this.f1013b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "OqKlrSU6"));
                        int i16 = androidx.appcompat.app.d.b.f1689m;
                        androidx.appcompat.app.d.b.a.a(testDialogActivity, new rb.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "1CEAa8Ng"));
                        e0.d dVar = new e0.d();
                        dVar.f10475f = fd.b.t("Ti49ZGY=", "8hJdFsrD");
                        int i18 = g.f990s0;
                        a0.b bVar = new a0.b();
                        fd.b.t("AmkhZSlvKWVs", "GJ8CgZcm");
                        fd.b.t("CGk+dAFuKHI=", "xpLLnoNs");
                        g gVar = new g();
                        gVar.f995p0 = dVar;
                        gVar.q0 = bVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "G2dL7VSk"));
                        gVar.y0(supportFragmentManager);
                        break;
                    case 2:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgqc30w", "DzUCYOXH"));
                        Random.Default r10 = Random.Default;
                        long jNextLong = r10.nextLong(100L, 2147483648L);
                        String strL = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong) : a.m.U(testDialogActivity, jNextLong);
                        long jNextLong2 = r10.nextLong(1000L, 209715200L) + jNextLong;
                        String strL2 = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong2) : a.m.U(testDialogActivity, jNextLong2);
                        int i20 = z.f733o0;
                        z zVarA = z.a.a(strL, strL2);
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "rmFEvuRt"));
                        zVarA.y0(supportFragmentManager2);
                        break;
                    default:
                        int i21 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("E2hfc1Mw", "R8g6wy73"));
                        testDialogActivity.N(3);
                        break;
                }
            }
        });
        ((LinearLayout) M(R.id.ll_print_error)).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1015b;

            {
                this.f1015b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                TestDialogActivity testDialogActivity = this.f1015b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgmc2Ew", "K3UOEB89"));
                        int i16 = s.b.f15902v0;
                        s.b bVarA = s.b.a.a(100, new fd.b());
                        bVarA.z0(false);
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "vrrXFhEV"));
                        bVarA.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "n20MYQhb"));
                        testDialogActivity.N(5);
                        break;
                    default:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "S5K9WBZ9"));
                        testDialogActivity.N(4);
                        break;
                }
            }
        });
        findViewById(R.id.ll_apk_error).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1017b;

            {
                this.f1017b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                TestDialogActivity testDialogActivity = this.f1017b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "G8Z8JLyQ"));
                        int i16 = s.a.f15898n;
                        s.a.C0191a.a(testDialogActivity, new a0.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgLc2cw", "7XUbCrFR"));
                        String strT = fd.b.t("E2wCcgBhPmUiZh1lN2IJY1hAVW0iaSEuKW9t", "JsCen8qa");
                        String string = testDialogActivity.getString(R.string.fb_feedback_email_title, testDialogActivity.getString(R.string.app_name));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGYgXxVltIDNdD9pXWdMUmNzEHIkblcuLHAkXyRhC2V/KQ==", "OmnPVkM3"));
                        Intent intent = new Intent(testDialogActivity, (Class<?>) EntranceCrashHandleActivity.class);
                        intent.putExtra("es_e", strT);
                        intent.putExtra("es_es", string);
                        testDialogActivity.startActivity(intent);
                        break;
                    case 2:
                        int i18 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "F550HRMC"));
                        if (testDialogActivity.f974e == null) {
                            int i19 = alldocumentreader.office.viewer.filereader.permission.c.f919m;
                            testDialogActivity.f974e = alldocumentreader.office.viewer.filereader.permission.c.a.a(testDialogActivity, new a0.a());
                        }
                        alldocumentreader.office.viewer.filereader.permission.c cVar = testDialogActivity.f974e;
                        if (cVar != null) {
                            cVar.show();
                        }
                        break;
                    default:
                        int i110 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "mMYySAd9"));
                        a.m mVar = new a.m();
                        alldocumentreader.office.viewer.filereader.pages.dialog.c cVar2 = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
                        cVar2.f648l0 = mVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("GnUKcB1yG0ZCYS1tNm5FTTtuFmcVcg==", "Ovizro98"));
                        cVar2.y0(supportFragmentManager);
                        break;
                }
            }
        });
        findViewById(R.id.ll_wps_loading).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1019b;

            {
                this.f1019b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                TestDialogActivity testDialogActivity = this.f1019b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("DGgZc14w", "Z7xpzl9l"));
                        alldocumentreader.office.viewer.filereader.pages.dialog.a aVar = new alldocumentreader.office.viewer.filereader.pages.dialog.a();
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "58m7hv0B"));
                        aVar.y0(supportFragmentManager);
                        break;
                    case 1:
                        int i16 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "5Jwe4sHd"));
                        fd.b.t("KW8IdC14dA==", "b7JfHPIJ");
                        testDialogActivity.startActivity(new Intent(testDialogActivity, (Class<?>) DebugWPSLoadingActivity.class));
                        break;
                    case 2:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "J59x7dPJ"));
                        int i18 = alldocumentreader.office.viewer.filereader.main.home.d.q0;
                        long jC = alldocumentreader.office.viewer.filereader.data.b.x.a(testDialogActivity).c();
                        alldocumentreader.office.viewer.filereader.main.home.d dVar = new alldocumentreader.office.viewer.filereader.main.home.d();
                        if (jC > 0) {
                            dVar.f476o0 = jC;
                        }
                        testDialogActivity.f975f = dVar;
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "wY3LfvXl"));
                        dVar.y0(supportFragmentManager2);
                        fd.b.L(testDialogActivity, a0.f13540b, new TestDialogActivity$initView$4$1(testDialogActivity, null), 2);
                        break;
                    default:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("EGgkc0Aw", "n4M8RhCC"));
                        int i110 = l.b.f13673o;
                        l.b.a.a(testDialogActivity, 0, new a.m()).show();
                        break;
                }
            }
        });
        findViewById(R.id.ll_demands_collect).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.e(2, this, new Ref$IntRef()));
        findViewById(R.id.ll_storage_not_enough).setOnClickListener(new View.OnClickListener(this) { // from class: alldocumentreader.office.viewer.filereader.utils.debug.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ TestDialogActivity f1013b;

            {
                this.f1013b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i12;
                TestDialogActivity testDialogActivity = this.f1013b;
                switch (i14) {
                    case 0:
                        int i15 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "OqKlrSU6"));
                        int i16 = androidx.appcompat.app.d.b.f1689m;
                        androidx.appcompat.app.d.b.a.a(testDialogActivity, new rb.a()).show();
                        break;
                    case 1:
                        int i17 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("BmgHc0Ew", "1CEAa8Ng"));
                        e0.d dVar = new e0.d();
                        dVar.f10475f = fd.b.t("Ti49ZGY=", "8hJdFsrD");
                        int i18 = g.f990s0;
                        a0.b bVar = new a0.b();
                        fd.b.t("AmkhZSlvKWVs", "GJ8CgZcm");
                        fd.b.t("CGk+dAFuKHI=", "xpLLnoNs");
                        g gVar = new g();
                        gVar.f995p0 = dVar;
                        gVar.q0 = bVar;
                        androidx.fragment.app.i supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "G2dL7VSk"));
                        gVar.y0(supportFragmentManager);
                        break;
                    case 2:
                        int i19 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("IWgqc30w", "DzUCYOXH"));
                        Random.Default r10 = Random.Default;
                        long jNextLong = r10.nextLong(100L, 2147483648L);
                        String strL = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong) : a.m.U(testDialogActivity, jNextLong);
                        long jNextLong2 = r10.nextLong(1000L, 209715200L) + jNextLong;
                        String strL2 = a0.b.m(testDialogActivity) ? a.m.L(testDialogActivity, jNextLong2) : a.m.U(testDialogActivity, jNextLong2);
                        int i20 = z.f733o0;
                        z zVarA = z.a.a(strL, strL2);
                        androidx.fragment.app.i supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "rmFEvuRt"));
                        zVarA.y0(supportFragmentManager2);
                        break;
                    default:
                        int i21 = TestDialogActivity.f972i;
                        kotlin.jvm.internal.f.f(testDialogActivity, fd.b.t("E2hfc1Mw", "R8g6wy73"));
                        testDialogActivity.N(3);
                        break;
                }
            }
        });
        final View viewFindViewById = findViewById(R.id.recoverStateContainer);
        final View viewFindViewById2 = findViewById(R.id.recover_success_layout);
        final AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_recover_content);
        final CountDownProgressView countDownProgressView = (CountDownProgressView) findViewById(R.id.count_down_progress_view);
        final AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.iv_recover_close);
        final AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.tv_show);
        final View viewFindViewById3 = findViewById(R.id.recover_state_layout);
        final View viewFindViewById4 = findViewById(R.id.progress_view);
        final AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.tv_recover_state);
        final a.b bVar = new a.b(i12, viewFindViewById, viewFindViewById3);
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        findViewById(R.id.ll_recover_success).setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final View view2 = viewFindViewById;
                final View view3 = viewFindViewById2;
                int i14 = TestDialogActivity.f972i;
                String strT = fd.b.t("VnMbYwZlKXMTbw1udA==", "LuQcew06");
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                kotlin.jvm.internal.f.f(ref$IntRef2, strT);
                String strT2 = fd.b.t("BmgHc0Ew", "31BPWT0y");
                final TestDialogActivity testDialogActivity = this;
                kotlin.jvm.internal.f.f(testDialogActivity, strT2);
                String strT3 = fd.b.t("VmgHZABTLmEkZS5pNnc=", "epOvB5GJ");
                Runnable runnable = bVar;
                kotlin.jvm.internal.f.f(runnable, strT3);
                int i15 = ref$IntRef2.element + 1;
                ref$IntRef2.element = i15;
                int i16 = (i15 % 2) + 1;
                final ArrayList arrayList = new ArrayList();
                for (int i17 = 0; i17 < i16; i17++) {
                    e0.d dVar = new e0.d();
                    String str = fd.b.t("BmUddEVmM2w1IA==", "hSwNiHA5") + i17 + fd.b.t("XHAKZg==", "tJ5Qt4Oe");
                    kotlin.jvm.internal.f.f(str, "<set-?>");
                    dVar.f10475f = str;
                    arrayList.add(dVar);
                }
                testDialogActivity.f976g.removeCallbacks(runnable);
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view4 = viewFindViewById3;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                String string = arrayList.size() == 1 ? testDialogActivity.getString(R.string.all_reader1_restored_x_file_gpt, ((e0.d) arrayList.get(0)).f10475f) : testDialogActivity.getString(R.string.all_reader1_restored_x_files_gpt, String.valueOf(arrayList.size()));
                kotlin.jvm.internal.f.e(string, fd.b.t("DWZtKAJpIWV9byllOHNkcw96MyB/PVMxqYDkdFxTMHINbiooTSlHIBAgbSB0IGogRiB2fQ==", "KL2OKB3D"));
                AppCompatTextView appCompatTextView4 = appCompatTextView;
                if (appCompatTextView4 != null) {
                    a.m.u0(appCompatTextView4, string);
                }
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                CountDownProgressView countDownProgressView2 = countDownProgressView;
                if (countDownProgressView2 != null) {
                    countDownProgressView2.a(new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity$initRecoverCompleteDialog$showRecoverSuccessDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // lh.a
                        public /* bridge */ /* synthetic */ eh.d invoke() {
                            invoke2();
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (ref$BooleanRef.element) {
                                return;
                            }
                            View view5 = view2;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            View view6 = view3;
                            if (view6 == null) {
                                return;
                            }
                            view6.setVisibility(8);
                        }
                    });
                }
                AppCompatImageView appCompatImageView2 = appCompatImageView;
                if (appCompatImageView2 != null) {
                    a.m.r(appCompatImageView2, 600L, new lh.l<AppCompatImageView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity$initRecoverCompleteDialog$showRecoverSuccessDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(AppCompatImageView appCompatImageView3) {
                            invoke2(appCompatImageView3);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(AppCompatImageView appCompatImageView3) {
                            kotlin.jvm.internal.f.f(appCompatImageView3, fd.b.t("G3Q=", "NTSL0QcU"));
                            ref$BooleanRef.element = true;
                            View view5 = view2;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            View view6 = view3;
                            if (view6 == null) {
                                return;
                            }
                            view6.setVisibility(8);
                        }
                    });
                }
                String string2 = testDialogActivity.getString(arrayList.size() == 1 ? R.string.action_open : R.string.check_period);
                kotlin.jvm.internal.f.e(string2, fd.b.t("MWZsKC5pFmV9by5lP3MfczN6EiBNPRYxpIDNZSVrJ3A9ciVvLClwIBAgaiBzIBEgeiBXfQ==", "4NXLHzhW"));
                AppCompatTextView appCompatTextView5 = appCompatTextView2;
                if (appCompatTextView5 != null) {
                    appCompatTextView5.setText(string2.concat(fd.b.t("Uj4=", "MCr659ix")));
                }
                if (appCompatTextView5 != null) {
                    a.m.r(appCompatTextView5, 600L, new lh.l<AppCompatTextView, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity$initRecoverCompleteDialog$showRecoverSuccessDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(AppCompatTextView appCompatTextView6) {
                            invoke2(appCompatTextView6);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(AppCompatTextView appCompatTextView6) {
                            TestDialogActivity testDialogActivity2;
                            String str2;
                            String str3;
                            kotlin.jvm.internal.f.f(appCompatTextView6, fd.b.t("H3Q=", "HPvLsU9B"));
                            ref$BooleanRef.element = true;
                            View view5 = view2;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            View view6 = view3;
                            if (view6 != null) {
                                view6.setVisibility(8);
                            }
                            if (arrayList.size() == 1) {
                                testDialogActivity2 = testDialogActivity;
                                str2 = "IXBcbnlmEWxl";
                                str3 = "hGN9YxmF";
                            } else {
                                testDialogActivity2 = testDialogActivity;
                                str2 = "K3BUbktmGGxVICZpIHQ=";
                                str3 = "WCD1kqhh";
                            }
                            n.l.g(testDialogActivity2, fd.b.t(str2, str3));
                        }
                    });
                }
            }
        });
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        findViewById(R.id.ll_recover_fail).setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14;
                int i15 = TestDialogActivity.f972i;
                String strT = fd.b.t("Z3MZYQ5lEW9FbnQ=", "2NCmzRoH");
                Ref$IntRef ref$IntRef3 = ref$IntRef2;
                kotlin.jvm.internal.f.f(ref$IntRef3, strT);
                String strT2 = fd.b.t("BmgHc0Ew", "MSV9lmZF");
                TestDialogActivity testDialogActivity = this;
                kotlin.jvm.internal.f.f(testDialogActivity, strT2);
                String strT3 = fd.b.t("YWg8ZB9TI2FEZRxpNnc=", "HtEUzWL3");
                Runnable runnable = bVar;
                kotlin.jvm.internal.f.f(runnable, strT3);
                int i16 = ref$IntRef3.element + 1;
                ref$IntRef3.element = i16;
                boolean z10 = i16 % 2 == 0;
                Handler handler = testDialogActivity.f976g;
                handler.removeCallbacks(runnable);
                View view2 = viewFindViewById;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = viewFindViewById3;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = viewFindViewById2;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                View view5 = viewFindViewById4;
                AppCompatTextView appCompatTextView4 = appCompatTextView3;
                if (z10) {
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    if (appCompatTextView4 != null) {
                        i14 = R.string.restoring;
                        appCompatTextView4.setText(testDialogActivity.getString(i14));
                    }
                } else {
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    if (appCompatTextView4 != null) {
                        i14 = R.string.restore_failed;
                        appCompatTextView4.setText(testDialogActivity.getString(i14));
                    }
                }
                handler.postDelayed(runnable, 3000L);
            }
        });
        findViewById(R.id.ll_recycle_fail).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.b(3, new Ref$IntRef(), this));
        try {
            char c10 = 16;
            String strSubstring = gf.a.b(this).substring(16, 47);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "a00302010202141eb0e01f4e7fdde75".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = gf.a.f11639a.nextInt(0, bytes.length / 2);
                int i14 = 0;
                while (true) {
                    if (i14 > iNextInt) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes[i14] != bytes2[i14]) {
                            c4 = 16;
                            break;
                        }
                        i14++;
                    }
                }
                if ((c4 ^ 0) != 0) {
                    gf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                gf.a.a();
                throw null;
            }
            try {
                String strSubstring2 = uf.a.b(this).substring(859, 890);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "41ab5597b70ec9ac2a2ae25f6debbed".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    uf.a.a();
                    throw null;
                }
                int iNextInt2 = uf.a.f16773a.nextInt(0, bytes3.length / 2);
                int i15 = 0;
                while (true) {
                    if (i15 > iNextInt2) {
                        c10 = 0;
                        break;
                    } else if (bytes3[i15] != bytes4[i15]) {
                        break;
                    } else {
                        i15++;
                    }
                }
                if ((c10 ^ 0) == 0) {
                    return;
                }
                uf.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                uf.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            gf.a.a();
            throw null;
        }
    }

    public final View M(int i10) {
        LinkedHashMap linkedHashMap = this.f977h;
        View view = (View) linkedHashMap.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById == null) {
            return null;
        }
        linkedHashMap.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    public final void N(int i10) {
        int i11 = s.d.f15912o0;
        s.d dVarA = s.d.a.a(i10, new a());
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "MTeDnUwN"));
        dVarA.y0(supportFragmentManager);
    }
}
