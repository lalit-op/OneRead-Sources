package com.google.android.exoplayer2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.provider.Settings;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.exoplayer2.mediacodec.b f6271b = new com.google.android.exoplayer2.mediacodec.b();

    public m(Context context) {
        this.f6270a = context;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0041  */
    @Override // com.google.android.exoplayer2.g1
    public final d1[] a(Handler handler, d0.b bVar, d0.b bVar2, d0.b bVar3, d0.b bVar4) {
        boolean z10;
        v8.e eVar;
        ArrayList arrayList = new ArrayList();
        com.google.android.exoplayer2.mediacodec.b bVar5 = this.f6271b;
        Context context = this.f6270a;
        arrayList.add(new la.g(context, bVar5, handler, bVar));
        com.google.android.exoplayer2.audio.e.C0056e c0056e = new com.google.android.exoplayer2.audio.e.C0056e();
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i10 = ka.z.f13456a;
        if (i10 >= 17) {
            String str = ka.z.f13458c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (z10 && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            eVar = v8.e.d;
        } else if (i10 >= 29) {
            if (!ka.z.z(context)) {
                if (!(i10 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
                    if (intentRegisterReceiver != null) {
                        eVar = v8.e.f17033c;
                    } else {
                        eVar = v8.e.f17033c;
                    }
                }
            }
            eVar = new v8.e(v8.e.a.a(), 8);
        } else if (intentRegisterReceiver != null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) {
            eVar = v8.e.f17033c;
        } else {
            eVar = new v8.e(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        eVar.getClass();
        c0056e.f5869a = eVar;
        c0056e.f5871c = false;
        c0056e.d = false;
        c0056e.f5872e = 0;
        if (c0056e.f5870b == null) {
            c0056e.f5870b = new com.google.android.exoplayer2.audio.e.g(new AudioProcessor[0]);
        }
        arrayList.add(new com.google.android.exoplayer2.audio.h(this.f6270a, this.f6271b, handler, bVar2, new com.google.android.exoplayer2.audio.e(c0056e)));
        arrayList.add(new y9.l(bVar3, handler.getLooper()));
        arrayList.add(new k9.f(bVar4, handler.getLooper()));
        arrayList.add(new ma.b());
        return (d1[]) arrayList.toArray(new d1[0]);
    }
}
