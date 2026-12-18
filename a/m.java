package a;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Trace;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.AreaFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesLabelsRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import com.drojian.pdfedit.relation.db.PdfPreviewEntity;
import com.google.ads.ADRequestList;
import com.google.android.gms.internal.ads.zzbxt;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import ka.n;
import ka.z;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o;
import m3.q;
import n4.s;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import w1.p;
import wb.g4;
import wb.u2;
import wb.w2;

/* JADX INFO: loaded from: classes.dex */
public class m implements o7.b, p7.g, l.b.InterfaceC0154b, alldocumentreader.office.viewer.filereader.pages.dialog.c.a, ee.b, qd.f, zzbzc, u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f20b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f21c = false;
    public static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f22e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f23f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f24g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Uri f25h = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f28k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f29l = null;
    public static boolean x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static tg.d f40y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f41z = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f26i = {R.attr.lottie_autoPlay, R.attr.lottie_cacheComposition, R.attr.lottie_colorFilter, R.attr.lottie_enableMergePathsForKitKatAndAbove, R.attr.lottie_fallbackRes, R.attr.lottie_fileName, R.attr.lottie_imageAssetsFolder, R.attr.lottie_loop, R.attr.lottie_progress, R.attr.lottie_rawRes, R.attr.lottie_renderMode, R.attr.lottie_repeatCount, R.attr.lottie_repeatMode, R.attr.lottie_scale, R.attr.lottie_speed, R.attr.lottie_url};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f27j = {R.attr.swipeRefreshLayoutProgressSpinnerBackgroundColor};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ m f30m = new m();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object[] f31n = new Object[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final xg.b f32o = new xg.b("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final xg.b f33p = new xg.b("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final xg.b f34q = new xg.b("COMPLETING_RETRY");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final xg.b f35r = new xg.b("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final xg.b f36s = new xg.b("SEALED");
    public static final d0 t = new d0(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d0 f37u = new d0(true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final xg.b f38v = new xg.b("UNDEFINED");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final xg.b f39w = new xg.b("REUSABLE_CLAIMED");
    public static final int[] A = new int[0];
    public static final long[] B = new long[0];
    public static final Object[] C = new Object[0];
    public static final /* synthetic */ m D = new m();
    public static final /* synthetic */ m E = new m();
    public static final String[] F = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] G = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] H = {"items"};
    public static final String[] I = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};

    public /* synthetic */ m() {
    }

    public /* synthetic */ m(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        new com.google.android.exoplayer2.source.hls.playlist.b(dVar.f18742a, dVar.f18743b, dVar.f6744e, dVar.f6745f, dVar.f6746g, dVar.f6747h, dVar.f6748i, dVar.f6749j, dVar.f6750k, dVar.f18744c, dVar.f6751l, dVar.f6752m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static String A(String str) throws IOException {
        ?? r10;
        androidx.appcompat.widget.wps.system.b bVar;
        boolean z10;
        boolean z11;
        androidx.appcompat.widget.wps.system.b bVar2;
        androidx.appcompat.widget.wps.system.b bVar3;
        byte b10;
        String str2;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
        int i10 = 0;
        f28k = false;
        String str3 = "ASCII";
        f29l = "ASCII";
        i3.h hVar = new i3.h();
        hVar.f12329i = new a0.b();
        int i11 = 1024;
        byte[] bArr = new byte[1024];
        char c4 = 1;
        int i12 = 0;
        boolean z12 = true;
        boolean z13 = false;
        while (true) {
            int i13 = bufferedInputStream.read(bArr, i10, i11);
            int[] iArr = hVar.f12325e;
            if (i13 == -1 || i12 > 50) {
                if (!hVar.f12327g) {
                    if (hVar.f12326f == 2) {
                        if (hVar.f12322a[iArr[0]].s().equals("GB18030")) {
                            z10 = true;
                            bVar = hVar.f12322a[iArr[1]];
                        } else {
                            r10 = 1;
                            z10 = true;
                            if (hVar.f12322a[iArr[1]].s().equals("GB18030")) {
                                bVar = hVar.f12322a[iArr[0]];
                            }
                        }
                        hVar.a(bVar.s());
                        hVar.f12327g = z10;
                        r10 = z10;
                    } else {
                        r10 = 1;
                    }
                    if (hVar.f12326f == 4 && hVar.f12322a[iArr[r10]].s().equals("Shift_JIS")) {
                        hVar.a(hVar.f12322a[iArr[r10]].s());
                        hVar.f12327g = r10;
                    }
                    if (hVar.f12328h) {
                        hVar.b(null, 0, r10);
                    }
                }
                if (!z12) {
                    str3 = !f28k ? null : f29l;
                }
            } else {
                if (i12 == 0) {
                    byte b11 = bArr[i10];
                    if ((b11 != -1 || bArr[c4] != -2) && ((b10 = bArr[c4]) != -2 || b11 != -1)) {
                        if (b11 == -17 && b10 == -69 && bArr[2] == -65) {
                            str2 = "UTF-8";
                            break;
                        }
                    } else {
                        str2 = "Unicode";
                        break;
                    }
                }
                if (z12) {
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i13) {
                            z12 = true;
                            break;
                        }
                        if ((bArr[i14] & 128) != 0) {
                            z12 = false;
                            break;
                        }
                        i14++;
                    }
                }
                if (!z12 && !z13) {
                    int i15 = 0;
                    while (true) {
                        if (i15 < i13) {
                            byte b12 = bArr[i15];
                            int i16 = 0;
                            while (true) {
                                int i17 = hVar.f12326f;
                                if (i16 < i17) {
                                    androidx.appcompat.widget.wps.system.b bVar4 = hVar.f12322a[iArr[i16]];
                                    byte[] bArr2 = hVar.d;
                                    byte b13 = bArr2[i16];
                                    int i18 = (b12 & 255) >> 3;
                                    int i19 = (b12 & 7) << 2;
                                    byte bE = (byte) ((bVar4.F()[(((bVar4.E() * b13) + ((bVar4.r()[i18] >> i19) & 15)) & FunctionEval.FunctionID.EXTERNAL_FUNC) >> 3] >> (((((bVar4.E() * b13) + ((bVar4.r()[i18] >> i19) & 15)) & FunctionEval.FunctionID.EXTERNAL_FUNC) & 7) << 2)) & 15 & FunctionEval.FunctionID.EXTERNAL_FUNC);
                                    if (bE == 2) {
                                        bVar2 = hVar.f12322a[iArr[i16]];
                                    } else if (bE == 1) {
                                        int i20 = hVar.f12326f - 1;
                                        hVar.f12326f = i20;
                                        if (i16 < i20) {
                                            iArr[i16] = iArr[i20];
                                            bArr2[i16] = bArr2[i20];
                                        }
                                    } else {
                                        bArr2[i16] = bE;
                                        i16++;
                                    }
                                } else {
                                    z11 = true;
                                    if (i17 > 1) {
                                        int i21 = 0;
                                        int i22 = 0;
                                        for (int i23 = 0; i23 < hVar.f12326f; i23++) {
                                            if (!hVar.f12322a[iArr[i23]].v() && !hVar.f12322a[iArr[i23]].v()) {
                                                i21++;
                                                i22 = i23;
                                            }
                                        }
                                        z11 = true;
                                        if (1 == i21) {
                                            bVar3 = hVar.f12322a[iArr[i22]];
                                            hVar.a(bVar3.s());
                                        } else {
                                            i15++;
                                        }
                                    } else if (1 == i17) {
                                        bVar2 = hVar.f12322a[iArr[0]];
                                    }
                                    hVar.f12327g = z11;
                                }
                                bVar3 = bVar2;
                                z11 = true;
                                hVar.a(bVar3.s());
                                hVar.f12327g = z11;
                            }
                        } else if (hVar.f12328h) {
                            hVar.b(bArr, i13, false);
                        }
                        z13 = hVar.f12327g;
                    }
                }
                i12++;
                i10 = 0;
                i11 = 1024;
                c4 = 1;
            }
            bufferedInputStream.close();
            return str3;
        }
        str3 = str2;
        f29l = str3;
        bufferedInputStream.close();
        return str3;
    }

    public static void A0(int i10, int i11, int[] iArr) {
        int iK0;
        if (i11 < 7) {
            for (int i12 = i10; i12 < i11 + i10; i12++) {
                int i13 = i12;
                while (i13 > i10) {
                    int i14 = i13 - 1;
                    int i15 = iArr[i14];
                    int i16 = iArr[i13];
                    if (i15 <= i16) {
                        break;
                    }
                    iArr[i13] = i15;
                    iArr[i14] = i16;
                    i13 = i14;
                }
            }
            return;
        }
        int iK1 = (i11 >> 1) + i10;
        if (i11 > 7) {
            int iK2 = (i10 + i11) - 1;
            if (i11 > 40) {
                int i17 = i11 / 8;
                int i18 = i17 * 2;
                iK0 = k0(i10, i10 + i17, iArr, i10 + i18);
                iK1 = k0(iK1 - i17, iK1, iArr, iK1 + i17);
                iK2 = k0(iK2 - i18, iK2 - i17, iArr, iK2);
            } else {
                iK0 = i10;
            }
            iK1 = k0(iK0, iK1, iArr, iK2);
        }
        int i19 = iArr[iK1];
        int i20 = i11 + i10;
        int i21 = i20 - 1;
        int i22 = i10;
        int i23 = i22;
        int i24 = i21;
        while (true) {
            if (i22 <= i21) {
                int i25 = iArr[i22];
                if (i25 <= i19) {
                    if (i25 == i19) {
                        int i26 = iArr[i23];
                        iArr[i23] = i25;
                        iArr[i22] = i26;
                        i23++;
                    }
                    i22++;
                }
            }
            while (i21 >= i22) {
                int i27 = iArr[i21];
                if (i27 < i19) {
                    break;
                }
                if (i27 == i19) {
                    iArr[i21] = iArr[i24];
                    iArr[i24] = i27;
                    i24--;
                }
                i21--;
            }
            if (i22 > i21) {
                break;
            }
            int i28 = iArr[i22];
            iArr[i22] = iArr[i21];
            iArr[i21] = i28;
            i22++;
            i21--;
        }
        int i29 = i23 - i10;
        int i30 = i22 - i23;
        int iMin = Math.min(i29, i30);
        int i31 = i22 - iMin;
        int i32 = 0;
        int i33 = i10;
        int i34 = 0;
        while (i34 < iMin) {
            int i35 = iArr[i33];
            iArr[i33] = iArr[i31];
            iArr[i31] = i35;
            i34++;
            i33++;
            i31++;
        }
        int i36 = i24 - i21;
        int iMin2 = Math.min(i36, (i20 - i24) - 1);
        int i37 = i20 - iMin2;
        while (i32 < iMin2) {
            int i38 = iArr[i22];
            iArr[i22] = iArr[i37];
            iArr[i37] = i38;
            i32++;
            i22++;
            i37++;
        }
        if (i30 > 1) {
            A0(i10, i30, iArr);
        }
        if (i36 > 1) {
            A0(i20 - i36, i36, iArr);
        }
    }

    public static void B() {
        if (z.f13456a >= 18) {
            Trace.endSection();
        }
    }

    public static final String B0(File file) {
        String name = file.getName();
        kotlin.jvm.internal.f.e(name, "name");
        return G(name);
    }

    public static int C(int i10, float f10, int i11) {
        if (i10 == i11) {
            return i10;
        }
        float f11 = ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f12 = ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f13 = ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f14 = (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f15 = ((i11 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f16 = ((i11 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f17 = ((i11 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float f18 = (i11 & FunctionEval.FunctionID.EXTERNAL_FUNC) / 255.0f;
        float fJ = j(f12);
        float fJ2 = j(f13);
        float fJ3 = j(f14);
        float fJ4 = j(f16);
        float fJ5 = j(f17);
        float fJ6 = j(f18);
        float fB = i.b(f15, f11, f10, f11);
        float fB2 = i.b(fJ4, fJ, f10, fJ);
        float fB3 = i.b(fJ5, fJ2, f10, fJ2);
        float fB4 = i.b(fJ6, fJ3, f10, fJ3);
        float fK = k(fB2) * 255.0f;
        float fK2 = k(fB3) * 255.0f;
        return Math.round(k(fB4) * 255.0f) | (Math.round(fK) << 16) | (Math.round(fB * 255.0f) << 24) | (Math.round(fK2) << 8);
    }

    public static final Object[] C0(Collection collection) {
        kotlin.jvm.internal.f.f(collection, "collection");
        int size = collection.size();
        Object[] objArr = f31n;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            objArrCopyOf[i10] = it.next();
            if (i11 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i12 = ((i11 * 3) + 1) >>> 1;
                if (i12 <= i11) {
                    i12 = 2147483645;
                    if (i11 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i12);
                kotlin.jvm.internal.f.e(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i11);
                kotlin.jvm.internal.f.e(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:314:0x056d  */
    public static void D(int i10, int i11, e0.d dVar) {
        String strT;
        String str;
        String strT2;
        String str2;
        String str3;
        String strT3;
        String str4;
        String str5;
        String str6;
        String strT4;
        String strQ;
        String str7;
        String str8;
        String str9;
        String strT5;
        String str10;
        String str11;
        String strT6;
        kotlin.jvm.internal.f.f(dVar, fd.b.t("MmkiZSpvAWVs", "KvTNge7p"));
        String str12 = "FGkCZTp3NXI0XxtsOmNr";
        if (i10 != 0) {
            if (i10 == 1) {
                if (i11 != 0) {
                    str2 = "AmRm";
                    if (i11 == 1) {
                        strT2 = fd.b.t("AmkhZTtmLHZvYyFpN2s=", "CnwmEh2V");
                        str3 = "Ew56NFEr";
                    } else if (i11 == 2) {
                        strT2 = fd.b.t("AmkhZTt1I2ZRdhJjOGkpaw==", "mBFyxDTv");
                        str3 = "0Wb6rNN2";
                    } else if (i11 == 3) {
                        strT2 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "bbS2FvBu");
                        str2 = "JGRm";
                        str3 = "uxTsdBWH";
                    } else if (i11 == 4) {
                        strT2 = fd.b.t("AmkhZTtzInJEXy5sPWNr", "TtesRnIp");
                        str2 = "FGRm";
                        str3 = "XhbgDbYg";
                    } else if (i11 != 5) {
                        strQ = null;
                    } else {
                        strT3 = fd.b.t("FGkCZTpzP2EiYxBfMGwBY2s=", "1477A028");
                        str7 = "NmRm";
                        str8 = "4OFAKNn7";
                        strT4 = fd.b.t(str7, str8);
                        strQ = Q(strT3, strT4);
                    }
                } else {
                    strT2 = fd.b.t("FWk8ZRBwImZvYyZpMGs=", "EOsPOFi7");
                    str2 = "OWRm";
                    str3 = "QCI67Oyv";
                }
                String str13 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str13;
                strQ = Q(strT3, strT4);
            } else if (i10 == 2) {
                str2 = "BW8cZA==";
                if (i11 == 0) {
                    if (dVar.f10471a == 7) {
                        str9 = "4dMxBPRR";
                        str12 = "AmkhZTtyOWZvYyFpN2s=";
                    } else {
                        str9 = "u25pkHKB";
                    }
                    strT2 = fd.b.t(str12, str9);
                    str3 = "jqxjwa4K";
                } else if (i11 == 1) {
                    strT2 = fd.b.t("AGkFZW5mM3ZvYyZpMGs=", "9dfi1Rbv");
                    str3 = "A3quaEZx";
                } else if (i11 != 2) {
                    str2 = "E28/ZA==";
                    if (i11 == 3) {
                        strT2 = fd.b.t("AmkhZTttInJVXy5sPWNr", "OvKXZvrZ");
                        str3 = "jCt1PkiN";
                    } else if (i11 == 4) {
                        strT2 = fd.b.t("FGkCZTpzNXIkXxtsOmNr", "yDzfdl0F");
                        str3 = "3DuyGPvI";
                    } else if (i11 != 5) {
                        strQ = null;
                    } else {
                        strT3 = fd.b.t("AmkhZTtzKGFCYyVfN2wjY2s=", "vd4dZArC");
                        str7 = "HG9KZA==";
                        str8 = "7ck8cEZ2";
                        strT4 = fd.b.t(str7, str8);
                        strQ = Q(strT3, strT4);
                    }
                } else {
                    strT2 = fd.b.t("FGkCZTp1NGYxdidjP2kLaw==", "71wi5zjn");
                    str3 = "v8zMZPoS";
                }
                String str14 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str14;
                strQ = Q(strT3, strT4);
            } else if (i10 != 3) {
                if (i10 == 4) {
                    str5 = "AnB0";
                    if (i11 == 0) {
                        strT3 = fd.b.t("A2kKZWZwHXRvYyZpMGs=", "xvef9mBZ");
                        str6 = "wMg6acSm";
                    } else if (i11 == 1) {
                        strT3 = fd.b.t("LWkvZTlmB3ZvYyZpMGs=", "lHKCffXE");
                        str6 = "LiSlQz1j";
                    } else if (i11 == 2) {
                        strT3 = fd.b.t("FGkCZTp1NGYxdidjP2kLaw==", "5XtDN6QI");
                        str6 = "SOVVTk66";
                    } else if (i11 == 3) {
                        strT3 = fd.b.t("AmkhZTttInJVXy5sPWNr", "kF2WtIMM");
                        str6 = "VgSHlY5U";
                    } else if (i11 == 4) {
                        strT3 = fd.b.t("FGkCZTpzNXIkXxtsOmNr", "lqNpN40l");
                        str6 = "KjkFTas8";
                    } else if (i11 != 5) {
                        strQ = null;
                    } else {
                        strT3 = fd.b.t("FGkCZTpzP2EiYxBfMGwBY2s=", "azcyswuT");
                        str6 = "6eaLQJeU";
                    }
                    strT4 = fd.b.t(str5, str6);
                    strQ = Q(strT3, strT4);
                } else if (i10 != 5) {
                    switch (i10) {
                        case 10:
                            str2 = "FmUuZQp0";
                            str5 = "AGUNZQt0";
                            if (i11 == 0) {
                                int i12 = dVar.f10471a;
                                if (i12 == 1) {
                                    strT3 = fd.b.t("AmkhZTtwKWZvYyFpN2s=", "ngCw1uFQ");
                                    str6 = "5ib0S3yV";
                                } else if (i12 != 2) {
                                    if (i12 == 3) {
                                        strT2 = fd.b.t("FGkCZTplImM1bCdjP2kLaw==", "SdlnSjKY");
                                        str2 = "H2UbZVd0";
                                        str3 = "hvmx96HC";
                                    } else if (i12 == 4) {
                                        strT2 = fd.b.t("FGkCZTpwKnQPYxRpMGs=", "RUa21Bnl");
                                        str3 = "EFhKvGQc";
                                    } else if (i12 == 5) {
                                        strT3 = fd.b.t("AmkhZTt0NXRvYyFpN2s=", "3G6GrCjX");
                                        str6 = "aG0WmPVa";
                                    } else if (i12 == 7) {
                                        strT5 = fd.b.t("FGkCZTpyLmYPYxRpMGs=", "5q4ASiXU");
                                        str8 = "EMllpzuJ";
                                        String str15 = strT5;
                                        str7 = str2;
                                        strT3 = str15;
                                        strT4 = fd.b.t(str7, str8);
                                        strQ = Q(strT3, strT4);
                                    } else {
                                        strQ = null;
                                    }
                                    String str16 = strT2;
                                    strT4 = fd.b.t(str2, str3);
                                    strT3 = str16;
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strT3 = fd.b.t("AmkhZTt3InJUXy5sPWNr", "BjyfPfv4");
                                    str6 = "lhxBSATb";
                                }
                                strT4 = fd.b.t(str5, str6);
                                strQ = Q(strT3, strT4);
                                break;
                            } else if (i11 == 1) {
                                strT3 = fd.b.t("FGkCZTpmO3YPYxRpMGs=", "xP0HUah7");
                                str6 = "a4LgsdMp";
                                strT4 = fd.b.t(str5, str6);
                                strQ = Q(strT3, strT4);
                            } else if (i11 == 2) {
                                strT2 = fd.b.t("AmkhZTt1I2ZRdhJjOGkpaw==", "EhWPQBlU");
                                str3 = "nXynllpF";
                                String str17 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str17;
                                strQ = Q(strT3, strT4);
                            } else if (i11 == 3) {
                                strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "SDEkrj69");
                                str7 = "MGUsZR10";
                                str8 = "3fBOsmgH";
                                strT4 = fd.b.t(str7, str8);
                                strQ = Q(strT3, strT4);
                            } else {
                                strQ = null;
                            }
                            break;
                        case 11:
                            str2 = "FGF2";
                            str5 = "AmF2";
                            if (i11 == 0) {
                                int i13 = dVar.f10471a;
                                if (i13 != 1) {
                                    if (i13 == 2) {
                                        strT2 = fd.b.t("AmkhZTt3InJUXy5sPWNr", "dscmIQeB");
                                        str3 = "hq5xfOJi";
                                    } else if (i13 == 3) {
                                        strT3 = fd.b.t("NmlfZRBlAGNVbBVjP2lSaw==", "MOP3OxQH");
                                        str6 = "Wxxx623L";
                                        strT4 = fd.b.t(str5, str6);
                                        strQ = Q(strT3, strT4);
                                    } else if (i13 == 4) {
                                        strT2 = fd.b.t("FGkCZTpwKnQPYxRpMGs=", "LzaV75G7");
                                        str10 = "yAHVfzCh";
                                    } else if (i13 == 5) {
                                        strT2 = fd.b.t("AmkhZTt0NXRvYyFpN2s=", "6NyxCrd2");
                                        str2 = "PmF2";
                                        str3 = "C9XQ6GH9";
                                    } else if (i13 == 7) {
                                        strT3 = fd.b.t("FGkCZTpyLmYPYxRpMGs=", "810zemDM");
                                        str7 = "E2F2";
                                        str8 = "hhu89OhP";
                                        strT4 = fd.b.t(str7, str8);
                                        strQ = Q(strT3, strT4);
                                    } else {
                                        strQ = null;
                                    }
                                    String str18 = strT2;
                                    strT4 = fd.b.t(str2, str3);
                                    strT3 = str18;
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strT2 = fd.b.t("FGkCZTpwPmYPYxRpMGs=", "Oc7uKl5z");
                                    str10 = "3yH9CPgw";
                                }
                                str11 = "LmF2";
                                str3 = str10;
                                str2 = str11;
                                String str19 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str19;
                                strQ = Q(strT3, strT4);
                                break;
                            } else if (i11 == 1) {
                                strT2 = fd.b.t("FGkCZTpmO3YPYxRpMGs=", "1omkD0cI");
                                str3 = "E46cSCiL";
                                String str110 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str110;
                                strQ = Q(strT3, strT4);
                            } else {
                                if (i11 == 2) {
                                    strT3 = fd.b.t("J2kgZRJ1GWZRdhVjP2lSaw==", "LHALMwek");
                                    str6 = "QQhNKTMi";
                                } else if (i11 == 3) {
                                    strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "CZa9Bgi0");
                                    str6 = "DAOpBybM";
                                } else if (i11 == 4) {
                                    strT3 = fd.b.t("AmkhZTtzInJEXy5sPWNr", "wMfcFvVz");
                                    str6 = "wFCsZpxm";
                                } else if (i11 == 5) {
                                    strT5 = fd.b.t("AmkhZTtzKGFCYyVfN2wjY2s=", "86w2ELkb");
                                    str8 = "a10i0WnE";
                                    String str111 = strT5;
                                    str7 = str2;
                                    strT3 = str111;
                                    strT4 = fd.b.t(str7, str8);
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strQ = null;
                                }
                                strT4 = fd.b.t(str5, str6);
                                strQ = Q(strT3, strT4);
                            }
                            break;
                        case 12:
                            if (i11 == 0) {
                                int i14 = dVar.f10471a;
                                if (i14 != 1) {
                                    if (i14 == 2) {
                                        strT2 = fd.b.t("FGkCZTp3NXI0XxtsOmNr", "xXEvnAap");
                                        str2 = "AGly";
                                        str3 = "4VLoYuRO";
                                    } else if (i14 == 3) {
                                        strT6 = fd.b.t("FGkCZTplImM1bCdjP2kLaw==", "7sXf8SPF");
                                        str3 = "hYS6N9dT";
                                    } else if (i14 == 4) {
                                        strT2 = fd.b.t("AmkhZTtwPXRvYyFpN2s=", "44pxwcoA");
                                        str2 = "DGly";
                                        str3 = "k9hkzvKk";
                                    } else if (i14 == 5) {
                                        strT6 = fd.b.t("AmkhZTt0NXRvYyFpN2s=", "flcbiR2n");
                                        str3 = "0XDaP8M4";
                                    } else if (i14 == 7) {
                                        strT3 = fd.b.t("AmkhZTtyOWZvYyFpN2s=", "gx2BsdBY");
                                        str7 = "FWly";
                                        str8 = "RJqxJLhe";
                                        strT4 = fd.b.t(str7, str8);
                                        strQ = Q(strT3, strT4);
                                        break;
                                    }
                                    String str112 = strT2;
                                    strT4 = fd.b.t(str2, str3);
                                    strT3 = str112;
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strT6 = fd.b.t("FGkCZTpwPmYPYxRpMGs=", "jnPUStNC");
                                    str3 = "17bDhJzS";
                                }
                                str11 = "Fmly";
                                strT2 = strT6;
                                str2 = str11;
                                String str113 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str113;
                                strQ = Q(strT3, strT4);
                            }
                            strQ = null;
                            break;
                        case 13:
                            str2 = "F2Uscgdo";
                            if (i11 == 0) {
                                int i15 = dVar.f10471a;
                                if (i15 == 1) {
                                    strT2 = fd.b.t("AmkhZTtwKWZvYyFpN2s=", "NWjRhdDc");
                                    str2 = "RGUuci9o";
                                    str3 = "Nl7OLtBj";
                                } else if (i15 == 2) {
                                    strT2 = fd.b.t("CWkCZWh3PnJUXylsOmNr", "9Qon7QYE");
                                    str2 = "QWUCcjRo";
                                    str3 = "uH2cW1Mw";
                                } else if (i15 == 3) {
                                    strT2 = fd.b.t("FWlYZRhlPGNVbBVjP2lSaw==", "l9s4GDMp");
                                    str3 = "ozdRDhtk";
                                } else if (i15 == 4) {
                                    strT2 = fd.b.t("FGkCZTpwKnQPYxRpMGs=", "z5pgX06O");
                                    str3 = "BPgTPGf3";
                                } else if (i15 == 5) {
                                    strT2 = fd.b.t("DmlaZWt0LHRvYyZpMGs=", "fRh64TWq");
                                    str2 = "AWUPcgZo";
                                    str3 = "wS2pcqdc";
                                } else if (i15 == 7) {
                                    strT3 = fd.b.t("L2kYZTdyQGZvYyZpMGs=", "UCIth4Hw");
                                    str7 = "P2UzclVo";
                                    str8 = "l4LR6HiF";
                                    strT4 = fd.b.t(str7, str8);
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strQ = null;
                                }
                                String str114 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str114;
                                strQ = Q(strT3, strT4);
                            } else {
                                if (i11 == 1) {
                                    strT2 = fd.b.t("FGkCZTpmO3YPYxRpMGs=", "SM7H8LaH");
                                    str2 = "S2UuciJo";
                                    str3 = "yo8OAW9H";
                                } else if (i11 == 2) {
                                    strT2 = fd.b.t("FGkCZTp1NGYxdidjP2kLaw==", "UTs54C79");
                                    str3 = "yizufVmk";
                                } else if (i11 == 3) {
                                    strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "O7KImdSS");
                                    str7 = "AWUPcgZo";
                                    str8 = "xySbPkPa";
                                    strT4 = fd.b.t(str7, str8);
                                    strQ = Q(strT3, strT4);
                                } else {
                                    strQ = null;
                                }
                                String str115 = strT2;
                                strT4 = fd.b.t(str2, str3);
                                strT3 = str115;
                                strQ = Q(strT3, strT4);
                            }
                            break;
                        default:
                            strQ = null;
                            break;
                    }
                } else {
                    str2 = "Bnh0";
                    if (i11 == 0) {
                        strT2 = fd.b.t("AmkhZTt0NXRvYyFpN2s=", "pR4PhY4I");
                        str3 = "NflAsW0o";
                    } else if (i11 == 1) {
                        strT2 = fd.b.t("Fmk2ZS5mKXZvYyZpMGs=", "sPpZqHbT");
                        str2 = "IHh0";
                        str3 = "9zTGgmwJ";
                    } else if (i11 == 2) {
                        strT2 = fd.b.t("N2khZW51H2ZRdhVjP2lSaw==", "mIQM1qrd");
                        str2 = "LXh0";
                        str3 = "QhYuXNq4";
                    } else if (i11 == 3) {
                        strT2 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "2YMR71M0");
                        str3 = "bOPQqKPS";
                    } else if (i11 == 4) {
                        strT2 = fd.b.t("FGkCZTpzNXIkXxtsOmNr", "zLx4abxj");
                        str2 = "EHh0";
                        str3 = "jc1UJm4r";
                    } else if (i11 != 5) {
                        strQ = null;
                    } else {
                        strT3 = fd.b.t("AmkhZTtzKGFCYyVfN2wjY2s=", "OV2cRDVY");
                        str7 = "EHh0";
                        str8 = "NYIsZ1lz";
                        strT4 = fd.b.t(str7, str8);
                        strQ = Q(strT3, strT4);
                    }
                    String str116 = strT2;
                    strT4 = fd.b.t(str2, str3);
                    strT3 = str116;
                    strQ = Q(strT3, strT4);
                }
            } else if (i11 != 0) {
                str5 = "F3gNZWw=";
                if (i11 == 1) {
                    strT3 = fd.b.t("AmkhZTtmLHZvYyFpN2s=", "1cvU46RP");
                    str6 = "ptUn0aGW";
                } else if (i11 == 2) {
                    strT3 = fd.b.t("F2kPZWZ1FmZRdhVjP2lSaw==", "8Iqc9x6U");
                    str6 = "WSwe1TwB";
                } else if (i11 == 3) {
                    strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "x6O6j5Ym");
                    str6 = "q04kyeI4";
                } else if (i11 == 4) {
                    strT3 = fd.b.t("AmkhZTtzInJEXy5sPWNr", "ouhApDbd");
                    str6 = "NKgFuSZB";
                } else if (i11 != 5) {
                    strQ = null;
                } else {
                    strT3 = fd.b.t("AmkhZTtzKGFCYyVfN2wjY2s=", "TpJEI3UE");
                    str6 = "JalEgXvU";
                }
                strT4 = fd.b.t(str5, str6);
                strQ = Q(strT3, strT4);
            } else {
                strT2 = fd.b.t("AmkhZTtlNWNVbBJjOGkpaw==", "OEvmpjgr");
                str2 = "FHhUZWw=";
                str3 = "VJq7GXet";
                String str117 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str117;
                strQ = Q(strT3, strT4);
            }
        } else if (i11 == 0) {
            int i16 = dVar.f10471a;
            if (i16 == 1) {
                strT = fd.b.t("HGkeZRdwLmZvYyZpMGs=", "EMzrHJRv");
                str = "75C716VP";
            } else if (i16 != 2) {
                if (i16 == 3) {
                    strT3 = fd.b.t("AmkhZTtlNWNVbBJjOGkpaw==", "LmRmXZtF");
                    str4 = "8RgIVILE";
                } else if (i16 == 4) {
                    strT3 = fd.b.t("FGkCZTpwKnQPYxRpMGs=", "yMJfSE5m");
                    str4 = "tiYyIlUo";
                } else if (i16 == 5) {
                    strT = fd.b.t("FGkCZTp0InQPYxRpMGs=", "H1nr0h2H");
                    str = "OgtanSWD";
                } else if (i16 != 7) {
                    strQ = null;
                } else {
                    strT3 = fd.b.t("FGkCZTpyLmYPYxRpMGs=", "qM04vBgy");
                    str4 = "2MdW6WuZ";
                }
                strT4 = fd.b.t("BWxs", str4);
                strQ = Q(strT3, strT4);
            } else {
                strT2 = fd.b.t("FGkCZTp3NXI0XxtsOmNr", "JWJS3bXj");
                str2 = "GGxs";
                str3 = "hqyclhWw";
                String str118 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str118;
                strQ = Q(strT3, strT4);
            }
            str5 = "E2xs";
            strT3 = strT;
            str6 = str;
            strT4 = fd.b.t(str5, str6);
            strQ = Q(strT3, strT4);
        } else if (i11 == 1) {
            int i17 = dVar.f10471a;
            if (i17 == 1) {
                strT = fd.b.t("AmkhZTtmLHZvYyFpN2s=", "Rp3rAwzX");
                str = "t3IxVKal";
            } else if (i17 == 2) {
                strT = fd.b.t("AmkhZTtmLHZvYyFpN2s=", "PJsloIAx");
                str = "TwqPtayY";
            } else if (i17 != 3) {
                if (i17 == 4) {
                    strT3 = fd.b.t("I2kLZTxmVnZvYyZpMGs=", "9tEgc76Z");
                    str4 = "B24cnMPs";
                } else if (i17 != 5) {
                    strQ = null;
                } else {
                    strT3 = fd.b.t("FGkCZTpmO3YPYxRpMGs=", "aK2XkiAD");
                    str4 = "BjjUWZIF";
                }
                strT4 = fd.b.t("BWxs", str4);
                strQ = Q(strT3, strT4);
            } else {
                strT2 = fd.b.t("FGkCZTpmO3YPYxRpMGs=", "IDY5n8N8");
                str2 = "VWxs";
                str3 = "Ux4FZ9PU";
                String str119 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str119;
                strQ = Q(strT3, strT4);
            }
            str5 = "E2xs";
            strT3 = strT;
            str6 = str;
            strT4 = fd.b.t(str5, str6);
            strQ = Q(strT3, strT4);
        } else if (i11 == 2) {
            int i18 = dVar.f10471a;
            if (i18 != 1) {
                if (i18 == 2) {
                    strT = fd.b.t("AmkhZTt1I2ZRdhJjOGkpaw==", "ounAyMMO");
                    str = "a00gumNE";
                } else if (i18 == 3) {
                    strT2 = fd.b.t("AmkhZTt1I2ZRdhJjOGkpaw==", "6bRJXwf4");
                    str2 = "N2xs";
                    str3 = "yEV6H9U8";
                    String str1110 = strT2;
                    strT4 = fd.b.t(str2, str3);
                    strT3 = str1110;
                    strQ = Q(strT3, strT4);
                } else if (i18 == 4) {
                    strT = fd.b.t("VWkfZTR1WWZRdhVjP2lSaw==", "UX3sk7WZ");
                    str = "KvwZM0dV";
                } else if (i18 != 5) {
                    strQ = null;
                } else {
                    strT = fd.b.t("JWkgZS51G2ZRdhVjP2lSaw==", "jmCLquYb");
                    str = "HM15Vrk7";
                }
                str5 = "E2xs";
                strT3 = strT;
                str6 = str;
                strT4 = fd.b.t(str5, str6);
                strQ = Q(strT3, strT4);
            } else {
                strT3 = fd.b.t("FGkCZTp1NGYxdidjP2kLaw==", "dIUaYgAC");
                str4 = "NiCvYryN";
                strT4 = fd.b.t("BWxs", str4);
                strQ = Q(strT3, strT4);
            }
        } else if (i11 != 3) {
            if (i11 == 4) {
                strT3 = fd.b.t("AmkhZTtzInJEXy5sPWNr", "ZuOikoLm");
                str4 = "hcn1yM2F";
            } else if (i11 != 5) {
                strQ = null;
            } else {
                strT3 = fd.b.t("UmlUZS5zDWFCYyJfMGxYY2s=", "9j48qhQG");
                str4 = "OcxzOcu6";
            }
            strT4 = fd.b.t("BWxs", str4);
            strQ = Q(strT3, strT4);
        } else {
            int i19 = dVar.f10471a;
            if (i19 == 1) {
                strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "JrXo1f0D");
                str4 = "mwA11vPf";
            } else if (i19 == 2) {
                strT2 = fd.b.t("AmkhZTttInJVXy5sPWNr", "mfytB3mR");
                str2 = "J2xs";
                str3 = "oqFhHQGL";
                String str1111 = strT2;
                strT4 = fd.b.t(str2, str3);
                strT3 = str1111;
                strQ = Q(strT3, strT4);
            } else if (i19 == 3) {
                strT3 = fd.b.t("AmkhZTttInJVXy5sPWNr", "OtDbgWpu");
                str4 = "hPAvJzjX";
            } else if (i19 == 4) {
                strT = fd.b.t("AmkhZTttInJVXy5sPWNr", "LOAytzs1");
                str = "M8m0ZMxU";
                str5 = "E2xs";
                strT3 = strT;
                str6 = str;
                strT4 = fd.b.t(str5, str6);
                strQ = Q(strT3, strT4);
            } else if (i19 != 5) {
                strQ = null;
            } else {
                strT3 = fd.b.t("FGkCZTptNXI1XxtsOmNr", "JzE5XT0q");
                str4 = "rAp66Z2m";
            }
            strT4 = fd.b.t("BWxs", str4);
            strQ = Q(strT3, strT4);
        }
        if (strQ != null) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AmkhZURsJHN0", "R1muWNiG"), strQ);
        }
    }

    public static final Object[] D0(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        kotlin.jvm.internal.f.f(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i10 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            kotlin.jvm.internal.f.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i11 = i10 + 1;
            objArrCopyOf[i10] = it.next();
            if (i11 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i12 = ((i11 * 3) + 1) >>> 1;
                if (i12 <= i11) {
                    i12 = 2147483645;
                    if (i11 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i12);
                kotlin.jvm.internal.f.e(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i11] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i11);
                kotlin.jvm.internal.f.e(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02e7  */
    public static void E(int i10, int i11) {
        String str;
        String strT;
        String str2;
        String strT2;
        String str3;
        String str4;
        String str5;
        String strT3;
        String str6;
        String strQ;
        if (i10 == 0) {
            str = "E2xs";
            switch (i11) {
                case 40:
                    strT = fd.b.t("LGlYZVxvG2VvcyJvdw==", "w3J41iHn");
                    str2 = "NowySeIa";
                    String str7 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str7;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 41:
                    strT2 = fd.b.t("AmkhZQlvP2VvcihuNW0vXwVsP2Nr", "VxkmtXOI");
                    str3 = "BWxs";
                    str4 = "cZUMuLVz";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 42:
                    strT2 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1dvXGU=", "J4rV6iUa");
                    str3 = "UGxs";
                    str4 = "OM1JQHoU";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 43:
                    strT = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "jghlnw3i");
                    str2 = "DDQa6JAN";
                    String str8 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str8;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 44:
                    strT2 = fd.b.t("FGkCZQhvKGUPaRZmPF8LbFpjaw==", "1USFz5E0");
                    str3 = "J2xs";
                    str4 = "9JFZry9s";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 45:
                    strT2 = fd.b.t("AmkhZQlvP2VvZChsMXQvXwVsP2Nr", "fMprpUWB");
                    str3 = "CGxs";
                    str4 = "WEiq22KT";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 1) {
            str5 = "AmRm";
            str3 = "FGRm";
            switch (i11) {
                case 40:
                    strT2 = fd.b.t("AmkhZQlvP2VvcyVvdw==", "oJthzLDN");
                    str4 = "OMdOEklA";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 41:
                    strT3 = fd.b.t("FWkoZQ9vOmVvci9uMm1UXzlsHmNr", "6QsDbH6i");
                    str6 = "icy5aXwC";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 42:
                    strT2 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1dvXGU=", "B2lpQS2X");
                    str4 = "PW81tnZe";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 43:
                    strT3 = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "wU2jYzxY");
                    str6 = "Ya7WhtoB";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 44:
                    strT2 = fd.b.t("AmkhZQlvP2VvaSNmO18pbA9jaw==", "xdYVMGWY");
                    str3 = "MWRm";
                    str4 = "7YAQXThZ";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 45:
                    strT2 = fd.b.t("AmkhZQlvP2VvZChsMXQvXwVsP2Nr", "u2iZQLQd");
                    str4 = "YhwIfP62";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 2) {
            str = "BW8cZA==";
            switch (i11) {
                case 40:
                    strT2 = fd.b.t("IWkeZTxvBmVvcyJvdw==", "qgGrQtG8");
                    str3 = "Lm9LZA==";
                    str4 = "QOY9CzKL";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 41:
                    strT = fd.b.t("AmkhZQlvP2VvcihuNW0vXwVsP2Nr", "BmFOYmhj");
                    str2 = "ha9wqWva";
                    String str9 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str9;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 42:
                    strT = fd.b.t("AmkhZQlvP2VvcihuNW0vXwJvOGU=", "gnFcQ2lI");
                    str2 = "Omkhiaen";
                    String str10 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str10;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 43:
                    strT = fd.b.t("FGkCZQhvKGUPcxBhIWU3Y19pUWs=", "0BlfEnSg");
                    str2 = "mnH0yqyR";
                    String str11 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str11;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 44:
                    strT2 = fd.b.t("FGkCZQhvKGUPaRZmPF8LbFpjaw==", "4CSY2lrq");
                    str3 = "B29FZA==";
                    str4 = "7yp7dGkV";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 45:
                    strT = fd.b.t("AmkhZQlvP2VvZChsMXQvXwVsP2Nr", "RCRKpvew");
                    str2 = "SWg05SmQ";
                    String str12 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str12;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 3) {
            str5 = "AXguZWw=";
            str3 = "F3gNZWw=";
            switch (i11) {
                case 40:
                    strT2 = fd.b.t("E2kiZR1vS2VvcyJvdw==", "zKuNp9NY");
                    str3 = "XHg2ZWw=";
                    str4 = "Y99UmCbT";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 41:
                    strT2 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1BsW2Nr", "U8AAaYAz");
                    str4 = "2vzb2m2S";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 42:
                    strT2 = fd.b.t("AmkhZQlvP2VvcihuNW0vXwJvOGU=", "RofT6rcE");
                    str4 = "hU9w1Bm5";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 43:
                    strT2 = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "MPn4GWoI");
                    str3 = "IXgBZWw=";
                    str4 = "egDb6HAP";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 44:
                    strT3 = fd.b.t("AmkhZQlvP2VvaSNmO18pbA9jaw==", "KDTAyhwc");
                    str6 = "FlwXYreo";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 45:
                    strT3 = fd.b.t("FGkCZQhvKGUPZB1sNnQNX1BsW2Nr", "0HAtXhjj");
                    str6 = "6d8wXoIn";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 4) {
            str = "FHB0";
            switch (i11) {
                case 40:
                    strT2 = fd.b.t("AmkhZQlvP2VvcyVvdw==", "UERh3fvz");
                    str3 = "HnB0";
                    str4 = "pHnBhCL4";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 41:
                    strT2 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1BsW2Nr", "fc49xZV5");
                    str3 = "MXB0";
                    str4 = "W9AtPfzW";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 42:
                    strT2 = fd.b.t("DGknZQpvGmVvci9uMm1UXz5vGWU=", "cHjKgh7n");
                    str3 = "GHB0";
                    str4 = "9IhH2JjD";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 43:
                    strT2 = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "KTExsCem");
                    str3 = "AnB0";
                    str4 = "1h6VHj9S";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 44:
                    strT = fd.b.t("FGkCZQhvKGUPaRZmPF8LbFpjaw==", "MYbdErg0");
                    str2 = "RXF3tLvY";
                    String str13 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str13;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 45:
                    strT = fd.b.t("LmkCZVpvS2VvZC9sNnRUXzlsHmNr", "mfHn79qr");
                    str2 = "V1YGjKP4";
                    String str14 = str2;
                    str5 = str;
                    strT3 = strT;
                    str6 = str14;
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 5) {
            str3 = "Bnh0";
            str5 = "EHh0";
            switch (i11) {
                case 40:
                    strT3 = fd.b.t("X2kfZSRvGWVvcyJvdw==", "cX9sIkTp");
                    str6 = "LsNYemKo";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 41:
                    strT2 = fd.b.t("F2kdZQVvOWVvci9uMm1UXzlsHmNr", "m3qqhKAj");
                    str3 = "A3h0";
                    str4 = "TJw2iqMc";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 42:
                    strT3 = fd.b.t("AmkhZQlvP2VvcihuNW0vXwJvOGU=", "NMyI4KBE");
                    str6 = "sRBnRmNV";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 43:
                    strT2 = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "Dl2DbEKN");
                    str4 = "8m9aj3CK";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 44:
                    strT2 = fd.b.t("EWkuZQRvOWVvaSRmPF9SbDNjaw==", "TqwBiKJr");
                    str4 = "afbP8zC8";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 45:
                    strT2 = fd.b.t("FGkCZQhvKGUPZB1sNnQNX1BsW2Nr", "b2vRkiSx");
                    str3 = "RXh0";
                    str4 = "PA11Nq8Z";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 10) {
            str5 = "FmUuZQp0";
            switch (i11) {
                case 40:
                    strT3 = fd.b.t("FGkCZQhvKGUPcxBvdw==", "IV656XJb");
                    str6 = "UtjYLv6A";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 41:
                    strT3 = fd.b.t("AmkhZQlvP2VvcihuNW0vXwVsP2Nr", "hfPzKKLI");
                    str6 = "cigRdpi6";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 42:
                    strT3 = fd.b.t("BGlUZVRvBmVvci9uMm1UXz5vGWU=", "xdb89t9s");
                    str6 = "DVBnVpls";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 43:
                    strT2 = fd.b.t("HGk7ZTtvJWVvcyJhIWVuYzZpFGs=", "9ozWVW4m");
                    str3 = "RWUiZQN0";
                    str4 = "h97AmRXM";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 44:
                    strT2 = fd.b.t("AmkhZQlvP2VvaSNmO18pbA9jaw==", "dTpuzb6E");
                    str3 = "AGUNZQt0";
                    str4 = "M656mMZ1";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 45:
                    strT3 = fd.b.t("AmkhZQlvP2VvZChsMXQvXwVsP2Nr", "hEmTQFVP");
                    str6 = "y8ZLQFlm";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 11) {
            str5 = "FGF2";
            switch (i11) {
                case 40:
                    strT2 = fd.b.t("UGkFZQ9vC2VvcyJvdw==", "I26iby7r");
                    str3 = "EWF2";
                    str4 = "iOwH6ts6";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 41:
                    strT2 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1BsW2Nr", "W5CkLCQR");
                    str3 = "FmF2";
                    str4 = "dopJkxG7";
                    strQ = Q(strT2, fd.b.t(str3, str4));
                    break;
                case 42:
                    strT3 = fd.b.t("AmkhZQlvP2VvcihuNW0vXwJvOGU=", "4WMwgCKw");
                    str6 = "U0kV5oFC";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 43:
                    strT3 = fd.b.t("AmkhZQlvP2VvcyVhJmUVYwppNWs=", "AkdiMbJD");
                    str6 = "VizCgCap";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 44:
                    strT3 = fd.b.t("AmkhZQlvP2VvaSNmO18pbA9jaw==", "CEZMLZjC");
                    str6 = "h0ZsTlcZ";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                case 45:
                    strT3 = fd.b.t("FGkCZQhvKGUPZB1sNnQNX1BsW2Nr", "ecwSXNcx");
                    str6 = "ZErhmLiS";
                    strQ = Q(strT3, fd.b.t(str5, str6));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else {
            if (i10 == 13) {
                str3 = "AWUPcgZo";
                str5 = "F2Uscgdo";
                switch (i11) {
                    case 40:
                        strT2 = fd.b.t("F2lYZSdvOWVvcyJvdw==", "jEq4JKii");
                        str4 = "SwHdrqTI";
                        strQ = Q(strT2, fd.b.t(str3, str4));
                        break;
                    case 41:
                        strT3 = fd.b.t("IWk5ZSxvPWVvci9uMm1UXzlsHmNr", "7YGUAO3u");
                        str6 = "vtJU8dPc";
                        strQ = Q(strT3, fd.b.t(str5, str6));
                        break;
                    case 42:
                        strT3 = fd.b.t("FGkCZQhvKGUPch1uMm0NX1dvXGU=", "70XMFdA3");
                        str6 = "zYxmluAw";
                        strQ = Q(strT3, fd.b.t(str5, str6));
                        break;
                    case 43:
                        strT2 = fd.b.t("FGkCZQhvKGUPcxBhIWU3Y19pUWs=", "uSK5XRzf");
                        str3 = "I2UzcjNo";
                        str4 = "69PRPvsm";
                        strQ = Q(strT2, fd.b.t(str3, str4));
                        break;
                    case 44:
                        strT3 = fd.b.t("AmkhZQlvP2VvaSNmO18pbA9jaw==", "VXIWPfFc");
                        str6 = "eyd3h66V";
                        strQ = Q(strT3, fd.b.t(str5, str6));
                        break;
                    case 45:
                        strT2 = fd.b.t("FGkCZQhvKGUPZB1sNnQNX1BsW2Nr", "AOLvmk30");
                        str4 = "51WaKfg0";
                        strQ = Q(strT2, fd.b.t(str3, str4));
                        break;
                }
            }
            strQ = null;
        }
        if (strQ != null) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("Wm8kZTFmE2xl", "CD7VnzXf"), strQ);
        }
    }

    public static void E0(Parcel parcel, int i10, boolean z10) {
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(z10 ? 1 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01c9  */
    public static void F(int i10, int i11) {
        String str;
        String strT;
        String str2;
        String strT2;
        String str3;
        String str4;
        String strT3;
        String strQ;
        String str5;
        String str6;
        if (i10 == 0) {
            str = "BWxs";
            switch (i11) {
                case 20:
                    strT = fd.b.t("JmhYbzJlBmNcaSlr", "P1E7AY1l");
                    str2 = "ygu1YNnp";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 21:
                    strT2 = fd.b.t("B2gibxdlEmFcbBJjOGkpaw==", "YfF4B88T");
                    str3 = "WGxs";
                    str4 = "tM9hZWfA";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 22:
                    strT = fd.b.t("B2gibxdlEmRVbCh0MV8pbA9jaw==", "BOQclMBf");
                    str2 = "lRrDITDw";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 23:
                    strT = fd.b.t("B2gibxdlEnNYYT9lC2MmaQVr", "RYoeMwTM");
                    str2 = "WAYgoApE";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 1) {
            str = "AmRm";
            switch (i11) {
                case 20:
                    strT = fd.b.t("B2gibxdlEmNcaS5r", "F6jtxh6J");
                    str2 = "FUT3K08t";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 21:
                    strT2 = fd.b.t("EWgBbxZlBWE8bCdjP2kLaw==", "ao63ampU");
                    str3 = "FGRm";
                    str4 = "UAdNpVdD";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 22:
                    strT = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "jU5BTztR");
                    str2 = "0xRa4HxY";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 23:
                    strT = fd.b.t("EWgBbxZlBXM4YQplDGMEaVBr", "DRg5bVeB");
                    str2 = "PtcSwJTs";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 2) {
            str = "BW8cZA==";
            switch (i11) {
                case 20:
                    strT2 = fd.b.t("EWgBbxZlBWM8aRtr", "azbtTG6L");
                    str3 = "QG8iZA==";
                    str4 = "6k7PJYE7";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 21:
                    strT = fd.b.t("B2gibxdlEmFcbBJjOGkpaw==", "wJGNWjh1");
                    str2 = "cL4DGSab";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 22:
                    strT = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "MS4OotK6");
                    str2 = "a0It1AfV";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 23:
                    strT2 = fd.b.t("NWgrbwJlE3NYYThlDGNdaTlr", "7wVDqLhV");
                    str3 = "E28UZA==";
                    str4 = "g2dfnj7E";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 3) {
            str = "AXguZWw=";
            switch (i11) {
                case 20:
                    strT2 = fd.b.t("B2gibxdlEmNcaS5r", "nkeopGtW");
                    str3 = "MXhQZWw=";
                    str4 = "EHT3uNEs";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 21:
                    strT = fd.b.t("EWgBbxZlBWE8bCdjP2kLaw==", "s0aGaTTk");
                    str2 = "ePkNohTQ";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 22:
                    strT = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "6ojX9Y0S");
                    str2 = "gyXAJlbT";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 23:
                    strT2 = fd.b.t("EWgBbxZlBXM4YQplDGMEaVBr", "5CIsmOI8");
                    str3 = "U3g2ZWw=";
                    str4 = "bR6UJqXP";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 4) {
            str = "AnB0";
            str5 = "FHB0";
            switch (i11) {
                case 20:
                    strT2 = fd.b.t("EWgBbxZlBWM8aRtr", "bCh8BXU0");
                    str6 = "kFD8FplI";
                    strT3 = fd.b.t(str5, str6);
                    strQ = Q(strT2, strT3);
                    break;
                case 21:
                    strT = fd.b.t("EWgBbxZlBWE8bCdjP2kLaw==", "9HQjB06s");
                    str2 = "Bogal6Bh";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 22:
                    strT2 = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "aUCG2s8Q");
                    str6 = "hm6EUsQO";
                    strT3 = fd.b.t(str5, str6);
                    strQ = Q(strT2, strT3);
                    break;
                case 23:
                    strT = fd.b.t("B2gibxdlEnNYYT9lC2MmaQVr", "jUgsLfJX");
                    str2 = "UTlcClKa";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 5) {
            switch (i11) {
                case 20:
                    strT2 = fd.b.t("EWgBbxZlBWM8aRtr", "hFN5jZyF");
                    str3 = "Dnh0";
                    str4 = "Dmzrh9pv";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 21:
                    strT2 = fd.b.t("B2gibxdlEmFcbBJjOGkpaw==", "fwrXiwE1");
                    str3 = "Hnh0";
                    str4 = "7Qj4pbM6";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 22:
                    strT2 = fd.b.t("B2gibxdlEmRVbCh0MV8pbA9jaw==", "ppCeK3UQ");
                    str3 = "EHh0";
                    str4 = "kl8KpdkM";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 23:
                    strT2 = fd.b.t("EWgBbxZlBXM4YQplDGMEaVBr", "pZxOaq27");
                    str3 = "Lnh0";
                    str4 = "73Zj4GZU";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else if (i10 == 10) {
            str = "FmUuZQp0";
            switch (i11) {
                case 20:
                    strT2 = fd.b.t("EWgBbxZlBWM8aRtr", "IaTFDwLp");
                    str3 = "S2UMZSd0";
                    str4 = "i39oIFFO";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 21:
                    strT = fd.b.t("B2gibxdlEmFcbBJjOGkpaw==", "NNRiCbek");
                    str2 = "rVBMCnce";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                case 22:
                    strT2 = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "gqp0ObXo");
                    str3 = "AGUNZQt0";
                    str4 = "SOEROuaD";
                    strT3 = fd.b.t(str3, str4);
                    strQ = Q(strT2, strT3);
                    break;
                case 23:
                    strT = fd.b.t("B2gibxdlEnNYYT9lC2MmaQVr", "EerLYzZA");
                    str2 = "8TuLMrsy";
                    strQ = Q(strT, fd.b.t(str, str2));
                    break;
                default:
                    strQ = null;
                    break;
            }
        } else {
            if (i10 == 11) {
                str = "FGF2";
                str5 = "AmF2";
                switch (i11) {
                    case 20:
                        strT2 = fd.b.t("EWgBbxZlBWM8aRtr", "0O28VjU9");
                        str6 = "ofTLi8ug";
                        strT3 = fd.b.t(str5, str6);
                        strQ = Q(strT2, strT3);
                        break;
                    case 21:
                        strT = fd.b.t("B2gibxdlEmFcbBJjOGkpaw==", "EjjVb3WY");
                        str2 = "aG2XYsmc";
                        strQ = Q(strT, fd.b.t(str, str2));
                        break;
                    case 22:
                        strT2 = fd.b.t("EWgBbxZlBWQ1bB10Nl8LbFpjaw==", "iKYUpxa1");
                        str6 = "DUtEkgdc";
                        strT3 = fd.b.t(str5, str6);
                        strQ = Q(strT2, strT3);
                        break;
                    case 23:
                        strT = fd.b.t("B2gibxdlEnNYYT9lC2MmaQVr", "1bjChmML");
                        str2 = "Kv3STI3Y";
                        strQ = Q(strT, fd.b.t(str, str2));
                        break;
                }
            }
            strQ = null;
        }
        if (strQ != null) {
            i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("KXUhdA1wIWUQYyVvPWNl", "gbKLs6dA"), strQ);
        }
    }

    public static void F0(Parcel parcel, int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeBundle(bundle);
        T0(parcel, iQ0);
    }

    public static final String G(String str) {
        kotlin.jvm.internal.f.f(str, "<this>");
        List listM0 = kotlin.text.j.m0(str, new String[]{"."});
        if (listM0.size() <= 1) {
            return "";
        }
        if (listM0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return kotlin.jvm.internal.f.j(listM0.get(fd.b.E(listM0)), ".");
    }

    public static void G0(Parcel parcel, int i10, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeByteArray(bArr);
        T0(parcel, iQ0);
    }

    public static void H(j2.b bVar, i2.e eVar, i2.e eVar2) {
        int i10 = 0;
        bVar.f12678g = 0;
        bVar.d = -1;
        bVar.f12679h = -1;
        bVar.f12680i = false;
        bVar.f12681j = false;
        bVar.f12682k = (short) 0;
        bVar.f12674b = -1;
        bVar.f12684m = (byte) -1;
        bVar.f12685n = (byte) -1;
        i2.b bVar2 = (i2.b) eVar2;
        int iB = bVar2.b((short) 2, true);
        if (iB == Integer.MIN_VALUE && (iB = ((i2.b) eVar).b((short) 2, true)) == Integer.MIN_VALUE) {
            iB = -1;
        }
        bVar.f12674b = iB;
        int iB2 = bVar2.b((short) 1, true);
        if (iB2 == Integer.MIN_VALUE && (iB2 = ((i2.b) eVar).b((short) 1, true)) == Integer.MIN_VALUE) {
            iB2 = 12;
        }
        bVar.f12673a = iB2;
        int iB3 = bVar2.b((short) 14, true);
        if (iB3 == Integer.MIN_VALUE && (iB3 = ((i2.b) eVar).b((short) 14, true)) == Integer.MIN_VALUE) {
            iB3 = 100;
        }
        bVar.f12675c = iB3;
        bVar.d = V(eVar, eVar2);
        int iB4 = bVar2.b((short) 4, true);
        bVar.f12676e = !(iB4 == Integer.MIN_VALUE && (iB4 = ((i2.b) eVar).b((short) 4, true)) == Integer.MIN_VALUE) && iB4 == 1;
        int iB5 = bVar2.b((short) 5, true);
        bVar.f12677f = !(iB5 == Integer.MIN_VALUE && (iB5 = ((i2.b) eVar).b((short) 5, true)) == Integer.MIN_VALUE) && iB5 == 1;
        int iB6 = bVar2.b((short) 6, true);
        bVar.f12680i = !(iB6 == Integer.MIN_VALUE && (iB6 = ((i2.b) eVar).b((short) 6, true)) == Integer.MIN_VALUE) && iB6 == 1;
        int iB7 = bVar2.b((short) 7, true);
        bVar.f12681j = !(iB7 == Integer.MIN_VALUE && (iB7 = ((i2.b) eVar).b((short) 7, true)) == Integer.MIN_VALUE) && iB7 == 1;
        int iB8 = bVar2.b((short) 8, true);
        if (iB8 == Integer.MIN_VALUE && (iB8 = ((i2.b) eVar).b((short) 8, true)) == Integer.MIN_VALUE) {
            iB8 = 0;
        }
        bVar.f12678g = iB8;
        bVar.f12679h = W(eVar, eVar2);
        i2.b bVar3 = (i2.b) eVar2;
        int iB9 = bVar3.b((short) 10, true);
        if (iB9 == Integer.MIN_VALUE) {
            int iB10 = ((i2.b) eVar).b((short) 10, true);
            if (iB10 != Integer.MIN_VALUE) {
                i10 = iB10;
            }
        } else {
            i10 = iB9;
        }
        bVar.f12682k = (short) i10;
        int iB11 = bVar3.b((short) 11, true);
        if (iB11 == Integer.MIN_VALUE && (iB11 = ((i2.b) eVar).b((short) 11, true)) == Integer.MIN_VALUE) {
            iB11 = -1;
        }
        bVar.f12683l = iB11;
        int iB12 = bVar3.b((short) 16, true);
        if (iB12 == Integer.MIN_VALUE) {
            iB12 = -1;
        }
        bVar.f12684m = (byte) iB12;
        int iB13 = bVar3.b((short) 15, true);
        bVar.f12685n = (byte) (iB13 != Integer.MIN_VALUE ? iB13 : -1);
    }

    public static void H0(Parcel parcel, int i10, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeStrongBinder(iBinder);
        T0(parcel, iQ0);
    }

    public static void I(j2.f fVar, i2.e eVar) {
        fVar.f12692g = (byte) 0;
        fVar.f12693h = (byte) 0;
        fVar.f12687a = 0;
        fVar.f12688b = 0;
        fVar.f12689c = 0;
        fVar.d = 0;
        fVar.f12690e = 0;
        fVar.f12691f = 0;
        fVar.f12694i = 0;
        fVar.f12695j = 0;
        fVar.getClass();
        fVar.f12696k = -1;
        fVar.f12697l = 0.0f;
        i2.b bVar = (i2.b) eVar;
        int iB = bVar.b((short) 8198, true);
        fVar.f12692g = iB == Integer.MIN_VALUE ? (byte) 0 : (byte) iB;
        int iB2 = bVar.b((short) 8201, true);
        fVar.f12693h = iB2 != Integer.MIN_VALUE ? (byte) iB2 : (byte) 0;
        int iB3 = bVar.b((short) 8192, true);
        if (iB3 == Integer.MIN_VALUE) {
            iB3 = 1000;
        }
        float f10 = x1.a.f18672h;
        fVar.f12687a = (int) (iB3 * f10);
        int iB4 = bVar.b((short) 8193, true);
        if (iB4 == Integer.MIN_VALUE) {
            iB4 = 1200;
        }
        fVar.f12688b = (int) (iB4 * f10);
        int iB5 = bVar.b((short) 8196, true);
        if (iB5 == Integer.MIN_VALUE) {
            iB5 = 1440;
        }
        fVar.f12689c = (int) (iB5 * f10);
        int iB6 = bVar.b((short) 8197, true);
        fVar.d = (int) ((iB6 != Integer.MIN_VALUE ? iB6 : 1440) * f10);
        int iB7 = bVar.b((short) 8195, true);
        if (iB7 == Integer.MIN_VALUE) {
            iB7 = 1800;
        }
        fVar.f12691f = (int) (iB7 * f10);
        int iB8 = bVar.b((short) 8194, true);
        fVar.f12690e = (int) ((iB8 != Integer.MIN_VALUE ? iB8 : 1800) * f10);
        int iB9 = bVar.b((short) 8199, true);
        if (iB9 == Integer.MIN_VALUE) {
            iB9 = 850;
        }
        fVar.f12694i = (int) (iB9 * f10);
        int iB10 = bVar.b((short) 8200, true);
        fVar.f12695j = (int) ((iB10 != Integer.MIN_VALUE ? iB10 : 850) * f10);
        int iB11 = bVar.b((short) 8202, true);
        if (iB11 == Integer.MIN_VALUE) {
            iB11 = -1;
        }
        fVar.f12696k = iB11;
        bVar.b((short) 8203, true);
        fVar.getClass();
        int iB12 = bVar.b((short) 8204, true);
        fVar.f12697l = (iB12 != Integer.MIN_VALUE ? iB12 : -1) * f10;
    }

    public static void I0(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | 262144);
        parcel.writeInt(i11);
    }

    public static void J(androidx.appcompat.widget.wps.system.g gVar, j2.g gVar2, i2.e eVar) {
        s1.b bVarA;
        int i10;
        gVar2.f12698a = 0;
        gVar2.f12699b = 0;
        gVar2.f12700c = 0;
        gVar2.d = (byte) -1;
        gVar2.f12701e = 0.0f;
        gVar2.f12702f = 0;
        gVar2.f12703g = 0;
        gVar2.f12704h = (byte) 0;
        gVar2.f12705i = -1;
        gVar2.f12706j = (byte) -1;
        gVar2.f12707k = 0;
        gVar2.f12708l = -1;
        gVar2.f12709m = 0;
        i2.b bVar = (i2.b) eVar;
        int iB = bVar.b((short) 4111, true);
        if (iB == Integer.MIN_VALUE) {
            iB = -1;
        }
        float f10 = x1.a.f18672h;
        gVar2.f12709m = (int) (iB * f10);
        int iB2 = bVar.b(UnitsRecord.sid, true);
        if (iB2 == Integer.MIN_VALUE) {
            iB2 = 0;
        }
        gVar2.f12698a = (int) (iB2 * f10);
        int iB3 = bVar.b(SeriesRecord.sid, true);
        if (iB3 == Integer.MIN_VALUE) {
            iB3 = 0;
        }
        gVar2.f12699b = (int) (iB3 * f10);
        int iB4 = bVar.b((short) 4100, true);
        if (iB4 == Integer.MIN_VALUE) {
            iB4 = 0;
        }
        gVar2.f12702f = (int) (iB4 * f10);
        int iB5 = bVar.b((short) 4101, true);
        if (iB5 == Integer.MIN_VALUE) {
            iB5 = 0;
        }
        gVar2.f12703g = (int) (iB5 * f10);
        int iB6 = bVar.b(AreaFormatRecord.sid, true);
        if (iB6 == Integer.MIN_VALUE) {
            iB6 = 1;
        }
        gVar2.d = (byte) iB6;
        int iB7 = bVar.b((short) 4105, true);
        float f11 = iB7 == Integer.MIN_VALUE ? 1.0f : iB7 / 100.0f;
        gVar2.f12701e = f11;
        byte b10 = gVar2.d;
        if (b10 == 3 || b10 == 4) {
            gVar2.f12701e = f11 * f10;
        }
        int iB8 = bVar.b(DataFormatRecord.sid, true);
        if (iB8 == Integer.MIN_VALUE) {
            iB8 = 0;
        }
        gVar2.f12704h = (byte) iB8;
        int iB9 = bVar.b((short) 4104, true);
        if (iB9 == Integer.MIN_VALUE) {
            iB9 = 0;
        }
        gVar2.f12700c = (int) (iB9 * f10);
        int iB10 = bVar.b(SeriesTextRecord.sid, true);
        if (iB10 == Integer.MIN_VALUE) {
            iB10 = -1;
        }
        gVar2.f12705i = iB10;
        int iB11 = bVar.b(SeriesLabelsRecord.sid, true);
        if (iB11 == Integer.MIN_VALUE) {
            iB11 = -1;
        }
        gVar2.f12706j = (byte) iB11;
        int iB12 = bVar.b((short) 4110, true);
        gVar2.f12708l = iB12 != Integer.MIN_VALUE ? iB12 : -1;
        if (gVar2.f12705i < 0 || gVar2.f12706j < 0 || gVar == null) {
            return;
        }
        s1.a aVar = (s1.a) ((LinkedHashMap) gVar.c().e().f13798a).get(Integer.valueOf(gVar2.f12705i));
        if (aVar == null || (bVarA = aVar.a(gVar2.f12706j)) == null) {
            return;
        }
        int i11 = (int) (bVarA.f15956e * f10);
        int i12 = ((int) (bVarA.f15957f * f10)) + i11;
        gVar2.f12707k = i12;
        int i13 = gVar2.f12698a;
        if (i13 - i11 == 0 || i13 == 0) {
            if (gVar2.f12700c == 0) {
                gVar2.f12700c = -(i11 - i12);
            }
            int i14 = gVar2.f12700c;
            if (i14 < 0) {
                gVar2.f12698a = i12;
                gVar2.f12707k = 0;
                return;
            } else {
                if (i12 > i14) {
                    gVar2.f12700c = i14 + i12;
                    return;
                }
                return;
            }
        }
        if (i13 + i12 == i11) {
            gVar2.f12698a = i12;
        }
        int i15 = gVar2.f12700c;
        if (i15 >= 0) {
            gVar2.f12707k = i15;
        } else {
            gVar2.f12707k = 0;
        }
        if (i15 != 0 || (i10 = i11 - gVar2.f12698a) <= 0) {
            return;
        }
        gVar2.f12700c = i15 - i10;
    }

    public static void J0(Parcel parcel, int i10, long j10) {
        parcel.writeInt(i10 | 524288);
        parcel.writeLong(j10);
    }

    public static void K(j2.i iVar, i2.e eVar) {
        iVar.getClass();
        iVar.f12715a = 7;
        iVar.f12716b = 7;
        i2.b bVar = (i2.b) eVar;
        int iB = bVar.b((short) 12297, true);
        if (iB == Integer.MIN_VALUE) {
            iB = 0;
        }
        iVar.f12717c = (int) (iB * x1.a.f18672h);
        int iB2 = bVar.b((short) 12304, true);
        iVar.d = (byte) (iB2 != Integer.MIN_VALUE ? iB2 : 0);
        int iB3 = bVar.b((short) 8202, true);
        if (iB3 == Integer.MIN_VALUE) {
            iB3 = -1;
        }
        iVar.f12718e = iB3;
    }

    public static void K0(Parcel parcel, int i10, Parcelable parcelable, int i11) {
        if (parcelable == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcelable.writeToParcel(parcel, i11);
        T0(parcel, iQ0);
    }

    public static String L(Context context, long j10) {
        kotlin.jvm.internal.f.f(context, "context");
        try {
            if (j10 < 1024) {
                int i10 = Build.VERSION.SDK_INT;
                Configuration configuration = context.getResources().getConfiguration();
                String str = String.format(i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j10)}, 1));
                kotlin.jvm.internal.f.e(str, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(str, "B ");
            }
            if (j10 < 1048576) {
                float f10 = (j10 * 1.0f) / 1024;
                int i11 = Build.VERSION.SDK_INT;
                Configuration configuration2 = context.getResources().getConfiguration();
                String str2 = String.format(i11 >= 24 ? configuration2.getLocales().get(0) : configuration2.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                kotlin.jvm.internal.f.e(str2, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(str2, "KB ");
            }
            float f11 = j10 * 1.0f;
            if (j10 < 1073741824) {
                float f12 = f11 / 1048576;
                int i12 = Build.VERSION.SDK_INT;
                Configuration configuration3 = context.getResources().getConfiguration();
                String str3 = String.format(i12 >= 24 ? configuration3.getLocales().get(0) : configuration3.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f12)}, 1));
                kotlin.jvm.internal.f.e(str3, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(str3, "MB ");
            }
            float f13 = f11 / 1073741824;
            int i13 = Build.VERSION.SDK_INT;
            Configuration configuration4 = context.getResources().getConfiguration();
            String str4 = String.format(i13 >= 24 ? configuration4.getLocales().get(0) : configuration4.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f13)}, 1));
            kotlin.jvm.internal.f.e(str4, "java.lang.String.format(locale, format, *args)");
            return kotlin.jvm.internal.f.j(str4, "GB ");
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public static void L0(Parcel parcel, int i10, String str) {
        if (str == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeString(str);
        T0(parcel, iQ0);
    }

    public static Object M(w1.e eVar, Rect rect) {
        int iRound;
        float fHeight;
        float fWidth;
        float fWidth2;
        float fWidth3;
        int iRound2;
        float fHeight2;
        float fWidth4;
        int iRound3;
        float fWidth5;
        float fHeight3;
        int iRound4;
        float fWidth6;
        float fHeight4;
        int iRound5;
        float fHeight5;
        float fWidth7;
        int iRound6;
        float fHeight6;
        float fWidth8;
        int iRound7;
        int iRound8;
        int iE;
        int iRound9;
        int iE2;
        int iRound10;
        int iRound11;
        int iRound12;
        int iRound13;
        float fHeight7;
        float fWidth9;
        float fHeight8;
        float fWidth10;
        int iRound14;
        int iRound15;
        int iRound16;
        float fHeight9;
        float fWidth11;
        float fHeight10;
        float fWidth12;
        int iRound17;
        int iRound18;
        int iRound19;
        float fWidth13;
        float fHeight11;
        float fWidth14;
        float fHeight12;
        if (eVar.f17413m) {
            return f1.b.b(eVar, rect);
        }
        Path path = f1.a.K;
        path.reset();
        int i10 = eVar.f17411k;
        float fWidth15 = 0.75f;
        float fHeight13 = 0.25f;
        if (i10 == 13) {
            Float[] fArr = eVar.f17412l;
            if (fArr != null && fArr.length >= 1) {
                if (fArr[0] != null) {
                    fWidth15 = rect.width();
                    fWidth = fArr[0].floatValue();
                } else {
                    fWidth = rect.width();
                }
                iRound = Math.round(fWidth * fWidth15);
                if (fArr.length >= 2 && fArr[1] != null) {
                    fHeight13 = rect.height();
                    fHeight = fArr[1].floatValue();
                }
                int iRound20 = Math.round(fHeight * fHeight13);
                path.moveTo(rect.left, rect.top + iRound20);
                path.lineTo(rect.left + iRound, rect.top + iRound20);
                path.lineTo(rect.left + iRound, rect.top);
                path.lineTo(rect.right, rect.centerY());
                path.lineTo(rect.left + iRound, rect.bottom);
                path.lineTo(rect.left + iRound, rect.bottom - iRound20);
                path.lineTo(rect.left, rect.bottom - iRound20);
                path.close();
                return path;
            }
            iRound = Math.round(rect.width() * 0.75f);
            fHeight = rect.height();
            int iRound21 = Math.round(fHeight * fHeight13);
            path.moveTo(rect.left, rect.top + iRound21);
            path.lineTo(rect.left + iRound, rect.top + iRound21);
            path.lineTo(rect.left + iRound, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.left + iRound, rect.bottom);
            path.lineTo(rect.left + iRound, rect.bottom - iRound21);
            path.lineTo(rect.left, rect.bottom - iRound21);
            path.close();
            return path;
        }
        if (i10 == 15) {
            Float[] fArr2 = eVar.f17412l;
            if (fArr2 == null || fArr2.length != 1 || fArr2[0] == null) {
                fWidth2 = rect.width() * 0.75f;
            } else {
                fWidth2 = fArr2[0].floatValue() * rect.width();
            }
            int iRound22 = Math.round(fWidth2);
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.left + iRound22, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.left + iRound22, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            path.close();
            return path;
        }
        if (i10 == 55) {
            Float[] fArr3 = eVar.f17412l;
            if (fArr3 == null || fArr3.length != 1 || fArr3[0] == null) {
                fWidth3 = rect.width() * 0.75f;
            } else {
                fWidth3 = fArr3[0].floatValue() * rect.width();
            }
            int iRound23 = Math.round(fWidth3);
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.left + iRound23, rect.top);
            path.lineTo(rect.right, rect.centerY());
            path.lineTo(rect.left + iRound23, rect.bottom);
            path.lineTo(rect.left, rect.bottom);
            path.lineTo((rect.width() + rect.left) - iRound23, rect.centerY());
            path.close();
            return path;
        }
        if (i10 == 99) {
            return f1.a.Y0(eVar, rect);
        }
        if (i10 == 182) {
            return f1.a.f1(eVar, rect);
        }
        if (i10 == 93) {
            return f1.a.j1(eVar, rect);
        }
        if (i10 == 94) {
            return f1.a.h1(eVar, rect);
        }
        float fWidth16 = 0.2f;
        switch (i10) {
            case 66:
                Float[] fArr4 = eVar.f17412l;
                if (fArr4 != null && fArr4.length >= 1) {
                    if (fArr4[0] != null) {
                        fWidth4 = fArr4[0].floatValue() * rect.width();
                    } else {
                        fWidth4 = rect.width() * 0.25f;
                    }
                    iRound2 = Math.round(fWidth4);
                    if (fArr4.length >= 2 && fArr4[1] != null) {
                        fHeight13 = rect.height();
                        fHeight2 = fArr4[1].floatValue();
                    }
                    int iRound24 = Math.round(fHeight2 * fHeight13);
                    path.moveTo(rect.left, rect.centerY());
                    path.lineTo(rect.left + iRound2, rect.top);
                    path.lineTo(rect.left + iRound2, rect.top + iRound24);
                    path.lineTo(rect.right, rect.top + iRound24);
                    path.lineTo(rect.right, rect.bottom - iRound24);
                    path.lineTo(rect.left + iRound2, rect.bottom - iRound24);
                    path.lineTo(rect.left + iRound2, rect.bottom);
                    path.close();
                    return path;
                }
                iRound2 = Math.round(rect.width() * 0.25f);
                fHeight2 = rect.height();
                int iRound25 = Math.round(fHeight2 * fHeight13);
                path.moveTo(rect.left, rect.centerY());
                path.lineTo(rect.left + iRound2, rect.top);
                path.lineTo(rect.left + iRound2, rect.top + iRound25);
                path.lineTo(rect.right, rect.top + iRound25);
                path.lineTo(rect.right, rect.bottom - iRound25);
                path.lineTo(rect.left + iRound2, rect.bottom - iRound25);
                path.lineTo(rect.left + iRound2, rect.bottom);
                path.close();
                return path;
            case 67:
                Float[] fArr5 = eVar.f17412l;
                if (fArr5 != null && fArr5.length >= 1) {
                    if (fArr5[0] != null) {
                        fWidth15 = rect.height();
                        fHeight3 = fArr5[0].floatValue();
                    } else {
                        fHeight3 = rect.height();
                    }
                    iRound3 = Math.round(fHeight3 * fWidth15);
                    if (fArr5.length >= 2 && fArr5[1] != null) {
                        fHeight13 = rect.width();
                        fWidth5 = fArr5[1].floatValue();
                    }
                    int iRound26 = Math.round(fWidth5 * fHeight13);
                    path.moveTo(rect.left + iRound26, rect.top);
                    path.lineTo(rect.right - iRound26, rect.top);
                    path.lineTo(rect.right - iRound26, rect.top + iRound3);
                    path.lineTo(rect.right, rect.top + iRound3);
                    path.lineTo(rect.centerX(), rect.bottom);
                    path.lineTo(rect.left, rect.top + iRound3);
                    path.lineTo(rect.left + iRound26, rect.top + iRound3);
                    path.close();
                    return path;
                }
                iRound3 = Math.round(rect.height() * 0.75f);
                fWidth5 = rect.width();
                int iRound27 = Math.round(fWidth5 * fHeight13);
                path.moveTo(rect.left + iRound27, rect.top);
                path.lineTo(rect.right - iRound27, rect.top);
                path.lineTo(rect.right - iRound27, rect.top + iRound3);
                path.lineTo(rect.right, rect.top + iRound3);
                path.lineTo(rect.centerX(), rect.bottom);
                path.lineTo(rect.left, rect.top + iRound3);
                path.lineTo(rect.left + iRound27, rect.top + iRound3);
                path.close();
                return path;
            case 68:
                Float[] fArr6 = eVar.f17412l;
                if (fArr6 != null && fArr6.length >= 1) {
                    if (fArr6[0] != null) {
                        fHeight4 = fArr6[0].floatValue() * rect.height();
                    } else {
                        fHeight4 = rect.height() * 0.25f;
                    }
                    iRound4 = Math.round(fHeight4);
                    if (fArr6.length >= 2 && fArr6[1] != null) {
                        fHeight13 = rect.width();
                        fWidth6 = fArr6[1].floatValue();
                    }
                    int iRound28 = Math.round(fWidth6 * fHeight13);
                    path.moveTo(rect.centerX(), rect.top);
                    path.lineTo(rect.right, rect.top + iRound4);
                    path.lineTo(rect.right - iRound28, rect.top + iRound4);
                    path.lineTo(rect.right - iRound28, rect.bottom);
                    path.lineTo(rect.left + iRound28, rect.bottom);
                    path.lineTo(rect.left + iRound28, rect.top + iRound4);
                    path.lineTo(rect.left, rect.top + iRound4);
                    path.close();
                    return path;
                }
                iRound4 = Math.round(rect.height() * 0.25f);
                fWidth6 = rect.width();
                int iRound29 = Math.round(fWidth6 * fHeight13);
                path.moveTo(rect.centerX(), rect.top);
                path.lineTo(rect.right, rect.top + iRound4);
                path.lineTo(rect.right - iRound29, rect.top + iRound4);
                path.lineTo(rect.right - iRound29, rect.bottom);
                path.lineTo(rect.left + iRound29, rect.bottom);
                path.lineTo(rect.left + iRound29, rect.top + iRound4);
                path.lineTo(rect.left, rect.top + iRound4);
                path.close();
                return path;
            case 69:
                Float[] fArr7 = eVar.f17412l;
                if (fArr7 != null && fArr7.length >= 1) {
                    if (fArr7[0] != null) {
                        fWidth16 = rect.width();
                        fWidth7 = fArr7[0].floatValue();
                    } else {
                        fWidth7 = rect.width();
                    }
                    iRound5 = Math.round(fWidth7 * fWidth16);
                    if (fArr7.length >= 2 && fArr7[1] != null) {
                        fHeight13 = rect.height();
                        fHeight5 = fArr7[1].floatValue();
                    }
                    int iRound30 = Math.round(fHeight5 * fHeight13);
                    path.moveTo(rect.left, rect.centerY());
                    path.lineTo(rect.left + iRound5, rect.top);
                    path.lineTo(rect.left + iRound5, rect.top + iRound30);
                    path.lineTo(rect.right - iRound5, rect.top + iRound30);
                    path.lineTo(rect.right - iRound5, rect.top);
                    path.lineTo(rect.right, rect.centerY());
                    path.lineTo(rect.right - iRound5, rect.bottom);
                    path.lineTo(rect.right - iRound5, rect.bottom - iRound30);
                    path.lineTo(rect.left + iRound5, rect.bottom - iRound30);
                    path.lineTo(rect.left + iRound5, rect.bottom);
                    path.close();
                    return path;
                }
                iRound5 = Math.round(rect.width() * 0.2f);
                fHeight5 = rect.height();
                int iRound31 = Math.round(fHeight5 * fHeight13);
                path.moveTo(rect.left, rect.centerY());
                path.lineTo(rect.left + iRound5, rect.top);
                path.lineTo(rect.left + iRound5, rect.top + iRound31);
                path.lineTo(rect.right - iRound5, rect.top + iRound31);
                path.lineTo(rect.right - iRound5, rect.top);
                path.lineTo(rect.right, rect.centerY());
                path.lineTo(rect.right - iRound5, rect.bottom);
                path.lineTo(rect.right - iRound5, rect.bottom - iRound31);
                path.lineTo(rect.left + iRound5, rect.bottom - iRound31);
                path.lineTo(rect.left + iRound5, rect.bottom);
                path.close();
                return path;
            case 70:
                Float[] fArr8 = eVar.f17412l;
                if (fArr8 != null && fArr8.length >= 1) {
                    if (fArr8[0] != null) {
                        fWidth8 = fArr8[0].floatValue() * rect.width();
                    } else {
                        fWidth8 = rect.width() * 0.25f;
                    }
                    iRound6 = Math.round(fWidth8);
                    if (fArr8.length >= 2 && fArr8[1] != null) {
                        fHeight13 = rect.height();
                        fHeight6 = fArr8[1].floatValue();
                    }
                    int iRound32 = Math.round(fHeight6 * fHeight13);
                    path.moveTo(rect.centerX(), rect.top);
                    path.lineTo(rect.right, rect.top + iRound32);
                    path.lineTo(rect.right - iRound6, rect.top + iRound32);
                    path.lineTo(rect.right - iRound6, rect.bottom - iRound32);
                    path.lineTo(rect.right, rect.bottom - iRound32);
                    path.lineTo(rect.centerX(), rect.bottom);
                    path.lineTo(rect.left, rect.bottom - iRound32);
                    path.lineTo(rect.left + iRound6, rect.bottom - iRound32);
                    path.lineTo(rect.left + iRound6, rect.top + iRound32);
                    path.lineTo(rect.left, rect.top + iRound32);
                    path.close();
                    return path;
                }
                iRound6 = Math.round(rect.width() * 0.25f);
                fHeight6 = rect.height();
                int iRound33 = Math.round(fHeight6 * fHeight13);
                path.moveTo(rect.centerX(), rect.top);
                path.lineTo(rect.right, rect.top + iRound33);
                path.lineTo(rect.right - iRound6, rect.top + iRound33);
                path.lineTo(rect.right - iRound6, rect.bottom - iRound33);
                path.lineTo(rect.right, rect.bottom - iRound33);
                path.lineTo(rect.centerX(), rect.bottom);
                path.lineTo(rect.left, rect.bottom - iRound33);
                path.lineTo(rect.left + iRound6, rect.bottom - iRound33);
                path.lineTo(rect.left + iRound6, rect.top + iRound33);
                path.lineTo(rect.left, rect.top + iRound33);
                path.close();
                return path;
            default:
                float fWidth17 = 0.33f;
                float fWidth18 = 0.17f;
                float fHeight14 = 0.375f;
                switch (i10) {
                    case 76:
                        Float[] fArr9 = eVar.f17412l;
                        if (fArr9 == null || fArr9.length < 1) {
                            int iRound34 = Math.round(rect.height() * 0.3f);
                            int iRound35 = Math.round(rect.height() * 0.4f);
                            int iRound36 = Math.round(rect.width() * 0.2f);
                            int iRound37 = Math.round(rect.width() * 0.3f);
                            iRound7 = Math.round(rect.width() * 0.4f);
                            iRound8 = iRound36;
                            iE = iRound34;
                            iRound9 = Math.round(rect.height() * 0.2f);
                            iE2 = iRound35;
                            iRound10 = iRound37;
                        } else {
                            if (fArr9[0] != null) {
                                iE = i.e(fArr9[0], rect.height());
                                iRound10 = i.e(fArr9[0], rect.width());
                            } else {
                                int iRound38 = Math.round(rect.height() * 0.3f);
                                iRound10 = Math.round(rect.width() * 0.3f);
                                iE = iRound38;
                            }
                            if (fArr9.length < 2 || fArr9[1] == null) {
                                int iRound39 = Math.round(rect.height() * 0.4f);
                                iRound7 = Math.round(rect.width() * 0.4f);
                                iE2 = iRound39;
                            } else {
                                iE2 = i.e(fArr9[1], rect.height());
                                iRound7 = i.e(fArr9[1], rect.width());
                            }
                            if (fArr9.length < 3 || fArr9[2] == null) {
                                iRound8 = Math.round(rect.width() * 0.2f);
                                iRound9 = Math.round(rect.height() * 0.2f);
                            } else {
                                iRound8 = i.e(fArr9[2], rect.width());
                                iRound9 = i.e(fArr9[2], rect.height());
                            }
                        }
                        path.moveTo(rect.left + iRound7, rect.bottom - iE2);
                        path.lineTo(rect.left + iRound8, rect.bottom - iE2);
                        path.lineTo(rect.left + iRound8, rect.bottom - iE);
                        path.lineTo(rect.left, rect.centerY());
                        path.lineTo(rect.left + iRound8, rect.top + iE);
                        path.lineTo(rect.left + iRound8, rect.top + iE2);
                        path.lineTo(rect.left + iRound7, rect.top + iE2);
                        path.lineTo(rect.left + iRound7, rect.top + iRound9);
                        path.lineTo(rect.left + iRound10, rect.top + iRound9);
                        path.lineTo(rect.centerX(), rect.top);
                        path.lineTo(rect.right - iRound10, rect.top + iRound9);
                        path.lineTo(rect.right - iRound7, rect.top + iRound9);
                        path.lineTo(rect.right - iRound7, rect.top + iE2);
                        path.lineTo(rect.right - iRound8, rect.top + iE2);
                        path.lineTo(rect.right - iRound8, rect.top + iE);
                        path.lineTo(rect.right, rect.centerY());
                        path.lineTo(rect.right - iRound8, rect.bottom - iE);
                        path.lineTo(rect.right - iRound8, rect.bottom - iE2);
                        path.lineTo(rect.right - iRound7, rect.bottom - iE2);
                        path.lineTo(rect.right - iRound7, rect.bottom - iRound9);
                        path.lineTo(rect.right - iRound10, rect.bottom - iRound9);
                        path.lineTo(rect.centerX(), rect.bottom);
                        path.lineTo(rect.left + iRound10, rect.bottom - iRound9);
                        path.lineTo(rect.left + iRound7, rect.bottom - iRound9);
                        path.close();
                        return path;
                    case 77:
                        Float[] fArr10 = eVar.f17412l;
                        if (fArr10 != null && fArr10.length >= 1) {
                            if (fArr10[0] != null) {
                                fWidth17 = rect.width();
                                fWidth9 = fArr10[0].floatValue();
                            } else {
                                fWidth9 = rect.width();
                            }
                            iRound11 = Math.round(fWidth9 * fWidth17);
                            if (fArr10.length < 2 || fArr10[1] == null) {
                                fHeight8 = rect.height();
                            } else {
                                fHeight13 = rect.height();
                                fHeight8 = fArr10[1].floatValue();
                            }
                            iRound12 = Math.round(fHeight8 * fHeight13);
                            if (fArr10.length < 3 || fArr10[2] == null) {
                                fWidth10 = rect.width();
                            } else {
                                fWidth18 = rect.width();
                                fWidth10 = fArr10[2].floatValue();
                            }
                            iRound13 = Math.round(fWidth10 * fWidth18);
                            if (fArr10.length >= 4 && fArr10[3] != null) {
                                fHeight14 = rect.height();
                                fHeight7 = fArr10[3].floatValue();
                            }
                            int iRound40 = Math.round(fHeight7 * fHeight14);
                            path.moveTo(rect.left, rect.centerY());
                            path.lineTo(rect.left + iRound13, rect.top + iRound12);
                            path.lineTo(rect.left + iRound13, rect.top + iRound40);
                            path.lineTo(rect.left + iRound11, rect.top + iRound40);
                            path.lineTo(rect.left + iRound11, rect.top);
                            path.lineTo(rect.right, rect.top);
                            path.lineTo(rect.right, rect.bottom);
                            path.lineTo(rect.left + iRound11, rect.bottom);
                            path.lineTo(rect.left + iRound11, rect.bottom - iRound40);
                            path.lineTo(rect.left + iRound13, rect.bottom - iRound40);
                            path.lineTo(rect.left + iRound13, rect.bottom - iRound12);
                            path.close();
                            return path;
                        }
                        iRound11 = Math.round(rect.width() * 0.33f);
                        iRound12 = Math.round(rect.height() * 0.25f);
                        iRound13 = Math.round(rect.width() * 0.17f);
                        fHeight7 = rect.height();
                        int iRound41 = Math.round(fHeight7 * fHeight14);
                        path.moveTo(rect.left, rect.centerY());
                        path.lineTo(rect.left + iRound13, rect.top + iRound12);
                        path.lineTo(rect.left + iRound13, rect.top + iRound41);
                        path.lineTo(rect.left + iRound11, rect.top + iRound41);
                        path.lineTo(rect.left + iRound11, rect.top);
                        path.lineTo(rect.right, rect.top);
                        path.lineTo(rect.right, rect.bottom);
                        path.lineTo(rect.left + iRound11, rect.bottom);
                        path.lineTo(rect.left + iRound11, rect.bottom - iRound41);
                        path.lineTo(rect.left + iRound13, rect.bottom - iRound41);
                        path.lineTo(rect.left + iRound13, rect.bottom - iRound12);
                        path.close();
                        return path;
                    case 78:
                        Float[] fArr11 = eVar.f17412l;
                        float fWidth19 = 0.83f;
                        float fWidth20 = 0.67f;
                        if (fArr11 != null && fArr11.length >= 1) {
                            if (fArr11[0] != null) {
                                fWidth20 = rect.width();
                                fWidth11 = fArr11[0].floatValue();
                            } else {
                                fWidth11 = rect.width();
                            }
                            iRound14 = Math.round(fWidth11 * fWidth20);
                            if (fArr11.length < 2 || fArr11[1] == null) {
                                fHeight10 = rect.height();
                            } else {
                                fHeight13 = rect.height();
                                fHeight10 = fArr11[1].floatValue();
                            }
                            iRound15 = Math.round(fHeight10 * fHeight13);
                            if (fArr11.length < 3 || fArr11[2] == null) {
                                fWidth12 = rect.width();
                            } else {
                                fWidth19 = rect.width();
                                fWidth12 = fArr11[2].floatValue();
                            }
                            iRound16 = Math.round(fWidth12 * fWidth19);
                            if (fArr11.length >= 4 && fArr11[3] != null) {
                                fHeight14 = rect.height();
                                fHeight9 = fArr11[3].floatValue();
                            }
                            int iRound42 = Math.round(fHeight9 * fHeight14);
                            path.moveTo(rect.left, rect.top);
                            path.lineTo(rect.left + iRound14, rect.top);
                            path.lineTo(rect.left + iRound14, rect.top + iRound42);
                            path.lineTo(rect.left + iRound16, rect.top + iRound42);
                            path.lineTo(rect.left + iRound16, rect.top + iRound15);
                            path.lineTo(rect.right, rect.centerY());
                            path.lineTo(rect.left + iRound16, rect.bottom - iRound15);
                            path.lineTo(rect.left + iRound16, rect.bottom - iRound42);
                            path.lineTo(rect.left + iRound14, rect.bottom - iRound42);
                            path.lineTo(rect.left + iRound14, rect.bottom);
                            path.lineTo(rect.left, rect.bottom);
                            path.close();
                            return path;
                        }
                        iRound14 = Math.round(rect.width() * 0.67f);
                        iRound15 = Math.round(rect.height() * 0.25f);
                        iRound16 = Math.round(rect.width() * 0.83f);
                        fHeight9 = rect.height();
                        int iRound43 = Math.round(fHeight9 * fHeight14);
                        path.moveTo(rect.left, rect.top);
                        path.lineTo(rect.left + iRound14, rect.top);
                        path.lineTo(rect.left + iRound14, rect.top + iRound43);
                        path.lineTo(rect.left + iRound16, rect.top + iRound43);
                        path.lineTo(rect.left + iRound16, rect.top + iRound15);
                        path.lineTo(rect.right, rect.centerY());
                        path.lineTo(rect.left + iRound16, rect.bottom - iRound15);
                        path.lineTo(rect.left + iRound16, rect.bottom - iRound43);
                        path.lineTo(rect.left + iRound14, rect.bottom - iRound43);
                        path.lineTo(rect.left + iRound14, rect.bottom);
                        path.lineTo(rect.left, rect.bottom);
                        path.close();
                        return path;
                    case 79:
                        Float[] fArr12 = eVar.f17412l;
                        if (fArr12 != null && fArr12.length >= 1) {
                            if (fArr12[0] != null) {
                                fWidth17 = rect.height();
                                fHeight11 = fArr12[0].floatValue();
                            } else {
                                fHeight11 = rect.height();
                            }
                            iRound17 = Math.round(fHeight11 * fWidth17);
                            if (fArr12.length < 2 || fArr12[1] == null) {
                                fWidth14 = rect.width();
                            } else {
                                fHeight13 = rect.width();
                                fWidth14 = fArr12[1].floatValue();
                            }
                            iRound18 = Math.round(fWidth14 * fHeight13);
                            if (fArr12.length < 3 || fArr12[2] == null) {
                                fHeight12 = rect.height();
                            } else {
                                fWidth18 = rect.height();
                                fHeight12 = fArr12[2].floatValue();
                            }
                            iRound19 = Math.round(fHeight12 * fWidth18);
                            if (fArr12.length >= 4 && fArr12[3] != null) {
                                fHeight14 = rect.width();
                                fWidth13 = fArr12[3].floatValue();
                            }
                            int iRound44 = Math.round(fWidth13 * fHeight14);
                            path.moveTo(rect.left, rect.bottom);
                            path.lineTo(rect.left, rect.top + iRound17);
                            path.lineTo(rect.left + iRound44, rect.top + iRound17);
                            path.lineTo(rect.left + iRound44, rect.top + iRound19);
                            path.lineTo(rect.left + iRound18, rect.top + iRound19);
                            path.lineTo(rect.centerX(), rect.top);
                            path.lineTo(rect.right - iRound18, rect.top + iRound19);
                            path.lineTo(rect.right - iRound44, rect.top + iRound19);
                            path.lineTo(rect.right - iRound44, rect.top + iRound17);
                            path.lineTo(rect.right, rect.top + iRound17);
                            path.lineTo(rect.right, rect.bottom);
                            path.close();
                            return path;
                        }
                        iRound17 = Math.round(rect.height() * 0.33f);
                        iRound18 = Math.round(rect.width() * 0.25f);
                        iRound19 = Math.round(rect.height() * 0.17f);
                        fWidth13 = rect.width();
                        int iRound45 = Math.round(fWidth13 * fHeight14);
                        path.moveTo(rect.left, rect.bottom);
                        path.lineTo(rect.left, rect.top + iRound17);
                        path.lineTo(rect.left + iRound45, rect.top + iRound17);
                        path.lineTo(rect.left + iRound45, rect.top + iRound19);
                        path.lineTo(rect.left + iRound18, rect.top + iRound19);
                        path.lineTo(rect.centerX(), rect.top);
                        path.lineTo(rect.right - iRound18, rect.top + iRound19);
                        path.lineTo(rect.right - iRound45, rect.top + iRound19);
                        path.lineTo(rect.right - iRound45, rect.top + iRound17);
                        path.lineTo(rect.right, rect.top + iRound17);
                        path.lineTo(rect.right, rect.bottom);
                        path.close();
                        return path;
                    case 80:
                        return f1.a.d1(eVar, rect);
                    case 81:
                        return f1.a.e1(eVar, rect);
                    case 82:
                        return f1.a.k1(eVar, rect);
                    case 83:
                        return f1.a.i1(eVar, rect);
                    default:
                        switch (i10) {
                            case 89:
                                return f1.a.g1(eVar, rect);
                            case 90:
                                return f1.a.X0(eVar, rect);
                            case 91:
                                return f1.a.W0(eVar, rect);
                            default:
                                switch (i10) {
                                    case 101:
                                        return f1.a.l1(rect);
                                    case 102:
                                        return f1.a.b1(eVar, rect);
                                    case 103:
                                        return f1.a.a1(eVar, rect);
                                    case 104:
                                        return f1.a.c1(eVar, rect);
                                    case 105:
                                        return f1.a.Z0(eVar, rect);
                                    default:
                                        return new Path();
                                }
                        }
                }
        }
    }

    public static void M0(Parcel parcel, int i10, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeStringArray(strArr);
        T0(parcel, iQ0);
    }

    public static int N(String str) {
        if (str != null && !str.equals("med")) {
            if (str.equals("sm")) {
                return 0;
            }
            if (str.equals("lg")) {
                return 2;
            }
        }
        return 1;
    }

    public static void N0(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeStringList(list);
        T0(parcel, iQ0);
    }

    public static String O(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    public static void O0(Parcel parcel, int i10, Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                V0(parcel, parcelable, i11);
            }
        }
        T0(parcel, iQ0);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:147:0x0245  */
    /* JADX WARN: Code duplicated, block: B:148:0x024b  */
    /* JADX WARN: Code duplicated, block: B:151:0x025a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0266  */
    /* JADX WARN: Code duplicated, block: B:158:0x028c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0296  */
    /* JADX WARN: Code duplicated, block: B:163:0x029c  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:74:0x014c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0153  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:85:0x017a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0199  */
    /* JADX WARN: Code duplicated, block: B:93:0x019f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac  */
    public static w1.e P(androidx.appcompat.widget.wps.system.g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element, Rectangle rectangle, Map map, int i10, boolean z10) {
        Element element2;
        Float[] fArr;
        p1.b bVarN0;
        Element element3;
        Element element4;
        Float[] fArr2;
        String str;
        boolean z11;
        p1.b bVar;
        boolean z12;
        int i11;
        r1.c cVar;
        Element element5;
        int i12;
        w1.h hVar;
        Element element6;
        String str2;
        Element element7;
        byte b10;
        byte b11;
        w1.e eVar;
        w1.e eVar2;
        int iRound;
        Element element8;
        boolean z13;
        String strAttributeValue;
        if (rectangle == null || element == null || (element2 = element.element("spPr")) == null) {
            return null;
        }
        String placeholderName = ReaderKit.instance().getPlaceholderName(element);
        String name = element.getName();
        int iX = name.equals("cxnSp") ? 20 : (placeholderName == null || !(placeholderName.contains("Text Box") || placeholderName.contains("TextBox"))) ? UnknownRecord.BITMAP_00E9 : 1;
        Element element9 = element2.element("prstGeom");
        if (element9 != null) {
            if (element9.attribute("prst") != null && (strAttributeValue = element9.attributeValue("prst")) != null && strAttributeValue.length() > 0) {
                iX = fd.b.x(strAttributeValue);
            }
            Element element10 = element9.element("avLst");
            if (element10 != null) {
                List listElements = element10.elements("gd");
                if (listElements.size() > 0) {
                    fArr = new Float[listElements.size()];
                    for (int i13 = 0; i13 < listElements.size(); i13++) {
                        fArr[i13] = Float.valueOf(Float.parseFloat(((Element) listElements.get(i13)).attributeValue("fmla").substring(4)) / 100000.0f);
                    }
                }
            }
            if (element2.element("noFill") == null || name.equals("cxnSp")) {
                bVarN0 = null;
            } else {
                bVarN0 = n0(gVar, zipPackage, packagePart, element2, map);
                if (bVarN0 == null && iX != 19 && iX != 185 && iX != 85 && iX != 86 && iX != 186 && iX != 87 && iX != 88 && iX != 233) {
                    bVarN0 = n0(gVar, zipPackage, packagePart, element.element("style"), map);
                }
            }
            element3 = element.element("spPr").element("ln");
            element4 = element.element("style");
            fArr2 = fArr;
            str = "w";
            if (element3 != null) {
                if (element3.attributeValue("w") != null) {
                    float f10 = Integer.parseInt(element3.attributeValue("w"));
                    boolean z14 = x1.a.f18666a;
                    iRound = Math.round((f10 * 96.0f) / 914400.0f);
                } else {
                    iRound = 1;
                }
                element8 = element3.element("prstDash");
                if (element8 != null || "solid".equalsIgnoreCase(element8.attributeValue("val"))) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (element3.element("noFill") == null) {
                    bVar = n0(gVar, zipPackage, packagePart, element3, map);
                    if (bVar == null && element4 != null && element4.element("lnRef") != null) {
                        bVar = new p1.b();
                        bVar.f15138c = (byte) 0;
                        bVar.d = R(map, element4.element("lnRef"));
                    }
                } else {
                    bVar = null;
                }
                z12 = z13;
                i11 = iRound;
                z11 = false;
            } else {
                str = "w";
                if (element4 != null || element4.element("lnRef") == null) {
                    z11 = false;
                    bVar = null;
                } else {
                    bVar = new p1.b();
                    z11 = false;
                    bVar.f15138c = (byte) 0;
                    bVar.d = R(map, element4.element("lnRef"));
                }
                z12 = false;
                i11 = 1;
            }
            if (bVar != null) {
                r1.c cVar2 = new r1.c();
                cVar2.f15682b = bVar;
                cVar2.f15680a = i11;
                cVar2.f15683c = z12;
                cVar = cVar2;
            } else {
                cVar = null;
            }
            element5 = element2.element("ln");
            Element element11 = element.element("style");
            if (element5 != null ? !(element11 == null || element11.element("lnRef") == null) : element5.element("noFill") == null) {
                z11 = true;
            }
            i12 = 20;
            if (iX != 20) {
                if (iX == 32 && (rectangle.width == 0 || rectangle.height == 0)) {
                    return null;
                }
                i12 = 20;
            }
            if (iX != i12 || iX == 32 || iX == 34 || iX == 38) {
                if (i10 == 0) {
                    hVar = new p();
                } else {
                    hVar = new w1.h();
                }
                hVar.f17411k = iX;
                hVar.d = rectangle;
                hVar.f17412l = fArr2;
                hVar.f17405i = cVar;
                eVar = hVar;
                if (element5 != null) {
                    element6 = element5.element("headEnd");
                    if (element6 != null || element6.attribute("type") == null || (b11 = w1.d.b(element6.attributeValue("type"))) == 0) {
                        str2 = str;
                    } else {
                        str2 = str;
                        hVar.o(b11, w1.d.a(element6.attributeValue(str2)), w1.d.a(element6.attributeValue("len")));
                    }
                    element7 = element5.element("tailEnd");
                    eVar = hVar;
                    if (element7 != null) {
                        eVar = hVar;
                        if (element7.attribute("type") != null) {
                            b10 = w1.d.b(element7.attributeValue("type"));
                            eVar = hVar;
                            if (b10 != 0) {
                                hVar.n(b10, w1.d.a(element7.attributeValue(str2)), w1.d.a(element7.attributeValue("len")));
                                eVar = hVar;
                            }
                        }
                    }
                }
            } else {
                if (iX == 233) {
                    w1.c pVar = i10 == 0 ? new p() : new w1.c();
                    m0(pVar, element, bVarN0, z11, cVar != null ? cVar.f15682b : null, element5, rectangle);
                    pVar.f17411k = iX;
                    pVar.f17405i = cVar;
                    ReaderKit.instance().processRotation(element2, pVar);
                    return pVar;
                }
                if (!z10 && bVarN0 == 0 && !z11) {
                    return null;
                }
                if (i10 == 0) {
                    p pVar2 = new p();
                    pVar2.f17411k = iX;
                    eVar2 = pVar2;
                } else {
                    eVar2 = new w1.e(iX);
                }
                eVar2.d = rectangle;
                if (bVarN0 != 0) {
                    eVar2.f17400c = bVarN0;
                }
                if (cVar != null) {
                    eVar2.f17405i = cVar;
                }
                eVar2.f17412l = fArr2;
                eVar = eVar2;
            }
            ReaderKit.instance().processRotation(element2, eVar);
            return eVar;
        }
        if (element2.element("custGeom") != null) {
            iX = UnknownRecord.BITMAP_00E9;
        }
        fArr = null;
        if (element2.element("noFill") == null) {
            bVarN0 = null;
        } else {
            bVarN0 = null;
        }
        element3 = element.element("spPr").element("ln");
        element4 = element.element("style");
        fArr2 = fArr;
        str = "w";
        if (element3 != null) {
            if (element3.attributeValue("w") != null) {
                float f11 = Integer.parseInt(element3.attributeValue("w"));
                boolean z15 = x1.a.f18666a;
                iRound = Math.round((f11 * 96.0f) / 914400.0f);
            } else {
                iRound = 1;
            }
            element8 = element3.element("prstDash");
            if (element8 != null) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (element3.element("noFill") == null) {
                bVar = n0(gVar, zipPackage, packagePart, element3, map);
                if (bVar == null) {
                    bVar = new p1.b();
                    bVar.f15138c = (byte) 0;
                    bVar.d = R(map, element4.element("lnRef"));
                }
            } else {
                bVar = null;
            }
            z12 = z13;
            i11 = iRound;
            z11 = false;
        } else {
            str = "w";
            if (element4 != null) {
                z11 = false;
                bVar = null;
            } else {
                z11 = false;
                bVar = null;
            }
            z12 = false;
            i11 = 1;
        }
        if (bVar != null) {
            r1.c cVar3 = new r1.c();
            cVar3.f15682b = bVar;
            cVar3.f15680a = i11;
            cVar3.f15683c = z12;
            cVar = cVar3;
        } else {
            cVar = null;
        }
        element5 = element2.element("ln");
        Element element12 = element.element("style");
        if (element5 != null) {
            z11 = true;
        }
        i12 = 20;
        if (iX != 20) {
            if (iX == 32) {
            }
            i12 = 20;
        }
        if (iX != i12) {
            if (i10 == 0) {
                hVar = new p();
            } else {
                hVar = new w1.h();
            }
            hVar.f17411k = iX;
            hVar.d = rectangle;
            hVar.f17412l = fArr2;
            hVar.f17405i = cVar;
            eVar = hVar;
            if (element5 != null) {
                element6 = element5.element("headEnd");
                if (element6 != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                element7 = element5.element("tailEnd");
                eVar = hVar;
                if (element7 != null) {
                    eVar = hVar;
                    if (element7.attribute("type") != null) {
                        b10 = w1.d.b(element7.attributeValue("type"));
                        eVar = hVar;
                        if (b10 != 0) {
                            hVar.n(b10, w1.d.a(element7.attributeValue(str2)), w1.d.a(element7.attributeValue("len")));
                            eVar = hVar;
                        }
                    }
                }
            }
        } else {
            if (i10 == 0) {
                hVar = new p();
            } else {
                hVar = new w1.h();
            }
            hVar.f17411k = iX;
            hVar.d = rectangle;
            hVar.f17412l = fArr2;
            hVar.f17405i = cVar;
            eVar = hVar;
            if (element5 != null) {
                element6 = element5.element("headEnd");
                if (element6 != null) {
                    str2 = str;
                } else {
                    str2 = str;
                }
                element7 = element5.element("tailEnd");
                eVar = hVar;
                if (element7 != null) {
                    eVar = hVar;
                    if (element7.attribute("type") != null) {
                        b10 = w1.d.b(element7.attributeValue("type"));
                        eVar = hVar;
                        if (b10 != 0) {
                            hVar.n(b10, w1.d.a(element7.attributeValue(str2)), w1.d.a(element7.attributeValue("len")));
                            eVar = hVar;
                        }
                    }
                }
            }
        }
        ReaderKit.instance().processRotation(element2, eVar);
        return eVar;
    }

    public static void P0(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iQ0 = Q0(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcelable parcelable = (Parcelable) list.get(i11);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                V0(parcel, parcelable, 0);
            }
        }
        T0(parcel, iQ0);
    }

    public static String Q(String str, String str2) {
        return str + '_' + str2;
    }

    public static int Q0(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e9 A[PHI: r7
  0x00e9: PHI (r7v25 java.lang.String) = (r7v1 java.lang.String), (r7v2 java.lang.String) binds: [B:42:0x00e7, B:47:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    public static int R(Map map, Element element) {
        int iRgb;
        double d10;
        double d11;
        String strAttributeValue;
        int iIntValue = -16777216;
        if (element.element("srgbClr") != null) {
            return ((int) Long.parseLong(element.element("srgbClr").attributeValue("val"), 16)) | (-16777216);
        }
        Element element2 = element.element("scrgbClr");
        if (element2 != null) {
            return a0.b.r((Integer.parseInt(element2.attributeValue(ADRequestList.ORDER_R)) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100, (Integer.parseInt(element2.attributeValue("g")) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100, (Integer.parseInt(element2.attributeValue("b")) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100);
        }
        if (element.element("schemeClr") == null && element.element("prstClr") == null) {
            if (element.element("sysClr") != null) {
                return Integer.parseInt(element.element("sysClr").attributeValue("lastClr"), 16) | (-16777216);
            }
        } else if (map != null && map.size() > 0) {
            Element element3 = element.element("schemeClr");
            if (element3 == null) {
                element3 = element.element("prstClr");
            }
            String strAttributeValue2 = element3.attributeValue("val");
            if (!"black".equals(strAttributeValue2)) {
                if ("red".equals(strAttributeValue2)) {
                    iIntValue = -65536;
                } else if ("gray".equals(strAttributeValue2)) {
                    iIntValue = -7829368;
                } else if ("blue".equals(strAttributeValue2)) {
                    iIntValue = -16776961;
                } else {
                    iIntValue = "green".equals(strAttributeValue2) ? -16711936 : -1;
                }
            }
            if (iIntValue == -1) {
                iIntValue = ((Integer) map.get(strAttributeValue2)).intValue();
            }
            String str = "tint";
            double d12 = 100000.0d;
            if (element3.element("tint") != null) {
                d10 = Integer.parseInt(element3.element(str).attributeValue("val"));
                d11 = d10 / d12;
                iRgb = Color.rgb(a0.b.f(d11, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            } else {
                str = "lumOff";
                if (element3.element("lumOff") != null) {
                    d10 = Integer.parseInt(element3.element(str).attributeValue("val"));
                } else if (element3.element("lumMod") != null) {
                    d11 = (((double) Integer.parseInt(element3.element("lumMod").attributeValue("val"))) / 100000.0d) - 1.0d;
                    iRgb = Color.rgb(a0.b.f(d11, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
                } else if (element3.element("shade") != null) {
                    d10 = -Integer.parseInt(element3.element("shade").attributeValue("val"));
                    d12 = 200000.0d;
                } else {
                    iRgb = iIntValue;
                }
                d11 = d10 / d12;
                iRgb = Color.rgb(a0.b.f(d11, Color.red(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.green(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d11, Color.blue(iIntValue) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            return (element3.element("alpha") == null || (strAttributeValue = element3.element("alpha").attributeValue("val")) == null) ? iRgb : (iRgb & 16777215) | (((int) ((Integer.parseInt(strAttributeValue) / 100000.0f) * 255.0f)) << 24);
        }
        return -1;
    }

    public static /* synthetic */ boolean R0(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String S(int i10) {
        String str = "";
        while (i10 >= 0) {
            str = ((char) (((char) (i10 % 26)) + 'A')) + str;
            i10 = (i10 / 26) - 1;
        }
        return str;
    }

    public static String S0(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            String str2 = strArr[i10];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i10];
            }
        }
        return null;
    }

    public static String T(Context context) {
        int length;
        kotlin.jvm.internal.f.f(context, "context");
        try {
            Object systemService = context.getSystemService("storage");
            Class<?> cls = Class.forName("android.os.storage.StorageVolume");
            Method method = systemService.getClass().getMethod("getVolumeList", new Class[0]);
            kotlin.jvm.internal.f.e(method, "storageManager.javaClass.getMethod(\"getVolumeList\")");
            Method method2 = cls.getMethod("isRemovable", new Class[0]);
            kotlin.jvm.internal.f.e(method2, "storageVolumeClass.getMethod(\"isRemovable\")");
            Object objInvoke = method.invoke(systemService, new Object[0]);
            if (objInvoke != null && (length = Array.getLength(objInvoke)) > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    Object obj = Array.get(objInvoke, i10);
                    Object objInvoke2 = method2.invoke(obj, new Object[0]);
                    if (objInvoke2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    if (((Boolean) objInvoke2).booleanValue()) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            Method method3 = cls.getMethod("getDirectory", new Class[0]);
                            kotlin.jvm.internal.f.e(method3, "storageVolumeClass.getMethod(\"getDirectory\")");
                            Object objInvoke3 = method3.invoke(obj, new Object[0]);
                            if (objInvoke3 == null) {
                                return null;
                            }
                            return ((File) objInvoke3).getAbsolutePath();
                        }
                        Method method4 = cls.getMethod("getPath", new Class[0]);
                        kotlin.jvm.internal.f.e(method4, "storageVolumeClass.getMethod(\"getPath\")");
                        Object objInvoke4 = method4.invoke(obj, new Object[0]);
                        if (objInvoke4 != null) {
                            return (String) objInvoke4;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            fd.b.P("aauges", th2);
        }
        return null;
    }

    public static void T0(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    public static String U(Context context, long j10) {
        kotlin.jvm.internal.f.f(context, "context");
        try {
            if (j10 < 1024) {
                int i10 = Build.VERSION.SDK_INT;
                Configuration configuration = context.getResources().getConfiguration();
                String str = String.format(i10 >= 24 ? configuration.getLocales().get(0) : configuration.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j10)}, 1));
                kotlin.jvm.internal.f.e(str, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(" B", str);
            }
            if (j10 < 1048576) {
                float f10 = (j10 * 1.0f) / 1024;
                int i11 = Build.VERSION.SDK_INT;
                Configuration configuration2 = context.getResources().getConfiguration();
                String str2 = String.format(i11 >= 24 ? configuration2.getLocales().get(0) : configuration2.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                kotlin.jvm.internal.f.e(str2, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(" KB", str2);
            }
            float f11 = j10 * 1.0f;
            if (j10 < 1073741824) {
                float f12 = f11 / 1048576;
                int i12 = Build.VERSION.SDK_INT;
                Configuration configuration3 = context.getResources().getConfiguration();
                String str3 = String.format(i12 >= 24 ? configuration3.getLocales().get(0) : configuration3.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f12)}, 1));
                kotlin.jvm.internal.f.e(str3, "java.lang.String.format(locale, format, *args)");
                return kotlin.jvm.internal.f.j(" MB", str3);
            }
            float f13 = f11 / 1073741824;
            int i13 = Build.VERSION.SDK_INT;
            Configuration configuration4 = context.getResources().getConfiguration();
            String str4 = String.format(i13 >= 24 ? configuration4.getLocales().get(0) : configuration4.locale, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f13)}, 1));
            kotlin.jvm.internal.f.e(str4, "java.lang.String.format(locale, format, *args)");
            return kotlin.jvm.internal.f.j(" GB", str4);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public static String U0(Context context, String str) {
        com.google.android.gms.common.internal.l.h(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = g4.a(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier != 0) {
            try {
                return resources.getString(identifier);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }

    public static int V(i2.e eVar, i2.e eVar2) {
        int iB = ((i2.b) eVar2).b((short) 3, true);
        if (iB == Integer.MIN_VALUE && (iB = ((i2.b) eVar).b((short) 3, true)) == Integer.MIN_VALUE) {
            return -16777216;
        }
        return iB;
    }

    public static void V0(Parcel parcel, Parcelable parcelable, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int W(i2.e eVar, i2.e eVar2) {
        int iB = ((i2.b) eVar2).b((short) 9, true);
        return (iB == Integer.MIN_VALUE && (iB = ((i2.b) eVar).b((short) 9, true)) == Integer.MIN_VALUE) ? V(eVar, eVar2) : iB;
    }

    public static n4.i X(String str) {
        n4.i iVar = new n4.i();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                iVar.f14729b = jSONObject.optInt("sortType");
                iVar.f14730c = jSONObject.optInt("orderBy");
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return iVar;
    }

    public static String Y(n4.i iVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            int i10 = iVar.f14729b;
            if (i10 == 0) {
                i10 = 2;
            }
            jSONObject.put("sortType", i10);
            int i11 = iVar.f14730c;
            if (i11 == 0) {
                i11 = 11;
            }
            jSONObject.put("orderBy", i11);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static boolean Z(i2.e eVar, short s10) {
        return ((i2.b) eVar).b(s10, true) != Integer.MIN_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public static int a0(String str) {
        byte b10;
        String str2 = str;
        if (str2 == null) {
            return -1;
        }
        ArrayList<n.a> arrayList = n.f13403a;
        switch (str.hashCode()) {
            case -1007807498:
                if (!str2.equals("audio/x-flac")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -586683234:
                if (!str2.equals("audio/x-wav")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case 187090231:
                if (!str2.equals("audio/mp3")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                str2 = "audio/flac";
                break;
            case 1:
                str2 = "audio/wav";
                break;
            case 2:
                str2 = "audio/mpeg";
                break;
        }
        switch (str2) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/jpeg":
                return 14;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "text/vtt":
                return 13;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int b0(Map map) {
        List list = (List) map.get("Content-Type");
        return a0((list == null || list.isEmpty()) ? null : (String) list.get(0));
    }

    public static int c0(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    public static boolean d0(int i10, n2.d dVar) {
        short s10 = dVar.f14684k;
        if (s10 == 1) {
            return true;
        }
        if (s10 == 2) {
            return dVar.f14678e == i10;
        }
        n2.a aVar = dVar.f14687n;
        if (aVar != null && aVar.g() >= 0) {
            l2.a aVarG = dVar.g(aVar.g());
            if (aVarG.f13710b <= i10 && aVarG.d >= i10) {
                return true;
            }
        } else if (dVar.f14678e == i10) {
            return true;
        }
        return false;
    }

    public static boolean e0(int i10, n2.d dVar) {
        short s10 = dVar.f14684k;
        if (s10 == 2) {
            return true;
        }
        if (s10 == 1) {
            return dVar.d == i10;
        }
        n2.a aVar = dVar.f14687n;
        if (aVar != null && aVar.g() >= 0) {
            l2.a aVarG = dVar.g(aVar.g());
            if (aVarG.f13709a <= i10 && aVarG.f13711c >= i10) {
                return true;
            }
        } else if (dVar.d == i10) {
            return true;
        }
        return false;
    }

    public static boolean f0(XmlPullParser xmlPullParser, String str) {
        return (xmlPullParser.getEventType() == 3) && xmlPullParser.getName().equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static boolean g0(Context context) {
        int i10;
        if (f41z == -1) {
            if (tg.e.f(context).getBoolean("mute_voice", false)) {
                i10 = 1;
            } else {
                if (tg.e.b(0, context, null, "isMuted") == 1) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            }
            f41z = i10;
        }
        return f41z == 1;
    }

    public static int h(int i10) {
        if (i10 == -1 || i10 == 16777215) {
            return -16777216;
        }
        int i11 = i10 & 16777215;
        return ((i11 & FunctionEval.FunctionID.EXTERNAL_FUNC) << 16) | (-16777216) | (65280 & i11) | ((i11 & 16711680) >> 16);
    }

    public static boolean h0(XmlPullParser xmlPullParser, String str) {
        return (xmlPullParser.getEventType() == 2) && xmlPullParser.getName().equals(str);
    }

    public static boolean i0(String str) {
        return "title".equals(str) || "ctrTitle".equals(str) || "subTitle".equals(str) || "body".equals(str);
    }

    public static float j(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static final void j0(Exception exc) {
        try {
            exc.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static float k(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int k0(int i10, int i11, int[] iArr, int i12) {
        int i13 = iArr[i10];
        int i14 = iArr[i11];
        if (i13 < i14) {
            int i15 = iArr[i12];
            if (i14 >= i15) {
                if (i13 >= i15) {
                    return i10;
                }
                return i12;
            }
            return i11;
        }
        int i16 = iArr[i12];
        if (i14 <= i16) {
            if (i13 <= i16) {
                return i10;
            }
            return i12;
        }
        return i11;
    }

    public static void l(String str) {
        if (z.f13456a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static final String l0(File file) {
        String name = file.getName();
        kotlin.jvm.internal.f.e(name, "name");
        int iI0 = kotlin.text.j.i0(name, '.');
        if (iI0 < 0) {
            return "";
        }
        String strSubstring = name.substring(0, iI0);
        kotlin.jvm.internal.f.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static int m(int i10, int i11, int[] iArr) {
        int i12 = i10 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i11) {
                i13 = i14 + 1;
            } else {
                if (i15 <= i11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0457  */
    /* JADX WARN: Code duplicated, block: B:102:0x0486  */
    /* JADX WARN: Code duplicated, block: B:104:0x0490  */
    /* JADX WARN: Code duplicated, block: B:106:0x049b  */
    /* JADX WARN: Code duplicated, block: B:107:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x0506  */
    /* JADX WARN: Code duplicated, block: B:111:0x0511  */
    /* JADX WARN: Code duplicated, block: B:117:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:119:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:122:0x05b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:132:0x05da  */
    /* JADX WARN: Code duplicated, block: B:134:0x05de  */
    /* JADX WARN: Code duplicated, block: B:136:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:137:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:138:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:257:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:260:0x0b82  */
    /* JADX WARN: Code duplicated, block: B:261:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0293  */
    /* JADX WARN: Code duplicated, block: B:45:0x0299  */
    /* JADX WARN: Code duplicated, block: B:50:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x02df  */
    /* JADX WARN: Code duplicated, block: B:63:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0310  */
    public static void m0(w1.c cVar, Element element, p1.b bVar, boolean z10, p1.b bVar2, Element element2, Rectangle rectangle) {
        int iMin;
        String str;
        List list;
        Object obj;
        r1.c cVar2;
        String str2;
        String str3;
        PointF pointF;
        PointF pointF2;
        c1.b bVar3;
        c1.b bVar4;
        Rectangle rectangle2;
        int i10;
        List list2;
        String str4;
        c1.b bVar5;
        String str5;
        String str6;
        r1.c cVar3;
        PointF pointF3;
        c1.b bVar6;
        int i11;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Object obj2;
        PointF pointFI;
        String str13;
        List list3;
        String str14;
        r1.c cVar4;
        c1.b bVar7;
        PointF pointF4;
        Element element3;
        c1.b bVar8;
        PointF pointF5;
        r1.c cVar5;
        d1.a aVarD;
        Path path;
        c1.b bVar9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        Element element4;
        float f15;
        float f16;
        float f17;
        Element element5;
        List listElements;
        List listElements2;
        d1.a aVarD2;
        Path path2;
        PointF pointF6;
        if (element2 == null || element2.attributeValue("w") == null) {
            iMin = 1;
        } else {
            float f18 = Integer.parseInt(element2.attributeValue("w"));
            boolean z11 = x1.a.f18666a;
            iMin = Math.round((f18 * 96.0f) / 914400.0f);
        }
        r1.c cVar6 = new r1.c();
        cVar.f17405i = cVar6;
        cVar6.f15682b = bVar2;
        cVar6.f15680a = iMin;
        cVar.d = rectangle;
        List listElements3 = element.element("spPr").element("custGeom").element("pathLst").elements("path");
        int size = listElements3.size();
        String str15 = ADRequestList.ORDER_H;
        String str16 = "x";
        String str17 = "y";
        String str18 = "lnTo";
        String str19 = "quadBezTo";
        String str20 = "cubicBezTo";
        String str21 = "pt";
        if (size != 1 || element2 == null) {
            str21 = "pt";
            str = "w";
            list = listElements3;
            str15 = ADRequestList.ORDER_H;
            obj = "close";
            cVar2 = cVar6;
            str2 = "stroke";
            str3 = "none";
            pointF = null;
            pointF2 = null;
            bVar3 = null;
            bVar4 = null;
        } else {
            String strAttributeValue = ((Element) listElements3.get(0)).attributeValue("w");
            String strAttributeValue2 = ((Element) listElements3.get(0)).attributeValue(ADRequestList.ORDER_H);
            if (strAttributeValue != null && strAttributeValue2 != null) {
                float f19 = Integer.parseInt(strAttributeValue);
                boolean z12 = x1.a.f18666a;
                iMin = (int) (Math.min(((f19 * 96.0f) / 914400.0f) / rectangle.width, ((Integer.parseInt(strAttributeValue2) * 96.0f) / 914400.0f) / rectangle.height) * iMin);
            }
            Element element6 = element2.element("headEnd");
            if (element6 == null || element6.attribute("type") == null || "none".equals(element6.attributeValue("type"))) {
                str13 = "w";
                list3 = listElements3;
                str14 = "len";
            } else {
                byte b10 = w1.d.b(element6.attributeValue("type"));
                str13 = "w";
                cVar.o(b10, N(element6.attributeValue("w")), N(element6.attributeValue("len")));
                Element element7 = (Element) listElements3.get(0);
                w1.d dVar = cVar.f17417n;
                list3 = listElements3;
                List listElements4 = element7.elements();
                if (listElements4 != null) {
                    str14 = "len";
                    if (listElements4.size() >= 2) {
                        Element element8 = ((Element) listElements4.get(0)).element("pt");
                        float f20 = Integer.parseInt(element8.attributeValue("x"));
                        boolean z13 = x1.a.f18666a;
                        float f21 = (f20 * 96.0f) / 914400.0f;
                        float f22 = (Integer.parseInt(element8.attributeValue("y")) * 96.0f) / 914400.0f;
                        Element element9 = (Element) listElements4.get(1);
                        if (element9.getName().equals("lnTo")) {
                            Element element10 = element9.element("pt");
                            aVarD2 = d1.b.e((Integer.parseInt(element10.attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(element10.attributeValue("y")) * 96.0f) / 914400.0f, f21, f22, dVar, iMin);
                        } else if (element9.getName().equals("quadBezTo")) {
                            List listElements5 = element9.elements();
                            if (listElements5.size() == 2) {
                                aVarD2 = d1.b.g((Integer.parseInt(((Element) listElements5.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements5.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements5.get(0)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements5.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, f21, f22, dVar, iMin, 1.0f);
                            }
                        } else if (element9.getName().equals("cubicBezTo")) {
                            List listElements6 = element9.elements();
                            if (listElements6.size() == 3) {
                                aVarD2 = d1.b.d((Integer.parseInt(((Element) listElements6.get(2)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements6.get(2)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements6.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements6.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements6.get(0)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements6.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, f21, f22, dVar, iMin);
                            }
                        }
                    }
                    if (aVarD2 != null) {
                        path2 = aVarD2.f10149a;
                        pointF6 = aVarD2.f10150b;
                        if (path2 != null) {
                            bVar7 = new c1.b();
                            bVar7.f4823e = true;
                            bVar7.f4820a = path2;
                            bVar = bVar;
                            str2 = "stroke";
                            if (bVar != null && !z10) {
                                str21 = "pt";
                                cVar4 = cVar6;
                            } else if (z10 || (element7.attribute(str2) != null && Integer.parseInt(element7.attributeValue(str2)) == 0)) {
                                str21 = "pt";
                                cVar4 = cVar6;
                                if (bVar != null) {
                                    bVar7.f4821b = bVar;
                                }
                            } else if (b10 != 5) {
                                str21 = "pt";
                                bVar7.f4821b = bVar2;
                                cVar4 = cVar6;
                            } else {
                                str21 = "pt";
                                cVar4 = cVar6;
                                bVar7.a(cVar4);
                            }
                            pointF4 = pointF6;
                        } else {
                            bVar = bVar;
                            str21 = "pt";
                            cVar4 = cVar6;
                            str2 = "stroke";
                            pointF4 = pointF6;
                            bVar7 = null;
                        }
                    }
                    element3 = element2.element("tailEnd");
                    if (element3 != null || element3.attribute("type") == null || "none".equals(element3.attributeValue("type"))) {
                        str3 = "none";
                        cVar2 = cVar4;
                        obj = "close";
                        list = list3;
                        str = str13;
                        bVar8 = bVar7;
                    } else {
                        byte b11 = w1.d.b(element3.attributeValue("type"));
                        String str22 = str13;
                        bVar8 = bVar7;
                        str3 = "none";
                        cVar.n(b11, N(element3.attributeValue(str22)), N(element3.attributeValue(str14)));
                        List list4 = list3;
                        Element element11 = (Element) list4.get(0);
                        str = str22;
                        w1.d dVar2 = cVar.f17418o;
                        List listElements7 = element11.elements();
                        list = list4;
                        if (listElements7 != null) {
                            int size2 = listElements7.size();
                            cVar5 = cVar4;
                            if (size2 >= 2) {
                                int i12 = size2 - 1;
                                b11 = b11;
                                if (((Element) listElements7.get(i12)).getName().equals("close")) {
                                    obj = "close";
                                } else {
                                    Element element12 = (Element) listElements7.get(size2 - 2);
                                    if (element12.getName().equals("lnTo")) {
                                        element4 = element12.element(str21);
                                        float f23 = Integer.parseInt(element4.attributeValue("x"));
                                        boolean z14 = x1.a.f18666a;
                                        f17 = (f23 * 96.0f) / 914400.0f;
                                        obj = "close";
                                    } else {
                                        f10 = 0.0f;
                                        if (element12.getName().equals("quadBezTo")) {
                                            List listElements8 = element12.elements();
                                            obj = "close";
                                            if (listElements8.size() == 2) {
                                                float f24 = Integer.parseInt(((Element) listElements8.get(1)).attributeValue("x"));
                                                boolean z15 = x1.a.f18666a;
                                                element4 = (Element) listElements8.get(1);
                                                f17 = (f24 * 96.0f) / 914400.0f;
                                            } else {
                                                f16 = 0.0f;
                                            }
                                            f11 = f16;
                                            f12 = f10;
                                        } else {
                                            obj = "close";
                                            if (element12.getName().equals("cubicBezTo")) {
                                                List listElements9 = element12.elements();
                                                if (listElements9.size() == 3) {
                                                    float f25 = Integer.parseInt(((Element) listElements9.get(2)).attributeValue("x"));
                                                    boolean z16 = x1.a.f18666a;
                                                    f13 = 96.0f;
                                                    f14 = 914400.0f;
                                                    element4 = (Element) listElements9.get(2);
                                                    f15 = (f25 * 96.0f) / 914400.0f;
                                                    float f26 = f15;
                                                    f10 = (Integer.parseInt(element4.attributeValue("y")) * f13) / f14;
                                                    f16 = f26;
                                                    f11 = f16;
                                                    f12 = f10;
                                                }
                                            }
                                            f11 = 0.0f;
                                            f12 = 0.0f;
                                        }
                                        element5 = (Element) listElements7.get(i12);
                                        if (element5.getName().equals("lnTo")) {
                                            Element element13 = element5.element(str21);
                                            float f27 = Integer.parseInt(element13.attributeValue("x"));
                                            boolean z17 = x1.a.f18666a;
                                            aVarD = d1.b.e(f11, f12, (f27 * 96.0f) / 914400.0f, (Integer.parseInt(element13.attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin);
                                        } else if (element5.getName().equals("quadBezTo")) {
                                            listElements2 = element5.elements();
                                            if (listElements2.size() == 2) {
                                                float f28 = Integer.parseInt(((Element) listElements2.get(0)).attributeValue("x"));
                                                boolean z18 = x1.a.f18666a;
                                                aVarD = d1.b.g(f11, f12, (f28 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin, 1.0f);
                                            }
                                        } else if (element5.getName().equals("cubicBezTo")) {
                                            listElements = element5.elements();
                                            if (listElements.size() == 3) {
                                                float f29 = Integer.parseInt(((Element) listElements.get(0)).attributeValue("x"));
                                                boolean z19 = x1.a.f18666a;
                                                aVarD = d1.b.d(f11, f12, (f29 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(2)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(2)).attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin);
                                            }
                                        }
                                    }
                                    f15 = f17;
                                    f14 = 914400.0f;
                                    f13 = 96.0f;
                                    float f210 = f15;
                                    f10 = (Integer.parseInt(element4.attributeValue("y")) * f13) / f14;
                                    f16 = f210;
                                    f11 = f16;
                                    f12 = f10;
                                    element5 = (Element) listElements7.get(i12);
                                    if (element5.getName().equals("lnTo")) {
                                        Element element14 = element5.element(str21);
                                        float f211 = Integer.parseInt(element14.attributeValue("x"));
                                        boolean z110 = x1.a.f18666a;
                                        aVarD = d1.b.e(f11, f12, (f211 * 96.0f) / 914400.0f, (Integer.parseInt(element14.attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin);
                                    } else if (element5.getName().equals("quadBezTo")) {
                                        listElements2 = element5.elements();
                                        if (listElements2.size() == 2) {
                                            float f212 = Integer.parseInt(((Element) listElements2.get(0)).attributeValue("x"));
                                            boolean z111 = x1.a.f18666a;
                                            aVarD = d1.b.g(f11, f12, (f212 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements2.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin, 1.0f);
                                        }
                                    } else if (element5.getName().equals("cubicBezTo")) {
                                        listElements = element5.elements();
                                        if (listElements.size() == 3) {
                                            float f213 = Integer.parseInt(((Element) listElements.get(0)).attributeValue("x"));
                                            boolean z112 = x1.a.f18666a;
                                            aVarD = d1.b.d(f11, f12, (f213 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(0)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(1)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(1)).attributeValue("y")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(2)).attributeValue("x")) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements.get(2)).attributeValue("y")) * 96.0f) / 914400.0f, dVar2, iMin);
                                        }
                                    }
                                }
                                aVarD = null;
                            }
                            if (aVarD != null) {
                                path = aVarD.f10149a;
                                pointF5 = aVarD.f10150b;
                                if (path != null) {
                                    bVar9 = new c1.b();
                                    bVar9.f4823e = true;
                                    bVar9.f4820a = path;
                                    if (bVar != null && !z10) {
                                        cVar2 = cVar5;
                                    } else if (z10 || (element11.attribute(str2) != null && Integer.parseInt(element11.attributeValue(str2)) == 0)) {
                                        cVar2 = cVar5;
                                        if (bVar != null) {
                                            bVar9.f4821b = bVar;
                                        }
                                    } else if (b11 != 5) {
                                        bVar9.f4821b = bVar2;
                                        cVar2 = cVar5;
                                    } else {
                                        cVar2 = cVar5;
                                        bVar9.a(cVar2);
                                    }
                                    bVar3 = bVar9;
                                    bVar4 = bVar8;
                                    pointF2 = pointF5;
                                    pointF = pointF4;
                                } else {
                                    cVar2 = cVar5;
                                    pointF2 = pointF5;
                                    pointF = pointF4;
                                    bVar4 = bVar8;
                                    bVar3 = null;
                                }
                            } else {
                                cVar2 = cVar5;
                            }
                        } else {
                            cVar5 = cVar4;
                        }
                        obj = "close";
                        aVarD = null;
                        if (aVarD != null) {
                            path = aVarD.f10149a;
                            pointF5 = aVarD.f10150b;
                            if (path != null) {
                                bVar9 = new c1.b();
                                bVar9.f4823e = true;
                                bVar9.f4820a = path;
                                if (bVar != null) {
                                    if (z10) {
                                        cVar2 = cVar5;
                                        if (bVar != null) {
                                            bVar9.f4821b = bVar;
                                        }
                                    } else {
                                        cVar2 = cVar5;
                                        if (bVar != null) {
                                            bVar9.f4821b = bVar;
                                        }
                                    }
                                } else if (z10) {
                                    cVar2 = cVar5;
                                    if (bVar != null) {
                                        bVar9.f4821b = bVar;
                                    }
                                } else {
                                    cVar2 = cVar5;
                                    if (bVar != null) {
                                        bVar9.f4821b = bVar;
                                    }
                                }
                                bVar3 = bVar9;
                                bVar4 = bVar8;
                                pointF2 = pointF5;
                                pointF = pointF4;
                            } else {
                                cVar2 = cVar5;
                                pointF2 = pointF5;
                                pointF = pointF4;
                                bVar4 = bVar8;
                                bVar3 = null;
                            }
                        } else {
                            cVar2 = cVar5;
                        }
                    }
                    pointF5 = null;
                    pointF2 = pointF5;
                    pointF = pointF4;
                    bVar4 = bVar8;
                    bVar3 = null;
                } else {
                    str14 = "len";
                }
                aVarD2 = null;
                if (aVarD2 != null) {
                    path2 = aVarD2.f10149a;
                    pointF6 = aVarD2.f10150b;
                    if (path2 != null) {
                        bVar7 = new c1.b();
                        bVar7.f4823e = true;
                        bVar7.f4820a = path2;
                        bVar = bVar;
                        str2 = "stroke";
                        if (bVar != null) {
                            if (z10) {
                                str21 = "pt";
                                cVar4 = cVar6;
                                if (bVar != null) {
                                    bVar7.f4821b = bVar;
                                }
                            } else {
                                str21 = "pt";
                                cVar4 = cVar6;
                                if (bVar != null) {
                                    bVar7.f4821b = bVar;
                                }
                            }
                        } else if (z10) {
                            str21 = "pt";
                            cVar4 = cVar6;
                            if (bVar != null) {
                                bVar7.f4821b = bVar;
                            }
                        } else {
                            str21 = "pt";
                            cVar4 = cVar6;
                            if (bVar != null) {
                                bVar7.f4821b = bVar;
                            }
                        }
                        pointF4 = pointF6;
                    } else {
                        bVar = bVar;
                        str21 = "pt";
                        cVar4 = cVar6;
                        str2 = "stroke";
                        pointF4 = pointF6;
                        bVar7 = null;
                    }
                }
                element3 = element2.element("tailEnd");
                if (element3 != null) {
                    str3 = "none";
                    cVar2 = cVar4;
                    obj = "close";
                    list = list3;
                    str = str13;
                    bVar8 = bVar7;
                    pointF5 = null;
                    pointF2 = pointF5;
                    pointF = pointF4;
                    bVar4 = bVar8;
                    bVar3 = null;
                } else {
                    str3 = "none";
                    cVar2 = cVar4;
                    obj = "close";
                    list = list3;
                    str = str13;
                    bVar8 = bVar7;
                    pointF5 = null;
                    pointF2 = pointF5;
                    pointF = pointF4;
                    bVar4 = bVar8;
                    bVar3 = null;
                }
            }
            cVar4 = cVar6;
            str2 = "stroke";
            bVar7 = null;
            pointF4 = null;
            element3 = element2.element("tailEnd");
            if (element3 != null) {
                str3 = "none";
                cVar2 = cVar4;
                obj = "close";
                list = list3;
                str = str13;
                bVar8 = bVar7;
                pointF5 = null;
                pointF2 = pointF5;
                pointF = pointF4;
                bVar4 = bVar8;
                bVar3 = null;
            } else {
                str3 = "none";
                cVar2 = cVar4;
                obj = "close";
                list = list3;
                str = str13;
                bVar8 = bVar7;
                pointF5 = null;
                pointF2 = pointF5;
                pointF = pointF4;
                bVar4 = bVar8;
                bVar3 = null;
            }
        }
        int i13 = 0;
        while (i13 < list.size()) {
            c1.b bVar10 = new c1.b();
            List list5 = list;
            Element element15 = (Element) list5.get(i13);
            PointF pointF7 = pointF;
            Path path3 = new Path();
            PointF pointF8 = pointF2;
            List listElements10 = element15.elements();
            c1.b bVar11 = bVar3;
            int size3 = listElements10.size();
            c1.b bVar12 = bVar4;
            int i14 = size3 - 1;
            PointF pointFI2 = pointF8;
            r1.c cVar7 = cVar2;
            String str23 = str2;
            int i15 = 0;
            PointF pointF9 = pointF7;
            while (true) {
                if (i15 < size3) {
                    List list6 = listElements10;
                    Element element16 = (Element) listElements10.get(i15);
                    int i16 = size3;
                    if (pointF9 == null || i15 != 0) {
                        i10 = i13;
                    } else {
                        i10 = i13;
                        if (element16.getName().equals("moveTo")) {
                            Element element17 = element16.element(str21);
                            w1.d dVar3 = cVar.f17417n;
                            pointFI = d1.b.i(element17, pointF9, dVar3 != null ? dVar3.f17410c : (byte) 0);
                            path3.moveTo(pointFI.x, pointFI.y);
                            bVar6 = bVar10;
                            i11 = i14;
                            list2 = list5;
                        }
                        pointFI2 = pointFI2;
                        i15 = i15;
                        str8 = str21;
                        str10 = str16;
                        str11 = str20;
                        str12 = str17;
                        pointF3 = pointFI;
                        obj2 = obj;
                        str9 = str18;
                        str20 = str11;
                        i15++;
                        obj = obj2;
                        str18 = str9;
                        str21 = str8;
                        str16 = str10;
                        listElements10 = list6;
                        size3 = i16;
                        i13 = i10;
                        pointF9 = pointF3;
                        list5 = list2;
                        bVar10 = bVar6;
                        i14 = i11;
                        pointFI2 = pointFI2;
                        str17 = str12;
                    }
                    pointF3 = pointF9;
                    list2 = list5;
                    bVar6 = bVar10;
                    if (pointFI2 == null || i15 != i14) {
                        pointFI2 = pointFI2;
                        i15 = i15;
                        i11 = i14;
                        str19 = str19;
                        String str24 = str17;
                        rectangle2 = rectangle;
                        if (element16.getName().equals("moveTo")) {
                            Element element18 = element16.element(str21);
                            float f30 = Integer.parseInt(element18.attributeValue(str16));
                            boolean z20 = x1.a.f18666a;
                            str7 = str24;
                            path3.moveTo((f30 * 96.0f) / 914400.0f, (Integer.parseInt(element18.attributeValue(str7)) * 96.0f) / 914400.0f);
                        } else {
                            str7 = str24;
                            if (element16.getName().equals(str18)) {
                                Element element19 = element16.element(str21);
                                float f31 = Integer.parseInt(element19.attributeValue(str16));
                                boolean z21 = x1.a.f18666a;
                                path3.lineTo((f31 * 96.0f) / 914400.0f, (Integer.parseInt(element19.attributeValue(str7)) * 96.0f) / 914400.0f);
                            } else {
                                str19 = str19;
                                if (element16.getName().equals(str19)) {
                                    List listElements11 = element16.elements();
                                    if (listElements11.size() != 2) {
                                        str4 = str7;
                                        bVar5 = bVar6;
                                    } else {
                                        float f32 = Integer.parseInt(((Element) listElements11.get(0)).attributeValue(str16));
                                        boolean z22 = x1.a.f18666a;
                                        path3.quadTo((f32 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements11.get(0)).attributeValue(str7)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements11.get(1)).attributeValue(str16)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements11.get(1)).attributeValue(str7)) * 96.0f) / 914400.0f);
                                        str8 = str21;
                                        str9 = str18;
                                        str10 = str16;
                                        str11 = str20;
                                        str12 = str7;
                                        obj2 = obj;
                                    }
                                } else if (element16.getName().equals(str20)) {
                                    List listElements12 = element16.elements();
                                    if (listElements12.size() != 3) {
                                        str4 = str7;
                                        bVar5 = bVar6;
                                    } else {
                                        float f33 = Integer.parseInt(((Element) listElements12.get(0)).attributeValue(str16));
                                        boolean z23 = x1.a.f18666a;
                                        path3.cubicTo((f33 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements12.get(0)).attributeValue(str7)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements12.get(1)).attributeValue(str16)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements12.get(1)).attributeValue(str7)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements12.get(2)).attributeValue(str16)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements12.get(2)).attributeValue(str7)) * 96.0f) / 914400.0f);
                                        str8 = str21;
                                        str9 = str18;
                                        str10 = str16;
                                        str11 = str20;
                                        str12 = str7;
                                        obj2 = obj;
                                    }
                                } else if (element16.getName().equals("arcTo")) {
                                    float f34 = Integer.parseInt(element16.attributeValue("wR"));
                                    boolean z24 = x1.a.f18666a;
                                    float f35 = (f34 * 96.0f) / 914400.0f;
                                    float f36 = (Integer.parseInt(element16.attributeValue("hR")) * 96.0f) / 914400.0f;
                                    float centerX = (((float) rectangle.getCenterX()) - f35) - rectangle2.x;
                                    str8 = str21;
                                    str9 = str18;
                                    float centerY = (((float) rectangle.getCenterY()) - f36) - rectangle2.f2535y;
                                    str10 = str16;
                                    float centerX2 = (((float) rectangle.getCenterX()) + f35) - rectangle2.x;
                                    str11 = str20;
                                    str12 = str7;
                                    path3.arcTo(new RectF(centerX, centerY, centerX2, (((float) rectangle.getCenterY()) + f36) - rectangle2.f2535y), Integer.parseInt(element16.attributeValue("stAng")) / 60000.0f, Integer.parseInt(element16.attributeValue("swAng")) / 60000.0f);
                                    obj2 = obj;
                                } else {
                                    str8 = str21;
                                    str9 = str18;
                                    str10 = str16;
                                    str11 = str20;
                                    str12 = str7;
                                    obj2 = obj;
                                    if (element16.getName().equals(obj2)) {
                                        path3.close();
                                    }
                                }
                            }
                        }
                        str19 = str19;
                        str8 = str21;
                        str9 = str18;
                        str10 = str16;
                        str11 = str20;
                        str12 = str7;
                        obj2 = obj;
                    } else {
                        i11 = i14;
                        if (element16.getName().equals(str18)) {
                            Element element20 = element16.element(str21);
                            w1.d dVar4 = cVar.f17418o;
                            pointFI2 = d1.b.i(element20, pointFI2, dVar4 != null ? dVar4.f17410c : (byte) 0);
                            path3.lineTo(pointFI2.x, pointFI2.y);
                        } else if (element16.getName().equals(str19)) {
                            List listElements13 = element16.elements();
                            if (listElements13.size() != 2) {
                                rectangle2 = rectangle;
                                str7 = str17;
                                str4 = str7;
                                bVar5 = bVar6;
                            } else {
                                Element element21 = (Element) listElements13.get(1);
                                w1.d dVar5 = cVar.f17418o;
                                pointFI2 = d1.b.i(element21, pointFI2, dVar5 != null ? dVar5.f17410c : (byte) 0);
                                float f37 = Integer.parseInt(((Element) listElements13.get(0)).attributeValue(str16));
                                boolean z25 = x1.a.f18666a;
                                path3.quadTo((f37 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements13.get(0)).attributeValue(str17)) * 96.0f) / 914400.0f, pointFI2.x, pointFI2.y);
                            }
                        } else if (element16.getName().equals(str20)) {
                            List listElements14 = element16.elements();
                            if (listElements14.size() != 3) {
                                rectangle2 = rectangle;
                                str7 = str17;
                                str4 = str7;
                                bVar5 = bVar6;
                            } else {
                                Element element22 = (Element) listElements14.get(2);
                                w1.d dVar6 = cVar.f17418o;
                                pointFI2 = d1.b.i(element22, pointFI2, dVar6 != null ? dVar6.f17410c : (byte) 0);
                                float f38 = Integer.parseInt(((Element) listElements14.get(0)).attributeValue(str16));
                                boolean z26 = x1.a.f18666a;
                                path3.cubicTo((f38 * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements14.get(0)).attributeValue(str17)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements14.get(1)).attributeValue(str16)) * 96.0f) / 914400.0f, (Integer.parseInt(((Element) listElements14.get(1)).attributeValue(str17)) * 96.0f) / 914400.0f, pointFI2.x, pointFI2.y);
                            }
                        } else {
                            if (element16.getName().equals("arcTo")) {
                                float f39 = Integer.parseInt(element16.attributeValue("wR"));
                                boolean z27 = x1.a.f18666a;
                                float f40 = (f39 * 96.0f) / 914400.0f;
                                float f41 = (Integer.parseInt(element16.attributeValue("hR")) * 96.0f) / 914400.0f;
                                path3.arcTo(new RectF((((float) rectangle.getCenterX()) - f40) - rectangle.x, (((float) rectangle.getCenterY()) - f41) - rectangle.f2535y, (((float) rectangle.getCenterX()) + f40) - rectangle.x, (((float) rectangle.getCenterY()) + f41) - rectangle.f2535y), Integer.parseInt(element16.attributeValue("stAng")) / 60000.0f, Integer.parseInt(element16.attributeValue("swAng")) / 60000.0f);
                            }
                            str7 = str17;
                            str19 = str19;
                            str8 = str21;
                            str9 = str18;
                            str10 = str16;
                            str11 = str20;
                            str12 = str7;
                            obj2 = obj;
                        }
                        pointFI = pointF3;
                        pointFI2 = pointFI2;
                        i15 = i15;
                        str8 = str21;
                        str10 = str16;
                        str11 = str20;
                        str12 = str17;
                        pointF3 = pointFI;
                        obj2 = obj;
                        str9 = str18;
                    }
                    str20 = str11;
                    i15++;
                    obj = obj2;
                    str18 = str9;
                    str21 = str8;
                    str16 = str10;
                    listElements10 = list6;
                    size3 = i16;
                    i13 = i10;
                    pointF9 = pointF3;
                    list5 = list2;
                    bVar10 = bVar6;
                    i14 = i11;
                    pointFI2 = pointFI2;
                    str17 = str12;
                } else {
                    rectangle2 = rectangle;
                    i10 = i13;
                    list2 = list5;
                    str4 = str17;
                    bVar5 = bVar10;
                }
                bVar5.f4820a = path3;
                int i17 = i10;
                List list7 = list2;
                Element element23 = (Element) list7.get(i17);
                String str25 = str;
                String strAttributeValue3 = element23.attributeValue(str25);
                String str26 = str15;
                String strAttributeValue4 = element23.attributeValue(str26);
                Matrix matrix = new Matrix();
                if (strAttributeValue3 != null && strAttributeValue4 != null) {
                    float f42 = Integer.parseInt(strAttributeValue3);
                    boolean z28 = x1.a.f18666a;
                    matrix.postScale(rectangle2.width / ((f42 * 96.0f) / 914400.0f), rectangle2.height / ((Integer.parseInt(strAttributeValue4) * 96.0f) / 914400.0f));
                    path3.transform(matrix);
                }
                if (bVar != null || z10) {
                    if (bVar != null) {
                        if (element23.attribute("fill") != null) {
                            str5 = str3;
                            if (str5.equals(element23.attributeValue("fill"))) {
                                bVar5.f4821b = null;
                            }
                        } else {
                            str5 = str3;
                        }
                        bVar5.f4821b = bVar;
                    } else {
                        str5 = str3;
                    }
                    if (z10) {
                        str6 = str23;
                        if (element23.attribute(str6) == null || Integer.parseInt(element23.attributeValue(str6)) != 0) {
                            cVar3 = cVar7;
                            bVar5.a(cVar3);
                        } else {
                            bVar5.f4822c = false;
                        }
                    } else {
                        str6 = str23;
                        cVar3 = cVar7;
                    }
                    cVar.r(bVar5);
                    if (bVar12 != null) {
                        bVar12.f4820a.transform(matrix);
                        cVar.r(bVar12);
                    }
                    if (bVar11 != null) {
                        bVar11.f4820a.transform(matrix);
                        cVar.r(bVar11);
                    }
                    int i18 = i17 + 1;
                    obj = obj;
                    list = list7;
                    cVar2 = cVar3;
                    str = str25;
                    str15 = str26;
                    str3 = str5;
                    str18 = str18;
                    str20 = str20;
                    str21 = str21;
                    str16 = str16;
                    bVar3 = bVar11;
                    i13 = i18;
                    bVar4 = bVar12;
                    str2 = str6;
                    str17 = str4;
                    pointF = pointF7;
                    pointF2 = pointF8;
                } else {
                    str5 = str3;
                    str6 = str23;
                }
                cVar3 = cVar7;
                cVar.r(bVar5);
                if (bVar12 != null) {
                    bVar12.f4820a.transform(matrix);
                    cVar.r(bVar12);
                }
                if (bVar11 != null) {
                    bVar11.f4820a.transform(matrix);
                    cVar.r(bVar11);
                }
                int i19 = i17 + 1;
                obj = obj;
                list = list7;
                cVar2 = cVar3;
                str = str25;
                str15 = str26;
                str3 = str5;
                str18 = str18;
                str20 = str20;
                str21 = str21;
                str16 = str16;
                bVar3 = bVar11;
                i13 = i19;
                bVar4 = bVar12;
                str2 = str6;
                str17 = str4;
                pointF = pointF7;
                pointF2 = pointF8;
            }
        }
    }

    public static int n(long[] jArr, int i10, long j10) {
        int i11 = i10 - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long j11 = jArr[i13];
            if (j11 < j10) {
                i12 = i13 + 1;
            } else {
                if (j11 <= j10) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return ~i12;
    }

    public static p1.b n0(androidx.appcompat.widget.wps.system.g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element, Map map) {
        String strAttributeValue;
        PackageRelationship relationship;
        PackagePart part;
        String strAttributeValue2;
        Element element2;
        if (element != null) {
            try {
                p1.b bVar = new p1.b();
                Element element3 = element.element("solidFill");
                boolean z10 = false;
                if (element3 != null) {
                    bVar.f15138c = (byte) 0;
                    bVar.d = R(map, element3);
                    return bVar;
                }
                Element element4 = element.element("blipFill");
                if (element4 != null) {
                    Element element5 = element4.element("blip");
                    if (element5 != null && element5.attribute("embed") != null && (strAttributeValue = element5.attributeValue("embed")) != null && (relationship = packagePart.getRelationship(strAttributeValue)) != null && (part = zipPackage.getPart(relationship.getTargetURI())) != null) {
                        Element element6 = element4.element("tile");
                        if (element6 == null) {
                            bVar.f15138c = (byte) 3;
                            Element element7 = element4.element("stretch");
                            if (element7 != null && (element2 = element7.element("fillRect")) != null) {
                                v1.c cVar = new v1.c();
                                String strAttributeValue3 = element2.attributeValue("l");
                                boolean z11 = true;
                                if (strAttributeValue3 != null) {
                                    cVar.f16812a = Float.parseFloat(strAttributeValue3) / 100000.0f;
                                    z10 = true;
                                }
                                String strAttributeValue4 = element2.attributeValue(ADRequestList.ORDER_R);
                                if (strAttributeValue4 != null) {
                                    cVar.f16813b = Float.parseFloat(strAttributeValue4) / 100000.0f;
                                    z10 = true;
                                }
                                String strAttributeValue5 = element2.attributeValue("t");
                                if (strAttributeValue5 != null) {
                                    cVar.f16814c = Float.parseFloat(strAttributeValue5) / 100000.0f;
                                    z10 = true;
                                }
                                String strAttributeValue6 = element2.attributeValue("b");
                                if (strAttributeValue6 != null) {
                                    cVar.d = Float.parseFloat(strAttributeValue6) / 100000.0f;
                                } else {
                                    z11 = z10;
                                }
                                if (z11) {
                                    bVar.f15137b = cVar;
                                }
                            }
                            bVar.f15139e = gVar.c().g().c(part);
                        } else {
                            int iC = gVar.c().g().c(part);
                            bVar.f15138c = (byte) 2;
                            p1.g gVarL = a0.a.L(gVar.c().g().i(iC), element6);
                            Element element8 = element5.element("alphaModFix");
                            if (element8 != null && (strAttributeValue2 = element8.attributeValue("amt")) != null) {
                                gVarL.f15134a = Math.round((Integer.parseInt(strAttributeValue2) / 100000.0f) * 255.0f);
                            }
                            bVar.f15140f = gVarL;
                        }
                        return bVar;
                    }
                } else {
                    Element element9 = element.element("gradFill");
                    if (element9 != null) {
                        element9.element("gsLst");
                        bVar.f15138c = a0.a.y(element9);
                        bVar.f15140f = a0.a.K(map, element9);
                        return bVar;
                    }
                    Element element10 = element.element("fillRef");
                    if (element10 != null) {
                        bVar.f15138c = (byte) 0;
                        bVar.d = R(map, element10);
                        return bVar;
                    }
                    Element element11 = element.element("pattFill");
                    if (element11 != null) {
                        Element element12 = element11.element("bgClr");
                        bVar.f15138c = (byte) 0;
                        bVar.d = R(map, element12);
                        return bVar;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static void o(StringBuilder sb2, Object obj) {
        String hexString;
        int iLastIndexOf;
        if (obj == null) {
            hexString = "null";
        } else {
            String simpleName = obj.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb2.append(simpleName);
            sb2.append('{');
            hexString = Integer.toHexString(System.identityHashCode(obj));
        }
        sb2.append(hexString);
    }

    public static final void o0(kotlin.coroutines.c cVar, Object obj, lh.l lVar) {
        Object nVar;
        if (!(cVar instanceof kotlinx.coroutines.internal.c)) {
            cVar.resumeWith(obj);
            return;
        }
        kotlinx.coroutines.internal.c cVar2 = (kotlinx.coroutines.internal.c) cVar;
        Throwable thM14exceptionOrNullimpl = Result.m14exceptionOrNullimpl(obj);
        boolean z10 = false;
        if (thM14exceptionOrNullimpl == null) {
            nVar = lVar != null ? new o(obj, lVar) : obj;
        } else {
            nVar = new kotlinx.coroutines.n(false, thM14exceptionOrNullimpl);
        }
        kotlin.coroutines.c<T> cVar3 = cVar2.f13580e;
        cVar2.getContext();
        CoroutineDispatcher coroutineDispatcher = cVar2.d;
        if (coroutineDispatcher.X()) {
            cVar2.f13581f = nVar;
            cVar2.f13670c = 1;
            coroutineDispatcher.W(cVar2.getContext(), cVar2);
            return;
        }
        e0 e0VarA = c1.a();
        if (e0VarA.f13552c >= 4294967296L) {
            cVar2.f13581f = nVar;
            cVar2.f13670c = 1;
            e0VarA.Z(cVar2);
            return;
        }
        e0VarA.a0(true);
        try {
            n0 n0Var = (n0) cVar2.getContext().get(n0.b.f13614a);
            if (n0Var != null && !n0Var.a()) {
                CancellationException cancellationExceptionQ = n0Var.q();
                cVar2.a(nVar, cancellationExceptionQ);
                cVar2.resumeWith(Result.m11constructorimpl(rb.a.s(cancellationExceptionQ)));
                z10 = true;
            }
            if (!z10) {
                Object obj2 = cVar2.f13582g;
                CoroutineContext context = cVar3.getContext();
                Object objB = ThreadContextKt.b(context, obj2);
                e1<?> e1VarC = objB != ThreadContextKt.f13574a ? CoroutineContextKt.c(cVar3, context, objB) : null;
                try {
                    cVar3.resumeWith(obj);
                    eh.d dVar = eh.d.f10775a;
                    if (e1VarC == null || e1VarC.W()) {
                        ThreadContextKt.a(context, objB);
                    }
                } catch (Throwable th2) {
                    if (e1VarC == null || e1VarC.W()) {
                        ThreadContextKt.a(context, objB);
                    }
                    throw th2;
                }
            }
            while (e0VarA.b0()) {
            }
        } catch (Throwable th3) {
            try {
                cVar2.f(th3, null);
            } finally {
                e0VarA.Y();
            }
        }
    }

    public static void p(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void p0(Activity activity, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = activity.getWindow();
            if (window != null) {
                window.setStatusBarColor(i10);
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() & (-8193));
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() & (-17));
        }
    }

    public static void q(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Argument must not be null");
        }
    }

    public static void q0(View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof vc.g) {
            ((vc.g) background).k(f10);
        }
    }

    public static final void r(View view, long j10, lh.l lVar) {
        kotlin.jvm.internal.f.f(view, "<this>");
        view.setTag(R.id.triggerDelayKey, Long.valueOf(j10));
        view.setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.list.b(3, view, lVar));
    }

    public static void r0(i2.e eVar, int i10) {
        ((i2.b) eVar).e((short) 3, i10);
    }

    public static void s0(i2.e eVar, int i10) {
        ((i2.b) eVar).e((short) 8, i10);
    }

    public static void t(ja.h hVar) {
        if (hVar != null) {
            try {
                hVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void t0(i2.e eVar, int i10) {
        ((i2.b) eVar).e((short) 9, i10);
    }

    public static final boolean u(String string, String[] strArr) {
        kotlin.jvm.internal.f.f(string, "string");
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            i10++;
            if (kotlin.jvm.internal.f.a(str, string)) {
                return true;
            }
        }
        return false;
    }

    public static final void u0(TextView textView, String str) {
        try {
            textView.setText(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(str, 0) : Html.fromHtml(str));
        } catch (Exception e4) {
            textView.setText(str);
            fd.b.P("shtml", e4);
        }
    }

    public static void v(File file, InputStream inputStream) throws IOException {
        FileOutputStream fileOutputStream;
        if (!file.exists()) {
            file.createNewFile();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        try {
                            inputStream.close();
                            fileOutputStream.close();
                            return;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return;
                        }
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    try {
                        inputStream.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }

    public static void v0(i2.e eVar, int i10) {
        ((i2.b) eVar).e((short) 12, i10);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0120 A[EXC_TOP_SPLITTER, PHI: r14 r15
  0x0120: PHI (r14v9 java.io.InputStream) = (r14v8 java.io.InputStream), (r14v11 java.io.InputStream) binds: [B:73:0x011e, B:66:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0120: PHI (r15v3 long) = (r15v2 long), (r15v13 long) binds: [B:73:0x011e, B:66:0x0107] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static File w(b0.g context, String str, Uri uri) {
        File filesDir;
        String string;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        long j10;
        long j11;
        InputStream inputStreamOpenInputStream;
        long statSize;
        kotlin.jvm.internal.f.f(context, "context");
        try {
            filesDir = context.getExternalFilesDir(null);
            if (filesDir == null) {
                filesDir = context.getFilesDir();
                kotlin.jvm.internal.f.e(filesDir, "context.filesDir");
            } else {
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (!filesDir.exists()) {
                    filesDir = context.getFilesDir();
                    kotlin.jvm.internal.f.e(filesDir, "context.filesDir");
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        File file = new File(filesDir, fd.b.t("AG8ucw==", "NEKzYDOw"));
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j12) {
                jCurrentTimeMillis = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            sb2.append(jCurrentTimeMillis);
            sb2.append("");
            string = sb2.toString();
        } else {
            string = str;
        }
        File file2 = new File(file, string);
        if (file2.exists() && file2.length() > 0) {
            long length = file2.length();
            try {
                parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, fd.b.t("cg==", "aEFHc3Et"));
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            th.printStackTrace();
                            a0.a.v(fd.b.t("EGgkcgAgInBVbgtpOGUOZRVjJGkydBxyVWYCaWw=", "C41kucDW"));
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (IOException e4) {
                                    e = e4;
                                    j10 = -1;
                                    e.printStackTrace();
                                }
                            }
                            j10 = -1;
                        } catch (Throwable th4) {
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                throw th4;
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                throw th4;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                throw th4;
                            }
                        }
                    }
                } else {
                    statSize = -1;
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e11) {
                        e = e11;
                        j10 = statSize;
                        e.printStackTrace();
                    }
                }
                j10 = statSize;
            } catch (Throwable th5) {
                th = th5;
                parcelFileDescriptorOpenFileDescriptor = null;
            }
            if (j10 <= 0) {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        byte[] bArr = new byte[8192];
                        if (((ActivityManager) context.getSystemService("activity")).isLowRamDevice()) {
                            a0.a.v(fd.b.t("EW8eeTZ0KGUxbUIgP28fIF5lX28xeW1kNnYdY2U=", "StkpqepK"));
                            bArr = new byte[4096];
                        }
                        j11 = 0;
                        if (inputStreamOpenInputStream != null) {
                            while (true) {
                                try {
                                    long j13 = inputStreamOpenInputStream.read(bArr);
                                    if (j13 <= 0) {
                                        break;
                                    }
                                    j11 += j13;
                                } catch (Throwable th6) {
                                    th = th6;
                                    try {
                                        th.printStackTrace();
                                        a0.a.v(fd.b.t("BmgHcgEgNXA1bjFuI3UcU0dyV2EuICthOWw=", "P5R9Xg6y"));
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                inputStreamOpenInputStream.close();
                                            } catch (IOException e12) {
                                                e12.printStackTrace();
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        if (inputStreamOpenInputStream == null) {
                                            throw th7;
                                        }
                                        try {
                                            inputStreamOpenInputStream.close();
                                            throw th7;
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                            throw th7;
                                        }
                                    }
                                }
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j11 = 0;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    j11 = j10;
                    inputStreamOpenInputStream = null;
                }
                j10 = j11;
            }
            if (j10 > 0 && j10 == length) {
                return file2;
            }
            StringBuilder sb3 = new StringBuilder();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j14 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j14) {
                jCurrentTimeMillis2 = 1 + j14;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            sb3.append(jCurrentTimeMillis2);
            sb3.append("");
            File file3 = new File(file, sb3.toString());
            file2 = new File(file3, string);
            file = file3;
        }
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream2 == null) {
                return null;
            }
            v(file2, inputStreamOpenInputStream2);
            return file2;
        } catch (Throwable th10) {
            th10.printStackTrace();
            return null;
        }
    }

    public static void w0(i2.e eVar, float f10) {
        ((i2.b) eVar).e((short) 4105, (int) (f10 * 100.0f));
    }

    public static fd.b x(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? new vc.j() : new vc.d();
        }
        return new vc.j();
    }

    public static void x0(View view) {
        Drawable background = view.getBackground();
        if (background instanceof vc.g) {
            y0(view, (vc.g) background);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    public static j2.a y(androidx.appcompat.widget.wps.system.g gVar, i2.g gVar2, i2.g gVar3, int i10) {
        w1.b bVar;
        j2.a nVar;
        switch (i10) {
            case 4:
                return new m3.k(gVar2);
            case 5:
                return new m3.l(gVar2);
            case 6:
                return new m3.g(gVar2);
            case 7:
                i2.a aVar = (i2.a) gVar2;
                if (!(((i2.b) aVar.f12266c).b((short) 13, true) != Integer.MIN_VALUE)) {
                    return ((i2.b) aVar.f12266c).b((short) 16, true) != Integer.MIN_VALUE ? new m3.d(gVar3, gVar2) : new m3.f(gVar3, gVar2);
                }
                n2.c cVarH = gVar.c().h();
                int iB = ((i2.b) aVar.f12266c).b((short) 13, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = -1;
                }
                if (iB >= 0) {
                    HashMap map = cVarH.f14674b;
                    if (iB < map.size()) {
                        bVar = (w1.b) map.get(Integer.valueOf(iB));
                    }
                    if (bVar != null) {
                        return new m3.i(gVar3, gVar2, null);
                    }
                    if (bVar.getType() != 2 || bVar.getType() == 5) {
                        nVar = new m3.n(gVar3, gVar2, (w1.e) bVar);
                    } else {
                        if (bVar.getType() != 0) {
                            return null;
                        }
                        nVar = new m3.i(gVar3, gVar2, (p) bVar);
                    }
                    return nVar;
                }
                cVarH.getClass();
                bVar = null;
                if (bVar != null) {
                    return new m3.i(gVar3, gVar2, null);
                }
                if (bVar.getType() != 2) {
                    nVar = new m3.n(gVar3, gVar2, (w1.e) bVar);
                } else {
                    nVar = new m3.n(gVar3, gVar2, (w1.e) bVar);
                }
                return nVar;
            case 8:
            default:
                return null;
            case 9:
                return gVar2.getType() == 2 ? new m3.p(gVar2) : new m3.l(gVar2);
            case 10:
                return new m3.m(gVar2);
            case 11:
                return new m3.c(gVar2);
            case 12:
                return new q(gVar2);
            case 13:
                return new m3.a();
        }
    }

    public static void y0(View view, vc.g gVar) {
        nc.a aVar = gVar.f17187a.f17209b;
        if (aVar != null && aVar.f14872a) {
            float fI = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap<View, s> weakHashMap = n4.n.f14736a;
                fI += n4.n.h.i((View) parent);
            }
            vc.g.b bVar = gVar.f17187a;
            if (bVar.f17219m != fI) {
                bVar.f17219m = fI;
                gVar.t();
            }
        }
    }

    public static Intent z(Context context, String str, PdfPreviewEntity pdfPreviewEntity, String str2, String str3, boolean z10) {
        Uri uriFromFile;
        Intent intent = null;
        if (context != null && !TextUtils.isEmpty(pdfPreviewEntity.getPath())) {
            File file = new File(pdfPreviewEntity.getPath());
            if ((!file.exists() || file.length() < 0) && !z10) {
                String string = context.getResources().getString(R.string.file_not_exist);
                try {
                    int i10 = yh.b.f19616b;
                    Toast toastMakeText = Toast.makeText(context, string, 1);
                    View view = toastMakeText.getView();
                    yh.a aVar = new yh.a(context, toastMakeText);
                    if (Build.VERSION.SDK_INT == 25) {
                        try {
                            Field declaredField = View.class.getDeclaredField("mContext");
                            declaredField.setAccessible(true);
                            declaredField.set(view, aVar);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    new yh.b(context, toastMakeText).show();
                } catch (Error e4) {
                    e = e4;
                    e.printStackTrace();
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                }
                return null;
            }
            intent = new Intent(context, (Class<?>) PdfEditActivity.class);
            intent.setAction(fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiVJI1c=", "hRbZfs2E"));
            intent.setData(Uri.fromFile(file));
            intent.putExtra(fd.b.t("F2gidztwKWY=", "tVpZTL4p"), pdfPreviewEntity);
            intent.putExtra(fd.b.t("F2QHdA==", "xc2za7LO"), false);
            if (z10) {
                intent.putExtra(fd.b.t("EGgkcgBfOHJp", "bE3xpFNh"), true);
                uriFromFile = Uri.parse(str);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            intent.setData(uriFromFile);
            intent.putExtra(fd.b.t("AnIibQ==", "CcsiEwRT"), str2);
            if (!TextUtils.isEmpty(str3)) {
                intent.putExtra(fd.b.t("LnAAbjthCXNHbzhk", "qLAekzM2"), str3);
            }
        }
        return intent;
    }

    public static void z0(boolean z10, Activity activity) {
        Resources resources;
        int i10;
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "TLVQzRvf"));
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            k.a.d.a(activity);
            if (k.a.b(activity)) {
                if (z10) {
                    resources = activity.getResources();
                    i10 = R.color.other_status_bar_color;
                } else {
                    resources = activity.getResources();
                    i10 = R.color.status_bar_color;
                }
                p0(activity, resources.getColor(i10));
            }
        }
        int color = activity.getResources().getColor(R.color.nav_bar_color);
        Window window = activity.getWindow();
        if (i11 < 27) {
            window.setNavigationBarColor(color);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.c.a
    public void a() {
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.c.a
    public void b() {
    }

    @Override // p7.g
    public void c() {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    @Override // ee.b
    public StackTraceElement[] d(StackTraceElement[] stackTraceElementArr) {
        int i10;
        boolean z10;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i11 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i11];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num != null) {
                int iIntValue = num.intValue();
                int i14 = i11 - iIntValue;
                if (i11 + i14 <= stackTraceElementArr.length) {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= i14) {
                            z10 = true;
                            break;
                        }
                        if (!stackTraceElementArr[iIntValue + i15].equals(stackTraceElementArr[i11 + i15])) {
                            z10 = false;
                            break;
                        }
                        i15++;
                    }
                } else {
                    z10 = false;
                    break;
                }
                if (z10) {
                    int iIntValue2 = i11 - num.intValue();
                    if (i13 < 10) {
                        System.arraycopy(stackTraceElementArr, i11, stackTraceElementArr2, i12, iIntValue2);
                        i12 += iIntValue2;
                        i13++;
                    }
                    i10 = (iIntValue2 - 1) + i11;
                } else {
                    stackTraceElementArr2[i12] = stackTraceElementArr[i11];
                    i12++;
                    i10 = i11;
                    i13 = 1;
                }
            } else {
                stackTraceElementArr2[i12] = stackTraceElementArr[i11];
                i12++;
                i10 = i11;
                i13 = 1;
            }
            map.put(stackTraceElement, Integer.valueOf(i11));
            i11 = i10 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i12];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i12);
        return i12 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // l.b.InterfaceC0154b
    public void e(Activity activity) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("E2MaaRNpLnk=", "D076CEjS"));
    }

    @Override // l.b.InterfaceC0154b
    public void f(Activity activity) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("DmMjaR1pDXk=", "XDoWkyQH"));
    }

    @Override // qd.f
    public Object g(qd.s sVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(sVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    @Override // o7.b
    public c7.l i(c7.l lVar, a7.e eVar) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((n7.c) lVar.get()).f14809a.f14818a.f14820a.getData().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = w7.a.f17551a;
        w7.a.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new w7.a.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar == null || bVar.f17554a != 0) {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.position(0);
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        } else {
            if (bVar.f17555b == bVar.f17556c.length) {
                bArrArray = byteBufferAsReadOnlyBuffer.array();
            } else {
                ByteBuffer byteBufferAsReadOnlyBuffer3 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                byte[] bArr2 = new byte[byteBufferAsReadOnlyBuffer3.limit()];
                byteBufferAsReadOnlyBuffer3.position(0);
                byteBufferAsReadOnlyBuffer3.get(bArr2);
                bArrArray = bArr2;
            }
        }
        return new k7.b(bArrArray);
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzc());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        return zzbxt.zzb(obj);
    }
}
