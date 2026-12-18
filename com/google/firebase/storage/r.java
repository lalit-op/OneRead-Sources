package com.google.firebase.storage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.ads.ADRequestList;
import com.google.android.gms.common.api.Status;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends n<b> {
    public static final Random B = new Random();
    public static final a0.a C = new a0.a();
    public static final qb.e D = qb.e.f15528a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f8634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Uri f8635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ve.b f8636m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final pd.a f8638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final nd.a f8639p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ve.c f8641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f8642s;
    public volatile f t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile Uri f8643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile Exception f8644v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile String f8646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile long f8647z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicLong f8637n = new AtomicLong(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8640q = 262144;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile Exception f8645w = null;
    public volatile int x = 0;
    public int A = 0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ we.a f8648a;

        public a(we.d dVar) {
            this.f8648a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r rVar = r.this;
            ve.f.b(rVar.f8638o);
            String strA = ve.f.a(rVar.f8639p);
            fd.e eVar = rVar.f8634k.f8599b.f8585a;
            eVar.a();
            this.f8648a.m(eVar.f11351a, strA);
        }
    }

    public class b extends n<b>.b {
        public b(r rVar, StorageException storageException) {
            super(rVar, storageException);
        }
    }

    public r(g gVar, Uri uri) {
        InputStream bufferedInputStream;
        InputStream inputStreamOpenInputStream;
        long statSize;
        this.f8643u = null;
        this.f8644v = null;
        com.google.android.gms.common.internal.l.h(uri);
        com.google.firebase.storage.b bVar = gVar.f8599b;
        this.f8634k = gVar;
        this.t = null;
        me.b<pd.a> bVar2 = bVar.f8586b;
        pd.a aVar = bVar2 != null ? bVar2.get() : null;
        this.f8638o = aVar;
        me.b<nd.a> bVar3 = bVar.f8587c;
        nd.a aVar2 = bVar3 != null ? bVar3.get() : null;
        this.f8639p = aVar2;
        this.f8635l = uri;
        this.f8647z = 60000L;
        fd.e eVar = gVar.f8599b.f8585a;
        eVar.a();
        this.f8641r = new ve.c(eVar.f11351a, aVar, aVar2);
        try {
            fd.e eVar2 = gVar.f8599b.f8585a;
            eVar2.a();
            ContentResolver contentResolver = eVar2.f11351a.getContentResolver();
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, ADRequestList.ORDER_R);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e4) {
                            e = e4;
                            Log.w("UploadTask", "could not retrieve file size for upload " + this.f8635l.toString(), e);
                        }
                    } else {
                        statSize = -1;
                    }
                } catch (IOException e10) {
                    e = e10;
                    statSize = -1;
                }
            } catch (NullPointerException e11) {
                Log.w("UploadTask", "NullPointerException during file size calculation.", e11);
            }
            inputStreamOpenInputStream = contentResolver.openInputStream(this.f8635l);
            if (inputStreamOpenInputStream != null) {
                if (statSize == -1) {
                    try {
                        inputStreamOpenInputStream.available();
                    } catch (IOException unused) {
                    }
                }
                try {
                    bufferedInputStream = new BufferedInputStream(inputStreamOpenInputStream);
                } catch (FileNotFoundException e12) {
                    bufferedInputStream = inputStreamOpenInputStream;
                    e = e12;
                    Log.e("UploadTask", "could not locate file for uploading:" + this.f8635l.toString());
                    this.f8644v = e;
                }
                inputStreamOpenInputStream = bufferedInputStream;
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            bufferedInputStream = null;
            Log.e("UploadTask", "could not locate file for uploading:" + this.f8635l.toString());
            this.f8644v = e;
            inputStreamOpenInputStream = bufferedInputStream;
            this.f8636m = new ve.b(inputStreamOpenInputStream);
            this.f8642s = true;
            this.f8643u = null;
        }
        this.f8636m = new ve.b(inputStreamOpenInputStream);
        this.f8642s = true;
        this.f8643u = null;
    }

    public final boolean B(we.c cVar) {
        try {
            Log.d("UploadTask", "Waiting " + this.A + " milliseconds");
            a0.a aVar = C;
            int iNextInt = this.A + B.nextInt(250);
            aVar.getClass();
            Thread.sleep(iNextInt);
            boolean zF = F(cVar);
            if (zF) {
                this.A = 0;
            }
            return zF;
        } catch (InterruptedException e4) {
            Log.w("UploadTask", "thread interrupted during exponential backoff.");
            Thread.currentThread().interrupt();
            this.f8645w = e4;
            return false;
        }
    }

    public final boolean C(we.b bVar) {
        int i10 = bVar.f18639e;
        this.f8641r.getClass();
        if ((i10 >= 500 && i10 < 600) || i10 == -2 || i10 == 429 || i10 == 408) {
            i10 = -2;
        }
        this.x = i10;
        this.f8645w = bVar.f18636a;
        this.f8646y = bVar.i("X-Goog-Upload-Status");
        int i11 = this.x;
        return (i11 == 308 || (i11 >= 200 && i11 < 300)) && this.f8645w == null;
    }

    public final boolean D(boolean z10) {
        we.e eVar = new we.e(this.f8634k.a(), this.f8634k.f8599b.f8585a, this.f8643u);
        if ("final".equals(this.f8646y)) {
            return false;
        }
        if (z10) {
            if (!G(eVar)) {
                return false;
            }
        } else if (!F(eVar)) {
            return false;
        }
        if ("final".equals(eVar.i("X-Goog-Upload-Status"))) {
            e = new IOException("The server has terminated the upload session");
        } else {
            String strI = eVar.i("X-Goog-Upload-Size-Received");
            long j10 = !TextUtils.isEmpty(strI) ? Long.parseLong(strI) : 0L;
            long j11 = this.f8637n.get();
            if (j11 > j10) {
                e = new IOException("Unexpected error. The server lost a chunk update.");
            } else {
                if (j11 >= j10) {
                    return true;
                }
                try {
                    long j12 = j10 - j11;
                    if (this.f8636m.a((int) j12) != j12) {
                        this.f8644v = new IOException("Unexpected end of stream encountered.");
                        return false;
                    }
                    if (this.f8637n.compareAndSet(j11, j10)) {
                        return true;
                    }
                    Log.e("UploadTask", "Somehow, the uploaded bytes changed during an uploaded.  This should nothappen");
                    this.f8644v = new IllegalStateException("uploaded bytes changed unexpectedly.");
                    return false;
                } catch (IOException e4) {
                    e = e4;
                    Log.e("UploadTask", "Unable to recover position in Stream during resumable upload", e);
                }
            }
        }
        this.f8644v = e;
        return false;
    }

    public final void E() {
        ThreadPoolExecutor threadPoolExecutor = p.f8625a;
        p.f8626b.execute(new defpackage.a(this, 15));
    }

    public final boolean F(we.b bVar) {
        ve.f.b(this.f8638o);
        String strA = ve.f.a(this.f8639p);
        fd.e eVar = this.f8634k.f8599b.f8585a;
        eVar.a();
        bVar.m(eVar.f11351a, strA);
        return C(bVar);
    }

    public final boolean G(we.b bVar) {
        ve.c cVar = this.f8641r;
        cVar.getClass();
        ve.c.f17295g.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 600000;
        ve.f.b(cVar.f17297b);
        bVar.m(cVar.f17296a, ve.f.a(cVar.f17298c));
        int i10 = 1000;
        while (true) {
            ve.c.f17295g.getClass();
            if (SystemClock.elapsedRealtime() + ((long) i10) <= jElapsedRealtime && !bVar.k()) {
                int i11 = bVar.f18639e;
                if (!((i11 >= 500 && i11 < 600) || i11 == -2 || i11 == 429 || i11 == 408)) {
                    break;
                }
                try {
                    a0.a aVar = ve.c.f17294f;
                    int iNextInt = ve.c.f17293e.nextInt(250) + i10;
                    aVar.getClass();
                    Thread.sleep(iNextInt);
                    if (i10 < 30000) {
                        if (bVar.f18639e != -2) {
                            i10 *= 2;
                            Log.w("ExponenentialBackoff", "network error occurred, backing off/sleeping.");
                        } else {
                            Log.w("ExponenentialBackoff", "network unavailable, sleeping.");
                            i10 = 1000;
                        }
                    }
                    if (cVar.d) {
                        break;
                    }
                    bVar.f18636a = null;
                    bVar.f18639e = 0;
                    ve.f.b(cVar.f17297b);
                    bVar.m(cVar.f17296a, ve.f.a(cVar.f17298c));
                } catch (InterruptedException unused) {
                    Log.w("ExponenentialBackoff", "thread interrupted during exponential backoff.");
                    Thread.currentThread().interrupt();
                }
            } else {
                break;
            }
        }
        return C(bVar);
    }

    public final boolean H() {
        if (!"final".equals(this.f8646y)) {
            return true;
        }
        if (this.f8644v == null) {
            this.f8644v = new IOException("The server has terminated the upload session", this.f8645w);
        }
        A(64);
        return false;
    }

    public final boolean I() {
        if (this.f8619h == 128) {
            return false;
        }
        if (Thread.interrupted()) {
            this.f8644v = new InterruptedException();
            A(64);
            return false;
        }
        if (this.f8619h == 32) {
            A(256);
            return false;
        }
        if (this.f8619h == 8) {
            A(16);
            return false;
        }
        if (!H()) {
            return false;
        }
        if (this.f8643u == null) {
            if (this.f8644v == null) {
                this.f8644v = new IllegalStateException("Unable to obtain an upload URL.");
            }
            A(64);
            return false;
        }
        if (this.f8644v != null) {
            A(64);
            return false;
        }
        boolean z10 = this.f8645w != null || this.x < 200 || this.x >= 300;
        qb.e eVar = D;
        eVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.f8647z;
        eVar.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + ((long) this.A);
        if (z10) {
            if (jElapsedRealtime2 > jElapsedRealtime || !D(true)) {
                if (H()) {
                    A(64);
                }
                return false;
            }
            this.A = Math.max(this.A * 2, 1000);
        }
        return true;
    }

    @Override // com.google.firebase.storage.n
    public final g u() {
        return this.f8634k;
    }

    @Override // com.google.firebase.storage.n
    public final void v() {
        this.f8641r.d = true;
        we.d dVar = this.f8643u != null ? new we.d(this.f8634k.a(), this.f8634k.f8599b.f8585a, this.f8643u) : null;
        if (dVar != null) {
            p.f8625a.execute(new a(dVar));
        }
        this.f8644v = StorageException.fromErrorStatus(Status.f7226i);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    @Override // com.google.firebase.storage.n
    public final void w() {
        g gVar;
        String str;
        this.f8641r.d = false;
        if (!A(4)) {
            Log.d("UploadTask", "The upload cannot continue as it is not in a valid state.");
            return;
        }
        g gVar2 = this.f8634k;
        Uri uri = gVar2.f8598a;
        String path = uri.getPath();
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(path)) {
            gVar = null;
        } else {
            String strSubstring = PackagingURIHelper.FORWARD_SLASH_STRING;
            if (path.equals(PackagingURIHelper.FORWARD_SLASH_STRING)) {
                gVar = null;
            } else {
                int iLastIndexOf = path.lastIndexOf(47);
                if (iLastIndexOf != -1) {
                    strSubstring = path.substring(0, iLastIndexOf);
                }
                gVar = new g(uri.buildUpon().path(strSubstring).build(), gVar2.f8599b);
            }
        }
        if (gVar == null) {
            this.f8644v = new IllegalArgumentException("Cannot upload to getRoot. You should upload to a storage location such as .getReference('image.png').putFile...");
        }
        if (this.f8644v != null) {
            return;
        }
        if (this.f8643u == null) {
            String type = this.t != null ? this.t.f8591a.f8597b : null;
            if (this.f8635l != null && TextUtils.isEmpty(type)) {
                fd.e eVar = this.f8634k.f8599b.f8585a;
                eVar.a();
                type = eVar.f11351a.getContentResolver().getType(this.f8635l);
            }
            if (TextUtils.isEmpty(type)) {
                type = "application/octet-stream";
            }
            ve.e eVarA = this.f8634k.a();
            fd.e eVar2 = this.f8634k.f8599b.f8585a;
            if (this.t != null) {
                f fVar = this.t;
                fVar.getClass();
                HashMap map = new HashMap();
                f.b<String> bVar = fVar.f8591a;
                if (bVar.f8596a) {
                    map.put("contentType", bVar.f8597b);
                }
                if (fVar.f8595f.f8596a) {
                    map.put("metadata", new JSONObject(fVar.f8595f.f8597b));
                }
                f.b<String> bVar2 = fVar.f8592b;
                if (bVar2.f8596a) {
                    map.put("cacheControl", bVar2.f8597b);
                }
                f.b<String> bVar3 = fVar.f8593c;
                if (bVar3.f8596a) {
                    map.put("contentDisposition", bVar3.f8597b);
                }
                f.b<String> bVar4 = fVar.d;
                if (bVar4.f8596a) {
                    map.put("contentEncoding", bVar4.f8597b);
                }
                f.b<String> bVar5 = fVar.f8594e;
                if (bVar5.f8596a) {
                    map.put("contentLanguage", bVar5.f8597b);
                }
                jSONObject = new JSONObject(map);
            }
            we.f fVar2 = new we.f(eVarA, eVar2, jSONObject, type);
            if (G(fVar2)) {
                String strI = fVar2.i("X-Goog-Upload-URL");
                if (!TextUtils.isEmpty(strI)) {
                    this.f8643u = Uri.parse(strI);
                }
            }
        } else {
            D(false);
        }
        boolean zI = I();
        while (zI) {
            try {
                this.f8636m.b(this.f8640q);
                int iMin = Math.min(this.f8640q, this.f8636m.f17291c);
                we.c cVar = new we.c(this.f8634k.a(), this.f8634k.f8599b.f8585a, this.f8643u, this.f8636m.f17290b, this.f8637n.get(), iMin, this.f8636m.d);
                if (B(cVar)) {
                    this.f8637n.getAndAdd(iMin);
                    ve.b bVar6 = this.f8636m;
                    if (bVar6.d) {
                        try {
                            JSONObject jSONObjectH = cVar.h();
                            f fVar3 = new f();
                            jSONObjectH.optString("generation");
                            jSONObjectH.optString("name");
                            jSONObjectH.optString("bucket");
                            jSONObjectH.optString("metageneration");
                            jSONObjectH.optString("timeCreated");
                            jSONObjectH.optString("updated");
                            jSONObjectH.optLong("size");
                            jSONObjectH.optString("md5Hash");
                            if (jSONObjectH.has("metadata") && !jSONObjectH.isNull("metadata")) {
                                JSONObject jSONObject2 = jSONObjectH.getJSONObject("metadata");
                                Iterator<String> itKeys = jSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String string = jSONObject2.getString(next);
                                    if (!fVar3.f8595f.f8596a) {
                                        fVar3.f8595f = f.b.b(new HashMap());
                                    }
                                    fVar3.f8595f.f8597b.put(next, string);
                                }
                            }
                            String strA = f.a.a(jSONObjectH, "contentType");
                            if (strA != null) {
                                fVar3.f8591a = f.b.b(strA);
                            }
                            String strA2 = f.a.a(jSONObjectH, "cacheControl");
                            if (strA2 != null) {
                                fVar3.f8592b = f.b.b(strA2);
                            }
                            String strA3 = f.a.a(jSONObjectH, "contentDisposition");
                            if (strA3 != null) {
                                fVar3.f8593c = f.b.b(strA3);
                            }
                            String strA4 = f.a.a(jSONObjectH, "contentEncoding");
                            if (strA4 != null) {
                                fVar3.d = f.b.b(strA4);
                            }
                            String strA5 = f.a.a(jSONObjectH, "contentLanguage");
                            if (strA5 != null) {
                                fVar3.f8594e = f.b.b(strA5);
                            }
                            this.t = new f(fVar3, true);
                            A(4);
                            A(128);
                        } catch (JSONException e4) {
                            Log.e("UploadTask", "Unable to parse resulting metadata from upload:" + cVar.f18640f, e4);
                            this.f8644v = e4;
                        }
                    } else {
                        bVar6.a(iMin);
                        int i10 = this.f8640q;
                        if (i10 < 33554432) {
                            this.f8640q = i10 * 2;
                            str = "Increasing chunk size to " + this.f8640q;
                        }
                    }
                    zI = I();
                    if (zI) {
                        A(4);
                    }
                } else {
                    this.f8640q = 262144;
                    str = "Resetting chunk size to " + this.f8640q;
                }
                Log.d("UploadTask", str);
            } catch (IOException e10) {
                Log.e("UploadTask", "Unable to read bytes for uploading", e10);
                this.f8644v = e10;
            }
            zI = I();
            if (zI) {
                A(4);
            }
        }
        if (!this.f8642s || this.f8619h == 16) {
            return;
        }
        try {
            this.f8636m.f17289a.close();
        } catch (IOException e11) {
            Log.e("UploadTask", "Unable to close stream.", e11);
        }
    }

    @Override // com.google.firebase.storage.n
    public final b y() {
        StorageException storageExceptionFromExceptionAndHttpCode = StorageException.fromExceptionAndHttpCode(this.f8644v != null ? this.f8644v : this.f8645w, this.x);
        this.f8637n.get();
        return new b(this, storageExceptionFromExceptionAndHttpCode);
    }
}
