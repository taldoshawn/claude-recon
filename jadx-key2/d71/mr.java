package d71;

import j84.bw9;
import j84.vq;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class mr implements p69.l {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ mr(g3.w wVar, String str, n4.bs bsVar, g3.s sVar, m3.cf cfVar, e2.s sVar2, d5.dl dlVar) {
        this.CF = (byte) 6;
        this.CH = wVar;
        this.CG = str;
        this.CJ = bsVar;
        this.CK = sVar;
        this.CL = cfVar;
        this.CM = sVar2;
        this.CN = dlVar;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        h9.bf bfVar;
        h9.bf bfVar2;
        j6.w wVarB3;
        switch (this.CF) {
            case 0:
                String str = (String) this.CG;
                String str2 = (String) this.CH;
                k26.k kVar = (k26.k) this.CJ;
                d68.l7 l7Var = (d68.l7) this.CK;
                p69.b bVar = (p69.b) this.CL;
                p69.b bVar2 = (p69.b) this.CM;
                d68.bm bmVar = (d68.bm) this.CN;
                j6.w wVar = (j6.w) obj;
                g92.t tVar = (g92.t) obj2;
                h9.m mVar = (h9.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int iH7 = g51.d.H7(mVar, tVar, iIntValue, g51.d.F(mVar, wVar, iIntValue, iIntValue));
                if (g51.d.JF(mVar, iH7)) {
                    h0.G(str, str2, kVar, l7Var, bVar, wVar, null, null, 0, tVar, null, null, null, null, null, null, bVar2, bmVar, null, mVar, ((iH7 << 15) & 458752) | ((iH7 << 24) & 1879048192), 0, 327104);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 1:
                p77.b bVar3 = (p70.m) this.CG;
                Set set = (Set) this.CH;
                Set set2 = (Set) this.CJ;
                p69.j jVar = (p69.j) this.CK;
                p69.g gVar = (p69.g) this.CL;
                h14.h3 h3Var = (h14.h3) this.CM;
                e40.k kVar2 = (e40.k) this.CN;
                e56.b3 b3Var = (e56.b3) obj;
                h14.fw fwVar = (h14.fw) obj2;
                h9.m mVar2 = (h9.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int iV = g51.d.V(mVar2, fwVar, iIntValue2, g51.d.F(mVar2, b3Var, iIntValue2, iIntValue2));
                if (g51.d.JF(mVar2, iV)) {
                    com.anthropic.claude.chat.bottomsheet.model.b.B(b3Var, (p69.b) bVar3, set, set2, jVar, gVar, i9.k.G(-1328182519, new d47.bd((Object) b3Var, (Object) h3Var, (Object) fwVar, (Object) kVar2, (byte) 25), mVar2), mVar2, (iV & 14) | 1572864);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 2:
                h48.fw fwVar2 = (h48.fw) this.CG;
                e0.b7 b7Var = (e0.b7) this.CH;
                m4.dp dpVar = (m4.dp) this.CJ;
                i82.ct ctVar = (i82.ct) this.CK;
                e6.b8 b8Var = (e6.b8) this.CL;
                p69.g gVar2 = (p69.g) this.CM;
                i9.d dVar = (i9.d) this.CN;
                e6.d dVar2 = (e6.d) obj;
                Integer num = (Integer) obj2;
                int iIntValue3 = num.intValue();
                h9.m mVar3 = (h9.m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                int i = iIntValue4;
                if ((iIntValue4 & 6) == 0) {
                    i = (((h9.bf) mVar3).L(dVar2) ? 4 : 2) | iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i |= ((h9.bf) mVar3).J(iIntValue3) ? 32 : 16;
                }
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((i & 147) != 146, i & 1)) {
                    h48.g4.C(dVar2, fwVar2 != null ? new h48.h(fwVar2, b8Var, gVar2 != null ? gVar2.invoke(num) : null) : null, b7Var, dpVar, ctVar, i9.k.G(-1598006159, new d98.f1(dVar, dVar2, iIntValue3, (byte) 2), bfVar3), bfVar3, (i & 14) | 196608);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 3:
                List list = (List) this.CG;
                j25.k kVar3 = (j25.k) this.CH;
                h9.c6 c6Var = (h9.c6) this.CJ;
                h14.g6 g6Var = (h14.g6) this.CK;
                h9.cf cfVar = (h9.cf) this.CM;
                p69.b bVar4 = (p69.b) this.CL;
                h9.c6 c6Var2 = (h9.c6) this.CN;
                e4.cz czVar = (e4.cz) obj2;
                h9.m mVar4 = (h9.m) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                int iV2 = g51.d.V(mVar4, czVar, iIntValue5, iIntValue5);
                h9.bf bfVar4 = (h9.bf) mVar4;
                if (bfVar4.C1((iV2 & 145) != 144, iV2 & 1)) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                bfVar4.CD(-808847097);
                            } else if (((j25.k) it.next()).J) {
                                bfVar4.CD(943737933);
                                g90.gt.B(bfVar4, 0);
                            }
                        }
                    } else {
                        bfVar4.CD(-808847097);
                    }
                    bfVar4.Z(false);
                    i94.ch.L(czVar, kVar3, cfVar.N(), (p69.b) g51.r.C(bfVar4, bfVar4.L(kVar3), new j24.cm(kVar3, bVar4, (byte) 6)), (p69.b) g51.r.C(bfVar4, bfVar4.L(kVar3) | bfVar4.L(c6Var) | bfVar4.N(list) | bfVar4.N(g6Var), new h34.kg(kVar3, list, g6Var, c6Var2, c6Var, (byte) 13)), (p69.b) g51.r.C(bfVar4, bfVar4.N(g6Var), new d72.mh(g6Var, (byte) 26)), !((Boolean) c6Var2.getValue()).booleanValue(), ((j25.k) p52.b2.C1(list)).J, bfVar4, (iV2 >> 3) & 14);
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case 4:
                String str3 = (String) this.CG;
                j78.d9 d9Var = (j78.d9) this.CH;
                Map map = (Map) this.CJ;
                h9.c6 c6Var3 = (h9.c6) this.CK;
                h9.c6 c6Var4 = (h9.c6) this.CL;
                j85.c4 c4Var = (j85.c4) this.CM;
                j85.bm bmVar2 = (j85.bm) this.CN;
                n4.bs bsVar = (n4.bs) obj;
                j6.w wVar2 = (j6.w) obj2;
                h9.m mVar5 = (h9.m) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                int iV3 = g51.d.V(mVar5, wVar2, iIntValue6, g51.d.F(mVar5, bsVar, iIntValue6, iIntValue6));
                if (g51.d.JF(mVar5, iV3)) {
                    g51.h.B(mVar5, wVar2, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K2, mVar5, 54));
                    if (str3 != null) {
                        bfVar = (h9.bf) mVar5;
                        bfVar.CD(-386030476);
                        vq.F(0, 0, 4, mVar5, k56.d0.B, str3);
                    } else {
                        bfVar = (h9.bf) mVar5;
                        bfVar.CD(918034014);
                    }
                    bfVar.Z(false);
                    if (d9Var != null) {
                        bfVar2 = (h9.bf) mVar5;
                        bfVar2.CD(-386026342);
                        j85.hr.J(d9Var, map, null, bsVar, false, true, false, (p69.b) g51.r.C(mVar5, bfVar2.L(c6Var3) | bfVar2.L(c6Var4), new h0.mb(c6Var3, c6Var4, (byte) 19)), mVar5, 196616 | ((iV3 << 9) & 7168), 84);
                    } else {
                        bfVar2 = (h9.bf) mVar5;
                        bfVar2.CD(918229438);
                    }
                    bfVar2.Z(false);
                    if (c4Var != null) {
                        h9.bf bfVar5 = (h9.bf) mVar5;
                        bfVar5.CD(918296429);
                        if (bmVar2 != null) {
                            bfVar5.CD(-386014484);
                            bfVar5.Z(false);
                            wVarB3 = j6.s.CF;
                        } else {
                            bfVar5.CD(-386013776);
                            wVarB3 = j85.hr.B3(c4Var.F, (p69.b) g51.r.C(mVar5, bfVar5.L(c4Var), new j85.cs(c4Var, (byte) 0)), (p69.b) g51.r.C(mVar5, bfVar5.L(c4Var), new j85.cs(c4Var, (byte) 1)), j85.b8.CG, null, true, true, mVar5, 1772552, 16);
                            bfVar5.Z(false);
                        }
                        j77.z.J(c4Var, wVarB3, bsVar, (p69.b) g51.r.C(mVar5, bfVar5.L(c6Var3) | bfVar5.L(c6Var4), new h0.mb(c6Var3, c6Var4, (byte) 20)), mVar5, (iV3 << 6) & 896, 0);
                        bfVar5.Z(false);
                    } else {
                        h9.bf bfVar6 = (h9.bf) mVar5;
                        bfVar6.CD(918897054);
                        bfVar6.Z(false);
                    }
                    ((h9.bf) mVar5).Z(true);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 5:
                List list2 = (List) this.CH;
                p69.g gVar3 = (p69.g) this.CJ;
                i57.k kVar4 = (i57.k) this.CK;
                String str4 = (String) this.CG;
                p69.j jVar2 = (p69.j) this.CL;
                p69.j jVar3 = (p69.j) this.CM;
                p69.g gVar4 = (p69.g) this.CN;
                f0.b8 b8Var2 = (f0.b8) obj;
                e4.cz czVar2 = (e4.cz) obj2;
                h9.m mVar6 = (h9.m) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                int iV4 = g51.d.V(mVar6, czVar2, iIntValue7, g51.d.F(mVar6, b8Var2, iIntValue7, iIntValue7));
                if (g51.d.JF(mVar6, iV4)) {
                    k61.h hVarBJ = k26.h.BJ(mVar6);
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14168e, mVar6);
                    h9.bf bfVar7 = (h9.bf) mVar6;
                    Object objBV = bfVar7.BV();
                    if (objBV == h9.l.B) {
                        objBV = new LinkedHashSet();
                        bfVar7.CQ(objBV);
                    }
                    j77.b0.W(b8Var2, czVar2, list2.size(), i9.k.G(684216929, new e50.r(gVar3, list2, b8Var2, kVar4, str4, jVar2, (Set) objBV, hVarBJ, strS, jVar3, gVar4), bfVar7), bfVar7, (iV4 & 14) | 3072 | (iV4 & 112), 0);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 6:
                g3.w wVar3 = (g3.w) this.CH;
                String str5 = (String) this.CG;
                n4.bs bsVar2 = (n4.bs) this.CJ;
                g3.s sVar = (g3.s) this.CK;
                m3.cf cfVar2 = (m3.cf) this.CL;
                e2.s sVar2 = (e2.s) this.CM;
                d5.dl dlVar = (d5.dl) this.CN;
                g3.d dVar3 = (g3.d) obj;
                j6.w wVar4 = (j6.w) obj2;
                h9.m mVar7 = (h9.m) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                int iV5 = g51.d.V(mVar7, wVar4, iIntValue8, g51.d.F(mVar7, dVar3, iIntValue8, iIntValue8));
                if (g51.d.JF(mVar7, iV5)) {
                    h9.bf bfVar8 = (h9.bf) mVar7;
                    h19.bm.B(wVar3, h19.p.CH, str5, wVar4, false, true, dVar3, bsVar2, null, null, sVar, (p69.j) g51.r.C(bfVar8, bfVar8.N(cfVar2), new k39.r(cfVar2, (byte) 1)), sVar2, null, null, null, dlVar, false, null, bfVar8, ((iV5 << 6) & 7168) | 196656 | ((iV5 << 18) & 3670016), 384, 451344);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            default:
                l13.q qVar = (l13.q) this.CG;
                k84.b5 b5Var = (k84.b5) this.CH;
                p51.h hVar = (p51.h) this.CJ;
                p70.b7 b7Var2 = (p70.b7) this.CK;
                l13.dq dqVar = (l13.dq) this.CM;
                p69.g gVar5 = (p69.g) this.CN;
                p69.b bVar5 = (p69.b) this.CL;
                l32.t tVar2 = (l32.t) obj;
                l13.dh dhVar = (l13.dh) obj2;
                l13.c5 c5Var = (l13.c5) obj3;
                p69.g gVar6 = (p69.g) obj4;
                p70.b7 b7Var3 = new p70.b7();
                try {
                    try {
                        l13.d7 d7VarD = l13.q.D(b7Var2, dqVar, gVar5, bVar5, qVar, dhVar, c5Var, gVar6, new bw9(qVar, tVar2, dhVar, c5Var, b5Var, hVar, b7Var3, (byte) 7));
                        Object obj5 = b7Var3.CF;
                        if (obj5 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        l13.bg bgVar = ((l13.bh) obj5).C;
                        l13.db dbVar = d7VarD.LH;
                        return new l13.v(d7VarD, l13.dg.B(tVar2, bgVar, dbVar != null ? dbVar.CK : null));
                    } catch (Throwable th) {
                        th = th;
                        l13.bh bhVar = (l13.bh) b7Var3.CF;
                        if (bhVar != null) {
                            try {
                                bhVar.C.B.P();
                            } catch (Throwable th2) {
                                j77.f5.C5(th2, "The software echo canceller's engine failed to shut a capture whose engine could not be finished", 0, null, null, 124);
                            }
                            try {
                                bhVar.B.close();
                            } catch (Throwable th3) {
                                j77.f5.C5(th3, "The software echo canceller's engine failed to close after it could not be finished", 0, null, null, 124);
                            }
                        }
                        if (b7Var3.CF != null) {
                            throw th;
                        }
                        try {
                            l32.f fVar = tVar2.B;
                            fVar.B.close();
                            l32.d dVar4 = fVar.C;
                            if (dVar4 != null) {
                                dVar4.B.BG(null);
                            }
                            tVar2.D.invoke();
                            throw th;
                        } catch (Throwable th4) {
                            j77.f5.C5(th4, "The software echo canceller's engine failed to close a pipeline that got no engine", 0, null, null, 124);
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                break;
        }
    }

    public /* synthetic */ mr(List list, j25.k kVar, h9.c6 c6Var, h14.g6 g6Var, h9.cf cfVar, p69.b bVar, h9.c6 c6Var2) {
        this.CF = (byte) 3;
        this.CG = list;
        this.CH = kVar;
        this.CJ = c6Var;
        this.CK = g6Var;
        this.CM = cfVar;
        this.CL = bVar;
        this.CN = c6Var2;
    }

    public /* synthetic */ mr(List list, p69.g gVar, i57.k kVar, String str, p69.j jVar, p69.j jVar2, p69.g gVar2) {
        this.CF = (byte) 5;
        this.CH = list;
        this.CJ = gVar;
        this.CK = kVar;
        this.CG = str;
        this.CL = jVar;
        this.CM = jVar2;
        this.CN = gVar2;
    }

    public /* synthetic */ mr(l13.q qVar, k84.b5 b5Var, p51.h hVar, p70.b7 b7Var, l13.dq dqVar, p69.g gVar, p69.b bVar) {
        this.CF = (byte) 7;
        this.CG = qVar;
        this.CH = b5Var;
        this.CJ = hVar;
        this.CK = b7Var;
        this.CM = dqVar;
        this.CN = gVar;
        this.CL = bVar;
    }

    public /* synthetic */ mr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
        this.CM = obj6;
        this.CN = obj7;
    }
}
