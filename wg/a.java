package wg;

import a.m;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.google.ads.ADRequestList;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import tg.e;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f18651a = {"loc", "tzo", "lan", "suc", "ron", "ven", "pve", "apm", "density", "manu", "extends"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18653c;

    public a(Context context) {
        this.f18653c = "app_name";
        this.f18652b = context;
        this.f18653c = context.getPackageName();
    }

    public final String a(int i10, String str) {
        String[] strArr = this.f18651a;
        JSONObject jSONObject = new JSONObject();
        Context context = this.f18652b;
        int i11 = e.f(context).getInt("request_version", 2);
        try {
            jSONObject.put(strArr[0], Locale.getDefault().getCountry());
            String strReplace = new SimpleDateFormat("Z", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis()));
            if (strReplace.startsWith("-")) {
                strReplace = strReplace.replace("-", ADRequestList.ORDER_NULL);
            } else if (strReplace.startsWith("+")) {
                strReplace = strReplace.replace("+", "p");
            }
            jSONObject.put(strArr[1], strReplace);
            jSONObject.put(strArr[2], Locale.getDefault().getLanguage());
            jSONObject.put(strArr[3], 0);
            jSONObject.put(strArr[4], str);
            jSONObject.put(strArr[5], i10);
            jSONObject.put(strArr[6], Build.VERSION.SDK_INT);
            jSONObject.put(strArr[7], this.f18653c);
            jSONObject.put(strArr[8], context.getResources().getDisplayMetrics().density);
            if (i11 == 3) {
                jSONObject.put(strArr[9], (Build.MANUFACTURER + "").toLowerCase());
                jSONObject.put(strArr[10], e.f(context).getString("extends_request_data", ""));
            }
        } catch (JSONException e4) {
            e4.printStackTrace();
        }
        String string = jSONObject.toString();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("version=" + i11);
        stringBuffer.append("&data=");
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[Catch: IOException -> 0x010d, PHI: r1 r3
  0x00d5: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v10 java.lang.String), (r1v12 java.lang.String), (r1v12 java.lang.String) binds: [B:66:0x0114, B:54:0x00f9, B:34:0x00d0, B:35:0x00d2] A[DONT_GENERATE, DONT_INLINE]
  0x00d5: PHI (r3v7 javax.net.ssl.HttpsURLConnection) = 
  (r3v6 javax.net.ssl.HttpsURLConnection)
  (r3v8 javax.net.ssl.HttpsURLConnection)
  (r3v11 javax.net.ssl.HttpsURLConnection)
  (r3v11 javax.net.ssl.HttpsURLConnection)
 binds: [B:66:0x0114, B:54:0x00f9, B:34:0x00d0, B:35:0x00d2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {IOException -> 0x010d, blocks: (B:51:0x00ee, B:53:0x00f6, B:36:0x00d5, B:61:0x0106, B:65:0x0111, B:33:0x00ca, B:35:0x00d2), top: B:83:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee A[Catch: IOException -> 0x010d, TRY_ENTER, TryCatch #2 {IOException -> 0x010d, blocks: (B:51:0x00ee, B:53:0x00f6, B:36:0x00d5, B:61:0x0106, B:65:0x0111, B:33:0x00ca, B:35:0x00d2), top: B:83:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6 A[Catch: IOException -> 0x010d, TRY_LEAVE, TryCatch #2 {IOException -> 0x010d, blocks: (B:51:0x00ee, B:53:0x00f6, B:36:0x00d5, B:61:0x0106, B:65:0x0111, B:33:0x00ca, B:35:0x00d2), top: B:83:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106 A[Catch: IOException -> 0x010d, TRY_ENTER, TryCatch #2 {IOException -> 0x010d, blocks: (B:51:0x00ee, B:53:0x00f6, B:36:0x00d5, B:61:0x0106, B:65:0x0111, B:33:0x00ca, B:35:0x00d2), top: B:83:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0111 A[Catch: IOException -> 0x010d, TRY_LEAVE, TryCatch #2 {IOException -> 0x010d, blocks: (B:51:0x00ee, B:53:0x00f6, B:36:0x00d5, B:61:0x0106, B:65:0x0111, B:33:0x00ca, B:35:0x00d2), top: B:83:0x0005 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x011c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:285), block:B:71:0x011c */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final String b() {
        OutputStream outputStream;
        ?? r3;
        Throwable th2;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream2;
        Exception e4;
        InputStreamReader inputStreamReader;
        Error e10;
        InputStreamReader inputStreamReader2;
        Context context = this.f18652b;
        String string = "";
        OutputStream outputStream3 = null;
        InputStreamReader inputStreamReader3 = null;
        OutputStream outputStream4 = null;
        outputStream3 = null;
        try {
            try {
                try {
                    httpsURLConnection = (HttpsURLConnection) new URL(e.f(context).getString("server_url", "")).openConnection();
                    try {
                        httpsURLConnection.setDoOutput(true);
                        httpsURLConnection.setDoInput(true);
                        httpsURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                        httpsURLConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                        httpsURLConnection.setRequestMethod("POST");
                        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpsURLConnection.setRequestProperty("Charset", "utf-8");
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        String strA = a(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode, displayMetrics.widthPixels + "X" + displayMetrics.heightPixels);
                        if (strA != null) {
                            outputStream2 = httpsURLConnection.getOutputStream();
                            try {
                                outputStream2.write(strA.getBytes());
                                if (200 == httpsURLConnection.getResponseCode()) {
                                    inputStreamReader = new InputStreamReader(httpsURLConnection.getInputStream());
                                    try {
                                        char[] cArr = new char[8192];
                                        StringBuffer stringBuffer = new StringBuffer();
                                        while (true) {
                                            int i10 = inputStreamReader.read(cArr);
                                            if (i10 == -1) {
                                                break;
                                            }
                                            stringBuffer.append(cArr, 0, i10);
                                        }
                                        string = stringBuffer.toString();
                                        if (m.x) {
                                            Log.e("result", string);
                                        }
                                        inputStreamReader3 = inputStreamReader;
                                    } catch (Error e11) {
                                        e10 = e11;
                                        e10.printStackTrace();
                                        if (outputStream2 != null) {
                                            outputStream2.flush();
                                            outputStream2.close();
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (httpsURLConnection != null) {
                                        }
                                        return string;
                                    } catch (Exception e12) {
                                        e4 = e12;
                                        e4.printStackTrace();
                                        if (outputStream2 != null) {
                                            outputStream2.flush();
                                            outputStream2.close();
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (httpsURLConnection != null) {
                                        }
                                        return string;
                                    }
                                }
                                inputStreamReader2 = inputStreamReader3;
                                outputStream4 = outputStream2;
                            } catch (Error e13) {
                                e10 = e13;
                                inputStreamReader = null;
                            } catch (Exception e14) {
                                e4 = e14;
                                inputStreamReader = null;
                            } catch (Throwable th3) {
                                th2 = th3;
                                r3 = 0;
                                outputStream3 = outputStream2;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.flush();
                                        outputStream3.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                        throw th2;
                                    }
                                }
                                if (r3 != 0) {
                                    r3.close();
                                }
                                if (httpsURLConnection == null) {
                                    throw th2;
                                }
                                httpsURLConnection.disconnect();
                                throw th2;
                            }
                        } else {
                            inputStreamReader2 = null;
                        }
                        if (outputStream4 != null) {
                            outputStream4.flush();
                            outputStream4.close();
                        }
                        if (inputStreamReader2 != null) {
                            inputStreamReader2.close();
                        }
                    } catch (Error e16) {
                        e = e16;
                        outputStream2 = null;
                        e10 = e;
                        inputStreamReader = null;
                        e10.printStackTrace();
                        if (outputStream2 != null) {
                            outputStream2.flush();
                            outputStream2.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        return string;
                    } catch (Exception e17) {
                        e = e17;
                        outputStream2 = null;
                        e4 = e;
                        inputStreamReader = null;
                        e4.printStackTrace();
                        if (outputStream2 != null) {
                            outputStream2.flush();
                            outputStream2.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        return string;
                    } catch (Throwable th4) {
                        th2 = th4;
                        r3 = 0;
                    }
                } catch (Error e18) {
                    e = e18;
                    httpsURLConnection = null;
                } catch (Exception e19) {
                    e = e19;
                    httpsURLConnection = null;
                } catch (Throwable th5) {
                    th2 = th5;
                    r3 = 0;
                    httpsURLConnection = null;
                }
                httpsURLConnection.disconnect();
            } catch (IOException e20) {
                e20.printStackTrace();
            }
            return string;
        } catch (Throwable th6) {
            outputStream3 = outputStream;
            r3 = context;
            th2 = th6;
        }
    }
}
