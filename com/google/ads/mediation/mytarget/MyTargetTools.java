package com.google.ads.mediation.mytarget;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.my.target.ads.MyTargetView;
import com.my.target.common.CustomParams;
import oa.f;

/* JADX INFO: loaded from: classes.dex */
class MyTargetTools {
    private static final String KEY_SLOT_ID = "slotId";
    public static final int MIN_BANNER_HEIGHT_DP = 50;
    public static final float MIN_BANNER_PROPORTION = 0.75f;
    static final String PARAM_MEDIATION_KEY = "mediation";
    static final String PARAM_MEDIATION_VALUE = "1";

    public static int checkAndGetSlotId(Context context, Bundle bundle) {
        String str;
        String str2;
        if (context == null) {
            Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget: Context is null.");
            return -1;
        }
        if (bundle == null) {
            str = MyTargetMediationAdapter.TAG;
            str2 = "Failed to request ad from MyTarget: serverParameters is null.";
        } else {
            String string = bundle.getString(KEY_SLOT_ID);
            if (!TextUtils.isEmpty(string)) {
                try {
                    return Integer.parseInt(string);
                } catch (NumberFormatException e4) {
                    Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget.", e4);
                    return -1;
                }
            }
            str = MyTargetMediationAdapter.TAG;
            str2 = "Failed to request ad from MyTarget: Missing or Invalid Slot ID.";
        }
        Log.w(str, str2);
        return -1;
    }

    public static MyTargetView.AdSize getSupportedAdSize(f fVar, Context context) {
        int dips = fVar.f15046a;
        if (dips < 0) {
            dips = toDips(fVar.b(context), context);
        }
        int dips2 = fVar.f15047b;
        if (dips2 < 0) {
            dips2 = toDips(fVar.a(context), context);
        }
        if (dips == 300 && dips2 == 250) {
            return MyTargetView.AdSize.ADSIZE_300x250;
        }
        if (dips == 728 && dips2 == 90) {
            return MyTargetView.AdSize.ADSIZE_728x90;
        }
        if (dips == 320 && dips2 == 50) {
            return MyTargetView.AdSize.ADSIZE_320x50;
        }
        if (dips <= 0 || dips2 < 50 || dips2 >= dips * 0.75f) {
            return null;
        }
        return MyTargetView.AdSize.getAdSizeForCurrentOrientation(dips, dips2, context);
    }

    public static void handleMediationExtras(String str, Bundle bundle, CustomParams customParams) {
        StringBuilder sb2;
        String string;
        if (bundle == null) {
            Log.d(str, "Mediation extras is null");
            return;
        }
        Log.d(str, "Mediation extras size: " + bundle.size());
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj == null) {
                customParams.setCustomParam(str2, null);
                string = "Add null custom param from mediation extra: " + str2 + ", null";
            } else {
                if (obj instanceof Boolean) {
                    String str3 = ((Boolean) obj).booleanValue() ? PARAM_MEDIATION_VALUE : "0";
                    customParams.setCustomParam(str2, str3);
                    sb2 = new StringBuilder("Add boolean custom param from mediation extra: ");
                    sb2.append(str2);
                    sb2.append(", ");
                    sb2.append(str3);
                } else {
                    if (obj instanceof Byte) {
                        customParams.setCustomParam(str2, String.valueOf((int) ((Byte) obj).byteValue()));
                        sb2 = new StringBuilder("Add byte custom param from mediation extra: ");
                    } else if (obj instanceof Short) {
                        customParams.setCustomParam(str2, String.valueOf((int) ((Short) obj).shortValue()));
                        sb2 = new StringBuilder("Add short custom param from mediation extra: ");
                    } else if (obj instanceof Integer) {
                        customParams.setCustomParam(str2, String.valueOf(((Integer) obj).intValue()));
                        sb2 = new StringBuilder("Add integer custom param from mediation extra: ");
                    } else if (obj instanceof Long) {
                        customParams.setCustomParam(str2, String.valueOf(((Long) obj).longValue()));
                        sb2 = new StringBuilder("Add long custom param from mediation extra: ");
                    } else if (obj instanceof Float) {
                        customParams.setCustomParam(str2, String.valueOf(((Float) obj).floatValue()));
                        sb2 = new StringBuilder("Add float custom param from mediation extra: ");
                    } else if (obj instanceof Double) {
                        customParams.setCustomParam(str2, String.valueOf(((Double) obj).doubleValue()));
                        sb2 = new StringBuilder("Add double custom param from mediation extra: ");
                    } else if (obj instanceof Character) {
                        customParams.setCustomParam(str2, String.valueOf(((Character) obj).charValue()));
                        sb2 = new StringBuilder("Add character custom param from mediation extra: ");
                    } else if (obj instanceof String) {
                        customParams.setCustomParam(str2, String.valueOf(obj));
                        sb2 = new StringBuilder("Add string custom param from mediation extra: ");
                    } else {
                        sb2 = new StringBuilder("Mediation extra has non-primitive extra that will not be added: ");
                    }
                    sb2.append(str2);
                    sb2.append(", ");
                    sb2.append(obj);
                }
                string = sb2.toString();
            }
            Log.d(str, string);
        }
    }

    public static int toDips(int i10, Context context) {
        return Math.round(i10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }
}
