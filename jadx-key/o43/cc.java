package o43;

import d98.fq;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
final class cc extends g.f {
    private final String B;
    private final Set C;

    public /* synthetic */ cc(String str, Set set, cb cbVar) {
        this.B = str;
        this.C = set;
    }

    @Override // o43.g.f
    public final String C() {
        return this.B;
    }

    @Override // o43.g.f
    public final Set D() {
        return this.C;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g.f) {
            g.f fVar = (g.f) obj;
            String str = this.B;
            if (str != null ? str.equals(fVar.C()) : fVar.C() == null) {
                if (this.C.equals(fVar.D())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.B;
        return this.C.hashCode() ^ (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return fq.N(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.B, ", verdictOptOut=", this.C.toString(), "}");
    }
}
