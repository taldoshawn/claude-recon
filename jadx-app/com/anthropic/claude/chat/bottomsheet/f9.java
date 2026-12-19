package com.anthropic.claude.chat.bottomsheet;

import d37.km;
import d72.nh;
import d72.nt;
import d72.rz;
import d98.bb2;
import d98.gc;
import d98.j4;
import d98.mm;
import e00.g3;
import e00.gt;
import e00.l1;
import e32.k7;
import e92.jc;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f9 {
    public static final void B(mm mmVar, l08.j jVar, bb2 bb2Var, p69.k kVar, p69.b bVar, h9.bf bfVar) {
        List list = (List) mmVar.R6.L2.getValue();
        nt.F(p52.b2.C3(list), mmVar.Q2.K(), mmVar.R7(), bVar, bfVar, 0);
        String strH = e54.d7.H(mmVar, bfVar);
        rz.W(list, gc.CF, (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(jVar) | bfVar.L(bb2Var) | bfVar.L(kVar), new e00.cj((Object) mmVar, (Object) jVar, (Object) bb2Var, (Object) kVar, (byte) 10)), bVar, (p69.g) g51.r.C(bfVar, false, new g3((byte) 12)), null, false, strH, null, null, null, bfVar, 24624, 0, 1888);
    }

    public static final void C(ChatScreenModalBottomSheetDestination.ViewCombinedSources viewCombinedSources, mm mmVar, l08.j jVar, h9.bf bfVar) {
        p69.g gVarF = bq.F(jVar, mmVar, null, bfVar, 0, 4);
        l01.b.D((p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(viewCombinedSources), new f2(mmVar, viewCombinedSources)), bfVar, 0);
        h02.g.B1(viewCombinedSources.B, viewCombinedSources.C, (p69.j) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.L(gVarF), new e00.cc(mmVar, gVarF, (byte) 13)), (p69.g) g51.r.C(bfVar, bfVar.L(mmVar), new j4(mmVar, (byte) 10)), (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 25)), null, bfVar, 0);
    }

    public static final void D(ChatScreenModalBottomSheetDestination.ViewResearchDetails viewResearchDetails, mm mmVar, l08.j jVar, p90.b8 b8Var, h9.bf bfVar) {
        m4.cg cgVar = (m4.cg) bfVar.Q(m4.cm.F);
        p69.g gVarF = bq.F(jVar, mmVar, null, bfVar, 0, 4);
        e65.bq bqVar = (e65.bq) mmVar.W1.C().G.get(new k32.dx(viewResearchDetails.B));
        byte b = 1;
        nh.J(mmVar, bqVar, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new f3(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
        String str = viewResearchDetails.B;
        c91.bg bgVar = bqVar != null ? bqVar.K0 : null;
        boolean zContains = ((Set) mmVar.B48.getValue()).contains(new k32.dx(viewResearchDetails.B));
        String str2 = bqVar != null ? bqVar.K1 : null;
        String str3 = viewResearchDetails.B;
        k26.g gVar = mmVar.NH.B;
        k26.c cVar = gVar instanceof k26.c ? (k26.c) gVar : null;
        dp.D(str, bgVar, zContains, str2, cVar != null ? new km(mmVar, cVar, str3, (byte) 19) : null, gVarF, (p69.g) g51.r.C(bfVar, bfVar.N(cgVar) | bfVar.N(b8Var) | bfVar.L(mmVar), new gt(cgVar, b8Var, mmVar, b)), (p69.j) ((p70.m) g51.r.C(bfVar, bfVar.L(mmVar), new f4(2, mmVar, null, "", "c600896e023c", 1))), (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 24)), bfVar, 0);
    }

    public static final void F(ChatScreenModalBottomSheetDestination.ViewSkillInstructions viewSkillInstructions, mm mmVar, l08.j jVar, h9.bf bfVar) {
        jc jcVar = mmVar.W1;
        e65.bt btVar = (e65.bt) ((LinkedHashMap) jcVar.C().D()).get(viewSkillInstructions.B);
        nh.J(mmVar, btVar, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new f5(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
        if (btVar == null) {
            bfVar.CD(-789381248);
            bfVar.Z(false);
        } else {
            bfVar.CD(-789510983);
            e13.b.C(btVar, viewSkillInstructions.C, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new f6(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
            bfVar.Z(false);
        }
    }

    public static final void G(ChatScreenModalBottomSheetDestination.ViewSources viewSources, mm mmVar, l08.j jVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1738140686);
        int i24 = i & 112;
        byte b = 0;
        p69.g gVarF = bq.F(jVar, mmVar, null, bfVar, ((i >> 6) & 14) | i24, 4);
        jc jcVar = mmVar.W1;
        c85.b bVar2 = (c85.b) jcVar.C().B().get(viewSources.B);
        nh.J(mmVar, bVar2, bVar, bfVar, (i >> 3) & 910);
        if (bVar2 == null) {
            bfVar.Z(false);
            return;
        }
        List listD2 = d98.cz.D2(bVar2, bfVar);
        int i39 = i24 ^ 48;
        boolean z = true;
        if ((i39 <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z = false;
        }
        l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(listD2) | z, new f7(mmVar, listD2)), bfVar, 0);
        String strC2 = h02.g.C2(listD2.size(), bfVar);
        boolean z8 = true;
        if ((i39 <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z8 = false;
        }
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(gVarF) | z8, new l1(mmVar, gVarF, b));
        boolean z10 = true;
        if ((i39 <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z10 = false;
        }
        h02.r.L(strC2, listD2, gVar, (p69.g) g51.r.C(bfVar, z10, new j4(mmVar, (byte) 8)), bVar, null, bfVar, (i << 3) & 57344);
        bfVar.Z(false);
    }

    public static final e00.x H(mm mmVar) {
        return new e00.x(mmVar.S0(), mmVar.QP(), new e00.dz(2, mmVar.BB3, null, "", "e4755b940dc3", 0, (byte) 3), k7.V(mmVar.W6.F()) ? null : new e00.dz(2, mmVar, null, "", "eb2eb4a73d23", 0, (byte) 4));
    }
}
