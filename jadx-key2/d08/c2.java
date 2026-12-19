package d08;

import d98.fq;

/* JADX INFO: loaded from: classes2.dex */
public final class c2 {
    public final String B;
    public final q41.p C;

    public c2(String str, q41.p pVar) {
        this.B = str;
        this.C = pVar;
    }

    public static c2 B(c2 c2Var, q41.p pVar) {
        String str = c2Var.B;
        c2Var.getClass();
        return new c2(str, pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return p70.q.H(this.B, c2Var.B) && p70.q.H(this.C, c2Var.C);
    }

    public final int hashCode() {
        String str = this.B;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        q41.p pVar = this.C;
        return iHashCode + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.B;
        String strJ = str != null ? z7.d.J(str.length(), " chars") : "none";
        q41.p pVar = this.C;
        return fq.B5("McpRawBootstrapResponse(serverBase=", strJ, ", tools=", pVar != null ? z7.d.J(pVar.L(), " bytes") : "none", ")");
    }
}
