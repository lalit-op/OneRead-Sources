package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2Z {
    public static C2Z A05;
    public static byte[] A06;
    public static final Object A07;
    public final Context A00;
    public final Handler A01;
    public final HashMap<BroadcastReceiver, ArrayList<C2Y>> A04 = new HashMap<>();
    public final HashMap<String, ArrayList<C2Y>> A03 = new HashMap<>();
    public final ArrayList<C2X> A02 = new ArrayList<>();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{-116, -116, -78, -43, -40, -32, -47, -34, -116, -48, -43, -48, -116, -38, -37, -32, -116, -39, -51, -32, -49, -44, -90, -116, -111, -111, -73, -38, -35, -27, -42, -29, -111, -34, -46, -27, -44, -39, -42, -43, -110, -111, -111, -34, -46, -27, -44, -39, -82, -95, -23, -102, -23, -32, -102, -29, -24, -18, -33, -24, -18, -102, 126, -47, -63, -58, -61, -53, -61, 126, -88, -54, -37, -48, -42, -43, -121, -45, -48, -38, -37, -95, -121, Field.NUMWORDS, Field.USERADDRESS, Field.GOTOBUTTON, 48, 59, 17, Field.SECTION, Field.USERADDRESS, 48, Field.MACROBUTTON, Field.GOTOBUTTON, 48, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.NUMCHARS, 48, 61, 48, Field.AUTONUM, Field.AUTONUMOUT, Field.SECTION, -51, -31, -12, -29, -24, -23, -18, -25, -96, -31, -25, -31, -23, -18, -13, -12, -96, -26, -23, -20, -12, -27, -14, -96, -80, -61, -47, -51, -54, -44, -57, -52, -59, 126, -46, -41, -50, -61, 126, -19, -17, 0, -11, -5, -6, -3, -5, 14, -1, 1, 9, 12, 19, 9, 6, 25, 6, 29, 34, 25, 14, -53, -60, -63, -60, -59, -51, -60, 118, -56, -69, -73, -55, -59, -60};
    }

    static {
        A03();
        A07 = new Object();
    }

    public C2Z(Context context) {
        this.A00 = context;
        final Looper mainLooper = context.getMainLooper();
        this.A01 = new Handler(mainLooper) { // from class: com.facebook.ads.redexgen.X.2W
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    this.A00.A02();
                }
            }
        };
    }

    public static C2Z A00(Context context) {
        C2Z c2z;
        synchronized (A07) {
            if (A05 == null) {
                A05 = new C2Z(context.getApplicationContext());
            }
            c2z = A05;
        }
        return c2z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C2X[] c2xArr;
        while (true) {
            synchronized (this.A04) {
                int size = this.A02.size();
                if (size > 0) {
                    c2xArr = new C2X[size];
                    this.A02.toArray(c2xArr);
                    this.A02.clear();
                } else {
                    return;
                }
            }
            for (C2X c2x : c2xArr) {
                int j10 = c2x.A01.size();
                for (int nbr = 0; nbr < j10; nbr++) {
                    C2Y c2y = c2x.A01.get(nbr);
                    if (!c2y.A01) {
                        c2y.A02.onReceive(this.A00, c2x.A00);
                    }
                }
            }
        }
    }

    public final void A05(BroadcastReceiver broadcastReceiver) {
        synchronized (this.A04) {
            ArrayList<C2Y> arrayListRemove = this.A04.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                C2Y c2y = arrayListRemove.get(size);
                c2y.A01 = true;
                for (int j10 = 0; j10 < c2y.A03.countActions(); j10++) {
                    String action = c2y.A03.getAction(j10);
                    ArrayList<C2Y> arrayList = this.A03.get(action);
                    if (arrayList != null) {
                        int i10 = arrayList.size();
                        for (int i11 = i10 - 1; i11 >= 0; i11--) {
                            C2Y c2y2 = arrayList.get(i11);
                            if (c2y2.A02 == broadcastReceiver) {
                                c2y2.A01 = true;
                                arrayList.remove(i11);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.A03.remove(action);
                        }
                    }
                }
            }
        }
    }

    public final void A06(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.A04) {
            C2Y c2y = new C2Y(intentFilter, broadcastReceiver);
            ArrayList<C2Y> arrayList = this.A04.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.A04.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c2y);
            for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                String action = intentFilter.getAction(i10);
                ArrayList<C2Y> arrayList2 = this.A03.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.A03.put(action, arrayList2);
                }
                arrayList2.add(c2y);
            }
        }
    }

    public final boolean A07(Intent intent) {
        String str;
        String scheme;
        synchronized (this.A04) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String scheme2 = intent.getScheme();
            Set<String> categories = intent.getCategories();
            int i10 = 0;
            boolean z10 = (intent.getFlags() & 8) != 0;
            if (z10) {
                StringBuilder sb2 = new StringBuilder();
                String type = A01(128, 15, 14);
                sb2.append(type);
                sb2.append(strResolveTypeIfNeeded);
                String type2 = A01(62, 8, 14);
                sb2.append(type2);
                sb2.append(scheme2);
                String type3 = A01(51, 11, 42);
                sb2.append(type3);
                sb2.append(intent);
                sb2.toString();
            }
            HashMap<String, ArrayList<C2Y>> map = this.A03;
            String type4 = intent.getAction();
            ArrayList<C2Y> arrayList = map.get(type4);
            if (arrayList != null) {
                if (z10) {
                    StringBuilder sb3 = new StringBuilder();
                    String type5 = A01(70, 13, 23);
                    sb3.append(type5);
                    sb3.append(arrayList);
                    sb3.toString();
                }
                ArrayList arrayList2 = null;
                while (i10 < arrayList.size()) {
                    C2Y c2y = arrayList.get(i10);
                    if (z10) {
                        StringBuilder sb4 = new StringBuilder();
                        String type6 = A01(104, 24, 48);
                        sb4.append(type6);
                        sb4.append(c2y.A03);
                        sb4.toString();
                    }
                    if (!c2y.A00) {
                        str = strResolveTypeIfNeeded;
                        String type7 = strResolveTypeIfNeeded;
                        int iMatch = c2y.A03.match(action, type7, scheme2, data, categories, A01(83, 21, ShapeTypes.VERTICAL_SCROLL));
                        if (iMatch >= 0) {
                            if (z10) {
                                String str2 = A01(24, 27, 33) + Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c2y);
                            c2y.A00 = true;
                        } else if (z10) {
                            if (iMatch == -4) {
                                scheme = A01(ShapeTypes.FLOW_CHART_SORT, 8, 74);
                            } else if (iMatch == -3) {
                                scheme = A01(ShapeTypes.FLOW_CHART_CONNECTOR, 6, 60);
                            } else if (iMatch == -2) {
                                scheme = A01(ShapeTypes.FLOW_CHART_DISPLAY, 4, 85);
                            } else if (iMatch != -1) {
                                scheme = A01(ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, 14, 6);
                            } else {
                                scheme = A01(ShapeTypes.ACTION_BUTTON_BLANK, 4, 89);
                            }
                            String str3 = A01(0, 24, 28) + scheme;
                        }
                    } else if (z10) {
                        str = strResolveTypeIfNeeded;
                    } else {
                        str = strResolveTypeIfNeeded;
                    }
                    i10++;
                    strResolveTypeIfNeeded = str;
                }
                if (arrayList2 != null) {
                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                        ((C2Y) arrayList2.get(i11)).A00 = false;
                    }
                    this.A02.add(new C2X(intent, arrayList2));
                    if (!this.A01.hasMessages(1)) {
                        this.A01.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
