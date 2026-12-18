package alldocumentreader.office.viewer.filereader.utils;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzq;
import com.google.android.gms.internal.ads.zzfut;
import java.io.Closeable;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import ya.n0;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static void a(String str, String str2, JSONArray jSONArray) throws JSONException {
        if (str2.equals("am1-") || str2.equals("admob-") || str2.equals("vk-") || str2.equals("in_m-") || str2.equals("ad_m-") || str2.equals("y_-")) {
            JSONArray jSONArray2 = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                String string = jSONArray2.getString(i10);
                if (string.startsWith(str2)) {
                    jSONArray.put(string);
                }
            }
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, Object obj, int i10, int i11) {
        for (Object obj2 : spannableStringBuilder.getSpans(i10, i11, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i10 && spannableStringBuilder.getSpanEnd(obj2) == i11 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i10, i11, 33);
    }

    public static final int c(Activity activity, int i10) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("TnQGaRY+", "VKM6adZC"));
        try {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.actionBarSize});
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i10);
            typedArrayObtainStyledAttributes.recycle();
            return dimensionPixelSize;
        } catch (Throwable unused) {
            return i10;
        }
    }

    public static ArrayList d(byte[] bArr) {
        long j10 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final int e(Context context, int i10) {
        kotlin.jvm.internal.f.f(context, fd.b.t("BXQaaRg+", "Gm9rkLef"));
        return (int) TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static String f(String str) {
        return str.startsWith("ca-app-pub-") ? str : "ca-app-pub-".concat(str);
    }

    public static final void g(RecyclerView recyclerView) {
        kotlin.jvm.internal.f.f(recyclerView, fd.b.t("WHQlaRc+", "h1xnyLN2"));
        recyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(recyclerView.getContext(), alldocumentreader.office.viewer.filereader.R.anim.list_layout_animation));
    }

    public static boolean h(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final void i(boolean z10, Activity activity) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("TnQGaRY+", "2UpSxuyH"));
        try {
            if (z10) {
                Window window = activity.getWindow();
                if (window != null) {
                    window.addFlags(128);
                }
            } else {
                Window window2 = activity.getWindow();
                if (window2 != null) {
                    window2.clearFlags(128);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void j(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    public static long k(ka.q qVar, int i10, int i11) {
        qVar.B(i10);
        if (qVar.f13438c - qVar.f13437b < 5) {
            return -9223372036854775807L;
        }
        int iC = qVar.c();
        if ((8388608 & iC) != 0 || ((2096896 & iC) >> 8) != i11) {
            return -9223372036854775807L;
        }
        if (((iC & 32) != 0) && qVar.r() >= 7 && qVar.f13438c - qVar.f13437b >= 7) {
            if ((qVar.r() & 16) == 16) {
                byte[] bArr = new byte[6];
                qVar.b(0, 6, bArr);
                return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
            }
        }
        return -9223372036854775807L;
    }

    public static void l(Context context) {
        kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "QRfpu0FO"));
        try {
            context.startActivity(new Intent(fd.b.t("BW4pcgtpKS5DZTl0PW4tc0hNF04DRzZfDVAkXytMJF8iSQFFN18MQ3NFHlMLUA9SK0kFUwtPTg==", "JzMgLtjh"), Uri.parse(fd.b.t("GWEEaylnADpRbCZkPGNEbT9uA3IVYVJlNC4EZiBpG2VHdg5lP2UXLlZpJmUhZVBkP3I=", "BGigHe3u"))));
        } catch (Throwable th2) {
            th2.printStackTrace();
            try {
                context.startActivity(new Intent(fd.b.t("E24KcgppPi4jZQx0Om4Pcx1Nc04CRwhfNUwtXwJJLkUhXy9DJkUJUw9QPVIeSTtTek9O", "taDbPoGY")));
            } catch (Throwable th3) {
                fd.b.P(fd.b.t("E3AbdxdtaCA1cgpvISA=", "YLL0ucf7"), th3);
            }
        }
    }

    public static final void m(Closeable closeable) {
        fd.b.t("CnQMaTE+", "d76dBHZf");
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }

    public static final void n(Activity activity, Intent intent) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("WHQlaRc+", "FpfGAjd6"));
        fd.b.t("G24aZQt0", "UcDHjw8S");
        try {
            activity.startActivityForResult(intent, 101);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void o(MediaFormat mediaFormat, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer(d.a(15, "csd-", i10), ByteBuffer.wrap((byte[]) list.get(i10)));
        }
    }

    @SuppressLint({"InlinedApi"})
    public static void p(Activity activity, boolean z10, boolean z11) {
        View decorView;
        int i10;
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "OWdJixwP"));
        if (z10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                activity.getWindow().setAttributes(attributes);
            }
            if (i11 >= 30) {
                activity.getWindow().addFlags(67108864);
                activity.getWindow().addFlags(512);
                WindowInsetsController insetsController = activity.getWindow().getInsetsController();
                if (insetsController != null) {
                    insetsController.setSystemBarsBehavior(2);
                }
                WindowInsetsController insetsController2 = activity.getWindow().getInsetsController();
                if (insetsController2 != null) {
                    insetsController2.hide(WindowInsets.Type.systemBars());
                    return;
                }
                return;
            }
            WindowManager.LayoutParams attributes2 = activity.getWindow().getAttributes();
            attributes2.flags |= 1024;
            activity.getWindow().setAttributes(attributes2);
            activity.getWindow().addFlags(512);
            activity.getWindow().addFlags(67108864);
            decorView = activity.getWindow().getDecorView();
            i10 = 3846;
        } else {
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 28) {
                WindowManager.LayoutParams attributes3 = activity.getWindow().getAttributes();
                attributes3.layoutInDisplayCutoutMode = 0;
                activity.getWindow().setAttributes(attributes3);
            }
            if (i12 >= 30) {
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().clearFlags(512);
                WindowInsetsController insetsController3 = activity.getWindow().getInsetsController();
                if (insetsController3 != null) {
                    insetsController3.setSystemBarsBehavior(1);
                }
                WindowInsetsController insetsController4 = activity.getWindow().getInsetsController();
                if (insetsController4 != null) {
                    insetsController4.show(WindowInsets.Type.systemBars());
                    return;
                }
                return;
            }
            WindowManager.LayoutParams attributes4 = activity.getWindow().getAttributes();
            attributes4.flags &= -1025;
            activity.getWindow().setAttributes(attributes4);
            activity.getWindow().clearFlags(512);
            activity.getWindow().clearFlags(67108864);
            decorView = activity.getWindow().getDecorView();
            i10 = z11 ? 256 : 8464;
        }
        decorView.setSystemUiVisibility(i10);
    }

    public static final void q(androidx.fragment.app.e eVar, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        eVar.startActivity(Intent.createChooser(intent, ""));
    }

    public static final File r(Uri uri) {
        if (!kotlin.jvm.internal.f.a(uri.getScheme(), "file")) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static int s(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    public static void t(Context context) {
        if (zzbyz.zzk(context) && !zzbyz.zzm()) {
            zzfut zzfutVarZzb = new n0(context).zzb();
            zzbza.zzi("Updating ad debug logging enablement.");
            zzbzq.zza(zzfutVarZzb, "AdDebugLogUpdater.updateEnablement");
        }
    }
}
