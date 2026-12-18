package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.my.target.ads.Reward;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import va.q;
import wa.s;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpz extends zzbqf {
    static final Set zza;
    private String zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private final Object zzj;
    private final zzcei zzk;
    private final Activity zzl;
    private zzcfx zzm;
    private ImageView zzn;
    private LinearLayout zzo;
    private final zzbqg zzp;
    private PopupWindow zzq;
    private RelativeLayout zzr;
    private ViewGroup zzs;

    static {
        t3.d dVar = new t3.d(7);
        Collections.addAll(dVar, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        zza = Collections.unmodifiableSet(dVar);
    }

    public zzbpz(zzcei zzceiVar, zzbqg zzbqgVar) {
        super(zzceiVar, "resize");
        this.zzb = "top-right";
        this.zzc = true;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = -1;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = -1;
        this.zzj = new Object();
        this.zzk = zzceiVar;
        this.zzl = zzceiVar.zzi();
        this.zzp = zzbqgVar;
    }

    public final void zza(boolean z10) {
        synchronized (this.zzj) {
            PopupWindow popupWindow = this.zzq;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.zzr.removeView((View) this.zzk);
                ViewGroup viewGroup = this.zzs;
                if (viewGroup != null) {
                    viewGroup.removeView(this.zzn);
                    this.zzs.addView((View) this.zzk);
                    this.zzk.zzag(this.zzm);
                }
                if (z10) {
                    zzk(Reward.DEFAULT);
                    zzbqg zzbqgVar = this.zzp;
                    if (zzbqgVar != null) {
                        zzbqgVar.zzb();
                    }
                }
                this.zzq = null;
                this.zzr = null;
                this.zzs = null;
                this.zzo = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:130:0x026a A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:9:0x0014, B:11:0x001c, B:12:0x0021, B:14:0x0023, B:16:0x002f, B:17:0x0034, B:19:0x0036, B:21:0x003e, B:23:0x004c, B:26:0x0062, B:28:0x0070, B:29:0x0082, B:31:0x0090, B:32:0x00a2, B:34:0x00b0, B:35:0x00c2, B:37:0x00d0, B:38:0x00de, B:40:0x00ec, B:41:0x00ee, B:43:0x00f2, B:45:0x00f6, B:47:0x00fe, B:50:0x0106, B:54:0x012e, B:61:0x013c, B:130:0x026a, B:131:0x026f, B:133:0x0271, B:135:0x0291, B:137:0x0295, B:139:0x02a2, B:141:0x02de, B:173:0x0397, B:174:0x039a, B:181:0x03bc, B:182:0x03d4, B:183:0x03f3, B:185:0x03fb, B:186:0x0402, B:187:0x0428, B:190:0x042b, B:192:0x044b, B:193:0x0460, B:175:0x039e, B:176:0x03a2, B:177:0x03a6, B:178:0x03ac, B:179:0x03b2, B:180:0x03b6, B:140:0x02db, B:195:0x0462, B:196:0x0467, B:62:0x0141, B:64:0x0145, B:92:0x0198, B:93:0x01a2, B:102:0x01f3, B:104:0x01f6, B:106:0x01fb, B:108:0x0200, B:111:0x0206, B:94:0x01a5, B:95:0x01af, B:98:0x01c6, B:96:0x01b2, B:97:0x01be, B:99:0x01cb, B:100:0x01de, B:101:0x01eb, B:112:0x021a, B:120:0x0246, B:126:0x0256, B:123:0x024c, B:125:0x0254, B:116:0x023c, B:118:0x0242, B:198:0x0469, B:199:0x046e, B:201:0x0470, B:202:0x0475, B:204:0x0477, B:205:0x047c), top: B:211:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0271 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:9:0x0014, B:11:0x001c, B:12:0x0021, B:14:0x0023, B:16:0x002f, B:17:0x0034, B:19:0x0036, B:21:0x003e, B:23:0x004c, B:26:0x0062, B:28:0x0070, B:29:0x0082, B:31:0x0090, B:32:0x00a2, B:34:0x00b0, B:35:0x00c2, B:37:0x00d0, B:38:0x00de, B:40:0x00ec, B:41:0x00ee, B:43:0x00f2, B:45:0x00f6, B:47:0x00fe, B:50:0x0106, B:54:0x012e, B:61:0x013c, B:130:0x026a, B:131:0x026f, B:133:0x0271, B:135:0x0291, B:137:0x0295, B:139:0x02a2, B:141:0x02de, B:173:0x0397, B:174:0x039a, B:181:0x03bc, B:182:0x03d4, B:183:0x03f3, B:185:0x03fb, B:186:0x0402, B:187:0x0428, B:190:0x042b, B:192:0x044b, B:193:0x0460, B:175:0x039e, B:176:0x03a2, B:177:0x03a6, B:178:0x03ac, B:179:0x03b2, B:180:0x03b6, B:140:0x02db, B:195:0x0462, B:196:0x0467, B:62:0x0141, B:64:0x0145, B:92:0x0198, B:93:0x01a2, B:102:0x01f3, B:104:0x01f6, B:106:0x01fb, B:108:0x0200, B:111:0x0206, B:94:0x01a5, B:95:0x01af, B:98:0x01c6, B:96:0x01b2, B:97:0x01be, B:99:0x01cb, B:100:0x01de, B:101:0x01eb, B:112:0x021a, B:120:0x0246, B:126:0x0256, B:123:0x024c, B:125:0x0254, B:116:0x023c, B:118:0x0242, B:198:0x0469, B:199:0x046e, B:201:0x0470, B:202:0x0475, B:204:0x0477, B:205:0x047c), top: B:211:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0381  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fb A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:9:0x0014, B:11:0x001c, B:12:0x0021, B:14:0x0023, B:16:0x002f, B:17:0x0034, B:19:0x0036, B:21:0x003e, B:23:0x004c, B:26:0x0062, B:28:0x0070, B:29:0x0082, B:31:0x0090, B:32:0x00a2, B:34:0x00b0, B:35:0x00c2, B:37:0x00d0, B:38:0x00de, B:40:0x00ec, B:41:0x00ee, B:43:0x00f2, B:45:0x00f6, B:47:0x00fe, B:50:0x0106, B:54:0x012e, B:61:0x013c, B:130:0x026a, B:131:0x026f, B:133:0x0271, B:135:0x0291, B:137:0x0295, B:139:0x02a2, B:141:0x02de, B:173:0x0397, B:174:0x039a, B:181:0x03bc, B:182:0x03d4, B:183:0x03f3, B:185:0x03fb, B:186:0x0402, B:187:0x0428, B:190:0x042b, B:192:0x044b, B:193:0x0460, B:175:0x039e, B:176:0x03a2, B:177:0x03a6, B:178:0x03ac, B:179:0x03b2, B:180:0x03b6, B:140:0x02db, B:195:0x0462, B:196:0x0467, B:62:0x0141, B:64:0x0145, B:92:0x0198, B:93:0x01a2, B:102:0x01f3, B:104:0x01f6, B:106:0x01fb, B:108:0x0200, B:111:0x0206, B:94:0x01a5, B:95:0x01af, B:98:0x01c6, B:96:0x01b2, B:97:0x01be, B:99:0x01cb, B:100:0x01de, B:101:0x01eb, B:112:0x021a, B:120:0x0246, B:126:0x0256, B:123:0x024c, B:125:0x0254, B:116:0x023c, B:118:0x0242, B:198:0x0469, B:199:0x046e, B:201:0x0470, B:202:0x0475, B:204:0x0477, B:205:0x047c), top: B:211:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x018b  */
    public final void zzb(Map map) {
        String str;
        ViewParent parent;
        byte b10;
        int i10;
        int i11;
        int i12;
        zzbqg zzbqgVar;
        int i13;
        byte b11;
        int i14;
        int i15;
        int i16;
        int i17;
        synchronized (this.zzj) {
            try {
                if (this.zzl == null) {
                    zzg("Not an activity context. Cannot resize.");
                    return;
                }
                if (this.zzk.zzO() == null) {
                    zzg("Webview is not yet available, size is not set.");
                    return;
                }
                if (this.zzk.zzO().zzi()) {
                    zzg("Is interstitial. Cannot resize an interstitial.");
                    return;
                }
                if (this.zzk.zzaA()) {
                    zzg("Cannot resize an expanded banner.");
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                    h1 h1Var = q.B.f17160c;
                    this.zzi = h1.h((String) map.get("width"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                    h1 h1Var2 = q.B.f17160c;
                    this.zzf = h1.h((String) map.get("height"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                    h1 h1Var3 = q.B.f17160c;
                    this.zzg = h1.h((String) map.get("offsetX"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                    h1 h1Var4 = q.B.f17160c;
                    this.zzh = h1.h((String) map.get("offsetY"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                    this.zzc = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                }
                String str2 = (String) map.get("customClosePosition");
                if (!TextUtils.isEmpty(str2)) {
                    this.zzb = str2;
                }
                if (this.zzi < 0 || this.zzf < 0) {
                    zzg("Invalid width and height options. Cannot resize.");
                    return;
                }
                Window window = this.zzl.getWindow();
                if (window != null && window.getDecorView() != null) {
                    q qVar = q.B;
                    h1 h1Var5 = qVar.f17160c;
                    int[] iArrP = h1.p(this.zzl);
                    h1 h1Var6 = qVar.f17160c;
                    int[] iArrL = h1.l(this.zzl);
                    int i18 = iArrP[0];
                    int i19 = iArrP[1];
                    int i20 = this.zzi;
                    int[] iArr = null;
                    if (i20 < 50 || i20 > i18) {
                        str = "Width is too small or too large.";
                    } else {
                        int i21 = this.zzf;
                        if (i21 < 50 || i21 > i19) {
                            str = "Height is too small or too large.";
                        } else {
                            if (i21 == i19 && i20 == i18) {
                                str = "Cannot resize to a full-screen ad.";
                            } else if (this.zzc) {
                                switch (this.zzb) {
                                    case "center":
                                        b11 = 2;
                                        break;
                                    case "top-left":
                                        b11 = 0;
                                        break;
                                    case "bottom-left":
                                        b11 = 3;
                                        break;
                                    case "bottom-right":
                                        b11 = 5;
                                        break;
                                    case "bottom-center":
                                        b11 = 4;
                                        break;
                                    case "top-center":
                                        b11 = 1;
                                        break;
                                    default:
                                        b11 = -1;
                                        break;
                                }
                                if (b11 == 0) {
                                    i14 = this.zzd + this.zzg;
                                    i15 = this.zze;
                                } else if (b11 != 1) {
                                    if (b11 != 2) {
                                        if (b11 == 3) {
                                            i14 = this.zzd + this.zzg;
                                            i17 = this.zze;
                                        } else if (b11 == 4) {
                                            i14 = ((this.zzd + this.zzg) + (i20 >> 1)) - 25;
                                            i17 = this.zze;
                                        } else if (b11 != 5) {
                                            i14 = ((this.zzd + this.zzg) + i20) - 50;
                                            i15 = this.zze;
                                        } else {
                                            i14 = ((this.zzd + this.zzg) + i20) - 50;
                                            i17 = this.zze;
                                        }
                                        i16 = ((i17 + this.zzh) + i21) - 50;
                                    } else {
                                        i14 = ((this.zzd + this.zzg) + (i20 >> 1)) - 25;
                                        i16 = ((this.zze + this.zzh) + (i21 >> 1)) - 25;
                                    }
                                    if (i14 >= 0 && i14 + 50 <= i18 && i16 >= iArrL[0] && i16 + 50 <= iArrL[1]) {
                                        iArr = new int[]{this.zzd + this.zzg, this.zze + this.zzh};
                                    }
                                } else {
                                    i14 = ((this.zzd + this.zzg) + (i20 >> 1)) - 25;
                                    i15 = this.zze;
                                }
                                i16 = i15 + this.zzh;
                                if (i14 >= 0) {
                                    iArr = new int[]{this.zzd + this.zzg, this.zze + this.zzh};
                                }
                            } else {
                                h1 h1Var7 = qVar.f17160c;
                                int[] iArrP2 = h1.p(this.zzl);
                                h1 h1Var8 = qVar.f17160c;
                                int[] iArrL2 = h1.l(this.zzl);
                                int i22 = iArrP2[0];
                                int i23 = this.zzd + this.zzg;
                                int i24 = this.zze + this.zzh;
                                if (i23 < 0) {
                                    i13 = 0;
                                } else {
                                    int i25 = this.zzi;
                                    i13 = i23 + i25 > i22 ? i22 - i25 : i23;
                                }
                                int i26 = iArrL2[0];
                                if (i24 < i26) {
                                    i24 = i26;
                                } else {
                                    int i27 = this.zzf;
                                    int i28 = i24 + i27;
                                    int i29 = iArrL2[1];
                                    if (i28 > i29) {
                                        i24 = i29 - i27;
                                    }
                                }
                                iArr = new int[]{i13, i24};
                            }
                            if (iArr == null) {
                                zzg("Resize location out of screen or close button is not visible.");
                                return;
                            }
                            s sVar = s.f17771f;
                            zzbyt zzbytVar = sVar.f17772a;
                            int iZzy = zzbyt.zzy(this.zzl, this.zzi);
                            zzbyt zzbytVar2 = sVar.f17772a;
                            int iZzy2 = zzbyt.zzy(this.zzl, this.zzf);
                            parent = ((View) this.zzk).getParent();
                            if (parent != null || !(parent instanceof ViewGroup)) {
                                zzg("Webview is detached, probably in the middle of a resize or expand.");
                                return;
                            }
                            ViewGroup viewGroup = (ViewGroup) parent;
                            viewGroup.removeView((View) this.zzk);
                            PopupWindow popupWindow = this.zzq;
                            if (popupWindow == null) {
                                this.zzs = viewGroup;
                                h1 h1Var9 = qVar.f17160c;
                                Object obj = this.zzk;
                                ((View) obj).setDrawingCacheEnabled(true);
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) obj).getDrawingCache());
                                ((View) obj).setDrawingCacheEnabled(false);
                                ImageView imageView = new ImageView(this.zzl);
                                this.zzn = imageView;
                                imageView.setImageBitmap(bitmapCreateBitmap);
                                this.zzm = this.zzk.zzO();
                                this.zzs.addView(this.zzn);
                            } else {
                                popupWindow.dismiss();
                            }
                            RelativeLayout relativeLayout = new RelativeLayout(this.zzl);
                            this.zzr = relativeLayout;
                            relativeLayout.setBackgroundColor(0);
                            this.zzr.setLayoutParams(new ViewGroup.LayoutParams(iZzy, iZzy2));
                            h1 h1Var10 = qVar.f17160c;
                            PopupWindow popupWindow2 = new PopupWindow((View) this.zzr, iZzy, iZzy2, false);
                            this.zzq = popupWindow2;
                            popupWindow2.setOutsideTouchable(false);
                            this.zzq.setTouchable(true);
                            this.zzq.setClippingEnabled(!this.zzc);
                            this.zzr.addView((View) this.zzk, -1, -1);
                            this.zzo = new LinearLayout(this.zzl);
                            zzbyt zzbytVar3 = sVar.f17772a;
                            int iZzy3 = zzbyt.zzy(this.zzl, 50);
                            zzbyt zzbytVar4 = sVar.f17772a;
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iZzy3, zzbyt.zzy(this.zzl, 50));
                            switch (this.zzb) {
                                case "center":
                                    b10 = 2;
                                    break;
                                case "top-left":
                                    b10 = 0;
                                    break;
                                case "bottom-left":
                                    b10 = 3;
                                    break;
                                case "bottom-right":
                                    b10 = 5;
                                    break;
                                case "bottom-center":
                                    b10 = 4;
                                    break;
                                case "top-center":
                                    b10 = 1;
                                    break;
                                default:
                                    b10 = -1;
                                    break;
                            }
                            try {
                                if (b10 != 0) {
                                    i10 = 14;
                                    if (b10 != 1) {
                                        if (b10 == 2) {
                                            layoutParams.addRule(13);
                                        } else if (b10 == 3) {
                                            layoutParams.addRule(12);
                                            i10 = 9;
                                        } else if (b10 != 4) {
                                            i10 = 11;
                                            if (b10 != 5) {
                                                layoutParams.addRule(10);
                                            } else {
                                                layoutParams.addRule(12);
                                            }
                                        } else {
                                            layoutParams.addRule(12);
                                        }
                                        this.zzo.setOnClickListener(new zzbpy(this));
                                        this.zzo.setContentDescription("Close button");
                                        this.zzr.addView(this.zzo, layoutParams);
                                        PopupWindow popupWindow3 = this.zzq;
                                        View decorView = window.getDecorView();
                                        zzbyt zzbytVar5 = sVar.f17772a;
                                        int iZzy4 = zzbyt.zzy(this.zzl, iArr[0]);
                                        zzbyt zzbytVar6 = sVar.f17772a;
                                        popupWindow3.showAtLocation(decorView, 0, iZzy4, zzbyt.zzy(this.zzl, iArr[1]));
                                        i11 = iArr[0];
                                        i12 = iArr[1];
                                        zzbqgVar = this.zzp;
                                        if (zzbqgVar != null) {
                                            zzbqgVar.zza(i11, i12, this.zzi, this.zzf);
                                        }
                                        this.zzk.zzag(zzcfx.zzb(iZzy, iZzy2));
                                        int i30 = iArr[0];
                                        int i31 = iArr[1];
                                        h1 h1Var11 = qVar.f17160c;
                                        zzj(i30, i31 - h1.l(this.zzl)[0], this.zzi, this.zzf);
                                        zzk("resized");
                                        return;
                                    }
                                    layoutParams.addRule(10);
                                } else {
                                    layoutParams.addRule(10);
                                    i10 = 9;
                                }
                                PopupWindow popupWindow4 = this.zzq;
                                View decorView2 = window.getDecorView();
                                zzbyt zzbytVar7 = sVar.f17772a;
                                int iZzy5 = zzbyt.zzy(this.zzl, iArr[0]);
                                zzbyt zzbytVar8 = sVar.f17772a;
                                popupWindow4.showAtLocation(decorView2, 0, iZzy5, zzbyt.zzy(this.zzl, iArr[1]));
                                i11 = iArr[0];
                                i12 = iArr[1];
                                zzbqgVar = this.zzp;
                                if (zzbqgVar != null) {
                                    zzbqgVar.zza(i11, i12, this.zzi, this.zzf);
                                }
                                this.zzk.zzag(zzcfx.zzb(iZzy, iZzy2));
                                int i32 = iArr[0];
                                int i33 = iArr[1];
                                h1 h1Var12 = qVar.f17160c;
                                zzj(i32, i33 - h1.l(this.zzl)[0], this.zzi, this.zzf);
                                zzk("resized");
                                return;
                            } catch (RuntimeException e4) {
                                zzg("Cannot show popup window: " + e4.getMessage());
                                this.zzr.removeView((View) this.zzk);
                                ViewGroup viewGroup2 = this.zzs;
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(this.zzn);
                                    this.zzs.addView((View) this.zzk);
                                    this.zzk.zzag(this.zzm);
                                }
                                return;
                            }
                            layoutParams.addRule(i10);
                            this.zzo.setOnClickListener(new zzbpy(this));
                            this.zzo.setContentDescription("Close button");
                            this.zzr.addView(this.zzo, layoutParams);
                        }
                    }
                    zzbza.zzj(str);
                    if (iArr == null) {
                        zzg("Resize location out of screen or close button is not visible.");
                        return;
                    }
                    s sVar2 = s.f17771f;
                    zzbyt zzbytVar9 = sVar2.f17772a;
                    int iZzy6 = zzbyt.zzy(this.zzl, this.zzi);
                    zzbyt zzbytVar10 = sVar2.f17772a;
                    int iZzy7 = zzbyt.zzy(this.zzl, this.zzf);
                    parent = ((View) this.zzk).getParent();
                    if (parent != null) {
                    }
                    zzg("Webview is detached, probably in the middle of a resize or expand.");
                    return;
                }
                zzg("Activity context is not ready, cannot get window or decor view.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zzc(int i10, int i11, boolean z10) {
        synchronized (this.zzj) {
            this.zzd = i10;
            this.zze = i11;
        }
    }

    public final void zzd(int i10, int i11) {
        this.zzd = i10;
        this.zze = i11;
    }

    public final boolean zze() {
        boolean z10;
        synchronized (this.zzj) {
            z10 = this.zzq != null;
        }
        return z10;
    }
}
