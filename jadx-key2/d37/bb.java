package d37;

import android.os.Handler;
import android.view.KeyEvent;
import com.anthropic.claude.app.shell.content.CodeWebHint;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.code.remote.navigation.CodeProjectLink;
import com.anthropic.claude.code.remote.navigation.CodeRemote;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.SectionCheckHint;
import d54.b54;
import d54.v7;
import d54.vc;
import d54.wc;
import d98.b26;
import d98.b55;
import f15.n7;
import f15.pg;
import f15.pj;
import f16.b09;
import f33.ck5;
import f33.cn5;
import f33.d57;
import f33.db0;
import f33.db5;
import f33.db6;
import f33.db8;
import f33.db9;
import f33.df5;
import j10.nl;
import j18.d15;
import j18.d21;
import j18.d59;
import j18.ds2;
import j81.qx;
import j84.b97;
import j84.ct2;
import j84.cw4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class bb implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public bb(j84.h4 h4Var, p90.b8 b8Var, p69.b bVar, p69.b bVar2) {
        this.CF = (byte) 19;
        this.CG = h4Var;
        this.CH = b8Var;
        this.CK = bVar;
        this.CJ = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:198:0x044e  */
    /* JADX WARN: Code duplicated, block: B:266:0x060d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0619  */
    /* JADX WARN: Code duplicated, block: B:270:0x0624  */
    /* JADX WARN: Code duplicated, block: B:274:0x0643  */
    /* JADX WARN: Code duplicated, block: B:276:0x064a  */
    /* JADX WARN: Code duplicated, block: B:278:0x0651  */
    /* JADX WARN: Code duplicated, block: B:280:0x0659  */
    /* JADX WARN: Code duplicated, block: B:282:0x065d  */
    /* JADX WARN: Code duplicated, block: B:283:0x0662  */
    /* JADX WARN: Code duplicated, block: B:286:0x0673  */
    /* JADX WARN: Code duplicated, block: B:312:0x070f  */
    /* JADX WARN: Code duplicated, block: B:324:0x076f A[DONT_INVERT, PHI: r2
      0x076f: PHI (r2v2 int) = (r2v1 int), (r2v6 int), (r2v8 int) binds: [B:316:0x0748, B:318:0x0759, B:323:0x076e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:325:0x0771  */
    /* JADX WARN: Code duplicated, block: B:327:0x0777  */
    /* JADX WARN: Code duplicated, block: B:41:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:268:0x0619, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:276:0x064a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v39 */
    @Override // p69.g
    public final Object invoke(Object obj) {
        d44.h1 h1VarB2;
        p51.k kVar;
        boolean z;
        d15 d15VarBZ;
        String str;
        Object obj2;
        Object objPrevious;
        d12.x xVarB;
        db5 db5VarP;
        db0 db0Var;
        d57 d57VarBP;
        boolean z8;
        boolean z10;
        byte b = this.CF;
        f15.l lVar = f15.l.CH;
        f15.m mVar = f15.m.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CK;
        Object obj4 = this.CH;
        Object obj5 = this.CJ;
        Object obj6 = this.CG;
        int i = 1;
        l04.bf bfVar = 0;
        df5Var = null;
        df5 df5Var = null;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        byte b44 = 2;
        switch (b) {
            case 0:
                String str2 = ((g65.m) obj).B;
                String strB5 = g65.m.B5(str2, "state");
                b3 b3Var = (b3) obj4;
                String str3 = b3Var.CK;
                List listBT = p52.b2.BT(g65.m.T(str2), g65.m.T(((d68.bk) obj6).B).size());
                int i24 = 4;
                if (!listBT.equals(p52.v.T("exit", "browser"))) {
                    i24 = 5;
                    if (!listBT.equals(p52.v.T("exit", "close"))) {
                        i24 = 1;
                        if (p70.q.H(p52.b2.C3(listBT), "done") && listBT.size() <= 2) {
                            i24 = 3;
                            if (strB5 != null || !j77.f6.B8(str3, strB5)) {
                                i24 = 2;
                            }
                        }
                    } else if (strB5 != null) {
                        i24 = 2;
                    } else {
                        i24 = 2;
                    }
                } else if (strB5 != null) {
                    i24 = 2;
                } else {
                    i24 = 2;
                }
                int iX = d2.fn.X(i24);
                boolean z15 = false;
                if (iX != 0) {
                    if (iX != 1) {
                        b1 b1Var = b1.CH;
                        if (iX == 2) {
                            g74.b1 b1Var2 = (g74.b1) obj5;
                            if (p70.q.H(b3Var.P0(), b1Var)) {
                                b3Var.P1(w.CH);
                                p90.b9.BF(b3Var.CF, null, 0, new c67.bn(b3Var, b1Var2, (byte) 5), 3);
                            }
                        } else if (iX != 3) {
                            ((p69.b) obj3).invoke();
                        } else if (p70.q.H(b3Var.P0(), b1Var)) {
                            b3Var.P1(b0.CH);
                        }
                    }
                    z15 = true;
                }
                return Boolean.valueOf(z15);
            case 1:
                String str4 = ((l04.fk) obj).B;
                d44.cs csVar = (d44.cs) obj5;
                l04.dt dtVar = (l04.dt) obj4;
                boolean z16 = false;
                if (((d44.fm) obj6) != d44.fm.CG || ((g35.h) ((p51.p) obj3).getValue()) == null) {
                    l04.fd fdVar = dtVar.JX;
                    if ((fdVar.D instanceof SectionCheckHint) || ((h1VarB2 = d44.ct.B2(fdVar)) != null && h1VarB2.Q1())) {
                        z16 = true;
                    } else {
                        List list = csVar.K;
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((d44.fr) it.next()).B(dtVar.JX)) {
                                    }
                                } else if (((Boolean) csVar.J.invoke(new l04.fk(str4))).booleanValue()) {
                                }
                                z16 = true;
                            }
                        } else if (((Boolean) csVar.J.invoke(new l04.fk(str4))).booleanValue()) {
                            z16 = true;
                        }
                    }
                }
                return Boolean.valueOf(z16);
            case 2:
                String str5 = ((k32.f2) obj).B;
                g16.b2 b2Var2 = (g16.b2) obj6;
                boolean zBooleanValue = ((Boolean) ((i88.bv) b2Var2.G(i88.bv.class, null)).J.getValue()).booleanValue();
                wc wcVar = (wc) obj4;
                i88.h hVar = (i88.h) b2Var2.G(i88.h.class, null);
                f34.d0 d0Var = (f34.d0) b2Var2.G(f34.d0.class, null);
                b09 b09Var = (b09) obj5;
                vc vcVar = new vc(3, (d54.fx) obj3, bfVar, "", "c454c91b3b24", z11 ? 1 : 0, (byte) 0);
                l04.b6 b6Var = wcVar.B;
                d15 d15VarBZ2 = d0Var.BZ(str5);
                String strC = d15VarBZ2 != null ? d21.C(d15VarBZ2.R) : null;
                l04.cp cpVar = (l04.cp) b6Var.D.getValue();
                Iterator it2 = cpVar.B.iterator();
                do {
                    kVar = null;
                    if (it2.hasNext()) {
                        l04.fq fqVar = (l04.fq) it2.next();
                        List list2 = fqVar.D;
                        ListIterator listIterator = list2.listIterator(list2.size());
                        while (true) {
                            objPrevious = null;
                            if (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                                l04.bb bbVar = (l04.bb) objPrevious;
                                Destination destination = bbVar.C;
                                CodeProjectLink codeProjectLink = destination instanceof CodeProjectLink ? (CodeProjectLink) destination : null;
                                String str6 = codeProjectLink != null ? codeProjectLink.B : null;
                                if (!(str6 != null ? str6.equals(str5) : false)) {
                                    Chat chat = destination instanceof Chat ? (Chat) destination : null;
                                    String strN = chat != null ? chat.B.N() : null;
                                    if ((strN != null ? strN.equals(str5) : false) || (strC != null && (d55.ff.D(destination, strC, b09Var) || d55.ff.N(destination, strC)))) {
                                    }
                                }
                                if (((Boolean) vcVar.invoke(cpVar, new l04.fk(fqVar.B), bbVar.C)).booleanValue()) {
                                }
                            }
                        }
                        l04.bb bbVar2 = (l04.bb) objPrevious;
                        if (bbVar2 != null) {
                            kVar = new p51.k(new l04.fk(fqVar.B), bbVar2.C);
                        }
                    }
                    if (kVar != null) {
                        z = false;
                        if (hVar.F()) {
                            d15VarBZ = d0Var.BZ(str5);
                            if ((d15VarBZ != null ? d21.C(d15VarBZ.R) : null) != null) {
                                if (zBooleanValue) {
                                    i86.w wVar = i86.w.B;
                                    str = "projects";
                                } else {
                                    f23.b8 b8Var = f23.b8.B;
                                    str = "code";
                                }
                                if (((l04.cp) b6Var.D.getValue()).V(str) != null) {
                                    f23.b8 b8Var2 = f23.b8.B;
                                    if (wcVar.D(new l04.fd("code", p52.v.T(CodeRemote.INSTANCE, new CodeProjectLink(str5, (f23.bm) null, 6)), new CodeWebHint(p52.v.T("project", str5)), 120), null, l04.c5.CJ, null)) {
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                    obj2 = kVar.CG;
                    if (!p70.q.H(cpVar.L(), obj2)) {
                        Destination destination2 = (Destination) obj2;
                        l04.fk fkVar = (l04.fk) kVar.CF;
                        b6Var.J(new l04.d6(destination2, fkVar != null ? fkVar.B : null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                    }
                    ((r) wcVar.B3.CG).invoke();
                    z = true;
                    return Boolean.valueOf(z);
                } while (kVar == null);
                if (kVar != null) {
                    z = false;
                    if (hVar.F()) {
                        d15VarBZ = d0Var.BZ(str5);
                        if ((d15VarBZ != null ? d21.C(d15VarBZ.R) : null) != null) {
                            if (zBooleanValue) {
                                i86.w wVar2 = i86.w.B;
                                str = "projects";
                            } else {
                                f23.b8 b8Var3 = f23.b8.B;
                                str = "code";
                            }
                            if (((l04.cp) b6Var.D.getValue()).V(str) != null) {
                                f23.b8 b8Var4 = f23.b8.B;
                                if (wcVar.D(new l04.fd("code", p52.v.T(CodeRemote.INSTANCE, new CodeProjectLink(str5, (f23.bm) null, 6)), new CodeWebHint(p52.v.T("project", str5)), 120), null, l04.c5.CJ, null)) {
                                }
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                obj2 = kVar.CG;
                if (!p70.q.H(cpVar.L(), obj2)) {
                    Destination destination3 = (Destination) obj2;
                    l04.fk fkVar2 = (l04.fk) kVar.CF;
                    b6Var.J(new l04.d6(destination3, fkVar2 != null ? fkVar2.B : null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                }
                ((r) wcVar.B3.CG).invoke();
                z = true;
                return Boolean.valueOf(z);
            case 3:
                String str7 = ((k32.dn) obj).B;
                List list3 = (List) ((p69.b) obj3).invoke();
                k58.bb bbVar3 = (k58.bb) obj6;
                l04.b6 b6Var2 = bbVar3.B;
                l04.fq fqVarG = ((l04.cp) b6Var2.D.getValue()).G();
                List list4 = fqVarG != null ? fqVarG.H : null;
                if (list4 == null) {
                    list4 = p52.b9.CF;
                }
                l04.dk dkVarC = d55.kf.C(str7, list3, list4);
                g35.h hVarD = p52.b2.D9(p52.v.S(dkVarC)) instanceof l04.d6 ? d55.kf.D((l04.cp) b6Var2.D.getValue(), ((d55.r) obj4).G) : null;
                if (hVarD != null) {
                    ((p69.g) obj5).invoke(hVarD);
                } else {
                    bbVar3.L.invoke(dkVarC);
                }
                return b2Var;
            case 4:
                String str8 = ((k32.dn) obj).B;
                k58.bb bbVar4 = (k58.bb) obj6;
                l04.bb bbVarM = ((l04.cp) bbVar4.B.D.getValue()).M();
                bfVar = bbVarM != null ? new l04.bf(bbVarM.B) : 0;
                d55.j1.G((b54) obj5, bbVar4, new d55.hz(str8, z12 ? 1 : 0));
                ((boolean[]) obj4)[0] = d55.j1.J(bbVar4, bfVar);
                d55.j1.K(bbVar4, (k58.cr) obj3, bfVar);
                return b2Var;
            case 5:
                g59.b1 b1Var3 = g59.b1.B;
                g59.b1.K(g59.z.CG, "WebView PDF write failed", new g59.b2[0], null, null, 56);
                d54.j8.R((AtomicBoolean) obj6, (Handler) obj4, (p90.s) obj5, (k84.cg) obj3, false);
                return b2Var;
            case 6:
                String str9 = ((k32.d5) obj).B;
                k61.cc ccVar = (k61.cc) obj6;
                if (ccVar.BD() && !ccVar.F()) {
                    p90.b9.BF((p90.b8) obj4, null, 0, new b26((Object) ccVar, obj5, (Object) str9, (h9.c6) obj3, (byte) 7), 3);
                }
                return b2Var;
            case 7:
                String str10 = ((k32.d7) obj).B;
                ArrayList arrayList = (ArrayList) obj6;
                d12.x xVarB2 = d12.z.B(arrayList, str10);
                if ((xVarB2 != null ? xVarB2.B7 : null) != null) {
                    String str11 = (String) obj4;
                    d12.b4 b4Var = null;
                    if (str11 != null && (xVarB = d12.z.B(arrayList, str11)) != null) {
                        b4Var = xVarB.B7;
                    }
                    if (b4Var == null) {
                        ((h9.c6) obj3).setValue(xVarB2);
                    } else {
                        ((p69.g) obj5).invoke(new k32.d7(str10));
                    }
                } else {
                    ((p69.g) obj5).invoke(new k32.d7(str10));
                }
                return b2Var;
            case 8:
                String str12 = ((k32.bp) obj).B;
                boolean z17 = true;
                if (!((e59.h) obj6).T(str12)) {
                    b55 b55Var = (b55) obj4;
                    if ((!b55Var.B(str12) || !b55Var.S(str12)) && (((k47.df) obj5) == null || !com.anthropic.claude.chat.navigation.f.R((l04.cp) ((k58.bb) obj3).B.D.getValue(), str12, new e54.df(i, (e59.h) obj6, bfVar, "", "0defab6f104f", z13 ? 1 : 0, (byte) 5), e58.r.CG))) {
                        z17 = false;
                    }
                }
                return Boolean.valueOf(z17);
            case 9:
                String str13 = ((k32.d5) obj).B;
                v7 v7Var = (v7) obj6;
                if (v7Var != null && (d57VarBP = v7Var.BP(str13)) != null) {
                    df5Var = d57VarBP.JZ;
                }
                db9 db9Var = df5Var instanceof db9 ? (db9) df5Var : null;
                if (db9Var == null) {
                    return null;
                }
                f15.bv bvVar = (f15.bv) obj4;
                f15.bz bzVar = (f15.bz) obj5;
                f15.j7 j7Var = (f15.j7) obj3;
                List<db8> list5 = db9Var.B;
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list5, 10));
                for (db8 db6Var : list5) {
                    f15.p pVarQ = j7Var.D().L().Q(db6Var.PJ());
                    if (pVarQ instanceof f15.j) {
                        f15.c1 c1VarQ = bvVar.Q((f15.j) pVarQ, bzVar, j7Var);
                        db5VarP = c1VarQ != null ? c1VarQ.C : null;
                    } else if (pVarQ instanceof f15.h) {
                        db5VarP = bvVar.P((f15.h) pVarQ, bzVar, j7Var, null);
                    } else if (!pVarQ.equals(mVar) && !pVarQ.equals(lVar) && !(pVarQ instanceof f15.n) && !(pVarQ instanceof f15.k)) {
                        o80.k.X();
                        return null;
                    }
                    if (db5VarP != null) {
                        String strPJ = db6Var.PJ();
                        db5 db5VarJX = db6Var.JX();
                        if (db5VarJX == null || (db0Var = db5VarJX.P) == null) {
                            db0Var = db5VarP.P;
                        }
                        db6Var = new db6(strPJ, db5.B38(db5VarP, db0Var), db6Var.Z7());
                    }
                    arrayList2.add(db6Var);
                }
                return new db9(arrayList2);
            case 10:
                f15.bz bzVar2 = (f15.bz) obj5;
                f15.bv bvVar2 = (f15.bv) obj4;
                f15.j7 j7Var2 = (f15.j7) obj6;
                f15.p pVarQ2 = j7Var2.D().L().Q(((k32.d5) obj).B);
                if (!(pVarQ2 instanceof f15.h)) {
                    if (pVarQ2 instanceof f15.j) {
                        return bvVar2.Q((f15.j) pVarQ2, bzVar2, j7Var2);
                    }
                    if (pVarQ2.equals(mVar) || pVarQ2.equals(lVar) || (pVarQ2 instanceof f15.n) || (pVarQ2 instanceof f15.k)) {
                        return null;
                    }
                    o80.k.X();
                    return null;
                }
                f15.h hVar2 = (f15.h) pVarQ2;
                String str14 = hVar2.B;
                db5 db5VarP2 = bvVar2.P(hVar2, bzVar2, j7Var2, (n7) j7Var2.B((k26.s) obj3).CG);
                List list6 = hVar2.D;
                boolean z18 = list6 != null;
                if (list6 == null || list6.isEmpty()) {
                    z8 = false;
                } else {
                    Iterator it3 = list6.iterator();
                    while (it3.hasNext()) {
                        z8 = true;
                        if (((f15.bl) it3.next()).B.B42()) {
                        }
                    }
                    z8 = false;
                }
                return new f15.c1(str14, db5VarP2, null, z18, z8, 4);
            case 11:
                String str15 = ((j18.h9) obj).B;
                f15.j7 j7Var3 = (f15.j7) obj6;
                if (!j7Var3.D().J()) {
                    ((ck5) obj4).L(str15, new pg((pj) obj5, j7Var3, (p92.p) obj3, b44));
                }
                return b2Var;
            case 12:
                p90.b9.BF((p90.b8) obj6, null, 0, new f14.r(obj4, (Object) ((ds2) obj).B, obj5, obj3, (byte) 12), 3);
                return b2Var;
            case 13:
                String str16 = (String) obj;
                cn5 cn5Var = (cn5) obj4;
                String str17 = (String) ((Map) obj6).put(Integer.valueOf(cn5Var.B), str16);
                if (!p70.q.H(str17, str16) && (str17 != null || !((Set) obj5).contains(Integer.valueOf(cn5Var.B)))) {
                    ((k61.cc) obj3).B6(str16);
                }
                return b2Var;
            case 14:
                String str18 = ((k32.f5) obj).B;
                nl nlVar = (nl) obj6;
                p96.f fVarB = g12.f.B((g12.j) obj4);
                g62.c cVar = (g62.c) obj5;
                f36.k6 k6Var = (f36.k6) obj3;
                j17.g gVar = j17.g.B;
                long jC = p80.s.C();
                j17.f fVar = j17.g.N;
                String str19 = j17.g.M;
                if (!(str19 != null ? str19.equals(str18) : false)) {
                    fVar = null;
                }
                d59 d59Var = j17.g.P;
                if (d59Var == null || !p70.q.H(d59Var.M4(), str18)) {
                    d59Var = null;
                }
                j17.g.P = null;
                if (d59Var == null) {
                    d59Var = null;
                } else if (fVar != null) {
                    p80.g gVar2 = fVar.JX;
                    if (!(gVar2 instanceof p80.v)) {
                        b55.b.F("Subtracting or comparing time marks from different time sources is not possible: ", p80.v.M(jC), " and ", gVar2);
                        return null;
                    }
                    long jT = p80.l.T(jC, ((p80.v) gVar2).CF, p80.m.NANOSECONDS);
                    p80.h hVar3 = p80.j.CG;
                    if (p80.j.J(jT, p80.l.X(60000L, p80.m.MILLISECONDS)) >= 0) {
                        d59Var = null;
                    }
                }
                return new f33.gv(nlVar, str18, fVarB, cVar, k6Var, d59Var, 64);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                KeyEvent keyEvent = ((l6.d) obj).B;
                k56.gh ghVar = (k56.gh) obj6;
                h9.c6 c6Var = (h9.c6) obj5;
                if (((Boolean) ((h9.c6) obj4).getValue()).booleanValue() && (l6.c.B(((long) keyEvent.getKeyCode()) << 32, 283467841536L) || l6.c.B(((long) keyEvent.getKeyCode()) << 32, 687194767360L))) {
                    z10 = true;
                    if (l6.g.R(keyEvent) == 1) {
                        k56.gg ggVarC = ghVar.C(((long) keyEvent.getKeyCode()) << 32, keyEvent.isCanceled());
                        if (ggVarC == null) {
                            z10 = false;
                        } else if (ggVarC instanceof k56.gf) {
                            h9.cf cfVar = (h9.cf) obj3;
                            if (((Boolean) c6Var.getValue()).booleanValue() || keyEvent.hasNoModifiers()) {
                                b5.X(1, cfVar);
                            }
                        } else {
                            g90.d2.B3(c6Var);
                        }
                    } else if (keyEvent.hasNoModifiers() && l6.g.R(keyEvent) == 2) {
                        long keyCode = ((long) keyEvent.getKeyCode()) << 32;
                        boolean zBB = k56.q.BB(keyEvent);
                        if (ghVar.B == null && !zBB) {
                            p51.f fVar2 = j93.bm.B;
                            g90.d2.B3(c6Var);
                            ghVar.B = new p51.k(new l6.c(keyCode), b2Var);
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g25.v vVar = (g25.v) obj;
                String str20 = vVar != null ? vVar.B : null;
                h34.gn gnVarC = ((h34.gp) obj6).C((String) obj4);
                if (gnVarC != null) {
                    h34.gq.B((h34.k1) obj5, gnVarC, str20, ((g62.c) obj3).D(), h34.gq.B, h34.gq.C, Long.valueOf(gnVarC.D));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                String str21 = ((k32.c2) obj).B;
                ((p69.b) ((h9.c6) obj3).getValue()).invoke();
                ((p25.f) obj6).B(d68.bz.N((d68.w) obj4, str21).B46(), new h95.d(i, (k54.p) obj5, bfVar, "", "93d02741fb3a", z14 ? 1 : 0, (byte) 29));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String str22 = ((k32.cl) obj).B;
                ((p69.b) obj3).invoke();
                ((h9.c6) obj5).setValue(new j39.l((p69.g) obj6, str22, (byte) 2));
                ((h14.g6) obj4).D(true);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j84.h4 h4Var = (j84.h4) obj6;
                KeyEvent keyEvent2 = ((l6.d) obj).B;
                if ((!l6.c.B(((long) keyEvent2.getKeyCode()) << 32, 395136991232L) && !l6.c.B(((long) keyEvent2.getKeyCode()) << 32, 399431958528L)) || l6.g.R(keyEvent2) != 2 || keyEvent2.isCtrlPressed()) {
                    return Boolean.FALSE;
                }
                j84.h3 h3VarK = h4Var.K();
                int iF = (((int) (h3VarK.F() & 4294967295L)) - h3VarK.L()) - h3VarK.G();
                Integer numValueOf = Integer.valueOf(iF);
                if (iF <= 0) {
                    numValueOf = null;
                }
                float fIntValue = numValueOf != null ? numValueOf.intValue() : (int) (h3VarK.F() & 4294967295L);
                if (l6.c.B(((long) keyEvent2.getKeyCode()) << 32, 395136991232L)) {
                    fIntValue = -fIntValue;
                }
                p90.b9.BF((p90.b8) obj4, null, 0, new h07.db(h4Var, (p69.b) obj3, (p69.b) obj5, fIntValue), 3);
                return Boolean.TRUE;
            default:
                p69.b bVar = (p69.b) obj;
                qx qxVar = (qx) obj5;
                if (!((ct2) obj6).C()) {
                    ((b97) obj4).B = qxVar.B;
                    bVar.invoke();
                    ((cw4) obj3).C.invoke(qxVar);
                }
                return b2Var;
        }
    }

    public /* synthetic */ bb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }

    public /* synthetic */ bb(p69.b bVar, Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CK = bVar;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
