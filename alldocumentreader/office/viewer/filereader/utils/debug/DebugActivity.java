package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.random.XorWowRandom;

/* JADX INFO: loaded from: classes.dex */
public final class DebugActivity extends f8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f959c = 0;

    public DebugActivity() {
        new LinkedHashMap();
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_debug;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
        char c4;
        final View viewFindViewById = findViewById(R.id.ll_debug_content);
        if (viewFindViewById != null) {
            j.f998e.a(this);
            viewFindViewById.setAlpha(0.2f);
        }
        SwitchCompat switchCompat = (SwitchCompat) findViewById(R.id.sc_is_open_debug);
        int i10 = 0;
        if (switchCompat != null) {
            j.f998e.a(this);
            switchCompat.setChecked(false);
        }
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    int i11 = DebugActivity.f959c;
                    String strT = fd.b.t("BmgHc0Ew", "ctmVbng0");
                    DebugActivity debugActivity = this.f978a;
                    kotlin.jvm.internal.f.f(debugActivity, strT);
                    com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(j.f998e.a(debugActivity).f1007a), j.f999f, z10);
                    View view = viewFindViewById;
                    if (view == null) {
                        return;
                    }
                    view.setAlpha(z10 ? 1.0f : 0.2f);
                }
            });
        }
        SwitchCompat switchCompat2 = (SwitchCompat) findViewById(R.id.sc_one);
        if (switchCompat2 != null) {
            switchCompat2.setChecked(j.f998e.a(this).f1009c);
        }
        if (switchCompat2 != null) {
            switchCompat2.setOnCheckedChangeListener(new b(this, 0));
        }
        SwitchCompat switchCompat3 = (SwitchCompat) findViewById(R.id.sc_two);
        if (switchCompat3 != null) {
            switchCompat3.setChecked(j.f998e.a(this).a());
        }
        if (switchCompat3 != null) {
            switchCompat3.setOnCheckedChangeListener(new c(this, 0));
        }
        findViewById(R.id.ll_debug_business).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.m(2, switchCompat, this));
        findViewById(R.id.ll_ad).setOnClickListener(new a.g(this, 14));
        findViewById(R.id.ll_dialog).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 11));
        findViewById(R.id.ll_upload).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 10));
        XorWowRandom xorWowRandom = eg.a.f10770a;
        try {
            String strSubstring = eg.a.b(this).substring(454, 485);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "0a43616c69666f726e6961311630140".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) == 0) {
                int iNextInt = eg.a.f10770a.nextInt(0, bytes.length / 2);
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
                    eg.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                eg.a.a();
                throw null;
            }
            yf.a.c(this);
        } catch (Exception e4) {
            e4.printStackTrace();
            eg.a.a();
            throw null;
        }
    }
}
