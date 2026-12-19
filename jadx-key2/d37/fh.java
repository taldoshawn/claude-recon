package d37;

import android.app.Activity;
import c70.rf;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.app.linkrouting.LinkDropped;
import com.anthropic.claude.app.main.MainAppScreens;
import com.anthropic.claude.app.onboarding.OnboardingPage;
import d54.b54;
import d54.bg4;
import d54.bg7;
import d54.lw;
import d54.m4;
import d54.p7;
import d54.st;
import d54.sx;
import d54.vb;
import d54.xj;
import d54.xr;
import d98.dt8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class fh extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(d62.z zVar, d62.r rVar, Long l, boolean z) {
        super(2, null);
        this.CH = (byte) 28;
        this.CK = zVar;
        this.CL = rVar;
        this.CM = l;
        this.CJ = z;
    }

    /* JADX WARN: Code duplicated, block: B:233:0x05db  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[PHI: r2
      0x0098: PHI (r2v31 int) = (r2v30 int), (r2v32 int) binds: [B:28:0x0091, B:30:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:347:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:367:0x082b  */
    /* JADX WARN: Code duplicated, block: B:369:0x0831  */
    /* JADX WARN: Code duplicated, block: B:371:0x0839  */
    /* JADX WARN: Code duplicated, block: B:372:0x083c  */
    /* JADX WARN: Code duplicated, block: B:375:0x0840  */
    /* JADX WARN: Code duplicated, block: B:378:0x0845  */
    /* JADX WARN: Code duplicated, block: B:380:0x084b  */
    /* JADX WARN: Code duplicated, block: B:382:0x084e  */
    /* JADX WARN: Code duplicated, block: B:452:0x09cb A[LOOP:4: B:448:0x09bb->B:452:0x09cb, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        p70.b2 b2Var;
        d44.fk fkVar;
        int i;
        boolean z;
        d44.bb bbVarB;
        d44.bv bvVarC;
        d44.bs bsVar;
        String str;
        d44.fl flVar;
        d44.cm cmVar;
        int iOrdinal;
        d60.v vVar;
        d62.n nVar;
        Object objT;
        Object objL = obj;
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        byte b44 = 4;
        byte b56 = 9;
        byte b78 = 2;
        byte b88 = 3;
        byte b100 = 14;
        byte b101 = 17;
        byte b102 = 1;
        byte b103 = 7;
        byte b104 = 0;
        switch (this.CH) {
            case 0:
                p70.b7 b7Var = (p70.b7) this.CK;
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    b7Var.CF = ((p69.b) this.CM).invoke();
                } else {
                    b7Var.CF = ((p69.b) this.CM).invoke();
                }
                while (b7Var.CF == null) {
                    p69.g gVar = (p69.g) this.CL;
                    this.CJ = true;
                    if (gVar.invoke(this) == bVar) {
                        return bVar;
                    }
                    b7Var.CF = ((p69.b) this.CM).invoke();
                }
                return p51.b2.B;
            case 1:
                h9.c6 c6Var = (h9.c6) this.CL;
                f34.kl klVar = (f34.kl) this.CK;
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var.setValue(kc.C(klVar, (j10.d8) this.CM));
                } else {
                    p90.cx cxVarBF = p90.b9.BF(klVar.F, null, 0, new c5(klVar, kc.C, b103), 3);
                    if (((List) c6Var.getValue()) == null) {
                        long j = kc.B;
                        kb kbVar = new kb(cxVarBF, b104);
                        this.CJ = true;
                        if (p90.b9.C2(j, kbVar, this) == bVar2) {
                            return bVar2;
                        }
                        c6Var.setValue(kc.C(klVar, (j10.d8) this.CM));
                    }
                }
                return p51.b2.B;
            case 2:
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    b2Var = (p70.b2) this.CK;
                } else {
                    b2Var = (p70.b2) this.CL;
                    d38.cl clVar = (d38.cl) this.CM;
                    d38.c7 c7Var = d38.c7.CH;
                    this.CK = b2Var;
                    this.CJ = true;
                    objL = clVar.L(c7Var, false, new d38.ch(clVar, this, (byte) 0));
                    if (objL == bVar3) {
                        return bVar3;
                    }
                }
                b2Var.CF = ((Boolean) objL).booleanValue();
                return p51.b2.B;
            case 3:
                d40.n nVar2 = (d40.n) this.CK;
                d94.c2 c2Var = nVar2.B;
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ && p70.q.H(c2Var.B(), (String) this.CL) && c2Var.F()) {
                    p69.j jVar = (p69.j) this.CM;
                    this.CJ = true;
                    if (nVar2.B(jVar, new c67.bl(nVar2, this, b100)) == bVar4) {
                        return bVar4;
                    }
                }
                return p51.b2.B;
            case 4:
                p59.b bVar5 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e81.f7 f7Var = ((d40.w) this.CK).B;
                    String str2 = (String) this.CL;
                    String str3 = (String) this.CM;
                    this.CJ = true;
                    if (f7Var.DV(str2, str3, new d70.v(f7Var, this, (byte) 8)) == bVar5) {
                        return bVar5;
                    }
                }
                return p51.b2.B;
            case 5:
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d43.j jVar2 = (d43.j) this.CK;
                    String str4 = (String) this.CL;
                    g74.b1 b1Var = (g74.b1) this.CM;
                    this.CJ = true;
                    if (jVar2.NZ(str4, b1Var, new c72.b9(jVar2, this, b88)) == bVar6) {
                        return bVar6;
                    }
                }
                return p51.b2.B;
            case 6:
                rf rfVar = rf.SIGNED_OUT;
                p51.b2 b2Var2 = p51.b2.B;
                p51.j.F(obj);
                boolean z8 = ((d44.fn) this.CK).D.B0.remove(new k32.c((String) this.CL)) != null;
                k32.c cVar = (k32.c) ((d44.fn) this.CK).J.invoke();
                String str5 = cVar != null ? cVar.B : null;
                boolean zEquals = str5 != null ? str5.equals((String) this.CL) : this.CJ;
                if (zEquals && ((iOrdinal = ((g33.h) this.CM).ordinal()) == 0 || iOrdinal == 1 || ((g33.h) this.CM) == g33.h.ACCOUNT_DELETED)) {
                    m4.CF.invoke();
                }
                if (zEquals || f08.b.BR((g33.h) this.CM)) {
                    if (!((g33.h) this.CM).CL) {
                        d44.g2 g2Var = ((d44.fn) this.CK).D;
                        String str6 = (String) this.CL;
                        b59.bl blVar = g2Var.B5;
                        if (blVar == null || (fkVar = ((d44.gr) blVar.CF).B) == null || g2Var.D.B() != null) {
                            fkVar = null;
                        }
                        g2Var.L(((d54.v) g2Var.F).F(str6, fkVar), rfVar);
                    } else if (!z8) {
                        d44.g2 g2Var2 = ((d44.fn) this.CK).D;
                        String str7 = (String) this.CL;
                        if (g2Var2.B2 == null) {
                            g2Var2.B2 = new p51.k(new k32.c(str7), ((d54.v) g2Var2.F).F(str7, null));
                        }
                    }
                }
                String strB6 = ((d44.fn) this.CK).D.B6();
                k32.c cVar2 = strB6 != null ? new k32.c(strB6) : null;
                String str8 = (String) this.CL;
                String str9 = cVar2 != null ? cVar2.B : null;
                boolean z10 = false;
                if (str9 != null && !str9.equals(str8)) {
                    z10 = true;
                }
                boolean z11 = false;
                if ((zEquals || f08.b.BR((g33.h) this.CM)) && !z10) {
                    z11 = true;
                }
                if (z11) {
                    g33.h hVar = (g33.h) this.CM;
                    i = 1;
                    if (hVar.CL) {
                        int iOrdinal2 = hVar.ordinal();
                        if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                            d44.g2 g2Var3 = ((d44.fn) this.CK).D;
                            String str10 = (String) this.CL;
                            d44.bw bwVar = g2Var3.D;
                            if ((bwVar.C() instanceof d44.bs) || bwVar.F() != null) {
                                String strM = g2Var3.M();
                                if (strM == null) {
                                    strM = str10;
                                }
                                i = 2;
                                if (!strM.equals(str10)) {
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                        } else {
                            i = 0;
                        }
                    }
                } else {
                    i = 0;
                }
                if (z11 && i == 0) {
                    boolean zBR = f08.b.BR((g33.h) this.CM);
                    d44.g2 g2Var4 = ((d44.fn) this.CK).D;
                    if (zBR) {
                        String str11 = (String) this.CL;
                        b04.f fVar = g2Var4.W;
                        String str12 = fVar != null ? (String) fVar.CF : null;
                        if (str12 != null ? str12.equals(str11) : false) {
                            g2Var4.W = null;
                        }
                    } else {
                        String str13 = (String) this.CL;
                        d44.h4 h4Var = g2Var4.J;
                        b04.f fVar2 = g2Var4.W;
                        if (fVar2 != null) {
                            if (!p70.q.H((String) fVar2.CF, str13)) {
                                fVar2 = null;
                            }
                            if (fVar2 != null) {
                                g2Var4.W = null;
                                d44.b6 b6Var = (d44.b6) fVar2.CH;
                                if (((Boolean) ((d44.g4) fVar2.CJ).invoke()).booleanValue() && h4Var.K != b6Var.C) {
                                    String strM2 = g2Var4.M();
                                    k32.c cVar3 = strM2 != null ? new k32.c(strM2) : null;
                                    String str14 = cVar3 != null ? cVar3.B : null;
                                    if (str14 == null || str14.equals(str13)) {
                                        d44.bb bbVar = b6Var.C;
                                        j4.x xVar = h4Var.G;
                                        ArrayList arrayList = new ArrayList();
                                        ListIterator listIterator = xVar.listIterator();
                                        while (true) {
                                            j4.b6 b6Var2 = (j4.b6) listIterator;
                                            if (b6Var2.hasNext()) {
                                                Object next = b6Var2.next();
                                                if (((d44.h5) next).B() == bbVar) {
                                                    arrayList.add(next);
                                                }
                                            } else {
                                                int size = arrayList.size();
                                                int i24 = 0;
                                                while (i24 < size) {
                                                    Object obj2 = arrayList.get(i24);
                                                    i24++;
                                                    h4Var.C((d44.h5) obj2, new LinkDropped());
                                                }
                                                d44.bb bbVar2 = b6Var.C;
                                                if (!bbVar2.K1) {
                                                    bbVar2.KC = true;
                                                }
                                                d44.cp cpVar = g2Var4.M;
                                                if (cpVar.K(bbVar2) != null) {
                                                    d44.cm cmVarK = cpVar.K(bbVar2);
                                                    if (cmVarK != null) {
                                                        cmVarK.K(null);
                                                        cmVarK.L(false);
                                                    }
                                                } else {
                                                    p51.k kVar = cpVar.H;
                                                    if (kVar != null) {
                                                        if (kVar.CF != bbVar2) {
                                                            kVar = null;
                                                        }
                                                        if (kVar != null && (cmVar = (d44.cm) kVar.CG) != null) {
                                                            cpVar.H = null;
                                                            ArrayList arrayList2 = cpVar.F;
                                                            d44.cm cmVar2 = new d44.cm(cmVar.B, cmVar.C, cmVar.D, false, null);
                                                            cmVar2.H = true;
                                                            arrayList2.add(new p51.k(bbVar2, cmVar2));
                                                        }
                                                    }
                                                    g2Var4.B1.setValue(bbVar2);
                                                    d44.g2.X(g2Var4, b6Var, str13, 2);
                                                }
                                                bbVar2 = null;
                                                g2Var4.B1.setValue(bbVar2);
                                                d44.g2.X(g2Var4, b6Var, str13, 2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    d44.g2 g2Var5 = ((d44.fn) this.CK).D;
                    if (z8) {
                        g2Var5.W((String) this.CL);
                    } else {
                        String str15 = (String) this.CL;
                        if (g2Var5.M() == null) {
                            g2Var5.B4(str15);
                        }
                    }
                }
                int iOrdinal3 = ((g33.h) this.CM).ordinal();
                if ((iOrdinal3 == 2 || iOrdinal3 == 3 || iOrdinal3 == 11) && i == 0) {
                    ((d44.fn) this.CK).D.B3 = null;
                }
                boolean z12 = ((d44.fn) this.CK).B.B;
                boolean z13 = this.CJ;
                if (z12) {
                    if (z13) {
                        ((d44.fn) this.CK).C((String) this.CL);
                        d44.bm bmVar = ((d44.fn) this.CK).C;
                        boolean z14 = false;
                        if (((g33.h) this.CM).CL && i == 0) {
                            z14 = true;
                        }
                        p93.d1 d1Var = bmVar.D;
                        if (!z14 || (flVar = (d44.fl) d1Var.getValue()) == null || !flVar.B46()) {
                            d1Var.Q(null);
                        }
                    }
                    if (i != 0) {
                        ((d44.fn) this.CK).B(i, (String) this.CL, (g33.h) this.CM);
                    }
                    if (i == 0 && !zEquals) {
                        int iOrdinal4 = ((g33.h) this.CM).ordinal();
                        if (iOrdinal4 != 0) {
                            z = iOrdinal4 == 1;
                        }
                        d44.g2 g2Var6 = ((d44.fn) this.CK).D;
                        String str16 = (String) this.CL;
                        if (z) {
                            d44.cp cpVar2 = g2Var6.M;
                            d44.bw bwVar2 = g2Var6.D;
                            b01.c cVarF = bwVar2.F();
                            if (cVarF != null) {
                                String str17 = (String) cVarF.CF;
                                if (!(str17 != null ? str17.equals(str16) : false)) {
                                    cVarF = null;
                                }
                                if (cVarF != null) {
                                    d44.bv bvVarC2 = bwVar2.C();
                                    if ((bvVarC2 instanceof d44.bt ? (d44.bt) bvVarC2 : null) != null) {
                                        bwVar2.H(null);
                                    }
                                    ((p69.b) cVarF.CJ).invoke();
                                    d44.bb bbVarP = cpVar2.P((g74.b1) cVarF.CH);
                                    if (bbVarP != null) {
                                        cpVar2.J(bbVarP, rfVar);
                                    }
                                } else {
                                    bbVarB = bwVar2.B();
                                    if (bbVarB != null) {
                                        bvVarC = bwVar2.C();
                                        if (bvVarC instanceof d44.bs) {
                                            bsVar = (d44.bs) bvVarC;
                                        } else {
                                            bsVar = null;
                                        }
                                        str = bsVar != null ? bsVar.B : null;
                                        if (!(str != null ? str.equals(str16) : false)) {
                                            bbVarB = null;
                                        }
                                        if (bbVarB != null) {
                                            ((l04.f2) g2Var6.H.getValue()).B();
                                            cpVar2.J(bbVarB, rfVar);
                                            bwVar2.G();
                                        }
                                    }
                                }
                            } else {
                                bbVarB = bwVar2.B();
                                if (bbVarB != null) {
                                    bvVarC = bwVar2.C();
                                    if (bvVarC instanceof d44.bs) {
                                        bsVar = (d44.bs) bvVarC;
                                    } else {
                                        bsVar = null;
                                    }
                                    if (bsVar != null) {
                                    }
                                    if (!(str != null ? str.equals(str16) : false)) {
                                        bbVarB = null;
                                    }
                                    if (bbVarB != null) {
                                        ((l04.f2) g2Var6.H.getValue()).B();
                                        cpVar2.J(bbVarB, rfVar);
                                        bwVar2.G();
                                    }
                                }
                            }
                        } else {
                            d44.bw bwVar3 = g2Var6.D;
                            d44.bv bvVarC3 = bwVar3.C();
                            d44.bs bsVar2 = bvVarC3 instanceof d44.bs ? (d44.bs) bvVarC3 : null;
                            String str18 = bsVar2 != null ? bsVar2.B : null;
                            if (str18 != null ? str18.equals(str16) : false) {
                                Iterator it = p52.b2.DT(bwVar3.D).iterator();
                                while (it.hasNext()) {
                                    ((p69.b) it.next()).invoke();
                                }
                            }
                            b01.c cVarF2 = bwVar3.F();
                            if (cVarF2 != null) {
                                String str19 = (String) cVarF2.CF;
                                if (!(str19 != null ? str19.equals(str16) : false)) {
                                    cVarF2 = null;
                                }
                                if (cVarF2 != null) {
                                    ((p69.b) cVarF2.CK).invoke();
                                }
                            }
                        }
                    }
                } else {
                    if (z13) {
                        ((d44.fn) this.CK).C((String) this.CL);
                    }
                    if (i != 0) {
                        ((d44.fn) this.CK).B(i, (String) this.CL, (g33.h) this.CM);
                    }
                }
                return b2Var2;
            case 7:
                c09.b6 b6Var3 = (c09.b6) this.CK;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p69.g gVar2 = (p69.g) this.CL;
                    this.CJ = true;
                    objL = gVar2.invoke(this);
                    if (objL == bVar7) {
                        return bVar7;
                    }
                }
                b6Var3.CM = null;
                ((HashMap) b6Var3.CN).put((d44.fs) this.CM, objL);
                ((b76.bd) b6Var3.CK).invoke();
                return p51.b2.B;
            case 8:
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d45.cw cwVar = new d45.cw(p93.v.B2(h9.j.BX(new d45.cv((g74.n) this.CK, (g74.b1) this.CL)), 1), objArr == true ? 1 : 0);
                    h3 h3Var = new h3((d45.bh) this.CM, b102);
                    this.CJ = true;
                    if (cwVar.B(h3Var, this) == bVar8) {
                        return bVar8;
                    }
                }
                return p51.b2.B;
            case 9:
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cf cfVar = ((h80.b1) this.CK).F;
                    com.anthropic.claude.app.main.p pVar = new com.anthropic.claude.app.main.p((MainAppScreens) this.CL);
                    this.CJ = true;
                    if (p93.v.B7(cfVar, pVar, this) == bVar9) {
                        return bVar9;
                    }
                }
                ((h9.c6) this.CM).setValue(Boolean.TRUE);
                return p51.b2.B;
            case 10:
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    g53.b bVar11 = (g53.b) this.CK;
                    this.CJ = true;
                    objL = bVar11.C(this);
                    if (objL == bVar10) {
                        return bVar10;
                    }
                }
                g53.q qVar = (g53.q) objL;
                if (qVar != null) {
                    String str20 = qVar.CF;
                    g53.m mVar = (g53.m) this.CL;
                    g56.g gVar3 = (g56.g) this.CM;
                    if (mVar.V(str20) && ((g56.b9) gVar3).H(str20) == null && !mVar.BB(str20, qVar.CG)) {
                        return qVar;
                    }
                }
                return null;
            case 11:
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    g21.t tVar = (g21.t) this.CK;
                    d07.c cVar4 = new d07.c(this.CL, (byte) 6);
                    this.CJ = true;
                    if (d47.dn.B(tVar, cVar4, new d44.bk(this)) == bVar12) {
                        return bVar12;
                    }
                }
                ((h9.c6) this.CM).setValue(Boolean.FALSE);
                return p51.b2.B;
            case 12:
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new b72.h((d93.bc_) this.CK, (byte) 22));
                    c72.bd bdVar = new c72.bd((d48.l) this.CL, (k64.n) this.CM, b44);
                    this.CJ = true;
                    if (cgVarBX.B(bdVar, this) == bVar13) {
                        return bVar13;
                    }
                }
                return p51.b2.B;
            case 13:
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    com.anthropic.claude.ui.composeactivity.b bVar15 = (com.anthropic.claude.ui.composeactivity.b) this.CK;
                    g74.bb bbVar3 = (g74.bb) this.CL;
                    g12.j jVar3 = (g12.j) this.CM;
                    this.CJ = true;
                    if (p90.b9.BX(jVar3.C(), new c67.t(bbVar3, bVar15, (byte) 12), this) == bVar14) {
                        return bVar14;
                    }
                }
                return p51.b2.B;
            case 14:
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                p70.b2 b2Var3 = this.CJ ? (p70.b2) this.CK : new p70.b2();
                while (!b2Var3.CF) {
                    b61.g gVar4 = new b61.g((d50.dg) this.CL, (p70.b5) this.CM, b2Var3, b100);
                    this.CK = b2Var3;
                    this.CJ = true;
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (h9.j.B7(kVar2).BT(gVar4, this) == bVar16) {
                        return bVar16;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    com.anthropic.claude.app.onboarding.f fVar3 = (com.anthropic.claude.app.onboarding.f) this.CK;
                    d53.g gVar5 = fVar3.KD;
                    OnboardingPage onboardingPage = (OnboardingPage) this.CL;
                    k42.t tVar2 = (k42.t) this.CM;
                    d51.b8 b8Var = new d51.b8(onboardingPage, fVar3);
                    this.CJ = true;
                    gVar5.getClass();
                    if (gVar5.C(onboardingPage, tVar2, b8Var, new c78.f1(gVar5, this, b78)) == bVar17) {
                        return bVar17;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.k kVar3 = ((e81.f7) this.CK).B5;
                    d38.gp gpVar = new d38.gp(this.CM, (p58.f) (objArr2 == true ? 1 : 0), b102);
                    this.CJ = true;
                    if (p93.v.B7(kVar3, gpVar, this) == bVar18) {
                        return bVar18;
                    }
                }
                ((p69.g) this.CL).invoke(Boolean.FALSE);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                d54.gb gbVar = (d54.gb) this.CL;
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d54.g8 g8Var = new d54.g8(gbVar, b78);
                    this.CJ = true;
                    if (p90.b9.C1(48L, g8Var, this) == bVar19) {
                        return bVar19;
                    }
                }
                if (p52.b2.CF(((l04.cp) ((l04.b6) this.CK).D.getValue()).D) instanceof ClaudeAppOverlay.ViewerCover) {
                    gbVar.J.G();
                } else {
                    gbVar.J.B();
                }
                gbVar.K.setValue(null);
                ((p69.b) this.CM).invoke();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d44.bm bmVar2 = (d44.bm) this.CK;
                    d44.fl flVar2 = ((sx) this.CL).B;
                    this.CJ = true;
                    if (bmVar2.B(flVar2, new d44.bk(bmVar2, this, objArr3 == true ? 1 : 0)) == bVar20) {
                        return bVar20;
                    }
                }
                ((p69.b) this.CM).invoke();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p59.b bVar21 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d54.d1 d1VarF = g10.b.F(new p7((d94.c2) this.CK, (p69.b) this.CM, b44));
                    st stVar = new st((h9.c6) this.CL, objArr4 == true ? 1 : 0);
                    this.CJ = true;
                    if (d1VarF.B(stVar, this) == bVar21) {
                        return bVar21;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    xr xrVar = new xr(p93.br.C(((g29.d) this.CK).CN, h9.j.BX(new xj((h0.df) this.CL, (byte) 1))), objArr5 == true ? 1 : 0);
                    h3 h3Var2 = new h3((k23.f) this.CM, b44);
                    this.CJ = true;
                    if (xrVar.B(h3Var2, this) == bVar22) {
                        return bVar22;
                    }
                }
                return p51.b2.B;
            case 21:
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d52.q qVar2 = new d52.q(1, (p90.c7) this.CK, null, "", "5e403bd0fc3d", 0, (byte) 27);
                    c62.b6 b6Var4 = new c62.b6(this.CL, this.CM, (byte) 10);
                    this.CJ = true;
                    if (f07.b.P(qVar2, b6Var4, this) == bVar23) {
                        return bVar23;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p59.b bVar24 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e59.h hVar2 = (e59.h) this.CK;
                    p93.cd cdVar = hVar2.BV;
                    c67.t tVar3 = new c67.t((h9.dq) this.CL, hVar2, b101);
                    this.CJ = true;
                    if (p93.v.B7(cdVar, tVar3, this) == bVar24) {
                        return bVar24;
                    }
                }
                ((bg7) this.CM).Q(bg4.CF);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p59.b bVar25 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objL;
                }
                p93.cg cgVarBX2 = h9.j.BX(new vb((dt8) this.CK, (h70.x) this.CL, (g74.b0) this.CM, b100));
                cm cmVar3 = new cm((byte) 29, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX2, cmVar3, this);
                return objB7 == bVar25 ? bVar25 : objB7;
            case 24:
                p59.b bVar26 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p90.bf bfVarM = p90.b9.M((p90.b8) this.CK, null, 0, new lw((k58.bb) this.CL, (d55.jh) this.CM, b100), 3);
                    this.CJ = true;
                    if (bfVarM.V(this) == bVar26) {
                        return bVar26;
                    }
                }
                return p51.b2.B;
            case 25:
                p51.j.F(obj);
                ((p69.g) this.CL).invoke(new d38.x((k58.bb) this.CK, (b54) this.CM, this.CJ, b56));
                return p51.b2.B;
            case 26:
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    i33.b5 b5Var = new i33.b5(h9.j.BX(new d55.kn((h9.cf) this.CK, (d56.x) this.CL, b103)), (byte) 17);
                    d51.c1 c1Var = new d51.c1((f1.d) this.CM, (byte) 2);
                    this.CJ = true;
                    if (p93.v.P(b5Var, c1Var, this) == bVar27) {
                        return bVar27;
                    }
                }
                return p51.b2.B;
            case 27:
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    vVar = (d60.v) this.CK;
                } else {
                    vVar = (d60.v) this.CL;
                    d59.h hVarF = vVar.F();
                    Activity activity = (Activity) this.CM;
                    String strF = g35.f.F(activity, R.string._0_resource_name_obfuscated_res_0x7f140092);
                    this.CK = vVar;
                    this.CJ = true;
                    objL = !hVarF.F() ? d59.bg.CF : hVarF.L(activity, strF, null, new d59.g(hVarF, this, b102));
                    if (objL == bVar28) {
                        return bVar28;
                    }
                }
                vVar.K6.setValue(Boolean.valueOf(objL == d59.bg.CH));
                return p51.b2.B;
            case 28:
                p51.j.F(obj);
                d62.z zVar = (d62.z) this.CK;
                d62.r rVar = (d62.r) this.CL;
                Long l = (Long) this.CM;
                boolean z15 = this.CJ;
                d66.f fVar4 = zVar.CG;
                if (!(fVar4 instanceof d66.d)) {
                    if (rVar.equals(d62.q.CH)) {
                        nVar = null;
                    } else if (rVar.equals(d62.p.CH)) {
                        nVar = new d62.n(14, null, "unknown_error", false);
                    } else {
                        if (!(rVar instanceof d62.n)) {
                            o80.k.X();
                            return null;
                        }
                        nVar = (d62.n) rVar;
                    }
                    c68.b1 b1Var2 = zVar.CJ;
                    if (nVar == null) {
                        String strZG = fVar4.ZG();
                        int i39 = 4;
                        if (fVar4 instanceof d66.b) {
                            c68.m.H(b1Var2, new c70.ck(strZG, i39, l, Boolean.valueOf(z15), b));
                        } else {
                            i39 = 3;
                            if (fVar4 instanceof d66.c) {
                                c68.m.H(b1Var2, new c70.ck(strZG, i39, l, Boolean.valueOf(z15), b));
                            }
                        }
                    } else {
                        c68.m.H(b1Var2, new c70.cj(fVar4.ZG(), nVar.B, nVar.C, l, Boolean.valueOf(z15), b104));
                    }
                }
                return p51.b2.B;
            default:
                p51.b2 b2Var4 = p51.b2.B;
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var4;
                }
                d64.bm bmVar3 = (d64.bm) this.CK;
                d55.kn knVar = new d55.kn((d64.b3) this.CL, (h9.dq) this.CM, (byte) 16);
                this.CJ = true;
                if (bmVar3.B == null || (objT = p90.b9.T(new hg(bmVar3, knVar, b56), this)) != bVar29) {
                    objT = b2Var4;
                }
                return objT == bVar29 ? bVar29 : b2Var4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(p69.g gVar, k58.bb bbVar, b54 b54Var, boolean z) {
        super(2, null);
        this.CH = (byte) 25;
        this.CL = gVar;
        this.CK = bbVar;
        this.CM = b54Var;
        this.CJ = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(d44.fn fnVar, String str, boolean z, g33.h hVar) {
        super(2, null);
        this.CH = (byte) 6;
        this.CK = fnVar;
        this.CL = str;
        this.CJ = z;
        this.CM = hVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(d94.c2 c2Var, p69.b bVar, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 19;
        this.CK = c2Var;
        this.CM = bVar;
        this.CL = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(p69.g gVar, c09.b6 b6Var, d44.fs fsVar) {
        super(2, null);
        this.CH = (byte) 7;
        this.CL = gVar;
        this.CK = b6Var;
        this.CM = fsVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
    }
}
