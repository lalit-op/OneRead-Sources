package com.my.target;

import android.annotation.TargetApi;
import com.my.target.ads.MyTargetView;

/* JADX INFO: loaded from: classes2.dex */
public interface a2 {

    public interface a {
        void a();

        @TargetApi(26)
        void a(i4 i4Var);

        void b();

        void c();

        void d();

        void onClick();

        void onLoad();

        void onNoAd(String str);
    }

    void a();

    void a(a aVar);

    void a(MyTargetView.AdSize adSize);

    void b();

    String c();

    float d();

    void destroy();

    void e();

    void f();

    void i();
}
