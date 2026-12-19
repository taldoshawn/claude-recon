package f92;

import c61.db8;
import com.anthropic.claude.conversation.rust.NativeChatCore;
import d54.ss;
import d55.hc;
import d98.nv;
import e92.kl;
import f16.db4;
import f36.wh;
import f41.kp;
import f88.k3;
import f88.k7;
import f88.k9;
import f88.kc;
import f88.t9;
import f88.tb;
import f88.tp;
import f88.tq;
import f88.ts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class cj {
    public final NativeChatCore B;
    public final gm B0;
    public final d0 B1;
    public final ct B2;
    public final gd B3;
    public final dn B4;
    public final bz B5;
    public final d6 B6;
    public final d8 B7;
    public final f3 B8;
    public final c6 B9;
    public final q[] BB;
    public g04.bf BC;
    public String BD;
    public boolean BF;
    public volatile String BG;
    public long BH;
    public int BJ;
    public int BK;
    public boolean BL;
    public boolean BM;
    public final HashMap BN;
    public final HashMap BP;
    public final HashSet BQ;
    public boolean BR;
    public long BS;
    public long BT;
    public long BV;
    public final long BW;
    public Throwable BX;
    public final f62.b6 C;
    public final k26.g D;
    public final f62.n F;
    public final kl G;
    public final f62.h3 H;
    public final boolean J;
    public final boolean K;
    public final Set L;
    public final boolean M;
    public final f62.j N;
    public final p96.f P;
    public final p93.cl Q;
    public gf R;
    public final g04.b2 S;
    public final g6 T;
    public final dt V;
    public final gq W;
    public final fd X;
    public final dp Z;

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    /* JADX WARN: Multi-variable type inference failed */
    public cj(NativeChatCore nativeChatCore, f62.b6 b6Var, k26.g gVar, f62.n nVar, kl klVar, f62.h3 h3Var) {
        boolean z;
        b64.q qVar = (b64.q) klVar.H;
        this.B = nativeChatCore;
        this.C = b6Var;
        this.D = gVar;
        this.F = nVar;
        this.G = klVar;
        this.H = h3Var;
        this.J = f62.c3.G(gVar, nVar);
        if (f62.c3.G(gVar, nVar)) {
            z = true;
        } else {
            z = false;
            if ((gVar instanceof k26.f) && ((k26.f) gVar).B == k26.bk.CF && nVar.equals(f62.x.CH)) {
                z = true;
            }
        }
        this.K = z;
        Set setLK = nVar.LK();
        this.L = setLK;
        this.M = setLK.contains(f62.dp.K0);
        f62.j jVarC = nVar.C();
        this.N = jVarC;
        p96.f fVar = (p96.f) klVar.C;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        p96.f fVarBH = p90.b9.BH(p90.b9.BH(p90.b9.BH(fVar, new p90.d0((p90.c7) fVar.CF.F0(p90.b5.CG))), h3Var.C), new cf(p90.b5.CF, (byte) 0));
        this.P = fVarBH;
        byte b = 1;
        byte b44 = 2;
        this.Q = p93.v.C(0, 64, 2, 1);
        this.S = new g04.b2(h3Var.C, fVarBH, qVar, klVar.B ? new f60.fr(null, false) : f60.ft.CH, new f91.db(this), new c7(this, objArr4 == true ? 1 : 0), jVarC.KX ? new t9() : tb.CH, new c7(this, b), new c8(this, objArr3 == true ? 1 : 0), new c7(this, b44), new c7(this, (byte) 3), cg.CF, new ch(objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0), "hub store", new c7(this, (byte) 4));
        g6 g6Var = new g6(this);
        this.T = g6Var;
        dt dtVar = new dt(this);
        this.V = dtVar;
        gq gqVar = new gq(this);
        this.W = gqVar;
        fd fdVar = new fd(this);
        this.X = fdVar;
        dp dpVar = new dp(this);
        dpVar.CH = p52.bc_.CF;
        this.Z = dpVar;
        gm gmVar = new gm(this);
        this.B0 = gmVar;
        d0 d0Var = new d0(this);
        this.B1 = d0Var;
        ct ctVar = new ct(this);
        this.B2 = ctVar;
        this.B3 = new gd(this);
        dn dnVar = new dn(this);
        this.B4 = dnVar;
        bz bzVar = new bz(this);
        this.B5 = bzVar;
        d6 d6Var = new d6(this);
        this.B6 = d6Var;
        d8 d8Var = new d8(this);
        this.B7 = d8Var;
        f3 f3Var = new f3(this);
        this.B8 = f3Var;
        c6 c6Var = new c6(this);
        this.B9 = c6Var;
        this.BB = new q[]{dtVar, g6Var, fdVar, dpVar, gmVar, dnVar, bzVar, d6Var, d8Var, f3Var, ctVar, d0Var, c6Var, gqVar};
        this.BN = new HashMap();
        this.BP = new HashMap();
        this.BQ = new HashSet();
        this.BW = ((Number) ((nv) qVar.CF).invoke()).longValue() - ((Number) ((nv) qVar.CG).invoke()).longValue();
    }

    public static Object D(Object obj, p69.b bVar, String str) {
        try {
            f75.q qVar = j4.s.C;
            j4.l lVar = (j4.l) qVar.Z();
            if (lVar != null) {
                qVar.BX(null);
            }
            try {
                Object objInvoke = bVar.invoke();
                return lVar != null ? objInvoke : objInvoke;
            } finally {
                if (lVar != null) {
                    j4.s.C.BX(lVar);
                }
            }
        } catch (Exception e) {
            f75.h.L("hub: " + str + " threw", e, p52.v.S("hub_app_answer_threw"));
            return obj;
        }
    }

    public static /* synthetic */ Object F(cj cjVar, Object obj, p69.b bVar) {
        cjVar.getClass();
        return D(obj, bVar, "asking the app");
    }

    public static void H(g04.bd bdVar) {
        f60.b1.F(p52.v.S(bdVar));
    }

    public final void B(b bVar) {
        g04.bf bfVar = this.BC;
        if (bfVar != null) {
            bfVar.D(bVar);
        } else {
            p70.q.M("transaction");
            throw null;
        }
    }

    public final void C(f60.f6 f6Var) {
        B(new b6(this, f6Var, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003e  */
    public final void G() {
        boolean z;
        HashSet hashSet = this.BQ;
        boolean zIsEmpty = hashSet.isEmpty();
        HashMap map = this.BN;
        if (!zIsEmpty) {
            Set setKeySet = map.keySet();
            setKeySet.getClass();
            hashSet.retainAll(setKeySet);
        }
        J().G.setValue(Integer.valueOf(hashSet.size()));
        gf gfVarJ = J();
        if (!map.containsKey(Long.valueOf(this.BS))) {
            z = this.B2.K0;
        }
        gfVarJ.H.setValue(Boolean.valueOf(z));
        J().F.setValue(Integer.valueOf(this.BP.size() + this.B6.B1()));
    }

    public final gf J() {
        gf gfVar = this.R;
        if (gfVar != null) {
            return gfVar;
        }
        p70.q.M("state");
        throw null;
    }

    public final g04.b3 K() {
        g04.bf bfVar = this.BC;
        if (bfVar != null) {
            bfVar.B();
            return bfVar.F;
        }
        p70.q.M("transaction");
        throw null;
    }

    public final void L(p69.b bVar) {
        this.S.C(new wh(bVar, (byte) 9));
    }

    public final void M(s sVar) {
        byte b = sVar.B;
        long j = this.BH;
        NativeChatCore nativeChatCore = this.B;
        dn dnVar = this.B4;
        if (j == 0) {
            bm bmVar = new bm();
            cj cjVar = (cj) dnVar.CF;
            k26.g gVar = cjVar.D;
            f62.n nVar = cjVar.F;
            String strB3 = k26.h.B3(gVar);
            f62.b6 b6Var = cjVar.C;
            String strD = g30.g.D(b6Var.D.CG);
            boolean z = b6Var.K;
            f62.h3 h3Var = cjVar.H;
            boolean zBooleanValue = ((Boolean) h3Var.B9.invoke()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) h3Var.BB.invoke()).booleanValue();
            boolean zBooleanValue3 = Boolean.FALSE.booleanValue();
            Set set = cjVar.L;
            boolean z8 = cjVar.B7.CL != null;
            int[] iArr = g.B;
            f11.f fVar = h3Var.BN;
            bm bmVar2 = new bm();
            int[] iArr2 = g.B;
            for (int i = 0; i < 19; i++) {
                g.B(bmVar2, iArr2[i], false, 6);
            }
            for (p51.k kVar : g.D) {
                g.B(bmVar2, ((Number) kVar.CG).intValue(), set.contains((f62.dp) kVar.CF), 4);
            }
            if (set.contains(f62.dp.JX)) {
                bmVar2.P(1416L);
                bmVar2.P(2L);
            }
            g.B(bmVar2, 58, z8, 4);
            g.B(bmVar2, 10, ((Boolean) fVar.invoke()).booleanValue(), 4);
            g.B(bmVar2, 171, ((Boolean) fVar.invoke()).booleanValue(), 4);
            g.B(bmVar2, 25, Boolean.FALSE.booleanValue(), 4);
            g.B(bmVar2, 24, ((Boolean) h3Var.BP.invoke()).booleanValue(), 4);
            g.B(bmVar2, 46, false, 2);
            byte[] bArrL = bmVar2.L();
            Set set2 = (Set) dnVar.K1.getValue();
            boolean zBooleanValue4 = ((Boolean) dnVar.K2.getValue()).booleanValue();
            bm bmVar3 = new bm();
            if (cjVar.K) {
                int[] iArr3 = g.C;
                for (int i24 = 0; i24 < 9; i24++) {
                    g.B(bmVar3, iArr3[i24], false, 6);
                }
                for (p51.k kVar2 : g.F) {
                    g.B(bmVar3, ((Number) kVar2.CG).intValue(), set2.contains((k16.s) kVar2.CF), 4);
                }
                Set set3 = (Set) D(p52.bc_.CF, h3Var.C4, "asking the app");
                for (p51.k kVar3 : g.G) {
                    k16.s sVar2 = (k16.s) kVar3.CF;
                    g.B(bmVar3, ((Number) kVar3.CG).intValue(), set2.contains(sVar2) && set3.contains(sVar2), 4);
                }
                Boolean bool = Boolean.FALSE;
                g.B(bmVar3, 63, ((Boolean) D(bool, h3Var.BW, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 227, ((Boolean) D(bool, h3Var.B8, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 35, zBooleanValue4, 4);
                g.B(bmVar3, 92, zBooleanValue4, 4);
                g.B(bmVar3, 76, ((Boolean) D(bool, h3Var.C0, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 89, ((Boolean) D(bool, h3Var.C1, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 81, h3Var.P, 4);
                g.B(bmVar3, 52, ((Boolean) D(bool, h3Var.BZ, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 160, ((Boolean) D(bool, h3Var.B7, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 104, ((Boolean) D(bool, h3Var.C2, "asking the app")).booleanValue(), 4);
                g.B(bmVar3, 246, ((Boolean) D(bool, h3Var.C3, "asking the app")).booleanValue(), 4);
            }
            byte[] bArrCT = p52.t.CT(bArrL, bmVar3.L());
            int i39 = !cjVar.G.B ? 1 : 0;
            String str = dnVar.CK;
            boolean zJW = nVar.JW();
            boolean zJS = nVar.JS();
            bmVar.H(strB3);
            bmVar.H(strD);
            m.D(bmVar, cjVar);
            bmVar.H("android");
            bmVar.M(z ? 1 : 0);
            bmVar.M(zBooleanValue ? 1 : 0);
            bmVar.M(zBooleanValue2 ? 1 : 0);
            bmVar.M(zBooleanValue3 ? 1 : 0);
            bmVar.C(bArrCT);
            bmVar.M(i39);
            bmVar.H(str);
            bmVar.D(1L);
            bmVar.M(zJW ? 1 : 0);
            bmVar.M(zJS ? 1 : 0);
            long jOpen = nativeChatCore.open(bmVar.L());
            this.BH = jOpen;
            p90.b9.B5(this.P.CF).BM(new d03.b((Object) this, jOpen, (byte) 8));
            for (q qVar : this.BB) {
                qVar.Q();
            }
        }
        if (this.BM) {
            this.BM = false;
            M(new s(25L, 120, m.B));
        }
        if (b == 9 || b == 12) {
            dnVar.V(null);
        }
        if (b == 8) {
            this.BL = true;
        }
        boolean z10 = this.BF;
        this.BF = b == 0;
        this.BR = b == 14;
        bl blVar = new bl(nativeChatCore.step(this.BH, b, sVar.C, K().F + this.BW, sVar.D));
        while (true) {
            try {
                if (blVar.C == blVar.B.length) {
                    this.T.W();
                    this.BF = z10;
                    return;
                }
                int iP = blVar.P();
                if (iP == 100 || iP == 154 || iP == 170 || iP == 200) {
                    iP = (iP << 8) | blVar.P();
                }
                N(blVar, iP);
            } catch (Throwable th) {
                this.BF = z10;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [f92.g6, f92.q] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.ArrayList] */
    public final void N(bl blVar, int i) {
        int iNextIndex;
        tp tpVarB;
        k7 k7Var;
        Long l;
        String str;
        ds dsVar;
        g6 g6Var = this.T;
        l88.cr crVar = g6Var.CK;
        db4 db4Var = g6Var.CJ;
        ?? arrayList = p52.b9.CF;
        ?? r11 = (g6) crVar.CG;
        int i24 = 0;
        if (i == 8) {
            int iD = blVar.D();
            if (iD != 0) {
                arrayList = new ArrayList(iD);
                do {
                    arrayList.add(new bq(blVar.D(), t.V(blVar)));
                    iD--;
                } while (iD > 0);
            }
            br brVarDV = crVar.DV((String) crVar.CK);
            if (brVarDV != null) {
                ArrayList arrayList2 = brVarDV.C;
                for (bq bqVar : arrayList) {
                    f88.v vVar = (f88.v) p52.b2.C4(arrayList2, bqVar.B);
                    if (vVar != null) {
                        e98.bk bkVar = bqVar.C;
                        f88.z zVar = f.B;
                        f88.bc_ bc_Var = vVar.B;
                        f88.v vVar2 = new f88.v(f88.bc_.B(bc_Var, null, 0, f.C((f88.bb) bkVar.CF, bc_Var.F), false, false, 119), (f88.bd) bkVar.CG);
                        arrayList2.set(bqVar.B, vVar2);
                        r11.T(vVar2);
                    }
                }
                return;
            }
            return;
        }
        int i39 = 0;
        boolean z = false;
        if (i == 9) {
            c84.g3 g3VarC2 = t.C2(blVar);
            br brVarDV2 = crVar.DV((String) crVar.CK);
            if (brVarDV2 != null) {
                k3 k3VarB = k3.B(brVarDV2.B, null, null, null, 0, true, g3VarC2, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -81, Integer.MAX_VALUE);
                if (!k3VarB.equals(brVarDV2.B)) {
                    brVarDV2.B = k3VarB;
                    r11.B0(k3VarB, brVarDV2.F);
                }
                crVar.Z(brVarDV2, new f53.cz(i24, brVarDV2, z ? 1 : 0, "", "6371dbec6982", 1, (byte) 20));
                String str2 = k3VarB.B;
                f88.f7 f7Var = ((gf) r11.CG).B.G;
                p83.j jVarB = f7Var.B(str2);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : jVarB) {
                    if (((kc) obj).B().H) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                int size = arrayList3.size();
                while (i39 < size) {
                    Object obj2 = arrayList3.get(i39);
                    i39++;
                    kc kcVar = (kc) obj2;
                    arrayList4.add(new f88.v(f88.bc_.B(kcVar.B(), null, 0, null, false, false, 95), kcVar.C()));
                }
                f7Var.Q(arrayList4);
                return;
            }
            return;
        }
        if (i == 11) {
            int iG = (int) blVar.G();
            br brVarDV3 = crVar.DV((String) crVar.CK);
            if (brVarDV3 != null) {
                crVar.Z(brVarDV3, new d38.bl((Object) brVarDV3, iG, (byte) 22));
                return;
            }
            return;
        }
        byte b = 1;
        ?? r15 = 0;
        boolean z8 = false;
        switch (i) {
            case 1:
                crVar.CS(blVar.L());
                break;
            case 2:
                crVar.CS(blVar.L());
                break;
            case 3:
                String strL = blVar.L();
                br brVarDV4 = crVar.DV((String) crVar.CK);
                if (brVarDV4 != null) {
                    ArrayList arrayList5 = brVarDV4.C;
                    ListIterator listIterator = arrayList5.listIterator(arrayList5.size());
                    while (true) {
                        iNextIndex = -1;
                        if (listIterator.hasPrevious()) {
                            if (((f88.v) listIterator.previous()).B.F instanceof f88.b0) {
                                iNextIndex = listIterator.nextIndex();
                            }
                        }
                    }
                    f88.v vVar3 = (f88.v) p52.b2.C4(arrayList5, iNextIndex);
                    if (vVar3 != null) {
                        f88.bc_ bc_Var2 = vVar3.B;
                        f88.bd bdVar = vVar3.C;
                        f88.v vVar4 = new f88.v(bc_Var2, f88.bd.B(bdVar, null, 0, null, null, ((p84.b) bdVar.G).add((Object) new c89.ds(strL)), 15));
                        arrayList5.set(iNextIndex, vVar4);
                        r11.T(vVar4);
                    }
                }
                break;
            case 4:
                c85.b bVarJ = t.J(blVar);
                br brVarDV5 = crVar.DV((String) crVar.CK);
                if (brVarDV5 != null) {
                    ArrayList arrayList6 = brVarDV5.C;
                    int iR = p52.v.R(arrayList6);
                    f88.v vVar5 = (f88.v) p52.b2.C4(arrayList6, iR);
                    if (vVar5 != null) {
                        f88.bc_ bc_Var3 = vVar5.B;
                        f88.bd bdVar2 = vVar5.C;
                        f88.v vVar6 = new f88.v(bc_Var3, f88.bd.B(bdVar2, null, 0, ((p84.b) bdVar2.D).add((Object) bVarJ), null, null, 27));
                        arrayList6.set(iR, vVar6);
                        r11.T(vVar6);
                    }
                }
                break;
            case 5:
                String strL2 = blVar.L();
                Integer numH = blVar.H();
                br brVarDV6 = crVar.DV((String) crVar.CK);
                if (brVarDV6 != null) {
                    ArrayList arrayList7 = brVarDV6.C;
                    int iR2 = p52.v.R(arrayList7);
                    f88.v vVar7 = (f88.v) p52.b2.C4(arrayList7, iR2);
                    if (vVar7 != null) {
                        f88.bd bdVar3 = vVar7.C;
                        f88.bc_ bc_Var4 = vVar7.B;
                        Iterator it = ((p84.b) bdVar3.D).iterator();
                        int i100 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                c85.b bVar = (c85.b) it.next();
                                String str3 = bVar.B;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                if (!str3.equals(strL2) || bVar.H != null) {
                                    i100++;
                                }
                            } else {
                                i100 = -1;
                            }
                        }
                        f88.bd bdVarB = null;
                        if (i100 >= 0) {
                            p83.j jVar = bdVar3.D;
                            bdVarB = f88.bd.B(bdVar3, null, 0, ((p84.b) jVar).set(i100, (Object) c85.b.B((c85.b) jVar.get(i100), null, numH, 479)), null, null, 27);
                        }
                        if (bdVarB != null) {
                            f88.v vVar8 = new f88.v(bc_Var4, bdVarB);
                            arrayList7.set(iR2, vVar8);
                            r11.T(vVar8);
                        }
                    }
                }
                break;
            case 6:
                f88.v vVarS = t.S(blVar, (String) crVar.CK);
                br brVarDV7 = crVar.DV((String) crVar.CK);
                if (brVarDV7 != null && brVarDV7.C.add(vVarS) && m.P(vVarS)) {
                    r11.T(vVarS);
                    break;
                }
                break;
            default:
                switch (i) {
                    case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                        int iD2 = blVar.D();
                        if (iD2 != 0) {
                            arrayList = new ArrayList(iD2);
                            do {
                                arrayList.add(new p52.bf(blVar.D(), t.F(blVar)));
                                iD2--;
                            } while (iD2 > 0);
                        }
                        br brVarDV8 = crVar.DV((String) crVar.CK);
                        if (brVarDV8 != null) {
                            crVar.Z(brVarDV8, new f91.bv(brVarDV8, arrayList, (byte) 9));
                        } else {
                            p99.d.Q("Required value was null.");
                        }
                        break;
                    case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                        crVar.CK = blVar.L();
                        break;
                    case 21:
                        crVar.DV((String) crVar.CK);
                        ((HashMap) crVar.CJ).remove((String) crVar.CK);
                        String str4 = (String) crVar.CK;
                        br brVarDG = crVar.DG(blVar, (HashMap) crVar.CJ);
                        crVar.D5(brVarDG);
                        boolean z10 = r11.Z(str4) != null;
                        if (z10) {
                            r11.B1(p52.v.S(new k32.d5(str4)));
                        }
                        r11.B2(brVarDG);
                        r11.W();
                        if (!z10) {
                            ((gf) r11.CG).B.G.J(p52.v.B1(new k32.d5(str4)));
                        }
                        gm gmVar = ((cj) r11.CF).B0;
                        k3 k3Var = brVarDG.B;
                        gf gfVar = (gf) gmVar.CG;
                        g04.f fVar = gfVar.B;
                        f88.ch chVarD8 = fVar.D8();
                        String str5 = k3Var.B;
                        gfVar.F7(chVarD8.F(str4, str5));
                        gk gkVar = gmVar.CH;
                        if (gkVar != null) {
                            if (!p70.q.H(gkVar.B, str4)) {
                                gkVar = null;
                            }
                            if (gkVar != null) {
                                gmVar.CH = new gk(str5, gkVar.C);
                            }
                        }
                        if (k3Var.D == c84.d0.CF) {
                            f89.p.BS(gfVar, str5, str4);
                        } else {
                            ss.B0(str4, gmVar.K5);
                        }
                        for (Map.Entry entry : fVar.BC().entrySet()) {
                            String str6 = ((k32.d5) entry.getKey()).B;
                            tp tpVar = (tp) entry.getValue();
                            ts tsVar = tpVar.B;
                            tq tqVar = tsVar instanceof tq ? (tq) tsVar : null;
                            if (!tpVar.J()) {
                                String str7 = null;
                                if (tqVar != null && (k7Var = tqVar.B) != null) {
                                    str7 = k7Var.JX;
                                }
                                if (str7 != null ? str7.equals(str4) : false) {
                                    k7 k7VarB38 = k7.B38(tqVar.B, k3Var.B, null, 0, r15, 0, null, 0, 2147483646);
                                    r15 = 0;
                                    tpVarB = tp.B(tpVar, tq.C(tqVar, k7VarB38, 0L, 0L, 0L, null, false, 126), null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -2, 65535);
                                } else if (p70.q.H(tpVar.C, str4)) {
                                    String str8 = k3Var.B;
                                    String str9 = tpVar.D;
                                    k32.d5 d5Var = str9 != null ? new k32.d5(str9) : null;
                                    String str10 = d5Var != null ? d5Var.B : null;
                                    if (str10 != null ? str10.equals(str4) : false) {
                                        d5Var = null;
                                    }
                                    tpVarB = tp.B(tpVar, null, str8, d5Var != null ? d5Var.B : null, r15, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -7, 65535);
                                    r15 = r15;
                                }
                                gfVar.B3(fVar.BC().BB(new k32.d5(str6), tpVarB));
                            }
                        }
                        break;
                    default:
                        switch (i) {
                            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                                br brVarDG2 = crVar.DG(blVar, (HashMap) crVar.CJ);
                                crVar.D5(brVarDG2);
                                r11.B2(brVarDG2);
                                break;
                            case 24:
                                br brVarB4 = t.B4(blVar, db4Var);
                                crVar.D5(brVarB4);
                                r11.B2(brVarB4);
                                break;
                            case 25:
                                int iD3 = blVar.D();
                                if (iD3 != 0) {
                                    arrayList = new ArrayList(iD3);
                                    do {
                                        arrayList.add(new k32.d5(blVar.L()));
                                        iD3--;
                                    } while (iD3 > 0);
                                }
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    String str11 = ((k32.d5) it2.next()).B;
                                    ((HashMap) crVar.CJ).remove(str11);
                                    ((HashMap) crVar.CL).remove(str11);
                                }
                                r11.B1(arrayList);
                                break;
                            default:
                                byte b44 = 10;
                                switch (i) {
                                    case 40:
                                        br brVarDV9 = crVar.DV((String) crVar.CK);
                                        if (brVarDV9 == null) {
                                            t.BP(blVar, null, (String) crVar.CK);
                                        } else {
                                            crVar.Z(brVarDV9, new f91.bv(blVar, brVarDV9, (byte) 8));
                                        }
                                        break;
                                    case 41:
                                        br brVarDV10 = crVar.DV((String) crVar.CK);
                                        db4 db4Var2 = (db4) crVar.CH;
                                        long jLongValue = 0;
                                        if (brVarDV10 != null && (l = brVarDV10.B.K) != null) {
                                            jLongValue = l.longValue();
                                        }
                                        String str12 = (String) crVar.CK;
                                        boolean zB = blVar.B();
                                        Long lJ = blVar.J();
                                        if (lJ != null) {
                                            jLongValue = lJ.longValue();
                                        }
                                        k3 k3VarBQ = t.BQ(blVar, db4Var2, str12, jLongValue);
                                        int iD4 = blVar.D();
                                        if (iD4 != 0) {
                                            arrayList = new ArrayList(iD4);
                                            do {
                                                arrayList.add(new p52.bf(blVar.D(), t.F(blVar)));
                                                iD4--;
                                            } while (iD4 > 0);
                                        }
                                        l79.k kVar = new l79.k(zB, (Object) k3VarBQ, (Object) arrayList, (byte) 12);
                                        if (brVarDV10 != null) {
                                            crVar.Z(brVarDV10, new f91.bv(brVarDV10, kVar, b44));
                                        }
                                        break;
                                    case 42:
                                        int iD5 = blVar.D();
                                        if (iD5 != 0) {
                                            arrayList = new ArrayList(iD5);
                                            do {
                                                arrayList.add(blVar.L());
                                                iD5--;
                                            } while (iD5 > 0);
                                        }
                                        HashMap map = (HashMap) crVar.CJ;
                                        ArrayList arrayList8 = new ArrayList(p52.b3.B5(arrayList, 10));
                                        Iterator it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            arrayList8.add((br) p52.bk.B9(map, (String) it3.next()));
                                        }
                                        crVar.CM = arrayList8;
                                        break;
                                    default:
                                        g6Var.W();
                                        if (!t.C8(blVar, i, this, this.BX) && !t.CC(blVar, i, this.B7) && !t.CJ(blVar, i, this.B0, this.BX) && !t.CD(blVar, i, this.B4)) {
                                            g6 g6Var2 = this.T;
                                            db4 db4Var3 = g6Var2.CJ;
                                            if (i == 57) {
                                                int iD6 = blVar.D();
                                                ?? arrayList9 = arrayList;
                                                if (iD6 != 0) {
                                                    arrayList9 = new ArrayList(iD6);
                                                    do {
                                                        arrayList9.add(new k32.d5(blVar.L()));
                                                        iD6--;
                                                    } while (iD6 > 0);
                                                }
                                                int iD7 = blVar.D();
                                                ?? arrayList10 = arrayList;
                                                if (iD7 != 0) {
                                                    arrayList10 = new ArrayList(iD7);
                                                    do {
                                                        arrayList10.add(new k32.d5(blVar.L()));
                                                        iD7--;
                                                    } while (iD7 > 0);
                                                }
                                                int iD8 = blVar.D();
                                                if (iD8 != 0) {
                                                    arrayList = new ArrayList(iD8);
                                                    do {
                                                        arrayList.add(t.B4(blVar, db4Var3));
                                                        iD8--;
                                                    } while (iD8 > 0);
                                                }
                                                boolean zB2 = blVar.B();
                                                gf gfVar2 = (gf) g6Var2.CG;
                                                LinkedHashMap linkedHashMap = g6Var2.CN;
                                                Iterator it4 = arrayList9.iterator();
                                                while (it4.hasNext()) {
                                                    linkedHashMap.remove(new k32.d5(((k32.d5) it4.next()).B));
                                                }
                                                for (Object obj3 : arrayList) {
                                                    linkedHashMap.put(new k32.d5(((br) obj3).B.B), obj3);
                                                }
                                                if (!zB2) {
                                                    gfVar2.B.G.J(p52.b2.DZ(arrayList10));
                                                    Iterator it5 = arrayList.iterator();
                                                    while (it5.hasNext()) {
                                                        g6Var2.B5((br) it5.next());
                                                    }
                                                    f88.dx dxVarC1 = gfVar2.B.C1();
                                                    String str13 = null;
                                                    if (dxVarC1 != null && (str = dxVarC1.C) != null) {
                                                        k32.d5 d5Var2 = new k32.d5(str);
                                                        if (gfVar2.Z() != null) {
                                                            d5Var2 = null;
                                                        }
                                                        if (d5Var2 != null) {
                                                            str13 = d5Var2.B;
                                                        }
                                                    }
                                                    String str14 = null;
                                                    if (str13 != null) {
                                                        str14 = str13;
                                                        for (br brVar : arrayList) {
                                                            String str15 = brVar.B.C;
                                                            if (str15 != null ? str15.equals(str14) : false) {
                                                                str14 = brVar.B.B;
                                                            }
                                                        }
                                                    }
                                                    ArrayList arrayList11 = new ArrayList(p52.b3.B5(arrayList, 10));
                                                    Iterator it6 = arrayList.iterator();
                                                    while (it6.hasNext()) {
                                                        arrayList11.add(((br) it6.next()).B);
                                                    }
                                                    k32.d5 d5Var3 = str14 != null ? new k32.d5(str14) : null;
                                                    String str16 = d5Var3 != null ? d5Var3.B : null;
                                                    boolean zEquals = false;
                                                    if (str16 == null) {
                                                        if (str13 == null) {
                                                            zEquals = true;
                                                        }
                                                    } else if (str13 != null) {
                                                        zEquals = str16.equals(str13);
                                                    }
                                                    if (zEquals) {
                                                        d5Var3 = null;
                                                    }
                                                    f04.f0.BL(gfVar2, arrayList11, arrayList10, d5Var3 != null ? d5Var3.B : null);
                                                }
                                                break;
                                            } else if (i == 25601) {
                                                ((cj) g6Var2.CF).P("signalled", new hc(blVar.C(), (byte) 20));
                                                break;
                                            } else {
                                                fd fdVar = this.X;
                                                HashMap map2 = fdVar.CL;
                                                if (i == 27) {
                                                    int iD9 = blVar.D();
                                                    if (iD9 != 0) {
                                                        arrayList = new ArrayList(iD9);
                                                        do {
                                                            arrayList.add(new bj(blVar.L(), blVar.B() ? new bd(blVar.L(), t.B4(blVar, db4Var3), blVar.H(), blVar.K(), blVar.B(), blVar.B(), blVar.B() ? Boolean.valueOf(blVar.B()) : null, blVar.B(), blVar.B(), blVar.B()) : null));
                                                            iD9--;
                                                        } while (iD9 > 0);
                                                    }
                                                    HashSet hashSet = new HashSet();
                                                    Iterator it7 = arrayList.iterator();
                                                    while (it7.hasNext()) {
                                                        ss.B0(((bj) it7.next()).B, hashSet);
                                                    }
                                                    fdVar.CK = hashSet;
                                                    ArrayList arrayList12 = new ArrayList();
                                                    Iterator it8 = arrayList.iterator();
                                                    while (it8.hasNext()) {
                                                        bd bdVar4 = ((bj) it8.next()).C;
                                                        if (bdVar4 != null) {
                                                            arrayList12.add(bdVar4);
                                                        }
                                                    }
                                                    List list = fdVar.CH;
                                                    ArrayList arrayList13 = new ArrayList();
                                                    for (Object obj4 : list) {
                                                        bd bdVar5 = (bd) obj4;
                                                        if (map2.containsKey(new k32.d5(bdVar5.B))) {
                                                            if (!ss.B8(bdVar5.B, fdVar.CK)) {
                                                                arrayList13.add(obj4);
                                                            }
                                                        }
                                                    }
                                                    fdVar.CH = p52.b2.CZ(arrayList12, arrayList13);
                                                    break;
                                                } else if (i == 138) {
                                                    String strL3 = blVar.L();
                                                    boolean zB3 = blVar.B();
                                                    boolean zB4 = blVar.B();
                                                    if (zB3) {
                                                        ss.Z(strL3, fdVar.CM);
                                                    }
                                                    boolean z11 = false;
                                                    if (fdVar.JZ.remove(new k32.d5(strL3)) && !fdVar.CP.contains(strL3)) {
                                                        z11 = true;
                                                    }
                                                    fdVar.CP = p52.bs.B5(fdVar.CP, strL3);
                                                    p69.g gVar = (p69.g) map2.remove(new k32.d5(strL3));
                                                    if (gVar != null) {
                                                        gVar.invoke(Boolean.valueOf(zB3));
                                                    } else {
                                                        gVar = null;
                                                    }
                                                    if (gVar != null) {
                                                        List list2 = fdVar.CH;
                                                        ArrayList arrayList14 = new ArrayList();
                                                        for (Object obj5 : list2) {
                                                            bd bdVar6 = (bd) obj5;
                                                            if (ss.B8(bdVar6.B, fdVar.CK) || map2.containsKey(new k32.d5(bdVar6.B))) {
                                                                arrayList14.add(obj5);
                                                            }
                                                        }
                                                        fdVar.CH = arrayList14;
                                                    }
                                                    if (zB4 && gVar == null && z11) {
                                                        ((cj) fdVar.CF).C(new f60.dt(strL3));
                                                        break;
                                                    }
                                                } else if (i == 58) {
                                                    gf gfVar3 = (gf) fdVar.CG;
                                                    p83.l lVarBC = gfVar3.B.BC();
                                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                    for (Map.Entry entry2 : lVarBC.entrySet()) {
                                                        tp tpVar2 = (tp) entry2.getValue();
                                                        if (!tpVar2.J() && tpVar2.BG > 0) {
                                                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                                        }
                                                    }
                                                    Iterator it9 = linkedHashMap2.keySet().iterator();
                                                    while (it9.hasNext()) {
                                                        g04.b8.X(gfVar3, ((k32.d5) it9.next()).B);
                                                    }
                                                    break;
                                                } else if (i == 59) {
                                                    int iP = blVar.P();
                                                    int i101 = 1;
                                                    if (iP != 0) {
                                                        i101 = 3;
                                                        if (iP == 1) {
                                                            i101 = 2;
                                                        }
                                                    }
                                                    fdVar.K0 = i101;
                                                    break;
                                                } else if (!t.C7(blVar, i, this.B5, this.BX) && !t.C9(blVar, i, this.B2)) {
                                                    gd gdVar = this.B3;
                                                    switch (i) {
                                                        case 51204:
                                                            long jQ = blVar.Q();
                                                            String strL4 = blVar.L();
                                                            boolean zB5 = blVar.B();
                                                            int iD10 = blVar.D();
                                                            if (iD10 != 0) {
                                                                arrayList = new ArrayList(iD10);
                                                                do {
                                                                    arrayList.add(new bc_(blVar.L(), blVar.L(), blVar.C(), blVar.C(), blVar.C()));
                                                                    iD10--;
                                                                } while (iD10 > 0);
                                                            }
                                                            b05.dl dlVar = new b05.dl();
                                                            dlVar.B = jQ;
                                                            dlVar.D = strL4;
                                                            dlVar.C = zB5;
                                                            dlVar.F = arrayList;
                                                            cj cjVar = gdVar.B;
                                                            kp kpVar = new kp(gdVar, dlVar, (byte) 25);
                                                            cjVar.BQ.add(Long.valueOf(jQ));
                                                            cjVar.BN.put(Long.valueOf(jQ), p90.b9.BF(cjVar.P, null, 1, kpVar, 1));
                                                            break;
                                                        case 51205:
                                                            p90.b9.BF(gdVar.B.P, null, 0, new f52.b0((Object) gdVar, (Object) blVar.L(), (byte) 29), 3);
                                                            break;
                                                        case 51206:
                                                            f15.gb gbVar = gdVar.C;
                                                            int iP2 = blVar.P();
                                                            if (iP2 == 0) {
                                                                gbVar.BW(gdVar.D);
                                                            } else if (iP2 == 1) {
                                                                gbVar.BV(blVar.L());
                                                            } else if (iP2 != 2) {
                                                                String strL5 = blVar.L();
                                                                gdVar.B.V.T(strL5, "hub action given up: ".concat(strL5));
                                                            } else {
                                                                gbVar.BS(new d85.m(gdVar.D));
                                                            }
                                                            break;
                                                        case 51207:
                                                            String strL6 = blVar.B() ? blVar.L() : null;
                                                            if (strL6 == null) {
                                                                strL6 = null;
                                                            }
                                                            gdVar.G = strL6;
                                                            break;
                                                        default:
                                                            d6 d6Var = this.B6;
                                                            Throwable th = this.BX;
                                                            HashMap map3 = d6Var.CH;
                                                            switch (i) {
                                                                case 43520:
                                                                    d2 d2Var = (d2) p52.bk.B9(map3, Long.valueOf(blVar.Q()));
                                                                    d2Var.G = ((p69.g) d2Var.D.CG).invoke(blVar);
                                                                    break;
                                                                case 43521:
                                                                    long jQ2 = blVar.Q();
                                                                    dl dlVarW = t.W(blVar, th);
                                                                    d2 d2Var2 = (d2) map3.get(Long.valueOf(jQ2));
                                                                    if (d2Var2 != null) {
                                                                        d2Var2.H = dlVarW;
                                                                    }
                                                                    break;
                                                                case 43522:
                                                                    d2 d2Var3 = (d2) map3.remove(Long.valueOf(blVar.Q()));
                                                                    if (d2Var3 != null) {
                                                                        ((cj) d6Var.CF).B(new b2(d2Var3, b));
                                                                    }
                                                                    ((gf) d6Var.CG).J.setValue(Boolean.valueOf(!map3.isEmpty()));
                                                                    break;
                                                                case 43523:
                                                                default:
                                                                    if (!t.CB(blVar, i, this.B1)) {
                                                                        dt dtVar = this.V;
                                                                        ds dsVar2 = ds.ACK;
                                                                        ds dsVar3 = ds.ROWS;
                                                                        boolean z12 = false;
                                                                        if (i == 161) {
                                                                            long jG = blVar.G();
                                                                            int iP3 = blVar.P();
                                                                            if (iP3 != 0) {
                                                                                dsVar = dsVar2;
                                                                                if (iP3 != 1) {
                                                                                    if (iP3 == 2) {
                                                                                        dsVar = ds.BEHIND;
                                                                                    } else if (iP3 != 3) {
                                                                                        dsVar = dsVar3;
                                                                                        if (iP3 != 4) {
                                                                                            dsVar = ds.IN_A_TURN;
                                                                                        }
                                                                                    } else {
                                                                                        dsVar = ds.RESENT;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                dsVar = ds.CALL;
                                                                            }
                                                                            String str17 = dsVar.CF;
                                                                            gf gfVar4 = (gf) dtVar.CG;
                                                                            int iOrdinal = dsVar.ordinal();
                                                                            if (iOrdinal == 0) {
                                                                                f60.b1.C(gfVar4, "hub mutation unanswered past its deadline; given up", new g59.b2("version", Long.valueOf(jG)));
                                                                            } else if (iOrdinal == 1) {
                                                                                f60.b1.C(gfVar4, "hub mutation unacknowledged past its deadline; given up", new g59.b2("version", Long.valueOf(jG)));
                                                                            } else if (iOrdinal == 2) {
                                                                                f60.b1.C(gfVar4, "hub sends given up behind a send the queue gave up on", new g59.b2("version", Long.valueOf(jG)));
                                                                            } else if (iOrdinal == 3) {
                                                                                f60.b1.C(gfVar4, "hub send unacknowledged past its deadline; sent again once", new g59.b2("version", Long.valueOf(jG)));
                                                                            } else if (iOrdinal != 4) {
                                                                                f60.b1.C(gfVar4, "hub send unacknowledged in a running turn", new g59.b2("version", Long.valueOf(jG)));
                                                                            } else {
                                                                                f60.b1.C(gfVar4, "hub send acked with no rows", new g59.b2("version", Long.valueOf(jG)));
                                                                            }
                                                                            if (str17 != null && (dsVar != dsVar2 || gfVar4.B.DW() != null)) {
                                                                                String str18 = dsVar.CG;
                                                                                if (dsVar == dsVar3) {
                                                                                    str17 = str17 + " (version=" + jG + ")";
                                                                                }
                                                                                dtVar.T(str18, str17);
                                                                            }
                                                                            z12 = true;
                                                                        }
                                                                        if (!z12 && !t.CH(blVar, i, this.B8.CJ, this.T.CJ) && !t.CF(blVar, i, this.B8, this.BX) && !t.CG(blVar, i, this.B8.CK)) {
                                                                            dr drVar = this.B8.CM.D;
                                                                            if (drVar == null || i != 151) {
                                                                                p99.d.L(z7.d.R("no event ", i));
                                                                            } else {
                                                                                int iP4 = blVar.P();
                                                                                if (iP4 == 0) {
                                                                                    int iD11 = blVar.D();
                                                                                    if (iD11 != 0) {
                                                                                        arrayList = new ArrayList(iD11);
                                                                                        do {
                                                                                            arrayList.add(blVar.L());
                                                                                            iD11--;
                                                                                        } while (iD11 > 0);
                                                                                    }
                                                                                    long jG2 = blVar.G();
                                                                                    drVar.J = p52.b2.DZ(arrayList);
                                                                                    drVar.K = jG2;
                                                                                } else if (iP4 == 1) {
                                                                                    drVar.J = null;
                                                                                } else if (iP4 == 2) {
                                                                                    cj cjVar2 = drVar.B;
                                                                                    drVar.B();
                                                                                    if (!drVar.L) {
                                                                                        drVar.L = true;
                                                                                        cjVar2.P("savedCopy", dq.CG);
                                                                                        cjVar2.B8.JX = true;
                                                                                    }
                                                                                } else if (iP4 != 3) {
                                                                                    drVar.B();
                                                                                } else {
                                                                                    int iD12 = blVar.D();
                                                                                    if (iD12 != 0) {
                                                                                        arrayList = new ArrayList(iD12);
                                                                                        do {
                                                                                            arrayList.add(blVar.L());
                                                                                            iD12--;
                                                                                        } while (iD12 > 0);
                                                                                    }
                                                                                    List list3 = drVar.F;
                                                                                    if (list3 != null) {
                                                                                        if (!list3.isEmpty()) {
                                                                                            Iterator it10 = list3.iterator();
                                                                                            while (it10.hasNext()) {
                                                                                                if (arrayList.contains(((k9) it10.next()).B.B)) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    drVar.B();
                                                                                }
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                                case 43524:
                                                                    ((gf) d6Var.CG).B.N.W(null, true);
                                                                    ((cj) d6Var.CF).B(new b6(d6Var, z8 ? 1 : 0, (byte) 5));
                                                                    break;
                                                                case 43525:
                                                                    int iD13 = blVar.D();
                                                                    if (iD13 != 0) {
                                                                        arrayList = new ArrayList(iD13);
                                                                        do {
                                                                            arrayList.add(new db8(blVar.J(), blVar.L()));
                                                                            iD13--;
                                                                        } while (iD13 > 0);
                                                                    }
                                                                    d6Var.CL = arrayList;
                                                                    break;
                                                                case 43526:
                                                                    d2 d2Var4 = (d2) map3.get(Long.valueOf(blVar.Q()));
                                                                    if (d2Var4 != null) {
                                                                        d2Var4.C = false;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public final void P(String str, p69.j jVar) {
        if (this.F == f62.x.CH) {
            return;
        }
        B(new n(jVar, this, str, (byte) 2));
    }

    public final long Q(p69.g gVar) {
        long j = this.BT + 1;
        this.BT = j;
        this.BP.put(Long.valueOf(j), gVar);
        return j;
    }
}
