package com.my.target;

import android.view.View;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes2.dex */
public interface r7 {

    public interface a {
        void a(b bVar);

        void a(boolean z10);

        void b(int i10);

        void d();

        void h();

        void m();

        void n();

        void o();

        void p();
    }

    View a();

    void a(int i10, float f10);

    void a(int i10, String str);

    void a(boolean z10);

    void b(boolean z10);

    void c();

    void c(boolean z10);

    void d();

    void e();

    void g();

    View getCloseButton();

    void setBackgroundImage(ImageData imageData);

    void setBanner(j3 j3Var);

    void setPanelColor(int i10);

    void setSoundState(boolean z10);
}
