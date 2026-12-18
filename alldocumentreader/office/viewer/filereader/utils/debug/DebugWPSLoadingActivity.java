package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class DebugWPSLoadingActivity extends f8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f968c;
    public ConstraintLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FakeLoadingProgressBar f969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AppCompatTextView f970f;

    public static final class a implements FakeLoadingProgressBar.a {
        public a() {
        }

        @Override // alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar.a
        public final void a(int i10) {
            boolean z10 = 80 <= i10 && i10 < 100;
            DebugWPSLoadingActivity debugWPSLoadingActivity = DebugWPSLoadingActivity.this;
            if (z10) {
                AppCompatTextView appCompatTextView = debugWPSLoadingActivity.f970f;
                if (appCompatTextView == null) {
                    return;
                }
                appCompatTextView.setText(debugWPSLoadingActivity.getResources().getString(R.string.reader_a_few_seconds));
                return;
            }
            if (i10 == 100) {
                ConstraintLayout constraintLayout = debugWPSLoadingActivity.d;
                if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
                    debugWPSLoadingActivity.finish();
                }
            }
        }
    }

    public DebugWPSLoadingActivity() {
        new LinkedHashMap();
        this.f968c = 10000L;
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_debug_wps_loading;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
        char c4;
        char c10;
        this.d = (ConstraintLayout) findViewById(R.id.cl_loading);
        this.f969e = (FakeLoadingProgressBar) findViewById(R.id.loading_progress_bar);
        this.f970f = (AppCompatTextView) findViewById(R.id.tv_loading);
        FakeLoadingProgressBar fakeLoadingProgressBar = this.f969e;
        if (fakeLoadingProgressBar != null) {
            fakeLoadingProgressBar.setOnProgressListener(new a());
        }
        FakeLoadingProgressBar fakeLoadingProgressBar2 = this.f969e;
        if (fakeLoadingProgressBar2 != null) {
            fakeLoadingProgressBar2.b(0);
        }
        FakeLoadingProgressBar fakeLoadingProgressBar3 = this.f969e;
        if (fakeLoadingProgressBar3 != null) {
            fakeLoadingProgressBar3.setPlanTime(this.f968c);
        }
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        DebugWPSLoadingActivity$initView$2 debugWPSLoadingActivity$initView$2 = new DebugWPSLoadingActivity$initView$2(this, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, debugWPSLoadingActivity$initView$2) : new z0(coroutineContextA, true);
        coroutineStart.invoke(debugWPSLoadingActivity$initView$2, s0Var, s0Var);
        try {
            String strSubstring = jf.a.b(this).substring(2396, 2427);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "0a13dd9472405021b93e977aacdd85f".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = jf.a.f13179a.nextInt(0, bytes.length / 2);
                int i10 = 0;
                while (true) {
                    if (i10 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i10] != bytes2[i10]) {
                            c10 = 16;
                            break;
                        }
                        i10++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    jf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                jf.a.a();
                throw null;
            }
            try {
                String strSubstring2 = zf.a.b(this).substring(1975, 2006);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "7f82157384739f67ecaa1b6fbafefde".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    zf.a.a();
                    throw null;
                }
                int iNextInt2 = zf.a.f19956a.nextInt(0, bytes3.length / 2);
                int i11 = 0;
                while (true) {
                    if (i11 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i11] != bytes4[i11]) {
                            c4 = 16;
                            break;
                        }
                        i11++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                zf.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                zf.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            jf.a.a();
            throw null;
        }
    }
}
