package f94;

import f04.ds;
import f60.d4;
import f60.d6;
import f60.fc;
import f60.fq;
import f60.fs;
import f60.fv;
import f60.gw;
import f88.cv;
import f88.cw;
import f88.kt;
import f88.tp;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ bc_ CG;

    public /* synthetic */ s(bc_ bc_Var, byte b) {
        this.CF = b;
        this.CG = bc_Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        kt ktVarDW;
        tp tpVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        bc_ bc_Var = this.CG;
        switch (b) {
            case 0:
                g04.bf bfVar = (g04.bf) obj;
                bfVar.B();
                cl clVar = (cl) bfVar.C;
                fv fvVarB7 = q33.k.B7(clVar);
                g04.f fVar = clVar.B;
                byte b44 = -1;
                if (fvVarB7 != null) {
                    b44 = -2;
                    if (fvVarB7 instanceof fs) {
                        b44 = 0;
                    }
                }
                if (b44 == -1 || b44 == 0) {
                    bfVar.C(g04.bd.JX);
                    throw null;
                }
                fv fvVarCP = fVar.CP();
                fq fqVar = fvVarCP instanceof fq ? (fq) fvVarCP : null;
                clVar.P(new fs(fqVar != null ? fqVar.JX : null, 1));
                fc fcVarDD = fVar.DD();
                if (fcVarDD == null || (fcVarDD.D != null && fcVarDD.F != null)) {
                    fVar.B7.setValue(new fc(((p80.x) bc_Var.K2.CJ).B(), ((Boolean) bc_Var.K4.invoke()).booleanValue(), null, null));
                }
                return b2Var;
            default:
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                cl clVar2 = (cl) bfVar2.C;
                f87.k kVarB6 = q33.k.B6(clVar2);
                g04.f fVar2 = clVar2.B;
                if (kVarB6 instanceof f87.h) {
                    bfVar2.C(g04.bd.CM);
                    throw null;
                }
                if (kVarB6.equals(f87.b.CH) && fVar2.G() == null) {
                    bfVar2.C(g04.bd.CL);
                    throw null;
                }
                bfVar2.B();
                g04.b3 b3Var = bfVar2.F;
                boolean zC3 = ds.C3(clVar2);
                if (zC3 && (ktVarDW = fVar2.DW()) != null && ktVarDW.CF != null && !ktVarDW.CP && !(fVar2.G() instanceof gw)) {
                    kt ktVarDW2 = fVar2.DW();
                    Map.Entry entryL = g04.b8.L(clVar2, ktVarDW2 != null ? ktVarDW2.CG.B : null);
                    Long l = null;
                    if (entryL != null && (tpVar = (tp) entryL.getValue()) != null) {
                        l = tpVar.G;
                    }
                    if (l != null) {
                        z = ((Boolean) bc_Var.KC.invoke()).booleanValue();
                    }
                }
                String strCB = f07.bv.CB(clVar2);
                r rVarG = clVar2.G();
                p pVar = rVarG instanceof p ? (p) rVarG : null;
                String str = null;
                if (pVar == null) {
                    l lVarD = clVar2.D();
                    if (lVarD != null) {
                        str = lVarD.C;
                    }
                } else {
                    m mVar = pVar instanceof m ? (m) pVar : null;
                    if (mVar != null) {
                        z8 = mVar.CJ;
                    }
                    k32.c5 c5Var = new k32.c5(pVar.FQ().D);
                    if (z8) {
                        c5Var = null;
                    }
                    if (c5Var != null) {
                        str = c5Var.B;
                    }
                }
                g04.b8.F(clVar2, b3Var, null, false, null, 0L, false, null, 126);
                bfVar2.D(new bs(true));
                bc_Var.KV.getClass();
                f95.p.D(bfVar2, 4);
                if (strCB != null) {
                    bc_Var.CX(bfVar2, new f96.j(new d4(strCB, (com.anthropic.claude.api.errors.b) null, (cw) cv.CH, (d6) null, false, false, false, false, 502)));
                }
                bfVar2.D(new cf(str, b3Var.B, zC3));
                long j = b3Var.B;
                if (z) {
                    bfVar2.D(new cj(j));
                } else {
                    bc_.DD(bfVar2, j);
                }
                return b2Var;
        }
    }
}
