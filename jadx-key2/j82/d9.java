package j82;

import d09.nm;
import d71.ht;
import j78.j9;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d9 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ dh CG;
    public final /* synthetic */ fh CH;

    public /* synthetic */ d9(fh fhVar, dh dhVar) {
        this.CF = (byte) 0;
        this.CH = fhVar;
        this.CG = dhVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        fh fhVar = this.CH;
        dh dhVar = this.CG;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th instanceof CancellationException) {
                    cj cjVar = fhVar.D;
                    h9.cj cjVar2 = cjVar.K;
                    boolean z = dhVar.L;
                    p80.t tVar = dhVar.B6;
                    if (!z && !dhVar.B5) {
                        c3 c3Var = cjVar.G;
                        p58.k kVar = dhVar.B7;
                        if (kVar == null) {
                            c3Var.C(tVar.D7(c3.F), new j9((byte) 10));
                        } else {
                            p90.cm cmVar = (p90.cm) kVar;
                            if (cmVar.S()) {
                                p80.t tVarB = dhVar.B8;
                                if (tVarB == null) {
                                    tVarB = fhVar.N.B();
                                }
                                int i = ck.C;
                                if (p80.j.J(tVar.B(), tVarB.B()) > 0) {
                                    tVar = tVarB;
                                }
                                c3Var.C(tVar.D7(c3.F), new j9((byte) 10));
                            } else {
                                cmVar.BM(new d7(c3Var, fhVar));
                            }
                        }
                    }
                    if (dhVar.K.G()) {
                        String str = fhVar.B;
                        String str2 = dhVar.J;
                        p80.t tVar2 = dhVar.H;
                        if (!((Set) cjVar2.getValue()).contains(new nm(str2)) && !tVar2.D()) {
                            cjVar2.setValue(p52.bs.B9((Set) cjVar2.getValue(), new nm(str2)));
                            p90.b9.BF(cjVar.C, null, 0, new ht(tVar2, cjVar, str, str2, (byte) 7), 3).BM(new j62.t(cjVar, str2, (byte) 29));
                        }
                    }
                }
                break;
            case 1:
                dhVar.B8 = fhVar.N.B();
                break;
            default:
                dhVar.B8 = fhVar.N.B();
                break;
        }
        return b2Var;
    }

    public /* synthetic */ d9(dh dhVar, fh fhVar, byte b) {
        this.CF = b;
        this.CG = dhVar;
        this.CH = fhVar;
    }
}
