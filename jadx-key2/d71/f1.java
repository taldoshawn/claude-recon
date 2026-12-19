package d71;

import android.content.Context;
import j84.c98;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f1 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ f1(Context context, long j, List list, int i, u5.b bVar, p69.g gVar) {
        this.CF = (byte) 11;
        this.CK = context;
        this.CH = j;
        this.CG = list;
        this.CJ = i;
        this.CL = bVar;
        this.CM = gVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        h9.bf bfVar;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        int i = this.CJ;
        Object obj3 = this.CK;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CM;
        Object obj5 = this.CL;
        Object obj6 = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g1.D((d69.c3) obj3, this.CH, (p69.b) obj6, (p69.b) obj5, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                e36.dm.B0((c92.b5) obj3, (e36.dt) obj5, (p69.b) obj6, (c68.b1) obj4, this.CH, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                e36.dm.X((c92.b5) obj3, (e36.dt) obj6, (j6.w) obj4, (c68.b1) obj5, this.CH, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                f13.c3.B4((j18.fw) obj3, (n4.bs) obj6, this.CH, (f13.k) obj5, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                String str = (String) obj3;
                p69.j jVar = (p69.j) obj6;
                j6.w wVar = (j6.w) obj4;
                n4.bs bsVar = (n4.bs) obj5;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar;
                if (!bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar2.C4();
                } else {
                    boolean zJ = h21.g.J(bfVar2);
                    long j = this.CH;
                    int i24 = this.CJ;
                    if (zJ) {
                        bfVar2.CD(1398428101);
                        h21.g.H(384, bfVar2, i9.k.G(1548830882, new h01.b9(jVar, str, wVar, bsVar, j, i24, (byte) 0), bfVar2), sVar, str);
                    } else {
                        bfVar2.CD(1398430139);
                        bfVar2.CD(-647995816);
                        if (jVar != null) {
                            bfVar2.CD(-647985246);
                            f04.f2.R(str, jVar, null, wVar.TS(sVar), n4.bs.B(bsVar, j, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), i24, 0.0f, bfVar2, 0, 68);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-647770540);
                            h0.kt.C(k67.bc_.BK(str, i24), wVar.TS(sVar), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, i24, 0, null, bsVar, bfVar2, 0, 384, 110584);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                    }
                    bfVar2.Z(false);
                }
                break;
            case 5:
                n4.l lVar = (n4.l) obj3;
                p69.j jVar2 = (p69.j) obj6;
                j6.w wVar2 = (j6.w) obj4;
                n4.bs bsVar2 = (n4.bs) obj5;
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    String str2 = lVar.CG;
                    boolean zJ2 = h21.g.J(mVar2);
                    long j30 = this.CH;
                    int i39 = this.CJ;
                    if (zJ2) {
                        bfVar = (h9.bf) mVar2;
                        bfVar.CD(1398428101);
                        h21.g.H(384, bfVar, i9.k.G(1548830882, new h01.b9(jVar2, lVar, wVar2, bsVar2, j30, i39, (byte) 1), bfVar), sVar, str2);
                    } else {
                        bfVar = (h9.bf) mVar2;
                        bfVar.CD(1398430139);
                        bfVar.CD(-1334471822);
                        if (jVar2 != null) {
                            bfVar.CD(-1334461252);
                            f04.f2.S(lVar, jVar2, null, wVar2.TS(sVar), n4.bs.B(bsVar2, j30, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), i39, 0.0f, bfVar, 0);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(-1334246546);
                            h0.kt.D(k67.bc_.BL(lVar, i39), wVar2.TS(sVar), j30, null, 0L, null, null, 0L, null, null, 0L, 2, false, i39, 0, null, null, bsVar2, bfVar, 0, 384, 241656);
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                break;
            case 6:
                String str3 = (String) obj3;
                p69.j jVar3 = (p69.j) obj6;
                e4.cz czVar = (e4.cz) obj5;
                n4.bs bsVar3 = (n4.bs) obj4;
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                } else {
                    h13.b0.B(str3, jVar3, null, null, czVar, this.CH, bsVar3, this.CJ, 0, mVar3, 0, 268);
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                i50.b9.L((List) obj3, (i50.fh) obj5, this.CH, (k51.bz) obj4, (p69.b) obj6, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                j42.h.D((k58.bb) obj3, this.CH, (p69.b) obj6, (c68.b1) obj5, (i9.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                j84.h9.Z((String) obj3, (String) obj6, (n4.bs) obj5, this.CH, (j6.w) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                c98.BT(this.CK, this.CH, (p69.b) obj6, (p69.g) obj4, (p69.b) obj5, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                Context context = (Context) obj3;
                List list = (List) obj6;
                u5.b bVar = (u5.b) obj5;
                p69.g gVar = (p69.g) obj4;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (!bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    bfVar3.C4();
                } else {
                    float f = context.getResources().getConfiguration().fontScale;
                    long j60 = this.CH;
                    boolean zK = bfVar3.K(j60) | bfVar3.L(list) | bfVar3.H(f);
                    Object objBV = bfVar3.BV();
                    h9.bs bsVar4 = h9.l.B;
                    if (zK || objBV == bsVar4) {
                        objBV = k88.c4.V(context, j60, list);
                        bfVar3.CQ(objBV);
                    }
                    k88.gs gsVar = (k88.gs) objBV;
                    boolean zL = bfVar3.L(gVar);
                    Object objBV2 = bfVar3.BV();
                    if (zL || objBV2 == bsVar4) {
                        objBV2 = new dm(gVar, (byte) 23);
                        bfVar3.CQ(objBV2);
                    }
                    k88.dp.S(gsVar, this.CJ, bVar, (p69.j) objBV2, null, null, null, null, null, false, true, false, bfVar3, 0, 6, 3056);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ f1(Object obj, long j, p69.b bVar, p69.g gVar, p69.b bVar2, int i) {
        this.CF = (byte) 10;
        this.CK = obj;
        this.CH = j;
        this.CG = bVar;
        this.CM = gVar;
        this.CL = bVar2;
        this.CJ = i;
    }

    public /* synthetic */ f1(c92.b5 b5Var, e36.dt dtVar, p69.b bVar, c68.b1 b1Var, long j, int i) {
        this.CF = (byte) 1;
        this.CK = b5Var;
        this.CL = dtVar;
        this.CG = bVar;
        this.CM = b1Var;
        this.CH = j;
        this.CJ = i;
    }

    public /* synthetic */ f1(j18.fw fwVar, n4.bs bsVar, long j, f13.k kVar, j6.w wVar, int i) {
        this.CF = (byte) 3;
        this.CK = fwVar;
        this.CG = bsVar;
        this.CH = j;
        this.CL = kVar;
        this.CM = wVar;
        this.CJ = i;
    }

    public /* synthetic */ f1(List list, i50.fh fhVar, long j, k51.bz bzVar, p69.b bVar, int i) {
        this.CF = (byte) 7;
        this.CK = list;
        this.CL = fhVar;
        this.CH = j;
        this.CM = bzVar;
        this.CG = bVar;
        this.CJ = i;
    }

    public /* synthetic */ f1(Object obj, long j, p69.b bVar, Object obj2, Object obj3, int i, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CH = j;
        this.CG = bVar;
        this.CL = obj2;
        this.CM = obj3;
        this.CJ = i;
    }

    public /* synthetic */ f1(Object obj, Object obj2, j6.w wVar, Object obj3, long j, int i, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CG = obj2;
        this.CM = wVar;
        this.CL = obj3;
        this.CH = j;
        this.CJ = i;
    }

    public /* synthetic */ f1(String str, Object obj, Object obj2, long j, Object obj3, int i, byte b) {
        this.CF = b;
        this.CK = str;
        this.CG = obj;
        this.CL = obj2;
        this.CH = j;
        this.CM = obj3;
        this.CJ = i;
    }
}
