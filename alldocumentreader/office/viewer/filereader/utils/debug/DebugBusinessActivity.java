package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.R;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.SwitchCompat;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class DebugBusinessActivity extends f8.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f960k = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SwitchCompat f961c;
    public SwitchCompat d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SwitchCompat f963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SwitchCompat f964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatEditText f965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AppCompatEditText f966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AppCompatEditText f967j;

    public DebugBusinessActivity() {
        new LinkedHashMap();
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_business_debug;
    }

    @Override // f8.a
    public final void J() {
    }

    @Override // f8.a
    public final void K() {
        char c4;
        this.f961c = (SwitchCompat) findViewById(R.id.switchOpenNavigateView);
        this.d = (SwitchCompat) findViewById(R.id.switchShowNavigateView);
        this.f962e = (LinearLayout) findViewById(R.id.showPageViewLayout);
        SwitchCompat switchCompat = this.f961c;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new b(this, 1));
        }
        SwitchCompat switchCompat2 = this.d;
        if (switchCompat2 != null) {
            switchCompat2.setOnCheckedChangeListener(new c(this, 1));
        }
        SwitchCompat switchCompat3 = (SwitchCompat) findViewById(R.id.switchFreezeSplash);
        this.f963f = switchCompat3;
        if (switchCompat3 != null) {
            switchCompat3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    int i10 = DebugBusinessActivity.f960k;
                    String strT = fd.b.t("GWgec14w", "2lmwzt7v");
                    DebugBusinessActivity debugBusinessActivity = this.f984a;
                    kotlin.jvm.internal.f.f(debugBusinessActivity, strT);
                    j.f998e.a(debugBusinessActivity).d = z10;
                }
            });
        }
        SwitchCompat switchCompat4 = (SwitchCompat) findViewById(R.id.switchEditGuide);
        this.f964g = switchCompat4;
        if (switchCompat4 != null) {
            switchCompat4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: alldocumentreader.office.viewer.filereader.utils.debug.e
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    int i10 = DebugBusinessActivity.f960k;
                    String strT = fd.b.t("BmgHc0Ew", "QiosSihT");
                    DebugBusinessActivity debugBusinessActivity = this.f985a;
                    kotlin.jvm.internal.f.f(debugBusinessActivity, strT);
                    com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(j.f998e.a(debugBusinessActivity).f1007a), j.f1002i, z10);
                }
            });
        }
        this.f965h = (AppCompatEditText) findViewById(R.id.mock_scan_time_tv);
        AppCompatButton appCompatButton = (AppCompatButton) findViewById(R.id.bt_mock_scan_time);
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 12));
        }
        this.f966i = (AppCompatEditText) findViewById(R.id.mock_search_start_tv);
        AppCompatButton appCompatButton2 = (AppCompatButton) findViewById(R.id.bt_mock_search_start);
        if (appCompatButton2 != null) {
            appCompatButton2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 11));
        }
        this.f967j = (AppCompatEditText) findViewById(R.id.mock_search_dismiss_tv);
        AppCompatButton appCompatButton3 = (AppCompatButton) findViewById(R.id.bt_mock_search_dismiss);
        if (appCompatButton3 != null) {
            appCompatButton3.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 13));
        }
        j.a aVar = j.f998e;
        aVar.getClass();
        byte b10 = j.f1006m != null ? (byte) -1 : (byte) 1;
        int i10 = 0;
        if (b10 == 0) {
            SwitchCompat switchCompat5 = this.f961c;
            if (switchCompat5 != null) {
                switchCompat5.setChecked(false);
            }
            LinearLayout linearLayout = this.f962e;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        } else if (b10 == 1) {
            SwitchCompat switchCompat6 = this.f961c;
            if (switchCompat6 != null) {
                switchCompat6.setChecked(true);
            }
            LinearLayout linearLayout2 = this.f962e;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            SwitchCompat switchCompat7 = this.d;
            if (switchCompat7 != null) {
                switchCompat7.setChecked(false);
            }
        } else if (b10 == 2) {
            SwitchCompat switchCompat8 = this.f961c;
            if (switchCompat8 != null) {
                switchCompat8.setChecked(true);
            }
            LinearLayout linearLayout3 = this.f962e;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            SwitchCompat switchCompat9 = this.d;
            if (switchCompat9 != null) {
                switchCompat9.setChecked(true);
            }
        }
        SwitchCompat switchCompat10 = this.f963f;
        if (switchCompat10 != null) {
            switchCompat10.setChecked(aVar.a(this).d);
        }
        SwitchCompat switchCompat11 = this.f964g;
        if (switchCompat11 != null) {
            aVar.a(this);
            switchCompat11.setChecked(false);
        }
        AppCompatEditText appCompatEditText = this.f965h;
        if (appCompatEditText != null) {
            aVar.a(this);
            appCompatEditText.setText(String.valueOf(0));
        }
        AppCompatEditText appCompatEditText2 = this.f966i;
        if (appCompatEditText2 != null) {
            aVar.a(this);
            appCompatEditText2.setText(String.valueOf(200L));
        }
        AppCompatEditText appCompatEditText3 = this.f967j;
        if (appCompatEditText3 != null) {
            aVar.a(this);
            appCompatEditText3.setText(String.valueOf(500L));
        }
        sf.a.c(this);
        try {
            String strSubstring = dg.a.b(this).substring(1359, 1390);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "96e6e4a52f81d764750e40810582c33".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                dg.a.a();
                throw null;
            }
            int iNextInt = dg.a.f10412a.nextInt(0, bytes.length / 2);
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
            dg.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            dg.a.a();
            throw null;
        }
    }

    public final void M() {
        SwitchCompat switchCompat = this.f961c;
        int i10 = 1;
        boolean z10 = switchCompat != null && switchCompat.isChecked();
        SwitchCompat switchCompat2 = this.d;
        boolean z11 = switchCompat2 != null && switchCompat2.isChecked();
        j jVarA = j.f998e.a(this);
        if (!z10) {
            i10 = 0;
        } else if (z11) {
            i10 = 2;
        }
        com.drojian.pdfscanner.baselib.utils.d.f5680b.a(jVarA.f1007a).f(i10, j.f1001h, false);
    }
}
