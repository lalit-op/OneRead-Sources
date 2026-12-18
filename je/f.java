package je;

import com.google.firebase.encoders.EncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13176a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13177b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ge.b f13178c;
    public final com.google.firebase.encoders.proto.b d;

    public f(com.google.firebase.encoders.proto.b bVar) {
        this.d = bVar;
    }

    @Override // ge.f
    public final ge.f e(String str) {
        if (this.f13176a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f13176a = true;
        this.d.e(this.f13178c, str, this.f13177b);
        return this;
    }

    @Override // ge.f
    public final ge.f f(boolean z10) {
        if (this.f13176a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f13176a = true;
        this.d.f(this.f13178c, z10 ? 1 : 0, this.f13177b);
        return this;
    }
}
