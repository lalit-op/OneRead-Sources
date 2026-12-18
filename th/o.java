package th;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import java.util.ArrayList;
import java.util.Set;
import lib.zj.pdfeditor.PageView;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageView f16367b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f16368a;

        public a(Intent intent) {
            this.f16368a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            ArrayList<x4.a.c> arrayList;
            String str;
            String str2;
            if (o.this.f16367b.M != null) {
                Log.d("PDFPreviewAct", "extractTxt: sendBroadcast");
                x4.a aVarA = x4.a.a(o.this.f16367b.M);
                Intent intent = this.f16368a;
                synchronized (aVarA.f18707b) {
                    String action = intent.getAction();
                    String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(aVarA.f18706a.getContentResolver());
                    Uri data = intent.getData();
                    String scheme = intent.getScheme();
                    Set<String> categories = intent.getCategories();
                    boolean z10 = (intent.getFlags() & 8) != 0;
                    if (z10) {
                        Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                    }
                    ArrayList<x4.a.c> arrayList2 = aVarA.f18708c.get(intent.getAction());
                    if (arrayList2 != null) {
                        if (z10) {
                            Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                        }
                        ArrayList arrayList3 = null;
                        int i11 = 0;
                        while (i11 < arrayList2.size()) {
                            x4.a.c cVar = arrayList2.get(i11);
                            if (z10) {
                                Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f18713a);
                            }
                            if (cVar.f18715c) {
                                if (z10) {
                                    Log.v("LocalBroadcastManager", "  Filter's target already added");
                                }
                                arrayList = arrayList2;
                                i10 = i11;
                                str = scheme;
                            } else {
                                i10 = i11;
                                arrayList = arrayList2;
                                str = scheme;
                                int iMatch = cVar.f18713a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                                if (iMatch >= 0) {
                                    if (z10) {
                                        Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                    }
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(cVar);
                                    cVar.f18715c = true;
                                } else if (z10) {
                                    if (iMatch == -4) {
                                        str2 = MyTargetNativeAdapter.EXTRA_KEY_CATEGORY;
                                    } else if (iMatch == -3) {
                                        str2 = "action";
                                    } else if (iMatch != -2) {
                                        str2 = iMatch != -1 ? "unknown reason" : "type";
                                    } else {
                                        str2 = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str2);
                                }
                            }
                            i11 = i10 + 1;
                            arrayList2 = arrayList;
                            scheme = str;
                        }
                        if (arrayList3 != null) {
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                ((x4.a.c) arrayList3.get(i12)).f18715c = false;
                            }
                            aVarA.d.add(new x4.a.b(intent, arrayList3));
                            if (!aVarA.f18709e.hasMessages(1)) {
                                aVarA.f18709e.sendEmptyMessage(1);
                            }
                        }
                    }
                }
            }
        }
    }

    public o(PageView pageView, int i10) {
        this.f16367b = pageView;
        this.f16366a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int length;
        PageView pageView = this.f16367b;
        z[][] text = pageView.getText();
        Intent intent = new Intent("ACTION_EXTRACT_TXT_END");
        intent.putExtra("pageNum", this.f16366a);
        if (text != null) {
            length = text.length;
            Log.d("PDFPreviewAct", "extractTxt:size " + length);
        } else {
            length = 0;
        }
        intent.putExtra("txtSize", length);
        pageView.post(new a(intent));
    }
}
