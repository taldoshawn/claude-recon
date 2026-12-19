package d37;

import c70.mw;
import c70.s9;
import c70.t1;
import com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination;
import d54.ld;
import d72.nx;
import d98.b79;
import d98.d07;
import d98.dj0;
import d98.mm;
import d98.n6;
import d98.qk;
import d98.v0;
import d98.zw;
import e89.sj;
import f16.cl7;
import f16.cm0;
import f16.l9;
import f16.p6;
import f33.bn3;
import f33.d52;
import f33.d53;
import f33.db8;
import f34.n0;
import f36.qf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k56.lc;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ k0(int i, Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = i;
        this.CH = obj;
        this.CJ = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02da  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:185:0x0424  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        t1 t1Var;
        Object obj;
        f91.d6 d6VarD;
        boolean z8;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        int i = this.CG;
        Object obj3 = this.CH;
        byte b44 = 6;
        byte b56 = 4;
        byte b78 = 3;
        switch (b) {
            case 0:
                c68.m.H((c68.b1) obj3, new c70.bx(((h9.cf) obj2).N(), i, b44));
                return b2Var;
            case 1:
                ld ldVar = (ld) obj3;
                k56.ld ldVar2 = (k56.ld) obj2;
                if (i == 10 || !((Boolean) ldVar.C.invoke()).booleanValue()) {
                    d5.br brVar = ldVar.D;
                    int iX = d2.fn.X(i);
                    int i24 = 7;
                    switch (iX) {
                        case 0:
                            i24 = 2;
                            break;
                        case 1:
                            i24 = 3;
                            break;
                        case 2:
                            i24 = 4;
                            break;
                        case 3:
                            i24 = 5;
                            break;
                        case 4:
                            i24 = 6;
                            break;
                        case 5:
                            break;
                        case 6:
                            i24 = 8;
                            break;
                        case 7:
                            i24 = 9;
                            break;
                        case 8:
                            i24 = 10;
                            break;
                        default:
                            i24 = 11;
                            break;
                    }
                    int iZ = d54.kl.Z(ldVar2.B);
                    lc lcVar = ldVar2.C;
                    int iZ2 = d54.kl.Z(lcVar != null ? new p80.j(lcVar.JZ) : null);
                    lc lcVar2 = ldVar2.C;
                    int i39 = lcVar2 != null ? lcVar2.JX : 0;
                    int i100 = 0;
                    if (i39 != 0) {
                        int iX2 = d2.fn.X(i39);
                        i100 = 2;
                        if (iX2 != 0) {
                            i100 = 3;
                            if (iX2 != 1) {
                                i100 = 4;
                                if (iX2 != 2) {
                                    i100 = 5;
                                    if (iX2 != 3) {
                                        i100 = 7;
                                        if (iX2 == 4) {
                                            i100 = 6;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    brVar.invoke(new mw(i24, iZ, iZ2, i100));
                }
                return b2Var;
            case 2:
                ((p69.b) obj3).invoke();
                ((p69.g) ((d71.b2) obj2).C).invoke(Integer.valueOf(i));
                return b2Var;
            case 3:
                b01.c cVar = (b01.c) obj2;
                if (!((Boolean) ((d92.b6) obj3).invoke()).booleanValue()) {
                    return "Tool approval was cancelled because the voice session reconnected.";
                }
                Object obj4 = ((AtomicReference) cVar.CK).get();
                if (((d89.q) obj4).B == i) {
                    obj4 = null;
                }
                d89.q qVar = (d89.q) obj4;
                if (qVar != null) {
                    return qVar.C;
                }
                return null;
            case 4:
                e56.p.BF(((b79) obj3).B.QD, i, (p69.b) obj2, 2);
                return b2Var;
            case 5:
                d5.dl dlVar = (d5.dl) obj3;
                return ((Boolean) ((h9.c6) obj2).getValue()).booleanValue() ? new p76.n((dlVar.B.N() / i) - 2, ((dlVar.B.N() + dlVar.C.N()) / i) + 2, 1) : p76.n.CJ;
            case 6:
                ((p69.j) obj3).invoke((List) obj2, Integer.valueOf(i));
                return b2Var;
            case 7:
                zw zwVar = (zw) obj2;
                if (((dj0) obj3).C.N() < i || ((Boolean) zwVar.Z.invoke()).booleanValue()) {
                    z = false;
                } else {
                    e29.bd bdVar = (e29.bd) zwVar.B2.invoke();
                    z = true;
                    if (nx.BT(bdVar) && (bdVar.C != e29.bf.CG || bdVar.D != null)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                ((p69.j) obj3).invoke((ChatScreenArtifactSheetDestination.ViewArtifact) obj2, Integer.valueOf(i));
                return b2Var;
            case 9:
                c68.b1 b1Var = (c68.b1) obj3;
                p69.g gVar = (p69.g) obj2;
                int iX3 = d2.fn.X(i);
                if (iX3 == 0) {
                    t1Var = t1.APPROACHING_LIMIT;
                } else if (iX3 == 1) {
                    t1Var = t1.EXCEEDED_LIMIT;
                } else if (iX3 == 3) {
                    t1Var = t1.APPROACHING_LIMIT;
                } else if (iX3 == 4 || iX3 == 5 || iX3 == 6) {
                    t1Var = t1.EXCEEDED_LIMIT;
                } else {
                    t1Var = t1.WITHIN_LIMIT;
                }
                c68.m.H(b1Var, new c70.s(e19.cr.H(i).concat("_options"), (String) null, 30));
                c68.m.H(b1Var, new c70.n(t1Var, (byte) 12));
                gVar.invoke(t1Var);
                return b2Var;
            case 10:
                c68.m.H((c68.b1) obj3, new c70.s(e19.cr.H(i), (String) null, 30));
                ((e36.dt) obj2).JZ.invoke();
                return b2Var;
            case 11:
                ((p69.j) obj3).invoke(Integer.valueOf(i), (c84.g6) obj2);
                return b2Var;
            case 12:
                k58.bb bbVar = (k58.bb) obj3;
                f09.cc ccVar = (f09.cc) obj2;
                if (((Boolean) bbVar.J.invoke()).booleanValue()) {
                    ccVar.F(true);
                    bbVar.L.invoke(new l04.d7(i, 4));
                }
                return b2Var;
            case 13:
                List listM = ((e6.b8) obj3).Z().M();
                int size = listM.size();
                int i101 = 0;
                while (true) {
                    obj = null;
                    if (i101 < size) {
                        obj = listM.get(i101);
                        if (!p70.q.H(((e6.n) obj).getKey(), obj2)) {
                            i101++;
                        }
                    }
                }
                e6.n nVar = (e6.n) obj;
                if (nVar != null) {
                    return Integer.valueOf(nVar.getOffset() - i);
                }
                return null;
            case 14:
                e74.b1 b1Var2 = (e74.b1) obj3;
                return h9.j.BH(b1Var2 != null ? b1Var2.B((String) obj2, i) : null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p69.g gVar2 = (p69.g) obj2;
                if (((Integer) obj3) == null) {
                    gVar2.invoke(Integer.valueOf(i));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((p69.j) obj3).invoke((e65.bt) obj2, Integer.valueOf(i));
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((sj) obj3).JP((List) obj2, i));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d79.bs bsVar = (d79.bs) obj3;
                f91.b6 b6Var = (f91.b6) obj2;
                Map map = (Map) ((h9.b3) bsVar.CH).getValue();
                String str = b6Var.B;
                e99.d8 d8Var = (e99.d8) map.get(new p51.k(new f91.bt(str), Integer.valueOf(i)));
                if (d8Var == null) {
                    ArrayList arrayListC2 = bsVar.C2();
                    if (arrayListC2.contains(b6Var)) {
                        arrayListC2 = null;
                    }
                    d8Var = arrayListC2 != null ? (e99.d8) bsVar.CK(p52.b2.CZ(p52.b2.D0(p52.b2.BV(arrayListC2, 1), b6Var), p52.b2.DK(arrayListC2, 1))).get(new p51.k(new f91.bt(str), Integer.valueOf(i))) : null;
                    if (d8Var == null) {
                        return null;
                    }
                }
                p51.h hVar = d8Var.K0;
                e55.b bVar = d8Var.JX;
                f91.bq bqVarC = b6Var.C();
                f91.bl blVar = bqVarC instanceof f91.bl ? (f91.bl) bqVarC : null;
                if (blVar != null && (d6VarD = blVar.D()) != null) {
                    f91.d4 d4Var = f91.d4.CH;
                    if (d6VarD.equals(d4Var)) {
                        d6VarD = null;
                    }
                    if (d6VarD != null) {
                        List listBM = f04.fx.BM(d6VarD);
                        p24.b0 b0Var = (p24.b0) p52.b2.C3(listBM);
                        Iterator it = p78.t.BZ(b0Var != null ? (p24.b0) b0Var.CJ : null, new e94.l((byte) 18)).iterator();
                        int i102 = 0;
                        while (it.hasNext()) {
                            if (!(((p24.b0) it.next()).CL instanceof p24.x) && (i102 = i102 + 1) < 0) {
                                p52.v.B2();
                                throw null;
                            }
                        }
                        List<e52.q> listDJ = p52.b2.DJ(p52.b2.BT((List) hVar.getValue(), i102), listBM.size());
                        ArrayList arrayList = new ArrayList(p52.b3.B5(listDJ, 10));
                        for (e52.q qVarB38 : listDJ) {
                            if (f04.fx.BF(d6VarD)) {
                                qVarB38 = e52.q.B38(qVarB38, 0, false, 37);
                            }
                            if (!d6VarD.equals(d4Var) && !(d6VarD instanceof f91.d1)) {
                                if (d6VarD instanceof f91.d3) {
                                    if (!((f91.d3) d6VarD).CJ) {
                                        qVarB38 = e52.q.B38(qVarB38, 3, true, 27);
                                    }
                                } else if (!(d6VarD instanceof f91.d2)) {
                                    if (!(d6VarD instanceof f91.d5)) {
                                        o80.k.X();
                                        return null;
                                    }
                                    p24.b0 b0Var2 = (p24.b0) p52.b2.CF(((f91.d5) d6VarD).CG);
                                    if ((b0Var2 != null ? (p24.b0) b0Var2.CK : null) != null) {
                                        qVarB38 = e52.q.B38(qVarB38, 3, true, 27);
                                    }
                                } else if (!((f91.d2) d6VarD).CK) {
                                    qVarB38 = e52.q.B38(qVarB38, 3, true, 27);
                                }
                            }
                            arrayList.add(qVarB38);
                        }
                        return new e99.dw(bVar, arrayList);
                    }
                }
                return new e99.dw(bVar, (List) hVar.getValue());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p6 p6Var = (p6) obj3;
                String str2 = (String) obj2;
                if (p6Var.SD() instanceof d52) {
                    p6Var.BT1(d53.CH);
                }
                p6Var.BS6 = null;
                g3.w wVar = p6Var.WV;
                String string = wVar.G().CH.toString();
                int iX4 = d2.fn.X(i);
                j77.c3 c3Var = p6Var.B37;
                if (iX4 != 0) {
                    l9 l9Var = new l9(p6Var, str2, b56);
                    c3Var.getClass();
                    boolean z10 = c3Var.X;
                    c3Var.X = true;
                    try {
                        c3Var.C(3);
                        l9Var.invoke();
                        c3Var.B(3);
                        c3Var.X = z10;
                        Iterator it2 = c3Var.R().iterator();
                        while (it2.hasNext()) {
                            ((j77.cj) it2.next()).B4(0, 0);
                        }
                    } catch (Throwable th) {
                        c3Var.X = z10;
                        throw th;
                    }
                } else {
                    c3Var.BB(new l9(p6Var, str2, b78));
                }
                p6Var.P7();
                p6Var.BJ0.G(string, wVar.G().CH.toString());
                p6Var.BS5 = wVar.G().CH.toString();
                if (string.equals(p6Var.WD)) {
                    p6Var.WD = wVar.G().CH.toString();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p6) obj3).BZ9(i);
                ((p69.g) obj2).invoke(null);
                return b2Var;
            case 21:
                j4.b1 b1Var3 = (j4.b1) obj3;
                h9.c6 c6Var = (h9.c6) obj2;
                if (i == 2) {
                    cm0 cm0Var = (cm0) c6Var.getValue();
                    cl7 cl7Var = cl7.CH;
                    if (p70.q.H(cm0Var, cl7Var)) {
                        z8 = b1Var3.containsKey(cl7Var) ? false : true;
                    }
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((v0) obj3).invoke((ArrayList) obj2, Integer.valueOf(i));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((n0) p52.bk.B9(((f34.d0) obj3).C8, new k32.f2((String) obj2))).B(i));
            case 24:
                h35.c2 c2Var = (h35.c2) obj3;
                qf qfVar = (qf) obj2;
                if (c2Var == null || !c2Var.C) {
                    qfVar.B(i);
                } else {
                    c2Var.H.invoke(h34.jp.C);
                }
                return b2Var;
            case 25:
                ((h9.c6) obj2).setValue(((db8) ((List) ((h9.c6) obj3).getValue()).get(i)).PJ());
                return b2Var;
            case 26:
                p69.b bVar2 = (p69.b) obj2;
                Integer num = (Integer) ((m3.cf) obj3).B;
                int iIntValue = i;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(m90.jk.C5(i, iIntValue, ((Number) bVar2.invoke()).floatValue()));
            case 27:
                ((p69.j) obj3).invoke((bn3) obj2, Integer.valueOf(i));
                return b2Var;
            case 28:
                qk qkVar = (qk) obj3;
                f41.k5 k5Var = (f41.k5) obj2;
                p69.g gVar3 = qkVar.C.B;
                mm mmVar = qkVar.B;
                b76.bg bgVar = n6.B;
                if (mmVar.RR()) {
                    gVar3 = null;
                }
                if (gVar3 != null) {
                    int iOrdinal = ((g66.b7) k5Var.M.invoke()).ordinal();
                    String strH = e19.cr.H(i);
                    if (iOrdinal == 1) {
                        strH = strH.concat("_max");
                    }
                    c68.m.H(k5Var.G, new c70.s(strH, (String) null, 30));
                    gVar3.invoke(s9.CODE_SESSION_USAGE_LIMIT);
                }
                return b2Var;
            default:
                ((e98.x) ((f80.m) obj3).CG).N.invoke(Integer.valueOf(i), (d07) obj2);
                return b2Var;
        }
    }

    public /* synthetic */ k0(Object obj, int i, Object obj2, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = i;
        this.CJ = obj2;
    }

    public /* synthetic */ k0(Object obj, Object obj2, int i, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = i;
    }
}
