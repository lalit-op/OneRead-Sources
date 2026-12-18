package h;

import android.app.Activity;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f11690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f11691c;

    public /* synthetic */ l(AppCompatEditText appCompatEditText, Activity activity, int i10) {
        this.f11689a = i10;
        this.f11690b = appCompatEditText;
        this.f11691c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11689a;
        Activity activity = this.f11691c;
        EditText editText = this.f11690b;
        boolean z10 = true;
        switch (i10) {
            case 0:
                kotlin.jvm.internal.f.f(activity, fd.b.t("E2EldAd2AHR5", "7P7Fnif7"));
                try {
                    editText.setFocusable(true);
                    editText.setFocusableInTouchMode(true);
                    editText.requestFocus();
                    if (activity.getResources().getConfiguration().orientation == 1) {
                        Object systemService = activity.getSystemService(fd.b.t("G24edRFfN2UkaBdk", "u0aPiSKr"));
                        if (systemService instanceof InputMethodManager) {
                            ((InputMethodManager) systemService).showSoftInput(editText, 0);
                        }
                    }
                    if (editText.getText() != null) {
                        if (editText.getText().toString().length() <= 0) {
                            z10 = false;
                        }
                        if (z10) {
                            editText.setSelection(editText.getText().toString().length());
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                break;
            default:
                kotlin.jvm.internal.f.f(activity, "$activity");
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                if (activity.getResources().getConfiguration().orientation == 1) {
                    Object systemService2 = activity.getSystemService("input_method");
                    if (systemService2 instanceof InputMethodManager) {
                        ((InputMethodManager) systemService2).showSoftInput(editText, 0);
                    }
                }
                if (editText.getText() != null) {
                    if (editText.getText().toString().length() > 0) {
                        editText.setSelection(0, editText.getText().length());
                    }
                }
                break;
        }
    }
}
