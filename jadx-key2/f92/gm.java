package f92;

import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import d54.ss;
import d55.hc;
import f33.cx1;
import f88.k3;
import f88.k7;
import f88.kq;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.lx;
import f88.lz;
import f88.m0;
import f88.tp;
import f88.tq;
import f88.v5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class gm extends q {
    public gk CH;
    public boolean CJ;
    public boolean CK;
    public com.anthropic.claude.api.errors.b CL;
    public boolean CM;
    public boolean CN;
    public String CP;
    public long JX;
    public final HashSet JZ;
    public p51.k K0;
    public boolean K1;
    public final e98.bn K2;
    public boolean K3;
    public final e98.bn K4;
    public final HashSet K5;
    public final HashMap K6;
    public boolean K7;

    public gm(cj cjVar) {
        super(cjVar);
        this.JZ = new HashSet();
        this.K2 = new e98.bn(cjVar);
        this.K4 = new e98.bn(cjVar);
        this.K5 = new HashSet();
        this.K6 = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x0214  */
    /* JADX WARN: Code duplicated, block: B:134:0x0235  */
    /* JADX WARN: Code duplicated, block: B:137:0x023a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0254  */
    /* JADX WARN: Code duplicated, block: B:219:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:276:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:279:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:281:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:282:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:294:0x050c  */
    /* JADX WARN: Code duplicated, block: B:296:0x0529  */
    /* JADX WARN: Code duplicated, block: B:299:0x052e  */
    /* JADX WARN: Code duplicated, block: B:315:0x056d  */
    /* JADX WARN: Code duplicated, block: B:317:0x0575  */
    /* JADX WARN: Code duplicated, block: B:321:0x058f  */
    /* JADX WARN: Code duplicated, block: B:324:0x059f  */
    /* JADX WARN: Code duplicated, block: B:350:0x061c  */
    /* JADX WARN: Code duplicated, block: B:463:0x01e1 A[EDGE_INSN: B:463:0x01e1->B:117:0x01e1 BREAK  A[LOOP:2: B:111:0x01cb->B:466:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x01e1 A[EDGE_INSN: B:464:0x01e1->B:117:0x01e1 BREAK  A[LOOP:2: B:111:0x01cb->B:466:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x0250 A[EDGE_INSN: B:468:0x0250->B:143:0x0250 BREAK  A[LOOP:3: B:126:0x020d->B:473:0x020d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x020d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x057c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x04f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x04e1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x017e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0182  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x01e5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x016a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // f92.q
    public final void B() {
        c84.d0 d0Var;
        Object objPrevious;
        gk gkVar;
        Map.Entry entryB4;
        k32.d5 d5Var;
        tp tpVarB;
        boolean z;
        boolean z8;
        String str;
        String str2;
        Collection<k3> collectionValues;
        int i;
        String str3;
        boolean zEquals;
        k32.d5 d5Var2;
        h4 h4VarBT;
        String strCJ;
        String str4;
        boolean zEquals2;
        c84.d0 d0Var2;
        c84.d0 d0Var3;
        k3 k3Var;
        k3 k3Var2;
        ListIterator listIterator;
        Object objPrevious2;
        kt ktVar;
        k3 k3Var3;
        kv kvVarDS;
        kw kwVar;
        kt ktVar2;
        m0 m0Var;
        String str5;
        String str6;
        String strCJ2;
        p78.k kVar;
        Object next;
        k3 k3Var4;
        boolean z10;
        String str7;
        k32.d5 d5Var3;
        String str8;
        String strCJ3;
        String str9;
        k3 k3Var5;
        h4 h4VarBT2;
        boolean zEquals3;
        String str10;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        f89.p.CQ(gfVar, new dv((byte) 6));
        g04.f fVar = gfVar.B;
        f88.dx dxVarC1 = fVar.C1();
        k3 k3Var6 = null;
        if (dxVarC1 != null && (str10 = dxVarC1.C) != null) {
            k3Var6 = (k3) d98.fq.H(dxVarC1.B, new k32.d5(str10).B);
        }
        p83.j jVarC9 = fVar.C9();
        ListIterator listIterator2 = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            boolean zHasPrevious = listIterator2.hasPrevious();
            d0Var = c84.d0.CG;
            objPrevious = null;
            if (!zHasPrevious) {
                break;
            }
            objPrevious = listIterator2.previous();
            kw kwVar2 = (kw) objPrevious;
            if (kwVar2 instanceof kt) {
                kt ktVar3 = (kt) kwVar2;
                m0 m0Var2 = ktVar3.KB;
                m0Var2.getClass();
                if (!(m0Var2 instanceof ks) && ktVar3.K9) {
                    if ((k3Var6 != null ? k3Var6.D : null) == d0Var) {
                        String str11 = k3Var6.C;
                        String strF = ktVar3.F();
                        if (str11 == null) {
                            zEquals3 = true;
                            if (strF != null) {
                                zEquals3 = false;
                            }
                        } else if (strF != null) {
                            zEquals3 = str11.equals(strF);
                        } else {
                            zEquals3 = false;
                        }
                        if (zEquals3) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        kt ktVar4 = (kt) objPrevious;
        HashSet hashSet = this.K5;
        if (ktVar4 != null) {
            ss.B0(ktVar4.CG.B, hashSet);
        }
        p52.b7.BF(hashSet, new f53.cv(this, k3Var6, (byte) 4), false);
        boolean z11 = this.CM;
        f3 f3Var = cjVar.B8;
        d8 d8Var = cjVar.B7;
        f62.n nVar = cjVar.F;
        f3 f3Var2 = cjVar.B8;
        boolean zBB = f3Var.BB();
        f60.dd ddVar = f60.dd.CF;
        if (z11 != zBB && (h4VarBT2 = gfVar.BT()) != null) {
            f60.dd ddVar2 = ddVar;
            if (this.CM) {
                ddVar2 = h4VarBT2.B;
            }
            gfVar.F5(ddVar2);
        }
        this.CM = f3Var2.BB();
        f88.dx dxVarC2 = fVar.C1();
        String str12 = null;
        if (dxVarC2 != null) {
            p83.l lVar = dxVarC2.B;
            if (this.CH == null) {
                String strCJ4 = fVar.CJ();
                if (strCJ4 != null) {
                    k32.d5 d5Var4 = new k32.d5(strCJ4);
                    String str13 = d5Var4.B;
                    if (this.CN || gfVar.J() == f60.dd.CL) {
                        k3Var5 = (k3) d98.fq.H(lVar, str13);
                        if (k3Var5 != null || k3Var5.G) {
                            d5Var4 = null;
                        }
                    } else {
                        if (gfVar.J() == ddVar) {
                            String str14 = k3Var6 != null ? k3Var6.B : null;
                            if ((str14 != null ? p70.q.H(str13, str14) : false) && !ss.B8(str13, gfVar.K())) {
                                k3Var5 = (k3) d98.fq.H(lVar, str13);
                                if (k3Var5 != null) {
                                }
                            }
                        }
                        d5Var4 = null;
                    }
                    if (d5Var4 != null) {
                        str12 = d5Var4.B;
                    } else {
                        str12 = null;
                    }
                } else {
                    str12 = null;
                }
            } else if (!cjVar.J && gfVar.J() == f60.dd.CH && gfVar.C3() == null) {
                Collection collectionValues2 = fVar.BC().values();
                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    Iterator it = collectionValues2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((tp) it.next()).J()) {
                                if (k3Var6 != null) {
                                }
                                d0Var3 = c84.d0.CF;
                                k3Var = k3Var6;
                                if (d0Var2 == d0Var3) {
                                    str7 = k3Var6.C;
                                    k3Var = null;
                                    if (str7 != null) {
                                        d5Var3 = new k32.d5(str7);
                                        str8 = d5Var3.B;
                                        strCJ3 = fVar.CJ();
                                        if (!(strCJ3 != null ? p70.q.H(str8, strCJ3) : false)) {
                                            d5Var3 = null;
                                        }
                                        if (d5Var3 != null) {
                                        }
                                        if (str9 != null) {
                                            k3Var = (k3) d98.fq.H(lVar, str9);
                                        }
                                    }
                                }
                                if ((k3Var != null ? k3Var.D : null) == d0Var) {
                                    z10 = k3Var.G;
                                    str12 = k3Var.B;
                                    if (z10) {
                                        k3Var2 = null;
                                        if (k3Var != null) {
                                            kVar = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar, k3Var.B), new f79.j(dxVarC2, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                                            do {
                                                next = null;
                                                if (!kVar.hasNext()) {
                                                    break;
                                                    break;
                                                }
                                                next = kVar.next();
                                                k3Var4 = (k3) next;
                                                if (k3Var4.D == d0Var3) {
                                                    break;
                                                    break;
                                                }
                                            } while (k3Var4.G);
                                            k3Var2 = (k3) next;
                                        }
                                        if (k3Var2 != null) {
                                            str12 = k3Var2.B;
                                            strCJ2 = fVar.CJ();
                                            if (strCJ2 != null ? p70.q.H(str12, strCJ2) : false) {
                                                p83.j jVarC10 = fVar.C9();
                                                listIterator = jVarC10.listIterator(((p52.b) jVarC10).B());
                                                while (true) {
                                                    objPrevious2 = null;
                                                    if (listIterator.hasPrevious()) {
                                                        break;
                                                        break;
                                                    }
                                                    objPrevious2 = listIterator.previous();
                                                    kwVar = (kw) objPrevious2;
                                                    if (kwVar instanceof kt) {
                                                        ktVar2 = (kt) kwVar;
                                                        m0Var = ktVar2.KB;
                                                        m0Var.getClass();
                                                        if (m0Var instanceof ks) {
                                                            continue;
                                                        } else {
                                                            str5 = ktVar2.CG.B;
                                                            h4 h4VarBT3 = gfVar.BT();
                                                            if (h4VarBT3 != null) {
                                                            }
                                                            if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                                ktVar = (kt) objPrevious2;
                                                if (ktVar != null) {
                                                }
                                            } else {
                                                p83.j jVarC11 = fVar.C9();
                                                listIterator = jVarC11.listIterator(((p52.b) jVarC11).B());
                                                while (true) {
                                                    objPrevious2 = null;
                                                    if (listIterator.hasPrevious()) {
                                                        break;
                                                        break;
                                                    }
                                                    objPrevious2 = listIterator.previous();
                                                    kwVar = (kw) objPrevious2;
                                                    if (kwVar instanceof kt) {
                                                        ktVar2 = (kt) kwVar;
                                                        m0Var = ktVar2.KB;
                                                        m0Var.getClass();
                                                        if (m0Var instanceof ks) {
                                                            str5 = ktVar2.CG.B;
                                                            h4 h4VarBT4 = gfVar.BT();
                                                            if (h4VarBT4 != null) {
                                                            }
                                                            if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                                ktVar = (kt) objPrevious2;
                                                if (ktVar != null) {
                                                }
                                            }
                                        } else {
                                            p83.j jVarC12 = fVar.C9();
                                            listIterator = jVarC12.listIterator(((p52.b) jVarC12).B());
                                            while (true) {
                                                objPrevious2 = null;
                                                if (listIterator.hasPrevious()) {
                                                    break;
                                                    break;
                                                }
                                                objPrevious2 = listIterator.previous();
                                                kwVar = (kw) objPrevious2;
                                                if (kwVar instanceof kt) {
                                                    ktVar2 = (kt) kwVar;
                                                    m0Var = ktVar2.KB;
                                                    m0Var.getClass();
                                                    if (m0Var instanceof ks) {
                                                        str5 = ktVar2.CG.B;
                                                        h4 h4VarBT5 = gfVar.BT();
                                                        if (h4VarBT5 != null) {
                                                        }
                                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            ktVar = (kt) objPrevious2;
                                            if (ktVar != null) {
                                            }
                                        }
                                    } else {
                                        k3Var2 = null;
                                        if (k3Var != null) {
                                            kVar = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar, k3Var.B), new f79.j(dxVarC2, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                                            do {
                                                next = null;
                                                if (!kVar.hasNext()) {
                                                    break;
                                                    break;
                                                }
                                                next = kVar.next();
                                                k3Var4 = (k3) next;
                                                if (k3Var4.D == d0Var3) {
                                                    break;
                                                    break;
                                                }
                                            } while (k3Var4.G);
                                            k3Var2 = (k3) next;
                                        }
                                        if (k3Var2 != null) {
                                            str12 = k3Var2.B;
                                            strCJ2 = fVar.CJ();
                                            if (strCJ2 != null ? p70.q.H(str12, strCJ2) : false) {
                                                p83.j jVarC13 = fVar.C9();
                                                listIterator = jVarC13.listIterator(((p52.b) jVarC13).B());
                                                while (true) {
                                                    objPrevious2 = null;
                                                    if (listIterator.hasPrevious()) {
                                                        break;
                                                        break;
                                                    }
                                                    objPrevious2 = listIterator.previous();
                                                    kwVar = (kw) objPrevious2;
                                                    if (kwVar instanceof kt) {
                                                        ktVar2 = (kt) kwVar;
                                                        m0Var = ktVar2.KB;
                                                        m0Var.getClass();
                                                        if (m0Var instanceof ks) {
                                                            str5 = ktVar2.CG.B;
                                                            h4 h4VarBT6 = gfVar.BT();
                                                            if (h4VarBT6 != null) {
                                                            }
                                                            if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                                ktVar = (kt) objPrevious2;
                                                if (ktVar != null) {
                                                }
                                            } else {
                                                p83.j jVarC14 = fVar.C9();
                                                listIterator = jVarC14.listIterator(((p52.b) jVarC14).B());
                                                while (true) {
                                                    objPrevious2 = null;
                                                    if (listIterator.hasPrevious()) {
                                                        break;
                                                        break;
                                                    }
                                                    objPrevious2 = listIterator.previous();
                                                    kwVar = (kw) objPrevious2;
                                                    if (kwVar instanceof kt) {
                                                        ktVar2 = (kt) kwVar;
                                                        m0Var = ktVar2.KB;
                                                        m0Var.getClass();
                                                        if (m0Var instanceof ks) {
                                                            str5 = ktVar2.CG.B;
                                                            h4 h4VarBT7 = gfVar.BT();
                                                            if (h4VarBT7 != null) {
                                                            }
                                                            if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                                ktVar = (kt) objPrevious2;
                                                if (ktVar != null) {
                                                }
                                            }
                                        } else {
                                            p83.j jVarC15 = fVar.C9();
                                            listIterator = jVarC15.listIterator(((p52.b) jVarC15).B());
                                            while (true) {
                                                objPrevious2 = null;
                                                if (listIterator.hasPrevious()) {
                                                    break;
                                                    break;
                                                }
                                                objPrevious2 = listIterator.previous();
                                                kwVar = (kw) objPrevious2;
                                                if (kwVar instanceof kt) {
                                                    ktVar2 = (kt) kwVar;
                                                    m0Var = ktVar2.KB;
                                                    m0Var.getClass();
                                                    if (m0Var instanceof ks) {
                                                        str5 = ktVar2.CG.B;
                                                        h4 h4VarBT8 = gfVar.BT();
                                                        if (h4VarBT8 != null) {
                                                        }
                                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            ktVar = (kt) objPrevious2;
                                            if (ktVar != null) {
                                            }
                                        }
                                    }
                                } else {
                                    k3Var2 = null;
                                    if (k3Var != null) {
                                        kVar = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar, k3Var.B), new f79.j(dxVarC2, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                                        do {
                                            next = null;
                                            if (!kVar.hasNext()) {
                                                break;
                                                break;
                                            }
                                            next = kVar.next();
                                            k3Var4 = (k3) next;
                                            if (k3Var4.D == d0Var3) {
                                                break;
                                                break;
                                            }
                                        } while (k3Var4.G);
                                        k3Var2 = (k3) next;
                                    }
                                    if (k3Var2 != null) {
                                        str12 = k3Var2.B;
                                        strCJ2 = fVar.CJ();
                                        if (strCJ2 != null ? p70.q.H(str12, strCJ2) : false) {
                                            p83.j jVarC16 = fVar.C9();
                                            listIterator = jVarC16.listIterator(((p52.b) jVarC16).B());
                                            while (true) {
                                                objPrevious2 = null;
                                                if (listIterator.hasPrevious()) {
                                                    break;
                                                    break;
                                                }
                                                objPrevious2 = listIterator.previous();
                                                kwVar = (kw) objPrevious2;
                                                if (kwVar instanceof kt) {
                                                    ktVar2 = (kt) kwVar;
                                                    m0Var = ktVar2.KB;
                                                    m0Var.getClass();
                                                    if (m0Var instanceof ks) {
                                                        str5 = ktVar2.CG.B;
                                                        h4 h4VarBT9 = gfVar.BT();
                                                        if (h4VarBT9 != null) {
                                                        }
                                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            ktVar = (kt) objPrevious2;
                                            if (ktVar != null) {
                                            }
                                        } else {
                                            p83.j jVarC17 = fVar.C9();
                                            listIterator = jVarC17.listIterator(((p52.b) jVarC17).B());
                                            while (true) {
                                                objPrevious2 = null;
                                                if (listIterator.hasPrevious()) {
                                                    break;
                                                    break;
                                                }
                                                objPrevious2 = listIterator.previous();
                                                kwVar = (kw) objPrevious2;
                                                if (kwVar instanceof kt) {
                                                    ktVar2 = (kt) kwVar;
                                                    m0Var = ktVar2.KB;
                                                    m0Var.getClass();
                                                    if (m0Var instanceof ks) {
                                                        str5 = ktVar2.CG.B;
                                                        h4 h4VarBT10 = gfVar.BT();
                                                        if (h4VarBT10 != null) {
                                                        }
                                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            ktVar = (kt) objPrevious2;
                                            if (ktVar != null) {
                                            }
                                        }
                                    } else {
                                        p83.j jVarC18 = fVar.C9();
                                        listIterator = jVarC18.listIterator(((p52.b) jVarC18).B());
                                        while (true) {
                                            objPrevious2 = null;
                                            if (listIterator.hasPrevious()) {
                                                break;
                                                break;
                                            }
                                            objPrevious2 = listIterator.previous();
                                            kwVar = (kw) objPrevious2;
                                            if (kwVar instanceof kt) {
                                                ktVar2 = (kt) kwVar;
                                                m0Var = ktVar2.KB;
                                                m0Var.getClass();
                                                if (m0Var instanceof ks) {
                                                    str5 = ktVar2.CG.B;
                                                    h4 h4VarBT11 = gfVar.BT();
                                                    if (h4VarBT11 != null) {
                                                    }
                                                    if (str6 != null ? p70.q.H(str5, str6) : false) {
                                                        continue;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                        ktVar = (kt) objPrevious2;
                                        if (ktVar != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                str12 = null;
            } else {
                d0Var2 = k3Var6 != null ? k3Var6.D : null;
                d0Var3 = c84.d0.CF;
                k3Var = k3Var6;
                if (d0Var2 == d0Var3) {
                    str7 = k3Var6.C;
                    k3Var = null;
                    if (str7 != null) {
                        d5Var3 = new k32.d5(str7);
                        str8 = d5Var3.B;
                        strCJ3 = fVar.CJ();
                        if (!(strCJ3 != null ? p70.q.H(str8, strCJ3) : false)) {
                            d5Var3 = null;
                        }
                        str9 = d5Var3 != null ? d5Var3.B : null;
                        if (str9 != null) {
                            k3Var = (k3) d98.fq.H(lVar, str9);
                        }
                    }
                }
                if ((k3Var != null ? k3Var.D : null) == d0Var) {
                    z10 = k3Var.G;
                    str12 = k3Var.B;
                    if (z10 || ss.B8(str12, gfVar.K())) {
                        k3Var2 = null;
                        if (k3Var != null) {
                            kVar = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar, k3Var.B), new f79.j(dxVarC2, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                            do {
                                next = null;
                                if (!kVar.hasNext()) {
                                    break;
                                }
                                next = kVar.next();
                                k3Var4 = (k3) next;
                                if (k3Var4.D == d0Var3) {
                                    break;
                                }
                            } while (k3Var4.G);
                            k3Var2 = (k3) next;
                        }
                        if (k3Var2 != null) {
                            str12 = k3Var2.B;
                            strCJ2 = fVar.CJ();
                            if ((strCJ2 != null ? p70.q.H(str12, strCJ2) : false) || ss.B8(str12, gfVar.K())) {
                                p83.j jVarC19 = fVar.C9();
                                listIterator = jVarC19.listIterator(((p52.b) jVarC19).B());
                                while (true) {
                                    objPrevious2 = null;
                                    if (listIterator.hasPrevious()) {
                                        break;
                                    }
                                    objPrevious2 = listIterator.previous();
                                    kwVar = (kw) objPrevious2;
                                    if (kwVar instanceof kt) {
                                        ktVar2 = (kt) kwVar;
                                        m0Var = ktVar2.KB;
                                        m0Var.getClass();
                                        if (m0Var instanceof ks) {
                                            str5 = ktVar2.CG.B;
                                            h4 h4VarBT12 = gfVar.BT();
                                            str6 = h4VarBT12 != null ? h4VarBT12.M : null;
                                            if ((str6 != null ? p70.q.H(str5, str6) : false) && (m0Var.equals(lx.CH) || m0Var.equals(lz.CH))) {
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                ktVar = (kt) objPrevious2;
                                if (ktVar != null || (k3Var3 = ktVar.CG) == null) {
                                    str12 = null;
                                } else {
                                    k32.d5 d5Var5 = new k32.d5(k3Var3.B);
                                    if (gfVar.J() != f60.dd.CG || ((kvVarDS = fVar.DS()) != null && !kvVarDS.H)) {
                                        d5Var5 = null;
                                    }
                                    if (d5Var5 != null) {
                                        str12 = d5Var5.B;
                                    } else {
                                        str12 = null;
                                    }
                                }
                            }
                        } else {
                            p83.j jVarC110 = fVar.C9();
                            listIterator = jVarC110.listIterator(((p52.b) jVarC110).B());
                            while (true) {
                                objPrevious2 = null;
                                if (listIterator.hasPrevious()) {
                                    break;
                                    break;
                                }
                                objPrevious2 = listIterator.previous();
                                kwVar = (kw) objPrevious2;
                                if (kwVar instanceof kt) {
                                    ktVar2 = (kt) kwVar;
                                    m0Var = ktVar2.KB;
                                    m0Var.getClass();
                                    if (m0Var instanceof ks) {
                                        str5 = ktVar2.CG.B;
                                        h4 h4VarBT13 = gfVar.BT();
                                        if (h4VarBT13 != null) {
                                        }
                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            ktVar = (kt) objPrevious2;
                            if (ktVar != null) {
                                str12 = null;
                            } else {
                                str12 = null;
                            }
                        }
                    }
                } else {
                    k3Var2 = null;
                    if (k3Var != null) {
                        kVar = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar, k3Var.B), new f79.j(dxVarC2, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                        do {
                            next = null;
                            if (!kVar.hasNext()) {
                                break;
                                break;
                            }
                            next = kVar.next();
                            k3Var4 = (k3) next;
                            if (k3Var4.D == d0Var3) {
                                break;
                                break;
                            }
                        } while (k3Var4.G);
                        k3Var2 = (k3) next;
                    }
                    if (k3Var2 != null) {
                        str12 = k3Var2.B;
                        strCJ2 = fVar.CJ();
                        if (strCJ2 != null ? p70.q.H(str12, strCJ2) : false) {
                            p83.j jVarC111 = fVar.C9();
                            listIterator = jVarC111.listIterator(((p52.b) jVarC111).B());
                            while (true) {
                                objPrevious2 = null;
                                if (listIterator.hasPrevious()) {
                                    break;
                                    break;
                                }
                                objPrevious2 = listIterator.previous();
                                kwVar = (kw) objPrevious2;
                                if (kwVar instanceof kt) {
                                    ktVar2 = (kt) kwVar;
                                    m0Var = ktVar2.KB;
                                    m0Var.getClass();
                                    if (m0Var instanceof ks) {
                                        str5 = ktVar2.CG.B;
                                        h4 h4VarBT14 = gfVar.BT();
                                        if (h4VarBT14 != null) {
                                        }
                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            ktVar = (kt) objPrevious2;
                            if (ktVar != null) {
                                str12 = null;
                            } else {
                                str12 = null;
                            }
                        } else {
                            p83.j jVarC112 = fVar.C9();
                            listIterator = jVarC112.listIterator(((p52.b) jVarC112).B());
                            while (true) {
                                objPrevious2 = null;
                                if (listIterator.hasPrevious()) {
                                    break;
                                    break;
                                }
                                objPrevious2 = listIterator.previous();
                                kwVar = (kw) objPrevious2;
                                if (kwVar instanceof kt) {
                                    ktVar2 = (kt) kwVar;
                                    m0Var = ktVar2.KB;
                                    m0Var.getClass();
                                    if (m0Var instanceof ks) {
                                        str5 = ktVar2.CG.B;
                                        h4 h4VarBT15 = gfVar.BT();
                                        if (h4VarBT15 != null) {
                                        }
                                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            ktVar = (kt) objPrevious2;
                            if (ktVar != null) {
                                str12 = null;
                            } else {
                                str12 = null;
                            }
                        }
                    } else {
                        p83.j jVarC113 = fVar.C9();
                        listIterator = jVarC113.listIterator(((p52.b) jVarC113).B());
                        while (true) {
                            objPrevious2 = null;
                            if (listIterator.hasPrevious()) {
                                break;
                                break;
                            }
                            objPrevious2 = listIterator.previous();
                            kwVar = (kw) objPrevious2;
                            if (kwVar instanceof kt) {
                                ktVar2 = (kt) kwVar;
                                m0Var = ktVar2.KB;
                                m0Var.getClass();
                                if (m0Var instanceof ks) {
                                    str5 = ktVar2.CG.B;
                                    h4 h4VarBT16 = gfVar.BT();
                                    if (h4VarBT16 != null) {
                                    }
                                    if (str6 != null ? p70.q.H(str5, str6) : false) {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        ktVar = (kt) objPrevious2;
                        if (ktVar != null) {
                            str12 = null;
                        } else {
                            str12 = null;
                        }
                    }
                }
            }
        }
        gfVar.T(str12);
        String strCJ5 = fVar.CJ();
        if (strCJ5 != null) {
            k32.d5 d5Var6 = new k32.d5(strCJ5);
            if (!ss.B7(d5Var6.B, this.JZ)) {
                d5Var6 = null;
            }
            String str15 = d5Var6 != null ? d5Var6.B : null;
            if (str15 != null) {
                f89.p.BW(gfVar, new k32.d5(str15).B);
            }
        }
        if (nVar.FS() && !f3Var2.CP.D) {
            ListIterator listIterator3 = ((p84.b) fVar.C9()).listIterator(0);
            while (listIterator3.hasNext()) {
                kw kwVar3 = (kw) listIterator3.next();
                if (kwVar3 instanceof kt) {
                    f88.dx dxVarC3 = fVar.C1();
                    Map map = dxVarC3 != null ? dxVarC3.B : null;
                    if (map == null) {
                        map = p52.bb.CF;
                    }
                    kt ktVar5 = (kt) kwVar3;
                    k3 k3Var7 = ktVar5.CG;
                    k3 k3Var8 = ktVar5.CF;
                    String str16 = k3Var8 != null ? k3Var8.B : null;
                    if (map.containsKey(str16 != null ? new k32.d5(str16) : null)) {
                        if (!ktVar5.K9) {
                            g4 g4Var = d8Var.CJ;
                            String str17 = k3Var7.B;
                            Collection collectionValues3 = g4Var.K.values();
                            collectionValues3.getClass();
                            Collection collection = collectionValues3;
                            if (!collection.isEmpty()) {
                                Iterator it2 = collection.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        String str18 = ((g3) it2.next()).B;
                                        zEquals2 = false;
                                        if (str18 != null) {
                                            zEquals2 = str18.equals(str17);
                                        }
                                    }
                                } while (!zEquals2);
                            }
                        }
                        f89.p.BP(gfVar, k3Var7.B);
                        break;
                    }
                }
            }
        }
        if (this.CN) {
            this.CN = false;
            cjVar.L(new f53.j((byte) 25));
            return;
        }
        f88.dx dxVarC4 = fVar.C1();
        if (dxVarC4 != null) {
            p83.l lVar2 = dxVarC4.B;
            if ((k3Var6 != null ? k3Var6.D : null) != d0Var || gfVar.J() == f60.dd.CK) {
                z = false;
            } else {
                String strC = k3Var6.C();
                z = true;
                if (strC != null && (strC.equals("error") || !c84.g4.B(strC))) {
                    z = false;
                }
            }
            for (Map.Entry entry : fVar.BC().entrySet()) {
                String str19 = ((k32.d5) entry.getKey()).B;
                tp tpVar = (tp) entry.getValue();
                boolean zJ = tpVar.J();
                Set set = tpVar.F;
                String str20 = tpVar.C;
                if (!zJ) {
                    f88.dx dxVarBL = gfVar.BL();
                    k7 k7VarF = tpVar.F();
                    if (k7VarF != null) {
                        String str21 = k7VarF.JX;
                        if (tpVar.BJ == null && set.isEmpty()) {
                            p83.l lVar3 = dxVarBL.B;
                            if (!d98.fq.B4(lVar3, str20)) {
                                String str22 = tpVar.D;
                                if (!lVar3.containsKey(str22 != null ? new k32.d5(str22) : null)) {
                                    List listC = dxVarBL.C();
                                    ArrayList arrayList = new ArrayList();
                                    boolean z12 = false;
                                    for (Object obj : listC) {
                                        if (z12) {
                                            arrayList.add(obj);
                                        } else if (p70.q.H(((k3) obj).B, str21)) {
                                            arrayList.add(obj);
                                            z12 = true;
                                        }
                                    }
                                    List listBT = p52.b2.BT(arrayList, 1);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj2 : listBT) {
                                        k3 k3Var9 = (k3) obj2;
                                        if (k3Var9.D != d0Var || k3Var9.M) {
                                            break;
                                        } else {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        p83.l lVarBC = fVar.BC();
                                        if (lVarBC.isEmpty()) {
                                            collectionValues = lVar3.values();
                                            i = 0;
                                            if (collectionValues instanceof Collection) {
                                                for (k3 k3Var10 : collectionValues) {
                                                    str3 = k3Var10.C;
                                                    if (str3 == null) {
                                                        zEquals = false;
                                                    } else {
                                                        zEquals = str3.equals(str21);
                                                    }
                                                    if (!zEquals) {
                                                    }
                                                }
                                            } else {
                                                while (r16.hasNext()) {
                                                    str3 = k3Var10.C;
                                                    if (str3 == null) {
                                                        zEquals = false;
                                                    } else {
                                                        zEquals = str3.equals(str21);
                                                    }
                                                    if (!zEquals) {
                                                    }
                                                }
                                            }
                                            if (i <= 1) {
                                                String str23 = ((k3) p52.b2.CC(arrayList2)).B;
                                                d5Var2 = new k32.d5(((k3) p52.b2.C1(arrayList2)).B);
                                                if (arrayList2.size() <= 1) {
                                                    d5Var2 = null;
                                                }
                                                tp tpVarB2 = tp.B(tpVar, null, str23, d5Var2 != null ? d5Var2.B : null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -7, 65535);
                                                h4VarBT = gfVar.BT();
                                                if (h4VarBT != null) {
                                                    int i24 = g04.b8.C;
                                                    strCJ = gfVar.CJ();
                                                    if (strCJ != null) {
                                                    }
                                                } else {
                                                    int i210 = g04.b8.C;
                                                    strCJ = gfVar.CJ();
                                                    if (strCJ != null) {
                                                    }
                                                }
                                                gfVar.B3(fVar.BC().BB(new k32.d5(str19), tpVarB2));
                                                g59.b2 b2VarBC = g04.b.BC("placeholder", str20 != null ? new g59.m(str20) : null);
                                                String str24 = tpVarB2.C;
                                                f60.b1.C(gfVar, "hub send now tracks the server's copy of its reply; the reply it was tracking is gone from the chat and the server", b2VarBC, g04.b.BC("reply", str24 != null ? new g59.m(str24) : null));
                                            }
                                        } else {
                                            Iterator it3 = lVarBC.entrySet().iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    Map.Entry entry2 = (Map.Entry) it3.next();
                                                    if (!p70.q.H(((k32.d5) entry2.getKey()).B, str19)) {
                                                        k7 k7VarF2 = ((tp) entry2.getValue()).F();
                                                        String str25 = k7VarF2 != null ? k7VarF2.JX : null;
                                                        if (str25 != null ? str25.equals(str21) : false) {
                                                        }
                                                    }
                                                } else {
                                                    collectionValues = lVar3.values();
                                                    i = 0;
                                                    if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                        while (r16.hasNext()) {
                                                            str3 = k3Var10.C;
                                                            if (str3 == null) {
                                                                zEquals = false;
                                                            } else {
                                                                zEquals = str3.equals(str21);
                                                            }
                                                            if (!zEquals && k3Var10.D == d0Var && !k3Var10.M && (i = i + 1) < 0) {
                                                                p52.v.B2();
                                                                throw null;
                                                            }
                                                        }
                                                    }
                                                    if (i <= 1) {
                                                        String str26 = ((k3) p52.b2.CC(arrayList2)).B;
                                                        d5Var2 = new k32.d5(((k3) p52.b2.C1(arrayList2)).B);
                                                        if (arrayList2.size() <= 1) {
                                                            d5Var2 = null;
                                                        }
                                                        tp tpVarB3 = tp.B(tpVar, null, str26, d5Var2 != null ? d5Var2.B : null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -7, 65535);
                                                        h4VarBT = gfVar.BT();
                                                        if (h4VarBT != null || (str4 = h4VarBT.K) == null) {
                                                            int i211 = g04.b8.C;
                                                            strCJ = gfVar.CJ();
                                                            if (strCJ != null || !g04.b8.N(gfVar, str19, tpVarB3, strCJ)) {
                                                            }
                                                        } else if (!str4.equals(str21)) {
                                                            k3 k3Var11 = (k3) d98.fq.H(lVar3, str21);
                                                            String str27 = k3Var11 != null ? k3Var11.B4 : null;
                                                            if (!(str27 != null ? str4.equals(str27) : false) && B3(tpVarB3) == null) {
                                                                int i212 = g04.b8.C;
                                                                strCJ = gfVar.CJ();
                                                                if (strCJ != null) {
                                                                }
                                                            }
                                                        }
                                                        gfVar.B3(fVar.BC().BB(new k32.d5(str19), tpVarB3));
                                                        g59.b2 b2VarBC2 = g04.b.BC("placeholder", str20 != null ? new g59.m(str20) : null);
                                                        String str28 = tpVarB3.C;
                                                        f60.b1.C(gfVar, "hub send now tracks the server's copy of its reply; the reply it was tracking is gone from the chat and the server", b2VarBC2, g04.b.BC("reply", str28 != null ? new g59.m(str28) : null));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!z || d98.fq.B4(lVar2, str20)) {
                        z8 = false;
                        break;
                    }
                    Long l = tpVar.M;
                    if (l == null) {
                        l = tpVar.N;
                    }
                    if (l == null || !set.isEmpty()) {
                        z8 = false;
                        break;
                    }
                    if (k3Var6 == null) {
                        p99.d.Q("Required value was null.");
                        return;
                    }
                    p78.k kVar2 = new p78.k(new p78.d(p78.t.BZ(d98.fq.H(lVar2, k3Var6.B), new f79.j(dxVarC4, (byte) 3)), new f88.dv(new HashSet(), (byte) 0), (byte) 1));
                    do {
                        if (!kVar2.hasNext()) {
                            z8 = false;
                            break;
                        }
                        str = ((k3) kVar2.next()).B;
                        k7 k7VarF3 = tpVar.F();
                        str2 = k7VarF3 != null ? k7VarF3.JX : null;
                        z8 = true;
                    } while (!(str2 != null ? p70.q.H(str, str2) : false));
                    if (z8 != tpVar.BD) {
                        gfVar.B3(fVar.BC().BB(new k32.d5(str19), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, z8, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1, 65533)));
                    }
                }
            }
        }
        f88.dx dxVarC5 = fVar.C1();
        if (dxVarC5 != null) {
            p83.l lVar4 = dxVarC5.B;
            for (Map.Entry entry3 : fVar.BC().entrySet()) {
                String str29 = ((k32.d5) entry3.getKey()).B;
                tp tpVar2 = (tp) entry3.getValue();
                if (!tpVar2.J() && tpVar2.BJ == null && (tpVar2.B instanceof tq)) {
                    k7 k7VarF4 = tpVar2.F();
                    String str30 = k7VarF4 != null ? k7VarF4.JX : null;
                    k3 k3Var12 = (k3) lVar4.get(str30 != null ? new k32.d5(str30) : null);
                    if (k3Var12 != null) {
                        String str31 = k3Var12.C;
                        String str32 = str31;
                        if (str31 == null) {
                            str32 = "00000000-0000-4000-8000-000000000000";
                        }
                        tpVarB = tp.B(tpVar2, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, str32, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, Integer.MAX_VALUE, 65535);
                    } else {
                        String str33 = tpVar2.BB;
                        if (str33 != null && (!d98.fq.B4(lVar4, str33))) {
                            if (!f3Var2.CK.J) {
                                k3 k3Var13 = (k3) p52.b2.C3(dxVarC5.C());
                                if ((k3Var13 != null ? k3Var13.D : null) == d0Var) {
                                }
                            }
                            tpVarB = tp.B(tpVar2, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, true, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1, 65534);
                        }
                    }
                    if (!tpVarB.equals(tpVar2)) {
                        gfVar.B3(fVar.BC().BB(new k32.d5(str29), tpVarB));
                    }
                }
            }
        }
        g04.b3 b3VarK = cjVar.K();
        Long lBX = nVar.BX();
        g04.b8.BM(gfVar, b3VarK, lBX != null ? lBX.longValue() : cjVar.H.G, new d3.dd((byte) 26), new f53.ch(1, this, null, "", "c4682637cbfd", 0, (byte) 24), new hc(this, (byte) 21), new gl(this, (byte) 0), d8Var.CH);
        p83.l lVarBC2 = fVar.BC();
        p51.k kVar3 = this.K0;
        String str34 = null;
        if (kVar3 != null && (d5Var = (k32.d5) kVar3.CF) != null) {
            str34 = d5Var.B;
        }
        tp tpVar3 = (tp) lVarBC2.get(str34 != null ? new k32.d5(str34) : null);
        if (tpVar3 != null && tpVar3.J()) {
            B5(true);
            this.K0 = null;
            Collection collectionValues4 = fVar.BC().values();
            if (!(collectionValues4 instanceof Collection) || !collectionValues4.isEmpty()) {
                Iterator it4 = collectionValues4.iterator();
                while (it4.hasNext()) {
                    if (!((tp) it4.next()).J()) {
                        this.CJ = false;
                        break;
                    }
                }
            }
        }
        kv kvVarDS2 = fVar.DS();
        if (kvVarDS2 == null || !this.CJ) {
            kvVarDS2 = null;
        }
        if (kvVarDS2 != null && (gkVar = this.CH) != null && (entryB4 = B4(gkVar)) != null) {
            if (((tp) entryB4.getValue()).B5 != null) {
                entryB4 = null;
            }
            if (entryB4 != null) {
                gfVar.B3(fVar.BC().BB(entryB4.getKey(), tp.B((tp) entryB4.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, new f88.p(kvVarDS2.D, kvVarDS2.C, false), null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -33554433, 65535)));
            }
        }
        if (this.CH != null || !gfVar.B7().B) {
            this.K3 = false;
        }
        if (this.CJ || this.K3 || fVar.DS() == null) {
            return;
        }
        this.K2.Z();
        kv kvVarDS3 = gfVar.B.DS();
        if (kvVarDS3 != null) {
            g04.b8.BH(gfVar, kq.CH, kvVarDS3.D);
        }
        g04.b8.J(gfVar);
    }

    public final void B0(f60.d8 d8Var, String str) {
        gf gfVar = (gf) this.CG;
        cj cjVar = (cj) this.CF;
        f07.bv.B0(gfVar, d8Var, cjVar.K(), str);
        f60.dq dqVarF = f60.gz.F(gfVar, d8Var);
        if (dqVarF != null) {
            cjVar.C(dqVarF);
        }
    }

    public final boolean B1(gk gkVar) {
        tp tpVar;
        k7 k7VarF;
        Map.Entry entryB4 = B4(gkVar);
        return (entryB4 == null || (tpVar = (tp) entryB4.getValue()) == null || (k7VarF = tpVar.F()) == null || !k7VarF.K2 || tpVar.K != null || p70.q.H(tpVar.C, gkVar.C)) ? false : true;
    }

    public final void B2() {
        Object next;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        kv kvVarDS = fVar.DS();
        if (kvVarDS != null) {
            this.K2.Z();
            g04.b8.BG(gfVar, this.JX, false);
            g04.b8.BH(gfVar, kq.CH, kvVarDS.D);
            Iterator it = fVar.BC().entrySet().iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                Long lH = ((tp) ((Map.Entry) next).getValue()).H();
                long j = kvVarDS.D;
                if (lH != null && lH.longValue() == j) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            this.K0 = entry != null ? new p51.k(entry.getKey(), Long.valueOf(((cj) this.CF).K().F)) : null;
        }
    }

    public final String B3(tp tpVar) {
        p83.l lVar;
        gk gkVar;
        k3 k3Var;
        gf gfVar = (gf) this.CG;
        k7 k7VarF = tpVar.F();
        String str = k7VarF != null ? k7VarF.JX : null;
        k32.d5 d5Var = str != null ? new k32.d5(str) : null;
        String str2 = d5Var != null ? d5Var.B : null;
        if (str2 != null) {
            String strC3 = gfVar.C3();
            if (strC3 != null ? str2.equals(strC3) : false) {
                return null;
            }
        }
        f88.dx dxVarC1 = gfVar.B.C1();
        if (dxVarC1 == null || (lVar = dxVarC1.B) == null || (gkVar = this.CH) == null || (k3Var = (k3) d98.fq.H(lVar, gkVar.B)) == null) {
            return null;
        }
        k32.d5 d5Var2 = new k32.d5(k3Var.B);
        k3 k3Var2 = (k3) d98.fq.H(lVar, tpVar.C);
        if (k3Var2 == null || k3Var2.F >= k3Var.F) {
            d5Var2 = null;
        }
        if (d5Var2 != null) {
            return d5Var2.B;
        }
        return null;
    }

    public final Map.Entry B4(gk gkVar) {
        Object next;
        Iterator it = ((gf) this.CG).B.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            String str = ((k32.d5) entry.getKey()).B;
            tp tpVar = (tp) entry.getValue();
            if (!tpVar.J()) {
                if (p70.q.H(str, gkVar.C) || p70.q.H(tpVar.C, gkVar.C)) {
                    break;
                }
                k7 k7VarF = tpVar.F();
                String str2 = k7VarF != null ? k7VarF.JX : null;
                if (str2 != null ? str2.equals(gkVar.B) : false) {
                    break;
                }
            }
        }
        return (Map.Entry) next;
    }

    public final void B5(boolean z) {
        gf gfVar = (gf) this.CG;
        p51.k kVar = this.K0;
        if (kVar == null) {
            return;
        }
        String str = ((k32.d5) kVar.CF).B;
        g59.b2 b2Var = new g59.b2("msAfterConfirmed", Long.valueOf(((cj) this.CF).K().F - ((Number) kVar.CG).longValue()));
        g59.m mVar = new g59.m("TURN_CANCELED");
        if (!this.K1) {
            mVar = null;
        }
        g59.b2 b2VarBC = g04.b.BC("effect", mVar);
        tp tpVar = (tp) d98.fq.H(gfVar.B.BC(), str);
        String str2 = tpVar != null ? tpVar.C : null;
        g59.b2[] b2VarArr = (g59.b2[]) Arrays.copyOf(new g59.b2[]{b2Var, b2VarBC, g04.b.BC("reply", str2 != null ? new g59.m(str2) : null)}, 3);
        if (z) {
            f60.b1.C(gfVar, "hub stop: turn closed", b2VarArr);
        } else {
            f60.b1.C(gfVar, "hub stop: turn still open", b2VarArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B6(k3 k3Var) {
        Object objPrevious;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        if (((p52.b) fVar.C9()).isEmpty()) {
            return;
        }
        p83.j jVarC9 = fVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && m0Var.XT()) {
                    k3 k3Var2 = ktVar.CF;
                    String str = k3Var2 != null ? k3Var2.B : null;
                    k32.d5 d5Var = str != null ? new k32.d5(str) : null;
                    String str2 = d5Var != null ? d5Var.B : null;
                    if (str2 != null ? str2.equals(k3Var.B) : false) {
                        break;
                    }
                    String str3 = k3Var.B4;
                    boolean zEquals = false;
                    if (str2 == null) {
                        if (str3 == null) {
                            zEquals = true;
                        }
                    } else if (str3 != null) {
                        zEquals = str2.equals(str3);
                    }
                    if (zEquals) {
                        break;
                    }
                }
            }
        }
        kt ktVar2 = (kt) objPrevious;
        if (ktVar2 == null) {
            return;
        }
        f89.p.BT(gfVar, ktVar2.CG.B, ((cj) this.CF).K());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final kt B7(gk gkVar) {
        Object objPrevious;
        p83.j jVarC9 = ((gf) this.CG).B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && m0Var.XP()) {
                    if (p70.q.H(ktVar.CG.B, gkVar.C)) {
                        break;
                    }
                    String strF = ktVar.F();
                    if (strF != null ? strF.equals(gkVar.B) : false) {
                        break;
                    }
                }
            }
        }
        return (kt) objPrevious;
    }

    public final kt B8(gk gkVar) {
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        String str = gkVar.C;
        String str2 = gkVar.B;
        p51.k kVar = (p51.k) this.K6.remove(new k32.d5(str));
        if (kVar == null) {
            return null;
        }
        if (d98.fq.B4(gfVar.BL().B, str2)) {
            kVar = null;
        }
        if (kVar == null) {
            return null;
        }
        kt ktVar = (kt) kVar.CF;
        String str3 = (String) kVar.CG;
        gfVar.BZ(((p84.b) ((p84.b) fVar.C9()).BS(new f78.b7(gkVar, (byte) 13))).add((Object) ktVar));
        fVar.G.Q(p52.v.S(v5.B(str2.concat("#0"), str2, 0, str3, true, p52.b9.CF, false)));
        return ktVar;
    }

    public final void B9(gk gkVar, boolean z, boolean z8) {
        gf gfVar = (gf) this.CG;
        String str = gkVar != null ? gkVar.B : null;
        gk gkVar2 = this.CH;
        String str2 = gkVar2 != null ? gkVar2.B : null;
        boolean zEquals = false;
        if (str == null) {
            if (str2 == null) {
                zEquals = true;
            }
        } else if (str2 != null) {
            zEquals = str.equals(str2);
        }
        if (!zEquals) {
            gfVar.M.setValue(p52.bc_.CF);
        }
        if (!z) {
            gkVar = null;
        }
        this.CH = gkVar;
        this.CJ = z8;
        if (gkVar == null) {
            g04.b8.H(gfVar);
        }
        if (this.CH == null) {
            this.CL = null;
        }
    }

    public final ArrayList BB() {
        p83.j jVarC9 = ((gf) this.CG).B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            m0 m0Var = ktVar.KB;
            m0Var.getClass();
            if (!(m0Var instanceof ks) && ktVar.KB.XP()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            kt ktVar2 = (kt) obj3;
            String strF = ktVar2.F();
            gk gkVar = strF != null ? new gk(new k32.d5(strF).B, ktVar2.CG.B) : null;
            if (gkVar != null) {
                arrayList3.add(gkVar);
            }
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList3, p52.v.V(this.CH));
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayListCZ.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj4 = arrayListCZ.get(i39);
            i39++;
            if (ss.B2(((gk) obj4).B, hashSet)) {
                arrayList4.add(obj4);
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x0119  */
    public final void T(kt ktVar, dl dlVar, ClaudeApiError$OtherApiError claudeApiError$OtherApiError) {
        boolean z;
        boolean z8;
        boolean zH;
        f88.cw cqVar;
        boolean zBooleanValue;
        kv kvVarDS;
        tp tpVar;
        com.anthropic.claude.api.errors.b bVarB;
        Long lK;
        dl dlVar2;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        cj cjVar = (cj) this.CF;
        String str = dlVar.B;
        String str2 = dlVar.B;
        String str3 = dlVar.C;
        Throwable th = dlVar.R;
        Boolean bool = dlVar.J;
        b58.dv dvVar = dlVar.D;
        if (str.equals("interrupted") && (dlVar2 = cjVar.B6.CN) != null) {
            T(ktVar, dlVar2, null);
            return;
        }
        boolean z10 = ktVar.JZ;
        k3 k3Var = ktVar.CG;
        if (!z10) {
            z = p70.q.H(bool, Boolean.TRUE);
        }
        d6 d6Var = cjVar.B6;
        ct ctVar = cjVar.B2;
        d6 d6Var2 = cjVar.B6;
        if (d6Var.V(dlVar)) {
            Throwable th2 = dlVar.P;
            Boolean boolB5 = null;
            if (th2 != null) {
                q14.w wVar = f70.v.B;
                boolB5 = f70.v.B5(th2);
            }
            ((gf) d6Var.CG).B.N.W(boolB5, z);
            ((cj) d6Var.CF).B(new b6(d6Var, boolB5, (byte) 5));
        }
        ctVar.getClass();
        if (dlVar.D() || ctVar.K1) {
            ctVar.W();
        }
        if ((z && d6Var2.V(dlVar)) || (((cj) d6Var2.CF).C.K && (lK = m.K(dlVar)) != null && lK.longValue() == 5)) {
            IllegalStateException illegalStateException = new IllegalStateException("refused for this attempt alone");
            com.anthropic.claude.api.errors.b bVarB2 = dlVar.B();
            B0(new f60.d4(ktVar.D(), (com.anthropic.claude.api.errors.b) null, (f88.cw) new f88.cq(illegalStateException, null, null, bVarB2 != null ? new f88.ct(bVarB2, false, 14) : null, 6), (f60.d6) null, z, false, false, false, 470), k3Var.B);
            return;
        }
        if (this.K7 || str.equals("interrupted")) {
            z8 = true;
        } else {
            if (p70.q.H(dvVar != null ? (String) dvVar.CF : null, "ccrproxy_rewind_cancelled")) {
                z8 = true;
            } else {
                z8 = false;
                if (dvVar == null && fVar.DS() != null && !ctVar.K1) {
                    z8 = true;
                }
            }
        }
        String str4 = dvVar != null ? (String) dvVar.CG : null;
        if (p70.q.H(str4, "StreamError")) {
            zH = false;
        } else if (p70.q.H(str4, "ConnectError")) {
            zH = true;
            if (!p70.q.H(bool, Boolean.TRUE) && !p52.v.T((String) dvVar.CF, (String) dvVar.CH).contains("mutation_session_sender_mismatch") && (!dlVar.J() || str.equals("not_found"))) {
                zH = false;
            }
        } else {
            zH = p70.q.H(bool, Boolean.TRUE);
        }
        boolean z11 = zH && ((bVarB = dlVar.B()) == null || !f60.gz.G(bVarB));
        String strD = ktVar.D();
        com.anthropic.claude.api.errors.b bVarB3 = claudeApiError$OtherApiError;
        if (claudeApiError$OtherApiError == null) {
            bVarB3 = dlVar.B();
        }
        if (z8 || (dvVar == null && str3 == null && str2.equals("server"))) {
            bVarB3 = null;
        }
        if (z8) {
            cqVar = f88.cv.CH;
        } else if (claudeApiError$OtherApiError != null) {
            cqVar = new f88.ct(claudeApiError$OtherApiError, false, 14);
        } else {
            if (!dlVar.D()) {
                cqVar = null;
                if (p70.q.H(dvVar != null ? (String) dvVar.CG : null, "HubDeviceSigner")) {
                    if (th == null) {
                        p99.d.Q("Required value was null.");
                        return;
                    }
                    String str5 = dvVar != null ? (String) dvVar.CH : null;
                    if (str5 == null) {
                        str5 = "";
                    }
                    cqVar = new f88.cq(th, null, new f88.cp("hub_device_signing_gave_up", str5), null, 10);
                }
            } else {
                if (th == null) {
                    p99.d.Q("Required value was null.");
                    return;
                }
                cqVar = new f88.cq(th, null, new f88.cp("hub_not_sent_after_check", (String) p52.v.T("not_proved", "late", "behind", "not_proved").get(dvVar != null ? (int) dvVar.CJ : 0)), null, 10);
            }
            if (cqVar == null) {
                if (dvVar == null && str3 == null && str2.equals("server")) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("the hub returned the message unsent");
                    Boolean bool2 = dlVar.K;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                        if (dlVar.F != 1) {
                            zBooleanValue = false;
                        }
                    }
                    cqVar = new f88.cq(illegalStateException2, Boolean.valueOf(zBooleanValue), null, null, 12);
                } else {
                    cqVar = dlVar.F();
                }
            }
        }
        f60.d4 d4Var = new f60.d4(strD, bVarB3, cqVar, (f60.d6) null, z11, (th != null || z11 || (d6Var2.B2() && z)) ? false : true, false, d6Var2.V(dlVar), 146);
        if ((z8 || ((tpVar = (tp) d98.fq.H(fVar.BC(), k3Var.B)) != null && tpVar.D())) && !p70.q.H(bool, Boolean.TRUE)) {
            g4 g4Var = cjVar.B7.CJ;
            g4Var.J(g4Var.N, m.D);
        }
        if (z8 && (kvVarDS = fVar.DS()) != null) {
            g04.b8.BQ(gfVar, kvVarDS.D);
        }
        B0(d4Var, k3Var.B);
    }

    public final boolean V(kt ktVar) {
        if ((!this.CN && !((cj) this.CF).B8.BB()) || ktVar.CF != null) {
            return false;
        }
        String str = ktVar.CG.B;
        String str2 = this.CP;
        return str2 != null ? p70.q.H(str, str2) : false;
    }

    public final boolean W(gk gkVar) {
        gk gkVar2 = this.CH;
        return gkVar2 == null || p70.q.H(gkVar2.B, gkVar.B);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    public final void Z(gk gkVar) {
        k3 k3Var;
        String strC;
        k7 k7VarF;
        boolean z;
        int i;
        int i24;
        int i39;
        tp tpVarB;
        boolean z8;
        p83.l lVar;
        String str = gkVar.B;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        if (B1(gkVar)) {
            return;
        }
        kt ktVarB7 = B7(gkVar);
        if (ktVarB7 != null) {
            ss.B0(ktVarB7.CG.B, this.K5);
        }
        Map.Entry entryB4 = B4(gkVar);
        if (entryB4 != null) {
            String str2 = ((k32.d5) entryB4.getKey()).B;
            tp tpVar = (tp) entryB4.getValue();
            f88.dx dxVarC1 = fVar.C1();
            if (dxVarC1 == null || (lVar = dxVarC1.B) == null || (k3Var = (k3) d98.fq.H(lVar, gkVar.C)) == null) {
                k3Var = null;
            } else if (ss.B8(k3Var.B, tpVar.F)) {
                k3Var = null;
            }
            Map map = p52.bb.CF;
            if (k3Var == null) {
                f88.dx dxVarC2 = fVar.C1();
                Map map2 = dxVarC2 != null ? dxVarC2.B : null;
                if (map2 == null) {
                    map2 = map;
                }
                String str3 = tpVar.D;
                if (map2.containsKey(str3 != null ? new k32.d5(str3) : null)) {
                    return;
                }
            }
            if (k3Var == null) {
                p83.l lVarBC = fVar.BC();
                k32.d5 d5Var = new k32.d5(str2);
                f88.dx dxVarC3 = fVar.C1();
                Map map3 = dxVarC3 != null ? dxVarC3.B : null;
                if (map3 == null) {
                    map3 = map;
                }
                k3 k3Var2 = (k3) map3.get(new k32.d5(str));
                if (k3Var2 == null) {
                    k7VarF = tpVar.F();
                    z = false;
                    if (k7VarF != null) {
                        i = 1;
                        i24 = -1073741825;
                        i39 = 65535;
                        if (!k7VarF.K2) {
                            z = !tpVar.BC || tpVar.BB == null;
                            i = 0;
                            i24 = -1;
                            i39 = 65534;
                        }
                    } else {
                        if (tpVar.BC) {
                        }
                        i = 0;
                        i24 = -1;
                        i39 = 65534;
                    }
                    tpVarB = tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, i, null, z, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, i24, i39);
                } else {
                    if (k3Var2.M) {
                        k3Var2 = null;
                    }
                    if (k3Var2 != null) {
                        h4 h4VarBT = gfVar.BT();
                        if (h4VarBT != null && h4VarBT.B == f60.dd.CK) {
                            String str4 = h4VarBT.K;
                            k3 k3Var3 = (k3) map3.get(str4 != null ? new k32.d5(str4) : null);
                            z8 = (k3Var3 != null ? k3Var3.F : -1) < k3Var2.F;
                        }
                        tpVarB = tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, z8 ? 2 : 1, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1073741825, 65535);
                    } else {
                        k7VarF = tpVar.F();
                        z = false;
                        if (k7VarF != null) {
                            i = 1;
                            i24 = -1073741825;
                            i39 = 65535;
                            if (!k7VarF.K2) {
                                if (tpVar.BC) {
                                }
                                i = 0;
                                i24 = -1;
                                i39 = 65534;
                            }
                        } else {
                            if (tpVar.BC) {
                            }
                            i = 0;
                            i24 = -1;
                            i39 = 65534;
                        }
                        tpVarB = tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, i, null, z, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, i24, i39);
                    }
                }
                gfVar.B3(lVarBC.BB(d5Var, tpVarB));
            }
            if (k3Var == null) {
                f88.dx dxVarC4 = fVar.C1();
                p83.l lVar2 = dxVarC4 != null ? dxVarC4.B : null;
                if (lVar2 != null) {
                    map = lVar2;
                }
                if (map.containsKey(new k32.d5(str))) {
                    f89.p.CL(gfVar, p52.v.B1(new k32.d5(str2)), new cx1(gkVar, (byte) 11));
                }
            }
            if (tpVar.BG > 0) {
                if (k3Var == null || ((strC = k3Var.C()) != null && p79.b5.C5(strC, "user_canceled", false))) {
                    g04.b8.X(gfVar, str2);
                }
            }
        }
    }
}
