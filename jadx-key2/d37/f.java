package d37;

import android.content.Context;
import com.anthropic.claude.api.errors.ClaudeApiErrorException;
import d54.b32;
import d54.bs4;
import d54.nh;
import d54.nq;
import d72.m5;
import d72.m6;
import d72.mc;
import d98.b50;
import d98.bb2;
import d98.bl5;
import d98.bn6;
import e32.rs;
import j81.lg;
import j83.qb;
import j83.qd;
import j83.xl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ f(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    public Object B(boolean z, c62.bf bfVar) {
        Object objC = bfVar.CG;
        p51.j.F(objC);
        if (!bfVar.CH) {
            d38.dw dwVar = (d38.dw) this.CG;
            bfVar.CH = true;
            dwVar.getClass();
            objC = dwVar.C(new c62.bf(dwVar, bfVar, (byte) 8));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        p51.b2 b2Var = p51.b2.B;
        if (gVar != null && !(gVar instanceof d27.f) && (((d27.d) gVar) instanceof d27.b)) {
            g59.b1.M(g59.b1.B, new ClaudeApiErrorException(((d27.b) gVar).CG, "Failed to refresh global bootstrap", 4), "Failed to refresh global bootstrap", null, null, null, 60);
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:31:0x00a1->B:41:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r3 != r6) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D(boolean r9, d38.q r10) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.f.D(boolean, d38.q):java.lang.Object");
    }

    public Object F(bh bhVar) {
        p51.j.F(bhVar.CG);
        if (!bhVar.CH) {
            e81.f7 f7Var = ((bj) this.CG).C;
            bhVar.CH = true;
            Object objCZ = f7Var.CZ(bhVar);
            p59.b bVar = p59.b.CF;
            if (objCZ == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) throws Throwable {
        d98.t tVarF;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CG;
        byte b44 = 1;
        byte b56 = 0;
        switch (b) {
            case 0:
                String strG = ((k32.fq) obj).G();
                g39.k kVar = g44.b.B;
                g44.b.B((Context) obj2, strG);
                return b2Var;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Object objInvoke = ((p69.j) obj2).invoke(bool, fVar);
                return objInvoke == bVar ? objInvoke : b2Var;
            case 2:
                ((k32.fq) obj).getClass();
                return F(new bh(this, fVar, (byte) 0));
            case 3:
                kh khVar = (kh) obj2;
                int iOrdinal = ((i20.bh) obj).ordinal();
                khVar.C.setValue(iOrdinal != 0 ? (iOrdinal == 1 || iOrdinal == 2) ? k84.hk.CG : k84.hk.CH : k84.hk.CF);
                return b2Var;
            case 4:
                ((kz) obj2).B((kx) obj);
                return b2Var;
            case 5:
                return D(((Boolean) obj).booleanValue(), new d38.q(this, fVar, b44));
            case 6:
                String str = ((k32.f5) obj).B;
                com.anthropic.claude.code.remote.stores.b bVar2 = (com.anthropic.claude.code.remote.stores.b) ((g16.b2) obj2).L(com.anthropic.claude.code.remote.stores.b.class, null);
                if (bVar2 != null) {
                    bVar2.N(str);
                }
                return b2Var;
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d43.f fVar2 = (d43.f) obj2;
                fVar2.J.setValue(Boolean.valueOf(!zBooleanValue));
                if (!zBooleanValue) {
                    fVar2.K = fVar2.B.J();
                }
                return b2Var;
            case 8:
                ((Boolean) obj).getClass();
                d44.cs csVar = (d44.cs) obj2;
                d44.fp fpVar = csVar.B0;
                d44.bw bwVar = csVar.C;
                d44.bb bbVarB = bwVar.B();
                if (bbVarB != null) {
                    g74.b0 b0Var = fpVar.D;
                    g74.b1 b1VarK = b0Var.C.K();
                    int i = b0Var.B;
                    d44.bb bbVar = null;
                    if (b1VarK != null && b1VarK.B == i && csVar.B7) {
                        bbVar = bbVarB;
                    }
                    if (bbVar != null) {
                        g74.b1 b1VarB39 = bbVar.B39();
                        int i24 = fpVar.B;
                        if ((b1VarB39 == null || b1VarB39.B != i24) && fpVar.D.D(bbVar.K5)) {
                            if (!fpVar.B(bbVar)) {
                                b99.b bVar3 = csVar.B6;
                                d44.bb bbVarB2 = bwVar.B();
                                if (bbVarB2 != null) {
                                    bbVarB2.KF = bVar3;
                                }
                            }
                            csVar.C();
                        }
                    }
                }
                return b2Var;
            case 9:
                ((Boolean) obj).getClass();
                ((d45.bh) obj2).PJ(true);
                return b2Var;
            case 10:
                return B(((Boolean) obj).booleanValue(), new c62.bf(this, fVar, (byte) 17));
            case 11:
                i63.dr drVar = (i63.dr) ((i63.dw) obj2);
                Object objJ = drVar.J(new nq(drVar, fVar, (byte) 8));
                return objJ == bVar ? objJ : b2Var;
            case 12:
                d48.cz.B9((d48.d8) obj2, new d48.d9(fVar, b56));
                return b2Var;
            case 13:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                d44.hc hcVar = (d44.hc) obj2;
                hcVar.getClass();
                hcVar.F.G(new d44.h8(hcVar, zBooleanValue2, null));
                return b2Var;
            case 14:
                p51.k kVar2 = (p51.k) obj;
                d23.bd bdVar = (d23.bd) kVar2.CF;
                Map map = (Map) kVar2.CG;
                d54.l lVar = (d54.l) obj2;
                HashSet hashSet = lVar.T;
                g69.b bVar4 = lVar.P;
                hashSet.retainAll(map.keySet());
                HashSet hashSet2 = lVar.T;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    d54.g gVar = (d54.g) entry.getValue();
                    if (gVar != null && !gVar.F) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                p52.b7.BB(hashSet2, linkedHashMap.keySet());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry2 : map.entrySet()) {
                    d23.bh bhVar = (d23.bh) entry2.getKey();
                    d54.g gVar2 = (d54.g) entry2.getValue();
                    p51.k kVar3 = gVar2 != null ? new p51.k(bhVar.C, gVar2) : null;
                    if (kVar3 != null) {
                        arrayList.add(kVar3);
                    }
                }
                Map mapBQ = p52.bk.BQ(arrayList);
                d54.f fVar3 = null;
                if (bdVar != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(p52.bl.B7(mapBQ.size()));
                    for (Map.Entry entry3 : mapBQ.entrySet()) {
                        linkedHashMap2.put(entry3.getKey(), ((d54.g) entry3.getValue()).C.B);
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry4 : mapBQ.entrySet()) {
                        if (((d54.g) entry4.getValue()).D) {
                            linkedHashMap3.put(entry4.getKey(), entry4.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap3.keySet();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(p52.bl.B7(mapBQ.size()));
                    for (Map.Entry entry5 : mapBQ.entrySet()) {
                        linkedHashMap4.put(entry5.getKey(), new Integer(lVar.F((String) entry5.getKey())));
                    }
                    fVar3 = new d54.f(bdVar, linkedHashMap2, setKeySet, linkedHashMap4, lVar.S);
                }
                if (!p70.q.H(fVar3, lVar.Q) || !((g69.k) bVar4).B()) {
                    g56.c cVar = lVar.M;
                    String str2 = lVar.N;
                    String strC = null;
                    if (fVar3 != null) {
                        d54.f fVar4 = fVar3;
                        if (!((g69.k) bVar4).B()) {
                            fVar4 = null;
                        }
                        if (fVar4 != null) {
                            q14.b bVar5 = q14.c.F;
                            b64.q qVar = bVar5.C;
                            strC = bVar5.C(g51.p.B(d54.f.class), fVar4);
                        }
                    }
                    cVar.S("added_tabs_".concat(str2), strC);
                }
                lVar.Q = fVar3;
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j07.c2 c2Var = (j07.c2) obj;
                if (c2Var != null) {
                    ((d54.jx) obj2).B(c2Var);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d38.gg ggVar = (d38.gg) obj2;
                l04.bb bbVarM = ((l04.cp) obj).M();
                if (!p70.q.H(bbVarM != null ? new l04.bf(bbVarM.B) : null, (l04.bf) ggVar.R)) {
                    ggVar.R = null;
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                b04.f fVar5 = (b04.f) obj2;
                ArrayList arrayListH = c63.g.H((l04.cp) obj);
                e59.h hVar = (e59.h) fVar5.CG;
                HashSet hashSet3 = (HashSet) fVar5.CJ;
                HashSet hashSet4 = (HashSet) fVar5.CH;
                int size = arrayListH.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj3 = arrayListH.get(i39);
                    i39++;
                    b50 b50Var = (b50) obj3;
                    String str3 = b50Var.B1;
                    if (str3 != null && (hashSet4.contains(new k32.bp(str3)) || !hashSet3.contains(new k32.bp(str3)) || hVar.R(str3))) {
                        hashSet4.add(new k32.bp(b50Var.C()));
                    }
                }
                int size2 = arrayListH.size();
                int i100 = 0;
                while (i100 < size2) {
                    Object obj4 = arrayListH.get(i100);
                    i100++;
                    hashSet3.add(new k32.bp(((b50) obj4).C()));
                }
                j78.j1 j1Var = (j78.j1) fVar5.CF;
                ArrayList arrayList2 = new ArrayList();
                int size3 = arrayListH.size();
                int i101 = 0;
                while (i101 < size3) {
                    Object obj5 = arrayListH.get(i101);
                    i101++;
                    b50 b50Var2 = (b50) obj5;
                    if (b50Var2.D && b50Var2.CH == k26.b.CG && b50Var2.BW == rs.CG && b50Var2.F == null && b50Var2.B9 == null && b50Var2.B6 == null && !hashSet4.contains(new k32.bp(b50Var2.C())) && hVar.BK(b50Var2.C()) == e59.l.CF) {
                        arrayList2.add(obj5);
                    }
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
                int size4 = arrayList2.size();
                int i102 = 0;
                while (i102 < size4) {
                    Object obj6 = arrayList2.get(i102);
                    i102++;
                    arrayList3.add(new k32.bp(((b50) obj6).C()));
                }
                g16.b2 b2Var2 = j1Var.B;
                int size5 = arrayList3.size();
                int i103 = 0;
                while (i103 < size5) {
                    Object obj7 = arrayList3.get(i103);
                    i103++;
                    String str4 = ((k32.bp) obj7).B;
                    xl xlVar = (xl) b2Var2.J(xl.class, null);
                    if (xlVar != null) {
                        ((qd) xlVar).Q(str4);
                    }
                    lg lgVar = (lg) b2Var2.L(lg.class, null);
                    if (lgVar != null) {
                        lgVar.G.add(new k32.bp(str4));
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                if (((Boolean) obj).booleanValue()) {
                    ((k64.n) obj2).D(bn6.CF);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((g82.fq) obj2).C.setValue(bool2);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                l04.cp cpVar = (l04.cp) obj;
                if (!cpVar.B.isEmpty()) {
                    ((bs4) obj2).CG.D = cpVar;
                }
                return b2Var;
            case 21:
                Object objInvoke2 = ((b70.b6) obj2).invoke(Boolean.TRUE, fVar);
                return objInvoke2 == bVar ? objInvoke2 : b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k92.h hVar2 = (k92.h) ((k92.c6) obj2);
                Object objB = hVar2.B(new qb(hVar2, fVar, (byte) 18));
                return objB == bVar ? objB : b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String strD = ((k32.c2) obj).D();
                b32 b32VarV = ((d70.x) obj2).V();
                if (b32VarV != null) {
                    b32VarV.invoke(p52.v.S(k32.c2.B(strD)));
                }
                return b2Var;
            case 24:
                ((d70.b5) obj2).B();
                return b2Var;
            case 25:
                e81.n nVar = (e81.n) obj;
                Object objCS = nVar.CS();
                mc mcVar = (mc) obj2;
                j4.b1 b1Var = mcVar.Z;
                if (objCS == mcVar) {
                    return b2Var;
                }
                int iB7 = d55.fc.B7(nVar);
                if (iB7 == -1) {
                    o80.k.X();
                    return null;
                }
                if (iB7 != 0) {
                    e81.m mVar = (e81.m) nVar;
                    if (!(b1Var.get(k32.c2.B(mVar.RP())) instanceof m6)) {
                        k32.c2 c2VarB = k32.c2.B(mVar.RP());
                        String title = mVar.getTitle();
                        long j = mcVar.B6 + 1;
                        mcVar.B6 = j;
                        b1Var.put(c2VarB, new m5(j, title));
                        return b2Var;
                    }
                    LinkedHashMap linkedHashMap5 = mcVar.B5;
                    k32.c2 c2VarB2 = k32.c2.B(mVar.RP());
                    String title2 = mVar.getTitle();
                    long j30 = mcVar.B6 + 1;
                    mcVar.B6 = j30;
                    linkedHashMap5.put(c2VarB2, new m5(j30, title2));
                    return b2Var;
                }
                e81.l lVar2 = (e81.l) nVar;
                if (mcVar.G(lVar2.RP())) {
                    LinkedHashMap linkedHashMap6 = mcVar.B4;
                    k32.c2 c2VarB3 = k32.c2.B(lVar2.RP());
                    Boolean boolValueOf = Boolean.valueOf(lVar2.B38());
                    long j60 = mcVar.B6 + 1;
                    mcVar.B6 = j60;
                    linkedHashMap6.put(c2VarB3, new m5(j60, boolValueOf));
                    return b2Var;
                }
                j4.b1 b1Var2 = mcVar.X;
                k32.c2 c2VarB4 = k32.c2.B(lVar2.RP());
                Boolean boolValueOf2 = Boolean.valueOf(lVar2.B38());
                long j68 = mcVar.B6 + 1;
                mcVar.B6 = j68;
                b1Var2.put(c2VarB4, new m5(j68, boolValueOf2));
                mcVar.B9.C(nVar);
                return b2Var;
            case 26:
                d79.cl clVar = (d79.cl) obj2;
                Object objBX = p90.b9.BX(clVar.H.C(), new nh(clVar, ((Boolean) obj).booleanValue(), (p58.f) null), fVar);
                return objBX == bVar ? objBX : b2Var;
            case 27:
                d98.f fVar6 = (d98.f) obj2;
                if (((Boolean) obj).booleanValue()) {
                    fVar6.C();
                } else {
                    fVar6.B.L(fVar6.C.D());
                }
                return b2Var;
            case 28:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                p70.b2 b2Var3 = (p70.b2) obj2;
                if (!zBooleanValue3) {
                    g59.b1 b1Var3 = g59.b1.B;
                    g59.b1.C("composer locked: the server lists sends as unavailable", new g59.b2[0], "Log");
                } else if (b2Var3.CF) {
                    g59.b1 b1Var4 = g59.b1.B;
                    g59.b1.C("composer reopened: the server takes sends again", new g59.b2[0], "Log");
                }
                b2Var3.CF = !zBooleanValue3;
                return b2Var;
            default:
                d98.b1 b1Var5 = (d98.b1) obj;
                bb2 bb2Var = (bb2) obj2;
                bl5 bl5Var = b1Var5.B;
                boolean z = b1Var5.C;
                d98.z zVar = bb2Var.D;
                d98.t tVarF2 = zVar.F();
                if (tVarF2 != null && ((!bl5Var.equals(tVarF2.C) || (z && !tVarF2.D)) && bb2Var.J() != null && (tVarF = zVar.F()) != null)) {
                    zVar.L(tVarF.B);
                    zVar.J(null);
                }
                return b2Var;
        }
    }
}
