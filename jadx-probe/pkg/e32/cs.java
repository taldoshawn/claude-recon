package e32;

import com.anthropic.claude.core.telemetry.SilentException;
import d54.bq1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cs implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ String CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ cs(f92.d0 d0Var, String str, String str2, boolean z, boolean z8, boolean z10) {
        this.CM = d0Var;
        this.CG = str;
        this.CH = z;
        this.CJ = str2;
        this.CK = z8;
        this.CL = z10;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CH;
        Object obj2 = this.CM;
        switch (b) {
            case 0:
                String str = (String) obj2;
                n1.b9 b9Var = (n1.b9) obj;
                if (z) {
                    n1.b6.BQ(this.CG, b9Var);
                } else if (this.CK) {
                    n1.b6.BQ(this.CJ, b9Var);
                } else if (this.CL) {
                    n1.b6.BQ(str, b9Var);
                }
                break;
            default:
                f92.d0 d0Var = (f92.d0) obj2;
                f92.dl dlVar = (f92.dl) obj;
                String str2 = this.CG;
                bq1 bq1Var = z ? null : new bq1(d0Var, str2, this.CJ, this.CK, this.CL, (byte) 6);
                if (dlVar != null) {
                    Throwable th = dlVar.R;
                    g59.z zVar = g59.z.CG;
                    if (th == null) {
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.K(zVar, "hub client tool result submit gave up; the server turn waits on it", new g59.b2[0], null, null, 56);
                    } else if (g59.q.J(th) && !d0Var.CM.contains(new k32.fm(str2))) {
                        if (bq1Var == null) {
                            g59.b1.M(g59.b1.B, new SilentException("hub client tool result not delivered on its second try either; the server turn waits on it"), null, zVar, null, null, 58);
                        } else {
                            d0Var.K2.put(new k32.fm(str2), bq1Var);
                        }
                    }
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ cs(boolean z, String str, boolean z8, String str2, boolean z10, String str3) {
        this.CH = z;
        this.CG = str;
        this.CK = z8;
        this.CJ = str2;
        this.CL = z10;
        this.CM = str3;
    }
}
