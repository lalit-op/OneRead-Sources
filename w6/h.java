package w6;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17549b = fd.b.t("B28gLgVuKXJfaSkuImUkZA9uZw==", "rELljiXi");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ah.a f17550a;

    static {
        fd.b.t("EW8DLg11O3c1aVZhI3AFYUFrV3Q=", "yGbWGVb5");
        fd.b.t("B28gLgVtLHpfbmN2MW4veg9h", "cI21zoFv");
        fd.b.t("B28gLgtwPW8ebSxyP2V0", "x4EZtbRD");
        fd.b.t("IW8GLlViAy5RcDpzJ29DZQ==", "OUBk7hmj");
        fd.b.t("B28gLhdlLi5RbilyO2kuLgdwJi4xYR5zHW5WYRxwcw==", "Dbceh1lO");
        fd.b.t("IW8vLhNpWG9daWRtMnJaZXQ=", "f3BBk986");
    }

    public h(Context context) {
        boolean z10;
        this.f17550a = null;
        ah.a aVar = new ah.a();
        this.f17550a = aVar;
        try {
            String lowerCase = context.getResources().getConfiguration().locale.getLanguage().toLowerCase();
            z10 = lowerCase.equals(fd.b.t("BXI=", "Fn1uAdif")) || lowerCase.equals(fd.b.t("G3c=", "K6g0JwWg")) || lowerCase.equals(fd.b.t("AmE=", "BF2BZP1K")) || lowerCase.equals(fd.b.t("B3I=", "i0NYknWR"));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        aVar.f274a = z10;
        this.f17550a.f275b = (context.getApplicationInfo().flags & 4194304) == 4194304;
        ah.a aVar2 = this.f17550a;
        aVar2.f277e = false;
        aVar2.f276c = false;
        aVar2.f278f = fd.b.t("K3QGcBU6Sy9AbCt5fWdebz1sEi4Tb1svNXQEciMvGXAzc11kA3QFaVxzdWk3PQ==", "77CrfdLx") + context.getPackageName();
        ah.a aVar3 = this.f17550a;
        aVar3.f279g = f17549b;
        aVar3.d = context.getResources().getString(R.string.lib_rate_dialog_tip);
    }

    public static void a(Context context, ah.a aVar) {
        try {
            Intent intent = new Intent(fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiVJMFc=", "BhK2uJ3r"), Uri.parse(aVar.f278f));
            if (!TextUtils.isEmpty(aVar.f279g)) {
                intent.setPackage(aVar.f279g);
            }
            context.startActivity(intent);
        } catch (Exception e4) {
            e4.printStackTrace();
            try {
                Intent intent2 = new Intent(fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiVJKlc=", "nfe4oKoz"), Uri.parse(aVar.f278f));
                intent2.setFlags(268435456);
                context.startActivity(intent2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
