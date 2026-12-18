package ab;

import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public interface e<MediationAdT, MediationAdCallbackT> {
    void onFailure(oa.a aVar);

    MediationAdCallbackT onSuccess(MediationAdT mediationadt);
}
