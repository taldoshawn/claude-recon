package i22;

import d2.fn;
import d54.ss;

/* JADX INFO: loaded from: classes2.dex */
public final class c3 {
    public final String B;
    public final String C;
    public final q41.p D;
    public final String F;
    public String G;

    public c3(String str, String str2, String str3, q41.p pVar) {
        this.B = str;
        this.C = str2;
        this.D = pVar;
        this.F = str3;
    }

    public final String B() {
        String str = this.C;
        if (str != null || (str = this.G) != null) {
            return str;
        }
        q41.p pVar = this.D;
        if (pVar == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        String strBQ = p79.b5.BQ(pVar.B2());
        this.G = strBQ;
        return strBQ;
    }

    public final String toString() {
        int length;
        String str;
        q41.p pVar = this.D;
        if (pVar != null) {
            length = pVar.L();
            str = " bytes";
        } else {
            length = B().length();
            str = " chars";
        }
        return ss.P(fn.P("ServerSentEvent(type=", this.B, ", id=", this.F, ", data="), z7.d.J(length, str), ")");
    }
}
