package com.anthropic.claude.chat.bottomsheet;

import d71.ql;
import d98.jh;
import d98.mm;
import f36.z0;
import f41.j3;
import java.util.List;
import k32.fm;

/* JADX INFO: loaded from: classes4.dex */
public final class ct implements p69.m {
    public final /* synthetic */ mm CF;

    public ct(mm mmVar) {
        this.CF = mmVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:4:0x0031  */
    @Override // p69.m
    public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String str;
        boolean z;
        e89.r rVar;
        i9.d dVarBK;
        String str2 = ((fm) obj).B;
        String str3 = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        int iIntValue = ((Number) obj5).intValue();
        h9.bf bfVar = (h9.bf) ((h9.m) obj4);
        bfVar.CD(89886615);
        mm mmVar = this.CF;
        mmVar.getClass();
        h9.bs bsVar = h9.bs.CL;
        h9.bs bsVar2 = h9.l.B;
        bfVar.CD(-1031786456);
        e89.t tVar = mmVar.XB.C;
        if (tVar == null) {
            bfVar.Z(false);
            rVar = null;
        } else {
            int i = (iIntValue & 14) ^ 6;
            boolean z8 = true;
            if ((i <= 4 || !bfVar.L(str2)) && (iIntValue & 6) != 4) {
                z8 = false;
            }
            Object objBV = bfVar.BV();
            if (z8 || objBV == bsVar2) {
                jh jhVar = new jh(mmVar, str2, (byte) 0);
                f75.q qVar = h9.dl.B;
                objBV = new h9.b3(bsVar, jhVar);
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            p51.k kVar = (p51.k) dqVar.getValue();
            if (kVar == null) {
                bfVar.CD(1131168440);
            } else {
                bfVar.CD(1131168441);
                String str4 = ((f88.q) kVar.CF).B;
                boolean zL = bfVar.L(mmVar);
                boolean z10 = true;
                if ((i <= 4 || !bfVar.L(str2)) && (iIntValue & 6) != 4) {
                    z10 = false;
                }
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(str4) | z10 | zL, new ql(mmVar, str2, str4, (byte) 25)), bfVar);
            }
            bfVar.Z(false);
            p51.k kVar2 = (p51.k) dqVar.getValue();
            if (kVar2 != null) {
                str = ((f88.q) kVar2.CF).B;
            } else {
                f88.q qVar2 = (f88.q) mmVar.XG.get(new fm(str2));
                str = qVar2 != null ? qVar2.B : null;
                if (str == null) {
                    if (str3 == null) {
                        str3 = null;
                    }
                    str = str3;
                    if (str3 == null) {
                        bfVar.Z(false);
                        rVar = null;
                    }
                }
            }
            boolean zL2 = bfVar.L(str);
            Object objBV2 = bfVar.BV();
            if (zL2 || objBV2 == bsVar2) {
                jh jhVar2 = new jh(mmVar, str, (byte) 1);
                f75.q qVar3 = h9.dl.B;
                objBV2 = new h9.b3(bsVar, jhVar2);
                bfVar.CQ(objBV2);
            }
            h9.dq dqVar2 = (h9.dq) objBV2;
            p51.k kVar3 = (p51.k) dqVar.getValue();
            if (kVar3 != null) {
                z = ((Boolean) kVar3.CG).booleanValue();
            }
            List list = (List) dqVar2.getValue();
            int i24 = iIntValue & 896;
            f41.t tVar2 = (f41.t) tVar;
            bfVar.CD(-30965551);
            i9.d dVar = f41.cn.D;
            if (dVar == null) {
                dVar = new i9.d(348472814, new d48.bh((byte) 18), false);
                f41.cn.D = dVar;
            }
            j3 j3Var = tVar2.CF;
            String str5 = j3Var.CG.B;
            f33.n nVarB = str5 != null ? j3Var.CH.B(str5, str) : null;
            if (nVarB == null) {
                bfVar.CD(923762235);
                bfVar.Z(false);
                dVarBK = null;
            } else {
                bfVar.CD(923762236);
                j3 j3Var2 = tVar2.CF;
                dVarBK = f04.f0.BK(nVarB, j3Var2.CG.B, z, zBooleanValue, f16.cm.BZ(tVar2.CG.D()), (p69.b) g51.r.C(bfVar, bfVar.N(j3Var2) | bfVar.L(str) | bfVar.L(nVarB), new z0(j3Var2, str, nVarB, (byte) 22)), bfVar, (i24 << 3) & 8064);
                bfVar.Z(false);
            }
            b59.bl blVar = new b59.bl(dVar, dVarBK);
            bfVar.Z(false);
            rVar = new e89.r(z, list, blVar);
            bfVar.Z(false);
        }
        bfVar.Z(false);
        return rVar;
    }
}
