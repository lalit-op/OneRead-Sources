package alldocumentreader.office.viewer.filereader;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public class PrintDialogActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f325b = fd.b.t("AnRNcEE6YC9Hdz0uNG9eZzZlWWMfbRljKm8eZDZyEW4eL11pU2wgZx5oPm1s", "PMj92OMC");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f326c = fd.b.t("JW4pcgtpKVBCaSN0EGkrbAln", "IgQyFydJ");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f327a;

    public final class a {
    }

    public final class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            if (fd.b.t("LnQBcAk6di9Hdz0uNG9eZzZlWWMfbRljKm8eZDZyEW4yLxFpG2w2Zx5oPm1s", "3pFuzYHu").equals(str)) {
                webView.loadUrl(fd.b.t("GGEYYRZjKGkgdEJwIWkGdHdpU2wsZ2NzAXQ6chtuREQdYxttAG4uKCByEW4nRAFhX29VLiByKGEQZTpyG25ERB1jG20Abi4oJ2kWZDx3RkFdZEBvKmQdcg1uHkQbYVxvFS4JZRFUI3A1KFEsJGkGZFx3HEEtZD9vDWQ6chtuREQbYQJvAi49ZSRUEXQ/ZUApH3dbbidvOi4lbg5yHWlUUABpAHQhaTtsP2dWZzZ0K29ddFduNyhkLBNpBGQddx5BHGQcbwxkCnI5bgxEOmEEb1QuVWU3RSNjC2QDbhUoGSkp", "djr07FNY"));
                webView.loadUrl(fd.b.t("GGEYYRZjKGkgdEJ3Om4Mb0QuU2QnRTtlKnQ1aUR0Cm4XckYnCGUpczFnHSd/Zh1uUHRbby0oKHYwKQJ3Xm4LbwUuL24BcjVpNFAKaT10LGlSbF1nbW8jUCtzDU1ScxxhFWVGZRN0dGQxdBkpLixIZlJsQWUp", "Dy7oxUU5"));
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith(fd.b.t("GnQacF8vdXooaRZnfWEYcEBwXXRtYyJt", "F5VjqBvs"))) {
                Intent intent = new Intent(fd.b.t("B28gLgNvImdcZWN6LGkkZ0hjOmknbgcuNm5QcjZpUi43QwxO", "JBFuW4Y6"));
                intent.putExtra(fd.b.t("IUMvTjpNFURF", "A4lf35jF"), fd.b.t("I1IxQypEH18dTzxF", "0Cjgh0ot"));
                try {
                    PrintDialogActivity.this.startActivityForResult(intent, 65743);
                    return false;
                } catch (ActivityNotFoundException unused) {
                }
            }
            webView.loadUrl(str);
            return false;
        }
    }

    static {
        fd.b.t("EGEdZVM0", "3vEi0uRe");
        fd.b.t("GnQacF8vdXooaRZnfWEYcEBwXXRtYyJt", "Uv0lGW5b");
        fd.b.t("EXBDZAxhNm83LRdufmMEb0Bl", "xzDSu7fr");
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 65743 && i11 == -1) {
            this.f327a.loadUrl(intent.getStringExtra(fd.b.t("N0MMTjtSCFNlTFQ=", "4jwQQYhA")));
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.print_dialog);
        this.f327a = (WebView) findViewById(R.id.webview);
        getIntent();
        this.f327a.getSettings().setJavaScriptEnabled(true);
        this.f327a.setWebViewClient(new b());
        this.f327a.addJavascriptInterface(new a(), f326c);
        this.f327a.loadUrl(f325b);
    }
}
