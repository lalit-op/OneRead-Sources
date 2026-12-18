package ve;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.common.internal.l;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static String a(nd.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            md.a aVar2 = (md.a) j.b(aVar.a(), TimeUnit.MILLISECONDS);
            if (aVar2.a() != null) {
                Log.w("StorageUtil", "Error getting App Check token; using placeholder token instead. Error: " + aVar2.a());
            }
            return aVar2.b();
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            Log.e("StorageUtil", "Unexpected error getting App Check token: " + e4);
            return null;
        }
    }

    public static void b(pd.a aVar) {
        if (aVar != null) {
            try {
                ((od.a) j.b(aVar.a(), TimeUnit.MILLISECONDS)).getClass();
            } catch (InterruptedException | ExecutionException | TimeoutException e4) {
                Log.e("StorageUtil", "error getting token " + e4);
                return;
            }
        }
        if (TextUtils.isEmpty(null)) {
            Log.w("StorageUtil", "no auth token for request");
        }
    }

    public static Uri c(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = we.a.f18633j;
        String strReplace = "";
        if (str.toLowerCase().startsWith("gs://")) {
            String strU = rb.a.U(str.substring(5));
            if (!TextUtils.isEmpty(strU)) {
                String strEncode = Uri.encode(strU);
                l.h(strEncode);
                strReplace = strEncode.replace("%2F", PackagingURIHelper.FORWARD_SLASH_STRING);
            }
            return Uri.parse("gs://" + strReplace);
        }
        Uri uri2 = Uri.parse(str);
        String scheme = uri2.getScheme();
        if (scheme == null || !(k.a(scheme.toLowerCase(), "http") || k.a(scheme.toLowerCase(), "https"))) {
            Log.w("StorageUtil", "FirebaseStorage is unable to support the scheme:" + scheme);
            throw new IllegalArgumentException("Uri scheme");
        }
        int iIndexOf = uri2.getAuthority().toLowerCase().indexOf(uri.getAuthority());
        String encodedPath = uri2.getEncodedPath();
        l.h(encodedPath);
        String strReplace2 = encodedPath.replace("%2F", PackagingURIHelper.FORWARD_SLASH_STRING);
        if (iIndexOf == 0 && strReplace2.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING)) {
            int iIndexOf2 = strReplace2.indexOf("/b/", 0);
            int i10 = iIndexOf2 + 3;
            int iIndexOf3 = strReplace2.indexOf(PackagingURIHelper.FORWARD_SLASH_STRING, i10);
            int iIndexOf4 = strReplace2.indexOf("/o/", 0);
            if (iIndexOf2 == -1 || iIndexOf3 == -1) {
                Log.w("StorageUtil", "Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
                throw new IllegalArgumentException("Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
            }
            strSubstring = strReplace2.substring(i10, iIndexOf3);
            strReplace2 = iIndexOf4 != -1 ? strReplace2.substring(iIndexOf4 + 3) : "";
        } else {
            if (iIndexOf <= 1) {
                Log.w("StorageUtil", "Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
                throw new IllegalArgumentException("Firebase Storage URLs must point to an object in your Storage Bucket. Please obtain a URL using the Firebase Console or getDownloadUrl().");
            }
            strSubstring = uri2.getAuthority().substring(0, iIndexOf - 1);
        }
        l.f("No bucket specified", strSubstring);
        return new Uri.Builder().scheme("gs").authority(strSubstring).encodedPath(strReplace2).build();
    }
}
