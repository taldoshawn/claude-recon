package j82;

import d09.tc;
import d09.td;

/* JADX INFO: loaded from: classes6.dex */
public final class dq {
    public final String B;
    public final String C;
    public final boolean D;
    public final p80.t F;
    public final boolean G;
    public final fl H;
    public int J = 1;
    public td K;

    public dq(String str, String str2, boolean z, p80.t tVar, boolean z8, fl flVar) {
        this.B = str;
        this.C = str2;
        this.D = z;
        this.F = tVar;
        this.G = z8;
        this.H = flVar;
    }

    public final td B() {
        td tdVar = this.K;
        if (tdVar != null) {
            return tdVar;
        }
        fl flVar = this.H;
        td tdVarH = flVar != null ? flVar.H(this.B) : null;
        return tdVarH == null ? tc.CH : tdVarH;
    }
}
