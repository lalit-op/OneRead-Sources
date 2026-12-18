package va;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzapx;
import com.google.android.gms.internal.ads.zzbby;
import com.google.android.gms.internal.ads.zzbza;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17144a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        p pVar = this.f17144a;
        try {
            pVar.f17156h = (zzapw) pVar.f17152c.get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            zzbza.zzk("", e4);
        }
        pVar.getClass();
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath((String) zzbby.zzd.zze());
        o oVar = pVar.f17153e;
        builder.appendQueryParameter("query", oVar.d);
        builder.appendQueryParameter("pubId", oVar.f17146b);
        builder.appendQueryParameter("mappver", oVar.f17149f);
        TreeMap treeMap = oVar.f17147c;
        for (String str : treeMap.keySet()) {
            builder.appendQueryParameter(str, (String) treeMap.get(str));
        }
        Uri uriBuild = builder.build();
        zzapw zzapwVar = pVar.f17156h;
        if (zzapwVar != null) {
            try {
                uriBuild = zzapwVar.zzb(uriBuild, pVar.d);
            } catch (zzapx e10) {
                zzbza.zzk("Unable to process ad data", e10);
            }
        }
        return alldocumentreader.office.viewer.filereader.utils.d.d(pVar.zzq(), "#", uriBuild.getEncodedQuery());
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        WebView webView = this.f17144a.f17154f;
        if (webView == null || str == null) {
            return;
        }
        webView.loadUrl(str);
    }
}
