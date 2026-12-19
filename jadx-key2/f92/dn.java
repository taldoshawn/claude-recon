package f92;

import com.anthropic.claude.api.result.ChangeDroppedAtSignInException;
import d54.ss;
import e92.kl;
import f60.hx;
import f60.hz;
import f60.j0;
import f60.j1;
import f60.jn;
import f60.k0;
import f62.jd;
import f88.k3;
import f88.k5;
import f88.k7;
import f88.kk;
import f88.kt;
import f88.kx;
import f88.l2;
import f88.l3;
import f88.l4;
import f88.l5;
import f88.l6;
import f88.lt;
import f88.m3;
import f88.m4;
import f88.m9;
import f88.n7;
import f88.pk;
import f88.tp;
import f88.v0;
import f88.vl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class dn extends q {
    public final bb CH;
    public final b14.k CJ;
    public final String CK;
    public d89.fk CL;
    public f80.d CM;
    public List CN;
    public pk CP;
    public boolean JX;
    public kx JZ;
    public boolean K0;
    public final p51.p K1;
    public final p51.p K2;
    public boolean K3;
    public f75.d K4;
    public p51.k K5;

    public dn(cj cjVar) {
        super(cjVar);
        this.CH = new bb(cjVar);
        b14.k kVar = new b14.k();
        kVar.CH = cjVar;
        kVar.CJ = cjVar.J();
        kVar.CL = new f34.g(kVar);
        this.CJ = kVar;
        this.CK = m.R(cjVar.H);
        this.CN = p52.b9.CF;
        this.K1 = p51.j.D(new c8(cjVar, (byte) 2));
        this.K2 = p51.j.D(new f67.v(this, (byte) 25));
        this.K4 = h47.d.BQ(null);
    }

    public static final g59.m B1(dn dnVar) {
        k5 k5Var = ((gf) dnVar.CG).BL().F().F;
        String str = k5Var != null ? k5Var.C : null;
        g59.m mVar = str != null ? new g59.m(str) : null;
        return mVar == null ? new g59.m("none") : mVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:143:0x021f  */
    /* JADX WARN: Code duplicated, block: B:152:0x024c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0255  */
    /* JADX WARN: Code duplicated, block: B:157:0x0263  */
    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:161:0x0278  */
    /* JADX WARN: Code duplicated, block: B:163:0x027b  */
    /* JADX WARN: Code duplicated, block: B:165:0x027f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0293  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:220:0x0349  */
    /* JADX WARN: Code duplicated, block: B:222:0x0350  */
    /* JADX WARN: Code duplicated, block: B:225:0x0354  */
    /* JADX WARN: Code duplicated, block: B:227:0x0358  */
    /* JADX WARN: Code duplicated, block: B:229:0x035d  */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:237:0x0380 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x0382  */
    /* JADX WARN: Code duplicated, block: B:240:0x0385  */
    /* JADX WARN: Code duplicated, block: B:243:0x038c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0392  */
    /* JADX WARN: Code duplicated, block: B:247:0x039a  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:265:0x03da  */
    /* JADX WARN: Code duplicated, block: B:270:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:275:0x0412  */
    /* JADX WARN: Code duplicated, block: B:278:0x0420  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:282:0x0438  */
    /* JADX WARN: Code duplicated, block: B:285:0x0443 A[LOOP:5: B:283:0x043d->B:285:0x0443, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:290:0x045e  */
    /* JADX WARN: Code duplicated, block: B:295:0x0479  */
    /* JADX WARN: Code duplicated, block: B:297:0x0480  */
    /* JADX WARN: Code duplicated, block: B:300:0x048c A[EDGE_INSN: B:300:0x048c->B:301:0x048d BREAK  A[LOOP:7: B:296:0x047e->B:579:?]] */
    /* JADX WARN: Code duplicated, block: B:304:0x0499 A[LOOP:8: B:302:0x0493->B:304:0x0499, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:306:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:308:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:310:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:312:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:315:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:319:0x0502  */
    /* JADX WARN: Code duplicated, block: B:322:0x0508  */
    /* JADX WARN: Code duplicated, block: B:325:0x0525  */
    /* JADX WARN: Code duplicated, block: B:327:0x052a  */
    /* JADX WARN: Code duplicated, block: B:329:0x052d  */
    /* JADX WARN: Code duplicated, block: B:331:0x0533  */
    /* JADX WARN: Code duplicated, block: B:333:0x0539  */
    /* JADX WARN: Code duplicated, block: B:336:0x053e  */
    /* JADX WARN: Code duplicated, block: B:337:0x0552  */
    /* JADX WARN: Code duplicated, block: B:339:0x0556  */
    /* JADX WARN: Code duplicated, block: B:343:0x055d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0579  */
    /* JADX WARN: Code duplicated, block: B:347:0x0580  */
    /* JADX WARN: Code duplicated, block: B:349:0x0586  */
    /* JADX WARN: Code duplicated, block: B:351:0x058c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0596  */
    /* JADX WARN: Code duplicated, block: B:358:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:361:0x05af  */
    /* JADX WARN: Code duplicated, block: B:364:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:367:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:369:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:371:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:373:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:375:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:378:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:381:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:384:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:387:0x0603  */
    /* JADX WARN: Code duplicated, block: B:390:0x060f  */
    /* JADX WARN: Code duplicated, block: B:393:0x0618  */
    /* JADX WARN: Code duplicated, block: B:396:0x0627  */
    /* JADX WARN: Code duplicated, block: B:398:0x062b  */
    /* JADX WARN: Code duplicated, block: B:400:0x0631  */
    /* JADX WARN: Code duplicated, block: B:403:0x0636  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:410:0x0657  */
    /* JADX WARN: Code duplicated, block: B:418:0x067b  */
    /* JADX WARN: Code duplicated, block: B:424:0x068c  */
    /* JADX WARN: Code duplicated, block: B:427:0x0693  */
    /* JADX WARN: Code duplicated, block: B:428:0x069b  */
    /* JADX WARN: Code duplicated, block: B:430:0x069e  */
    /* JADX WARN: Code duplicated, block: B:432:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:434:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:437:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:439:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:443:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:489:0x0343 A[EDGE_INSN: B:489:0x0343->B:218:0x0343 BREAK  A[LOOP:0: B:16:0x006c->B:531:0x006c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:500:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:? A[LOOP:2: B:263:0x03d4->B:562:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x042a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:570:? A[LOOP:4: B:276:0x041a->B:570:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0458 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:65:0x010c  */
    /* JADX WARN: Code duplicated, block: B:67:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123  */
    /* JADX WARN: Code duplicated, block: B:78:0x012b  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x024c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:161:0x0278, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0088, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x0358, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x0382, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:432:0x06a2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r3v1, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.util.Map, p83.l] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.Map, p83.l] */
    @Override // f92.q
    public final void B() {
        h9.cj cjVar;
        f88.f1 f1VarZ;
        g04.f fVar;
        ListIterator listIterator;
        boolean zHasNext;
        j jVar;
        String strP;
        p83.j jVarD;
        Iterator it;
        ArrayList arrayList;
        boolean zIsEmpty;
        ?? DT;
        ArrayList arrayList2;
        k0 k0VarM;
        Iterator it2;
        k0 k0Var;
        String str;
        List list;
        k kVar;
        Iterator it3;
        Long lValueOf;
        Long lValueOf2;
        int size;
        int i;
        Object obj;
        ListIterator listIterator2;
        int size2;
        f04.f4 f4Var;
        cj cjVar2;
        dn dnVar;
        gf gfVar;
        f88.f1 f1VarZ2;
        f60.b5 b5Var;
        c84.k kVarBF;
        j1 j1Var;
        j1 hzVar;
        String str2;
        String str3;
        k32.fh fhVar;
        j1 hzVar2;
        k32.ff ffVar;
        j1 hzVar3;
        k32.dt dtVar;
        j1 hzVar4;
        k0 k0Var2;
        Boolean bool;
        k32.fh fhVar2;
        p pVar;
        k0 k0Var3;
        j1 j1Var2;
        j1 j1Var3;
        j1 j1Var4;
        j1 j1Var5;
        k0 k0VarCH;
        Map mapB0;
        boolean z;
        String strS;
        p51.k kVar2;
        String str4;
        p51.k kVar3;
        p pVar2;
        m3 m3Var;
        m3 m3Var2;
        f88.f1 f1Var;
        d89.fk fkVar;
        f88.f1 f1VarM;
        f80.d dVar;
        k32.d7 d7Var;
        String str5;
        tp tpVar;
        String str6;
        k kVar4;
        j jVarC;
        String str7;
        k0 k0Var4;
        j jVar2;
        j jVar3;
        boolean z8;
        dl dlVar;
        d27.c cVar;
        f60.dj djVarM;
        d27.d dVarBC;
        Throwable th;
        d27.d dVarC;
        d27.c cVar2;
        boolean zJ;
        f60.df dfVar;
        f88.dx dxVarC1;
        tp tpVar2;
        tp tpVar3;
        f88.dx dxVarC2;
        ?? r6;
        tp tpVar4;
        l3 l3Var;
        kx kxVar;
        ?? r7;
        boolean z10;
        k7 k7VarF;
        k kVar5;
        String str8;
        f88.dx dxVarC3;
        kk kkVarF;
        k5 k5Var;
        p51.k kVar6;
        ?? r10;
        f60.dg dgVar = m.C;
        gf gfVar2 = (gf) this.CG;
        g04.f fVar2 = gfVar2.B;
        bb bbVar = this.CH;
        gf gfVar3 = bbVar.C;
        gf gfVar4 = bbVar.C;
        cj cjVar3 = bbVar.B;
        byte b = 0;
        if (!bbVar.S && gfVar3.D().isEmpty() && gfVar3.R() == null) {
            String str9 = bbVar.G;
            boolean zH = false;
            if (str9 != null) {
                tp tpVar5 = (tp) d98.fq.H(gfVar3.B.BC(), str9);
                zH = p70.q.H(tpVar5 != null ? Boolean.valueOf(tpVar5.J()) : null, Boolean.TRUE);
            }
            if (zH) {
                kl klVar = cjVar3.G;
                cjVar = gfVar4.B7;
                f1VarZ = gfVar4.Z();
                fVar = gfVar4.B;
                bbVar.S();
                listIterator = ((p84.b) gfVar4.D()).listIterator(0);
                while (true) {
                    zHasNext = listIterator.hasNext();
                    jVar = j.CF;
                    r10 = 0;
                    ?? r11 = 0;
                    if (zHasNext) {
                        break;
                        break;
                    }
                    kVar4 = (k) listIterator.next();
                    jVarC = kVar4.C();
                    str7 = kVar4.D;
                    k0Var4 = kVar4.B;
                    jVar2 = j.CH;
                    if (jVarC == jVar2) {
                        if ((k0Var4 != null ? k0Var4.G : null) == kx.CJ) {
                            str8 = kVar4.Z;
                            if (str8 != null) {
                                f89.p.CP(gfVar4, str8, true);
                            }
                            kVar4.Z = null;
                        }
                    }
                    jVar3 = j.CG;
                    if (f1VarZ == null) {
                    }
                    if (kVar4.C() == j.CJ) {
                        dlVar = kVar4.K;
                        if (dlVar != null) {
                            dlVar = null;
                        } else {
                            dlVar = null;
                        }
                        if (dlVar == null) {
                            bbVar.C(kVar4);
                        } else {
                            if (dlVar.H()) {
                                bbVar.P.add(kVar4);
                            } else {
                                bbVar.P.add(kVar4);
                            }
                            if (kVar4.R) {
                            }
                            if (str7 != null) {
                                dVarBC = cVar;
                                if (cVar == null) {
                                    th = dlVar.P;
                                    if (!dlVar.J()) {
                                        th = null;
                                    }
                                    if (th == null) {
                                        dVarC = dlVar.C();
                                        if (dVarC instanceof d27.c) {
                                            cVar2 = (d27.c) dVarC;
                                        } else {
                                            cVar2 = null;
                                        }
                                        th = null;
                                        if (cVar2 != null) {
                                            th = cVar2.B;
                                        }
                                    }
                                    if (th != null) {
                                    }
                                    if (dVarBC == null) {
                                        dVarBC = dlVar.C();
                                    }
                                }
                                cjVar3.C(new f60.dk(dVarBC));
                            }
                            if (cVar == null) {
                                djVarM = m.M(dlVar);
                            } else {
                                djVarM = m.M(dlVar);
                            }
                            bbVar.G(kVar4, djVarM);
                        }
                    } else {
                        zJ = bbVar.J(kVar4);
                        dfVar = f60.df.CH;
                        if (zJ) {
                            bbVar.G(kVar4, dfVar);
                        } else if (kVar4.C() == j.CK) {
                            if (!bbVar.L(kVar4)) {
                            }
                            if (!bbVar.L(kVar4)) {
                                cjVar3.V.T("WriteAckedUnstated", "hub acked a change the conversation row does not state");
                            }
                            bbVar.G(kVar4, dfVar);
                            if (str7 != null) {
                                f60.b1.D("hub model write ended", new g59.b2[0]);
                            }
                        } else if (z8) {
                            bbVar.G(kVar4, dfVar);
                        } else if (kVar4.C() != jVar3) {
                            if (bbVar.L(kVar4)) {
                                bbVar.C(kVar4);
                            } else {
                                List list2 = kVar4.M;
                                ArrayList arrayList3 = new ArrayList();
                                while (r20.hasNext()) {
                                    kVar5 = (k) obj;
                                    if (kVar5.K != null) {
                                    }
                                }
                                dxVarC1 = fVar.C1();
                                if (dxVarC1 == null) {
                                }
                                if (kVar4.Q) {
                                    ?? BC = fVar.BC();
                                    String str10 = kVar4.Z;
                                    tpVar4 = (tp) BC.get(str10 != null ? new k32.d5(str10) : null);
                                    if ((tpVar4 != null ? tpVar4.BJ : null) != null) {
                                        kxVar = kx.CG;
                                        l3Var = new l3(kxVar);
                                        if (!p70.q.H(gfVar4.CX(), l3Var)) {
                                            if ((k0Var4 != null ? k0Var4.G : null) != kxVar) {
                                                l3Var = null;
                                            }
                                        }
                                        gfVar4.BH.setValue(l3Var);
                                        bbVar.G(kVar4, dgVar);
                                    }
                                }
                                ?? BC2 = fVar.BC();
                                String str11 = kVar4.Z;
                                tpVar2 = (tp) BC2.get(str11 != null ? new k32.d5(str11) : null);
                                if ((tpVar2 != null ? tpVar2.BJ : null) == null) {
                                }
                                ?? BC3 = fVar.BC();
                                String str12 = kVar4.Z;
                                tpVar3 = (tp) BC3.get(str12 != null ? new k32.d5(str12) : null);
                                if (tpVar3 != null) {
                                }
                                bbVar.G(kVar4, dgVar);
                            }
                        }
                    }
                }
                strP = gfVar4.P();
                if (strP != null) {
                    d7Var = new k32.d7(strP);
                    if (f1VarZ == null) {
                        d7Var = null;
                    }
                    if (d7Var != null) {
                    }
                    if (str5 != null) {
                        String str13 = bbVar.G;
                        if (str13 != null) {
                        }
                        if (!bbVar.J) {
                            if (tpVar != null) {
                                if (f1VarZ != null) {
                                }
                                if (str6 != null ? str6.equals(str5) : false) {
                                    f60.b1.D("hub model selection for a send cleared", new g59.b2[0]);
                                    gfVar4.BB.setValue(null);
                                } else {
                                    f60.b1.D("hub model selection for a send cleared", new g59.b2[0]);
                                    gfVar4.BB.setValue(null);
                                }
                            }
                        } else if (tpVar != null) {
                            if (f1VarZ != null) {
                            }
                            if (str6 != null ? str6.equals(str5) : false) {
                                f60.b1.D("hub model selection for a send cleared", new g59.b2[0]);
                                gfVar4.BB.setValue(null);
                            } else {
                                f60.b1.D("hub model selection for a send cleared", new g59.b2[0]);
                                gfVar4.BB.setValue(null);
                            }
                        }
                        if (gfVar4.P() != null) {
                            bbVar.G = null;
                        } else {
                            bbVar.G = null;
                        }
                    }
                }
                if (gfVar4.Z() != null) {
                    it = jVarD.iterator();
                    while (it.hasNext()) {
                        if (((k) it.next()).C() == jVar) {
                            p83.j jVarD2 = gfVar4.D();
                            arrayList = new ArrayList();
                            while (r16.hasNext()) {
                                if (((k) obj).C() == jVar) {
                                    arrayList.add(obj);
                                }
                            }
                            zIsEmpty = arrayList.isEmpty();
                            DT = p52.b9.CF;
                            if (!zIsEmpty) {
                                listIterator2 = arrayList.listIterator(arrayList.size());
                                while (true) {
                                    if (!listIterator2.hasPrevious()) {
                                        DT = p52.b2.DT(arrayList);
                                        break;
                                    }
                                    if (((k) listIterator2.previous()).D != null) {
                                        listIterator2.next();
                                        size2 = arrayList.size() - listIterator2.nextIndex();
                                        if (size2 == 0) {
                                            break;
                                        }
                                        DT = new ArrayList(size2);
                                        while (listIterator2.hasNext()) {
                                            DT.add(listIterator2.next());
                                        }
                                        break;
                                        break;
                                    }
                                }
                            }
                            arrayList2 = new ArrayList();
                            while (r16.hasNext()) {
                                if (((k) obj).F()) {
                                    arrayList2.add(obj);
                                }
                            }
                            k0VarM = bb.M(arrayList2);
                            if (arrayList.isEmpty()) {
                                k0VarM = null;
                                break;
                            }
                            size = arrayList.size();
                            i = 0;
                            do {
                                if (i >= size) {
                                    k0VarM = null;
                                    break;
                                } else {
                                    obj = arrayList.get(i);
                                    i++;
                                }
                            } while (((k) obj).D == null);
                            it2 = h.CN.iterator();
                            while (it2.hasNext()) {
                                bbVar.R((h) it2.next());
                            }
                            if (k0VarM == null) {
                                break;
                            }
                            j1 j1Var6 = k0VarM.B;
                            j1 j1Var7 = k0VarM.C;
                            boolean z11 = k0VarM.M;
                            str = null;
                            list = null;
                            k0Var = new k0(j1Var6, j1Var7, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, z11, 508);
                            if (k0Var.C()) {
                                k0Var = null;
                            }
                            if (k0Var == null) {
                                break;
                            }
                            kVar = new k(k0Var, r10 == true ? 1 : 0, str, list, 14);
                            it3 = arrayList.iterator();
                            if (!it3.hasNext()) {
                                o80.k.B1();
                                return;
                            }
                            lValueOf = Long.valueOf(((k) it3.next()).S);
                            while (it3.hasNext()) {
                                lValueOf2 = Long.valueOf(((k) it3.next()).S);
                                if (lValueOf.compareTo(lValueOf2) > 0) {
                                    lValueOf = lValueOf2;
                                }
                            }
                            kVar.S = lValueOf.longValue();
                            bbVar.D(kVar);
                            break;
                        }
                    }
                } else {
                    it = jVarD.iterator();
                    while (it.hasNext()) {
                        if (((k) it.next()).C() == jVar) {
                            p83.j jVarD3 = gfVar4.D();
                            arrayList = new ArrayList();
                            for (Object obj2 : jVarD3) {
                                if (((k) obj2).C() == jVar) {
                                    arrayList.add(obj2);
                                }
                            }
                            zIsEmpty = arrayList.isEmpty();
                            DT = p52.b9.CF;
                            if (!zIsEmpty) {
                                listIterator2 = arrayList.listIterator(arrayList.size());
                                while (true) {
                                    if (!listIterator2.hasPrevious()) {
                                        DT = p52.b2.DT(arrayList);
                                        break;
                                    }
                                    if (((k) listIterator2.previous()).D != null) {
                                        listIterator2.next();
                                        size2 = arrayList.size() - listIterator2.nextIndex();
                                        if (size2 == 0) {
                                            break;
                                        }
                                        DT = new ArrayList(size2);
                                        while (listIterator2.hasNext()) {
                                            DT.add(listIterator2.next());
                                        }
                                        break;
                                        break;
                                    }
                                }
                            }
                            arrayList2 = new ArrayList();
                            for (Object obj3 : DT) {
                                if (((k) obj3).F()) {
                                    arrayList2.add(obj3);
                                }
                            }
                            k0VarM = bb.M(arrayList2);
                            if (arrayList.isEmpty()) {
                                k0VarM = null;
                                break;
                            }
                            size = arrayList.size();
                            i = 0;
                            do {
                                if (i >= size) {
                                    k0VarM = null;
                                    break;
                                } else {
                                    obj = arrayList.get(i);
                                    i++;
                                }
                            } while (((k) obj).D == null);
                            it2 = h.CN.iterator();
                            while (it2.hasNext()) {
                                bbVar.R((h) it2.next());
                            }
                            if (k0VarM == null) {
                                break;
                            }
                            j1 j1Var8 = k0VarM.B;
                            j1 j1Var9 = k0VarM.C;
                            boolean z12 = k0VarM.M;
                            str = null;
                            list = null;
                            k0Var = new k0(j1Var8, j1Var9, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, z12, 508);
                            if (k0Var.C()) {
                                k0Var = null;
                            }
                            if (k0Var == null) {
                                break;
                            }
                            kVar = new k(k0Var, r10 == true ? 1 : 0, str, list, 14);
                            it3 = arrayList.iterator();
                            if (!it3.hasNext()) {
                                o80.k.B1();
                                return;
                            }
                            lValueOf = Long.valueOf(((k) it3.next()).S);
                            while (it3.hasNext()) {
                                lValueOf2 = Long.valueOf(((k) it3.next()).S);
                                if (lValueOf.compareTo(lValueOf2) > 0) {
                                    lValueOf = lValueOf2;
                                }
                            }
                            kVar.S = lValueOf.longValue();
                            bbVar.D(kVar);
                            break;
                        }
                    }
                }
                if (f1VarZ != null) {
                    bbVar.J = true;
                    cjVar.setValue(Boolean.FALSE);
                }
                f4Var = bbVar.R;
                cjVar2 = (cj) f4Var.D;
                dnVar = cjVar2.B4;
                gfVar = (gf) f4Var.F;
                f1VarZ2 = gfVar.Z();
                b5Var = null;
                if (f1VarZ2 != null) {
                    f1Var = f1VarZ2;
                    if (f4Var.B) {
                        f1Var = null;
                    }
                    if (f1Var != null) {
                        fkVar = dnVar.CL;
                        if (fkVar != null) {
                            p99.d.Q("Required value was null.");
                            return;
                        }
                        f1VarM = gfVar.M();
                        if (f1VarM != null) {
                            f1Var = f1VarM;
                        }
                        dVar = dnVar.CM;
                        if (dVar != null) {
                            p99.d.Q("Required value was null.");
                            return;
                        }
                        b5Var = new f60.b5(f1Var, (Long) fkVar.D, (Long) fkVar.F, fkVar.B, (c84.k) dVar.CF);
                    }
                }
                f4Var.B = f1VarZ2 != null;
                kVarBF = gfVar.BF();
                if (f1VarZ2 == null) {
                    k0Var2 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
                } else {
                    j1Var = j0.CH;
                    hzVar = hx.CH;
                    if (kVarBF == null) {
                        k0Var2 = (k0) f4Var.H;
                        if (k0Var2 == null) {
                            pVar = (p) f4Var.G;
                            if (pVar != null) {
                                k0Var3 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
                            } else {
                                k0Var3 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
                            }
                            j1Var2 = k0Var3.B;
                            if (!p70.q.H(j1Var2, j1Var)) {
                                j1Var2 = hzVar;
                            }
                            j1Var3 = k0Var3.C;
                            if (!p70.q.H(j1Var3, j1Var)) {
                                j1Var3 = hzVar;
                            }
                            j1Var4 = k0Var3.D;
                            if (!p70.q.H(j1Var4, j1Var)) {
                                j1Var4 = hzVar;
                            }
                            j1Var5 = k0Var3.F;
                            if (!p70.q.H(j1Var5, j1Var)) {
                                j1Var5 = hzVar;
                            }
                            k0Var2 = new k0(j1Var2, j1Var3, j1Var4, j1Var5, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1008);
                        }
                    } else {
                        str2 = kVarBF.G;
                        str3 = null;
                        if (str2 != null) {
                            fhVar2 = new k32.fh(str2);
                            if (fhVar2.B.length() <= 0) {
                                fhVar2 = null;
                            }
                            if (fhVar2 != null) {
                                str3 = fhVar2.B;
                            }
                        }
                        if (str3 != null) {
                        }
                        hzVar2 = hzVar;
                        if (fhVar != null) {
                            hzVar2 = new hz(fhVar);
                        }
                        String str14 = f1VarZ2.G;
                        if (str14 != null) {
                        }
                        hzVar3 = hzVar;
                        if (ffVar != null) {
                            hzVar3 = new hz(ffVar);
                        }
                        String str15 = kVarBF.F;
                        if (str15 != null) {
                        }
                        hzVar4 = hzVar;
                        if (dtVar != null) {
                            hzVar4 = new hz(dtVar);
                        }
                        if (!f1VarZ2.B2.M()) {
                            bool = kVarBF.C;
                            if (bool == null) {
                                bool = Boolean.FALSE;
                                if (!f4Var.C) {
                                    bool = null;
                                }
                            }
                            if (bool != null) {
                                hzVar = new hz(bool);
                            }
                            j1Var = hzVar;
                        }
                        k0Var2 = new k0(hzVar2, hzVar3, hzVar4, j1Var, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1008);
                    }
                }
                if (f1VarZ2 != null) {
                    f4Var.H = k0Var2;
                }
                k0VarCH = gfVar.CH();
                if (k0VarCH == null) {
                    k0VarCH = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
                }
                k0 k0VarB = k0.B(m.H(k0Var2, k0VarCH), null, null, null, null, null, null, false, false, 1007);
                if (f1VarZ2 == null) {
                    mapB0 = gfVar.B0();
                } else {
                    mapB0 = gfVar.B0();
                }
                if (f1VarZ2 == null) {
                }
                strS = gfVar.S();
                if (strS != null) {
                    kVar2 = new p51.k(strS, Boolean.TRUE);
                } else {
                    kVar2 = null;
                    if (f1VarZ2 != null) {
                        str4 = f1VarZ2.D;
                        if (str4 == null) {
                            p pVar3 = (p) f4Var.G;
                            if (pVar3 != null) {
                            }
                            str4 = null;
                            if (kVar3 != null) {
                                str4 = "";
                            }
                        }
                        if (str4 != null) {
                            kVar2 = new p51.k(str4, Boolean.FALSE);
                        }
                    }
                }
                pVar2 = new p(k0VarB, mapB0, z, kVar2);
                if (pVar2.equals((p) f4Var.G)) {
                    f4Var.G = pVar2;
                    cjVar2.B(new n(f4Var, pVar2, b5Var, b));
                } else {
                    f4Var.G = pVar2;
                    cjVar2.B(new n(f4Var, pVar2, b5Var, b));
                }
                bbVar.S = false;
            }
        } else {
            kl klVar2 = cjVar3.G;
            cjVar = gfVar4.B7;
            f1VarZ = gfVar4.Z();
            fVar = gfVar4.B;
            bbVar.S();
            listIterator = ((p84.b) gfVar4.D()).listIterator(0);
            while (true) {
                zHasNext = listIterator.hasNext();
                jVar = j.CF;
                r10 = 0;
                ?? r12 = 0;
                if (zHasNext) {
                    break;
                }
                kVar4 = (k) listIterator.next();
                jVarC = kVar4.C();
                str7 = kVar4.D;
                k0Var4 = kVar4.B;
                jVar2 = j.CH;
                if (jVarC == jVar2) {
                    if ((k0Var4 != null ? k0Var4.G : null) == kx.CJ) {
                        str8 = kVar4.Z;
                        if (str8 != null) {
                            f89.p.CP(gfVar4, str8, true);
                        }
                        kVar4.Z = null;
                    }
                }
                jVar3 = j.CG;
                if (f1VarZ == null && ((Boolean) cjVar.getValue()).booleanValue() && kVar4.C().compareTo(jVar3) <= 0) {
                    z8 = (k0Var4 != null ? k0Var4.G : null) == kx.CH;
                }
                if (kVar4.C() == j.CJ) {
                    dlVar = kVar4.K;
                    if (dlVar != null || (bbVar.L(kVar4) && !kVar4.L)) {
                        dlVar = null;
                    }
                    if (dlVar == null) {
                        bbVar.C(kVar4);
                    } else {
                        if (dlVar.H() || !kVar4.T.C) {
                            bbVar.P.add(kVar4);
                        }
                        cVar = kVar4.R ? new d27.c(new ChangeDroppedAtSignInException()) : null;
                        if (str7 != null) {
                            dVarBC = cVar;
                            if (cVar == null) {
                                th = dlVar.P;
                                if (!dlVar.J()) {
                                    th = null;
                                }
                                if (th == null) {
                                    dVarC = dlVar.C();
                                    if (dVarC instanceof d27.c) {
                                        cVar2 = (d27.c) dVarC;
                                    } else {
                                        cVar2 = null;
                                    }
                                    th = null;
                                    if (cVar2 != null) {
                                        th = cVar2.B;
                                    }
                                }
                                dVarBC = th != null ? com.anthropic.claude.conversation.bardhub.sends.b.BC(cjVar3.F, th) : null;
                                if (dVarBC == null) {
                                    dVarBC = dlVar.C();
                                }
                            }
                            cjVar3.C(new f60.dk(dVarBC));
                        }
                        if (cVar == null && str7 == null) {
                            djVarM = new f60.dg(cVar, null);
                        } else {
                            djVarM = m.M(dlVar);
                        }
                        bbVar.G(kVar4, djVarM);
                    }
                } else {
                    zJ = bbVar.J(kVar4);
                    dfVar = f60.df.CH;
                    if (zJ) {
                        bbVar.G(kVar4, dfVar);
                    } else if (kVar4.C() == j.CK) {
                        if (!bbVar.L(kVar4) || bbVar.K(kVar4.Z)) {
                            if (!bbVar.L(kVar4)) {
                                cjVar3.V.T("WriteAckedUnstated", "hub acked a change the conversation row does not state");
                            }
                            bbVar.G(kVar4, dfVar);
                            if (str7 != null) {
                                f60.b1.D("hub model write ended", new g59.b2[0]);
                            }
                        }
                    } else if (z8) {
                        bbVar.G(kVar4, dfVar);
                    } else if (kVar4.C() != jVar3) {
                        if (bbVar.L(kVar4)) {
                            bbVar.C(kVar4);
                        } else {
                            List list3 = kVar4.M;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj4 : list3) {
                                kVar5 = (k) obj4;
                                if (kVar5.K != null && (kVar5.T.C || kVar5.C().compareTo(jVar2) > 0)) {
                                    arrayList4.add(obj4);
                                }
                            }
                            dxVarC1 = fVar.C1();
                            if (dxVarC1 == null && (r7 = dxVarC1.B) != null) {
                                String str16 = kVar4.Z;
                                if (!r7.containsKey(str16 != null ? new k32.d5(str16) : null)) {
                                    ?? BC4 = fVar.BC();
                                    String str17 = kVar4.Z;
                                    tp tpVar6 = (tp) BC4.get(str17 != null ? new k32.d5(str17) : null);
                                    String str18 = null;
                                    if (tpVar6 != null && (k7VarF = tpVar6.F()) != null) {
                                        if (k7VarF.K2) {
                                            k7VarF = null;
                                        }
                                        if (k7VarF != null) {
                                            str18 = k7VarF.JX;
                                        }
                                    }
                                    z10 = r7.containsKey(str18 != null ? new k32.d5(str18) : null);
                                }
                                if (!arrayList4.isEmpty() && z10) {
                                    if (bbVar.L(new k(m.B(p52.b2.CZ(p52.v.S(kVar4), arrayList4)), null, null, r12 == true ? 1 : 0, 14))) {
                                        bbVar.G(kVar4, dfVar);
                                    }
                                }
                            }
                            if (kVar4.Q) {
                                ?? BC5 = fVar.BC();
                                String str19 = kVar4.Z;
                                tpVar4 = (tp) BC5.get(str19 != null ? new k32.d5(str19) : null);
                                if ((tpVar4 != null ? tpVar4.BJ : null) != null) {
                                    kxVar = kx.CG;
                                    l3Var = new l3(kxVar);
                                    if (!p70.q.H(gfVar4.CX(), l3Var)) {
                                        if ((k0Var4 != null ? k0Var4.G : null) != kxVar) {
                                            l3Var = null;
                                        }
                                    }
                                    gfVar4.BH.setValue(l3Var);
                                    bbVar.G(kVar4, dgVar);
                                }
                            }
                            ?? BC6 = fVar.BC();
                            String str110 = kVar4.Z;
                            tpVar2 = (tp) BC6.get(str110 != null ? new k32.d5(str110) : null);
                            if ((tpVar2 != null ? tpVar2.BJ : null) == null && klVar2.B && kVar4.M.isEmpty()) {
                                kVar4.H(jVar);
                            } else {
                                ?? BC7 = fVar.BC();
                                String str111 = kVar4.Z;
                                tpVar3 = (tp) BC7.get(str111 != null ? new k32.d5(str111) : null);
                                if (tpVar3 != null || ((tpVar3.BJ != null && tpVar3.J()) || cjVar3.B8.BB())) {
                                    bbVar.G(kVar4, dgVar);
                                } else {
                                    ?? BC8 = fVar.BC();
                                    String str20 = kVar4.Z;
                                    tp tpVar7 = (tp) BC8.get(str20 != null ? new k32.d5(str20) : null);
                                    if (tpVar7 == null || !tpVar7.J()) {
                                        if (!gfVar4.J().D() && (dxVarC2 = fVar.C1()) != null && (r6 = dxVarC2.B) != null) {
                                            String str21 = kVar4.Z;
                                            k3 k3Var = (k3) r6.get(str21 != null ? new k32.d5(str21) : null);
                                            if (k3Var == null || !k3Var.G) {
                                            }
                                        }
                                    }
                                    if (kVar4.N) {
                                        if (!kVar4.P) {
                                            bbVar.B(new b4(bbVar, kVar4, b));
                                        }
                                        kVar4.P = true;
                                    } else {
                                        bbVar.G(kVar4, dgVar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            strP = gfVar4.P();
            if (strP != null) {
                d7Var = new k32.d7(strP);
                if (f1VarZ == null) {
                    d7Var = null;
                }
                str5 = d7Var != null ? d7Var.B : null;
                if (str5 != null) {
                    String str112 = bbVar.G;
                    tpVar = str112 != null ? (tp) d98.fq.H(fVar.BC(), new k32.d5(str112).B) : null;
                    if (!bbVar.J && klVar2.B && bbVar.G == null) {
                        bbVar.P(str5, f60.fz.CF, true);
                    } else if (tpVar != null) {
                        str6 = f1VarZ != null ? f1VarZ.F : null;
                        if ((str6 != null ? str6.equals(str5) : false) || bbVar.K(bbVar.G)) {
                            f60.b1.D("hub model selection for a send cleared", new g59.b2[0]);
                            gfVar4.BB.setValue(null);
                        }
                    }
                    if (gfVar4.P() != null || tpVar == null || tpVar.J()) {
                        bbVar.G = null;
                    }
                }
            }
            if ((gfVar4.Z() != null || cjVar3.B8.CP.D) && ((jVarD = gfVar4.D()) == null || !jVarD.isEmpty())) {
                it = jVarD.iterator();
                while (it.hasNext()) {
                    if (((k) it.next()).C() == jVar) {
                        p83.j jVarD4 = gfVar4.D();
                        arrayList = new ArrayList();
                        while (r16.hasNext()) {
                            if (((k) obj2).C() == jVar) {
                                arrayList.add(obj2);
                            }
                        }
                        zIsEmpty = arrayList.isEmpty();
                        DT = p52.b9.CF;
                        if (!zIsEmpty) {
                            listIterator2 = arrayList.listIterator(arrayList.size());
                            while (true) {
                                if (!listIterator2.hasPrevious()) {
                                    DT = p52.b2.DT(arrayList);
                                    break;
                                }
                                if (((k) listIterator2.previous()).D != null) {
                                    listIterator2.next();
                                    size2 = arrayList.size() - listIterator2.nextIndex();
                                    if (size2 == 0) {
                                        break;
                                    }
                                    DT = new ArrayList(size2);
                                    while (listIterator2.hasNext()) {
                                        DT.add(listIterator2.next());
                                    }
                                    break;
                                }
                            }
                        }
                        arrayList2 = new ArrayList();
                        while (r16.hasNext()) {
                            if (((k) obj3).F()) {
                                arrayList2.add(obj3);
                            }
                        }
                        k0VarM = bb.M(arrayList2);
                        if (arrayList.isEmpty()) {
                            k0VarM = null;
                            break;
                        }
                        size = arrayList.size();
                        i = 0;
                        do {
                            if (i >= size) {
                                k0VarM = null;
                                break;
                            } else {
                                obj = arrayList.get(i);
                                i++;
                            }
                        } while (((k) obj).D == null);
                        it2 = h.CN.iterator();
                        while (it2.hasNext()) {
                            bbVar.R((h) it2.next());
                        }
                        if (k0VarM == null) {
                            break;
                        }
                        j1 j1Var10 = k0VarM.B;
                        j1 j1Var11 = k0VarM.C;
                        boolean z13 = k0VarM.M;
                        str = null;
                        list = null;
                        k0Var = new k0(j1Var10, j1Var11, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, z13, 508);
                        if (k0Var.C()) {
                            k0Var = null;
                        }
                        if (k0Var == null) {
                            break;
                        }
                        kVar = new k(k0Var, r10 == true ? 1 : 0, str, list, 14);
                        it3 = arrayList.iterator();
                        if (!it3.hasNext()) {
                            o80.k.B1();
                            return;
                        }
                        lValueOf = Long.valueOf(((k) it3.next()).S);
                        while (it3.hasNext()) {
                            lValueOf2 = Long.valueOf(((k) it3.next()).S);
                            if (lValueOf.compareTo(lValueOf2) > 0) {
                                lValueOf = lValueOf2;
                            }
                        }
                        kVar.S = lValueOf.longValue();
                        bbVar.D(kVar);
                        break;
                    }
                }
            }
            if (f1VarZ != null) {
                bbVar.J = true;
                cjVar.setValue(Boolean.FALSE);
            }
            f4Var = bbVar.R;
            cjVar2 = (cj) f4Var.D;
            dnVar = cjVar2.B4;
            gfVar = (gf) f4Var.F;
            f1VarZ2 = gfVar.Z();
            b5Var = null;
            if (f1VarZ2 != null) {
                f1Var = f1VarZ2;
                if (f4Var.B) {
                    f1Var = null;
                }
                if (f1Var != null) {
                    fkVar = dnVar.CL;
                    if (fkVar != null) {
                        p99.d.Q("Required value was null.");
                        return;
                    }
                    f1VarM = gfVar.M();
                    if (f1VarM != null) {
                        f1Var = f1VarM;
                    }
                    dVar = dnVar.CM;
                    if (dVar != null) {
                        p99.d.Q("Required value was null.");
                        return;
                    }
                    b5Var = new f60.b5(f1Var, (Long) fkVar.D, (Long) fkVar.F, fkVar.B, (c84.k) dVar.CF);
                }
            }
            f4Var.B = f1VarZ2 != null;
            kVarBF = gfVar.BF();
            if (f1VarZ2 == null) {
                k0Var2 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
            } else {
                j1Var = j0.CH;
                hzVar = hx.CH;
                if (kVarBF == null) {
                    k0Var2 = (k0) f4Var.H;
                    if (k0Var2 == null) {
                        pVar = (p) f4Var.G;
                        if (pVar != null || (k0Var3 = pVar.B) == null) {
                            k0Var3 = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
                        }
                        j1Var2 = k0Var3.B;
                        if (!p70.q.H(j1Var2, j1Var)) {
                            j1Var2 = hzVar;
                        }
                        j1Var3 = k0Var3.C;
                        if (!p70.q.H(j1Var3, j1Var)) {
                            j1Var3 = hzVar;
                        }
                        j1Var4 = k0Var3.D;
                        if (!p70.q.H(j1Var4, j1Var)) {
                            j1Var4 = hzVar;
                        }
                        j1Var5 = k0Var3.F;
                        if (!p70.q.H(j1Var5, j1Var)) {
                            j1Var5 = hzVar;
                        }
                        k0Var2 = new k0(j1Var2, j1Var3, j1Var4, j1Var5, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1008);
                    }
                } else {
                    str2 = kVarBF.G;
                    str3 = null;
                    if (str2 != null) {
                        fhVar2 = new k32.fh(str2);
                        if (fhVar2.B.length() <= 0) {
                            fhVar2 = null;
                        }
                        if (fhVar2 != null) {
                            str3 = fhVar2.B;
                        }
                    }
                    fhVar = str3 != null ? new k32.fh(str3) : null;
                    hzVar2 = hzVar;
                    if (fhVar != null) {
                        hzVar2 = new hz(fhVar);
                    }
                    String str113 = f1VarZ2.G;
                    ffVar = str113 != null ? new k32.ff(str113) : null;
                    hzVar3 = hzVar;
                    if (ffVar != null) {
                        hzVar3 = new hz(ffVar);
                    }
                    String str114 = kVarBF.F;
                    dtVar = str114 != null ? new k32.dt(str114) : null;
                    hzVar4 = hzVar;
                    if (dtVar != null) {
                        hzVar4 = new hz(dtVar);
                    }
                    if (!f1VarZ2.B2.M()) {
                        bool = kVarBF.C;
                        if (bool == null) {
                            bool = Boolean.FALSE;
                            if (!f4Var.C) {
                                bool = null;
                            }
                        }
                        if (bool != null) {
                            hzVar = new hz(bool);
                        }
                        j1Var = hzVar;
                    }
                    k0Var2 = new k0(hzVar2, hzVar3, hzVar4, j1Var, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1008);
                }
            }
            if (f1VarZ2 != null && kVarBF != null) {
                f4Var.H = k0Var2;
            }
            k0VarCH = gfVar.CH();
            if (k0VarCH == null) {
                k0VarCH = new k0((j1) null, (j1) null, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1023);
            }
            k0 k0VarB2 = k0.B(m.H(k0Var2, k0VarCH), null, null, null, null, null, null, false, false, 1007);
            if (f1VarZ2 == null && (m3Var2 = f1VarZ2.B2) != null && m3Var2.M()) {
                mapB0 = p52.bb.CF;
            } else {
                mapB0 = gfVar.B0();
            }
            if (f1VarZ2 == null && (m3Var = f1VarZ2.B2) != null) {
                z = m3Var.M() ? false : true;
            }
            strS = gfVar.S();
            if (strS != null) {
                kVar2 = new p51.k(strS, Boolean.TRUE);
            } else {
                kVar2 = null;
                if (f1VarZ2 != null) {
                    str4 = f1VarZ2.D;
                    if (str4 == null) {
                        p pVar4 = (p) f4Var.G;
                        kVar3 = pVar4 != null ? pVar4.F : null;
                        str4 = null;
                        if (kVar3 != null) {
                            str4 = "";
                        }
                    }
                    if (str4 != null) {
                        kVar2 = new p51.k(str4, Boolean.FALSE);
                    }
                }
            }
            pVar2 = new p(k0VarB2, mapB0, z, kVar2);
            if (pVar2.equals((p) f4Var.G) || b5Var != null) {
                f4Var.G = pVar2;
                cjVar2.B(new n(f4Var, pVar2, b5Var, b));
            }
            bbVar.S = false;
        }
        if (this.K3) {
            B3();
        }
        f80.d dVar2 = this.CM;
        if (dVar2 != null && (kVar6 = (p51.k) dVar2.CJ) != null) {
            if (kVar6.equals(this.K5) || !f81.b9.BM(gfVar2.BL(), ((k32.d5) kVar6.CF).B)) {
                kVar6 = null;
            }
            if (kVar6 != null) {
                this.K5 = kVar6;
                String str22 = ((k32.d5) kVar6.CF).B;
                c89.cp cpVar = (c89.cp) kVar6.CG;
                k5 k5Var2 = gfVar2.BL().F().F;
                String str23 = k5Var2 != null ? k5Var2.C : null;
                if ((!(str23 != null ? str23.equals(str22) : false) || !p70.q.H(((c89.cp) k5Var2.B).C.B, cpVar.C.B)) && !f76.bj.B(gfVar2.BL(), str22)) {
                    f60.b1.C(gfVar2, "hub model switch raised from the conversation's record", new g59.b2[0]);
                    f04.dp.M(gfVar2, new g04.q(cpVar, str22));
                }
            }
        }
        if (!gfVar2.J().B() || (dxVarC3 = fVar2.C1()) == null || (kkVarF = dxVarC3.F()) == null || (k5Var = kkVarF.F) == null) {
            return;
        }
        k32.d5 d5Var = new k32.d5(k5Var.C);
        if (!f76.bj.B(gfVar2.BL(), d5Var.B) || fVar2.CJ() != null) {
            d5Var = null;
        }
        String str24 = d5Var != null ? d5Var.B : null;
        if (str24 != null) {
            f04.dp.M(gfVar2, new g04.p(str24));
        }
    }

    public final boolean B0() {
        return ((cj) this.CF).G.B && ((gf) this.CG).Z() == null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0193  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0216  */
    /* JADX WARN: Code duplicated, block: B:168:0x022b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0237  */
    /* JADX WARN: Code duplicated, block: B:177:0x023e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    public final void B2() {
        l6 l3Var;
        String str;
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean zC2;
        boolean zH;
        c84.fj fjVarB38;
        c84.fj fjVar;
        boolean z13;
        Map map;
        m4 m4Var;
        p80.n nVar;
        String str2;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        h3 h3VarG = gfVar.G();
        if (h3VarG != null) {
            Boolean bool = h3VarG.W;
            Boolean bool2 = h3VarG.V;
            f80.d dVar = this.CM;
            if (dVar != null) {
                c84.k kVar = (c84.k) dVar.CF;
                d89.fk fkVar = this.CL;
                if (fkVar == null) {
                    return;
                }
                h4 h4VarBT = gfVar.BT();
                pk pkVar = this.CP;
                h4 h4Var = null;
                if (h4VarBT != null && h4VarBT.B == f60.dd.CK) {
                    h4Var = h4VarBT;
                }
                boolean z14 = fkVar.C;
                String str3 = h3VarG.N;
                if (str3 == null) {
                    str3 = null;
                }
                Long l = h3VarG.Q;
                String str4 = (String) fkVar.G;
                String str5 = (String) fkVar.H;
                if (str5 == null) {
                    str5 = null;
                } else {
                    if (str5.length() == 0) {
                        str5 = null;
                    }
                    if (str5 == null) {
                        str5 = null;
                    }
                }
                String str6 = (String) fkVar.K;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = null;
                if (kVar != null && (str2 = kVar.H) != null) {
                    k32.ff ffVar = new k32.ff(str2);
                    if (ffVar.B.length() <= 0) {
                        ffVar = null;
                    }
                    if (ffVar != null) {
                        str7 = ffVar.B;
                    }
                }
                n7 n7Var = h3VarG.B0;
                if (!h3VarG.P) {
                    l3Var = l5.CH;
                } else if (h3VarG.K) {
                    l3Var = l2.CH;
                } else {
                    kx kxVar = (kx) dVar.CG;
                    l3Var = kxVar != null ? new l3(kxVar) : l4.CH;
                }
                Long lValueOf = null;
                if (h4VarBT != null && (nVar = h4VarBT.Q) != null) {
                    lValueOf = Long.valueOf(nVar.K());
                }
                if (h4VarBT == null) {
                    str = null;
                } else {
                    h4 h4Var2 = h4VarBT.B == f60.dd.CG ? h4VarBT : null;
                    if (h4Var2 != null) {
                        str = h4Var2.H;
                    } else {
                        str = null;
                    }
                }
                if (h4VarBT != null) {
                    z = h4VarBT.C;
                }
                if (h4VarBT != null) {
                    z8 = h4VarBT.D;
                }
                String str8 = h4Var != null ? h4Var.H : null;
                String str9 = null;
                if (h4Var != null) {
                    h4 h4Var3 = h4Var.H != null ? h4Var : null;
                    if (h4Var3 != null) {
                        str9 = h4Var3.J;
                    }
                }
                c84.c8 c8Var = h4Var != null ? h4Var.N : null;
                vl vlVar = h3VarG.Z;
                if (h4Var == null) {
                    vlVar = null;
                }
                String str10 = h4Var != null ? h4Var.K : null;
                String str11 = h4Var != null ? h4Var.L : null;
                p80.n nVar2 = h4Var != null ? h4Var.P : null;
                if (h4VarBT != null) {
                    z10 = h4VarBT.F;
                }
                boolean z15 = false;
                f88.f1 f1Var = new f88.f1(z14, str3, str4, str5, str7, n7Var, lValueOf, str, z, z8, str8, str9, c8Var, vlVar, str10, str11, nVar2, z10, l3Var, str6, l, m3.B(h3VarG.L, null, false, false, false, false, false, null, null, null, null, null, null, pkVar, null, false, null, -524289, 63), 2097152);
                f88.f1 f1VarZ = gfVar.Z();
                m3 m3Var = f1VarZ != null ? f1VarZ.B2 : null;
                boolean z16 = gfVar.J() != f60.dd.CL;
                p83.f fVarF = null;
                if (m3Var != null && (m4Var = m3Var.B5) != null) {
                    fVarF = m4Var.K;
                }
                if (z14) {
                    z11 = true;
                } else {
                    z11 = false;
                    if (this.K0 && cjVar.G.B) {
                        h4 h4VarBT2 = gfVar.BT();
                        if ((h4VarBT2 != null ? h4VarBT2.M : null) == null) {
                            z11 = true;
                        }
                    }
                }
                Long l52 = f1Var.B0;
                if (l52 == null) {
                    f88.f1 f1VarZ2 = gfVar.Z();
                    l52 = null;
                    if (f1VarZ2 != null) {
                        l52 = f1VarZ2.B0;
                    }
                }
                m3 m3Var2 = f1Var.B2;
                m4 m4Var2 = m3Var2.B5;
                m9 m9Var = m3Var2.D;
                p83.f fVar = m4Var2.K;
                if (fVar != null) {
                    fVarF = jd.F(fVar, fVarF);
                }
                m4 m4VarB = m4.B(m4Var2, null, fVarF, null, 8063);
                f88.d2 d2VarD = jd.D(m3Var2.Q, m3Var != null ? m3Var.Q : null, m9Var != null);
                if ((m3Var != null && m3Var.F) || (this.JX && m9Var != null)) {
                    z15 = true;
                }
                if (m3Var != null) {
                    v0 v0Var = new v0(m3Var.K);
                    if (bool2 != null || z16) {
                        v0Var = null;
                    }
                    if (v0Var != null) {
                        z12 = v0Var.B;
                    } else {
                        z12 = m3Var2.K;
                    }
                } else {
                    z12 = m3Var2.K;
                }
                if (bool2 != null) {
                    zC2 = !bool2.booleanValue();
                } else {
                    zC2 = m3Var != null ? m3Var.M : gfVar.B.C2();
                }
                if (m3Var != null) {
                    v0 v0Var2 = new v0(m3Var.L);
                    if (bool != null || z16) {
                        v0Var2 = null;
                    }
                    if (v0Var2 != null) {
                        zH = v0Var2.B;
                    } else {
                        zH = p70.q.H(bool, Boolean.TRUE);
                    }
                } else {
                    zH = p70.q.H(bool, Boolean.TRUE);
                }
                c84.fj fjVar2 = h3VarG.X;
                if (fjVar2 != null) {
                    fjVarB38 = j82.g.M(m3Var != null ? m3Var.N : null, fjVar2);
                    if (fjVarB38 == null) {
                        fjVarB38 = null;
                        if (m3Var != null && (fjVar = m3Var.N) != null) {
                            if (fjVar.JZ) {
                                z13 = true;
                            } else {
                                z13 = false;
                                if (!fjVar.B && z16) {
                                    z13 = true;
                                }
                            }
                            fjVarB38 = c84.fj.B38(fjVar, null, z13, false, 95);
                        }
                    }
                } else {
                    fjVarB38 = null;
                    if (m3Var != null) {
                        if (fjVar.JZ) {
                            z13 = false;
                            if (!fjVar.B) {
                                z13 = true;
                            }
                        } else {
                            z13 = true;
                        }
                        fjVarB38 = c84.fj.B38(fjVar, null, z13, false, 95);
                    }
                }
                m3 m3Var3 = m3Var2;
                if (m3Var != null) {
                    m3Var3 = m3Var;
                }
                gfVar.X.setValue(f88.f1.B(f1Var, z11, null, null, null, null, false, false, false, null, l52, null, m3.B(m3Var2, null, z15, false, z12, zH, zC2, fjVarB38, m3Var3.P.BG(m3Var2.P).BG(cjVar.B8.CJ.M), d2VarD, null, null, null, null, m4VarB, false, null, -134233873, 63), 3145726));
                f75.d dVarBQ = h47.d.BQ(gfVar.Z());
                if (!dVarBQ.equals(this.K4)) {
                    f60.b1.C(gfVar, "hub workspace device binding", (g59.b2[]) Arrays.copyOf(dVarBQ.B(), 8));
                }
                this.K4 = dVarBQ;
                gfVar.BK.setValue(kVar);
                if (kVar != null) {
                    gfVar.B0.setValue((List) dVar.CH);
                }
                if (bool2 != null) {
                    gfVar.DB(!bool2.booleanValue());
                }
                if (kVar != null && (map = kVar.B) != null) {
                    gfVar.Z.setValue(map);
                }
                if (z14) {
                    gfVar.B1.setValue(Boolean.TRUE);
                }
                if (m3Var == null && cjVar.G.B) {
                    g04.b8.W(gfVar, cjVar.K());
                }
                this.CH.S = true;
            }
        }
    }

    public final void B3() {
        gf gfVar = (gf) this.CG;
        c89.q qVar = gfVar.BL().F().C;
        boolean z = (qVar != null ? qVar.B : null) == c89.p.CF;
        if (this.K3 && !z) {
            f60.b1.C(gfVar, "hub compaction started", g04.b.BF("status", gfVar.J()));
        }
        if (!this.K3 && z) {
            f60.b1.C(gfVar, "hub compaction ended", g04.b.BF("status", gfVar.J()));
        }
        if (this.K3 && !z) {
            f04.dp.M(gfVar, new g04.j(new c89.q()));
        }
        if (this.K3 || !z) {
            return;
        }
        g04.b8.G(gfVar, ((cj) this.CF).K());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [p52.b9] */
    @Override // f92.q
    public final void C() {
        ?? arrayList;
        bb bbVar = this.CH;
        gf gfVar = bbVar.C;
        if (!((p52.b) gfVar.B.C9()).isEmpty()) {
            ArrayList arrayListH = bbVar.H();
            arrayList = new ArrayList();
            int size = arrayListH.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListH.get(i);
                i++;
                kt ktVar = (kt) obj;
                if (ktVar.K6 && (ktVar.KB instanceof lt)) {
                    p83.j jVarD = gfVar.D();
                    if (jVarD == null || !jVarD.isEmpty()) {
                        Iterator it = jVarD.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (!ss.B7(ktVar.CG.B, ((k) it.next()).B0));
                    }
                    arrayList.add(obj);
                    break;
                }
            }
        } else {
            arrayList = p52.b9.CF;
        }
        bbVar.Q = arrayList;
    }

    @Override // f92.q
    public final void D() {
        bb bbVar = this.CH;
        ListIterator listIterator = ((p84.b) bbVar.C.D()).listIterator(0);
        while (listIterator.hasNext()) {
            k kVar = (k) listIterator.next();
            Iterator it = kVar.J.iterator();
            while (it.hasNext()) {
                ((p90.b0) ((p90.z) it.next())).C5((kVar.C() == j.CF && kVar.D == null) ? m.C : f60.dh.CH);
            }
        }
        bbVar.D.C5(p51.b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Multi-variable type inference failed */
    public final d44.w T(jn jnVar, boolean z) {
        boolean z8;
        String str;
        Object objPrevious;
        List list;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        kx kxVar = this.JZ;
        l6 l6VarCX = null;
        if (kxVar != null) {
            if (z) {
                kxVar = null;
            }
            if (kxVar != null) {
                l6VarCX = new l3(kxVar);
            }
        }
        String strBM = gfVar.BM();
        if (strBM == null) {
            String str2 = jnVar.N().B;
            k32.d7 d7Var = str2 != null ? new k32.d7(str2) : null;
            if (f04.fx.BD(jnVar) == null) {
                d7Var = null;
            }
            strBM = null;
            if (d7Var != null) {
                strBM = d7Var.B;
            }
        }
        if (strBM == null || p79.x.D1(strBM)) {
            strBM = null;
        }
        if (l6VarCX == null) {
            l6VarCX = null;
            if (B0() && (l6VarCX = gfVar.CX()) == null) {
                f60.gd gdVar = jnVar.N().L;
                l6VarCX = gdVar != null ? new l3(gdVar.B) : l4.CH;
            }
        }
        if (cjVar.J && Z(jnVar)) {
            z8 = ((Boolean) cj.D(Boolean.FALSE, cjVar.H.BS, "asking the app")).booleanValue();
        }
        f60.gq gqVarDR = gfVar.DR();
        if (gqVarDR == null || !B0()) {
            f60.g5 g5VarBD = f04.fx.BD(jnVar);
            str = null;
            if (g5VarBD != null) {
                str = g5VarBD.B;
            }
        } else {
            str = gqVarDR.B;
        }
        k32.dn dnVar = str != null ? new k32.dn(str) : null;
        String str3 = dnVar != null ? dnVar.B : null;
        bb bbVar = this.CH;
        p83.j jVarD = bbVar.C.D();
        ListIterator listIterator = jVarD.listIterator(((p52.b) jVarD).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            k kVar = (k) objPrevious;
            if (kVar.F != null && kVar.C() == j.CF) {
                break;
            }
        }
        k kVar2 = (k) objPrevious;
        if (kVar2 == null || (list = kVar2.F) == null || f60.dc.N(bbVar.C).contains(f88.dz.KC)) {
            list = null;
        }
        if (list == null) {
            list = p52.b9.CF;
        }
        d44.w wVar = new d44.w();
        wVar.B = strBM;
        wVar.F = l6VarCX;
        wVar.C = z8;
        wVar.D = str3;
        wVar.G = list;
        return wVar;
    }

    public final void V(jn jnVar) {
        boolean Z;
        cj cjVar = (cj) this.CF;
        f62.h3 h3Var = cjVar.H;
        gf gfVar = (gf) this.CG;
        boolean z = false;
        if (!((Boolean) gfVar.B1.getValue()).booleanValue() && !this.K0) {
            if (jnVar != null) {
                Z = Z(jnVar);
            } else {
                f88.f1 f1VarM = gfVar.M();
                Z = false;
                if (f1VarM != null && !f1VarM.B) {
                    Z = true;
                }
            }
            if (Z) {
                z = true;
            }
        }
        boolean z8 = false;
        if (cjVar.J && z) {
            z8 = true;
        }
        int i = 0;
        if (((Boolean) this.K2.getValue()).booleanValue() && z && W()) {
            i = 1;
        }
        p51.p pVar = this.K1;
        boolean zIsEmpty = ((Set) pVar.getValue()).isEmpty();
        p52.bc_ bc_Var = p52.bc_.CF;
        Set set = zIsEmpty ? (Set) pVar.getValue() : (Set) cj.F(cjVar, bc_Var, h3Var.BX);
        int i24 = 0;
        if (cjVar.K && ((Boolean) cj.D(Boolean.FALSE, h3Var.BW, "asking the app")).booleanValue()) {
            i24 = 1;
        }
        int i39 = 0;
        if (z8 && ((Boolean) cj.F(cjVar, Boolean.FALSE, h3Var.BR)).booleanValue()) {
            i39 = 1;
        }
        boolean zBooleanValue = ((Boolean) h3Var.B9.invoke()).booleanValue();
        int i100 = 0;
        if (z8 && ((Boolean) cj.F(cjVar, Boolean.FALSE, h3Var.BT)).booleanValue()) {
            i100 = 1;
        }
        Set set2 = (Set) cj.F(cjVar, bc_Var, h3Var.C4);
        List list = g.F;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(set.contains(((p51.k) it.next()).CF)));
        }
        List<p51.k> list2 = g.G;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
        for (p51.k kVar : list2) {
            boolean z10 = false;
            if (set.contains(kVar.CF) && set2.contains(kVar.CF)) {
                z10 = true;
            }
            arrayList2.add(Boolean.valueOf(z10));
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList, arrayList2);
        int size = arrayListCZ.size();
        int i101 = 0;
        int i102 = 0;
        int i103 = 0;
        while (i102 < size) {
            Object obj = arrayListCZ.get(i102);
            i102++;
            int i104 = i103 + 1;
            if (i103 < 0) {
                p52.v.B3();
                throw null;
            }
            if (!((Boolean) obj).booleanValue()) {
                i101 |= 1 << i103;
            }
            i103 = i104;
        }
        int i105 = 0;
        if (z8 && ((Boolean) cj.F(cjVar, Boolean.FALSE, h3Var.BS)).booleanValue()) {
            i105 = 1;
        }
        bm bmVar = new bm();
        bmVar.M(i);
        bmVar.M(i24);
        bmVar.M(i39);
        bmVar.M(zBooleanValue ? 1 : 0);
        bmVar.M(i100);
        bmVar.P(i101);
        bmVar.M(i105);
        f88.g6.H(16, 0L, bmVar.L(), cjVar);
    }

    public final boolean W() {
        cj cjVar = (cj) this.CF;
        return cjVar.K && ((Boolean) cj.D(Boolean.FALSE, cjVar.H.BV, "DrawsMapsFromPlaceIds.now()")).booleanValue();
    }

    public final boolean Z(jn jnVar) {
        boolean z;
        if (jnVar.N().Q) {
            return false;
        }
        f88.f1 f1VarM = ((gf) this.CG).M();
        if (f1VarM != null) {
            z = !f1VarM.B;
        } else {
            z = false;
            if (f04.fx.BD(jnVar) != null) {
                z = true;
            }
        }
        return z;
    }
}
