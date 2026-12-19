package d71;

import com.anthropic.claude.code.remote.bottomsheet.PickerSheetDestination;
import com.anthropic.claude.code.remote.state.ProjectSettingsPage;
import com.anthropic.claude.settings.SettingsAppScreen;
import d54.bl1;
import d54.sl;
import d98.b79;
import d98.bg6;
import d98.cl6;
import f16.c83;
import f16.c98;
import f16.cb3;
import f16.cg3;
import f16.d01;
import f16.d04;
import f16.d08;
import f33.bb3;
import f33.ct2;
import f33.ct3;
import f33.ct4;
import f33.ct5;
import f33.cx3;
import f36.b02;
import f36.w8;
import f36.x6;
import f36.xx;
import j83.s5;
import j83.s6;
import j83.s7;
import j83.sd;
import j84.b31;
import j84.b72;
import j84.bn0;
import j84.bn1;
import j84.bw1;
import j84.bw9;
import j84.c36;
import j84.vm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dk implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ dk(f27.c cVar, f36.np npVar, f36.nd ndVar, p69.b bVar, f27.p pVar, f27.f fVar, Boolean bool, g92.t tVar) {
        this.CF = (byte) 14;
        this.CH = cVar;
        this.CJ = npVar;
        this.CK = ndVar;
        this.CG = bVar;
        this.CL = pVar;
        this.CM = fVar;
        this.CN = bool;
        this.CP = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
    private final Object B(Object obj, Object obj2, Object obj3) {
        int i;
        ArrayList arrayList = (ArrayList) this.CH;
        com.anthropic.claude.code.remote.stores.b bVar = (com.anthropic.claude.code.remote.stores.b) this.CJ;
        h9.cj cjVar = bVar.R;
        p90.b8 b8Var = (p90.b8) this.CK;
        p69.g gVar = (p69.g) this.CL;
        c68.b1 b1Var = (c68.b1) this.CM;
        h9.c6 c6Var = (h9.c6) this.CN;
        f25.bj bjVar = (f25.bj) this.CP;
        h9.c6 c6Var2 = (h9.c6) this.CG;
        e4.cz czVar = (e4.cz) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iF = g51.d.F(mVar, czVar, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iF)) {
            if (!arrayList.isEmpty()) {
                i = 3;
            } else if (((Boolean) c6Var.getValue()).booleanValue() || !bVar.BB()) {
                i = 1;
            } else {
                i = 2;
                if (bVar.Z()) {
                    i = 3;
                }
            }
            Throwable thB7 = bVar.B7();
            d27.z zVarB5 = thB7 != null ? j82.g.B5(thB7) : null;
            if (zVarB5 == null) {
                zVarB5 = d27.z.CH;
            }
            boolean z = ((f34.gl) cjVar.getValue()) != null;
            p69.g gVar2 = (p69.g) g51.r.C(mVar, false, new f2.l(bjVar, (byte) 4));
            p69.b bVar2 = (p69.b) g51.r.C(mVar, false, new f23.b4(c6Var2, (byte) 3));
            f34.gl glVar = (f34.gl) cjVar.getValue();
            if (!(glVar != null ? glVar.B : true)) {
                bVar2 = null;
            }
            h9.bf bfVar = (h9.bf) mVar;
            f25.h.B(i, zVarB5, arrayList, z, gVar2, bVar2, (p69.b) g51.r.C(mVar, bfVar.N(b8Var) | bfVar.N(gVar), new cg3(b8Var, gVar, (byte) 1)), (p69.b) g51.r.C(mVar, bfVar.N(b1Var), new d54.l5(b1Var, (byte) 10)), czVar, null, mVar, ((iF << 24) & 234881024) | 24576);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        h14.d5 d5Var = (h14.d5) this.CH;
        f26.b7 b7Var = (f26.b7) this.CJ;
        h14.h3 h3Var = (h14.h3) this.CK;
        p69.g gVar = (p69.g) this.CL;
        h9.c6 c6Var = (h9.c6) this.CM;
        h9.c6 c6Var2 = (h9.c6) this.CN;
        h9.c6 c6Var3 = (h9.c6) this.CP;
        p69.g gVar2 = (p69.g) this.CG;
        h14.fw fwVar = (h14.fw) obj;
        h9.m mVar = (h9.m) obj2;
        if (d55.fc.V((Integer) obj3, mVar, fwVar, mVar)) {
            d5Var.B(null, mVar, 0, 1);
            k51.jh jhVarB = k51.b4.BJ(mVar).B(mVar, 0);
            h9.bf bfVar = (h9.bf) mVar;
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            f34.gd gdVar = (f34.gd) b7Var.G.getValue();
            boolean z = !b7Var.C();
            p77.b bVar = (p70.m) g51.r.C(bfVar, bfVar.L(b7Var), new f20.dp(0, b7Var, null, "", "c57cc4e14b48", 0, (byte) 16));
            List list = (List) c6Var.getValue();
            j6.w wVarB = jhVarB.B();
            j6.s sVar = j6.s.CF;
            f25.c9.J(gdVar, z, (p69.b) bVar, (p69.g) g51.r.C(bfVar, bfVar.N(h3Var) | bfVar.L(gVar), new e04.p(h3Var, gVar, (byte) 4)), (p69.g) g51.r.C(bfVar, bfVar.L(b7Var), new c98(b7Var, c6Var2, c6Var3, c6Var, (byte) 14)), e4.q.BB(sVar, 0.0f, fwVar.D, 0.0f, fwVar.C, 5), list, wVarB, k1.d.H(sVar, b2Var), bfVar, 0);
            f34.g6 g6Var = (f34.g6) c6Var2.getValue();
            if (g6Var == null) {
                bfVar.CD(-874974747);
                bfVar.Z(false);
            } else {
                bfVar.CD(-874974746);
                h9.j.J(jhVarB, (p69.g) g51.r.C(bfVar, bfVar.L(jhVarB), new f20.h(jhVarB, b2Var, (byte) 8)), bfVar);
                g90.d2.R(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405a1, bfVar), g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1405a0, new Object[]{g6Var.C}, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412ba, bfVar), g86.bj.CH, (p69.b) g51.r.C(bfVar, bfVar.L(b7Var) | bfVar.L(g6Var) | bfVar.L(gVar2), new f19.fv(b7Var, g6Var, c6Var3, c6Var2, gVar2, (byte) 5)), (p69.b) g51.r.C(bfVar, false, new f23.b4(c6Var2, (byte) 6)), null, null, null, b7Var.C(), ((Boolean) c6Var3.getValue()).booleanValue(), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14059c, bfVar), null, null, false, null, f25.c9.B, false, null, false, false, bfVar, 199680, 12582912, 0, 4059584);
                bfVar.Z(false);
            }
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        f27.c cVar = (f27.c) this.CH;
        f36.np npVar = (f36.np) this.CJ;
        f36.nd ndVar = (f36.nd) this.CK;
        p69.b bVar = (p69.b) this.CG;
        f27.p pVar = (f27.p) this.CL;
        f27.f fVar = (f27.f) this.CM;
        Boolean bool = (Boolean) this.CN;
        g92.t tVar = (g92.t) this.CP;
        h14.fw fwVar = (h14.fw) obj;
        h9.m mVar = (h9.m) obj2;
        if (d55.fc.V((Integer) obj3, mVar, fwVar, mVar)) {
            f27.n.BD(cVar.D, mVar, 0);
            f36.mt.B(npVar, i9.k.G(1592668208, new f27.k(ndVar, bVar, fwVar, pVar, fVar, bool, tVar, cVar, (byte) 0), mVar), mVar, 54);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object F(Object obj, Object obj2, Object obj3) {
        h14.d9 d9Var;
        Object objB;
        h14.h3 h3Var = (h14.h3) this.CH;
        p69.b bVar = (p69.b) this.CG;
        ln lnVar = (ln) this.CJ;
        f31.bz bzVar = (f31.bz) this.CK;
        f31.g4 g4Var = (f31.g4) this.CL;
        i9.d dVar = (i9.d) this.CM;
        i9.d dVar2 = (i9.d) this.CN;
        h14.bc_ bc_Var = (h14.bc_) this.CP;
        f31.hj hjVar = (f31.hj) obj;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
        bfVar.CD(654325371);
        boolean z = hjVar == f31.hj.CH;
        byte b = 0;
        if (z && !h3Var.Q() && h3Var.B0(hjVar) == null) {
            bfVar.CD(-1849287411);
            h9.j.J(p51.b2.B, (p69.g) g51.r.C(bfVar, bfVar.L(bVar), new e50.bd(bVar, (byte) 23)), bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1849170169);
            bfVar.Z(false);
        }
        if (z || hjVar == f31.hj.CG) {
            bfVar.CD(-1849073883);
            d9Var = new h14.d9((String) lnVar.invoke(Boolean.valueOf(z), bfVar, 0), 0, null, null, null, null, i9.k.G(-1288319753, new f31.g5(dVar, z, b), bfVar), false, false, false, null, false, null, null, z, i9.k.G(-134447600, new d77.cq(dVar2, z, (byte) 5), bfVar), 130878);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1848685732);
            d9Var = (h14.d9) bzVar.invoke(g4Var, hjVar, bfVar, Integer.valueOf((iIntValue << 3) & 112));
            bfVar.Z(false);
        }
        if (d9Var == null) {
            bfVar.CD(-1848614619);
            bfVar.Z(false);
            objB = null;
        } else {
            bfVar.CD(1741482588);
            objB = h14.d9.B(d9Var, null, null, null, null, false, false, null, false, i9.k.G(-745144588, new f16.j4((Object) hjVar, (Object) h3Var, (Object) bc_Var, (Object) d9Var, (byte) 18), bfVar), 258047);
            bfVar.Z(false);
        }
        if (objB == null) {
            objB = new h14.fx();
            if (hjVar == f31.hj.CF) {
                objB = null;
            }
        }
        bfVar.Z(false);
        return objB;
    }

    private final Object G(Object obj, Object obj2, Object obj3) {
        j6.w wVarG;
        f31.jj jjVar = (f31.jj) this.CH;
        k51.bz bzVar = (k51.bz) this.CJ;
        h9.c6 c6Var = (h9.c6) this.CK;
        f31.g3 g3Var = (f31.g3) this.CL;
        h9.c6 c6Var2 = (h9.c6) this.CM;
        p69.g gVar = (p69.g) this.CN;
        h9.c6 c6Var3 = (h9.c6) this.CP;
        k51.hw hwVar = (k51.hw) this.CG;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            bfVar.CD(1434255361);
            Iterator it = jjVar.D.iterator();
            int i = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                j6.s sVar = j6.s.CF;
                if (!zHasNext) {
                    byte b = 0;
                    bfVar.Z(false);
                    if (!jjVar.F) {
                        bfVar.CD(1513723173);
                        bfVar.Z(false);
                        break;
                    }
                    bfVar.CD(1513379135);
                    h02.bn.B(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar), (p69.b) g51.r.C(bfVar, bfVar.L(bzVar) | bfVar.L(c6Var), new f31.jk(bzVar, c6Var, b)), k51.c0.G(sVar, bzVar, bfVar, 6), false, null, bfVar, 0, 24);
                    bfVar.Z(false);
                    break;
                }
                Object next = it.next();
                int i24 = i + 1;
                if (i < 0) {
                    p52.v.B3();
                    throw null;
                }
                f31.jh jhVar = (f31.jh) next;
                p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.L(bzVar) | bfVar.L(c6Var) | bfVar.J(jhVar.ordinal()) | bfVar.L(g3Var) | bfVar.L(c6Var2) | bfVar.L(gVar) | bfVar.L(c6Var3), new sl((Object) bzVar, (Object) jhVar, (Object) g3Var, (Object) gVar, (Object) c6Var, (Object) c6Var2, (Object) c6Var3, (byte) 15));
                if (i == 0) {
                    bfVar.CD(556738461);
                    wVarG = hwVar.B("chooser", bfVar);
                } else {
                    bfVar.CD(556739499);
                    wVarG = k51.c0.G(sVar, bzVar, bfVar, 6);
                }
                bfVar.Z(false);
                f31.hs.W(jhVar, bVar, wVarG, bfVar, 0);
                i = i24;
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object H(Object obj, Object obj2, Object obj3) {
        f0.b8 b8Var = (f0.b8) this.CH;
        p69.g gVar = (p69.g) this.CJ;
        c70.pr prVar = (c70.pr) this.CK;
        p69.g gVar2 = (p69.g) this.CL;
        p69.k kVar = (p69.k) this.CM;
        p69.g gVar3 = (p69.g) this.CN;
        i9.d dVar = (i9.d) this.CP;
        h35.ck ckVar = (h35.ck) this.CG;
        h41.w wVar = (h41.w) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (g51.d.J6(mVar, g51.d.F(mVar, wVar, iIntValue, iIntValue))) {
            f36.rh.BS(b8Var, gVar, prVar, wVar.B, gVar2, wVar.C, b8Var.B5() > 1, e4.q.BB(j6.s.CF, 0.0f, 0.0f, 0.0f, wVar.F, 7).TS(wVar.G), wVar.D, kVar, false, i9.k.G(-737045623, new d89.bt((Object) gVar3, (Object) dVar, (Object) ckVar, (Object) wVar, (byte) 18), mVar), mVar, 0, 48, 1024);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object J(Object obj, Object obj2, Object obj3) {
        p69.j jVar = (p69.j) this.CH;
        k51.gd gdVar = (k51.gd) this.CJ;
        cx3 cx3Var = (cx3) this.CK;
        h9.c6 c6Var = (h9.c6) this.CL;
        e6.b8 b8Var = (e6.b8) this.CM;
        p69.g gVar = (p69.g) this.CN;
        l07.h hVar = (l07.h) this.CP;
        f36.rk rkVar = (f36.rk) this.CG;
        h14.fw fwVar = (h14.fw) obj;
        h9.m mVar = (h9.m) obj2;
        if (d55.fc.V((Integer) obj3, mVar, fwVar, mVar)) {
            p69.g gVar2 = (p69.g) jVar.invoke(mVar, 0);
            k51.hp hpVarC = k51.hs.C(false, gdVar, (p69.g) g51.r.C(mVar, false, new d50.v((byte) 1)), mVar, 3120, 1);
            h9.bf bfVar = (h9.bf) mVar;
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            byte b = 4;
            h9.j.L(mVar, dtVar, (p69.j) g51.r.C(mVar, bfVar.L(dtVar) | bfVar.N(gdVar), new xx(dtVar, gdVar, b)));
            b02.BP(cx3Var, (f36.rl) c6Var.getValue(), (p69.g) g51.r.C(mVar, bfVar.L(c6Var), new w8(c6Var, b)), b8Var, h14.fw.B(fwVar, 0.0f, 8.0f, 27).C(), gVar, e4.q.BB(j6.s.CF, 0.0f, fwVar.D, 0.0f, 0.0f, 13), i9.k.G(-782150251, new f16.j4((Object) gVar2, (Object) hpVarC, (Object) hVar, (Object) rkVar, (byte) 29), mVar), mVar, 12582912, 0);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object K(Object obj, Object obj2, Object obj3) {
        k1.b2 b2Var = (k1.b2) this.CH;
        h23.bk bkVar = (h23.bk) this.CJ;
        ArrayList arrayList = (ArrayList) this.CK;
        String str = (String) this.CL;
        ArrayList arrayList2 = (ArrayList) this.CM;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.CN;
        h9.c6 c6Var = (h9.c6) this.CP;
        h9.c6 c6Var2 = (h9.c6) this.CG;
        p69.b bVar = (p69.b) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iG5 = g51.d.G5(mVar, bVar, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iG5)) {
            j6.s sVar = j6.s.CF;
            g51.h.B(mVar, k1.d.H(sVar, b2Var), e4.z.D(j6.c.CF, false));
            h9.bf bfVar = (h9.bf) mVar;
            h14.f4.B.H(null, n1.x.C(sVar, false, (p69.g) g51.r.C(mVar, bfVar.L(str), new h14.f2(str, (byte) 12))), null, bkVar.G || !arrayList.isEmpty(), (p69.b) g51.r.C(mVar, bfVar.N(arrayList) | bfVar.N(arrayList2) | g51.r.D(iG5, 4) | bfVar.L(bkVar) | bfVar.N(linkedHashSet), new sl(arrayList, arrayList2, bVar, bkVar, linkedHashSet, c6Var, c6Var2)), mVar, 196608, 5);
            bfVar.Z(true);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object L(Object obj, Object obj2, Object obj3) {
        h88.b1 b1Var = (h88.b1) obj2;
        ((h93.p) this.CH).B((h93.l) this.CJ, (h82.c2) this.CK, ((h84.t) ((h84.b0) this.CL)).B, (List) this.CM, (String) this.CN, b1Var, new h50.bj(obj3, this.CP, (Object) b1Var, this.CG, (byte) 7));
        return p51.b2.B;
    }

    private final Object M(Object obj, Object obj2, Object obj3) {
        i47.v vVar = (i47.v) this.CH;
        i47.t tVar = (i47.t) this.CJ;
        String str = (String) this.CK;
        p69.j jVar = (p69.j) this.CL;
        p69.b bVar = (p69.b) this.CG;
        p69.b bVar2 = (p69.b) this.CM;
        p69.b bVar3 = (p69.b) this.CN;
        p69.b bVar4 = (p69.b) this.CP;
        e4.cz czVar = (e4.cz) obj;
        h9.m mVar = (h9.m) obj2;
        if (d26.g.G((Integer) obj3, mVar, czVar, mVar)) {
            e4.q.B(e4.q.B5(e4.dn.F(j6.s.CF, 1.0f), czVar), null, false, i9.k.G(-47501138, new d51.cf((Object) czVar, (Object) vVar, (Object) tVar, (Object) str, (Object) jVar, (Object) bVar, (Object) bVar2, (Object) bVar3, (Object) bVar4, (byte) 16), mVar), mVar, 3072, 6);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0146  */
    /* JADX WARN: Code duplicated, block: B:52:0x01cf  */
    private final Object N(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        j20.c7 c7Var = (j20.c7) this.CH;
        List list = (List) this.CJ;
        h9.c6 c6Var = (h9.c6) this.CK;
        SettingsAppScreen settingsAppScreen = (SettingsAppScreen) this.CL;
        p69.g gVar = (p69.g) this.CM;
        p69.b bVar = (p69.b) this.CG;
        j20.c cVar = (j20.c) this.CN;
        j20.bh bhVar = (j20.bh) this.CP;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        boolean zC1 = bfVar.C1((iIntValue & 17) != 16, iIntValue & 1);
        p51.b2 b2Var = p51.b2.B;
        if (!zC1) {
            bfVar.C4();
            return b2Var;
        }
        bfVar.CD(679925454);
        c7Var.getClass();
        Map map = j20.c2.B;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), c7Var.P3((List) entry.getValue()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            com.anthropic.claude.settings.j.C(((g35.h) entry3.getKey()).B, i9.k.G(-649028406, new h23.p(c7Var, (List) entry3.getValue(), settingsAppScreen, gVar, list, (byte) 10), bfVar), bfVar, 48);
        }
        bfVar.Z(false);
        bfVar.CD(679931104);
        j20.c1 c1Var = j20.c1.K8;
        j53.c cVar2 = c7Var.JZ;
        if ((cVar2 != null && cVar2.B.D()) || ((Boolean) c7Var.CM.B.getValue()).booleanValue() || ((Boolean) c7Var.K7.getValue()).booleanValue() || (c7Var.K1.B() instanceof d59.r)) {
            bfVar.CD(-1052790108);
            bfVar.Z(false);
            zBooleanValue = true;
        } else if (c7Var.K3.D(j20.c1.KB, false)) {
            bfVar.CD(-1052790108);
            bfVar.Z(false);
            zBooleanValue = true;
        } else {
            bfVar.CD(2044250436);
            zBooleanValue = ((Boolean) bfVar.Q(com.anthropic.claude.settings.j.B)).booleanValue();
            bfVar.Z(false);
        }
        if (!zBooleanValue) {
            c1Var = null;
        }
        bfVar.Z(false);
        ArrayList arrayListCZ = p52.b2.CZ(p52.v.V(c1Var), c7Var.P3(p52.v.S(j20.c1.K6)));
        List listCX = p52.b2.CX(list, p52.b2.DZ(j20.c7.NZ(list)));
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : listCX) {
            if (((j20.bg) obj4).D != 4) {
                arrayList.add(obj4);
            }
        }
        if (arrayListCZ.isEmpty() && arrayList.isEmpty()) {
            b63.q qVar = c7Var.K0;
            if (((Boolean) ((j03.n) qVar.C).invoke()).booleanValue() && ((Boolean) ((h9.cj) qVar.K).getValue()).booleanValue()) {
                bfVar.CD(679942769);
                com.anthropic.claude.settings.j.C(R.string._0_resource_name_obfuscated_res_0x7f1422d8, i9.k.G(2124721802, new h23.p(c7Var, arrayListCZ, settingsAppScreen, gVar, arrayList, (byte) 11), bfVar), bfVar, 48);
                bfVar.Z(false);
            } else {
                bfVar.CD(-396343481);
                bfVar.Z(false);
            }
        } else {
            bfVar.CD(679942769);
            com.anthropic.claude.settings.j.C(R.string._0_resource_name_obfuscated_res_0x7f1422d8, i9.k.G(2124721802, new h23.p(c7Var, arrayListCZ, settingsAppScreen, gVar, arrayList, (byte) 11), bfVar), bfVar, 48);
            bfVar.Z(false);
        }
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            return b2Var;
        }
        if (((Boolean) c7Var.K6.getValue()).booleanValue() || (c7Var.CK != null && ((i59.b) c7Var.CL).B())) {
            bfVar.CD(679957267);
            com.anthropic.claude.settings.j.C(R.string._0_resource_name_obfuscated_res_0x7f1422dc, i9.k.G(-1925846958, new i82.bz((Object) c7Var, (Object) settingsAppScreen, (Object) gVar, (Object) bVar, (byte) 3), bfVar), bfVar, 48);
            bfVar.Z(false);
        } else {
            bfVar.CD(-395307833);
            bfVar.Z(false);
        }
        e4.q.F(e4.dn.K(j6.s.CF, com.anthropic.claude.settings.j.R(bfVar)), bfVar);
        h12.r.C(384, 3, bfVar, i9.k.G(29798777, new h95.bj(cVar, bhVar, (byte) 21), bfVar), null, false);
        return b2Var;
    }

    private final Object P(Object obj, Object obj2, Object obj3) {
        d27.z zVar;
        p69.j jVar = (p69.j) this.CH;
        List list = (List) this.CJ;
        j25.c1 c1Var = (j25.c1) this.CK;
        String str = (String) this.CL;
        String str2 = (String) this.CM;
        d27.d dVar = (d27.d) this.CN;
        p69.b bVar = (p69.b) this.CG;
        p69.b bVar2 = (p69.b) this.CP;
        e4.b4 b4Var = (e4.b4) obj;
        h9.m mVar = (h9.m) obj2;
        if (b05.dg.V((Integer) obj3, mVar, b4Var, mVar)) {
            h9.bf bfVar = (h9.bf) mVar;
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            int iL = o6.b.L(b4Var.C) - cfVar.N();
            if (iL < 0) {
                iL = 0;
            }
            float fD1 = dVar2.D1(iL);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, d5.t.B7(e4.dn.F(sVar, 1.0f), d5.t.B0(0, bfVar, 0, 1), false, null, false, 14), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            g51.h.B(bfVar, e4.dn.M(e4.dn.H(sVar, 1.0f), fD1, 0.0f, 2), e4.z.D(j6.c.CK, false));
            if (list != null) {
                bfVar.CD(1916841423);
                g94.p.D(g98.w.B(g98.d.F.GX, bfVar, 0), str, (j6.w) c1Var.D.invoke(), str2, null, 0.0f, bfVar, 8, 48);
                bfVar.Z(false);
            } else if (dVar != null) {
                bfVar.CD(1917214167);
                if (d27.n.Q(dVar)) {
                    zVar = d27.z.CG;
                } else {
                    zVar = d27.n.J(dVar) ? d27.z.CF : d27.z.CH;
                }
                f04.f0.G(zVar.B(), zVar.D(), bVar, null, 0, null, i9.k.G(525334446, new x6(bVar2, (byte) 25), bfVar), bfVar, 1572864, 56);
                bfVar.Z(false);
            } else {
                bfVar.CD(893141454);
                j93.b3 b3Var = j93.b4.B;
                h02.m.B(null, h02.s.JX, j93.b4.B(bfVar).B.BQ(), false, false, bfVar, 48, 25);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (jVar == null) {
                bfVar.CD(1931326851);
                bfVar.Z(false);
            } else {
                bfVar.CD(1931326852);
                i93.x.P(m1.x.V(sVar, (p69.g) g51.r.C(bfVar, false, new h03.c2(cfVar, (byte) 24))), jVar, bfVar, 6, 0);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object Q(Object obj, Object obj2, Object obj3) {
        k51.fj fjVar = (k51.fj) this.CH;
        List list = (List) this.CJ;
        j82.fw fwVar = (j82.fw) this.CK;
        j82.b8 b8Var = (j82.b8) this.CL;
        j82.j.b bVar = (j82.j.b) this.CM;
        p69.g gVar = (p69.g) this.CN;
        p69.j jVar = (p69.j) this.CP;
        h9.c6 c6Var = (h9.c6) this.CG;
        p69.b bVar2 = (p69.b) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iG5 = g51.d.G5(mVar, bVar2, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iG5)) {
            h03.bw.B(true, bVar2, new d55.gn((Object) list, (Object) fwVar, (Object) b8Var, (Object) bVar, gVar, (Object) jVar, (Object) c6Var, (byte) 27), null, 0L, null, null, fjVar, null, 0.0f, false, false, false, null, null, mVar, ((iG5 << 3) & 112) | 6, 0, 130936);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object R(Object obj, Object obj2, Object obj3) {
        k61.cp cpVar = (k61.cp) this.CH;
        j82.b bVar = (j82.b) this.CJ;
        k61.cp cpVar2 = (k61.cp) this.CK;
        b31 b31Var = (b31) this.CL;
        g62.c cVar = (g62.c) this.CM;
        k61.cc ccVar = (k61.cc) this.CN;
        h9.c6 c6Var = (h9.c6) this.CP;
        h9.c6 c6Var2 = (h9.c6) this.CG;
        h14.fw fwVar = (h14.fw) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iF = g51.d.F(mVar, fwVar, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iF)) {
            bn0 bn0VarC = bn1.C(mVar, 0, 1);
            h9.bf bfVar = (h9.bf) mVar;
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(bn0VarC), new j82.bb(bn0VarC, c6Var, (byte) 0)), bfVar);
            e4.q.F(k61.bg.C(j6.s.CF), bfVar);
            vm.B(cpVar, bn0VarC, (p69.b) g51.r.C(bfVar, bfVar.L(bVar), new j82.bc_(bVar, (byte) 0)), cpVar2, bfVar, 4104, 0);
            bfVar.C8(870503765, Integer.valueOf(j85.hr.BS(bfVar)));
            j82.bh.L((p69.b) g51.r.C(bfVar, bfVar.L(bVar), new j82.bc_(bVar, (byte) 1)), bfVar, 0);
            bfVar.Z(false);
            j82.bh.D(bVar, fwVar, bn0VarC, b31Var, cVar, (p69.g) g51.r.C(bfVar, bfVar.L(ccVar), new f16.l(ccVar, c6Var2, (byte) 1)), bfVar, ((iF << 3) & 112) | 4096);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    private final Object S(Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean z;
        j78.n2 n0Var;
        j78.v vVarC;
        ArrayList arrayList;
        j78.m3 m3Var = (j78.m3) this.CH;
        p69.b bVar = (p69.b) this.CG;
        k61.h hVar = (k61.h) this.CJ;
        String str = (String) this.CK;
        sd sdVar = (sd) this.CL;
        m4.dt dtVar = (m4.dt) this.CM;
        p69.b bVar2 = (p69.b) this.CN;
        p69.k kVar = (p69.k) this.CP;
        j83.pj pjVar = (j83.pj) obj;
        j78.bm bmVar = (j78.bm) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        j78.k8 k8VarQW = m3Var.QW();
        j78.k3 k3Var = k8VarQW instanceof j78.k3 ? (j78.k3) k8VarQW : null;
        ArrayList arrayList2 = null;
        if (k3Var != null) {
            String str2 = pjVar.B;
            List listB61 = k3Var.B61(str2);
            arrayList2 = new ArrayList(p52.b3.B5(listB61, 10));
            Iterator it = listB61.iterator();
            while (it.hasNext()) {
                arrayList2.add(new j83.pj(str2, ((d09.h7) it.next()).B));
            }
        }
        List list = p52.b9.CF;
        List list2 = arrayList2;
        if (arrayList2 == null) {
            list2 = list;
        }
        j78.k8 k8VarQW2 = m3Var.QW();
        j78.k3 k3Var2 = k8VarQW2 instanceof j78.k3 ? (j78.k3) k8VarQW2 : null;
        ArrayList arrayListB4 = null;
        if (k3Var2 != null && (arrayList = k3Var2.L2) != null) {
            arrayListB4 = j77.f6.B4(arrayList, "card-".concat(pjVar.B));
        }
        if (arrayListB4 != null) {
            list = arrayListB4;
        }
        j78.k8 k8VarQW3 = m3Var.QW();
        j78.k3 k3Var3 = k8VarQW3 instanceof j78.k3 ? (j78.k3) k8VarQW3 : null;
        if (k3Var3 != null) {
            List listB62 = ((j78.k3) k3Var3.KN.getValue()).B61(pjVar.B);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : listB62) {
                if (p70.q.H(((d09.h7) obj5).B, pjVar.C)) {
                    arrayList3.add(obj5);
                }
            }
            int size = arrayList3.size();
            int i = 0;
            do {
                obj4 = null;
                if (i >= size) {
                    break;
                }
                obj4 = arrayList3.get(i);
                i++;
            } while (!((d09.h7) obj4).D);
            d09.h7 h7Var = (d09.h7) obj4;
            if (h7Var == null) {
                h7Var = (d09.h7) p52.b2.C3(arrayList3);
            }
            if (h7Var != null && ((Boolean) bVar.invoke()).booleanValue()) {
                s7 s7Var = m3Var.NC;
                if (m3Var.RP()) {
                    j78.k8 k8VarQX = m3Var.QX();
                    j78.k3 k3Var4 = k8VarQX instanceof j78.k3 ? (j78.k3) k8VarQX : null;
                    if (k3Var4 != null) {
                        z = m3Var.ZB(m3Var.SQ(k3Var4));
                    }
                    boolean zBooleanValue2 = ((Boolean) m3Var.KX.invoke()).booleanValue();
                    String strConcat = h7Var.B;
                    if (zBooleanValue2) {
                        strConcat = "From my Personal Finance page:\n".concat(strConcat);
                    }
                    if (h7Var.D) {
                        n0Var = null;
                        if (z) {
                            n0Var = new j78.n0(strConcat);
                        }
                    } else {
                        n0Var = new j78.n1(strConcat);
                    }
                    if (n0Var == null) {
                        m3Var.W4(R.string._0_resource_name_obfuscated_res_0x7f141b54);
                    } else {
                        String str3 = n0Var.B;
                        m3Var.V2();
                        j78.k8 k8VarQW4 = m3Var.QW();
                        j78.k3 k3Var5 = k8VarQW4 instanceof j78.k3 ? (j78.k3) k8VarQW4 : null;
                        if (k3Var5 != null) {
                            m3Var.P0();
                            j81.lg lgVar = m3Var.V9.H;
                            if (lgVar != null) {
                                lgVar.K = true;
                            }
                            List list3 = k3Var5.KR;
                            ArrayList arrayList4 = new ArrayList(p52.b3.B5(list3, 10));
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(((d09.ct) it2.next()).B);
                            }
                            hVar.B6(str);
                            String strNZ = sdVar.NZ(pjVar, list2, list, dtVar.D(), new bw1(m3Var, (byte) 26), (k61.cm) bVar2.invoke(), new c36(kVar, n0Var, bmVar, list2, pjVar, zBooleanValue));
                            k32.bp bpVar = strNZ != null ? new k32.bp(strNZ) : null;
                            String str4 = bpVar != null ? bpVar.B : null;
                            s6 s6Var = m3Var.K1;
                            j83.gm gmVar = m3Var.K0;
                            if (!p70.q.H(bmVar.B, "chat_ideas") || str4 == null || s6Var == null || gmVar == null) {
                                String str5 = bmVar.B;
                                s7Var.J = s7Var.J.F(h7Var, str5);
                                HashMap map = s7Var.L;
                                p90.c7 c7Var = (p90.c7) map.remove(new p51.k(str5, h7Var.B));
                                if (c7Var != null) {
                                    c7Var.J(null);
                                }
                                if (str4 != null && s7Var.G != null && !str5.equals("chat_ideas")) {
                                    map.put(new p51.k(str5, h7Var.B), p90.b9.BF(s7Var.B, null, 0, new j25.dk(s7Var, str3, str4, h7Var, str5, (byte) 4), 3));
                                }
                                vVarC = s7Var.C();
                            } else {
                                s5 s5Var = new s5(h7Var);
                                ((ArrayList) s6Var.CH).add(s5Var);
                                s5Var.C = p90.b9.BF((g12.z) s6Var.CF, null, 0, new i02.d9((Object) s6Var, (Object) str3, (Object) str4, (Object) s5Var, (Object) gmVar, (Object) h7Var, (byte) 18), 3);
                                s6Var.BD();
                                vVarC = s7Var.C();
                            }
                            j78.k8 k8VarQW5 = m3Var.QW();
                            j78.k3 k3Var6 = k8VarQW5 instanceof j78.k3 ? (j78.k3) k8VarQW5 : null;
                            if (k3Var6 != null) {
                                j78.v vVarWG = m3Var.WG(vVarC);
                                if (!p70.q.H(bmVar.B, "chat_ideas")) {
                                    vVarWG = vVarWG.F(h7Var, bmVar.B);
                                }
                                j78.k3 k3VarB39 = j78.k3.B39(k3Var6, null, vVarWG, null, null, false, null, null, null, null, null, false, null, null, 2097147);
                                j83.pd pdVar = m3Var.TT;
                                List list4 = k3VarB39.KR;
                                HashSet hashSet = new HashSet();
                                Iterator it3 = list4.iterator();
                                while (it3.hasNext()) {
                                    hashSet.add(((d09.ct) it3.next()).B);
                                }
                                p52.b7.BB(pdVar.B, p52.b2.CX(arrayList4, hashSet));
                                m3Var.WL(k3VarB39);
                            }
                        }
                    }
                }
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:211:0x0741  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:54:0x0199  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        h9.bf bfVar;
        boolean z8;
        j6.w wVar;
        boolean z10;
        j6.w wVarG;
        p69.g gVar;
        boolean z11;
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        j6.w wVarD = j6.s.CF;
        Object obj4 = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.CP;
        Object obj6 = this.CG;
        Object obj7 = this.CN;
        Object obj8 = this.CM;
        Object obj9 = this.CL;
        Object obj10 = this.CK;
        Object obj11 = this.CH;
        boolean z12 = false;
        z12 = false;
        Class cls = null;
        n8.b2 b2Var2 = null;
        switch (b) {
            case 0:
                d64.bk bkVar = (d64.bk) obj11;
                d64.cv cvVar = (d64.cv) obj4;
                d64.dm dmVar = (d64.dm) obj10;
                d64.bg bgVar = (d64.bg) obj9;
                d64.bm bmVar = bgVar.C;
                d69.fq fqVar = (d69.fq) obj7;
                d64.bg bgVar2 = (d64.bg) obj8;
                d64.b3 b3Var = (d64.b3) obj5;
                p69.b bVar = (p69.b) obj6;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar, fwVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iF)) {
                    d64.c cVarH = dmVar.H();
                    int iB1 = bgVar.B instanceof d64.bj ? dmVar.B1(((Boolean) bgVar.D.getValue()).booleanValue(), bmVar) : 1;
                    boolean zBooleanValue = ((Boolean) fqVar.G.invoke()).booleanValue();
                    if (!dmVar.M()) {
                        z = bgVar2 == null;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar;
                    d89.cn.B(bkVar, cvVar, cVarH, bmVar, iB1, zBooleanValue, z, bgVar.C(), b3Var, (p69.g) g51.r.C(bfVar2, bfVar2.L(bgVar), new d54.nt(bgVar, (byte) 24)), (p69.b) g51.r.C(bfVar2, bfVar2.L(dmVar) | bfVar2.L(fqVar) | bfVar2.L(bkVar), new d67.l((Object) dmVar, (Object) fqVar, (Object) bkVar, (byte) 15)), bVar, ((Boolean) fqVar.H.invoke(Boolean.FALSE)).booleanValue(), fwVar, null, bfVar2, 0, (iF << 9) & 7168);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                p69.j jVar = (p69.j) obj11;
                d72.nd ndVar = (d72.nd) obj4;
                String str = (String) obj10;
                d72.qz qzVar = (d72.qz) obj9;
                d72.qg qgVar = (d72.qg) obj8;
                g3.w wVar2 = (g3.w) obj7;
                p69.g gVar2 = (p69.g) obj5;
                p69.b bVar2 = (p69.b) obj6;
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar2, fwVar2, iIntValue2, iIntValue2);
                if (g51.d.J6(mVar2, iF2)) {
                    if (jVar == null) {
                        bfVar = (h9.bf) mVar2;
                        bfVar.CD(362243194);
                    } else {
                        bfVar = (h9.bf) mVar2;
                        d2.fn.R(bfVar, -1373788057, 0, jVar, bfVar);
                    }
                    bfVar.Z(false);
                    k61.h hVarBJ = k26.h.BJ(mVar2);
                    h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(mVar2, false, new h6((byte) 25)), mVar2, 48);
                    String str2 = null;
                    if (ndVar != null && (str2 = ndVar.B) == null) {
                        str2 = "top";
                    }
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    h9.j.L(mVar2, str2, (p69.j) g51.r.C(mVar2, bfVar3.L(str2) | bfVar3.L(c6Var) | bfVar3.L(jVar) | bfVar3.L(hVarBJ) | bfVar3.L(str), new d48.cm((Object) str2, (Object) jVar, (Object) hVarBJ, (Object) str, (Object) c6Var, (byte) 3)));
                    String strB3 = q67.f.B3(qzVar, qgVar, mVar2);
                    h9.c6 c6Var2 = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(mVar2, false, new h6((byte) 26)), mVar2, 48);
                    h9.j.L(mVar2, strB3, (p69.j) g51.r.C(mVar2, bfVar3.L(strB3) | bfVar3.L(c6Var2) | bfVar3.L(hVarBJ), new bl1(strB3, hVarBJ, c6Var2, (byte) 1)));
                    q67.f.J(qzVar, qgVar, ndVar, wVar2, fwVar2, gVar2, bVar2, null, mVar2, (iF2 << 12) & 57344);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                h14.gw gwVar = (h14.gw) obj11;
                p69.b bVar3 = (p69.b) obj6;
                d77.cz czVar = (d77.cz) obj4;
                j6.w wVar3 = (j6.w) obj10;
                p69.g gVar3 = (p69.g) obj9;
                d77.d1 d1Var = (d77.d1) obj8;
                k51.bg bgVar3 = (k51.bg) obj7;
                k51.bp bpVar = (k51.bp) obj5;
                d77.cj cjVar = (d77.cj) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar3, g51.d.H4(mVar3, cjVar, iIntValue3, iIntValue3))) {
                    d77.dv.Q(gwVar, cjVar.M, bVar3, czVar, i9.k.G(-871816480, new d74.bb(cjVar, (byte) 1), mVar3), wVar3, gVar3, d1Var, cjVar.N, bgVar3, bpVar, i9.k.G(-1746747484, new d48.f(cjVar, (byte) 13), mVar3), mVar3, 24576, 48);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                h41.x xVar = (h41.x) obj11;
                List list = (List) obj4;
                f0.d dVar = (f0.d) obj10;
                h0.jh jhVar = (h0.jh) obj9;
                p69.b bVar4 = (p69.b) obj6;
                p69.k kVar = (p69.k) obj8;
                p69.b bVar5 = (p69.b) obj7;
                bg6 bg6Var = (bg6) obj5;
                p69.b bVar6 = (p69.b) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar4, bVar6, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar4, iG5)) {
                    h41.x xVar2 = h41.x.CG;
                    j6.s sVar = j6.s.CF;
                    if (xVar == xVar2) {
                        h9.bf bfVar4 = (h9.bf) mVar4;
                        bfVar4.CD(1566807730);
                        d73.p.R(list, dVar, bVar6, jhVar, bVar4, kVar, bVar5, bg6Var.B(), sVar, null, bfVar4, ((iG5 << 6) & 896) | 3072);
                        bfVar4.Z(false);
                    } else {
                        h9.bf bfVar5 = (h9.bf) mVar4;
                        bfVar5.CD(1567000178);
                        d73.p.S(list, dVar, bVar6, jhVar, bVar4, kVar, bVar5, sVar, bfVar5, ((iG5 << 6) & 896) | 3072);
                        bfVar5.Z(false);
                    }
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 4:
                h14.fw fwVar3 = (h14.fw) obj11;
                String str3 = (String) obj4;
                String str4 = (String) obj10;
                String str5 = (String) obj9;
                d14.n nVar = (d14.n) obj8;
                String str6 = (String) obj7;
                String str7 = (String) obj5;
                p69.g gVar4 = (p69.g) obj6;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar5;
                if (bfVar6.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    e4.m mVar6 = new e4.m(24.0f, true, new f62.bs((byte) 9));
                    j6.s sVar2 = j6.s.CF;
                    j6.w wVarBB = e4.q.BB(e4.q.B8(h14.dv.BG(e4.dn.H(sVar2, 1.0f), fwVar3), 16.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 16.0f, 5);
                    j6.k kVar2 = j6.c.K1;
                    g51.h.B(bfVar6, wVarBB, e4.b5.B(mVar6, kVar2, bfVar6, 6));
                    if (str3 == null && str4 == null && str5 == null) {
                        bfVar6.CD(1651639814);
                        bfVar6.Z(false);
                    } else {
                        bfVar6.CD(1650587085);
                        g51.h.B(bfVar6, e4.dn.H(sVar2, 1.0f), e4.b5.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar6, 54));
                        if (str3 != null) {
                            bfVar6.CD(-1794085446);
                            l88.cr crVar = h06.bl.B;
                            h14.g1 g1Var = h14.g1.B;
                            h01.bb.D(crVar, h14.g1.L(bfVar6), e4.q.BB(sVar2, 0.0f, 0.0f, 0.0f, 12.0f, 7), 0, 0, bfVar6, 3456, 48);
                            j93.b3 b3Var2 = j93.b4.B;
                            b2Var2 = null;
                            h0.kt.C(str3, n1.x.C(sVar2, false, (p69.g) g51.r.C(bfVar6, false, new e33.b2((byte) 8))), j93.b4.B(bfVar6).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar6).W.B.D, bfVar6, 0, 0, 130040);
                            bfVar6.Z(false);
                        } else {
                            bfVar6.CD(-1793627049);
                            bfVar6.Z(false);
                        }
                        if (str4 == null) {
                            bfVar6.CD(-1793596329);
                        } else {
                            bfVar6.CD(-1793596328);
                            j93.b3 b3Var3 = j93.b4.B;
                            h0.kt.C(str4, null, j93.b4.B(bfVar6).B.DR(), null, 0L, b2Var2, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar6).W.B.N, bfVar6, 0, 0, 130042);
                        }
                        bfVar6.Z(false);
                        if (str5 == null) {
                            bfVar6.CD(-1793433579);
                        } else {
                            bfVar6.CD(-1793433578);
                            j93.b3 b3Var4 = j93.b4.B;
                            h0.kt.C(str5, null, j93.b4.B(bfVar6).B.BQ(), null, 0L, b2Var2, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar6).W.B.N, bfVar6, 0, 0, 130042);
                        }
                        bfVar6.Z(false);
                        bfVar6.Z(true);
                        bfVar6.Z(false);
                    }
                    g51.h.B(bfVar6, e4.dn.H(sVar2, 1.0f), e4.b5.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), kVar2, bfVar6, 6));
                    bfVar6.CD(408451751);
                    for (d14.j jVar2 : nVar.G) {
                        e36.b8.B(jVar2, str6, str7, (p69.b) g51.r.C(bfVar6, bfVar6.L(gVar4) | bfVar6.L(jVar2), new e32.gf(gVar4, jVar2, (byte) 10)), bfVar6, 0);
                    }
                    h0.ct.B5(bfVar6, false, true, true);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 5:
                List<d12.x> list2 = (List) obj11;
                String str8 = (String) obj4;
                Map map = (Map) obj10;
                String str9 = (String) obj9;
                j6.w wVar4 = (j6.w) obj8;
                e40.l lVar = (e40.l) obj7;
                p69.g gVar5 = (p69.g) obj5;
                p69.j jVar3 = (p69.j) obj6;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar7;
                if (bfVar7.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    for (d12.x xVar3 : list2) {
                        bfVar7.C8(1064448624, xVar3.B);
                        boolean zH = str8 != null ? p70.q.H(xVar3.B, str8) : false;
                        String str10 = (String) map.get(new k32.d7(xVar3.B));
                        boolean z13 = str9 == null;
                        if (wVar4 != null) {
                            z8 = str8 != null ? p70.q.H(xVar3.B, str8) : false ? false : true;
                        }
                        if (lVar == null) {
                            bfVar7.CD(-1361214712);
                            bfVar7.Z(false);
                            wVar = null;
                        } else {
                            bfVar7.CD(-1361214711);
                            boolean zL = bfVar7.L(lVar);
                            Object objBV = bfVar7.BV();
                            if (zL || objBV == bsVar) {
                                objBV = m1.x.T(wVarD, new e32.b7(lVar, xVar3.B, (byte) 20));
                                bfVar7.CQ(objBV);
                            }
                            wVar = (j6.w) objBV;
                            bfVar7.Z(false);
                        }
                        if (wVar == null) {
                            wVar = wVarD;
                        }
                        e40.j.C(xVar3, zH, gVar5, z13, wVar, jVar3, str10, null, z8, null, bfVar7, 0, 640);
                        bfVar7.Z(false);
                    }
                } else {
                    bfVar7.C4();
                }
                return b2Var;
            case 6:
                String str11 = (String) obj11;
                String str12 = (String) obj4;
                j6.w wVar5 = (j6.w) obj10;
                String str13 = (String) obj9;
                e71.d7 d7Var = (e71.d7) obj8;
                String str14 = (String) obj7;
                p69.b bVar7 = (p69.b) obj6;
                p69.g gVar6 = (p69.g) obj5;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar8 = (h9.bf) mVar8;
                if (bfVar8.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    j78.c0.T(str11, str12, i9.k.G(134578765, new e71.d5(str13, d7Var, str11), bfVar8), wVar5, 0, 0L, 14, null, null, false, i9.k.G(1204272610, new e71.d6(d7Var, str14, bVar7, gVar6, false ? (byte) 1 : (byte) 0), bfVar8), bfVar8, 1573248, 6, 944);
                } else {
                    bfVar8.C4();
                }
                return b2Var;
            case 7:
                h9.c6 c6Var3 = (h9.c6) obj11;
                e85.b7 b7Var = (e85.b7) obj4;
                e89.qj qjVar = (e89.qj) obj10;
                p69.j jVar4 = (p69.j) obj9;
                p69.g gVar7 = (p69.g) obj8;
                o1.c cVar = (o1.c) obj7;
                j6.w wVar6 = (j6.w) obj5;
                i9.d dVar2 = (i9.d) obj6;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar9;
                if (bfVar9.C1((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    Object value = c6Var3.getValue();
                    if (value == null) {
                        bfVar9.CD(1376855763);
                        bfVar9.Z(false);
                    } else {
                        bfVar9.CD(1376855764);
                        bfVar9.C8(-2127496995, b7Var.J(value));
                        d72.nr.B(value, b7Var, qjVar, (p69.g) g51.r.C(bfVar9, bfVar9.L(b7Var) | bfVar9.N(value) | bfVar9.L(jVar4), new e80.g(b7Var, value, jVar4, (byte) 9)), gVar7, cVar, wVar6, dVar2, bfVar9, 0);
                        bfVar9.Z(false);
                        bfVar9.Z(false);
                    }
                } else {
                    bfVar9.C4();
                }
                return b2Var;
            case 8:
                b14.k kVar3 = (b14.k) obj11;
                e19.dx dxVar = (e19.dx) obj4;
                b79 b79Var = (b79) obj10;
                h9.cf cfVar = (h9.cf) obj9;
                i9.d dVar3 = (i9.d) obj8;
                f04.s sVar3 = (f04.s) obj7;
                cl6 cl6Var = (cl6) obj5;
                d98.mm mmVar = (d98.mm) obj6;
                f04.bx bxVar = (f04.bx) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((h9.bf) mVar10).J(bxVar.ordinal()) ? 4 : 2;
                }
                h9.bf bfVar10 = (h9.bf) mVar10;
                if (bfVar10.C1((iIntValue9 & 19) != 18, iIntValue9 & 1)) {
                    if (bxVar != f04.bx.CF || (kVar3 != null && (kVar3.CF || dxVar == null))) {
                        z12 = true;
                    }
                    if (dxVar == null || !(dxVar instanceof e19.dv)) {
                        d98.mm mmVar2 = b79Var.N.J().B;
                        z10 = true;
                        if (mmVar2.R0.S() != null && !mmVar2.R0.BQ.C()) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    j6.k kVar4 = j6.c.K2;
                    j6.w wVarB0 = e4.q.B0(wVarD);
                    boolean zL2 = bfVar10.L(b79Var);
                    Object objBV2 = bfVar10.BV();
                    if (zL2 || objBV2 == bsVar) {
                        objBV2 = new e19.bz(b79Var, (byte) 1);
                        bfVar10.CQ(objBV2);
                    }
                    j6.w wVarR = m1.x.R(wVarB0, (p69.g) objBV2);
                    if (z12) {
                        bfVar10.CD(995676613);
                        wVarG = e32.lv.G(wVarD, bfVar10);
                        bfVar10.Z(false);
                    } else {
                        bfVar10.CD(995677650);
                        bfVar10.Z(false);
                        wVarG = wVarD;
                    }
                    g51.h.B(bfVar10, wVarR.TS(wVarG), e4.b5.B(e4.q.D, kVar4, bfVar10, 48));
                    if (dxVar != null) {
                        bfVar10.CD(-2091651036);
                        p6.f.J(dxVar, cfVar, new e4.cj(1.0f, false), bfVar10, 48);
                    } else {
                        bfVar10.CD(-416576574);
                    }
                    bfVar10.Z(false);
                    Boolean boolValueOf = Boolean.valueOf(sVar3.B || bxVar == f04.bx.CH);
                    Boolean boolValueOf2 = Boolean.valueOf(z10);
                    boolean zL3 = bfVar10.L(b79Var) | bfVar10.M(z12) | bfVar10.N(cl6Var);
                    Object objBV3 = bfVar10.BV();
                    if (zL3 || objBV3 == bsVar) {
                        objBV3 = new d55.jz((Object) cfVar, (Object) b79Var, z12, (Object) cl6Var, (byte) 13);
                        bfVar10.CQ(objBV3);
                    }
                    j6.w wVarR2 = m1.x.R(wVarD, (p69.g) objBV3);
                    if (dxVar == null && mmVar.R0.S() == null) {
                        bfVar10.CD(-2091612105);
                        h9.b7 b7Var2 = k67.b7.B;
                        wVarD = k67.b7.D((p69.l) g51.r.C(bfVar10, false, new h50.d((byte) 27)), bfVar10, 54);
                    } else {
                        bfVar10.CD(-2091611192);
                    }
                    bfVar10.Z(false);
                    dVar3.X5(boolValueOf, boolValueOf2, wVarR2.TS(wVarD), bfVar10, 3072);
                    bfVar10.Z(true);
                } else {
                    bfVar10.C4();
                }
                return b2Var;
            case 9:
                p69.b bVar8 = (p69.b) obj6;
                bb3 bb3Var = (bb3) obj11;
                p69.g gVar8 = (p69.g) obj4;
                p69.b bVar9 = (p69.b) obj10;
                List list3 = (List) obj9;
                p69.b bVar10 = (p69.b) obj8;
                p69.b bVar11 = (p69.b) obj7;
                p69.g gVar9 = (p69.g) obj5;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar11 = (h9.bf) mVar11;
                if (bfVar11.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    if (bVar8 != null) {
                        bfVar11.CD(1736794853);
                        h12.r.L(g98.w.B(g98.d.F.MD, bfVar11, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f37, bfVar11), bVar8, e4.dn.H((j6.w) gVar8.invoke(ProjectSettingsPage.ProjectUsage.CG), 1.0f), !bb3Var.X(), false, null, null, 0, null, null, 0, h12.c.L(false, bfVar11, 1), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar11, 8, 0, 0, 134213600);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(1737251886);
                        bfVar11.Z(false);
                    }
                    if (bVar9 != null) {
                        bfVar11.CD(1737332610);
                        h12.r.L(g98.w.B(g98.d.F.L, bfVar11, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f0f, bfVar11), bVar9, e4.dn.H(wVarD, 1.0f), !bb3Var.X(), false, null, null, 0, null, null, 0, h12.c.L(false, bfVar11, 1), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar11, 3080, 0, 0, 134213600);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(1737761774);
                        bfVar11.Z(false);
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj12 : list3) {
                        f29.b1 b1Var = (f29.b1) obj12;
                        if ((b1Var instanceof f29.s) || (b1Var instanceof f29.b0) || f29.k.B4(b1Var)) {
                            arrayList.add(obj12);
                        } else {
                            arrayList2.add(obj12);
                        }
                    }
                    bfVar11.CD(748801788);
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj13 = arrayList2.get(i);
                        i++;
                        c83.B((f29.b1) obj13, bb3Var, gVar9, gVar8, bfVar11, 0);
                    }
                    bfVar11.Z(false);
                    if (bVar10 != null) {
                        bfVar11.CD(1738170168);
                        h12.r.L(g98.w.B(g98.d.F.BG, bfVar11, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f07, bfVar11), bVar10, e4.dn.H((j6.w) gVar8.invoke(ProjectSettingsPage.ReportProblem.CG), 1.0f), !bb3Var.X(), false, null, null, 0, null, null, 0, h12.c.L(false, bfVar11, 1), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar11, 8, 0, 0, 134213600);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(1738639694);
                        bfVar11.Z(false);
                    }
                    if (bVar11 != null) {
                        bfVar11.CD(1738723735);
                        k9.d dVarB = g98.w.B(g98.d.F.BG, bfVar11, 0);
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f09, bfVar11);
                        boolean z14 = false;
                        if (!bb3Var.X() && !bb3Var.L()) {
                            z14 = true;
                        }
                        h12.r.L(dVarB, strS, bVar11, e4.dn.H(wVarD, 1.0f), z14, false, null, null, 0, null, null, 0, h12.c.L(false, bfVar11, 1), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar11, 3080, 0, 0, 134213600);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(1739286478);
                        bfVar11.Z(false);
                    }
                    int size2 = arrayList.size();
                    int i24 = 0;
                    while (i24 < size2) {
                        Object obj14 = arrayList.get(i24);
                        i24++;
                        c83.B((f29.b1) obj14, bb3Var, gVar9, gVar8, bfVar11, 0);
                    }
                } else {
                    bfVar11.C4();
                }
                return b2Var;
            case 10:
                d08 d08Var = (d08) obj11;
                k51.bz bzVar = (k51.bz) obj4;
                h74.c cVar2 = (h74.c) obj10;
                e4.cz czVar2 = (e4.cz) obj9;
                p69.j jVar5 = (p69.j) obj8;
                e6.b8 b8Var = (e6.b8) obj7;
                p69.g gVar10 = (p69.g) obj5;
                String str15 = (String) obj6;
                d04 d04Var = (d04) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar12, g51.d.H4(mVar12, d04Var, iIntValue11, iIntValue11))) {
                    List list4 = d04Var.B;
                    List list5 = d04Var.C;
                    h9.bf bfVar12 = (h9.bf) mVar12;
                    int i39 = 1;
                    p77.b bVar12 = (p70.m) g51.r.C(bfVar12, bfVar12.L(d08Var), new cb3(i39, d08Var, cls, "", "b74a9d3e367a", false ? 1 : 0, (byte) 20));
                    p77.b bVar13 = (p70.m) g51.r.C(bfVar12, bfVar12.L(d08Var), new cb3(i39, d08Var, false ? 1 : 0, "", "07433c6dda43", false ? 1 : 0, (byte) 21));
                    Map map2 = (Map) d08Var.K7.getValue();
                    j6.w wVarL = k51.c0.L(wVarD, bzVar, bfVar12, 6);
                    boolean zK = cVar2.K();
                    Set setJ = cVar2.J();
                    p69.j jVar6 = (p69.j) g51.r.C(bfVar12, bfVar12.L(cVar2), new d55.bn(2, cVar2, "2b026266dae8", false ? 1 : 0, (byte) 15));
                    if (d08Var.CK.P()) {
                        bfVar12.CD(1057527085);
                        boolean zL4 = bfVar12.L(cVar2);
                        Object objBV4 = bfVar12.BV();
                        if (zL4 || objBV4 == bsVar) {
                            objBV4 = new e54.cf(cVar2, false, (byte) 25);
                            bfVar12.CQ(objBV4);
                        }
                        gVar = (p69.g) objBV4;
                        bfVar12.Z(false);
                    } else {
                        bfVar12.CD(1057567787);
                        bfVar12.Z(false);
                        gVar = null;
                    }
                    d01.M(list4, czVar2, jVar5, (p69.g) bVar12, b8Var, (p69.g) bVar13, map2, wVarL, null, zK, setJ, jVar6, gVar, list5, gVar10, str15, bfVar12, 0, 0, 256);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case 11:
                PickerSheetDestination.SubfolderSelection subfolderSelection = (PickerSheetDestination.SubfolderSelection) obj11;
                ct2 ct2Var = (ct2) obj4;
                List list6 = (List) obj10;
                ct5 ct5Var = (ct5) obj9;
                String str16 = (String) obj8;
                h14.h3 h3Var = (h14.h3) obj7;
                e6.b8 b8Var2 = (e6.b8) obj5;
                k51.bz bzVar2 = (k51.bz) obj6;
                h14.fw fwVar4 = (h14.fw) obj;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar13, fwVar4, iIntValue12, iIntValue12);
                if (g51.d.J6(mVar13, iF3)) {
                    h9.bf bfVar13 = (h9.bf) mVar13;
                    h9.j.L(bfVar13, subfolderSelection, (p69.j) g51.r.C(bfVar13, bfVar13.L(ct2Var) | bfVar13.N(list6), new com.anthropic.claude.code.remote.bottomsheet.b7(ct2Var, list6)));
                    Object objBV5 = bfVar13.BV();
                    Object obj15 = objBV5;
                    if (objBV5 == bsVar) {
                        p90.b8 b8VarB0 = h9.j.B0(bfVar13);
                        bfVar13.CQ(b8VarB0);
                        obj15 = b8VarB0;
                    }
                    p90.b8 b8Var3 = (p90.b8) obj15;
                    boolean zL5 = bfVar13.L(b8Var3);
                    Object objBV6 = bfVar13.BV();
                    Object obj16 = objBV6;
                    if (zL5 || objBV6 == bsVar) {
                        g36.h hVar = new g36.h(b8Var3);
                        bfVar13.CQ(hVar);
                        obj16 = hVar;
                    }
                    g36.h hVar2 = (g36.h) obj16;
                    g67.bv bvVar = (g67.bv) g17.b.C(g67.bv.class, bfVar13);
                    h9.j.L(bfVar13, subfolderSelection, (p69.j) g51.r.C(bfVar13, bfVar13.N(bvVar) | bfVar13.L(ct2Var) | bfVar13.N(list6) | bfVar13.L(hVar2), new com.anthropic.claude.code.remote.bottomsheet.b8(bvVar, ct2Var, list6, hVar2)));
                    boolean zC = hVar2.C();
                    if (ct5Var instanceof ct3) {
                        z11 = true;
                    } else {
                        z11 = false;
                        if ((ct5Var instanceof ct4) && ((ct4) ct5Var).B.isEmpty()) {
                            z11 = true;
                        }
                    }
                    com.anthropic.claude.code.remote.bottomsheet.bb.C(ct5Var, str16, (p69.g) g51.r.C(bfVar13, bfVar13.N(h3Var) | bfVar13.N(subfolderSelection) | bfVar13.N(list6), new f19.hr(h3Var, subfolderSelection, list6, (byte) 1)), zC, (p69.b) g51.r.C(bfVar13, bfVar13.L(hVar2) | bfVar13.L(ct2Var) | bfVar13.N(list6), new f19.gv(hVar2, ct2Var, list6, (byte) 6)), fwVar4, h01.bm.B9(wVarD, z11, bfVar13, 0), b8Var2, bzVar2, bfVar13, (iF3 << 15) & 458752);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case 12:
                return B(obj, obj2, obj3);
            case 13:
                return C(obj, obj2, obj3);
            case 14:
                return D(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return F(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return G(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return H(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return J(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return K(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return L(obj, obj2, obj3);
            case 21:
                return M(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return N(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return P(obj, obj2, obj3);
            case 24:
                return Q(obj, obj2, obj3);
            case 25:
                return R(obj, obj2, obj3);
            case 26:
                return S(obj, obj2, obj3);
            default:
                b72 b72Var = (b72) obj11;
                k51.fj fjVar = (k51.fj) obj10;
                h9.c6 c6Var4 = (h9.c6) obj9;
                String str17 = (String) obj8;
                String str18 = (String) obj7;
                p69.b bVar14 = (p69.b) obj6;
                p69.b bVar15 = (p69.b) obj5;
                p69.b bVar16 = (p69.b) obj;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                int iG6 = g51.d.G5(mVar14, bVar16, iIntValue13, iIntValue13);
                if (g51.d.J6(mVar14, iG6)) {
                    h9.bf bfVar14 = (h9.bf) mVar14;
                    boolean zN = bfVar14.N(b72Var);
                    Object obj17 = this.CJ;
                    j84.kl.M(true, (p69.b) g51.r.C(bfVar14, zN | bfVar14.N(obj17) | g51.r.D(iG6, 4), new j84.lq(c6Var4, b72Var, obj17, bVar16)), null, fjVar, new bw9(str17, str18, bVar14, bVar15, b72Var, obj17, c6Var4, (byte) 2), bfVar14, 6, 4);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ dk(i47.v vVar, i47.t tVar, String str, p69.j jVar, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4) {
        this.CF = (byte) 21;
        this.CH = vVar;
        this.CJ = tVar;
        this.CK = str;
        this.CL = jVar;
        this.CG = bVar;
        this.CM = bVar2;
        this.CN = bVar3;
        this.CP = bVar4;
    }

    public /* synthetic */ dk(j20.c7 c7Var, List list, h9.c6 c6Var, SettingsAppScreen settingsAppScreen, p69.g gVar, p69.b bVar, j20.c cVar, j20.bh bhVar) {
        this.CF = (byte) 22;
        this.CH = c7Var;
        this.CJ = list;
        this.CK = c6Var;
        this.CL = settingsAppScreen;
        this.CM = gVar;
        this.CG = bVar;
        this.CN = cVar;
        this.CP = bhVar;
    }

    public /* synthetic */ dk(p69.b bVar, bb3 bb3Var, p69.g gVar, p69.b bVar2, List list, p69.b bVar3, p69.b bVar4, p69.g gVar2) {
        this.CF = (byte) 9;
        this.CG = bVar;
        this.CH = bb3Var;
        this.CJ = gVar;
        this.CK = bVar2;
        this.CL = list;
        this.CM = bVar3;
        this.CN = bVar4;
        this.CP = gVar2;
    }

    public /* synthetic */ dk(d64.bk bkVar, d64.cv cvVar, d64.dm dmVar, d64.bg bgVar, d69.fq fqVar, d64.bg bgVar2, d64.b3 b3Var, p69.b bVar) {
        this.CF = (byte) 0;
        this.CH = bkVar;
        this.CJ = cvVar;
        this.CK = dmVar;
        this.CL = bgVar;
        this.CN = fqVar;
        this.CM = bgVar2;
        this.CP = b3Var;
        this.CG = bVar;
    }

    public /* synthetic */ dk(h41.x xVar, List list, f0.d dVar, h0.jh jhVar, p69.b bVar, i9.d dVar2, p69.b bVar2, bg6 bg6Var) {
        this.CF = (byte) 3;
        this.CH = xVar;
        this.CJ = list;
        this.CK = dVar;
        this.CL = jhVar;
        this.CG = bVar;
        this.CM = dVar2;
        this.CN = bVar2;
        this.CP = bg6Var;
    }

    public /* synthetic */ dk(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, p51.d dVar, p69.b bVar) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CG = bVar;
        this.CP = dVar;
    }

    public /* synthetic */ dk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
        this.CG = obj8;
    }

    public /* synthetic */ dk(Object obj, p69.b bVar, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = bVar;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
    }
}
