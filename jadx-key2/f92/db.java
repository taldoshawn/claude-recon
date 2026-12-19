package f92;

import d54.ss;
import f88.k3;
import f88.kq;
import f88.kt;
import f88.kv;
import f88.tp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class db implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ dk CG;

    public /* synthetic */ db(dk dkVar, byte b) {
        this.CF = b;
        this.CG = dkVar;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fc  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        s sVar;
        boolean z8;
        kv kvVarDS;
        k3 k3Var;
        kv kvVarDS2;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        dk dkVar = this.CG;
        byte b44 = 0;
        byte b56 = 1;
        switch (b) {
            case 0:
                gm gmVar = dkVar.CF.B0;
                byte[] bArr = m.B;
                cj cjVar = (cj) gmVar.CF;
                e98.bn bnVar = gmVar.K2;
                gf gfVar = (gf) gmVar.CG;
                g04.f fVar = gfVar.B;
                if (gmVar.CH != null || gfVar.CG() == null) {
                    if (!gmVar.CJ) {
                        z = gmVar.K3;
                    }
                    if (z && (kvVarDS2 = fVar.DS()) != null && kvVarDS2.isOpen() && kvVarDS2.J) {
                        cjVar.getClass();
                        cj.H(g04.bd.CM);
                    } else if (gmVar.CH != null || gfVar.J().D() || gfVar.B7().B) {
                        String strCJ = fVar.CJ();
                        if (strCJ == null) {
                            kt ktVarDW = fVar.DW();
                            strCJ = null;
                            if (ktVarDW != null && (k3Var = ktVarDW.CG) != null) {
                                strCJ = k3Var.B;
                            }
                        }
                        g04.b3 b3VarK = cjVar.K();
                        boolean z10 = strCJ == null;
                        long j = gmVar.JX + 1;
                        gmVar.JX = j;
                        g04.b8.F(gfVar, b3VarK, strCJ, z10, Long.valueOf(j), cjVar.K().F, fVar.CJ() != null, null, 64);
                        gmVar.K1 = false;
                        bnVar.BK(5000L, new gj(gmVar, b56));
                        c6 c6Var = cjVar.B9;
                        if (((cj) c6Var.CF).M) {
                            c6Var.CP = f04.fh.BP(c6Var.T());
                            if (f04.fh.C7(c6Var.T(), c6Var.CP) != null) {
                                sVar = z ? new s(3L, 9, bArr) : new s(1L, 9, bArr);
                            } else if (z) {
                                sVar = new s(2L, 9, bArr);
                            } else {
                                sVar = new s(0L, 9, bArr);
                            }
                        } else if (z) {
                            sVar = new s(2L, 9, bArr);
                        } else {
                            sVar = new s(0L, 9, bArr);
                        }
                        cjVar.M(sVar);
                        tp tpVar = (tp) fVar.BC().get(strCJ != null ? new k32.d5(strCJ) : null);
                        if (tpVar == null || !(tpVar.BJ instanceof f60.d4) || tpVar.BF <= 0) {
                            tpVar = null;
                        }
                        if (strCJ != null && tpVar != null) {
                            gfVar.B3(fVar.BC().BB(new k32.d5(strCJ), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, tpVar.BF - 1, 0, null, null, null, false, null, null, null, null, null, null, -1, 65527)));
                            gfVar.DQ(fVar.T.N() + 1);
                        }
                        if (!gmVar.CJ && gmVar.CH == null && gfVar.B7().B && (kvVarDS = fVar.DS()) != null) {
                            z8 = kvVarDS.J;
                        }
                        gmVar.K3 = z8;
                        if (z8) {
                            gmVar.K4.BK(15000L, new gj(gmVar, (byte) 0));
                        } else if (!gmVar.CJ) {
                            bnVar.Z();
                            kv kvVarDS3 = gfVar.B.DS();
                            if (kvVarDS3 != null) {
                                g04.b8.BH(gfVar, kq.CH, kvVarDS3.D);
                            }
                            g04.b8.J(gfVar);
                        }
                    } else {
                        cjVar.getClass();
                        cj.H(g04.bd.CL);
                    }
                } else {
                    g7 g7Var = cjVar.B8.CJ;
                    g7Var.N = true;
                    gf gfVar2 = g7Var.C;
                    gfVar2.DQ(gfVar2.B.T.N() + 1);
                    cj cjVar2 = g7Var.B;
                    f88.g6.H(120, 18L, bArr, cjVar2);
                    cjVar2.B8.JX = true;
                }
                break;
            case 1:
                c2 c2Var = dkVar.CF.B8.CH;
                if (!c2Var.J()) {
                    c2Var.K0 = true;
                }
                break;
            case 2:
                dkVar.CF.B8.CK.F(null, null, false);
                break;
            case 3:
                c2 c2Var2 = dkVar.CF.B8.CH;
                if (c2Var2.CP <= 0) {
                    c2Var2.JZ = true;
                    if (c2Var2.J()) {
                        c2Var2.K0 = true;
                    }
                }
                break;
            case 4:
                dkVar.CF.B8.CH.B();
                break;
            case 5:
                dkVar.CF.B4.CJ.N();
                break;
            case 6:
                f3 f3Var = dkVar.CF.B8;
                if (f3Var.KP) {
                    ((cj) f3Var.CF).B4.CJ.N();
                }
                f3Var.KP = true;
                break;
            default:
                fd fdVar = dkVar.CF.X;
                cj cjVar3 = (cj) fdVar.CF;
                gf gfVar3 = (gf) fdVar.CG;
                List list = fdVar.CH;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((bd) obj).G) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    bd bdVar = (bd) obj2;
                    ss.B0(fdVar.B0(bdVar.B) == null ? bdVar.C.B.B : bdVar.B, hashSet);
                }
                if (!gfVar3.F3().containsAll(hashSet) && cjVar3.B0.CH != null) {
                    gfVar3.M.setValue(hashSet);
                    g04.b8.B7(gfVar3, gfVar3.B.CJ());
                    f88.g6.H(10, cjVar3.Q(new fc(fdVar, hashSet, b44)), m.B, cjVar3);
                }
                break;
        }
        return b2Var;
    }
}
