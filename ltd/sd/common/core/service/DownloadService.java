package ltd.sd.common.core.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import fd.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tg.e;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14251a = new a();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            Log.e("checkUpdate", "stop.....");
            DownloadService.this.stopSelf();
        }
    }

    public static void a(DownloadService downloadService, Context context) {
        downloadService.getClass();
        try {
            String string = e.f(context).getString("exitadCode", "");
            if (string == null || string.equals("")) {
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                try {
                    String string2 = jSONObject.getString("app_icon");
                    File file = new File(e.e(context) + PackagingURIHelper.FORWARD_SLASH_STRING + b.F(string2));
                    if (file.exists() || d(file, string2) != null) {
                        jSONObject.put("app_icon", file.getAbsolutePath());
                        jSONArray2.put(jSONObject);
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            String string3 = jSONArray2.toString();
            if (string3.equals("")) {
                return;
            }
            e.f(context).edit().putString("exitadCode", string3).apply();
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void b(DownloadService downloadService, Context context) {
        downloadService.getClass();
        try {
            String string = e.f(context).getString("self_ads", "");
            if (string == null || string.equals("")) {
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String strOptString = jSONObject.optString("app_icon", "");
                String strOptString2 = jSONObject.optString("app_cover", "");
                String strOptString3 = jSONObject.optString("package", "");
                boolean z10 = true;
                try {
                    if (!strOptString3.equals("") && !strOptString.equals("")) {
                        File file = new File(e.e(context) + PackagingURIHelper.FORWARD_SLASH_STRING + b.F(strOptString));
                        if (file.exists() || d(file, strOptString) != null) {
                            jSONObject.put("app_icon", file.getAbsolutePath());
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                try {
                    if (!strOptString3.equals("") && !strOptString2.equals("")) {
                        File file2 = new File(e.e(context) + PackagingURIHelper.FORWARD_SLASH_STRING + b.F(strOptString2));
                        if (!file2.exists() && d(file2, strOptString2) == null) {
                            z10 = false;
                        }
                        if (z10) {
                            jSONObject.put("app_cover", file2.getAbsolutePath());
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            e.f(context).edit().putString("self_ads", jSONArray.toString()).apply();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public static void c(DownloadService downloadService, Context context) {
        downloadService.getClass();
        try {
            String string = e.f(context).getString("self_spread", "");
            if (string == null || string.equals("")) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                JSONArray jSONArray2 = new JSONArray();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        String string2 = jSONObject2.getString("bg_img");
                        File file = new File(e.e(context) + PackagingURIHelper.FORWARD_SLASH_STRING + b.F(string2));
                        if (file.exists() || d(file, string2) != null) {
                            jSONObject2.put("bg_img", file.getAbsolutePath());
                        }
                        jSONArray2.put(jSONObject2);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                jSONObject.put(next, jSONArray2);
            }
            e.f(context).edit().putString("self_spread", jSONObject.toString()).apply();
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00af A[Catch: IOException -> 0x00d3, PHI: r7
  0x00af: PHI (r7v10 ??) = (r7v9 ??), (r7v11 ??) binds: [B:49:0x00ad, B:68:0x00d5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {IOException -> 0x00d3, blocks: (B:48:0x00aa, B:50:0x00af, B:64:0x00cf), top: B:85:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8 A[Catch: IOException -> 0x00e4, TRY_LEAVE, TryCatch #9 {IOException -> 0x00e4, blocks: (B:75:0x00e0, B:79:0x00e8), top: B:89:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static String d(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e4;
        Error e10;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setRequestMethod("GET");
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.e("image url", responseCode + PackagingURIHelper.FORWARD_SLASH_STRING + ((String) str));
                    if (responseCode == 200) {
                        if (!file.exists() || file.length() == 0) {
                            file.createNewFile();
                        }
                        str = httpURLConnection.getInputStream();
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i10 = str.read(bArr);
                                    if (i10 == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                                fileOutputStream.flush();
                                String absolutePath = file.getAbsolutePath();
                                try {
                                    fileOutputStream.close();
                                    str.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                return absolutePath;
                            } catch (Error e12) {
                                e10 = e12;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                if (file.exists()) {
                                    file.delete();
                                }
                                e10.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (str != 0) {
                                    str.close();
                                }
                                return null;
                            } catch (Exception e14) {
                                e4 = e14;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (file.exists()) {
                                    file.delete();
                                }
                                e4.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (str != 0) {
                                    str.close();
                                }
                                return null;
                            }
                        } catch (Error e16) {
                            e10 = e16;
                            fileOutputStream = null;
                        } catch (Exception e17) {
                            e4 = e17;
                            fileOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                    if (str != 0) {
                                        str.close();
                                    }
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                    throw th;
                                }
                            } else if (str != 0) {
                                str.close();
                            }
                            throw th;
                        }
                    }
                } catch (Error e19) {
                    e10 = e19;
                    str = 0;
                    fileOutputStream = null;
                } catch (Exception e20) {
                    e4 = e20;
                    str = 0;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    str = 0;
                }
            } catch (IOException e21) {
                e21.printStackTrace();
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
                if (str != 0) {
                    str.close();
                }
            } else if (str != 0) {
                str.close();
            }
            throw th;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        Log.e("checkUpdate", "start.....");
        synchronized (this) {
            new Thread(new xh.a(this, this)).start();
        }
        return super.onStartCommand(intent, i10, i11);
    }
}
