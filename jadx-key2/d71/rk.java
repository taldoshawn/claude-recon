package d71;

import com.anthropic.claude.artifact.navigation.ArtifactGallery;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import com.anthropic.claude.chat.navigation.ChatOpenedForTyping;
import com.anthropic.router.model.Destination;
import d54.ss;
import d72.s4;
import d98.b79;
import d98.b97;
import d98.bh9;
import d98.c96;
import d98.cd7;
import d98.ct5;
import d98.cz2;
import d98.d01;
import d98.d03;
import d98.d05;
import d98.d07;
import d98.d08;
import d98.d45;
import d98.d75;
import d98.dd7;
import d98.df6;
import d98.df7;
import d98.dn7;
import d98.dp2;
import d98.zq;
import d98.zv;
import d98.zw;
import e89.z3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rk implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ rk(p90.b8 b8Var, k61.h hVar, k61.cp cpVar, m4.dt dtVar) {
        this.CF = (byte) 2;
        this.CH = b8Var;
        this.CJ = hVar;
        this.CK = cpVar;
        this.CG = dtVar;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0277  */
    /* JADX WARN: Code duplicated, block: B:138:0x0356  */
    /* JADX WARN: Code duplicated, block: B:153:0x0381  */
    /* JADX WARN: Code duplicated, block: B:166:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:185:0x040b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:312:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Class, p58.f] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        h9.cj cjVar;
        l04.d6 d6VarD;
        Object next;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        k32.d5 d5Var;
        k56.h5 h5Var;
        int iC;
        boolean z15;
        int i;
        String str;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CK;
        Object obj2 = this.CJ;
        Object obj3 = this.CH;
        Object obj4 = this.CG;
        int i24 = 2;
        ?? r2 = 0;
        ?? r6 = 0;
        str = null;
        String str2 = null;
        switch (b) {
            case 0:
                m4.dt dtVar = (m4.dt) obj4;
                d69.g1 g1Var = (d69.g1) obj3;
                h9.cj cjVar2 = g1Var.MF;
                p70.b2 b2Var2 = (p70.b2) obj2;
                h9.dq dqVar = (h9.dq) obj;
                if (dtVar.C() || ((Boolean) cjVar2.getValue()).booleanValue()) {
                    b2Var2.CF = !((Boolean) cjVar2.getValue()).booleanValue();
                }
                if (g1Var.MJ.C() || (b2Var2.CF && !dtVar.C())) {
                    return d69.gh.CH;
                }
                boolean zBooleanValue = ((Boolean) cjVar2.getValue()).booleanValue();
                z9.w wVar = z9.w.CK;
                return ((zBooleanValue && dqVar.getValue() == wVar) || (dtVar.C() && dqVar.getValue() == wVar)) ? d69.gh.CF : d69.gh.CG;
            case 1:
                k51.fc fcVar = (k51.fc) obj4;
                d72.jg jgVar = (d72.jg) obj3;
                h74.c cVar = (h74.c) obj2;
                r6 = (((Boolean) ((h9.c6) obj).getValue()).booleanValue() || !(fcVar == null || (cjVar = fcVar.F) == null || !((Boolean) cjVar.getValue()).booleanValue()) || jgVar.LX.G().CH.length() > 0) ? 1 : 0;
                if (!(jgVar.PZ() instanceof d72.hv) && !((Boolean) jgVar.MF.getValue()).booleanValue() && jgVar.M0.N().isEmpty() && !cVar.K()) {
                    z = r6 == 0;
                }
                return Boolean.valueOf(z);
            case 2:
                p90.b9.BF((p90.b8) obj3, null, 0, new d72.kv((k61.cc) obj2, (k61.cp) obj, (m4.dt) obj4, r2 == true ? 1 : 0), 3);
                return b2Var;
            case 3:
                k65.bd bdVar = (k65.bd) obj4;
                k65.bd bdVar2 = (k65.bd) obj3;
                pm pmVar = (pm) obj2;
                h9.c6 c6Var = (h9.c6) obj;
                if (bdVar == null) {
                    return bdVar2;
                }
                if (((String) c6Var.getValue()) == null && pmVar == null) {
                    bdVar = null;
                }
                return bdVar != null ? bdVar : bdVar2;
            case 4:
                s4 s4Var = (s4) obj4;
                ((d72.mc) s4Var.C.getValue()).B((String) obj3, s4Var.B, (String) obj2, c70.c3.VIEWER);
                ((h9.c6) obj).setValue(Boolean.TRUE);
                return b2Var;
            case 5:
                k58.bb bbVar = (k58.bb) obj4;
                c68.b1 b1Var = (c68.b1) obj3;
                k47.df dfVar = (k47.df) obj2;
                d74.b bVar = (d74.b) obj;
                if (((Boolean) bbVar.J.invoke()).booleanValue()) {
                    c68.m.H(b1Var, new c70.d(21, (String) null, (byte) 2));
                    e58.bp bpVar = bbVar.L;
                    if (dfVar == null || !dfVar.J()) {
                        d6VarD = ((d55.c) bVar).D();
                    } else {
                        ((d55.c) bVar).getClass();
                        d6VarD = new l04.d6((Destination) ArtifactGallery.INSTANCE, (String) null, (l04.bf) null, false, (l04.d0) new ChatOpenedForTyping.AsNewChat(), false, 0, false, false, 1006);
                    }
                    bpVar.invoke(d6VarD);
                }
                return b2Var;
            case 6:
                p69.b bVar2 = (p69.b) obj4;
                p69.b bVar3 = (p69.b) obj3;
                d77.bc_ bc_Var = (d77.bc_) obj2;
                p69.b bVar4 = (p69.b) obj;
                if (bVar2 != null) {
                    bVar2.invoke();
                    bVar3.invoke();
                } else if (bc_Var.B6 && ((Boolean) bc_Var.B8.invoke()).booleanValue()) {
                    bVar3.invoke();
                } else {
                    bVar4.invoke();
                }
                return b2Var;
            case 7:
                p69.g gVar = (p69.g) obj4;
                d77.d dVar = (d77.d) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (gVar != null) {
                    gVar.invoke(d77.d0.CH);
                }
                d77.fs fsVar = dVar.B;
                p90.b9.BF(fsVar.CF, null, 0, new d67.v(fsVar, str3, str4, (byte) 24), 3);
                return b2Var;
            case 8:
                d77.fh fhVar = (d77.fh) obj3;
                d77.ft ftVar = (d77.ft) obj2;
                String str5 = (String) obj;
                d77.fh fhVar2 = (d77.fh) ((p69.b) obj4).invoke();
                if (fhVar2 == null || fhVar2 != fhVar || !((Boolean) fhVar2.D.invoke()).booleanValue()) {
                    return d77.d7.CH;
                }
                Iterator it = ((Iterable) fhVar2.C.invoke()).iterator();
                while (true) {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                        d77.ff ffVar = (d77.ff) next;
                        if (d77.g0.D(ffVar) == ftVar) {
                            if (str5 != null) {
                                String strB5 = d77.dv.B5(ffVar);
                                if (p70.q.H(strB5 != null ? g18.g.B(strB5) : null, str5)) {
                                }
                            }
                        }
                    }
                }
                d77.ff ffVar2 = (d77.ff) next;
                return ffVar2 != null ? new d77.d6(ffVar2) : d77.d8.CH;
            case 9:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                p92.p pVar = (p92.p) obj;
                d79.b9 b9Var = ((d79.b2) obj4).B;
                kg kgVar = pVar != null ? new kg(i24, pVar, r6, "", "ac168b1a402e", 1, (byte) 17) : null;
                d79.d9 d9VarD = b9Var.D();
                d79.d6 d6Var = d9VarD instanceof d79.d6 ? (d79.d6) d9VarD : null;
                if (d6Var == null || p70.q.H(d6Var.CF, str6)) {
                    d6Var = null;
                }
                p90.cx cxVar = b9Var.V;
                if (cxVar == null || cxVar.S() || d6Var != null) {
                    p90.cx cxVar2 = b9Var.V;
                    if (cxVar2 != null) {
                        cxVar2.J(null);
                    }
                    b9Var.X = kgVar;
                    c68.m.H(b9Var.M, new c70.cf((String) null, 5, 6, (String) null, i13.t.K(str6)));
                    b9Var.H(new d79.d5(str6));
                    b13.c4 c4Var = new b13.c4((byte) 7, false);
                    p90.cx cxVarBF = p90.b9.BF(b9Var.D, null, 0, new d40.l((Object) b9Var, (Object) str6, (Object) str7, (Object) c4Var, (byte) 24), 3);
                    b9Var.V = cxVarBF;
                    cxVarBF.BM(new d72.f6((Object) b9Var, (Object) c4Var, (Object) str6, (byte) 7));
                }
                return b2Var;
            case 10:
                d90.f fVar = (d90.f) obj2;
                ((k61.b8) obj4).D(k61.b7.CJ);
                ((p69.g) obj3).invoke(new d90.m(fVar.B));
                ((p69.j) obj).invoke(fVar, Float.valueOf(1.0f));
                return b2Var;
            case 11:
                ((d98.mm) obj4).B22((f89.s) obj3, (List) obj2, (List) obj);
                return b2Var;
            case 12:
                d98.mm mmVar = (d98.mm) obj4;
                c70.bs bsVar = (c70.bs) obj;
                if (mmVar.RJ.add(new p51.k(new k32.c2((String) obj3), (c70.bt) obj2))) {
                    mmVar.KL.L(bsVar, new c68.b9(mmVar.CK.D, null));
                }
                return b2Var;
            case 13:
                d98.mm mmVar2 = (d98.mm) obj4;
                String str8 = (String) obj3;
                f88.k2 k2VarB = (f88.k2) obj2;
                e19.bm bmVar = (e19.bm) obj;
                if (!mmVar2.BB6.K(str8)) {
                    e92.kx kxVar = mmVar2.BB6;
                    String strB = ((f60.k1) mmVar2.MC).B();
                    b04.f fVar2 = kxVar.N;
                    if (!((Boolean) kxVar.V.invoke(k2VarB)).booleanValue()) {
                        k2VarB = f88.k2.B(k2VarB, null, p52.b9.CF, null, null, null, 4089);
                    }
                    fVar2.B7(new e92.lm(strB, k2VarB, false, str8));
                    List listS = kxVar.S();
                    if (listS.isEmpty()) {
                        bmVar.invoke();
                    } else {
                        Iterator it2 = listS.iterator();
                        while (it2.hasNext()) {
                            if (p70.q.H(((e92.kv) it2.next()).B, strB)) {
                            }
                        }
                        bmVar.invoke();
                    }
                }
                return b2Var;
            case 14:
                Boolean bool = (Boolean) obj4;
                zw zwVar = (zw) obj3;
                String str9 = (String) obj2;
                f07.br brVar = (f07.br) obj;
                boolean z16 = bool != null;
                if (z16) {
                    k32.d5 d5Var2 = (k32.d5) zwVar.T.invoke();
                    String str10 = d5Var2 != null ? d5Var2.B : null;
                    z8 = str10 != null ? str10.equals(str9) : false;
                }
                if (z16 && (d5Var = (k32.d5) zwVar.V.invoke()) != null) {
                    str2 = d5Var.B;
                }
                g70.b bVar5 = (g70.b) ss.B9(str9, (Map) zwVar.J.invoke());
                if ((str2 != null ? str2.equals(str9) : false) && p70.q.H(bool, Boolean.FALSE)) {
                    z10 = ((Boolean) zwVar.BC.invoke()).booleanValue();
                }
                if (z8) {
                    z11 = ((Boolean) zwVar.B8.invoke()).booleanValue();
                }
                if (z8) {
                    z12 = ((Boolean) zwVar.BH.invoke()).booleanValue();
                }
                if (z8) {
                    z13 = ((Boolean) zwVar.BG.invoke()).booleanValue();
                }
                if (z16 && brVar != null && brVar.D != z3.CG) {
                    z14 = p70.q.H(brVar.G(), str9);
                }
                return new ct5(bVar5, z8, str2, z10, z11, z12, z13, z14);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d01 d01Var = (d01) obj4;
                h9.c6 c6Var2 = (h9.c6) obj2;
                h9.c6 c6Var3 = (h9.c6) obj;
                float fFloatValue = ((Number) ((p69.b) ((h9.c6) obj3).getValue()).invoke()).floatValue();
                if (fFloatValue <= 0.0f || ((l4.c) c6Var2.getValue()).B() != 2 || ((h5Var = (k56.h5) c6Var3.getValue()) != null && h5Var.D())) {
                    fFloatValue = 0.0f;
                } else if (d01Var.F && d01Var.G) {
                    k56.dx dxVar = d01Var.H;
                    boolean zH = false;
                    if (dxVar != null) {
                        int i39 = dxVar.B;
                        k56.h5 h5Var2 = (k56.h5) d01Var.B.invoke();
                        zH = p70.q.H(h5Var2 != null ? Boolean.valueOf(h5Var2.B(i39)) : null, Boolean.TRUE);
                    }
                    if (!zH) {
                        fFloatValue = 0.0f;
                    }
                }
                return Float.valueOf(fFloatValue);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                zw zwVar2 = (zw) obj4;
                List list = (List) obj3;
                dn7 dn7Var = (dn7) obj2;
                f07.br brVar2 = (f07.br) obj;
                e52.fc fcVar2 = zwVar2.M;
                return new e92.f1(d98.cx.BJ(list), fcVar2 != null ? new e92.f0(fcVar2.B.B, !fcVar2.C.isEmpty()) : null, zq.BC(zwVar2, dn7Var).B, brVar2 != null ? brVar2.G() : null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g3.w wVar2 = ((d98.mm) obj4).RZ().N3;
                String string = wVar2.G().CH.toString();
                n4.br brVar3 = new n4.br(wVar2.G().CJ);
                Object objInvoke = ((e00.ck) obj3).invoke();
                Boolean bool2 = (Boolean) ((h9.dq) obj).getValue();
                bool2.getClass();
                return p52.v.T(string, brVar3, objInvoke, bool2, ((p69.b) obj2).invoke());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d98.bt btVar = (d98.bt) obj4;
                h9.c6 c6Var4 = (h9.c6) obj3;
                e6.b8 b8Var = (e6.b8) obj2;
                h9.c6 c6Var5 = (h9.c6) obj;
                if (btVar != null) {
                    Integer numValueOf = Integer.valueOf(btVar.B);
                    if (((Boolean) c6Var4.getValue()).booleanValue()) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iC = numValueOf.intValue();
                    } else {
                        iC = zv.C(b8Var);
                    }
                } else {
                    iC = zv.C(b8Var);
                }
                return new d98.bt(iC, (Integer) c6Var5.getValue());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                b79 b79Var = (b79) obj4;
                d98.mm mmVar3 = (d98.mm) obj3;
                p69.b bVar6 = (p69.b) obj2;
                k61.cc ccVar = (k61.cc) obj;
                if (b79Var.N.H()) {
                    mmVar3.R0.BQ.H.setValue(Boolean.FALSE);
                    bVar6.invoke();
                } else if (ccVar.BD()) {
                    p90.b9.BF(b79Var.C, null, 0, new c72.c9((Object) b79Var, (Object) ccVar, (p58.f) r6, (byte) 12), 3);
                } else {
                    b79Var.Q.V.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e6.b8 b8Var2 = (e6.b8) obj4;
                d45 d45Var = (d45) obj2;
                d98.bn bnVar = (d98.bn) obj;
                e6.n nVarB3 = b97.B3(b8Var2, ((cz2) obj3).B);
                if (nVarB3 != null) {
                    return d45Var.C(b8Var2.Z(), nVarB3, bnVar);
                }
                return null;
            case 21:
                o6.d dVar2 = (o6.d) obj4;
                int iB = ((d77.c7) obj3).B() - e92.k6.B((e4.f2) obj2, (e4.cm) obj, dVar2);
                if (iB < 0) {
                    iB = 0;
                }
                return new o6.h(dVar2.D1(iB));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                c89.b bVar7 = (c89.b) obj4;
                p69.k kVar = (p69.k) obj3;
                d03 d03Var = (d03) obj2;
                String str11 = (String) obj;
                if (bVar7 != null) {
                    kVar.invoke(d03Var.B, bVar7, str11);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h9.c6 c6Var6 = (h9.c6) obj2;
                h9.c6 c6Var7 = (h9.c6) obj;
                ArrayList arrayList = dd7.B;
                List list2 = (List) ((h9.c6) obj3).getValue();
                p51.k kVarG = dd7.G(list2, (dp2) obj4);
                if (kVarG == null) {
                    return null;
                }
                int iIntValue = ((Number) kVarG.CF).intValue();
                d03 d03Var2 = (d03) kVarG.CG;
                if (!((Boolean) ((p69.b) c6Var6.getValue()).invoke()).booleanValue()) {
                    if (d03Var2.Q) {
                        return df7.CH;
                    }
                    return null;
                }
                int iIntValue2 = ((Number) c6Var7.getValue()).intValue() + iIntValue;
                String strBN = d75.BN((d07) list2.get(iIntValue));
                d07 d07VarM = d08.M(list2.subList(0, iIntValue));
                return new df6(iIntValue2, strBN, d07VarM != null ? d75.BN(d07VarM) : null);
            case 24:
                e6.b8 b8Var3 = (e6.b8) obj4;
                p70.b6 b6Var = (p70.b6) obj3;
                h9.c6 c6Var8 = (h9.c6) obj;
                if (((Boolean) ((p69.b) ((h9.c6) obj2).getValue()).invoke()).booleanValue() && !((Boolean) ((p69.b) c6Var8.getValue()).invoke()).booleanValue() && !b8Var3.M.G()) {
                    z15 = d75.BC(b8Var3) >= b6Var.CF;
                }
                return new p51.k(Boolean.valueOf(z15), Integer.valueOf(d75.BX(b8Var3.Z())));
            case 25:
                cd7 cd7Var = (cd7) obj4;
                List list3 = (List) obj3;
                c96 c96Var = (c96) obj;
                cd7Var.B = list3;
                HashMap map = cd7Var.F;
                map.putAll((Map) obj2);
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    map.remove(new k32.d5(((d05) it3.next()).B));
                }
                cd7Var.C = c96Var;
                if (c96Var != null) {
                    cd7Var.D.put(new k32.d5(c96Var.B), c96Var);
                }
                return b2Var;
            case 26:
                f88.hq hqVar = (f88.hq) obj4;
                d98.mm mmVar4 = (d98.mm) obj2;
                d08.c9 c9Var = (d08.c9) obj;
                if (p70.q.H(hqVar.D, ((ChatScreenModalBottomSheetDestination.CalendarsForCard) obj3).C)) {
                    mmVar4.B54.B(hqVar, c9Var, false);
                }
                return b2Var;
            case 27:
                d98.mm mmVar5 = (d98.mm) obj3;
                ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) obj2;
                h9.c6 c6Var9 = (h9.c6) obj;
                ((e00.bg) obj4).C.setValue(Boolean.TRUE);
                if ((chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.LocalToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.CalendarsForCard)) {
                    i = 3;
                } else {
                    i = 4;
                    if (!(chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage)) {
                        if ((chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ToolApproval) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ServerToolApproval)) {
                            i = 2;
                        } else {
                            i = 1;
                            if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) {
                                i = 2;
                            }
                        }
                    }
                }
                if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ToolApproval) {
                    str = ((ChatScreenModalBottomSheetDestination.ToolApproval) chatScreenModalBottomSheetDestination).F;
                } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ServerToolApproval) {
                    str = ((ChatScreenModalBottomSheetDestination.ServerToolApproval) chatScreenModalBottomSheetDestination).B;
                } else {
                    str = "";
                    if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) {
                        str = ((ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) chatScreenModalBottomSheetDestination).B;
                    }
                }
                d89.lg lgVar = (d89.lg) c6Var9.getValue();
                String str12 = lgVar != null ? ((d92.br) lgVar).BV().C : null;
                bh9 bh9Var = mmVar5.X3;
                c68.b1 b1Var2 = bh9Var.F;
                String str13 = bh9Var.M;
                if (str12 == null) {
                    str12 = null;
                }
                c68.m.H(b1Var2, new c70.cf(str13, str12 != null ? str12 : "", i, str, (byte) 5));
                bh9Var.F(d89.mk.USER_STOPPED, true);
                return b2Var;
            case 28:
                String[] strArr = (String[]) obj4;
                l39.b bVar8 = (l39.b) obj3;
                p69.j jVar = (p69.j) obj2;
                if (!p70.q.H(strArr[0], bVar8.D)) {
                    strArr[0] = bVar8.D;
                    jVar.invoke(obj, Boolean.FALSE);
                }
                return b2Var;
            default:
                ((p69.g) obj4).invoke(c70.g6.WEB_SEARCH);
                CollapsedToolsSheetDestination.Sources sources = (CollapsedToolsSheetDestination.Sources) ((CollapsedToolsSheetDestination) obj2);
                ((h14.h3) obj3).X(new CollapsedToolsSheetDestination.WholeStep(sources.B, (String) obj, sources.C));
                return b2Var;
        }
    }

    public /* synthetic */ rk(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }
}
