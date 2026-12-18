package com.my.target;

import android.annotation.TargetApi;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public interface u8 {

    public interface a {
        void a(WebView webView);

        void a(b bVar);

        void a(b bVar, String str);

        @TargetApi(26)
        void a(i4 i4Var);
    }

    void a();

    void a(int i10);

    void a(l8 l8Var);

    void a(a aVar);

    void a(boolean z10);

    void b();

    void f();

    a1 getView();
}
