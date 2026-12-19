package com.anthropic.claude.code.remote.bottomsheet;

import d98.fq;
import f16.c56;
import f16.d12;
import f33.ts;
import f33.v6;
import h14.h3;
import h9.c6;
import j18.bp2;
import j18.w5;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends g51.g implements p69.j {
    public boolean CJ;
    public final /* synthetic */ v6 CK;
    public final /* synthetic */ PickerSheetDestination CL;
    public final /* synthetic */ h3 CM;
    public final /* synthetic */ g3.w CN;
    public final /* synthetic */ e6.b8 CP;
    public final /* synthetic */ c6 JX;
    public final /* synthetic */ f34.p JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v6 v6Var, PickerSheetDestination pickerSheetDestination, h3 h3Var, g3.w wVar, e6.b8 b8Var, c6 c6Var, f34.p pVar) {
        super(2, null);
        this.CK = v6Var;
        this.CL = pickerSheetDestination;
        this.CM = h3Var;
        this.CN = wVar;
        this.CP = b8Var;
        this.JX = c6Var;
        this.JZ = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String string;
        j4.f fVarB9;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        boolean z = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        ts tsVar = this.CK.B0;
        String str = ((PickerSheetDestination.BranchSelection) this.CL).B;
        bp2 bp2VarF = tsVar.F(str);
        if (bp2VarF == null) {
            this.CM.V();
            return b2Var;
        }
        Long l = bp2VarF.D;
        if (l != null) {
            long jLongValue = l.longValue();
            j4.x xVar = tsVar.B.F;
            ListIterator listIterator = xVar.listIterator();
            int i = 0;
            while (true) {
                j4.b6 b6Var = (j4.b6) listIterator;
                if (!b6Var.hasNext()) {
                    i = -1;
                    break;
                }
                if (c56.C4(((d12) b6Var.next()).B).equals(str)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                d12 d12Var = (d12) xVar.get(i);
                w5 w5Var = d12Var.B;
                if (w5Var.H == null) {
                    w5 w5VarB38 = w5.B38(w5Var);
                    w5VarB38.G = d12Var.B.G;
                    w5VarB38.H = Long.valueOf(jLongValue);
                    w5VarB38.J = d12Var.B.J;
                    if (c56.C4(w5VarB38).equals(str)) {
                        j4.l lVarK = j4.s.K();
                        j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
                        if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
                            p99.d.Q("Cannot create a mutable snapshot of a read-only snapshot");
                            return null;
                        }
                        try {
                            j4.l lVarN = fVarB9.N();
                            try {
                                xVar.remove(i);
                                xVar.add(i, d12.B38(d12Var, w5VarB38, null, false, 6));
                                j4.l.W(lVarN);
                                fq.Z(fVarB9);
                            } catch (Throwable th) {
                                j4.l.W(lVarN);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                fVarB9.D();
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        tsVar.F.P(bp2VarF);
        if (((Boolean) this.JX.getValue()).booleanValue()) {
            string = this.CN.G().CH.toString();
            if (p79.x.D1(string)) {
                string = null;
            }
        } else {
            string = null;
        }
        p90.b9.BF(b8Var, null, 4, new f19.h(this.JZ, string, (byte) 2), 1);
        this.CH = null;
        this.CJ = true;
        j3.n nVar = e6.b8.B5;
        Object objB1 = this.CP.B1(0, 0, this);
        p59.b bVar = p59.b.CF;
        return objB1 == bVar ? bVar : b2Var;
    }
}
