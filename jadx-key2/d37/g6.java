package d37;

import f16.bx5;
import f16.p6;
import f33.b20;
import f33.b47;
import f33.bw9;
import f33.c67;
import f33.c69;
import f33.c70;
import f33.nq;
import j18.d59;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g6 implements b00.v {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;

    public /* synthetic */ g6(b00.w wVar, Object obj, byte b) {
        this.B = b;
        this.C = obj;
    }

    @Override // b00.v
    public final void B() {
        byte b = this.B;
        Object obj = this.C;
        switch (b) {
            case 0:
                p90.c7 c7Var = (p90.c7) ((p70.b7) obj).CF;
                if (c7Var != null) {
                    c7Var.J(null);
                }
                break;
            case 1:
                p90.c7 c7Var2 = (p90.c7) obj;
                if (c7Var2 != null) {
                    c7Var2.J(null);
                }
                break;
            case 2:
                int i = f09.s.LJ;
                ((f09.s) obj).P0(null, 6);
                break;
            case 3:
                l88.cr crVar = ((f16.h1) obj).LM;
                crVar.CM = ((c70) crVar.CM) instanceof c69 ? new c67(3) : crVar.BH(3);
                break;
            case 4:
                p6 p6Var = (p6) obj;
                p6Var.V8 = p6Var.N4.B();
                String strZD = p6Var.ZD();
                if (strZD != null) {
                    c68.b1 b1Var = p6Var.L0;
                    d59 d59VarZM = p6Var.ZM();
                    c68.m.H(b1Var, new c70.fl(strZD, d59VarZM != null ? d59VarZM.G : null, p6Var.BD5(), p6Var.S6(), Boolean.valueOf(p6Var.XG() != null), 32));
                }
                b20 b20Var = p6Var.S7;
                h9.cj cjVar = b20Var.Q;
                Boolean bool = Boolean.FALSE;
                cjVar.setValue(bool);
                b20Var.K(null);
                p6Var.BH9.D();
                p6Var.QW.T.setValue(bool);
                p6Var.BT3.setValue(bool);
                p6Var.BT5(false);
                p6Var.PN.Z();
                nq nqVar = p6Var.B54;
                nqVar.BH = false;
                p90.cx cxVar = nqVar.BJ;
                if (cxVar != null) {
                    cxVar.J(null);
                }
                nqVar.BJ = null;
                p90.cx cxVar2 = nqVar.BK;
                if (cxVar2 != null) {
                    cxVar2.J(null);
                }
                b47 b47Var = p6Var.S4;
                p90.cx cxVar3 = b47Var.P;
                if (cxVar3 != null) {
                    cxVar3.J(null);
                }
                b47Var.P = null;
                p90.cx cxVar4 = p6Var.BV5;
                if (cxVar4 != null) {
                    cxVar4.J(null);
                }
                bw9 bw9Var = p6Var.BP9;
                p90.cx cxVar5 = bw9Var.G;
                if (cxVar5 != null) {
                    cxVar5.J(null);
                }
                bw9Var.G = null;
                p90.cx cxVar6 = p6Var.BT2;
                if (cxVar6 != null) {
                    cxVar6.J(null);
                }
                p6Var.BT2 = null;
                break;
            case 5:
                ((bx5) obj).K6 = false;
                break;
            case 6:
                i50.t tVarN = ((i50.b0) obj).N();
                HashSet hashSet = tVarN.B7;
                h9.cj cjVar2 = tVarN.W;
                h9.cj cjVar3 = tVarN.V;
                int i24 = tVarN.B6 - 1;
                tVarN.B6 = i24;
                if (i24 <= 0) {
                    tVarN.B4++;
                    cjVar3.setValue(p52.bs.B8((Set) cjVar3.getValue(), hashSet));
                    hashSet.clear();
                    Map map = (Map) cjVar2.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (((i50.dr) entry.getValue()).B == i50.ds.CF) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    cjVar2.setValue(linkedHashMap);
                    tVarN.BB.setValue(null);
                    tVarN.X.setValue(p52.b9.CF);
                    i50.f fVar = (i50.f) tVarN.S.getValue();
                    tVarN.C(fVar != null ? fVar.B : null);
                }
                break;
            default:
                ((j82.fh) obj).BD(false);
                break;
        }
    }
}
