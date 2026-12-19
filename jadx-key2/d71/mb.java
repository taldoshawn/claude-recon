package d71;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mb extends p70.n implements p69.g {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(Object obj, byte b) {
        super(1, obj, null, "", "76e052d8c044", 0);
        this.CF = b;
        switch (b) {
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                super(1, obj, null, "", "dd7df2b8e60d", 0);
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                super(1, obj, null, "", "8e7e9317a036", 0);
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                super(1, obj, null, "", "7cc63068420e", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:161:0x0364  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cf  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        Object next;
        d72.d5 d5Var;
        int i;
        Object next2;
        c79.d4 d4Var;
        switch (this.CF) {
            case 0:
                d69.c9 c9Var = (d69.c9) obj;
                d68.hb hbVar = (d68.hb) this.receiver;
                d70.x xVar = hbVar.CG;
                if (((Boolean) xVar.CN.invoke()).booleanValue() || xVar.CC.G) {
                    z = false;
                } else {
                    z = true;
                    if (c9Var != d69.c9.CF && !hbVar.M2) {
                        z = false;
                    }
                }
                hbVar.M2 = z;
                if (hbVar.MH != 4 && z) {
                    c68.m.H(hbVar.CG.P, c9Var.ordinal() != 0 ? new c70.b((byte) 13) : new c70.b((byte) 14));
                }
                return p51.b2.B;
            case 1:
                ((d68.hb) this.receiver).Q8((d69.ck) obj);
                return p51.b2.B;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d68.hb hbVar2 = (d68.hb) this.receiver;
                if (!zBooleanValue) {
                    hbVar2.LR = null;
                }
                b09.t tVar = hbVar2.LP;
                if (tVar != null) {
                    d69.g6 g6Var = (d69.g6) tVar.CJ;
                    d69.g5 g5Var = !(g6Var instanceof d69.g5) ? null : (d69.g5) g6Var;
                    if (g5Var != null) {
                        g5Var.CJ = zBooleanValue;
                    }
                }
                return p51.b2.B;
            case 3:
                return ((d68.hb) this.receiver).QQ((d69.b0) obj);
            case 4:
                ((d68.hb) this.receiver).Q4((d69.bv) obj);
                return p51.b2.B;
            case 5:
                ((d68.hb) this.receiver).QG(((Boolean) obj).booleanValue());
                return p51.b2.B;
            case 6:
                ((d68.hb) this.receiver).QF((d69.gl) obj);
                return p51.b2.B;
            case 7:
                ((d68.hb) this.receiver).QD((d69.cg) obj);
                return p51.b2.B;
            case 8:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                d69.g1 g1Var = (d69.g1) this.receiver;
                Object value = g1Var.K3.getValue();
                if (value != null) {
                    g1Var.CM.invoke(value, "window.postMessage({ __frame_chrome: true, cmd: \"action\", id: \"" + (zBooleanValue2 ? "show_all_comments" : "hide_comments") + "\" }, location.origin)");
                }
                return p51.b2.B;
            case 9:
                ((d69.f0) this.receiver).BC((d69.n) obj);
                return p51.b2.B;
            case 10:
                g3.BN((qg) this.receiver, (h23.cc) obj);
                return p51.b2.B;
            case 11:
                g3.BN((qg) this.receiver, (h23.cc) obj);
                return p51.b2.B;
            case 12:
                return Boolean.valueOf(((d72.cn) this.receiver).R((d72.d5) obj));
            case 13:
                d72.m1 m1Var = (d72.m1) obj;
                d72.dn dnVar = (d72.dn) this.receiver;
                if (!m1Var.equals((d72.m1) dnVar.G.getValue())) {
                    dnVar.G.setValue(m1Var);
                    p90.cx cxVar = dnVar.M;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    e7.b9 b9Var = dnVar.C;
                    j3.n nVar = e7.b9.B1;
                    b9Var.B(0, 0);
                    d72.dn.G(dnVar, null, null, null, 30);
                }
                return p51.b2.B;
            case 14:
                d72.d5 d5Var2 = (d72.d5) obj;
                d72.dn dnVar2 = (d72.dn) this.receiver;
                d72.ds dsVar = dnVar2.V;
                if (p52.b2.CF(dsVar.N()) == dnVar2) {
                    dsVar.B0(p52.b2.D0(dsVar.N(), new d72.dn(dsVar, d5Var2)));
                    dsVar.C();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(((e81.f7) this.receiver).C2(((k32.bp) obj).B));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                d72.np npVar = (d72.np) this.receiver;
                npVar.getClass();
                npVar.C(new c70.w((byte) 2, zBooleanValue3));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                d72.pq pqVar = (d72.pq) obj;
                d72.np npVar2 = (d72.np) this.receiver;
                npVar2.getClass();
                int iCL = pqVar.CL();
                int i24 = 2;
                if (!(pqVar instanceof d72.ph)) {
                    i24 = 3;
                    if (!(pqVar instanceof d72.pk)) {
                        if (pqVar instanceof d72.pj) {
                            i24 = 5;
                        } else {
                            i24 = 4;
                            if (pqVar instanceof d72.pl) {
                                if (d2.fn.X(((d72.pl) pqVar).JZ) == 2) {
                                    i24 = 5;
                                }
                            } else if (!(pqVar instanceof d72.pn) && !(pqVar instanceof d72.pp)) {
                                i24 = 7;
                                if (pqVar instanceof d72.pg) {
                                    i24 = 6;
                                }
                            }
                        }
                    }
                }
                npVar2.C(new c70.bx(iCL, i24, (byte) 0));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String strD = ((k32.c2) obj).D();
                d72.np npVar3 = (d72.np) this.receiver;
                npVar3.getClass();
                npVar3.B(strD, 26, c70.c3.GALLERY);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(((Set) ((d72.bm) this.receiver).D.getValue()).contains(k32.c2.B(((k32.c2) obj).D())));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e81.l lVar = (e81.l) obj;
                d72.np npVar4 = (d72.np) this.receiver;
                npVar4.getClass();
                npVar4.B(lVar.RP(), lVar.B38() ? 2 : 3, c70.c3.GALLERY);
                return p51.b2.B;
            case 21:
                String strD2 = ((k32.c2) obj).D();
                d72.np npVar5 = (d72.np) this.receiver;
                npVar5.getClass();
                npVar5.B(strD2, 6, c70.c3.GALLERY);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return ((d72.ds) this.receiver).K(((k32.w) obj).B);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str = ((k32.w) obj).B;
                List listM = ((d72.ds) this.receiver).M();
                if (listM == null || !listM.isEmpty()) {
                    Iterator it = listM.iterator();
                    while (it.hasNext()) {
                        String str2 = ((d72.d5) it.next()).K0;
                        boolean zEquals = str2 != null ? str2.equals(str) : false;
                        z8 = true;
                        if (zEquals) {
                        }
                    }
                    z8 = false;
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 24:
                c79.w wVar = (c79.w) obj;
                d72.ds dsVar2 = (d72.ds) this.receiver;
                Iterator it2 = dsVar2.M().iterator();
                do {
                    next = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                    }
                    d5Var = (d72.d5) next;
                    if (d5Var != null) {
                        dsVar2.Z(p52.b2.CW(dsVar2.M(), d5Var));
                        d72.d5 d5VarBD = j69.l.BD(wVar, false);
                        i = d5VarBD.K3;
                        if (i == 0) {
                            i = d5Var.K3;
                        }
                        dsVar2.P(d72.d5.B38(d5VarBD, null, i, null, 2015));
                    }
                    return p51.b2.B;
                } while (!p70.q.H(((d72.d5) next).JX, wVar.B));
                d5Var = (d72.d5) next;
                if (d5Var != null) {
                    dsVar2.Z(p52.b2.CW(dsVar2.M(), d5Var));
                    d72.d5 d5VarBD2 = j69.l.BD(wVar, false);
                    i = d5VarBD2.K3;
                    if (i == 0) {
                        i = d5Var.K3;
                    }
                    dsVar2.P(d72.d5.B38(d5VarBD2, null, i, null, 2015));
                }
                return p51.b2.B;
            case 25:
                d72.qz qzVar = (d72.qz) obj;
                h74.c cVar = ((d72.jg) this.receiver).L7;
                if (qzVar.G) {
                    c70.r9 r9Var = c70.r9.MOVE_TO_FOLDER;
                    d72.q8 q8Var = qzVar.B;
                    d72.q7 q7Var = !(q8Var instanceof d72.q7) ? null : (d72.q7) q8Var;
                    cVar.B(r9Var, q7Var != null ? q7Var.B.size() + q7Var.C.size() : 1);
                    cVar.F();
                }
                return p51.b2.B;
            case 26:
                d72.ds dsVar3 = (d72.ds) this.receiver;
                dsVar3.getClass();
                return dsVar3.X(new d72.dq(dsVar3, (p58.f) obj, (byte) 1));
            case 27:
                ((d72.ds) this.receiver).W(((k32.w) obj).B);
                return p51.b2.B;
            case 28:
                String str3 = ((k32.c2) obj).B;
                d72.jg jgVar = (d72.jg) this.receiver;
                Iterator it3 = ((List) jgVar.LJ.getValue()).iterator();
                do {
                    next2 = null;
                    if (it3.hasNext()) {
                        next2 = it3.next();
                    }
                    d4Var = (c79.d4) next2;
                    if (d4Var != null) {
                        return d72.r9.B(d4Var, jgVar.KL);
                    }
                    return null;
                } while (!p70.q.H(((c79.d4) next2).B, str3));
                d4Var = (c79.d4) next2;
                if (d4Var != null) {
                    return d72.r9.B(d4Var, jgVar.KL);
                }
                return null;
            default:
                d72.jg jgVar2 = (d72.jg) this.receiver;
                jgVar2.getClass();
                Object objR1 = jgVar2.R1(new d64.fd(jgVar2, (p58.f) obj, (byte) 8));
                return objR1 != p59.b.CF ? p51.b2.B : objR1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
