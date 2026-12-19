package d71;

import android.content.Context;
import j84.cm3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class jz implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ jz(String str, long j, n4.bs bsVar, g98.l lVar) {
        this.CF = (byte) 5;
        this.CH = str;
        this.CG = j;
        this.CJ = bsVar;
        this.CK = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005e  */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        long jBQ;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        Object obj5 = this.CH;
        int i = 0;
        switch (b) {
            case 0:
                d69.c3 c3Var = (d69.c3) obj5;
                d69.c7 c7Var = (d69.c7) obj4;
                d68.fc fcVar = (d68.fc) obj3;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    m9.C(c3Var, c7Var, fcVar.C, this.CG, mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                j6.w wVar = (j6.w) obj5;
                String str = (String) obj4;
                n4.l lVar = (n4.l) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar2, wVar, e4.b5.B(e4.q.D, j6.c.K1, mVar2, 0));
                    j93.b3 b3Var = j93.b4.B;
                    n4.bs bsVar = j93.b4.D(mVar2).W.B.P;
                    long j = this.CG;
                    h0.kt.C(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, mVar2, 0, 0, 131066);
                    if (lVar != null) {
                        h9.bf bfVar = (h9.bf) mVar2;
                        bfVar.CD(1509853252);
                        h0.kt.D(lVar, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, j93.b4.D(mVar2).W.B.N, mVar2, 0, 0, 262138);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(1510039283);
                        bfVar2.Z(false);
                    }
                    ((h9.bf) mVar2).Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                j18.fw fwVar = (j18.fw) obj5;
                n4.bs bsVar2 = (n4.bs) obj4;
                f13.k kVar = (f13.k) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    f13.c3.B4(fwVar, bsVar2, this.CG, kVar, e4.dn.H(sVar, 1.0f), mVar3, 24576);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                j6.w wVar2 = (j6.w) obj4;
                n4.bs bsVar3 = (n4.bs) obj3;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    int size = arrayList.size() - 1;
                    for (int i24 = 0; i24 < size; i24++) {
                        h0.kt.C(" ·\u200e ", wVar2, this.CG, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar3, mVar4, 6, 0, 131064);
                    }
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 4:
                n4.l lVar2 = (n4.l) obj5;
                n4.bs bsVar4 = (n4.bs) obj4;
                j6.w wVar3 = (j6.w) obj3;
                h9.m mVar5 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar5;
                if (bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    j93.bh.BH(lVar2, bfVar3);
                    h0.kt.D(lVar2, wVar3, this.CG, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar4, bfVar3, 0, 0, 262136);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 5:
                String str2 = (String) obj5;
                n4.bs bsVar5 = (n4.bs) obj4;
                g98.l lVar3 = (g98.l) obj3;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    int length = str2.length();
                    long j30 = this.CG;
                    if (length > 0) {
                        h9.bf bfVar4 = (h9.bf) mVar6;
                        bfVar4.CD(1036212928);
                        h0.kt.C(str2, n1.x.B(sVar, (p69.g) g51.r.C(bfVar4, false, new d50.v((byte) 19))), j30, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar5, bfVar4, 0, 0, 131064);
                        bfVar4.Z(false);
                    } else {
                        h9.bf bfVar5 = (h9.bf) mVar6;
                        bfVar5.CD(1036632079);
                        g98.j.D(g98.d.F.KZ, null, null, lVar3, j30, bfVar5, 48, 4);
                        bfVar5.Z(false);
                    }
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 6:
                g87.k[] kVarArr = (g87.k[]) obj5;
                g87.k[] kVarArr2 = (g87.k[]) obj4;
                l0.c cVar = (l0.c) obj3;
                long j60 = this.CG;
                k6.h hVar = (k6.h) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                int length2 = kVarArr.length;
                while (true) {
                    int i39 = i;
                    if (i39 >= length2) {
                        return b2Var;
                    }
                    g87.k kVar2 = kVarArr[i39];
                    int length3 = kVarArr2.length;
                    int i100 = 0;
                    while (true) {
                        int i101 = i100;
                        if (i101 < length3) {
                            g87.k kVar3 = kVarArr2[i101];
                            j7.c cVarDG = hVar.DG();
                            long jS = cVarDG.S();
                            cVarDG.L().B();
                            try {
                                k6.d dVar = (k6.d) cVarDG.CG;
                                k6.d.D(dVar, kVar2.C, kVar3.C, kVar2.D, kVar3.D, 16);
                                dVar.J(kVar2.F, kVar3.F);
                                dVar.H(kVar2.G, kVar3.G, 0L);
                                try {
                                    k9.d.G(cVar, hVar, j60, fFloatValue, null, 4);
                                    cVarDG.L().M();
                                    cVarDG.B9(jS);
                                    i100++;
                                } catch (Throwable th) {
                                    th = th;
                                    d37.b5.B1(cVarDG, jS);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                    i++;
                }
                break;
            case 7:
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                p69.j jVar = (p69.j) obj3;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar7;
                if (bfVar6.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    h12.r.T(str3, str4, this.CG, jVar, j6.c.K1, null, 0, bfVar6, 24576, 96);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 8:
                j34.g gVar = (j34.g) obj5;
                String str5 = (String) obj4;
                p69.b bVar = (p69.b) obj3;
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    float f = h13.q.B;
                    g51.h.B(mVar8, sVar, e4.b5.B(new e4.m(h13.q.C, true, new f62.bs((byte) 9)), j6.c.K1, mVar8, 0));
                    String lowerCase = gVar.B38().name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    String str6 = lowerCase + ": " + str5;
                    n4.bs bsVarB = n4.bs.B(h13.q.H(mVar8), 0L, 0L, null, null, n8.p.CJ, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777183);
                    boolean z = gVar.D;
                    long j68 = this.CG;
                    h9.bf bfVar7 = (h9.bf) mVar8;
                    if (z) {
                        bfVar7.CD(-2030852515);
                        bfVar7.Z(false);
                        jBQ = j68;
                    } else {
                        bfVar7.CD(-2030851299);
                        j93.b3 b3Var2 = j93.b4.B;
                        jBQ = j93.b4.B(mVar8).B.BQ();
                        bfVar7.Z(false);
                    }
                    h0.kt.C(str6, null, jBQ, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVarB, mVar8, 0, 24960, 110586);
                    if (gVar.D) {
                        h9.bf bfVar8 = (h9.bf) mVar8;
                        bfVar8.CD(1468281272);
                        j34.w.L(j68, bVar, mVar8, 0);
                        bfVar8.Z(false);
                    } else {
                        h9.bf bfVar9 = (h9.bf) mVar8;
                        bfVar9.CD(1468367762);
                        bfVar9.Z(false);
                    }
                    ((h9.bf) mVar8).Z(true);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 9:
                j84.pd pdVar = (j84.pd) obj5;
                n4.bs bsVar6 = (n4.bs) obj4;
                cm3 cm3Var = (cm3) obj3;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    m1.c7 c7VarD = e4.z.D(j6.c.CJ, false);
                    j6.s sVar2 = j6.s.CF;
                    g51.h.B(mVar9, sVar2, c7VarD);
                    if (p70.q.H(pdVar, j84.b.CN)) {
                        h9.bf bfVar10 = (h9.bf) mVar9;
                        bfVar10.CD(534834854);
                        n4.bq bqVarM = n4.bg.M(0, mVar9, 0, 1);
                        g35.j jVarB = g35.k.B(mVar9);
                        boolean zL = bfVar10.L(bqVarM) | bfVar10.L(jVarB) | bfVar10.L(bsVar6);
                        Object objBV = bfVar10.BV();
                        if (zL || objBV == h9.l.B) {
                            p76.n nVar = new p76.n(2, 99, 1);
                            ArrayList arrayList2 = new ArrayList(p52.b3.B5(nVar, 10));
                            Iterator it = nVar.iterator();
                            while (((p76.m) it).CH) {
                                int iNextInt = ((p52.bh) it).nextInt();
                                arrayList2.add(((g35.b) jVarB).B(R.plurals._0_resource_name_obfuscated_res_0x7f1201a4, iNextInt, Integer.valueOf(iNextInt)));
                            }
                            objBV = j84.jh.F6(bqVarM, arrayList2, bsVar6);
                            bfVar10.CQ(objBV);
                        }
                        h0.kt.C((String) objBV, n1.x.B(k0.l.J(sVar2, (p69.g) g51.r.C(mVar9, false, new j84.gf((byte) 8))), (p69.g) g51.r.C(mVar9, false, new j84.gf((byte) 4))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar6, mVar9, 0, 0, 131068);
                        bfVar10.Z(false);
                    } else {
                        h9.bf bfVar11 = (h9.bf) mVar9;
                        bfVar11.CD(534955940);
                        bfVar11.Z(false);
                    }
                    h0.kt.C(cm3Var.B(), j84.jh.DD(sVar2, bsVar6, 0, mVar9, 6, 2), this.CG, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar6, mVar9, 0, 0, 131064);
                    ((h9.bf) mVar9).Z(true);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 10:
                List listT = (List) obj5;
                n4.bs bsVar7 = (n4.bs) obj4;
                List list = (List) obj3;
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    if (listT.size() > 2) {
                        listT = p52.v.T(p52.b2.C1(listT), p52.b2.CC(listT));
                    }
                    int i102 = 0;
                    for (Object obj6 : listT) {
                        int i103 = i102 + 1;
                        if (i102 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        n4.bs bsVarB2 = n4.bs.B(bsVar7, 0L, 0L, null, null, null, null, 0L, null, null, ((o5.m) list.get(i102)).B, 0, 0L, null, null, null, 0, 0, 16744447);
                        h0.kt.C((String) obj6, j84.jh.DD(j6.s.CF, bsVarB2, 0, mVar10, 6, 2), this.CG, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarB2, mVar10, 0, 0, 131064);
                        i102 = i103;
                    }
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            default:
                Context context = (Context) obj5;
                u6.bv bvVar = (u6.bv) obj4;
                p69.j jVar2 = (p69.j) obj3;
                h9.m mVar11 = (h9.m) obj;
                if ((((Integer) obj2).intValue() & 3) == 2) {
                    h9.bf bfVar12 = (h9.bf) mVar11;
                    if (bfVar12.BF()) {
                        bfVar12.C4();
                    } else {
                        h9.j.C(u4.j.C.B(context), i9.k.G(-1363737697, new e24.b((Object) bvVar, this.CG, (Object) jVar2, (byte) 13), mVar11), mVar11, 56);
                    }
                } else {
                    h9.j.C(u4.j.C.B(context), i9.k.G(-1363737697, new e24.b((Object) bvVar, this.CG, (Object) jVar2, (byte) 13), mVar11), mVar11, 56);
                }
                return b2Var;
        }
    }

    public /* synthetic */ jz(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = j;
        this.CK = obj3;
    }

    public /* synthetic */ jz(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CG = j;
    }
}
