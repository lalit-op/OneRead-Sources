package h;

import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.pages.list.q;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11712c;

    public /* synthetic */ n(int i10, Object obj, Object obj2) {
        this.f11710a = i10;
        this.f11712c = obj;
        this.f11711b = obj2;
    }

    public /* synthetic */ n(androidx.fragment.app.e eVar, z zVar) {
        this.f11710a = 1;
        this.f11711b = eVar;
        this.f11712c = zVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[Catch: all -> 0x0101, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0101, blocks: (B:6:0x002c, B:7:0x0050, B:9:0x0056, B:11:0x0060, B:13:0x0068, B:16:0x006f, B:20:0x0080, B:22:0x0084, B:24:0x008e, B:25:0x0090, B:27:0x0094, B:29:0x0099, B:30:0x009b, B:32:0x00a3, B:36:0x00aa, B:39:0x00b4, B:40:0x00c1, B:42:0x00cb, B:44:0x00d5, B:49:0x00e7, B:51:0x00fa), top: B:88:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[Catch: all -> 0x0101, TRY_ENTER, TryCatch #0 {all -> 0x0101, blocks: (B:6:0x002c, B:7:0x0050, B:9:0x0056, B:11:0x0060, B:13:0x0068, B:16:0x006f, B:20:0x0080, B:22:0x0084, B:24:0x008e, B:25:0x0090, B:27:0x0094, B:29:0x0099, B:30:0x009b, B:32:0x00a3, B:36:0x00aa, B:39:0x00b4, B:40:0x00c1, B:42:0x00cb, B:44:0x00d5, B:49:0x00e7, B:51:0x00fa), top: B:88:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa A[Catch: all -> 0x0101, TRY_LEAVE, TryCatch #0 {all -> 0x0101, blocks: (B:6:0x002c, B:7:0x0050, B:9:0x0056, B:11:0x0060, B:13:0x0068, B:16:0x006f, B:20:0x0080, B:22:0x0084, B:24:0x008e, B:25:0x0090, B:27:0x0094, B:29:0x0099, B:30:0x009b, B:32:0x00a3, B:36:0x00aa, B:39:0x00b4, B:40:0x00c1, B:42:0x00cb, B:44:0x00d5, B:49:0x00e7, B:51:0x00fa), top: B:88:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        v6.a aVar;
        String strT;
        String str;
        String str2;
        Intent intent;
        Intent intent2;
        List<ResolveInfo> listQueryIntentActivities;
        ActivityInfo activityInfo;
        int i11 = this.f11710a;
        String str3 = null;
        boolean z10 = true;
        Object obj = this.f11711b;
        Object obj2 = this.f11712c;
        switch (i11) {
            case 0:
                alldocumentreader.office.viewer.filereader.main.setting.b bVar = (alldocumentreader.office.viewer.filereader.main.setting.b) obj2;
                Context context = (Context) obj;
                kotlin.jvm.internal.f.f(bVar, fd.b.t("EGgkc0Aw", "OkKphIFc"));
                kotlin.jvm.internal.f.f(context, fd.b.t("QGMibhBlNXQ=", "3AmJCNho"));
                alldocumentreader.office.viewer.filereader.main.setting.a aVar2 = bVar.f505m0;
                Integer numValueOf = aVar2 != null ? Integer.valueOf(aVar2.f498h) : null;
                k.a.C0143a c0143a = k.a.d;
                int iA = c0143a.a(context).a();
                if ((numValueOf == null || numValueOf.intValue() != iA) && numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    k.a aVarA = c0143a.a(context);
                    fd.b.t("E2MaaRNpLnk=", "hUHHNASB");
                    com.drojian.pdfscanner.baselib.utils.d.f5680b.a(aVarA.f13187a).f(iIntValue, k.a.f13185h, false);
                    if (iIntValue == 0) {
                        i10 = -1;
                    } else if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            i10 = 2;
                        }
                        if (iIntValue != 1) {
                            aVar = v6.a.f17007a;
                            strT = fd.b.t("AWV0", "EBRSM5vV");
                            str = "AWUadAxuPXMPdBBlPmU3ZFxuV18vaSpodA==";
                            str2 = "aySTTg5x";
                        } else if (iIntValue != 2) {
                            aVar = v6.a.f17007a;
                            strT = fd.b.t("AWV0", "b30obsLJ");
                            str = "AWUadAxuPXMPdBBlPmU3ZFxuV18nZSthQWx0";
                            str2 = "40iaPBmq";
                        } else {
                            aVar = v6.a.f17007a;
                            strT = fd.b.t("AWV0", "UsoaGtbA");
                            str = "F2U5dA1uKnNvdCVlOWUVZAluM18mYQFr";
                            str2 = "kCvTltpI";
                        }
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
                        alldocumentreader.office.viewer.filereader.main.setting.b.a aVar3 = bVar.f504l0;
                        kotlin.jvm.internal.f.c(aVar3);
                        aVar3.q(iIntValue);
                    } else {
                        i10 = 1;
                    }
                    b0.i.z(i10);
                    if (iIntValue != 1) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AWV0", "EBRSM5vV");
                        str = "AWUadAxuPXMPdBBlPmU3ZFxuV18vaSpodA==";
                        str2 = "aySTTg5x";
                    } else if (iIntValue != 2) {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AWV0", "b30obsLJ");
                        str = "AWUadAxuPXMPdBBlPmU3ZFxuV18nZSthQWx0";
                        str2 = "40iaPBmq";
                    } else {
                        aVar = v6.a.f17007a;
                        strT = fd.b.t("AWV0", "UsoaGtbA");
                        str = "F2U5dA1uKnNvdCVlOWUVZAluM18mYQFr";
                        str2 = "kCvTltpI";
                    }
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
                    alldocumentreader.office.viewer.filereader.main.setting.b.a aVar4 = bVar.f504l0;
                    kotlin.jvm.internal.f.c(aVar4);
                    aVar4.q(iIntValue);
                }
                bVar.u0();
                break;
            case 1:
                Context context2 = (Context) obj;
                z zVar = (z) obj2;
                int i12 = z.f733o0;
                kotlin.jvm.internal.f.f(context2, fd.b.t("VmMBbhFlInQ=", "ZFStXufE"));
                kotlin.jvm.internal.f.f(zVar, fd.b.t("BmgHc0Ew", "Us036Byn"));
                try {
                    Intent intent3 = new Intent("android.intent.action.GET_CONTENT");
                    intent3.setType("*/*");
                    intent3.addCategory("android.intent.category.OPENABLE");
                    PackageManager packageManager = context2.getPackageManager();
                    List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent3, 65536);
                    HashSet hashSet = new HashSet();
                    Iterator<ResolveInfo> it = listQueryIntentActivities2.iterator();
                    while (it.hasNext()) {
                        ActivityInfo activityInfo2 = it.next().activityInfo;
                        if (activityInfo2 != null) {
                            String str4 = activityInfo2.packageName;
                            if (!TextUtils.isEmpty(str4) && !hashSet.contains(str4)) {
                                hashSet.add(str4);
                                int i13 = str4.toLowerCase().contains("file") ? 10 : 0;
                                String str5 = activityInfo2.name;
                                if (str5 != null && str5.toLowerCase().contains("file")) {
                                    i13 += 10;
                                }
                                ApplicationInfo applicationInfo = activityInfo2.applicationInfo;
                                if (applicationInfo != null && (applicationInfo.flags & 1) != 0) {
                                    i13 += 40;
                                }
                                if (str4.startsWith("com.android")) {
                                    i13--;
                                }
                                if (i13 >= 50) {
                                    str3 = str4;
                                    if (TextUtils.isEmpty(str3)) {
                                        z10 = false;
                                    } else {
                                        intent2 = new Intent("android.intent.action.MAIN");
                                        intent2.addCategory("android.intent.category.LAUNCHER");
                                        intent2.setPackage(str3);
                                        try {
                                            listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 0);
                                            if (listQueryIntentActivities.size() <= 0 && (activityInfo = listQueryIntentActivities.get(0).activityInfo) != null) {
                                                intent2.setClassName(activityInfo.packageName, activityInfo.name);
                                                intent2.addFlags(268435456);
                                                context2.startActivity(intent2);
                                            } else {
                                                z10 = false;
                                            }
                                            break;
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (!z10) {
                                        intent = new Intent("android.intent.action.MAIN");
                                        intent.setFlags(67108864);
                                        intent.addCategory("android.intent.category.HOME");
                                        if (!(context2 instanceof Activity)) {
                                            intent.addFlags(268435456);
                                        }
                                        try {
                                            context2.startActivity(intent);
                                            break;
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    zVar.u0();
                                    break;
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(str3)) {
                        intent2 = new Intent("android.intent.action.MAIN");
                        intent2.addCategory("android.intent.category.LAUNCHER");
                        intent2.setPackage(str3);
                        listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 0);
                        if (listQueryIntentActivities.size() <= 0) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        intent = new Intent("android.intent.action.MAIN");
                        intent.setFlags(67108864);
                        intent.addCategory("android.intent.category.HOME");
                        if (!(context2 instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context2.startActivity(intent);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                zVar.u0();
                break;
            default:
                q qVar = (q) obj2;
                kotlin.jvm.internal.f.f(qVar, fd.b.t("BmgHc0Ew", "nT0zTPaU"));
                qVar.f893g.d((String) obj);
                break;
        }
    }
}
