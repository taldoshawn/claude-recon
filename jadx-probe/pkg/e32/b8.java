package e32;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class b8 extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ k61.h CJ;
    public final /* synthetic */ k61.cm CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ m4.dt CM;
    public final /* synthetic */ boolean CN;
    public final /* synthetic */ bf CP;
    public final /* synthetic */ p70.b6 JX;
    public final /* synthetic */ List JZ;
    public final /* synthetic */ h9.c6 K0;
    public final /* synthetic */ p70.b7 K1;
    public final /* synthetic */ Set K2;
    public final /* synthetic */ p70.b7 K3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(k61.h hVar, k61.cm cmVar, boolean z, m4.dt dtVar, boolean z8, bf bfVar, p70.b6 b6Var, List list, h9.c6 c6Var, p70.b7 b7Var, Set set, p70.b7 b7Var2) {
        super(2, null);
        this.CJ = hVar;
        this.CK = cmVar;
        this.CL = z;
        this.CM = dtVar;
        this.CN = z8;
        this.CP = bfVar;
        this.JX = b6Var;
        this.JZ = list;
        this.K0 = c6Var;
        this.K1 = b7Var;
        this.K2 = set;
        this.K3 = b7Var2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[EDGE_INSN: B:32:0x0078->B:39:0x008f BREAK  A[LOOP:1: B:30:0x0072->B:63:?]] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        k61.cm cmVarK;
        k61.t tVarB;
        Object objC4;
        p59.b bVar;
        p51.j.F(obj);
        boolean z = this.CH;
        do {
            k61.h hVar = this.CJ;
            k61.cm cmVar = this.CK;
            boolean zB7 = hVar.B7(cmVar);
            p51.b2 b2Var = p51.b2.B;
            if (zB7 || !((this.CL || !hVar.F() || hVar.BP(cmVar.B)) && this.CM.C())) {
                return b2Var;
            }
            int i = bd.G;
            k61.cp cpVar = (k61.cp) this.K0.getValue();
            p70.b6 b6Var = this.JX;
            bf bfVar = this.CP;
            boolean z8 = this.CN;
            if (!z8) {
                if (cpVar != null && b6Var.CF < 300) {
                    cmVarK = hVar.B9(cpVar);
                    if (cmVarK == null || !hVar.B7(cmVarK)) {
                        cmVarK = null;
                        break;
                    }
                } else {
                    Iterator it = this.JZ.iterator();
                    do {
                        if (!it.hasNext()) {
                            cmVarK = null;
                            break;
                        }
                        cmVarK = hVar.K((k61.cp) it.next());
                        if (cmVarK == null || !hVar.B7(cmVarK)) {
                            cmVarK = null;
                        }
                    } while (cmVarK == null);
                }
            } else {
                cmVarK = hVar.K(bfVar.C.B);
                if (cmVarK != null) {
                    if (!hVar.B7(cmVarK)) {
                        cmVarK = null;
                        break;
                    }
                } else {
                    cmVarK = hVar.B9(bfVar.B);
                }
            }
            if (cmVarK != null) {
                hVar.L(cmVarK);
                if (z8 && hVar.BP(cmVarK.B) && (tVarB = bfVar.C.B()) != null) {
                    this.K2.add(tVarB.B);
                }
                this.K1.CF = cmVarK;
                return b2Var;
            }
            b7 b7Var = new b7(b6Var, this.K3, (byte) 0);
            this.CH = true;
            objC4 = h9.j.C4(b7Var, this);
            bVar = p59.b.CF;
        } while (objC4 != bVar);
        return bVar;
    }
}
