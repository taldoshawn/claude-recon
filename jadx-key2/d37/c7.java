package d37;

import c70.rf;
import c70.s9;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import d54.bn9;
import d54.n9;
import d54.vb;
import d54.xw;
import d72.nv;
import d72.nx;
import d72.pf;
import d89.lf;
import d89.lg;
import d98.b79;
import d98.b97;
import d98.bb2;
import d98.bg5;
import d98.bg6;
import d98.br7;
import d98.bs7;
import d98.bx3;
import d98.cw9;
import d98.cx4;
import d98.cx6;
import d98.mh;
import d98.mm;
import d98.pd;
import d98.pz;
import d98.tt;
import d98.wp;
import d98.zv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c7 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ c7(p69.m mVar, l04.bb bbVar, h9.c6 c6Var, l04.cp cpVar, k58.b3 b3Var) {
        this.CF = (byte) 15;
        this.CG = mVar;
        this.CH = bbVar;
        this.CL = c6Var;
        this.CJ = cpVar;
        this.CK = b3Var;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:152:0x0484  */
    /* JADX WARN: Code duplicated, block: B:218:0x061f  */
    /* JADX WARN: Code duplicated, block: B:220:0x062a  */
    /* JADX WARN: Code duplicated, block: B:221:0x062f  */
    /* JADX WARN: Code duplicated, block: B:223:0x063b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0641  */
    /* JADX WARN: Code duplicated, block: B:230:0x0655  */
    /* JADX WARN: Code duplicated, block: B:234:0x0661  */
    /* JADX WARN: Code duplicated, block: B:237:0x066f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0689  */
    /* JADX WARN: Code duplicated, block: B:244:0x0694 A[LOOP:3: B:242:0x068e->B:244:0x0694, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x06b0 A[LOOP:4: B:247:0x06a4->B:249:0x06b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x075e  */
    /* JADX WARN: Code duplicated, block: B:310:0x0659 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x069c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x067b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:? A[LOOP:2: B:235:0x0669->B:315:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x06e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x02dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue;
        boolean z;
        vb vbVar;
        List<Overlay> list;
        boolean zIsEmpty;
        ?? DT;
        Iterator itS;
        ListIterator listIterator;
        ListIterator listIterator2;
        int size;
        j4.b6 b6Var;
        h9.c6 c6VarV;
        d89.fc fcVarG;
        boolean zT;
        boolean z8;
        i9.d dVarG;
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        Object obj5 = this.CL;
        Object obj6 = this.CH;
        Object obj7 = this.CG;
        switch (b) {
            case 0:
                i11.g gVar = (i11.g) obj7;
                c68.b1 b1Var = (c68.b1) obj6;
                p69.g gVar2 = (p69.g) obj4;
                h70.x xVar = (h70.x) obj3;
                h9.c6 c6Var = (h9.c6) obj5;
                j08.c cVar = (j08.c) obj;
                String str = (String) obj2;
                String strB39 = cVar.B39();
                if (strB39 == null || !gVar.H(strB39)) {
                    h70.x.Z(xVar, cVar.B38(), strB39, cVar.B40(), null, (g74.b1) ((p69.b) c6Var.getValue()).invoke(), null, null, 104);
                    zBooleanValue = true;
                } else {
                    c68.m.H(b1Var, new c70.s(str, (String) null, 30));
                    ClaudeAppOverlay.UpgradeToProBottomSheet upgradeToProBottomSheet = new ClaudeAppOverlay.UpgradeToProBottomSheet(null, cVar.B38(), strB39, cVar.B40(), 1);
                    upgradeToProBottomSheet.L = p70.q.H(str, "new_chat") ? s9.NEW_CHAT_GREETING : p70.q.H(str, "experience_banner") ? s9.EXPERIENCE : s9.SERVER_ACTION;
                    zBooleanValue = ((Boolean) gVar2.invoke(upgradeToProBottomSheet)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 1:
                g66.bg bgVar = (g66.bg) obj7;
                g21.k kVar = (g21.k) obj6;
                d38.cn cnVar = (d38.cn) obj4;
                d48.x xVar2 = (d48.x) obj3;
                i9.d dVar = (i9.d) obj5;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    boolean zL = bfVar.L(bgVar) | bfVar.N(kVar) | bfVar.N(cnVar);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == bsVar) {
                        objBV = new c72.bg((Object) bgVar, (Object) kVar, (Object) cnVar, (byte) 15);
                        bfVar.CQ(objBV);
                    }
                    b0.c.B(bgVar, (p69.b) objBV, null, null, i9.k.G(393058759, new bn((Object) xVar2, (Object) bgVar, (Object) dVar, (byte) 3), bfVar), bfVar, 24576);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 2:
                m4.dp dpVar = (m4.dp) obj7;
                i9.d dVar2 = (i9.d) obj6;
                h9.dq dqVar = (h9.dq) obj4;
                l04.b6 b6Var2 = (l04.b6) obj3;
                h9.dq dqVar2 = (h9.dq) obj5;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    h9.j.C(m4.cm.W.B(dpVar), dVar2, bfVar2, 0);
                    if (((Boolean) dqVar.getValue()).booleanValue()) {
                        z = ((Boolean) dqVar2.getValue()).booleanValue();
                    }
                    boolean zN = bfVar2.N(b6Var2);
                    Object objBV2 = bfVar2.BV();
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new d54.dv(b6Var2, (byte) 5);
                        bfVar2.CQ(objBV2);
                    }
                    f93.h.B((p69.b) objBV2, z, bfVar2, 0, 0);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 3:
                Destination destination = (Destination) obj7;
                d54.c7 c7Var = (d54.c7) obj6;
                b76.v vVar = (b76.v) obj4;
                d38.gg ggVar = (d38.gg) obj3;
                p69.j jVar = (p69.j) obj5;
                h9.m mVar3 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    xw.Q(destination, c7Var, vVar, ggVar != null ? (n9) ggVar.N : null, jVar, bfVar3, 0);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 4:
                i62.cs csVar = (i62.cs) obj7;
                l04.b6 b6Var3 = (l04.b6) obj4;
                c68.b1 b1Var2 = (c68.b1) obj6;
                bn9 bn9Var = (bn9) obj3;
                k54.bc_ bc_Var = (k54.bc_) obj5;
                String str2 = (String) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                if (!zBooleanValue2 || csVar == null) {
                    vbVar = new vb(bn9Var, bc_Var, str2, (byte) 13);
                    if (zBooleanValue2) {
                        list = ((l04.cp) b6Var3.D.getValue()).D;
                        if (list == null && list.isEmpty()) {
                            c68.m.H(b1Var2, new c70.s("deeplink.upgrade", (String) null, 30));
                            ClaudeAppOverlay.UpgradeToProBottomSheet upgradeToProBottomSheet2 = new ClaudeAppOverlay.UpgradeToProBottomSheet(null, null, null, false, 15);
                            upgradeToProBottomSheet2.L = s9.DEEP_LINK_UPGRADE;
                            b6Var3.J(new l04.dj(upgradeToProBottomSheet2, null, false, null, 14));
                        } else {
                            for (Overlay overlay : list) {
                                if (!(overlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet) || !(overlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend)) {
                                    zIsEmpty = list.isEmpty();
                                    DT = p52.b9.CF;
                                    if (!zIsEmpty) {
                                        listIterator2 = list.listIterator(list.size());
                                        while (true) {
                                            if (!listIterator2.hasPrevious()) {
                                                DT = p52.b2.DT(list);
                                            } else if (((Overlay) listIterator2.previous()).CK()) {
                                                listIterator2.next();
                                                size = list.size() - listIterator2.nextIndex();
                                                if (size != 0) {
                                                    DT = new ArrayList(size);
                                                    while (listIterator2.hasNext()) {
                                                        DT.add(listIterator2.next());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    itS = c68.p.S(DT);
                                    while (true) {
                                        listIterator = ((p52.bm) itS).CG;
                                        if (listIterator.hasPrevious()) {
                                            b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                        }
                                    }
                                }
                            }
                            c68.m.H(b1Var2, new c70.s("deeplink.upgrade", (String) null, 30));
                            ClaudeAppOverlay.UpgradeToProBottomSheet upgradeToProBottomSheet3 = new ClaudeAppOverlay.UpgradeToProBottomSheet(null, null, null, false, 15);
                            upgradeToProBottomSheet3.L = s9.DEEP_LINK_UPGRADE;
                            b6Var3.J(new l04.dj(upgradeToProBottomSheet3, null, false, null, 14));
                        }
                    } else {
                        vbVar.invoke();
                    }
                } else if (csVar.F.N() <= 0) {
                    j4.x xVar3 = csVar.C.CG;
                    if (xVar3.isEmpty()) {
                        vbVar = new vb(bn9Var, bc_Var, str2, (byte) 13);
                        if (zBooleanValue2) {
                            vbVar.invoke();
                        } else {
                            list = ((l04.cp) b6Var3.D.getValue()).D;
                            if (list == null) {
                                do {
                                    if (!(overlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet)) {
                                    }
                                    zIsEmpty = list.isEmpty();
                                    DT = p52.b9.CF;
                                    if (!zIsEmpty) {
                                        listIterator2 = list.listIterator(list.size());
                                        while (true) {
                                            if (!listIterator2.hasPrevious()) {
                                                DT = p52.b2.DT(list);
                                            } else if (((Overlay) listIterator2.previous()).CK()) {
                                                listIterator2.next();
                                                size = list.size() - listIterator2.nextIndex();
                                                if (size != 0) {
                                                    DT = new ArrayList(size);
                                                    while (listIterator2.hasNext()) {
                                                        DT.add(listIterator2.next());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    itS = c68.p.S(DT);
                                    while (true) {
                                        listIterator = ((p52.bm) itS).CG;
                                        if (listIterator.hasPrevious()) {
                                            b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                        }
                                    }
                                } while (!(overlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend));
                                zIsEmpty = list.isEmpty();
                                DT = p52.b9.CF;
                                if (!zIsEmpty) {
                                    listIterator2 = list.listIterator(list.size());
                                    while (true) {
                                        if (!listIterator2.hasPrevious()) {
                                            DT = p52.b2.DT(list);
                                        } else if (((Overlay) listIterator2.previous()).CK()) {
                                            listIterator2.next();
                                            size = list.size() - listIterator2.nextIndex();
                                            if (size != 0) {
                                                DT = new ArrayList(size);
                                                while (listIterator2.hasNext()) {
                                                    DT.add(listIterator2.next());
                                                }
                                            }
                                        }
                                    }
                                }
                                itS = c68.p.S(DT);
                                while (true) {
                                    listIterator = ((p52.bm) itS).CG;
                                    if (listIterator.hasPrevious()) {
                                        b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                    }
                                }
                            } else {
                                do {
                                    if (!(overlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet)) {
                                    }
                                    zIsEmpty = list.isEmpty();
                                    DT = p52.b9.CF;
                                    if (!zIsEmpty) {
                                        listIterator2 = list.listIterator(list.size());
                                        while (true) {
                                            if (!listIterator2.hasPrevious()) {
                                                DT = p52.b2.DT(list);
                                            } else if (((Overlay) listIterator2.previous()).CK()) {
                                                listIterator2.next();
                                                size = list.size() - listIterator2.nextIndex();
                                                if (size != 0) {
                                                    DT = new ArrayList(size);
                                                    while (listIterator2.hasNext()) {
                                                        DT.add(listIterator2.next());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    itS = c68.p.S(DT);
                                    while (true) {
                                        listIterator = ((p52.bm) itS).CG;
                                        if (listIterator.hasPrevious()) {
                                            b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                        }
                                    }
                                } while (!(overlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend));
                                zIsEmpty = list.isEmpty();
                                DT = p52.b9.CF;
                                if (!zIsEmpty) {
                                    listIterator2 = list.listIterator(list.size());
                                    while (true) {
                                        if (!listIterator2.hasPrevious()) {
                                            DT = p52.b2.DT(list);
                                        } else if (((Overlay) listIterator2.previous()).CK()) {
                                            listIterator2.next();
                                            size = list.size() - listIterator2.nextIndex();
                                            if (size != 0) {
                                                DT = new ArrayList(size);
                                                while (listIterator2.hasNext()) {
                                                    DT.add(listIterator2.next());
                                                }
                                            }
                                        }
                                    }
                                }
                                itS = c68.p.S(DT);
                                while (true) {
                                    listIterator = ((p52.bm) itS).CG;
                                    if (listIterator.hasPrevious()) {
                                        b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                    }
                                }
                            }
                        }
                    } else {
                        ListIterator listIterator3 = xVar3.listIterator();
                        do {
                            b6Var = (j4.b6) listIterator3;
                            if (!b6Var.hasNext()) {
                                vbVar = new vb(bn9Var, bc_Var, str2, (byte) 13);
                                if (zBooleanValue2) {
                                    vbVar.invoke();
                                } else {
                                    list = ((l04.cp) b6Var3.D.getValue()).D;
                                    if (list == null) {
                                        do {
                                            if (!(overlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet)) {
                                            }
                                            zIsEmpty = list.isEmpty();
                                            DT = p52.b9.CF;
                                            if (!zIsEmpty) {
                                                listIterator2 = list.listIterator(list.size());
                                                while (true) {
                                                    if (!listIterator2.hasPrevious()) {
                                                        DT = p52.b2.DT(list);
                                                    } else if (((Overlay) listIterator2.previous()).CK()) {
                                                        listIterator2.next();
                                                        size = list.size() - listIterator2.nextIndex();
                                                        if (size != 0) {
                                                            DT = new ArrayList(size);
                                                            while (listIterator2.hasNext()) {
                                                                DT.add(listIterator2.next());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            itS = c68.p.S(DT);
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                                }
                                            }
                                        } while (!(overlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend));
                                        zIsEmpty = list.isEmpty();
                                        DT = p52.b9.CF;
                                        if (!zIsEmpty) {
                                            listIterator2 = list.listIterator(list.size());
                                            while (true) {
                                                if (!listIterator2.hasPrevious()) {
                                                    DT = p52.b2.DT(list);
                                                } else if (((Overlay) listIterator2.previous()).CK()) {
                                                    listIterator2.next();
                                                    size = list.size() - listIterator2.nextIndex();
                                                    if (size != 0) {
                                                        DT = new ArrayList(size);
                                                        while (listIterator2.hasNext()) {
                                                            DT.add(listIterator2.next());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        itS = c68.p.S(DT);
                                        while (true) {
                                            listIterator = ((p52.bm) itS).CG;
                                            if (listIterator.hasPrevious()) {
                                                b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                            }
                                        }
                                    } else {
                                        do {
                                            if (!(overlay instanceof ClaudeAppOverlay.UpgradeToProBottomSheet)) {
                                            }
                                            zIsEmpty = list.isEmpty();
                                            DT = p52.b9.CF;
                                            if (!zIsEmpty) {
                                                listIterator2 = list.listIterator(list.size());
                                                while (true) {
                                                    if (!listIterator2.hasPrevious()) {
                                                        DT = p52.b2.DT(list);
                                                    } else if (((Overlay) listIterator2.previous()).CK()) {
                                                        listIterator2.next();
                                                        size = list.size() - listIterator2.nextIndex();
                                                        if (size != 0) {
                                                            DT = new ArrayList(size);
                                                            while (listIterator2.hasNext()) {
                                                                DT.add(listIterator2.next());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            itS = c68.p.S(DT);
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                                }
                                            }
                                        } while (!(overlay instanceof ClaudeAppOverlay.PlanSheetAtARefusedSend));
                                        zIsEmpty = list.isEmpty();
                                        DT = p52.b9.CF;
                                        if (!zIsEmpty) {
                                            listIterator2 = list.listIterator(list.size());
                                            while (true) {
                                                if (!listIterator2.hasPrevious()) {
                                                    DT = p52.b2.DT(list);
                                                } else if (((Overlay) listIterator2.previous()).CK()) {
                                                    listIterator2.next();
                                                    size = list.size() - listIterator2.nextIndex();
                                                    if (size != 0) {
                                                        DT = new ArrayList(size);
                                                        while (listIterator2.hasNext()) {
                                                            DT.add(listIterator2.next());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        itS = c68.p.S(DT);
                                        while (true) {
                                            listIterator = ((p52.bm) itS).CG;
                                            if (listIterator.hasPrevious()) {
                                                b6Var3.J(new l04.d4((Overlay) listIterator.previous()));
                                            }
                                        }
                                    }
                                }
                            }
                        } while (!(((i62.bs) b6Var.next()) instanceof i62.br));
                    }
                }
                return b2Var;
            case 5:
                h9.c6 c6Var2 = (h9.c6) obj5;
                d44.cp cpVar = (d44.cp) obj3;
                g74.b1 b1Var3 = (g74.b1) obj2;
                boolean z10 = false;
                if (gm.B6((h59.c) obj, (g20.b) obj7, (d6) obj6, (i88.bv) obj4, true) != h59.b.CG) {
                    p90.c7 c7Var2 = (p90.c7) c6Var2.getValue();
                    if (c7Var2 != null) {
                        c7Var2.J(null);
                    }
                    d44.bb bbVarP = cpVar.P(b1Var3);
                    if (bbVarP != null) {
                        cpVar.J(bbVarP, rf.LEFT);
                    }
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 6:
                b79 b79Var = (b79) obj7;
                f04.b0 b0Var = (f04.b0) obj6;
                p69.b bVar = (p69.b) obj4;
                p69.b bVar2 = (p69.b) obj3;
                p69.b bVar3 = (p69.b) obj5;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar4 = (h9.bf) mVar4;
                if (bfVar4.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    Object objBV3 = bfVar4.BV();
                    if (objBV3 == bsVar) {
                        objBV3 = new c72.c3((byte) 16);
                        bfVar4.CQ(objBV3);
                    }
                    p69.b bVar4 = (p69.b) objBV3;
                    Object objBV4 = bfVar4.BV();
                    if (objBV4 == bsVar) {
                        objBV4 = new wp((byte) 11);
                        bfVar4.CQ(objBV4);
                    }
                    p69.b bVar5 = (p69.b) objBV4;
                    Object objBV5 = bfVar4.BV();
                    if (objBV5 == bsVar) {
                        objBV5 = new wp((byte) 12);
                        bfVar4.CQ(objBV5);
                    }
                    b97.C(b79Var, bVar4, bVar5, (p69.b) objBV5, bfVar4, 3504);
                    mm mmVar = b79Var.B;
                    p93.d1 d1VarD = null;
                    if (b0Var != null && (fcVarG = pf.BQ(b0Var).G()) != null) {
                        d1VarD = ((lf) fcVarG).D();
                    }
                    if (d1VarD == null) {
                        bfVar4.CD(-1322894060);
                        bfVar4.Z(false);
                        c6VarV = null;
                    } else {
                        bfVar4.CD(-1151052659);
                        c6VarV = h9.j.V(d1VarD, bfVar4, 0, 3);
                        bfVar4.Z(false);
                    }
                    nx.G(c6VarV != null ? (lg) c6VarV.getValue() : null, mmVar.SB(), bVar, mmVar.TH(), (d98.gc) mmVar.VW.getValue(), bVar2, bVar3, null, null, i9.k.G(765223573, new e86.cl(b79Var, (byte) 24), bfVar4), i9.k.G(286690567, new e86.cl(b79Var, (byte) 25), bfVar4), bfVar4, 805306368, 6);
                } else {
                    bfVar4.C4();
                }
                return b2Var;
            case 7:
                mm mmVar2 = (mm) obj7;
                b79 b79Var2 = (b79) obj6;
                e19.dc dcVar = (e19.dc) obj4;
                h9.c6 c6Var3 = (h9.c6) obj5;
                d98.cs csVar2 = (d98.cs) obj3;
                h9.m mVar5 = (h9.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (bfVar5.C1((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    d98.cv cvVar = mmVar2.B57;
                    cvVar.H.invoke();
                    e21.b0 b0Var2 = (e21.b0) cvVar.W.K.getValue();
                    if (b0Var2 == null || !(mmVar2.P0(true, true) instanceof cw9)) {
                        b0Var2 = null;
                    }
                    if (b0Var2 == null) {
                        bfVar5.CD(623633747);
                        bfVar5.Z(false);
                    } else {
                        bfVar5.CD(623633748);
                        d98.d5 d5Var = b79Var2.N;
                        if (d5Var.F()) {
                            bfVar5.CD(934375289);
                            bfVar5.Z(false);
                            zT = false;
                        } else {
                            bfVar5.CD(1692709084);
                            k61.cp cpVar2 = dcVar.S;
                            f88.g8 g8Var = b0Var2.B;
                            zT = e19.cg.T(b79Var2, cpVar2, new Object[]{new k32.cj(g8Var.B), g8Var.C, Boolean.valueOf(b0Var2.F)}, bfVar5);
                            bfVar5.Z(false);
                        }
                        m06.d dVar3 = mmVar2.B77;
                        boolean zS = d5Var.S();
                        if (!zT) {
                            z8 = d5Var.B();
                        }
                        boolean zL2 = bfVar5.L(c6Var3);
                        Object objBV6 = bfVar5.BV();
                        if (zL2 || objBV6 == bsVar) {
                            objBV6 = new e12.d(c6Var3, (byte) 3);
                            bfVar5.CQ(objBV6);
                        }
                        p69.g gVar3 = (p69.g) objBV6;
                        bfVar5.CD(435781611);
                        e73.g gVarC4 = p6.f.C4(b79Var2, bfVar5);
                        if (bfVar5.Q(e19.c.B) != null) {
                            gVarC4 = null;
                        }
                        bfVar5.Z(false);
                        e21.p.C(b0Var2, dVar3, null, null, zS, z8, gVar3, gVarC4, b0Var2.B.L ? e19.cg.K(b79Var2, csVar2) : null, bfVar5, 0);
                        bfVar5.Z(false);
                    }
                } else {
                    bfVar5.C4();
                }
                return b2Var;
            case 8:
                cx6 cx6Var = (cx6) obj7;
                mm mmVar3 = (mm) obj6;
                d98.d9 d9Var = (d98.d9) obj4;
                b79 b79Var3 = (b79) obj3;
                d98.cs csVar3 = (d98.cs) obj5;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (bfVar6.C1((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    e56.b9 b9VarB38 = ((cx4) cx6Var).B38();
                    e56.bc_ bc_Var2 = mmVar3.QF;
                    mh mhVar = mmVar3.XQ;
                    boolean zD = c78.cf.D(mmVar3.CK.G());
                    boolean zL3 = bfVar6.L(mmVar3);
                    Object objBV7 = bfVar6.BV();
                    if (zL3 || objBV7 == bsVar) {
                        objBV7 = new e19.bm(mmVar3, (byte) 1);
                        bfVar6.CQ(objBV7);
                    }
                    p69.b bVar6 = (p69.b) objBV7;
                    boolean zL4 = bfVar6.L(mmVar3);
                    Object objBV8 = bfVar6.BV();
                    if (zL4 || objBV8 == bsVar) {
                        objBV8 = new e19.bm(mmVar3, (byte) 2);
                        bfVar6.CQ(objBV8);
                    }
                    p69.b bVar7 = (p69.b) objBV8;
                    e56.p pVar = mmVar3.QD;
                    boolean zL5 = bfVar6.L(pVar);
                    Object objBV9 = bfVar6.BV();
                    if (zL5 || objBV9 == bsVar) {
                        objBV9 = new e00.h5(pVar, (byte) 19);
                        bfVar6.CQ(objBV9);
                    }
                    p69.g gVar4 = (p69.g) ((p70.m) objBV9);
                    boolean zL6 = bfVar6.L(d9Var) | bfVar6.N(cx6Var);
                    Object objBV10 = bfVar6.BV();
                    byte b44 = 26;
                    if (zL6 || objBV10 == bsVar) {
                        objBV10 = new e00.fm(d9Var, cx6Var, b44);
                        bfVar6.CQ(objBV10);
                    }
                    p69.b bVar8 = (p69.b) objBV10;
                    p69.b bVar9 = d9Var.BB;
                    boolean zL7 = bfVar6.L(d9Var);
                    Object objBV11 = bfVar6.BV();
                    if (zL7 || objBV11 == bsVar) {
                        objBV11 = new e00.f1(d9Var, (byte) 2);
                        bfVar6.CQ(objBV11);
                    }
                    p69.b bVar10 = (p69.b) objBV11;
                    boolean zB = b79Var3.N.B();
                    boolean zR = pz.R(mmVar3);
                    if (pz.R(mmVar3)) {
                        p51.p pVar2 = pd.B;
                        if (mmVar3.Q0.R() || mmVar3.PZ.H()) {
                            bfVar6.CD(1149532391);
                            dVarG = i9.k.G(2035126691, new bs7(mmVar3, csVar3, b44), bfVar6);
                            bfVar6.Z(false);
                        } else {
                            bfVar6.CD(1149874383);
                            bfVar6.Z(false);
                            dVarG = null;
                        }
                    } else {
                        bfVar6.CD(1149874383);
                        bfVar6.Z(false);
                        dVarG = null;
                    }
                    nv.B5(b9VarB38, bc_Var2, mhVar, zD, bVar6, bVar7, gVar4, bVar8, bVar9, bVar10, zB, null, zR, dVarG, bfVar6, 0, 0, 2048);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 9:
                mm mmVar4 = (mm) obj7;
                l08.j jVar2 = (l08.j) obj6;
                bb2 bb2Var = (bb2) obj4;
                tt ttVar = (tt) obj3;
                c84.cl clVar = (c84.cl) obj;
                c70.cp cpVar3 = (c70.cp) obj2;
                ChatScreenModalBottomSheetDestination.PreviewBlob previewBlobB = com.anthropic.claude.chat.bottomsheet.bp.B(clVar, ((g35.b) ((g35.j) ((h9.c6) obj5).getValue())).C(R.string._0_resource_name_obfuscated_res_0x7f140c17), mmVar4.F3());
                if (previewBlobB != null) {
                    bg6 bg6Var = mmVar4.WM;
                    br7 br7VarBV = zv.BV(clVar);
                    if (br7VarBV == null) {
                        ttVar.invoke(previewBlobB);
                    } else {
                        if (d74.bm.C2(clVar) == h34.w.CH) {
                            br7VarBV = null;
                        }
                        if (br7VarBV != null) {
                            boolean zB38 = clVar.B38();
                            String str3 = (String) bg6Var.B.CM;
                            bg5 bg5Var = bg6Var.G;
                            d73.h hVarG = bx3.G(br7VarBV, str3, zB38, bg5Var.C(true));
                            if (hVarG != null) {
                                g21.k kVar2 = bg5Var.B;
                                d98.dn.C.getClass();
                                if (!g21.p.C(kVar2, d98.dn.R())) {
                                    hVarG = null;
                                }
                                if (hVarG != null) {
                                    if (!k67.fq.BK()) {
                                        com.anthropic.claude.chat.bottomsheet.bp.C(jVar2);
                                    }
                                    d98.dm.R(hVarG, null, cpVar3, bg6Var, bb2Var, previewBlobB, br7VarBV, null, null, false, 896);
                                } else {
                                    ttVar.invoke(previewBlobB);
                                }
                            } else {
                                ttVar.invoke(previewBlobB);
                            }
                        } else {
                            ttVar.invoke(previewBlobB);
                        }
                    }
                }
                return b2Var;
            case 10:
                p69.j jVar3 = (p69.j) obj7;
                String str4 = (String) obj6;
                g98.d dVar4 = (g98.d) obj4;
                j6.w wVar = (j6.w) obj3;
                p69.b bVar11 = (p69.b) obj5;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                h9.bf bfVar7 = (h9.bf) mVar7;
                if (bfVar7.C1((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    String str5 = (String) jVar3.invoke(bfVar7, 0);
                    j6.w wVarC = j6.s.CF;
                    if (str4 != null) {
                        bfVar7.CD(-563015088);
                        boolean zL8 = bfVar7.L(str4);
                        Object objBV12 = bfVar7.BV();
                        if (zL8 || objBV12 == bsVar) {
                            objBV12 = new e93.h(str4, (byte) 5);
                            bfVar7.CQ(objBV12);
                        }
                        wVarC = n1.x.C(wVarC, false, (p69.g) objBV12);
                    } else {
                        bfVar7.CD(-563013214);
                    }
                    bfVar7.Z(false);
                    g86.cb.B(dVar4, str5, wVarC, false, false, null, null, null, wVar, null, null, null, false, null, bVar11, bfVar7, 0, 0, 16120);
                } else {
                    bfVar7.C4();
                }
                return b2Var;
            case 11:
                g53.m mVar8 = (g53.m) obj7;
                g16.b2 b2Var2 = (g16.b2) obj6;
                i9.d dVar5 = (i9.d) obj4;
                h9.c6 c6Var4 = (h9.c6) obj5;
                p69.b bVar12 = (p69.b) obj3;
                h9.m mVar9 = (h9.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                h9.bf bfVar8 = (h9.bf) mVar9;
                if (!bfVar8.C1((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    bfVar8.C4();
                } else if (((Boolean) c6Var4.getValue()).booleanValue()) {
                    bfVar8.CD(-2059401359);
                    bfVar8.Z(false);
                } else {
                    bfVar8.CD(-2059743475);
                    mVar8.R.N();
                    if (mVar8.B.N(g16.t.H, "LoginScope") == b2Var2) {
                        bfVar8.CD(-2059707918);
                        boolean zN2 = bfVar8.N(mVar8) | bfVar8.N(b2Var2) | bfVar8.L(c6Var4);
                        Object objBV13 = bfVar8.BV();
                        if (zN2 || objBV13 == bsVar) {
                            objBV13 = new f15.kf(mVar8, b2Var2, c6Var4, (byte) 8);
                            bfVar8.CQ(objBV13);
                        }
                        dVar5.invoke((p69.b) objBV13, bfVar8, 0);
                        bfVar8.Z(false);
                    } else {
                        bfVar8.CD(-2059485276);
                        g53.f fVar = new g53.f(b2Var2);
                        boolean zL9 = bfVar8.L(bVar12);
                        Object objBV14 = bfVar8.BV();
                        if (zL9 || objBV14 == bsVar) {
                            objBV14 = new e00.jg(bVar12, (byte) 21);
                            bfVar8.CQ(objBV14);
                        }
                        h9.j.L(bfVar8, fVar, (p69.j) objBV14);
                        bfVar8.Z(false);
                    }
                    bfVar8.Z(false);
                }
                return b2Var;
            case 12:
                p69.b bVar13 = (p69.b) obj7;
                String str6 = (String) obj6;
                g82.bz bzVar = (g82.bz) obj4;
                k51.hp hpVar = (k51.hp) obj3;
                p69.b bVar14 = (p69.b) obj5;
                h9.m mVar10 = (h9.m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                h9.bf bfVar9 = (h9.bf) mVar10;
                if (bfVar9.C1((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    g86.r.G(bVar13, i9.k.G(-920395470, new e19.dz((Object) str6, (Object) bzVar, (Object) hpVar, (Object) bVar14, (byte) 12), bfVar9), bfVar9, 48);
                } else {
                    bfVar9.C4();
                }
                return b2Var;
            case 13:
                e4.f2 f2Var = (e4.f2) obj7;
                k1.b2 b2Var3 = (k1.b2) obj6;
                e4.f2 f2Var2 = (e4.f2) obj4;
                p69.j jVar4 = (p69.j) obj3;
                h11.bs bsVar2 = (h11.bs) obj5;
                h9.m mVar11 = (h9.m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                h9.bf bfVar10 = (h9.bf) mVar11;
                if (bfVar10.C1((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    h9.j.D(new h9.cs[]{h11.b1.J.B(f2Var), h11.b1.H.B(b2Var3)}, i9.k.G(144895768, new e19.dz((Object) f2Var2, (Object) jVar4, (Object) bsVar2, (Object) f2Var, (byte) 17), bfVar10), bfVar10, 48);
                } else {
                    bfVar10.C4();
                }
                return b2Var;
            case 14:
                h9.cf cfVar = (h9.cf) obj7;
                h11.bc_ bc_Var3 = (h11.bc_) obj6;
                p69.j jVar5 = (p69.j) obj4;
                h9.cf cfVar2 = (h9.cf) obj3;
                h9.cf cfVar3 = (h9.cf) obj5;
                h9.m mVar12 = (h9.m) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                h9.bf bfVar11 = (h9.bf) mVar12;
                if (bfVar11.C1((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    h11.b1.D(cfVar, i9.k.G(-845276511, new e19.dz((Object) bc_Var3, (Object) jVar5, (Object) cfVar2, (Object) cfVar3, (byte) 16), bfVar11), bfVar11, 54);
                } else {
                    bfVar11.C4();
                }
                return b2Var;
            default:
                p69.m mVar13 = (p69.m) obj7;
                l04.bb bbVar = (l04.bb) obj6;
                h9.c6 c6Var5 = (h9.c6) obj5;
                l04.cp cpVar4 = (l04.cp) obj4;
                k58.b3 b3Var = (k58.b3) obj3;
                h9.m mVar14 = (h9.m) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                h9.bf bfVar12 = (h9.bf) mVar14;
                if (bfVar12.C1((iIntValue12 & 3) != 2, iIntValue12 & 1)) {
                    mVar13.X5(new l04.fk(((l04.fk) c6Var5.getValue()).B), bbVar.C, i9.k.G(-2022728386, new f62.b8((Object) bbVar, (Object) cpVar4, (Object) b3Var, (byte) 11), bfVar12), bfVar12, 384);
                } else {
                    bfVar12.C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ c7(i62.cs csVar, l04.b6 b6Var, c68.b1 b1Var, bn9 bn9Var, k54.bc_ bc_Var) {
        this.CF = (byte) 4;
        this.CG = csVar;
        this.CJ = b6Var;
        this.CH = b1Var;
        this.CK = bn9Var;
        this.CL = bc_Var;
    }

    public /* synthetic */ c7(Object obj, Object obj2, Object obj3, h9.c6 c6Var, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CL = c6Var;
        this.CK = obj4;
    }

    public /* synthetic */ c7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
    }
}
