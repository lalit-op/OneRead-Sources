package com.google.firebase.storage;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class StorageRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-gcs";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$getComponents$0(qd.d dVar) {
        return new c((fd.e) dVar.a(fd.e.class), dVar.d(pd.a.class), dVar.d(nd.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qd.c<?>> getComponents() {
        qd.c.a aVarA = qd.c.a(c.class);
        aVarA.f15598a = LIBRARY_NAME;
        aVarA.a(qd.m.a(fd.e.class));
        aVarA.a(new qd.m(0, 1, pd.a.class));
        aVarA.a(new qd.m(0, 1, nd.a.class));
        aVarA.f15602f = new alldocumentreader.office.viewer.filereader.utils.d();
        return Arrays.asList(aVarA.b(), se.f.a(LIBRARY_NAME, "20.1.0"));
    }
}
