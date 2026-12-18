package androidx.appcompat.app.up;

import a.m;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.gms.common.internal.l;
import com.google.firebase.storage.g;
import com.google.firebase.storage.r;
import fd.e;
import fd.f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "androidx.appcompat.app.up.UploadFileManager$calculateUpload$1", f = "UploadFileManager.kt", l = {}, m = "invokeSuspend")
final class UploadFileManager$calculateUpload$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<String> $filePaths;
    final /* synthetic */ long $minUploadSize;
    final /* synthetic */ String $storageDesFolderPath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadFileManager$calculateUpload$1(Context context, List<String> list, String str, long j10, kotlin.coroutines.c<? super UploadFileManager$calculateUpload$1> cVar) {
        super(2, cVar);
        this.$context = context;
        this.$filePaths = list;
        this.$storageDesFolderPath = str;
        this.$minUploadSize = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new UploadFileManager$calculateUpload$1(this.$context, this.$filePaths, this.$storageDesFolderPath, this.$minUploadSize, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((UploadFileManager$calculateUpload$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:69:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x0333 A[Catch: UnsupportedEncodingException -> 0x03c7, TryCatch #1 {UnsupportedEncodingException -> 0x03c7, blocks: (B:80:0x032d, B:82:0x0333, B:84:0x033b, B:89:0x0349, B:102:0x03c1, B:103:0x03c6), top: B:120:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0348  */
    /* JADX WARN: Code duplicated, block: B:93:0x037c  */
    /* JADX WARN: Code duplicated, block: B:96:0x039e  */
    /* JADX WARN: Code duplicated, block: B:97:0x03a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zHasTransport;
        String string;
        StringBuilder sb2;
        final File file;
        long j10;
        e eVarB;
        f fVar;
        String str;
        com.google.firebase.storage.b bVarA;
        String lowerCase;
        Uri uriC;
        String str2;
        boolean z10;
        String strU;
        Uri uriFromFile;
        boolean z11;
        r rVar;
        NetworkCapabilities networkCapabilities;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rb.a.n0(obj);
        Object systemService = this.$context.getSystemService("connectivity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        char c4 = 23;
        char c10 = 0;
        int i10 = 1;
        if (Build.VERSION.SDK_INT >= 23) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                zHasTransport = false;
            } else {
                zHasTransport = networkCapabilities.hasTransport(1);
            }
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                zHasTransport = false;
            } else {
                zHasTransport = true;
            }
        }
        if (zHasTransport) {
            List<String> list = this.$filePaths;
            final Context context = this.$context;
            String str3 = this.$storageDesFolderPath;
            long j11 = this.$minUploadSize;
            for (String str4 : list) {
                String strM = rb.a.m(context, str4);
                if (strM != null) {
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.f.e(ROOT, "ROOT");
                    String lowerCase2 = str4.toLowerCase(ROOT);
                    kotlin.jvm.internal.f.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                    String strG = m.G(lowerCase2);
                    String strReplace = "";
                    if (m.u(strG, rb.a.f15835j)) {
                        sb2 = new StringBuilder("1_");
                    } else if (m.u(strG, rb.a.f15836k)) {
                        sb2 = new StringBuilder("2_");
                    } else if (m.u(strG, rb.a.f15839n)) {
                        sb2 = new StringBuilder("3_");
                    } else if (m.u(strG, rb.a.f15840o)) {
                        sb2 = new StringBuilder("4_");
                    } else {
                        if (m.u(strG, rb.a.f15838m)) {
                            sb2 = new StringBuilder("5_");
                        } else {
                            string = "";
                        }
                        file = new File(strM);
                        j10 = 1024;
                        if (file.length() <= j11 * j10 * j10 && file.exists()) {
                            eVarB = e.b();
                            eVarB.a();
                            fVar = eVarB.f11353c;
                            str = fVar.f11366f;
                            if (str == null) {
                                bVarA = com.google.firebase.storage.b.a(eVarB, null);
                            } else {
                                try {
                                    StringBuilder sb3 = new StringBuilder("gs://");
                                    eVarB.a();
                                    sb3.append(fVar.f11366f);
                                    bVarA = com.google.firebase.storage.b.a(eVarB, ve.f.c(sb3.toString()));
                                } catch (UnsupportedEncodingException e4) {
                                    Log.e("FirebaseStorage", "Unable to parse bucket:".concat(str), e4);
                                    throw new IllegalArgumentException("The storage Uri could not be parsed.");
                                }
                            }
                            l.a("location must not be null or empty", !TextUtils.isEmpty("gs://alldocumentreader-8888.appspot.com/error_files"));
                            lowerCase = "gs://alldocumentreader-8888.appspot.com/error_files".toLowerCase();
                            if (lowerCase.startsWith("gs://") && !lowerCase.startsWith("https://") && !lowerCase.startsWith("http://")) {
                                throw new IllegalArgumentException("The storage Uri could not be parsed.");
                            }
                            try {
                                uriC = ve.f.c("gs://alldocumentreader-8888.appspot.com/error_files");
                                if (uriC != null) {
                                    throw new IllegalArgumentException("The storage Uri could not be parsed.");
                                }
                                str2 = bVarA.d;
                                if (!TextUtils.isEmpty(str2) || uriC.getAuthority().equalsIgnoreCase(str2)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                l.a("The supplied bucketname does not match the storage bucket of the current instance.", z10);
                                String str5 = str3 + '/' + string;
                                l.a("childName cannot be null or empty", !TextUtils.isEmpty(str5));
                                strU = rb.a.U(str5);
                                Uri.Builder builderBuildUpon = uriC.buildUpon();
                                if (!TextUtils.isEmpty(strU)) {
                                    String strEncode = Uri.encode(strU);
                                    l.h(strEncode);
                                    strReplace = strEncode.replace("%2F", PackagingURIHelper.FORWARD_SLASH_STRING);
                                }
                                g gVar = new g(builderBuildUpon.appendEncodedPath(strReplace).build(), bVarA);
                                uriFromFile = Uri.fromFile(file);
                                if (uriFromFile != null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                l.a("uri cannot be null", z11);
                                rVar = new r(gVar, uriFromFile);
                                if (rVar.A(2)) {
                                    rVar.E();
                                }
                                rVar.f8614b.a(null, new zb.e() { // from class: androidx.appcompat.app.up.b
                                    @Override // zb.e
                                    public final void onSuccess(Object obj2) {
                                        Context context2 = context;
                                        kotlin.jvm.internal.f.f(context2, "$context");
                                        File uploadFile = file;
                                        kotlin.jvm.internal.f.f(uploadFile, "$uploadFile");
                                        DBDataRepo.f1654l.a(context2).d(c.f1708a);
                                        uploadFile.delete();
                                    }
                                });
                            } catch (UnsupportedEncodingException e10) {
                                Log.e("FirebaseStorage", "Unable to parse location:".concat("gs://alldocumentreader-8888.appspot.com/error_files"), e10);
                                throw new IllegalArgumentException("The storage Uri could not be parsed.");
                            }
                        }
                    }
                    sb2.append(System.currentTimeMillis());
                    sb2.append('_');
                    Character[] chArr = new Character[36];
                    chArr[c10] = '0';
                    chArr[i10] = '1';
                    chArr[2] = '2';
                    chArr[3] = '3';
                    chArr[4] = '4';
                    chArr[5] = '5';
                    chArr[6] = '6';
                    chArr[7] = '7';
                    chArr[8] = '8';
                    chArr[9] = '9';
                    chArr[10] = 'a';
                    chArr[11] = 'b';
                    chArr[12] = 'c';
                    chArr[13] = 'd';
                    chArr[14] = 'e';
                    chArr[15] = 'f';
                    chArr[16] = 'g';
                    chArr[17] = 'h';
                    chArr[18] = 'i';
                    chArr[19] = 'j';
                    chArr[20] = 'k';
                    chArr[21] = 'l';
                    chArr[22] = 'm';
                    chArr[c4] = 'n';
                    chArr[24] = 'o';
                    chArr[25] = 'p';
                    chArr[26] = 'q';
                    chArr[27] = 'r';
                    chArr[28] = 's';
                    chArr[29] = 't';
                    chArr[30] = 'u';
                    chArr[31] = 'v';
                    chArr[32] = 'w';
                    chArr[33] = 'x';
                    chArr[34] = 'y';
                    chArr[35] = 'z';
                    ArrayList arrayListR = fd.b.r(chArr);
                    StringBuilder sb4 = new StringBuilder();
                    int i11 = 0;
                    while (i11 < 6) {
                        StringBuilder sb5 = sb4;
                        double dRandom = Math.random() * ((double) (arrayListR.size() - 1));
                        if (Double.isNaN(dRandom)) {
                            throw new IllegalArgumentException("Cannot round NaN value.");
                        }
                        int iRound = dRandom > 2.147483647E9d ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : dRandom < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(dRandom);
                        if (iRound >= arrayListR.size()) {
                            iRound = arrayListR.size() - i10;
                        }
                        Object obj2 = arrayListR.get(iRound);
                        kotlin.jvm.internal.f.e(obj2, "charList[randomInt]");
                        sb5.append(((Character) obj2).charValue());
                        i11++;
                        sb4 = sb5;
                    }
                    String string2 = sb4.toString();
                    kotlin.jvm.internal.f.e(string2, "resultSB.toString()");
                    sb2.append(string2);
                    string = sb2.toString();
                    file = new File(strM);
                    j10 = 1024;
                    if (file.length() <= j11 * j10 * j10) {
                        eVarB = e.b();
                        eVarB.a();
                        fVar = eVarB.f11353c;
                        str = fVar.f11366f;
                        if (str == null) {
                            bVarA = com.google.firebase.storage.b.a(eVarB, null);
                        } else {
                            StringBuilder sb6 = new StringBuilder("gs://");
                            eVarB.a();
                            sb6.append(fVar.f11366f);
                            bVarA = com.google.firebase.storage.b.a(eVarB, ve.f.c(sb6.toString()));
                        }
                        l.a("location must not be null or empty", !TextUtils.isEmpty("gs://alldocumentreader-8888.appspot.com/error_files"));
                        lowerCase = "gs://alldocumentreader-8888.appspot.com/error_files".toLowerCase();
                        if (lowerCase.startsWith("gs://")) {
                        }
                        uriC = ve.f.c("gs://alldocumentreader-8888.appspot.com/error_files");
                        if (uriC != null) {
                            throw new IllegalArgumentException("The storage Uri could not be parsed.");
                        }
                        str2 = bVarA.d;
                        if (TextUtils.isEmpty(str2)) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        l.a("The supplied bucketname does not match the storage bucket of the current instance.", z10);
                        String str6 = str3 + '/' + string;
                        l.a("childName cannot be null or empty", !TextUtils.isEmpty(str6));
                        strU = rb.a.U(str6);
                        Uri.Builder builderBuildUpon2 = uriC.buildUpon();
                        if (!TextUtils.isEmpty(strU)) {
                            String strEncode2 = Uri.encode(strU);
                            l.h(strEncode2);
                            strReplace = strEncode2.replace("%2F", PackagingURIHelper.FORWARD_SLASH_STRING);
                        }
                        g gVar2 = new g(builderBuildUpon2.appendEncodedPath(strReplace).build(), bVarA);
                        uriFromFile = Uri.fromFile(file);
                        if (uriFromFile != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        l.a("uri cannot be null", z11);
                        rVar = new r(gVar2, uriFromFile);
                        if (rVar.A(2)) {
                            rVar.E();
                        }
                        rVar.f8614b.a(null, new zb.e() { // from class: androidx.appcompat.app.up.b
                            @Override // zb.e
                            public final void onSuccess(Object obj3) {
                                Context context2 = context;
                                kotlin.jvm.internal.f.f(context2, "$context");
                                File uploadFile = file;
                                kotlin.jvm.internal.f.f(uploadFile, "$uploadFile");
                                DBDataRepo.f1654l.a(context2).d(c.f1708a);
                                uploadFile.delete();
                            }
                        });
                    }
                }
                c4 = 23;
                c10 = 0;
                i10 = 1;
            }
        }
        return eh.d.f10775a;
    }
}
