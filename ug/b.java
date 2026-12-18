package ug;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.LottieView;
import mg.g;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0206b f16779b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            if (bVar.isShowing()) {
                InterfaceC0206b interfaceC0206b = bVar.f16779b;
                if (interfaceC0206b != null) {
                    g gVar = (g) interfaceC0206b;
                    gVar.f14583c.h(gVar.f14581a, gVar.f14582b);
                }
                bVar.getClass();
                new Handler(Looper.getMainLooper()).postDelayed(new c(bVar), 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: ug.b$b, reason: collision with other inner class name */
    public interface InterfaceC0206b {
    }

    public b(Context context, int i10) {
        super(context, R.style.Ad_FullLoading_Dialog);
        this.f16778a = 1000;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.f16778a = i10;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final synchronized void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ad_full_loading_layout);
        LottieView lottieView = (LottieView) findViewById(R.id.ad_full_loading_view);
        if (lottieView != null) {
            lottieView.setLottiePath("ad_full_loading.json");
            lottieView.setVisibility(0);
            try {
                lottieView.f2077a.setVisibility(0);
                lottieView.f2077a.setEnabled(true);
                lottieView.f2077a.setProgress(0.0f);
                lottieView.f2077a.f();
            } catch (Exception e4) {
                lottieView.setVisibility(8);
                e4.printStackTrace();
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new a(), this.f16778a);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        try {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().setLayout(-1, -1);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
    }
}
