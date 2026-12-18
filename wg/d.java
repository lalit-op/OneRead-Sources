package wg;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;
import tg.e;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static d f18657g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18658a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18659b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18660c = 21;
    public int d = 30;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18661e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18662f = -1;

    public static synchronized d b() {
        if (f18657g == null) {
            f18657g = new d();
        }
        return f18657g;
    }

    public final boolean a() {
        String strB = "";
        try {
            try {
                strB = tg.d.a().b("ad_voice_config", "");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            if (!TextUtils.isEmpty(strB)) {
                JSONObject jSONObject = new JSONObject(strB);
                if (jSONObject.optInt("isOpen", 1) != 1) {
                    return false;
                }
                this.f18659b = jSONObject.optInt("dayStartTime", 9);
                this.f18660c = jSONObject.optInt("dayEndTime", 21);
                this.d = jSONObject.optInt("dayVoice", 30);
                this.f18661e = jSONObject.optInt("nightVoice", 10);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return true;
    }

    public final void c(Context context) {
        if (a()) {
            if (e.b(0, context, null, "isMuted") == 1) {
                return;
            }
            try {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager.isMusicActive()) {
                    return;
                }
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                fd.b.C().getClass();
                fd.b.O("MaxVolume:" + streamMaxVolume + " CurrentVolume:" + streamVolume);
                int i10 = Calendar.getInstance().get(11);
                int i11 = (int) ((streamMaxVolume * ((i10 < this.f18659b || i10 >= this.f18660c) ? this.f18661e : this.d)) / 100.0f);
                if (streamVolume > i11) {
                    this.f18658a = streamVolume;
                    this.f18662f = i11;
                    audioManager.setStreamVolume(3, i11, 0);
                    fd.b bVarC = fd.b.C();
                    String str = "Reduce audio volume to " + this.f18662f;
                    bVarC.getClass();
                    fd.b.O(str);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public final void d(Context context) {
        if (a()) {
            try {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                int streamVolume = audioManager.getStreamVolume(3);
                int i10 = this.f18658a;
                if (i10 != -1 && i10 != streamVolume && this.f18662f == streamVolume) {
                    audioManager.setStreamVolume(3, i10, 0);
                    fd.b bVarC = fd.b.C();
                    String str = "Resume audio volume to " + this.f18658a;
                    bVarC.getClass();
                    fd.b.O(str);
                }
                this.f18658a = -1;
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }
}
