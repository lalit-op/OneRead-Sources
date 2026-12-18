package alldocumentreader.office.viewer.filereader.viewer.image;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity;
import alldocumentreader.office.viewer.filereader.viewer.data.ViewType;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import androidx.appcompat.widget.image.SubsamplingScaleImageView;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import kotlin.text.i;
import kotlinx.coroutines.a0;
import l.c;
import u6.b;

/* JADX INFO: loaded from: classes.dex */
public final class ImageViewerActivity extends BaseViewerActivity {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SubsamplingScaleImageView f1228i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public a f1229j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f1230k0;

    public static final class a extends b {
        public a() {
        }

        @Override // u6.b, u6.a
        public final void b() {
            ImageViewerActivity imageViewerActivity = ImageViewerActivity.this;
            imageViewerActivity.f1230k0 = false;
            imageViewerActivity.s0();
        }

        @Override // u6.b, u6.a
        public final void e(boolean z10) {
            if (z10) {
                return;
            }
            ImageViewerActivity imageViewerActivity = ImageViewerActivity.this;
            imageViewerActivity.f1230k0 = false;
            imageViewerActivity.s0();
        }
    }

    public ImageViewerActivity() {
        new LinkedHashMap();
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_image_viewer;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a
    public final void K() {
        boolean zB;
        char c4;
        super.K();
        this.f1228i0 = (SubsamplingScaleImageView) findViewById(R.id.fl_container);
        int i10 = 0;
        if (this.B == null) {
            h0(2);
        } else {
            c.f13678s.a(this).b();
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
            }
            if (!zB) {
                Uri uri = this.B;
                if (uri != null && i.W(uri.getScheme(), "content", false)) {
                    fd.b.L(this, a0.f13540b, new ImageViewerActivity$handleFileWhenNoPermission$1(this, null), 2);
                }
            }
            SubsamplingScaleImageView subsamplingScaleImageView = this.f1228i0;
            if (subsamplingScaleImageView != null) {
                Uri uri2 = this.B;
                f.c(uri2);
                subsamplingScaleImageView.setImage(new x0.a(uri2));
            }
            this.f1207y = true;
            this.f1208z = true;
            s0();
        }
        yf.a.c(this);
        try {
            String strSubstring = gg.a.b(this).substring(1620, 1651);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "58d78fd095ea9afb11110bf9767f1c0".getBytes(charset);
            f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                gg.a.a();
                throw null;
            }
            int iNextInt = gg.a.f11640a.nextInt(0, bytes.length / 2);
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
            gg.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            gg.a.a();
            throw null;
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final int Y() {
        return 1;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final int a0() {
        return 1;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final boolean c0() {
        return true;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void f0() {
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void n0(int i10) {
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final boolean o0(boolean z10) {
        String str;
        String str2;
        if (z10) {
            return super.o0(true);
        }
        r6.c.a aVar = r6.c.f15755h;
        if (!aVar.a().i(this)) {
            return false;
        }
        this.f1230k0 = true;
        this.f1229j0 = new a();
        r6.c cVarA = aVar.a();
        a aVar2 = this.f1229j0;
        f.c(aVar2);
        cVarA.a(aVar2);
        aVar.a().j(this);
        String strT = fd.b.t("E2Rz", "qOrDMvci");
        alldocumentreader.office.viewer.filereader.data.a.f369a.getClass();
        if (alldocumentreader.office.viewer.filereader.data.a.d) {
            str = "BWQSZhFsIV9DaCJ3C3M6bAdzaA==";
            str2 = "vQulXv8E";
        } else {
            str = "K2RoZiVsOF9DaCV3DHZYZXc=";
            str2 = "o2J7PTq9";
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, a.i.j(str, str2, "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
        return true;
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity, f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void p0() {
    }

    @Override // alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity
    public final void r0(ViewType viewType) {
        f.f(viewType, fd.b.t("EmkodzB5PWU=", "l4iFuKXC"));
    }

    public final void s0() {
        Handler handler;
        if (this.f1230k0 || !this.f1208z || (handler = this.A) == null || isDestroyed()) {
            return;
        }
        handler.postDelayed(this.Y, 2100L);
    }
}
