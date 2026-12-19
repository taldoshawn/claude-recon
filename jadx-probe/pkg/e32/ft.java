package e32;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.b64;
import d54.bn1;
import d54.ss;
import d54.v5;
import d54.vn;
import d54.x4;
import d54.x7;
import d54.zm;
import d98.b01;
import d98.b24;
import d98.b27;
import d98.b66;
import d98.bn5;
import d98.c32;
import d98.dj9;
import d98.sj;
import d98.tt;
import d98.vd;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class ft extends p70.r implements p69.j {
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ ks CH;
    public final /* synthetic */ mg CJ;
    public final /* synthetic */ p69.k CK;
    public final /* synthetic */ p69.j CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ j77.f3 CN;
    public final /* synthetic */ p69.b CP;
    public final /* synthetic */ p69.k JX;
    public final /* synthetic */ p69.b JZ;
    public final /* synthetic */ p69.b K0;
    public final /* synthetic */ p69.j K1;
    public final /* synthetic */ p69.j K2;
    public final /* synthetic */ p69.b K3;
    public final /* synthetic */ p69.b K4;
    public final /* synthetic */ p69.b K5;
    public final /* synthetic */ boolean K6;
    public final /* synthetic */ boolean K7;
    public final /* synthetic */ boolean K8;
    public final /* synthetic */ e33.b K9;
    public final /* synthetic */ p69.k KB;
    public final /* synthetic */ p69.b KC;
    public final /* synthetic */ p69.b KD;
    public final /* synthetic */ p69.g KF;
    public final /* synthetic */ x KG;
    public final /* synthetic */ k51.bz KH;
    public final /* synthetic */ p69.j KJ;
    public final /* synthetic */ p69.j KK;
    public final /* synthetic */ p69.k KL;
    public final /* synthetic */ k1.b2 KM;
    public final /* synthetic */ p69.b KN;
    public final /* synthetic */ p69.m KP;
    public final /* synthetic */ p69.j KQ;
    public final /* synthetic */ c KR;
    public final /* synthetic */ c KS;
    public final /* synthetic */ p69.b KT;
    public final /* synthetic */ q9 KV;
    public final /* synthetic */ k47.c0 KW;
    public final /* synthetic */ p69.b KX;
    public final /* synthetic */ p69.g KZ;
    public final /* synthetic */ boolean L0;
    public final /* synthetic */ p69.b L1;
    public final /* synthetic */ p69.j L2;
    public final /* synthetic */ String L3;
    public final /* synthetic */ p69.b L4;
    public final /* synthetic */ boolean L5;
    public final /* synthetic */ p69.b L6;
    public final /* synthetic */ p69.b L7;
    public final /* synthetic */ j6.w L8;
    public final /* synthetic */ j6.w L9;
    public final /* synthetic */ pf LB;
    public final /* synthetic */ p69.b LC;
    public final /* synthetic */ p69.b LD;
    public final /* synthetic */ p69.j LF;
    public final /* synthetic */ p69.j LG;
    public final /* synthetic */ k47.br LH;
    public final /* synthetic */ p69.j LJ;
    public final /* synthetic */ p69.b LK;
    public final /* synthetic */ p69.b LL;
    public final /* synthetic */ p69.b LM;
    public final /* synthetic */ boolean LN;
    public final /* synthetic */ kv LP;
    public final /* synthetic */ p69.g LQ;
    public final /* synthetic */ p69.g LR;
    public final /* synthetic */ p69.b LS;
    public final /* synthetic */ md LT;
    public final /* synthetic */ p69.b LV;
    public final /* synthetic */ String LW;
    public final /* synthetic */ List LX;
    public final /* synthetic */ int LZ;
    public final /* synthetic */ d5.dl M0;
    public final /* synthetic */ k61.cp M1;
    public final /* synthetic */ p69.b M2;
    public final /* synthetic */ p69.b M3;
    public final /* synthetic */ p69.b M4;
    public final /* synthetic */ p69.b M5;
    public final /* synthetic */ p69.b M6;
    public final /* synthetic */ p69.g M7;
    public final /* synthetic */ p69.g M8;
    public final /* synthetic */ p69.g M9;
    public final /* synthetic */ p69.g MB;
    public final /* synthetic */ k67.bg MC;
    public final /* synthetic */ l2 MD;
    public final /* synthetic */ boolean MF;
    public final /* synthetic */ l8 MG;
    public final /* synthetic */ j6.w MH;
    public final /* synthetic */ p69.g MJ;
    public final /* synthetic */ p69.k MK;
    public final /* synthetic */ boolean ML;
    public final /* synthetic */ p69.j MM;
    public final /* synthetic */ p69.j MN;
    public final /* synthetic */ p69.j MP;
    public final /* synthetic */ p69.b MQ;
    public final /* synthetic */ boolean MR;
    public final /* synthetic */ p69.k MS;
    public final /* synthetic */ p69.g MT;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft(k0 k0Var, ks ksVar, mg mgVar, p69.k kVar, p69.j jVar, boolean z, j77.f3 f3Var, p69.b bVar, p69.k kVar2, p69.b bVar2, p69.b bVar3, p69.j jVar2, p69.j jVar3, p69.b bVar4, p69.b bVar5, p69.b bVar6, boolean z8, boolean z10, boolean z11, e33.b bVar7, p69.k kVar3, p69.b bVar8, p69.b bVar9, p69.g gVar, x xVar, k51.bz bzVar, p69.j jVar4, p69.j jVar5, p69.k kVar4, k1.b2 b2Var, p69.b bVar10, p69.m mVar, p69.j jVar6, c cVar, c cVar2, p69.b bVar11, q9 q9Var, k47.c0 c0Var, p69.b bVar12, p69.g gVar2, boolean z12, p69.b bVar13, p69.j jVar7, String str, p69.b bVar14, boolean z13, p69.b bVar15, p69.b bVar16, j6.w wVar, j6.w wVar2, pf pfVar, p69.b bVar17, p69.b bVar18, p69.j jVar8, p69.j jVar9, k47.br brVar, p69.j jVar10, p69.b bVar19, p69.b bVar20, p69.b bVar21, boolean z14, kv kvVar, p69.g gVar3, p69.g gVar4, p69.b bVar22, md mdVar, p69.b bVar23, String str2, List list, int i, d5.dl dlVar, k61.cp cpVar, p69.b bVar24, p69.b bVar25, p69.b bVar26, p69.b bVar27, p69.b bVar28, p69.g gVar5, p69.g gVar6, p69.g gVar7, p69.g gVar8, k67.bg bgVar, l2 l2Var, boolean z15, l8 l8Var, j6.w wVar3, p69.g gVar9, p69.k kVar5, boolean z16, p69.j jVar11, p69.j jVar12, p69.j jVar13, p69.b bVar29, boolean z17, p69.k kVar6, p69.g gVar10) {
        super(2);
        this.CG = k0Var;
        this.CH = ksVar;
        this.CJ = mgVar;
        this.CK = kVar;
        this.CL = jVar;
        this.CM = z;
        this.CN = f3Var;
        this.CP = bVar;
        this.JX = kVar2;
        this.JZ = bVar2;
        this.K0 = bVar3;
        this.K1 = jVar2;
        this.K2 = jVar3;
        this.K3 = bVar4;
        this.K4 = bVar5;
        this.K5 = bVar6;
        this.K6 = z8;
        this.K7 = z10;
        this.K8 = z11;
        this.K9 = bVar7;
        this.KB = kVar3;
        this.KC = bVar8;
        this.KD = bVar9;
        this.KF = gVar;
        this.KG = xVar;
        this.KH = bzVar;
        this.KJ = jVar4;
        this.KK = jVar5;
        this.KL = kVar4;
        this.KM = b2Var;
        this.KN = bVar10;
        this.KP = mVar;
        this.KQ = jVar6;
        this.KR = cVar;
        this.KS = cVar2;
        this.KT = bVar11;
        this.KV = q9Var;
        this.KW = c0Var;
        this.KX = bVar12;
        this.KZ = gVar2;
        this.L0 = z12;
        this.L1 = bVar13;
        this.L2 = jVar7;
        this.L3 = str;
        this.L4 = bVar14;
        this.L5 = z13;
        this.L6 = bVar15;
        this.L7 = bVar16;
        this.L8 = wVar;
        this.L9 = wVar2;
        this.LB = pfVar;
        this.LC = bVar17;
        this.LD = bVar18;
        this.LF = jVar8;
        this.LG = jVar9;
        this.LH = brVar;
        this.LJ = jVar10;
        this.LK = bVar19;
        this.LL = bVar20;
        this.LM = bVar21;
        this.LN = z14;
        this.LP = kvVar;
        this.LQ = gVar3;
        this.LR = gVar4;
        this.LS = bVar22;
        this.LT = mdVar;
        this.LV = bVar23;
        this.LW = str2;
        this.LX = list;
        this.LZ = i;
        this.M0 = dlVar;
        this.M1 = cpVar;
        this.M2 = bVar24;
        this.M3 = bVar25;
        this.M4 = bVar26;
        this.M5 = bVar27;
        this.M6 = bVar28;
        this.M7 = gVar5;
        this.M8 = gVar6;
        this.M9 = gVar7;
        this.MB = gVar8;
        this.MC = bgVar;
        this.MD = l2Var;
        this.MF = z15;
        this.MG = l8Var;
        this.MH = wVar3;
        this.MJ = gVar9;
        this.MK = kVar5;
        this.ML = z16;
        this.MM = jVar11;
        this.MN = jVar12;
        this.MP = jVar13;
        this.MQ = bVar29;
        this.MR = z17;
        this.MS = kVar6;
        this.MT = gVar10;
    }

    public static final void C(p69.b bVar, k1.b2 b2Var, m4.dh dhVar, p69.b bVar2, p69.b bVar3, h9.c6 c6Var, h9.c6 c6Var2) {
        if (((Boolean) bVar.invoke()).booleanValue()) {
            k1.b2 b2Var2 = k1.b2.C;
            if (b2Var.B(7) && dhVar != null) {
                dhVar.DX();
            }
        } else {
            bVar2.invoke();
        }
        if (!R(c6Var) || ((Number) bVar3.invoke()).floatValue() <= 0.0f) {
            return;
        }
        c6Var2.setValue(Boolean.TRUE);
    }

    public static final boolean D(k0 k0Var, ks ksVar, h9.c6 c6Var, h9.c6 c6Var2) {
        if (k0Var.XX(ksVar)) {
            return false;
        }
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            return ((Boolean) c6Var.getValue()).booleanValue() && ((Boolean) k0Var.QZ.getValue()).booleanValue() && V(k0Var, c6Var2);
        }
        return k0Var.VQ() && V(k0Var, c6Var2);
    }

    public static final boolean F(k0 k0Var, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3) {
        h2 h2VarS6;
        if (!((Boolean) c6Var.getValue()).booleanValue() && V(k0Var, c6Var2) && k0Var.BC2(((Boolean) c6Var3.getValue()).booleanValue())) {
            return !k0Var.XM() || (h2VarS6 = k0Var.S6()) == null || h2VarS6.B();
        }
        return false;
    }

    public static final boolean G(k0 k0Var, ks ksVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4) {
        return (!D(k0Var, ksVar, c6Var, c6Var2) || ((Boolean) c6Var3.getValue()).booleanValue() || ((Boolean) c6Var4.getValue()).booleanValue()) ? false : true;
    }

    public static final boolean H(e36.x xVar, String str, p69.b bVar) {
        return (xVar.B == null && str == null && !((Boolean) bVar.invoke()).booleanValue()) ? false : true;
    }

    public static final j77.bm J(j73.bg bgVar, j77.f8 f8Var, k0 k0Var, h9.c6 c6Var, e42.h hVar, ks ksVar, h9.c6 c6Var2, i41.m mVar, p69.g gVar) {
        return j77.f0.V(new sj(k0Var, (byte) 20), new sj(k0Var, (byte) 21), bgVar, new sj(k0Var, (byte) 22), f8Var, new b7.c(c6Var, (Object) hVar, (Object) k0Var, (Object) ksVar, (Object) c6Var2, (byte) 12), mVar, gVar);
    }

    public static /* synthetic */ j77.bm K(j73.bg bgVar, j77.f8 f8Var, k0 k0Var, h9.c6 c6Var, e42.h hVar, ks ksVar, h9.c6 c6Var2, dl dlVar) {
        return J(bgVar, f8Var, k0Var, c6Var, hVar, ksVar, c6Var2, null, dlVar);
    }

    public static final int L(h9.cf cfVar) {
        return cfVar.N();
    }

    public static final k47.c4 M(k67.q qVar) {
        return (k47.c4) qVar.getValue();
    }

    public static final boolean N(j73.bg bgVar, j77.f8 f8Var) {
        j73.f fVar = (j73.f) bgVar;
        return (fVar.F() && fVar.B() && (!fVar.D() || !f8Var.B())) ? false : true;
    }

    public static final boolean P(h9.dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean Q(h9.dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean R(h9.c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final void S(k0 k0Var, e42.h hVar, k1.p pVar, l7 l7Var, h9.c6 c6Var, h9.c6 c6Var2) {
        if (k0Var.SZ() == null) {
            if (hVar.B().equals(e42.d.CH) && Z(k0Var, pVar, l7Var, c6Var)) {
                return;
            }
            k0Var.B88(j77.f9.Mic);
            p69.b bVar = (p69.b) c6Var2.getValue();
            if (bVar != null) {
                bVar.invoke();
            }
        }
    }

    public static final boolean T(l7 l7Var, j73.bg bgVar, j77.f8 f8Var, h9.c6 c6Var) {
        return !l7Var.C().equals(qd.CH) && ((j73.f) bgVar).D() && !((k61.cc) c6Var.getValue()).BD() && f8Var.B();
    }

    public static final boolean V(k0 k0Var, h9.dq dqVar) {
        return !((Boolean) dqVar.getValue()).booleanValue() || k0Var.XQ();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    public static final k47.c4 W(k47.c0 c0Var, k47.bb bbVar, boolean z, k0 k0Var, h9.c6 c6Var, boolean z8, h9.dq dqVar, h9.c6 c6Var2, p69.b bVar, p69.b bVar2, h9.bf bfVar, int i, int i24) {
        boolean z10;
        boolean z11;
        int i39 = i24 & 1;
        h9.bs bsVar = h9.l.B;
        if (i39 != 0) {
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = new dn(c6Var, (byte) 0);
                bfVar.CQ(objBV);
            }
            bVar = (p69.b) objBV;
        }
        if ((i24 & 2) == 0) {
            z10 = true;
        } else if (k26.b4.B6(c0Var)) {
            if (!z8) {
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    boolean zBooleanValue = ((Boolean) dqVar.getValue()).booleanValue();
                    j4.k.F(lVarB, lVarC, gVarG);
                    if (!zBooleanValue) {
                        z10 = false;
                        if (bbVar != null) {
                        }
                    }
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            z10 = true;
        } else {
            z10 = false;
            if (bbVar != null && ((Boolean) bbVar.D.invoke()).booleanValue()) {
                z10 = true;
            }
        }
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new dn(c6Var2, (byte) 1);
            bfVar.CQ(objBV2);
        }
        p69.b bVar3 = (p69.b) objBV2;
        if (z) {
            z11 = k0Var.JZ.B();
        }
        return k26.b4.BH(c0Var, bVar2, bVar, z10, bVar3, z11, bfVar, ((i << 6) & 896) | 24576, 64);
    }

    public static final boolean X(k0 k0Var, h9.dq dqVar, h9.c6 c6Var, h9.dq dqVar2) {
        boolean zBooleanValue = ((Boolean) dqVar.getValue()).booleanValue();
        boolean z = false;
        if (V(k0Var, c6Var) && ((Boolean) dqVar2.getValue()).booleanValue() && !k0Var.WL()) {
            z = true;
        }
        float f = g4.B;
        if (!k0Var.W3() || k0Var.XR()) {
            return false;
        }
        if (zBooleanValue || z) {
            return true;
        }
        return k0Var.Z8() && !((Boolean) k0Var.LQ.getValue()).booleanValue();
    }

    public static final boolean Z(k0 k0Var, k1.p pVar, l7 l7Var, h9.c6 c6Var) {
        g21.k kVar = k0Var.JZ.B;
        k2.C.getClass();
        if (!g21.p.C(kVar, k2.BB())) {
            return false;
        }
        ((k61.b8) c6Var.getValue()).D(k61.b7.CG);
        pVar.C(false);
        if (p70.q.H(l7Var.B(), "voice")) {
            return true;
        }
        l7Var.D.C(l7Var, l7.G[0], "voice");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:126:0x035a  */
    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX WARN: Code duplicated, block: B:170:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:191:0x055f  */
    /* JADX WARN: Code duplicated, block: B:203:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:214:0x067b  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:230:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:239:0x074c  */
    /* JADX WARN: Code duplicated, block: B:244:0x077a  */
    /* JADX WARN: Code duplicated, block: B:257:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:308:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:322:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:381:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:394:0x0d15  */
    /* JADX WARN: Code duplicated, block: B:399:0x0d33  */
    /* JADX WARN: Code duplicated, block: B:404:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:481:0x0fb0  */
    /* JADX WARN: Code duplicated, block: B:486:0x0ff1  */
    /* JADX WARN: Code duplicated, block: B:502:0x103b  */
    /* JADX WARN: Code duplicated, block: B:512:0x1054  */
    /* JADX WARN: Code duplicated, block: B:520:0x1081  */
    /* JADX WARN: Code duplicated, block: B:525:0x109d  */
    /* JADX WARN: Code duplicated, block: B:545:0x113b  */
    /* JADX WARN: Code duplicated, block: B:564:0x11a8  */
    /* JADX WARN: Code duplicated, block: B:594:0x1309  */
    /* JADX WARN: Code duplicated, block: B:599:0x132f  */
    /* JADX WARN: Code duplicated, block: B:612:0x1398  */
    /* JADX WARN: Code duplicated, block: B:641:0x1438  */
    /* JADX WARN: Code duplicated, block: B:649:0x145c  */
    /* JADX WARN: Code duplicated, block: B:660:0x14a3  */
    /* JADX WARN: Code duplicated, block: B:710:0x1623  */
    /* JADX WARN: Code duplicated, block: B:715:0x163e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:740:0x1752  */
    /* JADX WARN: Code duplicated, block: B:745:0x177c  */
    /* JADX WARN: Code duplicated, block: B:753:0x17b1  */
    /* JADX WARN: Code duplicated, block: B:758:0x17cc  */
    /* JADX WARN: Code duplicated, block: B:763:0x195d  */
    /* JADX WARN: Type inference failed for: r7v60, types: [e32.dl] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void B(h9.m mVar, int i) {
        Object obj;
        Object obj2;
        boolean z;
        boolean z8;
        boolean z10;
        Object obj3;
        Object obj4;
        final boolean z11;
        j77.bm bmVar;
        j77.bm bmVar2;
        j77.bm bmVar3;
        boolean z12;
        Object obj5;
        Object obj6;
        boolean z13;
        Object obj7;
        Object obj8;
        Object obj9;
        boolean z14;
        boolean z15;
        Object obj10;
        boolean z16;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        c cVar;
        boolean z17;
        Object obj15;
        Object obj16;
        boolean z18;
        Object obj17;
        k47.bb bbVarB;
        Object obj18;
        Object obj19;
        j6.w wVarB;
        boolean z19;
        n nVarG;
        boolean z20;
        boolean z21;
        Object obj20;
        j6.w wVar;
        i9.d dVarG;
        j6.w wVarS;
        boolean z22;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        Object obj25;
        Object obj26;
        e33.j jVar;
        e33.j jVar2;
        Object obj27;
        Object obj28;
        Object obj29;
        byte b = 2;
        h9.bf bfVar = (h9.bf) mVar;
        if (!bfVar.C1((i & 3) != 2, i & 1)) {
            bfVar.C4();
            return;
        }
        final k0 k0Var = this.CG;
        boolean zL = bfVar.L(k0Var);
        final ks ksVar = this.CH;
        boolean zL2 = zL | bfVar.L(ksVar);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        p58.f fVar = null;
        if (zL2) {
            final boolean z23 = false ? 1 : 0;
            h9.b3 b3VarC = h9.dl.C(new p69.b() { // from class: e32.d5
                @Override // p69.b
                public final Object invoke() {
                    boolean z24;
                    byte b44 = z23;
                    ks ksVar2 = ksVar;
                    k0 k0Var2 = k0Var;
                    switch (b44) {
                        case 0:
                            if (ksVar2 != null) {
                                z24 = false;
                                if (ksVar2 == k0Var2.S5()) {
                                }
                                return Boolean.valueOf(z24);
                            }
                            k0Var2.getClass();
                            z24 = true;
                            return Boolean.valueOf(z24);
                        default:
                            return Boolean.valueOf(k0Var2.QG(ksVar2));
                    }
                }
            });
            bfVar.CQ(b3VarC);
            obj = b3VarC;
        } else {
            obj = objBV;
            if (objBV == bsVar) {
                final byte z24 = false ? 1 : 0;
                h9.b3 b3VarC2 = h9.dl.C(new p69.b() { // from class: e32.d5
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z25;
                        byte b44 = z24;
                        ks ksVar2 = ksVar;
                        k0 k0Var2 = k0Var;
                        switch (b44) {
                            case 0:
                                if (ksVar2 != null) {
                                    z25 = false;
                                    if (ksVar2 == k0Var2.S5()) {
                                    }
                                    return Boolean.valueOf(z25);
                                }
                                k0Var2.getClass();
                                z25 = true;
                                return Boolean.valueOf(z25);
                            default:
                                return Boolean.valueOf(k0Var2.QG(ksVar2));
                        }
                    }
                });
                bfVar.CQ(b3VarC2);
                obj = b3VarC2;
            }
        }
        h9.dq dqVar = (h9.dq) obj;
        boolean zL3 = bfVar.L(k0Var) | bfVar.L(ksVar);
        Object objBV2 = bfVar.BV();
        final byte b44 = 1;
        if (zL3) {
            h9.b3 b3VarC3 = h9.dl.C(new p69.b() { // from class: e32.d5
                @Override // p69.b
                public final Object invoke() {
                    boolean z25;
                    byte b410 = b44;
                    ks ksVar2 = ksVar;
                    k0 k0Var2 = k0Var;
                    switch (b410) {
                        case 0:
                            if (ksVar2 != null) {
                                z25 = false;
                                if (ksVar2 == k0Var2.S5()) {
                                }
                                return Boolean.valueOf(z25);
                            }
                            k0Var2.getClass();
                            z25 = true;
                            return Boolean.valueOf(z25);
                        default:
                            return Boolean.valueOf(k0Var2.QG(ksVar2));
                    }
                }
            });
            bfVar.CQ(b3VarC3);
            obj2 = b3VarC3;
        } else {
            obj2 = objBV2;
            if (objBV2 == bsVar) {
                h9.b3 b3VarC4 = h9.dl.C(new p69.b() { // from class: e32.d5
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z25;
                        byte b410 = b44;
                        ks ksVar2 = ksVar;
                        k0 k0Var2 = k0Var;
                        switch (b410) {
                            case 0:
                                if (ksVar2 != null) {
                                    z25 = false;
                                    if (ksVar2 == k0Var2.S5()) {
                                    }
                                    return Boolean.valueOf(z25);
                                }
                                k0Var2.getClass();
                                z25 = true;
                                return Boolean.valueOf(z25);
                            default:
                                return Boolean.valueOf(k0Var2.QG(ksVar2));
                        }
                    }
                });
                bfVar.CQ(b3VarC4);
                obj2 = b3VarC4;
            }
        }
        h9.dq dqVar2 = (h9.dq) obj2;
        mg mgVar = this.CJ;
        if (mgVar != null) {
            z = mgVar.D;
        }
        final h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(z), bfVar);
        p69.j jVar3 = this.CL;
        p69.k kVar = this.CK;
        if (kVar == null && (mgVar == null || mgVar.D)) {
            z8 = false;
            if (jVar3 != null && k0Var.TJ()) {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        if (((Boolean) dqVar.getValue()).booleanValue()) {
            bfVar.CD(301459099);
            boolean zN = bfVar.N(k0Var) | bfVar.M(z8);
            Object objBV3 = bfVar.BV();
            Object obj30 = objBV3;
            if (zN || objBV3 == bsVar) {
                d38.bc_ bc_Var = new d38.bc_((Object) k0Var, z8, (byte) 8);
                bfVar.CQ(bc_Var);
                obj30 = bc_Var;
            }
            h9.j.R((p69.b) obj30, bfVar);
        } else {
            bfVar.CD(755334958);
        }
        bfVar.B4();
        j7.b.B1(bfVar.Q(l3.B));
        bfVar.CD(755384247);
        bfVar.B4();
        if (!this.CM) {
            z10 = k0Var.XS();
        }
        Object[] objArr = {k0Var};
        boolean zN2 = bfVar.N(k0Var);
        Object objBV4 = bfVar.BV();
        Object obj31 = objBV4;
        if (zN2 || objBV4 == bsVar) {
            sj sjVar = new sj(k0Var, (byte) 13);
            bfVar.CQ(sjVar);
            obj31 = sjVar;
        }
        final h9.c6 c6VarB4 = k67.bc_.B4(objArr, (p69.b) obj31, bfVar);
        final int size = k0Var.TG().size();
        j73.b9 b9Var = (j73.b9) g17.b.C(j73.b9.class, bfVar);
        g62.c cVar2 = (g62.c) g17.b.C(g62.c.class, bfVar);
        g10.d dVar = b9Var.J;
        boolean zN3 = bfVar.N(k0Var);
        p69.b bVar = this.CP;
        boolean zL4 = zN3 | bfVar.L(bVar);
        Object objBV5 = bfVar.BV();
        Object obj32 = objBV5;
        if (zL4 || objBV5 == bsVar) {
            e19.s sVar = new e19.s(k0Var, bVar, b);
            bfVar.CQ(sVar);
            obj32 = sVar;
        }
        p69.b bVar2 = (p69.b) obj32;
        boolean zN4 = bfVar.N(k0Var);
        Object objBV6 = bfVar.BV();
        byte b56 = 14;
        Object obj33 = objBV6;
        if (zN4 || objBV6 == bsVar) {
            sj sjVar2 = new sj(k0Var, (byte) 14);
            bfVar.CQ(sjVar2);
            obj33 = sjVar2;
        }
        p69.b bVar3 = (p69.b) obj33;
        boolean zN5 = bfVar.N(k0Var);
        Object objBV7 = bfVar.BV();
        Object obj34 = objBV7;
        if (zN5 || objBV7 == bsVar) {
            sj sjVar3 = new sj(k0Var, (byte) 15);
            bfVar.CQ(sjVar3);
            obj34 = sjVar3;
        }
        p69.b bVar4 = (p69.b) obj34;
        Object objBV8 = bfVar.BV();
        Object obj35 = objBV8;
        if (objBV8 == bsVar) {
            c26.b5 b5Var = new c26.b5((byte) 13);
            bfVar.CQ(b5Var);
            obj35 = b5Var;
        }
        p69.b bVar5 = (p69.b) obj35;
        boolean zN6 = bfVar.N(k0Var);
        Object objBV9 = bfVar.BV();
        Object obj36 = objBV9;
        if (zN6 || objBV9 == bsVar) {
            sj sjVar4 = new sj(k0Var, (byte) 19);
            bfVar.CQ(sjVar4);
            obj36 = sjVar4;
        }
        final j77.dl dlVarF = j77.dm.F(this.CN, bVar2, bVar3, bVar4, bVar5, (p69.b) obj36, bfVar, 24576, 32);
        boolean zM = bfVar.M(k0Var.W0()) | bfVar.L(dlVarF);
        Object objBV10 = bfVar.BV();
        if (zM) {
            j77.b7 b7Var = new j77.b7(dlVarF);
            bfVar.CQ(b7Var);
            obj3 = b7Var;
        } else {
            obj3 = objBV10;
            if (objBV10 == bsVar) {
                j77.b7 b7Var2 = new j77.b7(dlVarF);
                bfVar.CQ(b7Var2);
                obj3 = b7Var2;
            }
        }
        final j77.b7 b7Var3 = (j77.b7) obj3;
        if (P(dqVar2)) {
            bfVar.CD(301502457);
            boolean zN7 = bfVar.N(k0Var);
            p69.k kVar2 = this.JX;
            boolean zL5 = zN7 | bfVar.L(kVar2);
            Object objBV11 = bfVar.BV();
            Object obj37 = objBV11;
            if (zL5 || objBV11 == bsVar) {
                e27.c cVar3 = new e27.c(k0Var, kVar2, (byte) 9);
                bfVar.CQ(cVar3);
                obj37 = cVar3;
            }
            h9.j.R((p69.b) obj37, bfVar);
        } else {
            bfVar.CD(756707886);
        }
        bfVar.B4();
        boolean zN8 = bfVar.N(k0Var) | bfVar.N(dlVarF);
        Object objBV12 = bfVar.BV();
        Object obj38 = objBV12;
        if (zN8 || objBV12 == bsVar) {
            b24 b24Var = new b24((Object) k0Var, (Object) dlVarF, (p58.f) (false ? 1 : 0), (byte) 18);
            bfVar.CQ(b24Var);
            obj38 = b24Var;
        }
        h9.j.P(k0Var, dlVarF, (p69.j) obj38, bfVar);
        k61.b8 b8VarB = k61.b9.B(bfVar);
        boolean zL6 = bfVar.L(k0Var) | bfVar.L(dlVarF);
        p69.b bVar6 = this.JZ;
        boolean zL7 = zL6 | bfVar.L(bVar6);
        p69.b bVar7 = this.K0;
        boolean zL8 = zL7 | bfVar.L(bVar7);
        Object objBV13 = bfVar.BV();
        if (zL8 || objBV13 == bsVar) {
            objBV13 = bVar6 != null ? new b66(bVar7, dlVarF, bVar6, k0Var, b56) : null;
            bfVar.CQ(objBV13);
        }
        p69.b bVar8 = (p69.b) objBV13;
        boolean zBooleanValue = ((Boolean) dqVar.getValue()).booleanValue();
        p69.j jVar4 = this.K1;
        if (zBooleanValue) {
            bfVar.CD(301536749);
            boolean zN9 = bfVar.N(this.K2) | bfVar.N(k0Var) | bfVar.L(b8VarB) | bfVar.N(jVar4);
            Object objBV14 = bfVar.BV();
            Object obj39 = objBV14;
            if (zN9 || objBV14 == bsVar) {
                v5 v5Var = new v5(this.CG, b8VarB, this.K1, this.K2, (p58.f) null, (byte) 6);
                bfVar.CQ(v5Var);
                obj39 = v5Var;
            }
            h9.j.L(bfVar, k0Var, (p69.j) obj39);
            bfVar.B4();
        } else {
            bfVar.CD(758528206);
            bfVar.B4();
        }
        boolean zL9 = bfVar.L(dlVarF) | bfVar.L(cVar2);
        Object objBV15 = bfVar.BV();
        Object obj40 = objBV15;
        if (zL9 || objBV15 == bsVar) {
            e27.c cVar4 = new e27.c(dlVarF, cVar2, (byte) 10);
            bfVar.CQ(cVar4);
            obj40 = cVar4;
        }
        p69.b bVar9 = (p69.b) obj40;
        if (P(dqVar2)) {
            bfVar.CD(301590558);
            boolean zN10 = bfVar.N(k0Var) | bfVar.N(dlVarF) | bfVar.L(bVar9);
            Object objBV16 = bfVar.BV();
            Object obj41 = objBV16;
            if (zN10 || objBV16 == bsVar) {
                e19.bf bfVar2 = new e19.bf(k0Var, dlVarF, bVar9, (byte) 14);
                bfVar.CQ(bfVar2);
                obj41 = bfVar2;
            }
            h9.j.R((p69.b) obj41, bfVar);
            bfVar.B4();
        } else {
            bfVar.CD(760120366);
            bfVar.B4();
        }
        if (!((Boolean) dqVar.getValue()).booleanValue() || P(dqVar2)) {
            bfVar.CD(760186830);
        } else {
            bfVar.CD(301615642);
            g4.K(k0Var, bfVar, 8);
        }
        bfVar.B4();
        boolean zL10 = bfVar.L(k0Var) | bfVar.L(dlVarF);
        Object objBV17 = bfVar.BV();
        if (zL10) {
            h9.b3 b3VarC5 = h9.dl.C(new e27.c(dlVarF, k0Var, (byte) 12));
            bfVar.CQ(b3VarC5);
            obj4 = b3VarC5;
        } else {
            obj4 = objBV17;
            if (objBV17 == bsVar) {
                h9.b3 b3VarC6 = h9.dl.C(new e27.c(dlVarF, k0Var, (byte) 12));
                bfVar.CQ(b3VarC6);
                obj4 = b3VarC6;
            }
        }
        final h9.dq dqVar3 = (h9.dq) obj4;
        if (P(dqVar2) && k0Var.XP()) {
            bfVar.CD(760619063);
            boolean zN11 = bfVar.N(k0Var) | bfVar.N(dlVarF);
            Object objBV18 = bfVar.BV();
            Object obj42 = objBV18;
            if (zN11 || objBV18 == bsVar) {
                c72.c9 c9Var = new c72.c9((Object) k0Var, (Object) dlVarF, (p58.f) (false ? 1 : 0), (byte) 21);
                bfVar.CQ(c9Var);
                obj42 = c9Var;
            }
            h9.j.P(k0Var, dlVarF, (p69.j) obj42, bfVar);
            bfVar.B4();
        } else {
            bfVar.CD(760979438);
            bfVar.B4();
        }
        final o6.r rVar = (o6.r) bfVar.Q(m4.cm.N);
        final h9.c6 c6VarBS2 = h9.j.BS(k61.b9.B(bfVar), bfVar);
        final j77.f8 f8VarB1 = j77.f0.B1(this.CN.getSurface(), this.K3, bfVar, 0);
        final l7 l7Var = (l7) g17.b.C(l7.class, bfVar);
        final j73.bg bgVar = (j73.bg) g17.b.C(j73.bg.class, bfVar);
        g36.r rVar2 = (g36.r) g17.b.C(g36.r.class, bfVar);
        final k1.p pVar = (k1.p) bfVar.Q(m4.cm.J);
        Object objBV19 = bfVar.BV();
        Object obj43 = objBV19;
        if (objBV19 == bsVar) {
            h9.cj cjVarBH = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH);
            obj43 = cjVarBH;
        }
        final h9.c6 c6Var = (h9.c6) obj43;
        Object objBV20 = bfVar.BV();
        Object obj44 = objBV20;
        if (objBV20 == bsVar) {
            h9.cj cjVarBH2 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH2);
            obj44 = cjVarBH2;
        }
        final h9.c6 c6Var2 = (h9.c6) obj44;
        boolean zN12 = bfVar.N(k0Var);
        p69.b bVar10 = this.K4;
        boolean zL11 = zN12 | bfVar.L(bVar10);
        Object objBV21 = bfVar.BV();
        Object obj45 = objBV21;
        if (zL11 || objBV21 == bsVar) {
            db dbVar = new db(k0Var, c6Var, bVar10);
            bfVar.CQ(dbVar);
            obj45 = dbVar;
        }
        final e42.h hVarC6 = f81.b9.C6((p69.b) obj45, l7Var, bfVar, l7.H << 3);
        p69.b bVar11 = this.K5;
        final h9.c6 c6VarBS3 = h9.j.BS(bVar11, bfVar);
        Object objBV22 = bfVar.BV();
        Object obj46 = objBV22;
        if (objBV22 == bsVar) {
            h9.cj cjVarBH3 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH3);
            obj46 = cjVarBH3;
        }
        final h9.c6 c6Var3 = (h9.c6) obj46;
        Object objBV23 = bfVar.BV();
        Object obj47 = objBV23;
        if (objBV23 == bsVar) {
            h9.cj cjVarBH4 = h9.j.BH(null);
            bfVar.CQ(cjVarBH4);
            obj47 = cjVarBH4;
        }
        h9.c6 c6Var4 = (h9.c6) obj47;
        boolean zN13 = bfVar.N(k0Var);
        Object objBV24 = bfVar.BV();
        Object obj48 = objBV24;
        if (zN13 || objBV24 == bsVar) {
            b24 b24Var2 = new b24((Object) c6Var4, (Object) k0Var, fVar, (byte) 19);
            bfVar.CQ(b24Var2);
            obj48 = b24Var2;
        }
        h9.j.P(hVarC6, k0Var, (p69.j) obj48, bfVar);
        Object objBV25 = bfVar.BV();
        Object obj49 = objBV25;
        if (objBV25 == bsVar) {
            kp kpVar = new kp();
            bfVar.CQ(kpVar);
            obj49 = kpVar;
        }
        kp kpVar2 = (kp) obj49;
        Object objBV26 = bfVar.BV();
        Object obj50 = objBV26;
        if (objBV26 == bsVar) {
            h9.cj cjVarBH5 = h9.j.BH(null);
            bfVar.CQ(cjVarBH5);
            obj50 = cjVarBH5;
        }
        final h9.c6 c6Var5 = (h9.c6) obj50;
        final h9.c6 c6VarBS4 = h9.j.BS(k26.h.BJ(bfVar), bfVar);
        final j77.bl blVarB3 = j77.f0.B3(bfVar);
        j77.c0 c0VarSZ = k0Var.SZ();
        if ((c0VarSZ != null ? c0VarSZ.D : null) == j77.bc_.TALK_BAR) {
            z11 = dlVarF.PF() ? false : true;
        }
        Object objBV27 = bfVar.BV();
        Object obj51 = objBV27;
        if (objBV27 == bsVar) {
            h9.cj cjVarBH6 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH6);
            obj51 = cjVarBH6;
        }
        final h9.c6 c6Var6 = (h9.c6) obj51;
        Object objBV28 = bfVar.BV();
        Object obj52 = objBV28;
        if (objBV28 == bsVar) {
            h9.cj cjVarBH7 = h9.j.BH(Boolean.TRUE);
            bfVar.CQ(cjVarBH7);
            obj52 = cjVarBH7;
        }
        final h9.c6 c6Var7 = (h9.c6) obj52;
        Boolean boolValueOf = Boolean.valueOf(z11);
        boolean zN14 = bfVar.N(k0Var) | bfVar.M(z11);
        Object objBV29 = bfVar.BV();
        Object obj53 = objBV29;
        if (zN14 || objBV29 == bsVar) {
            d54.b66 b66Var = new d54.b66(z11, (Object) k0Var, c6Var6, (p58.f) null, (byte) 5);
            bfVar.CQ(b66Var);
            obj53 = b66Var;
        }
        h9.j.L(bfVar, boolValueOf, (p69.j) obj53);
        if ((bVar11 == null || !((Boolean) dVar.getValue()).booleanValue()) && k0Var.SZ() == null) {
            bfVar.CD(772813874);
            bfVar.B4();
            bmVar = null;
        } else {
            bfVar.CD(768842929);
            boolean zL12 = bfVar.L(k0Var) | bfVar.J(rVar.ordinal()) | bfVar.L(f8VarB1);
            Object objBV30 = bfVar.BV();
            if (zL12) {
                k0 k0Var2 = this.CG;
                j77.bm bmVarJ = J(bgVar, f8VarB1, k0Var2, c6Var4, hVarC6, this.CH, c6VarBS2, new i41.m(new zm(hVarC6, k0Var2, rVar2, this.CP, kpVar2, l7Var, bgVar, f8VarB1, c6VarBS4, (byte) 4), new d37.bn((Object) dlVarF, (Object) k0Var2, (Object) c6Var5, (byte) 25), (byte) 23), new d37.l0(hVarC6, blVarB3, rVar, k0Var2, pVar, l7Var, c6VarBS2, (byte) 7));
                bfVar.CQ(bmVarJ);
                obj29 = bmVarJ;
            } else {
                obj29 = objBV30;
                if (objBV30 == bsVar) {
                    k0 k0Var3 = this.CG;
                    j77.bm bmVarJ2 = J(bgVar, f8VarB1, k0Var3, c6Var4, hVarC6, this.CH, c6VarBS2, new i41.m(new zm(hVarC6, k0Var3, rVar2, this.CP, kpVar2, l7Var, bgVar, f8VarB1, c6VarBS4, (byte) 4), new d37.bn((Object) dlVarF, (Object) k0Var3, (Object) c6Var5, (byte) 25), (byte) 23), new d37.l0(hVarC6, blVarB3, rVar, k0Var3, pVar, l7Var, c6VarBS2, (byte) 7));
                    bfVar.CQ(bmVarJ2);
                    obj29 = bmVarJ2;
                }
            }
            bmVar = (j77.bm) obj29;
            bfVar.B4();
        }
        j77.bl blVar = blVarB3;
        if (bmVar == null) {
            blVar = null;
        }
        final byte b78 = 0;
        if (bmVar != null) {
            bfVar.CD(302034027);
            bfVar.B4();
            bfVar.CD(773173691);
            boolean zL13 = bfVar.L(k0Var) | bfVar.J(rVar.ordinal()) | bfVar.L(f8VarB1);
            Object objBV31 = bfVar.BV();
            if (zL13) {
                k0 k0Var4 = this.CG;
                j77.bm bmVarJ3 = J(bgVar, f8VarB1, k0Var4, c6Var4, hVarC6, this.CH, c6VarBS2, new i41.m(new d37.m(k0Var4, l7Var, bgVar, f8VarB1, c6VarBS4, (byte) 20), new d1(c6Var5, (byte) 1), (byte) 23), new p69.g() { // from class: e32.dl
                    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
                    @Override // p69.g
                    public final Object invoke(Object obj54) {
                        j77.c0 c0Var;
                        m1.bh bhVar;
                        byte b88 = b78;
                        j77.bl blVar2 = blVarB3;
                        k2.d dVar2 = (k2.d) obj54;
                        switch (b88) {
                            case 0:
                                j77.c0 c0VarB = blVar2.B(j77.bc_.FIELD, rVar, new dj(dVar2, (byte) 1));
                                if (c0VarB != null) {
                                    return new j77.b(c0VarB);
                                }
                                g59.b1 b1Var = g59.b1.B;
                                g59.b1.K(g59.z.CH, "A long press on the message field started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                return null;
                            default:
                                dj djVar = new dj(dVar2, (byte) 1);
                                m1.bh bhVar2 = blVar2.F;
                                if (bhVar2 == null) {
                                    c0Var = null;
                                } else {
                                    if (!bhVar2.H()) {
                                        bhVar2 = null;
                                    }
                                    if (bhVar2 == null || (bhVar = blVar2.D) == null) {
                                        c0Var = null;
                                    } else {
                                        if (!bhVar.H()) {
                                            bhVar = null;
                                        }
                                        if (bhVar != null) {
                                            k2.f fVarBV = m1.x.M(bhVar2).BV(bhVar2, true);
                                            c0Var = new j77.c0(k2.f.C(fVarBV, 0.0f, 0.0f, 0.0f, fVarBV.F - ((Number) blVar2.B.getValue()).intValue(), 7), ((k2.d) djVar.invoke(bhVar2)).B, rVar, new j77.bv(m1.x.M(bhVar).BV(bhVar, true)), j77.bc_.TALK_BAR);
                                        } else {
                                            c0Var = null;
                                        }
                                    }
                                }
                                if (c0Var != null) {
                                    return new j77.b(c0Var);
                                }
                                g59.b1 b1Var2 = g59.b1.B;
                                g59.b1.K(g59.z.CH, "A long press on the talk bar started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                return null;
                        }
                    }
                });
                bfVar.CQ(bmVarJ3);
                obj28 = bmVarJ3;
            } else {
                obj28 = objBV31;
                if (objBV31 == bsVar) {
                    k0 k0Var5 = this.CG;
                    j77.bm bmVarJ4 = J(bgVar, f8VarB1, k0Var5, c6Var4, hVarC6, this.CH, c6VarBS2, new i41.m(new d37.m(k0Var5, l7Var, bgVar, f8VarB1, c6VarBS4, (byte) 20), new d1(c6Var5, (byte) 1), (byte) 23), new p69.g() { // from class: e32.dl
                        /* JADX WARN: Code duplicated, block: B:17:0x0068  */
                        @Override // p69.g
                        public final Object invoke(Object obj54) {
                            j77.c0 c0Var;
                            m1.bh bhVar;
                            byte b88 = b78;
                            j77.bl blVar2 = blVarB3;
                            k2.d dVar2 = (k2.d) obj54;
                            switch (b88) {
                                case 0:
                                    j77.c0 c0VarB = blVar2.B(j77.bc_.FIELD, rVar, new dj(dVar2, (byte) 1));
                                    if (c0VarB != null) {
                                        return new j77.b(c0VarB);
                                    }
                                    g59.b1 b1Var = g59.b1.B;
                                    g59.b1.K(g59.z.CH, "A long press on the message field started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                    return null;
                                default:
                                    dj djVar = new dj(dVar2, (byte) 1);
                                    m1.bh bhVar2 = blVar2.F;
                                    if (bhVar2 == null) {
                                        c0Var = null;
                                    } else {
                                        if (!bhVar2.H()) {
                                            bhVar2 = null;
                                        }
                                        if (bhVar2 == null || (bhVar = blVar2.D) == null) {
                                            c0Var = null;
                                        } else {
                                            if (!bhVar.H()) {
                                                bhVar = null;
                                            }
                                            if (bhVar != null) {
                                                k2.f fVarBV = m1.x.M(bhVar2).BV(bhVar2, true);
                                                c0Var = new j77.c0(k2.f.C(fVarBV, 0.0f, 0.0f, 0.0f, fVarBV.F - ((Number) blVar2.B.getValue()).intValue(), 7), ((k2.d) djVar.invoke(bhVar2)).B, rVar, new j77.bv(m1.x.M(bhVar).BV(bhVar, true)), j77.bc_.TALK_BAR);
                                            } else {
                                                c0Var = null;
                                            }
                                        }
                                    }
                                    if (c0Var != null) {
                                        return new j77.b(c0Var);
                                    }
                                    g59.b1 b1Var2 = g59.b1.B;
                                    g59.b1.K(g59.z.CH, "A long press on the talk bar started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                    return null;
                            }
                        }
                    });
                    bfVar.CQ(bmVarJ4);
                    obj28 = bmVarJ4;
                }
            }
            bmVar2 = (j77.bm) obj28;
            bfVar.B4();
        } else {
            bfVar.CD(773121482);
            bfVar.B4();
            bfVar.CD(774090330);
            bfVar.B4();
            bmVar2 = null;
        }
        final byte b88 = 1;
        if (bmVar == null || !this.K6) {
            bfVar.CD(774998010);
            bfVar.B4();
            bmVar3 = null;
        } else {
            bfVar.CD(774469615);
            boolean zL14 = bfVar.L(k0Var) | bfVar.J(rVar.ordinal()) | bfVar.L(f8VarB1);
            Object objBV32 = bfVar.BV();
            if (zL14) {
                j77.bm bmVarK = K(bgVar, f8VarB1, this.CG, c6Var4, hVarC6, this.CH, c6VarBS2, new p69.g() { // from class: e32.dl
                    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
                    @Override // p69.g
                    public final Object invoke(Object obj54) {
                        j77.c0 c0Var;
                        m1.bh bhVar;
                        byte b810 = b88;
                        j77.bl blVar2 = blVarB3;
                        k2.d dVar2 = (k2.d) obj54;
                        switch (b810) {
                            case 0:
                                j77.c0 c0VarB = blVar2.B(j77.bc_.FIELD, rVar, new dj(dVar2, (byte) 1));
                                if (c0VarB != null) {
                                    return new j77.b(c0VarB);
                                }
                                g59.b1 b1Var = g59.b1.B;
                                g59.b1.K(g59.z.CH, "A long press on the message field started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                return null;
                            default:
                                dj djVar = new dj(dVar2, (byte) 1);
                                m1.bh bhVar2 = blVar2.F;
                                if (bhVar2 == null) {
                                    c0Var = null;
                                } else {
                                    if (!bhVar2.H()) {
                                        bhVar2 = null;
                                    }
                                    if (bhVar2 == null || (bhVar = blVar2.D) == null) {
                                        c0Var = null;
                                    } else {
                                        if (!bhVar.H()) {
                                            bhVar = null;
                                        }
                                        if (bhVar != null) {
                                            k2.f fVarBV = m1.x.M(bhVar2).BV(bhVar2, true);
                                            c0Var = new j77.c0(k2.f.C(fVarBV, 0.0f, 0.0f, 0.0f, fVarBV.F - ((Number) blVar2.B.getValue()).intValue(), 7), ((k2.d) djVar.invoke(bhVar2)).B, rVar, new j77.bv(m1.x.M(bhVar).BV(bhVar, true)), j77.bc_.TALK_BAR);
                                        } else {
                                            c0Var = null;
                                        }
                                    }
                                }
                                if (c0Var != null) {
                                    return new j77.b(c0Var);
                                }
                                g59.b1 b1Var2 = g59.b1.B;
                                g59.b1.K(g59.z.CH, "A long press on the talk bar started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                return null;
                        }
                    }
                });
                bfVar.CQ(bmVarK);
                obj27 = bmVarK;
            } else {
                obj27 = objBV32;
                if (objBV32 == bsVar) {
                    j77.bm bmVarK2 = K(bgVar, f8VarB1, this.CG, c6Var4, hVarC6, this.CH, c6VarBS2, new p69.g() { // from class: e32.dl
                        /* JADX WARN: Code duplicated, block: B:17:0x0068  */
                        @Override // p69.g
                        public final Object invoke(Object obj54) {
                            j77.c0 c0Var;
                            m1.bh bhVar;
                            byte b810 = b88;
                            j77.bl blVar2 = blVarB3;
                            k2.d dVar2 = (k2.d) obj54;
                            switch (b810) {
                                case 0:
                                    j77.c0 c0VarB = blVar2.B(j77.bc_.FIELD, rVar, new dj(dVar2, (byte) 1));
                                    if (c0VarB != null) {
                                        return new j77.b(c0VarB);
                                    }
                                    g59.b1 b1Var = g59.b1.B;
                                    g59.b1.K(g59.z.CH, "A long press on the message field started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                    return null;
                                default:
                                    dj djVar = new dj(dVar2, (byte) 1);
                                    m1.bh bhVar2 = blVar2.F;
                                    if (bhVar2 == null) {
                                        c0Var = null;
                                    } else {
                                        if (!bhVar2.H()) {
                                            bhVar2 = null;
                                        }
                                        if (bhVar2 == null || (bhVar = blVar2.D) == null) {
                                            c0Var = null;
                                        } else {
                                            if (!bhVar.H()) {
                                                bhVar = null;
                                            }
                                            if (bhVar != null) {
                                                k2.f fVarBV = m1.x.M(bhVar2).BV(bhVar2, true);
                                                c0Var = new j77.c0(k2.f.C(fVarBV, 0.0f, 0.0f, 0.0f, fVarBV.F - ((Number) blVar2.B.getValue()).intValue(), 7), ((k2.d) djVar.invoke(bhVar2)).B, rVar, new j77.bv(m1.x.M(bhVar).BV(bhVar, true)), j77.bc_.TALK_BAR);
                                            } else {
                                                c0Var = null;
                                            }
                                        }
                                    }
                                    if (c0Var != null) {
                                        return new j77.b(c0Var);
                                    }
                                    g59.b1 b1Var2 = g59.b1.B;
                                    g59.b1.K(g59.z.CH, "A long press on the talk bar started no hold: the composer card or toolbar was not laid out", new g59.b2[0], null, null, 56);
                                    return null;
                            }
                        }
                    });
                    bfVar.CQ(bmVarK2);
                    obj27 = bmVarK2;
                }
            }
            bmVar3 = (j77.bm) obj27;
            bfVar.B4();
        }
        j77.bf bfVarB2 = j77.f0.B2(bfVar);
        j6.s sVar2 = j6.s.CF;
        j6.w wVarQ = sVar2;
        if (bmVar != null) {
            wVarQ = j77.f0.Q(sVar2, bfVarB2, 6);
        }
        j6.w wVarQ2 = sVar2;
        if (bmVar != null) {
            float f = k47.b0.B;
            wVarQ2 = j77.f0.Q(sVar2, bfVarB2, 4);
        }
        j6.w wVarB2 = sVar2;
        if (bmVar != null) {
            float f22 = k47.b0.B;
            wVarB2 = j6.b.B(sVar2, new j77.bg(bfVarB2, false, new c26.b5((byte) 13), 1, 6.0f));
        }
        final h9.c6 c6VarBS5 = h9.j.BS(Boolean.valueOf(this.K7), bfVar);
        final h9.c6 c6VarBS6 = h9.j.BS(Boolean.valueOf(this.K8), bfVar);
        if (mgVar != null) {
            z12 = mgVar.F ? false : true;
        }
        final h9.c6 c6VarBS7 = h9.j.BS(Boolean.valueOf(z12), bfVar);
        boolean zN15 = bfVar.N(dlVarF) | bfVar.L(c6VarBS7) | bfVar.N(k0Var);
        Object objBV33 = bfVar.BV();
        Object obj54 = objBV33;
        if (zN15 || objBV33 == bsVar) {
            bn5 bn5Var = new bn5(k0Var, dlVarF, c6VarBS7, null, (byte) 6);
            bfVar.CQ(bn5Var);
            obj54 = bn5Var;
        }
        h9.j.P(k0Var, dlVarF, (p69.j) obj54, bfVar);
        boolean zL15 = bfVar.L(k0Var) | bfVar.L(ksVar);
        Object objBV34 = bfVar.BV();
        if (zL15) {
            g10.d dVarB = g10.b.B(new d37.m(this.CG, this.CH, c6VarBS6, c6VarB4, c6VarBS5, (byte) 21));
            bfVar.CQ(dVarB);
            obj5 = dVarB;
        } else {
            obj5 = objBV34;
            if (objBV34 == bsVar) {
                g10.d dVarB2 = g10.b.B(new d37.m(this.CG, this.CH, c6VarBS6, c6VarB4, c6VarBS5, (byte) 21));
                bfVar.CQ(dVarB2);
                obj5 = dVarB2;
            }
        }
        final h9.dq dqVar4 = (h9.dq) obj5;
        boolean zL16 = bfVar.L(k0Var);
        Object objBV35 = bfVar.BV();
        if (zL16) {
            g10.d dVarB3 = g10.b.B(new p69.b() { // from class: e32.dq
                /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                /* JADX WARN: Code duplicated, block: B:33:0x008b  */
                @Override // p69.b
                public final Object invoke() {
                    boolean z25;
                    boolean z26;
                    byte b100 = b78;
                    h9.dq dqVar5 = c6VarB4;
                    h9.c6 c6Var8 = c6VarBS6;
                    k0 k0Var6 = k0Var;
                    switch (b100) {
                        case 0:
                            boolean zBooleanValue2 = ((Boolean) c6Var8.getValue()).booleanValue();
                            boolean z27 = !((rr) dqVar5.getValue()).C;
                            if (k0Var6.TB() && k0Var6.B66(zBooleanValue2, z27)) {
                                z25 = true;
                            } else {
                                z25 = false;
                                if (!((Boolean) c6Var8.getValue()).booleanValue() && k0Var6.WL()) {
                                    z25 = true;
                                }
                            }
                            return Boolean.valueOf(z25);
                        default:
                            if (ft.V(k0Var6, c6Var8)) {
                                boolean z28 = ((rr) dqVar5.getValue()).C;
                                if (!k0Var6.S5().W() || !k0Var6.SP() || k0Var6.Z8() || k0Var6.VP() || k0Var6.S5().BS()) {
                                    z26 = false;
                                } else {
                                    z26 = true;
                                    if (z28 && !k0Var6.RN().B0() && !k0Var6.TC()) {
                                        z26 = false;
                                    }
                                }
                            } else {
                                z26 = false;
                            }
                            return Boolean.valueOf(z26);
                    }
                }
            });
            bfVar.CQ(dVarB3);
            obj6 = dVarB3;
        } else {
            obj6 = objBV35;
            if (objBV35 == bsVar) {
                g10.d dVarB4 = g10.b.B(new p69.b() { // from class: e32.dq
                    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z25;
                        boolean z26;
                        byte b100 = b78;
                        h9.dq dqVar5 = c6VarB4;
                        h9.c6 c6Var8 = c6VarBS6;
                        k0 k0Var6 = k0Var;
                        switch (b100) {
                            case 0:
                                boolean zBooleanValue2 = ((Boolean) c6Var8.getValue()).booleanValue();
                                boolean z27 = !((rr) dqVar5.getValue()).C;
                                if (k0Var6.TB() && k0Var6.B66(zBooleanValue2, z27)) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                    if (!((Boolean) c6Var8.getValue()).booleanValue() && k0Var6.WL()) {
                                        z25 = true;
                                    }
                                }
                                return Boolean.valueOf(z25);
                            default:
                                if (ft.V(k0Var6, c6Var8)) {
                                    boolean z28 = ((rr) dqVar5.getValue()).C;
                                    if (!k0Var6.S5().W() || !k0Var6.SP() || k0Var6.Z8() || k0Var6.VP() || k0Var6.S5().BS()) {
                                        z26 = false;
                                    } else {
                                        z26 = true;
                                        if (z28 && !k0Var6.RN().B0() && !k0Var6.TC()) {
                                            z26 = false;
                                        }
                                    }
                                } else {
                                    z26 = false;
                                }
                                return Boolean.valueOf(z26);
                        }
                    }
                });
                bfVar.CQ(dVarB4);
                obj6 = dVarB4;
            }
        }
        h9.dq dqVar5 = (h9.dq) obj6;
        boolean zL17 = bfVar.L(k0Var);
        Object objBV36 = bfVar.BV();
        Object obj55 = objBV36;
        if (zL17 || objBV36 == bsVar) {
            g10.d dVarB5 = g10.b.B(new p69.b() { // from class: e32.dq
                /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                /* JADX WARN: Code duplicated, block: B:33:0x008b  */
                @Override // p69.b
                public final Object invoke() {
                    boolean z25;
                    boolean z26;
                    byte b100 = b88;
                    h9.dq dqVar6 = c6VarB4;
                    h9.c6 c6Var8 = c6VarBS5;
                    k0 k0Var6 = k0Var;
                    switch (b100) {
                        case 0:
                            boolean zBooleanValue2 = ((Boolean) c6Var8.getValue()).booleanValue();
                            boolean z27 = !((rr) dqVar6.getValue()).C;
                            if (k0Var6.TB() && k0Var6.B66(zBooleanValue2, z27)) {
                                z25 = true;
                            } else {
                                z25 = false;
                                if (!((Boolean) c6Var8.getValue()).booleanValue() && k0Var6.WL()) {
                                    z25 = true;
                                }
                            }
                            return Boolean.valueOf(z25);
                        default:
                            if (ft.V(k0Var6, c6Var8)) {
                                boolean z28 = ((rr) dqVar6.getValue()).C;
                                if (!k0Var6.S5().W() || !k0Var6.SP() || k0Var6.Z8() || k0Var6.VP() || k0Var6.S5().BS()) {
                                    z26 = false;
                                } else {
                                    z26 = true;
                                    if (z28 && !k0Var6.RN().B0() && !k0Var6.TC()) {
                                        z26 = false;
                                    }
                                }
                            } else {
                                z26 = false;
                            }
                            return Boolean.valueOf(z26);
                    }
                }
            });
            bfVar.CQ(dVarB5);
            obj55 = dVarB5;
        }
        final h9.dq dqVar6 = (h9.dq) obj55;
        boolean zL18 = bfVar.L(k0Var);
        Object objBV37 = bfVar.BV();
        Object obj56 = objBV37;
        if (zL18 || objBV37 == bsVar) {
            final byte b100 = 0;
            h9.b3 b3VarC7 = h9.dl.C(new p69.b() { // from class: e32.dr
                @Override // p69.b
                public final Object invoke() {
                    boolean zB5;
                    byte b101 = b100;
                    h9.c6 c6Var8 = c6VarBS6;
                    h9.c6 c6Var9 = c6VarBS5;
                    h9.c6 c6Var10 = c6VarBS7;
                    k0 k0Var6 = k0Var;
                    switch (b101) {
                        case 0:
                            zB5 = k0Var6.P0.B5(ft.F(k0Var6, c6Var10, c6Var9, c6Var8), ((Boolean) c6Var8.getValue()).booleanValue());
                            break;
                        case 1:
                            zB5 = ft.F(k0Var6, c6Var10, c6Var9, c6Var8);
                            break;
                        default:
                            c63.d dVar2 = k0Var6.P0;
                            boolean z25 = false;
                            if (dVar2.B5(ft.F(k0Var6, c6Var10, c6Var9, c6Var8), ((Boolean) c6Var8.getValue()).booleanValue())) {
                                g21.k kVar3 = ((k3) dVar2.CG).B;
                                k2.C.getClass();
                                if (g21.p.N(kVar3, k2.M())) {
                                    z25 = true;
                                }
                            }
                            return Boolean.valueOf(z25);
                    }
                    return Boolean.valueOf(zB5);
                }
            });
            bfVar.CQ(b3VarC7);
            obj56 = b3VarC7;
        }
        h9.dq dqVar7 = (h9.dq) obj56;
        if (k0Var.SZ() != null) {
            z13 = Q(dqVar7);
        }
        Boolean boolValueOf2 = Boolean.valueOf(z13);
        j77.c0 c0VarSZ2 = k0Var.SZ();
        boolean zL19 = bfVar.L(c6VarBS6) | bfVar.M(z13) | bfVar.N(k0Var) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS5);
        Object objBV38 = bfVar.BV();
        Object obj57 = objBV38;
        if (zL19 || objBV38 == bsVar) {
            d37.cc ccVar = new d37.cc(z13, this.CG, c6VarBS7, c6VarBS5, c6VarBS6, (p58.f) null);
            bfVar.CQ(ccVar);
            obj57 = ccVar;
        }
        h9.j.P(boolValueOf2, c0VarSZ2, (p69.j) obj57, bfVar);
        boolean z25 = k0Var.VD() != null;
        e33.b bVar12 = this.K9;
        e33.bj bjVar = null;
        if (bVar12 != null && (jVar2 = bVar12.B) != null) {
            bjVar = jVar2.B;
        }
        final p69.b bVarH = e33.bg.H(bjVar, (k61.cc) c6VarBS4.getValue(), bfVar);
        Object objBV39 = bfVar.BV();
        Object obj58 = objBV39;
        if (objBV39 == bsVar) {
            p90.b8 b8VarB0 = h9.j.B0(bfVar);
            bfVar.CQ(b8VarB0);
            obj58 = b8VarB0;
        }
        final p90.b8 b8Var = (p90.b8) obj58;
        final k0 k0Var6 = this.CG;
        final ks ksVar2 = this.CH;
        final p69.b bVar13 = this.KD;
        final k47.br brVar = this.LH;
        final p69.j jVar5 = this.LJ;
        final boolean z26 = z25;
        final e33.bj bjVar2 = bjVar;
        final i9.d dVarG2 = i9.k.G(792141736, new p69.j() { // from class: e32.ds
            /* JADX WARN: Code duplicated, block: B:26:0x0073  */
            /* JADX WARN: Code duplicated, block: B:36:0x009d  */
            /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
            @Override // p69.j
            public final Object invoke(Object obj59, Object obj60) {
                boolean z27;
                boolean z28;
                boolean z29;
                e33.bh bhVarK;
                h9.m mVar2 = (h9.m) obj59;
                int iIntValue = ((Integer) obj60).intValue();
                h9.bf bfVar3 = (h9.bf) mVar2;
                if (bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    k0 k0Var7 = k0Var6;
                    h9.cj cjVar = k0Var7.LR;
                    g10.d dVar2 = k0Var7.QX;
                    boolean z30 = false;
                    if (((Boolean) cjVar.getValue()).booleanValue() && !k0Var7.VQ()) {
                        z30 = true;
                    }
                    boolean zBooleanValue2 = ((Boolean) dqVar4.getValue()).booleanValue();
                    e33.bj bjVar3 = bjVar2;
                    h9.c6 c6Var8 = c6VarBS5;
                    if (zBooleanValue2 || ((Boolean) dVar2.getValue()).booleanValue()) {
                        z27 = true;
                    } else {
                        z27 = false;
                        if (bjVar3 != null) {
                            int iG = 0;
                            if (bjVar3.M() && (bhVarK = bjVar3.K()) != null) {
                                iG = ((e39.p) bhVarK.B).G();
                            }
                            if (iG > 0 && ft.V(k0Var7, c6Var8)) {
                                z27 = true;
                            }
                        }
                    }
                    if (z30 || ((Boolean) dqVar6.getValue()).booleanValue() || ((Boolean) dVar2.getValue()).booleanValue()) {
                        z28 = true;
                    } else {
                        z28 = false;
                        if (k0Var7.Z9() && k0Var7.Z8()) {
                            z28 = true;
                        }
                    }
                    boolean z31 = false;
                    if (z26 && !k0Var7.Z8()) {
                        z31 = true;
                    }
                    boolean z32 = false;
                    if (k0Var7.Z9() && !k0Var7.Z8()) {
                        z32 = true;
                    }
                    h9.c6 c6Var9 = c6VarBS6;
                    if (z30) {
                        z29 = true;
                    } else {
                        z29 = false;
                        if (!((Boolean) c6Var9.getValue()).booleanValue() && k0Var7.WL()) {
                            z29 = true;
                        }
                    }
                    boolean zCV = k0Var7.S5().CV();
                    boolean zL20 = bfVar3.L(bjVar3) | bfVar3.L(c6Var8) | bfVar3.N(k0Var7);
                    p90.b8 b8Var2 = b8Var;
                    boolean zN16 = zL20 | bfVar3.N(b8Var2);
                    p69.b bVar14 = bVarH;
                    boolean zL21 = zN16 | bfVar3.L(bVar14);
                    ks ksVar3 = ksVar2;
                    boolean zL22 = zL21 | bfVar3.L(ksVar3) | bfVar3.L(c6Var9);
                    p69.b bVar15 = bVar13;
                    boolean zL23 = bfVar3.L(bVar15) | zL22;
                    Object objBV40 = bfVar3.BV();
                    if (zL23 || objBV40 == h9.l.B) {
                        objBV40 = new d44.cz(bVar15, bjVar3, k0Var7, c6Var8, b8Var2, bVar14, ksVar3, c6Var9);
                        bfVar3.CQ(objBV40);
                    }
                    g4.Q(z27, z28, z31, (p69.b) objBV40, brVar, z29, zCV, z32, bfVar3, 0);
                    p69.j jVar6 = jVar5;
                    if (jVar6 != null) {
                        d2.fn.R(bfVar3, 1039037915, 0, jVar6, bfVar3);
                    } else {
                        bfVar3.CD(2145422554);
                    }
                    bfVar3.Z(false);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            }
        }, bfVar);
        final i9.d dVarG3 = i9.k.G(1954931951, new d98.q8((Object) this.LK, (Object) k0Var, (byte) 14), bfVar);
        final g29.n nVar = (g29.n) g17.b.C(g29.n.class, bfVar);
        p69.k kVar3 = this.KB;
        if (kVar3 == null) {
            bfVar.CD(782684273);
        } else {
            bfVar.CD(302342544);
            boolean zN16 = bfVar.N(kpVar2);
            Object objBV40 = bfVar.BV();
            Object obj59 = objBV40;
            if (zN16 || objBV40 == bsVar) {
                dt dtVar = new dt(kpVar2, (byte) 0);
                bfVar.CQ(dtVar);
                obj59 = dtVar;
            }
            kVar3.invoke((p69.b) obj59, bfVar, 0);
        }
        bfVar.B4();
        Object objBV41 = bfVar.BV();
        Object obj60 = objBV41;
        if (objBV41 == bsVar) {
            kp kpVar3 = new kp();
            bfVar.CQ(kpVar3);
            obj60 = kpVar3;
        }
        final kp kpVar4 = (kp) obj60;
        if (kVar3 != null) {
            bfVar.CD(302346188);
            k56.r rVar3 = k56.r.Dictation;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b9a, bfVar);
            p69.b bVar14 = this.KC;
            boolean zN17 = bfVar.N(k0Var) | bfVar.L(bVar14) | bfVar.N(kpVar4);
            Object objBV42 = bfVar.BV();
            Object obj61 = objBV42;
            if (zN17 || objBV42 == bsVar) {
                e19.bf bfVar3 = new e19.bf(bVar14, kpVar4, k0Var, (byte) 12);
                bfVar.CQ(bfVar3);
                obj61 = bfVar3;
            }
            p69.b bVar15 = (p69.b) obj61;
            boolean z27 = !k0Var.XJ();
            boolean zL20 = bfVar.L(bVar11) | bfVar.N(k0Var);
            Object objBV43 = bfVar.BV();
            Object obj62 = objBV43;
            if (zL20 || objBV43 == bsVar) {
                e19.s sVar3 = new e19.s(k0Var, bVar11, (byte) 1);
                bfVar.CQ(sVar3);
                obj62 = sVar3;
            }
            k56.w.B(rVar3, strS, bVar15, z27, (p69.b) obj62, bfVar, 6, 0);
            bfVar.B4();
        } else {
            bfVar.CD(783097070);
            bfVar.B4();
        }
        final h9.c6 c6VarBS8 = h9.j.BS(Boolean.valueOf(kVar != null), bfVar);
        p69.b bVar16 = this.KD;
        h9.c6 c6VarBS9 = h9.j.BS(bVar16, bfVar);
        boolean zN18 = bfVar.N(k0Var) | bfVar.L(c6VarBS6) | bfVar.L(ksVar) | bfVar.L(c6VarBS5) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS8) | bfVar.L(c6VarBS9);
        Object objBV44 = bfVar.BV();
        Object obj63 = objBV44;
        if (zN18 || objBV44 == bsVar) {
            d37.l0 l0Var = new d37.l0(this.CG, c6VarBS6, this.CH, c6VarBS5, c6VarBS7, c6VarBS8, c6VarBS9, (byte) 6);
            bfVar.CQ(l0Var);
            obj63 = l0Var;
        }
        h9.j.J(k0Var, (p69.g) obj63, bfVar);
        boolean zL21 = bfVar.L(k0Var);
        Object objBV45 = bfVar.BV();
        if (zL21) {
            rd rdVar = new rd();
            bfVar.CQ(rdVar);
            obj7 = rdVar;
        } else {
            obj7 = objBV45;
            if (objBV45 == bsVar) {
                rd rdVar2 = new rd();
                bfVar.CQ(rdVar2);
                obj7 = rdVar2;
            }
        }
        final rd rdVar3 = (rd) obj7;
        final p69.b bVarB0 = k7.B0(this.CG, rdVar3, (k61.cc) c6VarBS4.getValue(), null, bfVar, 8);
        k61.cc ccVar2 = (k61.cc) c6VarBS4.getValue();
        boolean zL22 = bfVar.L(c6VarBS4);
        Object objBV46 = bfVar.BV();
        Object obj64 = objBV46;
        if (zL22 || objBV46 == bsVar) {
            dn dnVar = new dn(c6VarBS4, (byte) 2);
            bfVar.CQ(dnVar);
            obj64 = dnVar;
        }
        p69.b bVarB1 = k7.B0(this.CG, rdVar3, ccVar2, (p69.b) obj64, bfVar, 0);
        l4.c cVar5 = (l4.c) bfVar.Q(m4.cm.M);
        boolean zN19 = bfVar.N(k0Var) | bfVar.L(ksVar) | bfVar.L(c6VarBS6) | bfVar.L(c6VarBS5) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS8) | bfVar.L(this.KF) | bfVar.L(bVar16) | bfVar.N(cVar5) | bfVar.L(bVarB1);
        x xVar = this.KG;
        boolean zN20 = zN19 | bfVar.N(xVar);
        Object objBV47 = bfVar.BV();
        if (zN20) {
            d48.c0 c0Var = new d48.c0(this.CG, this.KD, cVar5, bVarB1, this.KG, this.CH, c6VarBS6, c6VarBS5, c6VarBS7, c6VarBS8, this.KF);
            bfVar.CQ(c0Var);
            obj8 = c0Var;
        } else {
            obj8 = objBV47;
            if (objBV47 == bsVar) {
                d48.c0 c0Var2 = new d48.c0(this.CG, this.KD, cVar5, bVarB1, this.KG, this.CH, c6VarBS6, c6VarBS5, c6VarBS7, c6VarBS8, this.KF);
                bfVar.CQ(c0Var2);
                obj8 = c0Var2;
            }
        }
        p69.j jVar6 = (p69.j) obj8;
        boolean zL23 = bfVar.L(k0Var);
        Object objBV48 = bfVar.BV();
        if (zL23) {
            h9.cj cjVarBH8 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH8);
            obj9 = cjVarBH8;
        } else {
            obj9 = objBV48;
            if (objBV48 == bsVar) {
                h9.cj cjVarBH9 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH9);
                obj9 = cjVarBH9;
            }
        }
        final h9.c6 c6Var8 = (h9.c6) obj9;
        boolean zL24 = bfVar.L(k0Var);
        Object objBV49 = bfVar.BV();
        Object obj65 = objBV49;
        if (zL24 || objBV49 == bsVar) {
            h9.cj cjVarBH10 = h9.j.BH(Boolean.TRUE);
            bfVar.CQ(cjVarBH10);
            obj65 = cjVarBH10;
        }
        final h9.c6 c6Var9 = (h9.c6) obj65;
        boolean zL25 = bfVar.L(k0Var);
        Object objBV50 = bfVar.BV();
        Object obj66 = objBV50;
        if (zL25 || objBV50 == bsVar) {
            gz[] gzVarArr = new gz[1];
            bfVar.CQ(gzVarArr);
            obj66 = gzVarArr;
        }
        final gz[] gzVarArr2 = (gz[]) obj66;
        boolean zN21 = bfVar.N(k0Var) | bfVar.L(c6Var9) | bfVar.N(gzVarArr2);
        Object objBV51 = bfVar.BV();
        Object obj67 = objBV51;
        if (zN21 || objBV51 == bsVar) {
            tt ttVar = new tt(gzVarArr2, k0Var, c6Var9, false, (byte) 15);
            bfVar.CQ(ttVar);
            obj67 = ttVar;
        }
        h9.j.J(k0Var, (p69.g) obj67, bfVar);
        h9.b0 b0Var = m4.cm.X;
        final m4.dt dtVar2 = (m4.dt) bfVar.Q(b0Var);
        final String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b76, bfVar);
        if (P(dqVar2)) {
            bfVar.CD(302443606);
            boolean zN22 = bfVar.N(gzVarArr2) | bfVar.N(k0Var) | bfVar.N(xVar) | bfVar.L(c6Var9) | bfVar.L(c6Var8) | bfVar.L(c6VarBS8) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS6) | bfVar.L(c6VarBS5) | bfVar.L(dtVar2) | bfVar.L(ksVar) | bfVar.L(bVar16) | bfVar.L(c6VarBS4) | bfVar.L(strS2) | bfVar.L(bVarB0);
            Object objBV52 = bfVar.BV();
            Object obj68 = objBV52;
            if (zN22 || objBV52 == bsVar) {
                final k0 k0Var7 = this.CG;
                final x xVar2 = this.KG;
                final p69.b bVar17 = this.KD;
                final ks ksVar3 = this.CH;
                p69.b bVar18 = new p69.b() { // from class: e32.dv
                    @Override // p69.b
                    public final Object invoke() {
                        x xVar3 = xVar2;
                        k0 k0Var8 = k0Var7;
                        h9.c6 c6Var10 = c6Var9;
                        h9.c6 c6Var11 = c6Var8;
                        h9.c6 c6Var12 = c6VarBS8;
                        h9.c6 c6Var13 = c6VarBS7;
                        h9.c6 c6Var14 = c6VarBS6;
                        h9.c6 c6Var15 = c6VarBS5;
                        b64 b64Var = new b64(xVar3, k0Var8, c6Var10, c6Var11, c6Var12, c6Var13, c6Var14, c6Var15);
                        m4.dt dtVar3 = dtVar2;
                        gz gzVar = new gz(b64Var, new zm(dtVar3, bVar17, k0Var8, xVar3, ksVar3, c6Var14, c6Var15, strS2, c6VarBS4, (byte) 2), new e19.bf(xVar3, dtVar3, c6Var10, (byte) 10), xVar3 != null ? xVar3.G : new e22.c((byte) 26), bVarB0);
                        gzVarArr2[0] = gzVar;
                        k0Var8.P8 = gzVar;
                        return p51.b2.B;
                    }
                };
                bfVar.CQ(bVar18);
                obj68 = bVar18;
            }
            h9.j.R((p69.b) obj68, bfVar);
            bfVar.B4();
        } else {
            bfVar.CD(786956942);
            bfVar.B4();
        }
        Object objBV53 = bfVar.BV();
        h9.bs bsVar2 = bsVar;
        Object obj69 = objBV53;
        if (objBV53 == bsVar2) {
            h9.cj cjVarBH11 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(cjVarBH11);
            obj69 = cjVarBH11;
        }
        final h9.c6 c6Var10 = (h9.c6) obj69;
        p69.j jVar7 = this.KJ;
        j6.w wVar2 = this.L9;
        k51.bz bzVar = this.KH;
        p58.f fVar2 = null;
        if (kVar != null) {
            bfVar.CD(787139346);
            if (P(dqVar2) && k0Var.W0() && k0Var.RG()) {
                bfVar.CD(787417509);
                boolean zL26 = bfVar.L(jVar6);
                Object objBV54 = bfVar.BV();
                Object obj70 = objBV54;
                if (zL26 || objBV54 == bsVar2) {
                    dw dwVar = new dw(jVar6, (byte) 0);
                    bfVar.CQ(dwVar);
                    obj70 = dwVar;
                }
                j77.d4.C(dlVarF, (p69.g) obj70, bfVar, 8);
                bfVar.B4();
            } else {
                bfVar.CD(787549166);
                bfVar.B4();
            }
            h9.j.C(pg.B().B(bzVar), i9.k.G(1346333229, new d37.bn((Object) kVar, wVar2, (Object) bzVar, (byte) 22), bfVar), bfVar, 56);
            g4.P(true, true, jVar7, bfVar, 54);
            bfVar.B4();
        } else {
            bfVar.CD(790198581);
            final e36.x xVar3 = (e36.x) this.KK.invoke(bfVar, 0);
            if (xVar3.B == null && !xVar3.C) {
                z14 = k0Var.VD() != null;
            }
            g4.P(z14, xVar3.F, jVar7, bfVar, 0);
            if (k0Var.XN()) {
                z15 = xVar3.G ? false : true;
            }
            boolean zL27 = bfVar.L(c6Var8) | bfVar.M(z15);
            Object objBV55 = bfVar.BV();
            Object obj71 = objBV55;
            if (zL27 || objBV55 == bsVar2) {
                d47.df dfVar = new d47.df(z15, c6Var8, (byte) 5);
                bfVar.CQ(dfVar);
                obj71 = dfVar;
            }
            h9.j.R((p69.b) obj71, bfVar);
            boolean zL28 = bfVar.L(k0Var) | bfVar.L(bjVar);
            Object objBV56 = bfVar.BV();
            if (zL28) {
                g10.d dVarB6 = g10.b.B(new d37.cw(this.CG, bjVar, c6VarB4, dqVar4, c6VarBS5, dqVar5, c6VarBS6, (byte) 4));
                bfVar.CQ(dVarB6);
                obj10 = dVarB6;
            } else {
                obj10 = objBV56;
                if (objBV56 == bsVar2) {
                    g10.d dVarB7 = g10.b.B(new d37.cw(this.CG, bjVar, c6VarB4, dqVar4, c6VarBS5, dqVar5, c6VarBS6, (byte) 4));
                    bfVar.CQ(dVarB7);
                    obj10 = dVarB7;
                }
            }
            final h9.dq dqVar8 = (h9.dq) obj10;
            boolean zL29 = bfVar.L(k0Var);
            Object objBV57 = bfVar.BV();
            if (zL29 || objBV57 == bsVar2) {
                boolean[] zArr = {false};
                objBV57 = zArr;
                bfVar.CQ(zArr);
            }
            final boolean[] zArr2 = (boolean[]) objBV57;
            Object objBV58 = bfVar.BV();
            Object obj72 = objBV58;
            if (objBV58 == bsVar2) {
                p90.b8 b8VarB1 = h9.j.B0(bfVar);
                bfVar.CQ(b8VarB1);
                obj72 = b8VarB1;
            }
            final p90.b8 b8Var2 = (p90.b8) obj72;
            k67.g0.B(null, null, i9.k.G(1645572618, new d45.cp(this.CG, dqVar8, dqVar4, c6VarBS5, dqVar5, c6VarB4, (byte) 17), bfVar), bfVar, 384, 3);
            if (bVar11 != null) {
                z16 = ((Boolean) dVar.getValue()).booleanValue();
            }
            h9.c6 c6VarBS10 = h9.j.BS(Boolean.valueOf(z16), bfVar);
            boolean zL30 = bfVar.L(k0Var) | bfVar.L(ksVar);
            Object objBV59 = bfVar.BV();
            if (zL30) {
                h9.b3 b3VarC8 = h9.dl.C(new dx(this.CG, this.CH, c6VarBS10, c6VarBS5, c6VarBS, c6VarBS7));
                bfVar.CQ(b3VarC8);
                obj11 = b3VarC8;
            } else {
                obj11 = objBV59;
                if (objBV59 == bsVar2) {
                    h9.b3 b3VarC9 = h9.dl.C(new dx(this.CG, this.CH, c6VarBS10, c6VarBS5, c6VarBS, c6VarBS7));
                    bfVar.CQ(b3VarC9);
                    obj11 = b3VarC9;
                }
            }
            final h9.dq dqVar9 = (h9.dq) obj11;
            k7.N(k0Var, rdVar3, bfVar, 72);
            boolean zL31 = bfVar.L(k0Var);
            Object objBV60 = bfVar.BV();
            if (zL31) {
                h9.b3 b3VarC10 = h9.dl.C(new dm(k0Var, dqVar9, c6VarBS4, c6VarB4, (byte) 1));
                bfVar.CQ(b3VarC10);
                obj12 = b3VarC10;
            } else {
                obj12 = objBV60;
                if (objBV60 == bsVar2) {
                    h9.b3 b3VarC11 = h9.dl.C(new dm(k0Var, dqVar9, c6VarBS4, c6VarB4, (byte) 1));
                    bfVar.CQ(b3VarC11);
                    obj12 = b3VarC11;
                }
            }
            h9.dq dqVar10 = (h9.dq) obj12;
            Object objBV61 = bfVar.BV();
            Object obj73 = objBV61;
            if (objBV61 == bsVar2) {
                h9.cj cjVarBH12 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH12);
                obj73 = cjVarBH12;
            }
            final h9.c6 c6Var11 = (h9.c6) obj73;
            Object objBV62 = bfVar.BV();
            Object obj74 = objBV62;
            if (objBV62 == bsVar2) {
                h9.cj cjVarBH13 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH13);
                obj74 = cjVarBH13;
            }
            final h9.c6 c6Var12 = (h9.c6) obj74;
            Object objBV63 = bfVar.BV();
            Object obj75 = objBV63;
            if (objBV63 == bsVar2) {
                h9.cj cjVarBH14 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH14);
                obj75 = cjVarBH14;
            }
            h9.c6 c6Var13 = (h9.c6) obj75;
            Object objBV64 = bfVar.BV();
            Object objR = objBV64;
            if (objBV64 == bsVar2) {
                objR = ss.R(bfVar);
            }
            final k61.cp cpVar = (k61.cp) objR;
            Object objBV65 = bfVar.BV();
            Object objB0 = objBV65;
            if (objBV65 == bsVar2) {
                objB0 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objB0;
            p69.b bVar19 = (p69.b) bfVar.Q(k51.ft.B);
            p69.k kVar4 = this.KL;
            boolean zL32 = bfVar.L(kVar4);
            Object objBV66 = bfVar.BV();
            Object obj76 = objBV66;
            if (zL32 || objBV66 == bsVar2) {
                dt dtVar3 = new dt(kVar4, (byte) 1);
                bfVar.CQ(dtVar3);
                obj76 = dtVar3;
            }
            boolean zN23 = k67.bc_.N(p51.b2.B, (p69.b) obj76, bfVar);
            p69.b bVar20 = this.KN;
            k1.b2 b2Var2 = this.KM;
            if (zN23) {
                bfVar.CD(793883272);
                boolean zL33 = bfVar.L(kVar4) | bfVar.N(k0Var) | bfVar.L(bVar20) | bfVar.L(b2Var2);
                Object objBV67 = bfVar.BV();
                Object obj77 = objBV67;
                if (zL33 || objBV67 == bsVar2) {
                    d37.m mVar2 = new d37.m(this.KL, this.CG, this.KN, b2Var, this.KM, (byte) 22);
                    bfVar.CQ(mVar2);
                    obj77 = mVar2;
                }
                p69.b bVar21 = (p69.b) obj77;
                boolean zM2 = k67.bc_.M(bfVar);
                boolean zM3 = bfVar.M(kVar4 == null);
                Object objBV68 = bfVar.BV();
                Object obj78 = objBV68;
                if (zM3 || objBV68 == bsVar2) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    try {
                        Boolean bool = (Boolean) c6Var13.getValue();
                        bool.getClass();
                        j4.k.F(lVarB, lVarC, gVarG);
                        bfVar.CQ(bool);
                        obj78 = bool;
                    } catch (Throwable th) {
                        j4.k.F(lVarB, lVarC, gVarG);
                        throw th;
                    }
                }
                boolean zBooleanValue2 = ((Boolean) obj78).booleanValue();
                Boolean boolValueOf3 = Boolean.valueOf(kVar4 == null);
                boolean zM4 = bfVar.M(zBooleanValue2) | bfVar.L(bVar21);
                Object objBV69 = bfVar.BV();
                bsVar2 = bsVar;
                Object obj79 = objBV69;
                if (zM4 || objBV69 == bsVar2) {
                    c73.k kVar5 = new c73.k(zBooleanValue2, bVar21, fVar2, (byte) 14);
                    bfVar.CQ(kVar5);
                    obj79 = kVar5;
                }
                h9.j.L(bfVar, boolValueOf3, (p69.j) obj79);
                boolean zL34 = bfVar.L(dtVar2) | bfVar.L(bVar19);
                Object objBV70 = bfVar.BV();
                Object obj80 = objBV70;
                if (zL34 || objBV70 == bsVar2) {
                    b27 b27Var = new b27(bVar19, dtVar2);
                    bfVar.CQ(b27Var);
                    obj80 = b27Var;
                }
                p69.b bVar22 = (p69.b) obj80;
                boolean zL35 = bfVar.L(kVar4);
                Object objBV71 = bfVar.BV();
                Object obj81 = objBV71;
                if (zL35 || objBV71 == bsVar2) {
                    e27.c cVar6 = new e27.c(kVar4, c6Var13, (byte) 11);
                    bfVar.CQ(cVar6);
                    obj81 = cVar6;
                }
                p69.b bVar23 = (p69.b) obj81;
                boolean zM5 = bfVar.M(zM2);
                Object objBV72 = bfVar.BV();
                Object obj82 = objBV72;
                if (zM5 || objBV72 == bsVar2) {
                    d47.dh dhVar = new d47.dh((byte) 0, zM2);
                    bfVar.CQ(dhVar);
                    obj82 = dhVar;
                }
                k51.l.J(bVar22, bVar23, bVar21, (p69.b) obj82, null, false, null, bfVar, 0, 112);
                bfVar.B4();
            } else {
                bfVar.CD(794627086);
                bfVar.B4();
            }
            boolean zL36 = bfVar.L(k0Var);
            Object objBV73 = bfVar.BV();
            Object obj83 = objBV73;
            if (zL36 || objBV73 == bsVar2) {
                h9.cj cjVarBH15 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH15);
                obj83 = cjVarBH15;
            }
            final h9.c6 c6Var14 = (h9.c6) obj83;
            h9.b7 b7Var4 = h0.kt.B;
            float fBD = k26.h.BD((n4.bs) bfVar.Q(b7Var4), bfVar);
            final float f59 = ((o6.h) p76.v.D(o6.h.B(fBD), o6.h.B(g4.B))).CF;
            Object objBV74 = bfVar.BV();
            Object obj84 = objBV74;
            if (objBV74 == bsVar2) {
                h9.cj cjVarBH16 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH16);
                obj84 = cjVarBH16;
            }
            final h9.c6 c6Var15 = (h9.c6) obj84;
            final m4.dh dhVar2 = (m4.dh) bfVar.Q(m4.cm.S);
            Object value = c6Var3.getValue();
            boolean zL37 = bfVar.L(dhVar2) | bfVar.L(b2Var2);
            Object objBV75 = bfVar.BV();
            Object obj85 = objBV75;
            if (zL37 || objBV75 == bsVar2) {
                bn5 bn5Var2 = new bn5(c6Var3, b2Var2, dhVar2, null, (byte) 7);
                bfVar.CQ(bn5Var2);
                obj85 = bn5Var2;
            }
            h9.j.L(bfVar, value, (p69.j) obj85);
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.f fVar3 = e4.cx.F(bfVar).D;
            o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            boolean zL38 = bfVar.L(fVar3) | bfVar.L(dVar2);
            Object objBV76 = bfVar.BV();
            if (zL38) {
                h9.b3 b3VarC12 = h9.dl.C(new vn(fVar3, dVar2, (byte) 2));
                bfVar.CQ(b3VarC12);
                obj13 = b3VarC12;
            } else {
                obj13 = objBV76;
                if (objBV76 == bsVar2) {
                    h9.b3 b3VarC13 = h9.dl.C(new vn(fVar3, dVar2, (byte) 2));
                    bfVar.CQ(b3VarC13);
                    obj13 = b3VarC13;
                }
            }
            final h9.dq dqVar11 = (h9.dq) obj13;
            int iB = (int) (((m4.dt) bfVar.Q(b0Var)).B() & 4294967295L);
            e4.f2 f2VarB = k67.cj.B(null, bfVar, 0, 1);
            boolean zL39 = bfVar.L(f2VarB) | bfVar.L(dVar2) | bfVar.J(iB);
            Object objBV77 = bfVar.BV();
            if (zL39) {
                h9.b3 b3VarC14 = h9.dl.C(new d54.gf(dVar2, iB, f2VarB, (byte) 2));
                bfVar.CQ(b3VarC14);
                obj14 = b3VarC14;
            } else {
                obj14 = objBV77;
                if (objBV77 == bsVar2) {
                    h9.b3 b3VarC15 = h9.dl.C(new d54.gf(dVar2, iB, f2VarB, (byte) 2));
                    bfVar.CQ(b3VarC15);
                    obj14 = b3VarC15;
                }
            }
            h9.dq dqVar12 = (h9.dq) obj14;
            c cVar7 = this.KR;
            p69.m mVar3 = this.KP;
            p69.m mVar4 = mVar3;
            if (mVar3 == null || !((Boolean) dqVar12.getValue()).booleanValue() || cVar7 != null) {
                mVar4 = null;
            }
            p69.j jVar8 = this.KQ;
            p69.j jVar9 = jVar8;
            if (jVar8 == null || mVar4 != null) {
                jVar9 = null;
            }
            if (cVar7 != null) {
                cVar = cVar7;
                if (((Boolean) dqVar12.getValue()).booleanValue()) {
                    cVar = null;
                }
                if (cVar == null) {
                    cVar = this.KS;
                }
            } else {
                cVar = this.KS;
            }
            if (jVar3 == null || !k0Var.TJ()) {
                jVar3 = null;
            }
            if (jVar3 == null) {
                z17 = false;
                if (mgVar != null && !mgVar.D) {
                    z17 = true;
                }
            } else {
                z17 = true;
            }
            h9.c6 c6VarBS11 = h9.j.BS(Boolean.valueOf(z17), bfVar);
            Object objBV78 = bfVar.BV();
            Object objB1 = objBV78;
            if (objBV78 == bsVar2) {
                objB1 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var3 = (k1.b2) objB1;
            h9.c6 c6VarBS12 = h9.j.BS(this.KT, bfVar);
            boolean zL40 = bfVar.L(rdVar3);
            Object objBV79 = bfVar.BV();
            if (zL40) {
                e19.cs csVar = new e19.cs(rdVar3, (byte) 10);
                bfVar.CQ(csVar);
                obj15 = csVar;
            } else {
                obj15 = objBV79;
                if (objBV79 == bsVar2) {
                    e19.cs csVar2 = new e19.cs(rdVar3, (byte) 10);
                    bfVar.CQ(csVar2);
                    obj15 = csVar2;
                }
            }
            p70.m mVar5 = (p70.m) obj15;
            boolean zL41 = bfVar.L(k0Var);
            Object objBV80 = bfVar.BV();
            if (zL41) {
                h9.cf cfVarB1 = h9.j.B1(0);
                bfVar.CQ(cfVarB1);
                obj16 = cfVarB1;
            } else {
                obj16 = objBV80;
                if (objBV80 == bsVar2) {
                    h9.cf cfVarB2 = h9.j.B1(0);
                    bfVar.CQ(cfVarB2);
                    obj16 = cfVarB2;
                }
            }
            final h9.cf cfVar = (h9.cf) obj16;
            Integer numValueOf = Integer.valueOf(L(cfVar));
            boolean zN24 = bfVar.N(k0Var) | bfVar.L(cfVar) | bfVar.L(c6VarBS11);
            Object objBV81 = bfVar.BV();
            Object obj86 = objBV81;
            if (zN24 || objBV81 == bsVar2) {
                v5 v5Var2 = new v5(this.CG, b2Var3, cfVar, c6Var15, c6VarBS11, (p58.f) null);
                bfVar.CQ(v5Var2);
                obj86 = v5Var2;
            }
            h9.j.L(bfVar, numValueOf, (p69.j) obj86);
            boolean zQ = k67.bc_.Q(bfVar);
            Object objBV82 = bfVar.BV();
            Object obj87 = objBV82;
            if (objBV82 == bsVar2) {
                e22.c cVar8 = new e22.c((byte) 27);
                bfVar.CQ(cVar8);
                obj87 = cVar8;
            }
            Boolean bool2 = (Boolean) k67.bc_.Z((p69.g) obj87, bfVar);
            bool2.getClass();
            Object objBV83 = bfVar.BV();
            Object obj88 = objBV83;
            if (objBV83 == bsVar2) {
                if (zQ) {
                    bool2 = null;
                }
                h9.cj cjVarBH17 = h9.j.BH(bool2);
                bfVar.CQ(cjVarBH17);
                obj88 = cjVarBH17;
            }
            h9.c6 c6Var16 = (h9.c6) obj88;
            boolean z28 = ((Boolean) c6Var16.getValue()) != null;
            final boolean zH = p70.q.H((Boolean) c6Var16.getValue(), Boolean.TRUE);
            q9 q9Var = this.KV;
            if (q9Var.B) {
                z18 = q9Var.C;
            }
            j77.c0 c0VarSZ3 = k0Var.SZ();
            final k47.c0 c0Var3 = this.KW;
            k47.c0 c0Var4 = c0Var3;
            if (c0VarSZ3 != null) {
                c0Var4 = null;
            }
            boolean zJ = bfVar.J(c0Var4 != null ? c0Var4.ordinal() : -1);
            Object objBV84 = bfVar.BV();
            if (zJ || objBV84 == bsVar2) {
                bfVar.CQ(c0Var3);
                objBV84 = c0Var3;
            }
            k47.c0 c0Var5 = (k47.c0) objBV84;
            Object objBV85 = bfVar.BV();
            Object obj89 = objBV85;
            if (objBV85 == bsVar2) {
                dn dnVar2 = new dn(c6Var10, (byte) 3);
                bfVar.CQ(dnVar2);
                obj89 = dnVar2;
            }
            final h9.dq dqVarW = g4.W(k0Var, (p69.b) obj89, bfVar);
            final boolean zB = com.anthropic.claude.ui.utils.motion.c.B(bfVar);
            final boolean zBD = ((k61.cc) c6VarBS4.getValue()).BD();
            p69.b bVar24 = this.KX;
            boolean zL42 = bfVar.L(bVar24) | bfVar.N(xVar3) | bfVar.L(hVarC6);
            Object objBV86 = bfVar.BV();
            if (zL42) {
                e19.bf bfVar4 = new e19.bf(bVar24, xVar3, hVarC6, (byte) 13);
                bfVar.CQ(bfVar4);
                obj17 = bfVar4;
            } else {
                obj17 = objBV86;
                if (objBV86 == bsVar2) {
                    e19.bf bfVar5 = new e19.bf(bVar24, xVar3, hVarC6, (byte) 13);
                    bfVar.CQ(bfVar5);
                    obj17 = bfVar5;
                }
            }
            final p69.b bVar25 = (p69.b) obj17;
            boolean zL43 = bfVar.L(c6VarB4) | bfVar.L(bVar25);
            Object objBV87 = bfVar.BV();
            Object obj90 = objBV87;
            if (zL43 || objBV87 == bsVar2) {
                vd vdVar = new vd(bVar25, c6VarB4, (byte) 1);
                bfVar.CQ(vdVar);
                obj90 = vdVar;
            }
            final k47.c8 c8VarD = k47.c7.D((p69.b) obj90, bfVar);
            boolean zL44 = bfVar.L(c6VarB4) | bfVar.L(bVar25);
            Object objBV88 = bfVar.BV();
            Object obj91 = objBV88;
            if (zL44 || objBV88 == bsVar2) {
                vd vdVar2 = new vd(bVar25, c6VarB4, (byte) 2);
                bfVar.CQ(vdVar2);
                obj91 = vdVar2;
            }
            g4.S((p69.b) obj91, this.KZ, bfVar, 0);
            if (k26.b4.B7(c0Var3) && bVar20 == null && !this.L0) {
                bfVar.CD(302939952);
                bbVarB = k47.bc_.B(k0Var.N3, (n4.bs) bfVar.Q(b7Var4), true, bfVar, 384);
                bfVar.B4();
            } else {
                bfVar.CD(801298409);
                bfVar.B4();
                bbVarB = null;
            }
            final p69.b bVar26 = this.LL;
            final p69.b bVar27 = this.LM;
            final k0 k0Var8 = this.CG;
            final p69.j jVar10 = this.L2;
            final p69.j jVar11 = this.KQ;
            final p69.k kVar6 = this.KL;
            final c cVar9 = this.KR;
            final c cVar10 = this.KS;
            final mg mgVar2 = this.CJ;
            final String str = this.L3;
            final boolean z29 = this.K6;
            final k47.bb bbVar = bbVarB;
            final boolean z30 = z18;
            final p69.j jVar12 = jVar3;
            k67.q qVarF = k67.bc_.F(new p69.j() { // from class: e32.dz
                @Override // p69.j
                public final Object invoke(Object obj92, Object obj93) {
                    ((Integer) obj93).getClass();
                    h9.bf bfVar6 = (h9.bf) ((h9.m) obj92);
                    bfVar6.CD(288091567);
                    Object objBV89 = bfVar6.BV();
                    h9.bs bsVar3 = h9.l.B;
                    if (objBV89 == bsVar3) {
                        objBV89 = new d37.db((byte) 26);
                        bfVar6.CQ(objBV89);
                    }
                    p69.b bVar28 = (p69.b) objBV89;
                    final h9.dq dqVar13 = c6VarB4;
                    boolean zL45 = bfVar6.L(dqVar13);
                    final k47.bb bbVar2 = bbVar;
                    boolean zL46 = zL45 | bfVar6.L(bbVar2);
                    final boolean z31 = z30;
                    boolean zM6 = zL46 | bfVar6.M(z31);
                    final k0 k0Var9 = k0Var8;
                    boolean zN25 = zM6 | bfVar6.N(k0Var9);
                    final int i24 = size;
                    boolean zJ2 = zN25 | bfVar6.J(i24);
                    final p69.j jVar13 = jVar10;
                    boolean zL47 = zJ2 | bfVar6.L(jVar13);
                    final p69.j jVar14 = jVar11;
                    boolean zL48 = zL47 | bfVar6.L(jVar14);
                    final p69.k kVar7 = kVar6;
                    boolean zL49 = zL48 | bfVar6.L(kVar7);
                    final c cVar11 = cVar9;
                    boolean zL50 = zL49 | bfVar6.L(cVar11);
                    final c cVar12 = cVar10;
                    boolean zL51 = bfVar6.L(cVar12) | zL50;
                    final p69.j jVar15 = jVar12;
                    boolean zL52 = zL51 | bfVar6.L(jVar15);
                    final mg mgVar3 = mgVar2;
                    boolean zL53 = zL52 | bfVar6.L(mgVar3);
                    final p69.b bVar29 = bVar26;
                    boolean zL54 = zL53 | bfVar6.L(bVar29);
                    final h9.c6 c6Var17 = c6Var14;
                    boolean zL55 = zL54 | bfVar6.L(c6Var17);
                    final p69.b bVar30 = bVar25;
                    boolean zL56 = zL55 | bfVar6.L(bVar30);
                    final k47.c8 c8Var = c8VarD;
                    boolean zL57 = zL56 | bfVar6.L(c8Var);
                    final e36.x xVar4 = xVar3;
                    boolean zN26 = zL57 | bfVar6.N(xVar4);
                    final String str2 = str;
                    boolean zL58 = zN26 | bfVar6.L(str2);
                    final p69.b bVar31 = bVar27;
                    boolean zL59 = zL58 | bfVar6.L(bVar31);
                    Object objBV90 = bfVar6.BV();
                    if (zL59 || objBV90 == bsVar3) {
                        objBV90 = new p69.b() { // from class: e32.d9
                            /* JADX WARN: Code duplicated, block: B:44:0x009f  */
                            @Override // p69.b
                            public final Object invoke() {
                                boolean z32;
                                k47.bb bbVar3;
                                boolean z33 = ((rr) dqVar13.getValue()).C;
                                k0 k0Var10 = k0Var9;
                                if ((z33 || !((bbVar3 = bbVar2) == null || z31 || k0Var10.XP() || !((Boolean) bbVar3.C.invoke()).booleanValue())) && i24 == 0 && jVar13 == null && k0Var10.VD() == null && jVar14 == null && kVar7 == null && cVar11 == null && cVar12 == null && jVar15 == null && mgVar3 == null && ((!((Boolean) bVar29.invoke()).booleanValue() || ((Boolean) c6Var17.getValue()).booleanValue()) && bVar30.invoke() == null)) {
                                    d3.bw bwVar = c8Var.B;
                                    if (((Boolean) bwVar.C.getValue()).booleanValue() || !bwVar.K()) {
                                        z32 = false;
                                    } else {
                                        z32 = true;
                                        if (k0Var10.Z5() && ft.H(xVar4, str2, bVar31)) {
                                            z32 = false;
                                        }
                                    }
                                } else {
                                    z32 = false;
                                }
                                return Boolean.valueOf(z32);
                            }
                        };
                        bfVar6.CQ(objBV90);
                    }
                    k47.c4 c4VarW = ft.W(c0Var3, bbVar2, z29, k0Var9, c6Var10, zBD, dqVarW, c6Var12, bVar28, (p69.b) objBV90, bfVar6, 54, 0);
                    bfVar6.Z(false);
                    return c4VarW;
                }
            }, bfVar);
            final k67.q qVarF2 = k67.bc_.F(new f0(qVarF, this.K9, c0Var3, bbVar, this.K6, this.CG, c6Var10, zBD, dqVarW, c6Var12), bfVar);
            final p69.b bVar28 = this.LM;
            final String str2 = this.L3;
            final boolean z31 = this.K6;
            final k0 k0Var9 = this.CG;
            final k47.bb bbVar2 = bbVarB;
            final k67.q qVarF3 = k67.bc_.F(new p69.j() { // from class: e32.f1
                @Override // p69.j
                public final Object invoke(Object obj92, Object obj93) {
                    ((Integer) obj93).getClass();
                    h9.bf bfVar6 = (h9.bf) ((h9.m) obj92);
                    bfVar6.CD(-102474747);
                    k67.q qVar = qVarF2;
                    boolean zL45 = bfVar6.L(qVar);
                    e36.x xVar4 = xVar3;
                    boolean zN25 = zL45 | bfVar6.N(xVar4);
                    String str3 = str2;
                    boolean zL46 = zN25 | bfVar6.L(str3);
                    p69.b bVar29 = bVar28;
                    boolean zL47 = bfVar6.L(bVar29) | zL46;
                    Object objBV89 = bfVar6.BV();
                    if (zL47 || objBV89 == h9.l.B) {
                        objBV89 = new b66(qVar, xVar4, str3, bVar29, (byte) 16);
                        bfVar6.CQ(objBV89);
                    }
                    k47.c4 c4VarW = ft.W(c0Var3, bbVar2, z31, k0Var9, c6Var10, zBD, dqVarW, c6Var12, null, (p69.b) objBV89, bfVar6, 0, 3);
                    bfVar6.Z(false);
                    return c4VarW;
                }
            }, bfVar);
            String str3 = this.L3;
            k67.q qVarF4 = k67.bc_.F(new e19.dz((Object) qVarF, (Object) xVar3, (Object) str3, (Object) this.LM, (byte) 5), bfVar);
            j4.l lVarB2 = j4.k.B();
            p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
            j4.l lVarC2 = j4.k.C(lVarB2);
            try {
                k47.c4 c4Var = (k47.c4) qVarF3.getValue();
                p51.k kVarG = p51.j.G(c4Var.C, c4Var.F);
                j4.k.F(lVarB2, lVarC2, gVarG2);
                final p69.b bVar29 = (p69.b) kVarG.CF;
                final p69.b bVar30 = (p69.b) kVarG.CG;
                j4.l lVarB3 = j4.k.B();
                p69.g gVarG3 = lVarB3 != null ? lVarB3.G() : null;
                j4.l lVarC3 = j4.k.C(lVarB3);
                try {
                    p69.b bVar31 = M(qVarF2).C;
                    j4.k.F(lVarB3, lVarC3, gVarG3);
                    boolean zL45 = bfVar.L(k0Var);
                    Object objBV89 = bfVar.BV();
                    if (zL45) {
                        b66 b66Var2 = new b66((byte) 15, c6Var2, c6VarB4, (Object) bVar29, (Object) qVarF3);
                        bfVar.CQ(b66Var2);
                        obj18 = b66Var2;
                    } else {
                        obj18 = objBV89;
                        if (objBV89 == bsVar) {
                            b66 b66Var3 = new b66((byte) 15, c6Var2, c6VarB4, (Object) bVar29, (Object) qVarF3);
                            bfVar.CQ(b66Var3);
                            obj18 = b66Var3;
                        }
                    }
                    p69.b bVar32 = (p69.b) obj18;
                    boolean zL46 = bfVar.L(bVar29);
                    Object objBV90 = bfVar.BV();
                    if (zL46) {
                        h9.b3 b3VarC16 = h9.dl.C(new c13.g(bVar29, (byte) 19));
                        bfVar.CQ(b3VarC16);
                        obj19 = b3VarC16;
                    } else {
                        obj19 = objBV90;
                        if (objBV90 == bsVar) {
                            h9.b3 b3VarC17 = h9.dl.C(new c13.g(bVar29, (byte) 19));
                            bfVar.CQ(b3VarC17);
                            obj19 = b3VarC17;
                        }
                    }
                    final h9.dq dqVar13 = (h9.dq) obj19;
                    byte b101 = 23;
                    if (bmVar != null) {
                        bfVar.CD(805466887);
                        float f83 = k47.b0.B;
                        boolean zL47 = bfVar.L(dqVar13);
                        Object objBV91 = bfVar.BV();
                        Object obj92 = objBV91;
                        if (zL47 || objBV91 == bsVar) {
                            d54.cd cdVar = new d54.cd(dqVar13, (byte) 23);
                            bfVar.CQ(cdVar);
                            obj92 = cdVar;
                        }
                        float f100 = k47.b0.B;
                        wVarB = j6.b.B(sVar2, new j77.bg(bfVarB2, true, (p69.b) obj92, 2, 6.0f));
                        bfVar.B4();
                    } else {
                        bfVar.CD(805695822);
                        bfVar.B4();
                        wVarB = sVar2;
                    }
                    if (size > 0 && !zB) {
                        z19 = ((k61.cc) c6VarBS4.getValue()).BD() ? false : true;
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z19);
                    boolean zM6 = bfVar.M(z19) | bfVar.N(k0Var);
                    Object objBV92 = bfVar.BV();
                    Object obj93 = objBV92;
                    if (zM6 || objBV92 == bsVar) {
                        f6 f6Var = new f6(z19, k0Var, null, false ? 1 : 0);
                        bfVar.CQ(f6Var);
                        obj93 = f6Var;
                    }
                    h9.j.P(k0Var, boolValueOf4, (p69.j) obj93, bfVar);
                    byte b102 = 24;
                    if (!k0Var.V5() || zB || ((k61.cc) c6VarBS4.getValue()).BD()) {
                        bfVar.CD(806244274);
                        bfVar.B4();
                        nVarG = null;
                    } else {
                        bfVar.CD(806093304);
                        bfVar.C8(303098098, k0Var);
                        List listTG = k0Var.TG();
                        boolean zL48 = bfVar.L(dqVarW);
                        Object objBV93 = bfVar.BV();
                        Object obj94 = objBV93;
                        if (zL48 || objBV93 == bsVar) {
                            d54.cd cdVar2 = new d54.cd(dqVarW, (byte) 24);
                            bfVar.CQ(cdVar2);
                            obj94 = cdVar2;
                        }
                        nVarG = s.G(listTG, (p69.b) obj94, this.L1, bfVar);
                        bfVar.B1();
                        bfVar.B4();
                    }
                    if ((cVar7 == null || !((Boolean) dqVar12.getValue()).booleanValue()) && mVar4 == null && size == 0 && this.L2 == null && xVar3.B == null && str3 == null) {
                        z20 = k0Var.VD() == null;
                    }
                    boolean zB6 = k26.b4.B6(c0Var3);
                    p69.g gVar = bbVarB != null ? bbVarB.B : null;
                    if (k0Var.W7()) {
                        z21 = p70.q.H(hVarC6.B(), e42.f.CH) ? false : true;
                    }
                    p69.j jVar13 = xVar3.B;
                    e36.p pVar2 = xVar3.D;
                    boolean z32 = xVar3.H;
                    String str4 = xVar3.J;
                    p69.j jVarC0 = z25 ? d74.bm.C0() : null;
                    p69.b bVar33 = this.L4;
                    if (bVar33 == null) {
                        bfVar.CD(808994655);
                        bfVar.B4();
                        wVar = null;
                    } else {
                        bfVar.CD(808994656);
                        boolean zL49 = bfVar.L(bVar33) | bfVar.H(fBD);
                        Object objBV94 = bfVar.BV();
                        if (zL49) {
                            j6.w wVarX = g4.X(sVar2, bVar33, fBD);
                            bfVar.CQ(wVarX);
                            obj20 = wVarX;
                        } else {
                            obj20 = objBV94;
                            if (objBV94 == bsVar) {
                                j6.w wVarX2 = g4.X(sVar2, bVar33, fBD);
                                bfVar.CQ(wVarX2);
                                obj20 = wVarX2;
                            }
                        }
                        wVar = (j6.w) obj20;
                        bfVar.B4();
                    }
                    o6.h hVarB = null;
                    if (!this.L5) {
                        if (V(k0Var, c6VarBS5) && !k0Var.Z9()) {
                            hVarB = o6.h.B(f59);
                        } else if (R(c6Var10)) {
                            float f101 = k47.b1.B;
                            hVarB = o6.h.B((fBD - 16.0f) + 0.0f);
                        }
                    }
                    boolean z33 = !zBD;
                    if (cVar7 == null || !((Boolean) dqVar12.getValue()).booleanValue()) {
                        cVar7 = null;
                    }
                    if (cVar7 == null) {
                        bfVar.CD(844608695);
                        bfVar.B4();
                        dVarG = null;
                    } else {
                        bfVar.CD(844608696);
                        dVarG = i9.k.G(2101979585, new d37.bn(cVar7, c6VarBS4, rdVar3, b101), bfVar);
                        bfVar.B4();
                    }
                    if (dVarG == null) {
                        bfVar.CD(845300988);
                        if (mVar4 == null) {
                            bfVar.CD(845300987);
                            bfVar.B4();
                            dVarG = null;
                        } else {
                            bfVar.CD(845300988);
                            dVarG = i9.k.G(235840452, new d37.bn(mVar4, c6VarBS12, rdVar3, b102), bfVar);
                            bfVar.B4();
                        }
                        bfVar.B4();
                    } else {
                        bfVar.CD(304338878);
                        bfVar.B4();
                    }
                    Object objBV95 = bfVar.BV();
                    Object obj95 = objBV95;
                    if (objBV95 == bsVar) {
                        dc dcVar = new dc(c6Var12, (byte) 2);
                        bfVar.CQ(dcVar);
                        obj95 = dcVar;
                    }
                    j6.w wVarN = k1.d.N(sVar2, (p69.g) obj95);
                    boolean zL50 = bfVar.L(dVar2);
                    Object objBV96 = bfVar.BV();
                    Object obj96 = objBV96;
                    if (zL50 || objBV96 == bsVar) {
                        e00.cv cvVar = new e00.cv(dVar2, c6Var16, (byte) 17);
                        bfVar.CQ(cvVar);
                        obj96 = cvVar;
                    }
                    j6.w wVarV = m1.x.V(wVarN, (p69.g) obj96);
                    if (z28) {
                        bfVar.CD(304847420);
                        bfVar.B4();
                        wVarS = sVar2;
                    } else {
                        bfVar.CD(304848219);
                        Object objBV97 = bfVar.BV();
                        Object obj97 = objBV97;
                        if (objBV97 == bsVar) {
                            dc dcVar2 = new dc(c6Var16, (byte) 3);
                            bfVar.CQ(dcVar2);
                            obj97 = dcVar2;
                        }
                        wVarS = k3.k.S(sVar2, (p69.g) obj97);
                        bfVar.B4();
                    }
                    j6.w wVarTS = wVarV.TS(wVarS);
                    boolean zN25 = bfVar.N(k0Var) | bfVar.L(hVarC6);
                    p69.b bVar34 = this.L6;
                    boolean zL51 = zN25 | bfVar.L(bVar34) | bfVar.L(b2Var2) | bfVar.L(dhVar2);
                    p69.b bVar35 = this.L7;
                    boolean zL52 = zL51 | bfVar.L(bVar35) | bfVar.L(bVar29) | bfVar.L(c6Var14);
                    Object objBV98 = bfVar.BV();
                    Object obj98 = objBV98;
                    if (zL52 || objBV98 == bsVar) {
                        f7 f7Var = new f7(this.CG, hVarC6, this.L6, this.KM, dhVar2, this.L7, bVar29, c6Var10, c6Var14);
                        bfVar.CQ(f7Var);
                        obj98 = f7Var;
                    }
                    j6.w wVarD = l8.bd.D(sVar2, b2Var2, k0Var, (PointerInputEventHandler) obj98);
                    if (P(dqVar2)) {
                        z22 = k0Var.W0();
                    }
                    boolean zXP = k0Var.XP();
                    boolean zL53 = bfVar.L(k0Var) | bfVar.L(bVar29);
                    Object objBV99 = bfVar.BV();
                    if (zL53) {
                        e00.cv cvVar2 = new e00.cv(bVar29, k0Var, (byte) 18);
                        bfVar.CQ(cvVar2);
                        obj21 = cvVar2;
                    } else {
                        obj21 = objBV99;
                        if (objBV99 == bsVar) {
                            e00.cv cvVar3 = new e00.cv(bVar29, k0Var, (byte) 18);
                            bfVar.CQ(cvVar3);
                            obj21 = cvVar3;
                        }
                    }
                    p69.g gVar2 = (p69.g) obj21;
                    boolean zBooleanValue3 = ((Boolean) k0Var.NR.getValue()).booleanValue();
                    j77.c0 c0VarSZ4 = k0Var.SZ();
                    if (!P(dqVar2)) {
                        c0VarSZ4 = null;
                    }
                    j77.f9 f9Var = (j77.f9) k0Var.PG.getValue();
                    j4.b4 b4Var = k0Var.KP;
                    g21.k kVar7 = k0Var.JZ.B;
                    k2.C.getClass();
                    boolean zN26 = g21.p.N(kVar7, k2.V());
                    boolean zN27 = bfVar.N(k0Var);
                    Object objBV100 = bfVar.BV();
                    Object obj99 = objBV100;
                    if (zN27 || objBV100 == bsVar) {
                        e00.cv cvVar4 = new e00.cv(k0Var, c6Var11, (byte) 19);
                        bfVar.CQ(cvVar4);
                        obj99 = cvVar4;
                    }
                    j6.w wVarCC = k56.cr.CC(this.L8, null, null, null, (p69.g) obj99, 31);
                    boolean zL54 = bfVar.L(qVarF3) | bfVar.L(c6VarBS) | bfVar.N(k0Var);
                    Object objBV101 = bfVar.BV();
                    Object obj100 = objBV101;
                    if (zL54 || objBV101 == bsVar) {
                        e19.bf bfVar6 = new e19.bf(k0Var, qVarF3, c6VarBS, (byte) 15);
                        bfVar.CQ(bfVar6);
                        obj100 = bfVar6;
                    }
                    p69.b bVar36 = (p69.b) obj100;
                    boolean zL55 = bfVar.L(c6Var14) | bfVar.N(k0Var) | bfVar.L(hVarC6) | bfVar.L(bVar34) | bfVar.L(b2Var2) | bfVar.L(dhVar2) | bfVar.L(bVar35) | bfVar.L(bVar29);
                    Object objBV102 = bfVar.BV();
                    Object obj101 = objBV102;
                    if (zL55 || objBV102 == bsVar) {
                        zm zmVar = new zm(this.CG, hVarC6, this.L6, this.KM, dhVar2, this.L7, bVar29, c6Var10, c6Var14, (byte) 3);
                        bfVar.CQ(zmVar);
                        obj101 = zmVar;
                    }
                    j6.w wVarV2 = g4.V(wVarCC, bVar36, (p69.b) obj101, bfVar);
                    j6.w wVarG = lv.G(wVar2, bfVar);
                    e33.bj bjVar3 = null;
                    if (bVar12 != null && (jVar = bVar12.B) != null) {
                        bjVar3 = jVar.B;
                    }
                    j6.w wVarJ = e33.bg.J(wVarG, bjVar3, bfVar);
                    boolean zL56 = bfVar.L(qVarF4);
                    Object objBV103 = bfVar.BV();
                    if (zL56) {
                        dt dtVar4 = new dt(qVarF4, (byte) 2);
                        bfVar.CQ(dtVar4);
                        obj22 = dtVar4;
                    } else {
                        obj22 = objBV103;
                        if (objBV103 == bsVar) {
                            dt dtVar5 = new dt(qVarF4, (byte) 2);
                            bfVar.CQ(dtVar5);
                            obj22 = dtVar5;
                        }
                    }
                    p69.b bVar37 = (p69.b) obj22;
                    final boolean z34 = z20;
                    boolean zM7 = bfVar.M(z34) | bfVar.L(c6VarB4) | bfVar.H(f59);
                    Object objBV104 = bfVar.BV();
                    if (zM7) {
                        p69.b bVar38 = new p69.b() { // from class: e32.f2
                            @Override // p69.b
                            public final Object invoke() {
                                float f102 = 0.0f;
                                if (z34 && !((rr) c6VarB4.getValue()).B && !((Boolean) c6Var2.getValue()).booleanValue()) {
                                    f102 = f59;
                                }
                                return new o6.h(f102);
                            }
                        };
                        bfVar.CQ(bVar38);
                        obj23 = bVar38;
                    } else {
                        obj23 = objBV104;
                        if (objBV104 == bsVar) {
                            p69.b bVar39 = new p69.b() { // from class: e32.f2
                                @Override // p69.b
                                public final Object invoke() {
                                    float f102 = 0.0f;
                                    if (z34 && !((rr) c6VarB4.getValue()).B && !((Boolean) c6Var2.getValue()).booleanValue()) {
                                        f102 = f59;
                                    }
                                    return new o6.h(f102);
                                }
                            };
                            bfVar.CQ(bVar39);
                            obj23 = bVar39;
                        }
                    }
                    p69.b bVar40 = (p69.b) obj23;
                    Object objBV105 = bfVar.BV();
                    Object obj102 = objBV105;
                    if (objBV105 == bsVar) {
                        dc dcVar3 = new dc(c6Var15, (byte) 4);
                        bfVar.CQ(dcVar3);
                        obj102 = dcVar3;
                    }
                    p69.g gVar3 = (p69.g) obj102;
                    boolean zL57 = bfVar.L(bzVar);
                    Object objBV106 = bfVar.BV();
                    if (zL57) {
                        dt dtVar6 = new dt(bzVar, (byte) 3);
                        bfVar.CQ(dtVar6);
                        obj24 = dtVar6;
                    } else {
                        obj24 = objBV106;
                        if (objBV106 == bsVar) {
                            dt dtVar7 = new dt(bzVar, (byte) 3);
                            bfVar.CQ(dtVar7);
                            obj24 = dtVar7;
                        }
                    }
                    p69.b bVar41 = (p69.b) obj24;
                    boolean zL58 = bfVar.L(bVar34);
                    Object objBV107 = bfVar.BV();
                    if (zL58) {
                        d48.c2 c2Var = new d48.c2(bVar34, c6Var10, (byte) 2);
                        bfVar.CQ(c2Var);
                        obj25 = c2Var;
                    } else {
                        obj25 = objBV107;
                        if (objBV107 == bsVar) {
                            d48.c2 c2Var2 = new d48.c2(bVar34, c6Var10, (byte) 2);
                            bfVar.CQ(c2Var2);
                            obj25 = c2Var2;
                        }
                    }
                    p69.b bVar42 = (p69.b) obj25;
                    final k0 k0Var10 = this.CG;
                    final boolean z35 = this.LN;
                    final kv kvVar = this.LP;
                    final p69.g gVar4 = this.LQ;
                    final p69.b bVar43 = this.L6;
                    final p69.g gVar5 = this.LR;
                    final p69.b bVar44 = this.LS;
                    final boolean z36 = this.K6;
                    final p69.j jVar14 = this.KQ;
                    final md mdVar = this.LT;
                    final p69.b bVar45 = this.K5;
                    final k1.b2 b2Var4 = this.KM;
                    final p69.b bVar46 = this.L7;
                    final k51.bz bzVar2 = this.KH;
                    final p69.b bVar47 = this.LV;
                    final String str5 = this.LW;
                    final List list = this.LX;
                    final int i24 = this.LZ;
                    final p69.b bVar48 = this.KN;
                    final p69.b bVar49 = this.L1;
                    final d5.dl dlVar = this.M0;
                    final k61.cp cpVar2 = this.M1;
                    final p69.b bVar50 = this.M2;
                    final ks ksVar4 = this.CH;
                    final p69.b bVar51 = this.M3;
                    final p69.b bVar52 = this.M4;
                    final p69.b bVar53 = this.M5;
                    final p69.b bVar54 = this.M6;
                    final p69.g gVar6 = this.M7;
                    final p69.g gVar7 = this.M8;
                    final p69.g gVar8 = this.M9;
                    final p69.g gVar9 = this.MB;
                    final k67.bg bgVar2 = this.MC;
                    final l2 l2Var = this.MD;
                    final boolean z37 = this.MF;
                    final j77.bm bmVar4 = bmVar3;
                    final boolean z38 = z10;
                    final j77.bm bmVar5 = bmVar2;
                    i9.d dVarG4 = i9.k.G(778780925, new p69.k() { // from class: e32.f3
                        /* JADX WARN: Code duplicated, block: B:153:0x04e3  */
                        /* JADX WARN: Code duplicated, block: B:195:0x058f  */
                        /* JADX WARN: Code duplicated, block: B:226:0x0613  */
                        /* JADX WARN: Code duplicated, block: B:263:0x06b1  */
                        @Override // p69.k
                        public final Object invoke(Object obj103, Object obj104, Object obj105) {
                            k53.f fVarBX;
                            boolean z39;
                            boolean z40;
                            boolean z41;
                            boolean z42;
                            boolean zBooleanValue4;
                            boolean z43;
                            boolean zC;
                            final k0 k0Var11 = k0Var10;
                            final boolean z44 = z35;
                            final kv kvVar2 = kvVar;
                            p69.g gVar10 = gVar4;
                            p69.b bVar55 = bVar43;
                            p69.g gVar11 = gVar5;
                            final h9.c6 c6Var17 = c6Var14;
                            p69.b bVar56 = bVar25;
                            e42.h hVar = hVarC6;
                            p69.b bVar57 = bVar44;
                            boolean z45 = z36;
                            p69.j jVar15 = jVar14;
                            p69.b bVar58 = bVar30;
                            l7 l7Var2 = l7Var;
                            j73.bg bgVar3 = bgVar;
                            j77.f8 f8Var = f8VarB1;
                            j77.bm bmVar6 = bmVar5;
                            md mdVar2 = mdVar;
                            j77.bm bmVar7 = bmVar4;
                            h9.c6 c6Var18 = c6VarBS2;
                            p69.b bVar59 = bVar45;
                            final h9.c6 c6Var19 = c6VarBS6;
                            final h9.c6 c6Var20 = c6VarBS;
                            final h9.c6 c6Var21 = c6Var11;
                            final h9.dq dqVar14 = c6VarB4;
                            final k67.q qVar = qVarF3;
                            h9.dq dqVar15 = dqVar9;
                            h9.c6 c6Var22 = c6VarBS7;
                            final h9.c6 c6Var23 = c6VarBS5;
                            final h9.c6 c6Var24 = c6VarBS4;
                            final h9.c6 c6Var25 = c6Var10;
                            h9.c6 c6Var26 = c6Var;
                            h9.c6 c6Var27 = c6Var2;
                            final k1.b2 b2Var5 = b2Var4;
                            final p69.b bVar60 = bVar46;
                            m4.dh dhVar3 = dhVar2;
                            final p69.b bVar61 = bVar29;
                            j77.dl dlVar2 = dlVarF;
                            k1.p pVar3 = pVar;
                            h9.c6 c6Var28 = c6VarBS3;
                            k51.bz bzVar3 = bzVar2;
                            h9.c6 c6Var29 = c6Var5;
                            final p69.b bVar62 = bVar47;
                            final String str6 = str5;
                            final List list2 = list;
                            final int i39 = i24;
                            final p69.b bVar63 = bVar48;
                            final p69.b bVar64 = bVar49;
                            final g29.n nVar2 = nVar;
                            final d5.dl dlVar3 = dlVar;
                            final rd rdVar4 = rdVar3;
                            final k61.cp cpVar3 = cpVar2;
                            final p69.b bVar65 = bVar50;
                            final j77.b7 b7Var5 = b7Var3;
                            final ks ksVar5 = ksVar4;
                            final h9.dq dqVar16 = dqVar8;
                            final boolean[] zArr3 = zArr2;
                            final p90.b8 b8Var3 = b8Var2;
                            final boolean z46 = z38;
                            final p69.b bVar66 = bVar51;
                            final p69.b bVar67 = bVar52;
                            final p69.b bVar68 = bVar53;
                            final p69.b bVar69 = bVar54;
                            final p69.g gVar12 = gVar6;
                            final p69.g gVar13 = gVar7;
                            final k47.c8 c8Var = c8VarD;
                            final p69.g gVar14 = gVar8;
                            final p69.g gVar15 = gVar9;
                            final k67.bg bgVar4 = bgVar2;
                            final l2 l2Var2 = l2Var;
                            final h9.dq dqVar17 = dqVar13;
                            final h9.dq dqVar18 = dqVar3;
                            final boolean z47 = z37;
                            final boolean z48 = z11;
                            final float f102 = f59;
                            final h9.c6 c6Var30 = c6Var6;
                            final h9.c6 c6Var31 = c6Var7;
                            boolean zBooleanValue5 = ((Boolean) obj103).booleanValue();
                            h9.m mVar6 = (h9.m) obj104;
                            int iIntValue = ((Integer) obj105).intValue();
                            p51.b2 b2Var6 = p51.b2.B;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((h9.bf) mVar6).M(zBooleanValue5) ? 4 : 2;
                            }
                            h9.bf bfVar7 = (h9.bf) mVar6;
                            if (!bfVar7.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                                bfVar7.C4();
                                return b2Var6;
                            }
                            Object objBV108 = bfVar7.BV();
                            h9.bs bsVar3 = h9.l.B;
                            if (objBV108 == bsVar3) {
                                objBV108 = h0.ct.M(0, bfVar7);
                            }
                            h9.cf cfVar2 = (h9.cf) objBV108;
                            Object objBV109 = bfVar7.BV();
                            if (objBV109 == bsVar3) {
                                objBV109 = h9.j.BH(Boolean.FALSE);
                                bfVar7.CQ(objBV109);
                            }
                            h9.c6 c6Var32 = (h9.c6) objBV109;
                            j6.w wVarTS2 = j6.s.CF;
                            j6.w wVarH = e4.dn.H(wVarTS2, 1.0f);
                            j6.m mVar7 = j6.c.CF;
                            g51.h.B(bfVar7, wVarH, e4.z.D(mVar7, false));
                            e4.b3 b3Var = e4.b3.B;
                            Object[] objArr2 = {k0Var11};
                            boolean zN28 = bfVar7.N(k0Var11);
                            Object objBV110 = bfVar7.BV();
                            if (zN28 || objBV110 == bsVar3) {
                                objBV110 = new sj(k0Var11, (byte) 9);
                                bfVar7.CQ(objBV110);
                            }
                            h9.c6 c6VarB5 = k67.bc_.B4(objArr2, (p69.b) objBV110, bfVar7);
                            g3.w wVar3 = k0Var11.N3;
                            List list3 = (List) c6VarB5.getValue();
                            fh fhVar = fh.CG;
                            fj fjVar = fj.CG;
                            final k53.f fVarBM = k28.b.BM(wVar3, list3, fhVar, fk.CG, fl.CG, bfVar7, 0, 0);
                            boolean zL59 = bfVar7.L(fVarBM) | bfVar7.N(k0Var11);
                            Object objBV111 = bfVar7.BV();
                            if (zL59 || objBV111 == bsVar3) {
                                objBV111 = new bn5(k0Var11, fVarBM, null, (byte) 8);
                                bfVar7.CQ(objBV111);
                            }
                            h9.j.P(k0Var11, fVarBM, (p69.j) objBV111, bfVar7);
                            boolean z49 = false;
                            if (((Boolean) c6Var32.getValue()).booleanValue() && z44 && !k0Var11.XW() && !k0Var11.RQ() && !k0Var11.XM()) {
                                z49 = true;
                            }
                            final boolean z50 = false;
                            if (z49 && !((Set) k0Var11.QN.getValue()).isEmpty()) {
                                z50 = true;
                            }
                            if (kvVar2 == null) {
                                bfVar7.CD(-160380799);
                                bfVar7.Z(false);
                                fVarBX = null;
                            } else {
                                bfVar7.CD(-160380798);
                                fVarBX = d72.nh.BX(k0Var11.N3, kvVar2, bfVar7);
                                bfVar7.Z(false);
                            }
                            final boolean z51 = false;
                            if (z49 && !k0Var11.XQ() && !((Boolean) c6Var19.getValue()).booleanValue() && !((Boolean) c6Var20.getValue()).booleanValue()) {
                                z51 = true;
                            }
                            k53.f fVar4 = fVarBX;
                            boolean zL60 = bfVar7.L(fVar4) | bfVar7.N(k0Var11) | bfVar7.L(kvVar2);
                            Object objBV112 = bfVar7.BV();
                            if (zL60 || objBV112 == bsVar3) {
                                objBV112 = new tt(fVar4, k0Var11, kvVar2, (byte) 14);
                                bfVar7.CQ(objBV112);
                            }
                            final p69.g gVar16 = (p69.g) objBV112;
                            j6.w wVarB3 = androidx.compose.ui.platform.b.B(e4.q.BB(b3Var.C(wVarTS2), 0.0f, 0.0f, g4.G, 0.0f, 11), "chatSlashMenuAnchor");
                            Object objBV113 = bfVar7.BV();
                            if (objBV113 == bsVar3) {
                                objBV113 = new dg(cfVar2, c6Var32);
                                bfVar7.CQ(objBV113);
                            }
                            g51.h.B(bfVar7, m1.x.V(wVarB3, (p69.g) objBV113), e4.z.D(mVar7, false));
                            final k53.f fVar5 = fVarBX;
                            g4.T(cfVar2, i9.k.G(-525855287, new p69.k() { // from class: e32.dh
                                @Override // p69.k
                                public final Object invoke(Object obj106, Object obj107, Object obj108) {
                                    k53.f fVar6;
                                    o6.h hVar2 = (o6.h) obj106;
                                    h9.m mVar8 = (h9.m) obj107;
                                    int iIntValue2 = ((Integer) obj108).intValue();
                                    if ((iIntValue2 & 6) == 0) {
                                        iIntValue2 |= ((h9.bf) mVar8).H(hVar2.CF) ? 4 : 2;
                                    }
                                    h9.bf bfVar8 = (h9.bf) mVar8;
                                    if (bfVar8.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                                        boolean z52 = z50;
                                        h9.c6 c6Var33 = c6Var21;
                                        boolean z53 = false;
                                        if (z52 && ((Boolean) c6Var33.getValue()).booleanValue() && !((Boolean) c6Var20.getValue()).booleanValue()) {
                                            z53 = true;
                                        }
                                        float f103 = hVar2.CF;
                                        r4 r4Var = ((rr) dqVar14.getValue()).D;
                                        k0 k0Var12 = k0Var11;
                                        boolean zN29 = bfVar8.N(k0Var12);
                                        Object objBV114 = bfVar8.BV();
                                        h9.bs bsVar4 = h9.l.B;
                                        if (zN29 || objBV114 == bsVar4) {
                                            objBV114 = new dj9(0, k0Var12, null, "", "2b9f08dbd9a0", 0, (byte) 24);
                                            bfVar8.CQ(objBV114);
                                        }
                                        p69.b bVar70 = (p69.b) ((p70.m) objBV114);
                                        boolean zN30 = bfVar8.N(k0Var12);
                                        Object objBV115 = bfVar8.BV();
                                        if (zN30 || objBV115 == bsVar4) {
                                            objBV115 = new dj9(0, k0Var12, null, "", "63a85caef6e7", 0, (byte) 25);
                                            bfVar8.CQ(objBV115);
                                        }
                                        p69.b bVar71 = (p69.b) ((p70.m) objBV115);
                                        boolean zN31 = bfVar8.N(k0Var12);
                                        Object objBV116 = bfVar8.BV();
                                        if (zN31 || objBV116 == bsVar4) {
                                            objBV116 = new e19.cs(1, k0Var12, null, "", "fffce5ea2260", 0, (byte) 8);
                                            bfVar8.CQ(objBV116);
                                        }
                                        p69.g gVar17 = (p69.g) ((p70.m) objBV116);
                                        boolean zN32 = bfVar8.N(k0Var12);
                                        Object objBV117 = bfVar8.BV();
                                        if (zN32 || objBV117 == bsVar4) {
                                            objBV117 = new e19.cs(1, k0Var12, null, "", "a89776a6cb93", 0, (byte) 9);
                                            bfVar8.CQ(objBV117);
                                        }
                                        k7.H(fVarBM, z53, f103, r4Var, bVar70, bVar71, gVar17, (p69.g) ((p70.m) objBV117), bfVar8, (iIntValue2 << 6) & 896);
                                        kv kvVar3 = kvVar2;
                                        if (kvVar3 == null || (fVar6 = fVar5) == null) {
                                            bfVar8.CD(-2007925191);
                                        } else {
                                            bfVar8.CD(1459245153);
                                            boolean z54 = false;
                                            if (z51 && ((Boolean) c6Var33.getValue()).booleanValue()) {
                                                z54 = true;
                                            }
                                            d72.nh.R(fVar6, kvVar3, z54, hVar2.CF, gVar16, bfVar8, (iIntValue2 << 9) & 7168);
                                        }
                                        bfVar8.Z(false);
                                    } else {
                                        bfVar8.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar7), bfVar7, 54);
                            bfVar7.Z(true);
                            boolean z52 = false;
                            if (((Boolean) bfVar7.Q(lp.F)).booleanValue() && z44) {
                                z52 = true;
                            }
                            h9.c6 c6VarBS13 = h9.j.BS(gVar10, bfVar7);
                            if (z52) {
                                bfVar7.CD(-157679148);
                                boolean zL61 = bfVar7.L(c6VarBS13);
                                Object objBV114 = bfVar7.BV();
                                if (zL61 || objBV114 == bsVar3) {
                                    objBV114 = new c65.c(c6VarBS13, null, (byte) 5);
                                    bfVar7.CQ(objBV114);
                                }
                                h9.j.L(bfVar7, b2Var6, (p69.j) objBV114);
                                boolean zL62 = bfVar7.L(c6VarBS13);
                                Object objBV115 = bfVar7.BV();
                                if (zL62 || objBV115 == bsVar3) {
                                    objBV115 = new dc(c6VarBS13, (byte) 1);
                                    bfVar7.CQ(objBV115);
                                }
                                h9.j.J(b2Var6, (p69.g) objBV115, bfVar7);
                                bfVar7.Z(false);
                            } else {
                                bfVar7.CD(-156961281);
                                bfVar7.Z(false);
                            }
                            final boolean zBooleanValue6 = ((Boolean) bVar55.invoke()).booleanValue();
                            h9.c6 c6VarBS14 = h9.j.BS(gVar11, bfVar7);
                            boolean zL63 = bfVar7.L(c6VarBS14) | bfVar7.M(zBooleanValue6);
                            Object objBV116 = bfVar7.BV();
                            if (zL63 || objBV116 == bsVar3) {
                                objBV116 = new d47.df(zBooleanValue6, c6VarBS14, (byte) 3);
                                bfVar7.CQ(objBV116);
                            }
                            h9.j.R((p69.b) objBV116, bfVar7);
                            if (((Boolean) c6Var17.getValue()).booleanValue()) {
                                bfVar7.CD(-1944711203);
                                if (k30.b.H(false, bfVar7, 6)) {
                                    bfVar7.CD(-1944708910);
                                    zC = ((m4.dt) bfVar7.Q(m4.cm.X)).C();
                                    bfVar7.Z(false);
                                } else {
                                    bfVar7.CD(-156432829);
                                    bfVar7.Z(false);
                                    zC = false;
                                }
                                z39 = !zC;
                                bfVar7.Z(false);
                            } else {
                                bfVar7.CD(-156503912);
                                bfVar7.Z(false);
                                z39 = false;
                            }
                            if (z39) {
                                bfVar7.CD(-1944708310);
                                boolean zL64 = bfVar7.L(c6Var17);
                                Object objBV117 = bfVar7.BV();
                                if (zL64 || objBV117 == bsVar3) {
                                    objBV117 = new e00.ck(c6Var17, (byte) 28);
                                    bfVar7.CQ(objBV117);
                                }
                                h9.j.R((p69.b) objBV117, bfVar7);
                            } else {
                                bfVar7.CD(-156377985);
                            }
                            bfVar7.Z(false);
                            boolean z53 = false;
                            if ((!k0Var11.ST() || !k0Var11.SR()) && ((k47.c4) qVar.getValue()).B && k0Var11.RM) {
                                z53 = true;
                            }
                            boolean zL65 = bfVar7.L(k0Var11);
                            Object objBV118 = bfVar7.BV();
                            if (zL65 || objBV118 == bsVar3) {
                                objBV118 = h9.j.BH(Boolean.FALSE);
                                bfVar7.CQ(objBV118);
                            }
                            h9.c6 c6Var33 = (h9.c6) objBV118;
                            if (k0Var11.SP() || k0Var11.S5().B7()) {
                                bfVar7.CD(-1944675539);
                                boolean zL66 = bfVar7.L(c6Var33);
                                Object objBV119 = bfVar7.BV();
                                if (zL66 || objBV119 == bsVar3) {
                                    objBV119 = new e00.ck(c6Var33, (byte) 29);
                                    bfVar7.CQ(objBV119);
                                }
                                h9.j.R((p69.b) objBV119, bfVar7);
                            } else {
                                bfVar7.CD(-155359201);
                            }
                            bfVar7.Z(false);
                            boolean z54 = false;
                            if (!k0Var11.SP() && !k0Var11.S5().B7() && !((Boolean) c6Var33.getValue()).booleanValue() && ((k47.c4) qVar.getValue()).B && k0Var11.RM && !k0Var11.CG.J) {
                                z54 = true;
                            }
                            final String str7 = (String) bVar56.invoke();
                            if (str7 == null && ((Boolean) dqVar15.getValue()).booleanValue() && ((z54 || ft.F(k0Var11, c6Var22, c6Var23, c6Var19)) && ((rr) dqVar14.getValue()).B && zBooleanValue5 && ((z53 || !((Boolean) bVar57.invoke()).booleanValue()) && ((z53 || z52) && !k0Var11.XW())))) {
                                z40 = ((k61.cc) c6Var24.getValue()).BD() ? false : true;
                            }
                            e42.g gVarB = hVar.B();
                            e42.f fVar6 = e42.f.CH;
                            boolean zEquals = gVarB.equals(fVar6);
                            boolean z55 = false;
                            if (z40 && !z54 && !((Boolean) bVar57.invoke()).booleanValue() && z52 && !zEquals && !k0Var11.XM()) {
                                z55 = true;
                            }
                            if (z45 && ((Boolean) dqVar15.getValue()).booleanValue() && ((rr) dqVar14.getValue()).B && zBooleanValue5 && ((!ft.R(c6Var25) || zBooleanValue6 || l7Var2.C().equals(qc.CH)) && !((Boolean) bVar57.invoke()).booleanValue() && z52 && !k0Var11.XW() && k0Var11.W1() == null && k0Var11.TG().isEmpty() && jVar15 == null && !((Boolean) bVar58.invoke()).booleanValue() && !l7Var2.C().equals(qd.CH) && ((j73.f) bgVar3).D() && f8Var.B())) {
                                z41 = k0Var11.VS();
                            }
                            boolean zM8 = bfVar7.M(z41);
                            Object objBV120 = bfVar7.BV();
                            if (zM8 || objBV120 == bsVar3) {
                                objBV120 = new d47.df(c6Var26, z41, (byte) 4);
                                bfVar7.CQ(objBV120);
                            }
                            h9.j.R((p69.b) objBV120, bfVar7);
                            boolean z56 = false;
                            if (z41 && !k0Var11.XM()) {
                                z56 = true;
                            }
                            g21.m mVarP = null;
                            if (z45) {
                                g21.k kVar8 = k0Var11.JZ.B;
                                k2.C.getClass();
                                mVarP = g21.p.P(kVar8, k2.BB());
                            }
                            Boolean boolValueOf5 = Boolean.valueOf(z56);
                            boolean zM9 = bfVar7.M(z56) | bfVar7.N(k0Var11);
                            Object objBV121 = bfVar7.BV();
                            if (zM9 || objBV121 == bsVar3) {
                                objBV121 = new f6(z56, k0Var11, null, (byte) 1);
                                bfVar7.CQ(objBV121);
                            }
                            h9.j.P(boolValueOf5, mVarP, (p69.j) objBV121, bfVar7);
                            j77.c0 c0VarSZ5 = k0Var11.SZ();
                            boolean z57 = (c0VarSZ5 != null ? c0VarSZ5.D : null) == j77.bc_.FIELD;
                            if (bmVar6 != null && ((z40 && !zEquals && ft.N(bgVar3, f8Var)) || z57)) {
                                z42 = k0Var11.XP() ? false : true;
                            }
                            if (bmVar6 == null || (!z57 && (!z55 || !ft.N(bgVar3, f8Var)))) {
                                bmVar6 = null;
                            }
                            bfVar7.CD(-1944480425);
                            if (!z42 || ((Boolean) c6Var17.getValue()).booleanValue()) {
                                bfVar7.CD(-1975232023);
                                bfVar7.Z(false);
                                zBooleanValue4 = false;
                            } else {
                                bfVar7.CD(2014492780);
                                zBooleanValue4 = ((Boolean) bfVar7.Q(k47.bt.C)).booleanValue();
                                bfVar7.Z(false);
                            }
                            if (!zBooleanValue4 || ((Boolean) bVar58.invoke()).booleanValue()) {
                                mdVar2 = null;
                            }
                            bfVar7.Z(false);
                            final boolean z58 = ((o6.d) bfVar7.Q(m4.cm.H)).D7() <= 1.3f;
                            boolean zEquals2 = hVar.B().equals(fVar6);
                            j77.c0 c0VarSZ6 = k0Var11.SZ();
                            boolean z59 = (c0VarSZ6 != null ? c0VarSZ6.D : null) == j77.bc_.TALK_BAR;
                            if (bmVar7 == null || (!z59 && (!zEquals2 || k0Var11.XM()))) {
                                bmVar7 = null;
                            }
                            if (!zEquals2 || k0Var11.W0()) {
                                z43 = z59;
                            }
                            final d3.j jVarC = d3.k.C(z43 ? 1.0f : 0.0f, j93.cp.C, 0.0f, "talk-bar-alpha", bfVar7, 3072, 20);
                            h9.c6 c6VarBS15 = h9.j.BS(Boolean.valueOf(z43), bfVar7);
                            Object objBV122 = bfVar7.BV();
                            if (objBV122 == bsVar3) {
                                objBV122 = h9.dl.C(new d54.m(c6VarBS15, jVarC, (byte) 5));
                                bfVar7.CQ(objBV122);
                            }
                            h9.dq dqVar19 = (h9.dq) objBV122;
                            boolean zBooleanValue7 = ((Boolean) dqVar19.getValue()).booleanValue();
                            boolean zM10 = bfVar7.M(zBooleanValue7);
                            Object objBV123 = bfVar7.BV();
                            if (zM10 || objBV123 == bsVar3) {
                                objBV123 = new d47.df(c6Var27, zBooleanValue7, (byte) 2);
                                bfVar7.CQ(objBV123);
                            }
                            h9.j.R((p69.b) objBV123, bfVar7);
                            Object objBV124 = bfVar7.BV();
                            if (objBV124 == bsVar3) {
                                objBV124 = new e19.z(c6Var26, c6Var27, (byte) 2);
                                bfVar7.CQ(objBV124);
                            }
                            h9.j.J(b2Var6, (p69.g) objBV124, bfVar7);
                            boolean zN29 = bfVar7.N(k0Var11) | bfVar7.L(c6Var18) | bfVar7.L(bVar59);
                            Object objBV125 = bfVar7.BV();
                            if (zN29 || objBV125 == bsVar3) {
                                objBV125 = new db(k0Var11, bVar59, c6Var18);
                                bfVar7.CQ(objBV125);
                            }
                            final p69.b bVar70 = (p69.b) objBV125;
                            h9.b0 b0Var2 = m4.cm.W;
                            m4.dp dpVar = (m4.dp) bfVar7.Q(b0Var2);
                            boolean zL67 = bfVar7.L(dpVar);
                            Object objBV126 = bfVar7.BV();
                            if (zL67 || objBV126 == bsVar3) {
                                objBV126 = new fg(dpVar);
                                bfVar7.CQ(objBV126);
                            }
                            fg fgVar = (fg) objBV126;
                            g51.h.B(bfVar7, wVarTS2, e4.z.D(mVar7, false));
                            boolean zN30 = bfVar7.N(k0Var11) | bfVar7.L(bVar55) | bfVar7.L(b2Var5) | bfVar7.L(dhVar3) | bfVar7.L(bVar60) | bfVar7.L(bVar61) | bfVar7.L(c6Var17);
                            Object objBV127 = bfVar7.BV();
                            if (zN30 || objBV127 == bsVar3) {
                                objBV127 = new b64(k0Var11, bVar55, b2Var5, dhVar3, bVar60, bVar61, c6Var25, c6Var17);
                                bfVar7.CQ(objBV127);
                            }
                            p69.b bVar71 = (p69.b) objBV127;
                            h9.c6 c6VarBS16 = h9.j.BS(bVar71, bfVar7);
                            boolean zN31 = bfVar7.N(k0Var11) | bfVar7.L(c6VarBS16) | bfVar7.N(dlVar2) | bfVar7.L(hVar) | bfVar7.L(c6Var18) | bfVar7.N(pVar3) | bfVar7.N(l7Var2) | bfVar7.L(c6Var28);
                            Object objBV128 = bfVar7.BV();
                            if (zN31 || objBV128 == bsVar3) {
                                objBV128 = new fc(c6Var29, k0Var11, dlVar2, hVar, c6VarBS16, pVar3, l7Var2, c6Var18, c6Var28, null);
                                bfVar7.CQ(objBV128);
                            }
                            h9.j.L(bfVar7, k0Var11, (p69.j) objBV128);
                            Object objBV129 = bfVar7.BV();
                            if (objBV129 == bsVar3) {
                                objBV129 = new dc(c6Var29, (byte) 0);
                                bfVar7.CQ(objBV129);
                            }
                            h9.j.J(k0Var11, (p69.g) objBV129, bfVar7);
                            boolean zXM = k0Var11.XM();
                            j77.q qVar2 = k0Var11.P4;
                            j6.w wVarC5 = k51.l.C5(e4.dn.H(wVarTS2, 1.0f), !((Boolean) dqVar19.getValue()).booleanValue(), bVar71, bfVar7, 6);
                            if (z45) {
                                bfVar7.CD(-183650151);
                                boolean zL68 = bfVar7.L(jVarC);
                                Object objBV130 = bfVar7.BV();
                                if (zL68 || objBV130 == bsVar3) {
                                    objBV130 = new b01(jVarC, (byte) 3);
                                    bfVar7.CQ(objBV130);
                                }
                                j6.w wVarS2 = k3.k.S(wVarTS2, (p69.g) objBV130);
                                boolean zL69 = bfVar7.L(hVar);
                                Object objBV131 = bfVar7.BV();
                                if (zL69 || objBV131 == bsVar3) {
                                    objBV131 = new c32(hVar, (byte) 10);
                                    bfVar7.CQ(objBV131);
                                }
                                j6.w wVarF = k1.d.F(wVarS2, (p69.g) objBV131);
                                if (z43) {
                                    bfVar7.CD(-560102761);
                                    Object objBV132 = bfVar7.BV();
                                    if (objBV132 == bsVar3) {
                                        objBV132 = new d50.v((byte) 19);
                                        bfVar7.CQ(objBV132);
                                    }
                                    wVarTS2 = n1.x.B(wVarTS2, (p69.g) objBV132);
                                    bfVar7.Z(false);
                                } else {
                                    bfVar7.CD(-560101848);
                                    bfVar7.Z(false);
                                }
                                wVarTS2 = wVarF.TS(wVarTS2);
                                bfVar7.Z(false);
                            } else {
                                bfVar7.CD(-183233046);
                                bfVar7.Z(false);
                            }
                            final md mdVar3 = mdVar2;
                            j77.f0.C(bmVar6, bVar71, qVar2, k51.c0.M(wVarC5.TS(wVarTS2), bzVar3, false, bfVar7, 3456, 0), zXM, i9.k.G(2141619210, new p69.j() { // from class: e32.dd
                                /* JADX WARN: Code duplicated, block: B:100:0x0242  */
                                @Override // p69.j
                                public final Object invoke(Object obj106, Object obj107) {
                                    String strS3;
                                    String strS4;
                                    String strS5;
                                    j6.w wVarC3;
                                    p69.b bVar72;
                                    p69.g gVar17;
                                    p77.b bVar73;
                                    k61.cp cpVar4;
                                    h9.m mVar8 = (h9.m) obj106;
                                    int iIntValue2 = ((Integer) obj107).intValue();
                                    h9.bf bfVar8 = (h9.bf) mVar8;
                                    if (bfVar8.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                        String str8 = (String) bVar62.invoke();
                                        String str9 = str6;
                                        String str10 = str9;
                                        String str11 = str9;
                                        if (str8 != null) {
                                            str10 = str8;
                                        }
                                        md mdVar4 = mdVar3;
                                        List list4 = (str8 == null && mdVar4 == null) ? list2 : p52.b9.CF;
                                        final boolean z60 = z50;
                                        boolean zM11 = bfVar8.M(z60);
                                        final k53.f fVar7 = fVarBM;
                                        boolean zL70 = zM11 | bfVar8.L(fVar7);
                                        final k0 k0Var12 = k0Var11;
                                        boolean zN32 = zL70 | bfVar8.N(k0Var12);
                                        Object objBV133 = bfVar8.BV();
                                        h9.bs bsVar4 = h9.l.B;
                                        if (zN32 || objBV133 == bsVar4) {
                                            objBV133 = new b79.g(z60, fVar7, k0Var12, (byte) 11);
                                            bfVar8.CQ(objBV133);
                                        }
                                        final p69.b bVar74 = (p69.b) objBV133;
                                        k53.f fVar8 = fVar5;
                                        boolean zL71 = bfVar8.L(fVar8);
                                        boolean z61 = z51;
                                        boolean zM12 = zL71 | bfVar8.M(z61);
                                        p69.g gVar18 = gVar16;
                                        boolean zL72 = zM12 | bfVar8.L(gVar18);
                                        Object objBV134 = bfVar8.BV();
                                        if (zL72 || objBV134 == bsVar4) {
                                            objBV134 = new b79.g(fVar8, z61, gVar18, (byte) 12);
                                            bfVar8.CQ(objBV134);
                                        }
                                        final p69.b bVar75 = (p69.b) objBV134;
                                        g3.w wVar4 = k0Var12.N3;
                                        if (mdVar4 == null) {
                                            bfVar8.CD(-759555048);
                                            bfVar8.Z(false);
                                            strS3 = null;
                                        } else {
                                            bfVar8.CD(-759555047);
                                            strS3 = g35.f.S(mdVar4.CF, bfVar8);
                                            bfVar8.Z(false);
                                        }
                                        if (strS3 == null) {
                                            strS3 = str10;
                                        }
                                        if (mdVar4 == null) {
                                            bfVar8.CD(-759433001);
                                            bfVar8.Z(false);
                                            strS4 = null;
                                        } else {
                                            bfVar8.CD(-759433000);
                                            strS4 = g35.f.S(mdVar4.CG, bfVar8);
                                            bfVar8.Z(false);
                                        }
                                        if (strS4 == null) {
                                            strS4 = (String) p52.b2.C3(list4);
                                        }
                                        String str12 = (String) p52.b2.CF(list4);
                                        if (str12 != null) {
                                            str10 = str12;
                                        } else if (!z58) {
                                            str10 = null;
                                        }
                                        if (mdVar4 == null) {
                                            bfVar8.CD(-758888393);
                                            bfVar8.Z(false);
                                            strS5 = null;
                                        } else {
                                            bfVar8.CD(-758888392);
                                            strS5 = g35.f.S(mdVar4.CG, bfVar8);
                                            bfVar8.Z(false);
                                        }
                                        if (strS5 != null) {
                                            str11 = strS5;
                                        }
                                        int i100 = i39;
                                        int i101 = i100;
                                        h9.dq dqVar20 = dqVar17;
                                        if (i100 > 1 && (((k47.c4) qVar.getValue()).B || ((Boolean) dqVar20.getValue()).booleanValue())) {
                                            i101 = 1;
                                        }
                                        m06.d dVar3 = k0Var12.NT;
                                        boolean zBD2 = ((k61.cc) c6Var24.getValue()).BD();
                                        p69.j jVarBZ = ((Boolean) dqVar18.getValue()).booleanValue() ? d74.bm.BZ() : null;
                                        boolean z62 = false;
                                        if (((Boolean) k0Var12.QG.getValue()).booleanValue() && !k0Var12.XM()) {
                                            z62 = true;
                                        }
                                        boolean z63 = false;
                                        if (!k0Var12.RX.J() && !k0Var12.XP() && (!k0Var12.RQ() || !k0Var12.XW())) {
                                            z63 = true;
                                        }
                                        boolean zXP2 = k0Var12.XP();
                                        h9.c6 c6Var34 = c6Var17;
                                        boolean z64 = false;
                                        if (!zXP2 && !((Boolean) c6Var34.getValue()).booleanValue()) {
                                            z64 = true;
                                        }
                                        String str13 = str7;
                                        String str14 = str13;
                                        if (str13 == null || ((Boolean) dqVar20.getValue()).booleanValue()) {
                                            str14 = null;
                                        }
                                        h9.c6 c6Var35 = c6Var20;
                                        boolean zBooleanValue8 = ((Boolean) c6Var35.getValue()).booleanValue();
                                        j6.w wVarB4 = j6.s.CF;
                                        if (zBooleanValue8) {
                                            bfVar8.CD(806943250);
                                            bfVar8.Z(false);
                                            wVarC3 = wVarB4;
                                        } else {
                                            bfVar8.CD(806944389);
                                            g3.w wVar5 = k0Var12.N3;
                                            boolean zL73 = bfVar8.L(bVar74) | bfVar8.L(bVar75);
                                            Object objBV135 = bfVar8.BV();
                                            if (zL73 || objBV135 == bsVar4) {
                                                objBV135 = new e00.cv(bVar74, bVar75, (byte) 15);
                                                bfVar8.CQ(objBV135);
                                            }
                                            p69.g gVar19 = (p69.g) objBV135;
                                            boolean zL74 = bfVar8.L(bVar74) | bfVar8.L(bVar75);
                                            Object objBV136 = bfVar8.BV();
                                            if (zL74 || objBV136 == bsVar4) {
                                                objBV136 = new x7(bVar74, bVar75, (byte) 6);
                                                bfVar8.CQ(objBV136);
                                            }
                                            p69.b bVar76 = (p69.b) objBV136;
                                            boolean zL75 = bfVar8.L(bVar74) | bfVar8.L(bVar75);
                                            Object objBV137 = bfVar8.BV();
                                            if (zL75 || objBV137 == bsVar4) {
                                                objBV137 = new x7(bVar74, bVar75, (byte) 7);
                                                bfVar8.CQ(objBV137);
                                            }
                                            wVarC3 = k56.cr.C3(wVarB4, wVar5, gVar19, bVar76, (p69.b) objBV137);
                                            bfVar8.Z(false);
                                        }
                                        p69.b bVar77 = bVar63;
                                        boolean z65 = z47;
                                        if (bVar77 == null || !z65) {
                                            bVar72 = null;
                                        } else {
                                            bVar72 = bVar77;
                                            if (!k0Var12.RD()) {
                                                bVar72 = null;
                                            }
                                        }
                                        if (bVar72 == null) {
                                            bfVar8.CD(-752832202);
                                            bfVar8.Z(false);
                                            gVar17 = null;
                                        } else {
                                            bfVar8.CD(-752832201);
                                            boolean zN33 = bfVar8.N(k0Var12);
                                            Object objBV138 = bfVar8.BV();
                                            if (zN33 || objBV138 == bsVar4) {
                                                objBV138 = new e19.bd(k0Var12, (byte) 1);
                                                bfVar8.CQ(objBV138);
                                            }
                                            gVar17 = (p69.g) objBV138;
                                            bfVar8.Z(false);
                                        }
                                        p69.b bVar78 = bVar64;
                                        j6.w wVarD2 = g92.h.D(wVarB4, bVar78, bfVar8, 6);
                                        if (bVar77 == null || !z65) {
                                            bVar77 = null;
                                        }
                                        if (bVar77 == null) {
                                            bfVar8.CD(-752485188);
                                            bfVar8.Z(false);
                                            bVar73 = null;
                                        } else {
                                            bfVar8.CD(-752485187);
                                            boolean zN34 = bfVar8.N(k0Var12);
                                            Object objBV139 = bfVar8.BV();
                                            if (zN34 || objBV139 == bsVar4) {
                                                objBV139 = new e19.cs(1, k0Var12, null, "", "d046c866ce06", 0, (byte) 7);
                                                bfVar8.CQ(objBV139);
                                            }
                                            bVar73 = (p70.m) objBV139;
                                            bfVar8.Z(false);
                                        }
                                        Set set = (Set) k0Var12.QP.getValue();
                                        boolean zL76 = bfVar8.L(k0Var12);
                                        g29.n nVar3 = nVar2;
                                        boolean zL77 = zL76 | bfVar8.L(nVar3);
                                        Object objBV140 = bfVar8.BV();
                                        if (zL77 || objBV140 == bsVar4) {
                                            objBV140 = new e00.cv(nVar3, k0Var12, (byte) 16);
                                            bfVar8.CQ(objBV140);
                                        }
                                        p69.g gVar20 = (p69.g) objBV140;
                                        g3.b bVar79 = k0Var12.NM;
                                        boolean zZ9 = k0Var12.Z9();
                                        float f103 = k47.b1.B;
                                        d5.dl dlVar4 = dlVar3;
                                        j6.w wVarB5 = k61.cn.B(e4.q.B8(e4.q.BB(h01.bl.C(wVarB4, dlVar4, bfVar8, 6), 0.0f, 0.0f, g4.G, 0.0f, 11), 0.0f, 8.0f, 1), rdVar4.C);
                                        boolean z66 = z44;
                                        if (z66 && !k0Var12.XM() && (cpVar4 = cpVar3) != null) {
                                            wVarB4 = k61.cn.B(wVarB4, cpVar4);
                                        }
                                        j6.w wVarH2 = e4.dn.H(wVarB5.TS(wVarB4), 1.0f);
                                        p69.g gVar21 = (p69.g) bVar73;
                                        boolean zL78 = bfVar8.L(bVar74) | bfVar8.L(bVar75) | bfVar8.N(k0Var12);
                                        final j77.b7 b7Var6 = b7Var5;
                                        boolean zL79 = zL78 | bfVar8.L(b7Var6);
                                        final ks ksVar6 = ksVar5;
                                        boolean zL80 = zL79 | bfVar8.L(ksVar6);
                                        final h9.c6 c6Var36 = c6Var19;
                                        boolean zL81 = bfVar8.L(c6Var36) | zL80;
                                        final h9.c6 c6Var37 = c6Var23;
                                        boolean zL82 = zL81 | bfVar8.L(c6Var37) | bfVar8.M(z60) | bfVar8.L(fVar7);
                                        final p69.b bVar80 = bVar65;
                                        boolean zL83 = zL82 | bfVar8.L(bVar80);
                                        final h9.dq dqVar21 = dqVar16;
                                        boolean zL84 = zL83 | bfVar8.L(dqVar21);
                                        final h9.dq dqVar22 = dqVar14;
                                        boolean zL85 = zL84 | bfVar8.L(dqVar22);
                                        final boolean[] zArr4 = zArr3;
                                        boolean zN35 = zL85 | bfVar8.N(zArr4);
                                        final p90.b8 b8Var4 = b8Var3;
                                        boolean zN36 = zN35 | bfVar8.N(b8Var4);
                                        Object objBV141 = bfVar8.BV();
                                        if (zN36 || objBV141 == bsVar4) {
                                            objBV141 = new p69.b() { // from class: e32.dp
                                                /* JADX WARN: Code duplicated, block: B:18:0x006f  */
                                                @Override // p69.b
                                                public final Object invoke() {
                                                    k53.c cVar11;
                                                    if (!((k53.c) bVar74.invoke()).G() && ((cVar11 = (k53.c) bVar75.invoke()) == null || !cVar11.G())) {
                                                        k0 k0Var13 = k0Var12;
                                                        if (k0Var13.XM()) {
                                                            b7Var6.B();
                                                        } else {
                                                            ks ksVar7 = ksVar6;
                                                            h9.c6 c6Var38 = c6Var36;
                                                            h9.c6 c6Var39 = c6Var37;
                                                            if (!ft.D(k0Var13, ksVar7, c6Var38, c6Var39)) {
                                                                h9.dq dqVar23 = dqVar21;
                                                                if (((k47.bv) dqVar23.getValue()) == k47.bv.CG && !((rr) dqVar22.getValue()).C && !k0Var13.W3() && ft.V(k0Var13, c6Var39)) {
                                                                    boolean[] zArr5 = zArr4;
                                                                    if (!zArr5[0]) {
                                                                        zArr5[0] = true;
                                                                        p90.b9.BF(k0Var13.CF, null, 0, new d98.rr(k0Var13, (byte) 9), 3);
                                                                        p90.b9.BF(b8Var4, null, 0, new c72.c9(zArr5, dqVar23, (p58.f) null, (byte) 20), 3);
                                                                    }
                                                                }
                                                            } else if (p79.b5.BP(p79.x.FG(k0Var13.N3.G().CH), "/")) {
                                                                r4 r4Var = (r4) k0Var13.RG.getValue();
                                                                e00.h5 h5Var = new e00.h5(k0Var13, (byte) 29);
                                                                boolean z67 = z60;
                                                                k53.f fVar9 = fVar7;
                                                                if (k7.B3(z67, fVar9, r4Var, h5Var).isEmpty()) {
                                                                    bVar80.invoke();
                                                                } else {
                                                                    fVar9.B();
                                                                }
                                                            } else {
                                                                bVar80.invoke();
                                                            }
                                                        }
                                                    }
                                                    return p51.b2.B;
                                                }
                                            };
                                            bfVar8.CQ(objBV141);
                                        }
                                        p69.b bVar81 = (p69.b) objBV141;
                                        boolean zM13 = bfVar8.M(z60) | bfVar8.L(c6Var35) | bfVar8.L(fVar7) | bfVar8.N(k0Var12);
                                        p69.b bVar82 = bVar66;
                                        boolean zL86 = zM13 | bfVar8.L(bVar82);
                                        p69.b bVar83 = bVar67;
                                        boolean zL87 = zL86 | bfVar8.L(bVar83);
                                        p69.b bVar84 = bVar68;
                                        boolean zL88 = zL87 | bfVar8.L(bVar84);
                                        p69.b bVar85 = bVar69;
                                        boolean zL89 = zL88 | bfVar8.L(bVar85);
                                        Object objBV142 = bfVar8.BV();
                                        if (zL89 || objBV142 == bsVar4) {
                                            objBV142 = new ff(z60, fVar7, k0Var12, bVar82, bVar83, c6Var35, bVar84, bVar85);
                                            bfVar8.CQ(objBV142);
                                        }
                                        p69.g gVar22 = (p69.g) objBV142;
                                        boolean zN37 = bfVar8.N(k0Var12);
                                        Object objBV143 = bfVar8.BV();
                                        if (zN37 || objBV143 == bsVar4) {
                                            objBV143 = new sj(k0Var12, (byte) 11);
                                            bfVar8.CQ(objBV143);
                                        }
                                        p69.b bVar86 = (p69.b) objBV143;
                                        boolean zN38 = bfVar8.N(k0Var12) | bfVar8.L(bVar78);
                                        Object objBV144 = bfVar8.BV();
                                        if (zN38 || objBV144 == bsVar4) {
                                            objBV144 = new sj(k0Var12, bVar78);
                                            bfVar8.CQ(objBV144);
                                        }
                                        p69.b bVar87 = (p69.b) objBV144;
                                        boolean zL90 = bfVar8.L(c6Var34);
                                        p69.g gVar23 = gVar13;
                                        boolean zL91 = zL90 | bfVar8.L(gVar23);
                                        Object objBV145 = bfVar8.BV();
                                        h9.c6 c6Var38 = c6Var25;
                                        if (zL91 || objBV145 == bsVar4) {
                                            objBV145 = new d2.c3((Object) gVar23, (Object) c6Var38, (Object) c6Var21, (Object) c6Var34, (byte) 23);
                                            bfVar8.CQ(objBV145);
                                        }
                                        p69.g gVar24 = (p69.g) objBV145;
                                        p69.b bVar88 = bVar61;
                                        boolean zL92 = bfVar8.L(bVar88) | bfVar8.L(c6Var34);
                                        Object objBV146 = bfVar8.BV();
                                        if (zL92 || objBV146 == bsVar4) {
                                            objBV146 = new e19.bf(bVar88, c6Var38, c6Var34, (byte) 11);
                                            bfVar8.CQ(objBV146);
                                        }
                                        p69.b bVar89 = (p69.b) objBV146;
                                        boolean zN39 = bfVar8.N(k0Var12);
                                        k1.b2 b2Var7 = b2Var5;
                                        boolean zL93 = zN39 | bfVar8.L(b2Var7);
                                        Object objBV147 = bfVar8.BV();
                                        if (zL93 || objBV147 == bsVar4) {
                                            objBV147 = new e27.c(k0Var12, b2Var7, (byte) 8);
                                            bfVar8.CQ(objBV147);
                                        }
                                        p69.b bVar90 = (p69.b) objBV147;
                                        boolean zN40 = bfVar8.N(k0Var12);
                                        Object objBV148 = bfVar8.BV();
                                        if (zN40 || objBV148 == bsVar4) {
                                            objBV148 = new sj(k0Var12, (byte) 10);
                                            bfVar8.CQ(objBV148);
                                        }
                                        g4.J(wVar4, strS3, gVar17, gVar21, bVar81, b2Var7, z46, wVarH2, gVar22, wVarC3, bVar86, bVar78, set, gVar20, wVarD2, bVar87, bVar79, zZ9, str11, gVar12, gVar24, zBooleanValue6, bVar60, bVar89, z66, null, null, i101, strS4, str10, z64, c8Var, str14, gVar14, bVar90, dlVar4, gVar15, bgVar4, l2Var2, dVar3, zBD2, (p69.b) objBV148, jVarBZ, 0, z62, z63, bfVar8, 0, 0, 0, 0, 0, 100663296, 4096);
                                    } else {
                                        bfVar8.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar7), bfVar7, 197120, 0);
                            if (((Boolean) dqVar19.getValue()).booleanValue()) {
                                bfVar7.CD(-171328829);
                                final boolean z60 = z43;
                                final j77.bm bmVar8 = bmVar7;
                                h9.j.C(b0Var2.B(fgVar), i9.k.G(489269211, new p69.j() { // from class: e32.df
                                    @Override // p69.j
                                    public final Object invoke(Object obj106, Object obj107) {
                                        h9.m mVar8 = (h9.m) obj106;
                                        int iIntValue2 = ((Integer) obj107).intValue();
                                        h9.bf bfVar8 = (h9.bf) mVar8;
                                        if (bfVar8.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                            boolean z61 = z60;
                                            p69.b bVar72 = z61 ? bVar70 : null;
                                            boolean z62 = false;
                                            if (z48 && ((Boolean) c6Var30.getValue()).booleanValue()) {
                                                z62 = true;
                                            }
                                            e4.b3 b3Var2 = e4.b3.B;
                                            j6.w wVarB4 = j6.s.CF;
                                            j6.w wVarC = b3Var2.C(wVarB4);
                                            h9.dq dqVar20 = jVarC;
                                            boolean zL70 = bfVar8.L(dqVar20);
                                            Object objBV133 = bfVar8.BV();
                                            h9.bs bsVar4 = h9.l.B;
                                            if (zL70 || objBV133 == bsVar4) {
                                                objBV133 = new d52.cb(dqVar20, (byte) 10);
                                                bfVar8.CQ(objBV133);
                                            }
                                            j6.w wVarS3 = k3.k.S(wVarC, (p69.g) objBV133);
                                            if (z61) {
                                                bfVar8.CD(2036292803);
                                            } else {
                                                bfVar8.CD(2036293554);
                                                Object objBV134 = bfVar8.BV();
                                                if (objBV134 == bsVar4) {
                                                    objBV134 = new e29.v((byte) 15);
                                                    bfVar8.CQ(objBV134);
                                                }
                                                wVarB4 = n1.x.B(wVarB4, (p69.g) objBV134);
                                            }
                                            bfVar8.Z(false);
                                            j6.w wVarB5 = k61.cn.B(j77.f0.R(k0.l.D(wVarS3.TS(wVarB4), f3.n.B), bmVar8, null, 16), rdVar4.D);
                                            Object objBV135 = bfVar8.BV();
                                            if (objBV135 == bsVar4) {
                                                objBV135 = new e12.d(c6Var31, (byte) 12);
                                                bfVar8.CQ(objBV135);
                                            }
                                            d72.nt.B2(bVar72, f102, wVarB5, z62, (p69.g) objBV135, bfVar8, 24576);
                                        } else {
                                            bfVar8.C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, bfVar7), bfVar7, 48);
                                bfVar7.Z(false);
                            } else {
                                bfVar7.CD(-170314974);
                                bfVar7.Z(false);
                            }
                            bfVar7.Z(true);
                            bfVar7.Z(true);
                            return b2Var6;
                        }
                    }, bfVar);
                    i9.d dVarG5 = i9.k.G(-2039654580, new x4(kpVar2, this.CG, this.KN, this.MG, wVarQ2, nVarG, this.L0, this.KL, this.MH, this.KH, b2Var, this.K9, cpVar, c6Var13), bfVar);
                    final p69.k kVar8 = this.KL;
                    final q9 q9Var2 = this.KV;
                    final p69.g gVar10 = this.MJ;
                    final p69.k kVar9 = this.MK;
                    final boolean z39 = this.ML;
                    final l8 l8Var = this.MG;
                    final p69.j jVar15 = jVar9;
                    final boolean z40 = z18;
                    final c cVar11 = cVar;
                    final j6.w wVar3 = wVarQ;
                    i9.d dVarG6 = i9.k.G(1290987875, new p69.k() { // from class: e32.f4
                        /* JADX WARN: Code duplicated, block: B:50:0x0126  */
                        /* JADX WARN: Code duplicated, block: B:58:0x0137  */
                        @Override // p69.k
                        public final Object invoke(Object obj103, Object obj104, Object obj105) {
                            boolean z41;
                            final boolean z42;
                            final rd rdVar4 = rdVar3;
                            List list2 = rdVar4.F;
                            final k47.ds dsVar = (k47.ds) obj103;
                            h9.m mVar6 = (h9.m) obj104;
                            int iIntValue = ((Integer) obj105).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((h9.bf) mVar6).L(dsVar) ? 4 : 2;
                            }
                            h9.bf bfVar7 = (h9.bf) mVar6;
                            if (bfVar7.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                                final h9.c6 c6Var17 = c6Var15;
                                boolean zBooleanValue4 = ((Boolean) c6Var17.getValue()).booleanValue();
                                final int i39 = size;
                                boolean z43 = false;
                                if (zBooleanValue4 && i39 > 0) {
                                    z43 = true;
                                }
                                final d3.bw bwVarL = bm.L(z43, bfVar7);
                                final p69.j jVar16 = jVar15;
                                final d3.bw bwVarL2 = bm.L(jVar16 != null, bfVar7);
                                boolean z44 = z40;
                                final d3.bw bwVarL3 = bm.L(z44, bfVar7);
                                final c cVar12 = cVar11;
                                final d3.bw bwVarL4 = bm.L(cVar12 != null, bfVar7);
                                Object objBV108 = bfVar7.BV();
                                h9.bs bsVar3 = h9.l.B;
                                if (objBV108 == bsVar3) {
                                    objBV108 = ss.R(bfVar7);
                                }
                                final k61.cp cpVar3 = (k61.cp) objBV108;
                                Object objBV109 = bfVar7.BV();
                                if (objBV109 == bsVar3) {
                                    objBV109 = ss.R(bfVar7);
                                }
                                final k61.cp cpVar4 = (k61.cp) objBV109;
                                p69.b bVarC1 = k51.l.C1(bfVar7);
                                boolean zL59 = bfVar7.L(bVarC1);
                                Object objBV110 = bfVar7.BV();
                                if (zL59 || objBV110 == bsVar3) {
                                    objBV110 = new c13.g(bVarC1, (byte) 18);
                                    bfVar7.CQ(objBV110);
                                }
                                final p69.b bVar55 = (p69.b) objBV110;
                                final h9.c6 c6Var18 = c6VarBS4;
                                k28.b.G(z44, cpVar3, list2, (k61.cc) c6Var18.getValue(), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423db, bfVar7), bVar55, bfVar7, 64, 0);
                                p69.k kVar10 = kVar8;
                                k28.b.G(kVar10 != null, cpVar, list2, (k61.cc) c6Var18.getValue(), null, bVar55, bfVar7, 64, 16);
                                Object objBV111 = bfVar7.BV();
                                if (objBV111 == bsVar3) {
                                    objBV111 = h0.ct.M(0, bfVar7);
                                }
                                final h9.cf cfVar2 = (h9.cf) objBV111;
                                boolean z45 = (iIntValue & 14) == 4;
                                Object objBV112 = bfVar7.BV();
                                j6.s sVar4 = j6.s.CF;
                                if (z45 || objBV112 == bsVar3) {
                                    objBV112 = m1.x.P(sVar4, new g06.l(k47.b1.B, dsVar, new d37.jj(cfVar2, (byte) 5), (byte) 2));
                                    bfVar7.CQ(objBV112);
                                }
                                final j6.w wVar4 = (j6.w) objBV112;
                                if (!bm.K(bwVarL)) {
                                    z41 = bm.K(bwVarL2);
                                }
                                final boolean z46 = zH;
                                if (z46 && !z44 && cVar12 == null) {
                                    z42 = false;
                                    if (kVar10 != null && z41) {
                                        z42 = true;
                                    }
                                } else {
                                    z42 = true;
                                }
                                bfVar7.C8(-606110002, Boolean.valueOf(z42));
                                d5.dl dlVarB0 = d5.t.B0(0, bfVar7, 0, 1);
                                bfVar7.Z(false);
                                boolean zL60 = bfVar7.L(dlVarB0);
                                Object objBV113 = bfVar7.BV();
                                if (zL60 || objBV113 == bsVar3) {
                                    float f102 = k47.b1.B;
                                    objBV113 = d5.t.V(k56.mb.C(sVar4, dlVarB0, 16.0f, 4), dlVarB0, false, null, false, 14);
                                    bfVar7.CQ(objBV113);
                                }
                                j6.w wVarQ3 = (j6.w) objBV113;
                                j6.l lVar = j6.c.JZ;
                                if (!z42) {
                                    wVarQ3 = d5.t.Q(sVar4, e0.ds.CG);
                                }
                                g51.h.B(bfVar7, wVar3.TS(wVarQ3), e4.dc.B(e4.q.B, lVar, bfVar7, 48));
                                k67.q qVar = qVarF3;
                                boolean z47 = !((k47.c4) qVar.getValue()).B;
                                d2.cc ccVarB = ((k47.c4) qVar.getValue()).B();
                                d2.cd cdVarC = ((k47.c4) qVar.getValue()).C();
                                final q9 q9Var3 = q9Var2;
                                final p69.g gVar11 = gVar10;
                                final m4.dh dhVar3 = dhVar2;
                                final h9.dq dqVar14 = dqVar11;
                                final h9.cf cfVar3 = cfVar;
                                final p69.k kVar11 = kVar9;
                                final boolean z48 = z39;
                                final l8 l8Var2 = l8Var;
                                final k47.c0 c0Var6 = c0Var3;
                                final boolean z49 = z41;
                                d2.r.N(e4.dh.B, z47, null, ccVarB, cdVarC, "toolbar strip items", i9.k.G(-698890593, new p69.k() { // from class: e32.d6
                                    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
                                    @Override // p69.k
                                    public final Object invoke(Object obj106, Object obj107, Object obj108) {
                                        j6.w wVar5;
                                        p69.g gVar12;
                                        m4.dh dhVar4;
                                        h9.m mVar7 = (h9.m) obj107;
                                        int iIntValue2 = ((Integer) obj108).intValue();
                                        h9.bf bfVar8 = (h9.bf) mVar7;
                                        if (bfVar8.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                                            j6.l lVar2 = j6.c.JZ;
                                            e4.k kVar12 = e4.q.B;
                                            e4.df dfVarB = e4.dc.B(kVar12, lVar2, bfVar8, 48);
                                            j6.s sVar5 = j6.s.CF;
                                            g51.h.B(bfVar8, sVar5, dfVarB);
                                            boolean z50 = z46;
                                            d3.bw bwVar = bwVarL4;
                                            d3.bw bwVar2 = bwVarL3;
                                            if (z50 || z49 || !z42) {
                                                wVar5 = sVar5;
                                            } else if (bm.K(bwVar)) {
                                                wVar5 = wVar4;
                                            } else {
                                                boolean zK = bm.K(bwVar2);
                                                k47.ds dsVar2 = dsVar;
                                                wVar5 = zK ? dsVar2.D : dsVar2.C;
                                            }
                                            g51.h.B(bfVar8, wVar5, e4.dc.B(kVar12, lVar2, bfVar8, 48));
                                            h9.c6 c6Var19 = c6Var17;
                                            int i100 = ((Boolean) c6Var19.getValue()).booleanValue() ? i39 : 0;
                                            boolean zBooleanValue5 = ((Boolean) c6Var19.getValue()).booleanValue();
                                            h9.bs bsVar4 = h9.l.B;
                                            if (zBooleanValue5) {
                                                h9.dq dqVar15 = dqVar14;
                                                if (!((Boolean) dqVar15.getValue()).booleanValue() || (dhVar4 = dhVar3) == null) {
                                                    bfVar8.CD(487062823);
                                                    bfVar8.Z(false);
                                                    gVar12 = null;
                                                } else {
                                                    bfVar8.CD(486470940);
                                                    boolean zL61 = bfVar8.L(dqVar15);
                                                    h9.cf cfVar4 = cfVar3;
                                                    boolean zL62 = bfVar8.L(dhVar4) | zL61 | bfVar8.L(cfVar4);
                                                    Object objBV114 = bfVar8.BV();
                                                    if (zL62 || objBV114 == bsVar4) {
                                                        objBV114 = new d2.c3((Object) dhVar4, (Object) c6Var19, dqVar15, (h9.c6) cfVar4, (byte) 22);
                                                        bfVar8.CQ(objBV114);
                                                    }
                                                    gVar12 = (p69.g) objBV114;
                                                    bfVar8.Z(false);
                                                }
                                            } else {
                                                bfVar8.CD(487062823);
                                                bfVar8.Z(false);
                                                gVar12 = null;
                                            }
                                            bm.J(i100, bwVarL, gVar12, jVar16, bwVarL2, kVar11, z48, z50, l8Var2, k26.b4.B6(c0Var6), bfVar8, 6, 0);
                                            bfVar8.Z(true);
                                            Object objBV115 = bfVar8.BV();
                                            if (objBV115 == bsVar4) {
                                                objBV115 = new bn1(cfVar2, (byte) 9);
                                                bfVar8.CQ(objBV115);
                                            }
                                            p69.g gVar13 = (p69.g) objBV115;
                                            k61.cp cpVar5 = cpVar4;
                                            j6.w wVarB3 = k61.cn.B(sVar5, cpVar5);
                                            h9.c6 c6Var20 = c6Var18;
                                            boolean zL63 = bfVar8.L(c6Var20) | bfVar8.N(cpVar5);
                                            p69.b bVar56 = bVar55;
                                            boolean zL64 = zL63 | bfVar8.L(bVar56);
                                            rd rdVar5 = rdVar4;
                                            boolean zN28 = bfVar8.N(rdVar5) | zL64;
                                            Object objBV116 = bfVar8.BV();
                                            if (zN28 || objBV116 == bsVar4) {
                                                objBV116 = new b66((Object) cpVar5, (Object) bVar56, (Object) rdVar5, c6Var20, (byte) 13);
                                                bfVar8.CQ(objBV116);
                                            }
                                            bm.D(bwVar, cVar12, gVar13, wVarB3, (p69.b) objBV116, bfVar8, 3078);
                                            bm.H(bwVar2, q9Var3, gVar11, k61.cn.B(sVar5, cpVar3), bfVar8, 6);
                                            bfVar8.Z(true);
                                        } else {
                                            bfVar8.C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, bfVar7), bfVar7, 1769478, 2);
                                bfVar7.Z(true);
                            } else {
                                bfVar7.C4();
                            }
                            return p51.b2.B;
                        }
                    }, bfVar);
                    final p69.j jVar16 = this.MM;
                    final p69.j jVar17 = this.MN;
                    final p69.j jVar18 = this.MP;
                    final p69.b bVar55 = this.MQ;
                    final k0 k0Var11 = this.CG;
                    final l8 l8Var2 = this.MG;
                    final boolean z41 = this.MR;
                    final p69.k kVar10 = this.MS;
                    final l2 l2Var2 = this.MD;
                    final j6.w wVar4 = wVarQ2;
                    final j6.w wVar5 = wVarB;
                    final j6.w wVar6 = wVarB2;
                    i9.d dVarG7 = i9.k.G(1190448078, new p69.j() { // from class: e32.f5
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // p69.j
                        public final Object invoke(Object obj103, Object obj104) {
                            i9.d dVarG8;
                            i9.d dVarG9;
                            i9.d dVarG10;
                            i9.d dVarG11;
                            p77.b bVar56;
                            h9.m mVar6 = (h9.m) obj103;
                            int iIntValue = ((Integer) obj104).intValue();
                            h9.bf bfVar7 = (h9.bf) mVar6;
                            if (bfVar7.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                                e42.h hVar = hVarC6;
                                boolean zEquals = hVar.B().equals(e42.f.CH);
                                boolean z42 = bfVar7.Q(k47.bt.B) != k47.bs.CP;
                                h9.dq dqVar14 = dqVar9;
                                boolean z43 = false;
                                if (((Boolean) dqVar14.getValue()).booleanValue() && !zEquals) {
                                    z43 = true;
                                }
                                kpVar4.B(z43, bfVar7, 64);
                                k47.bv bvVar = (k47.bv) dqVar8.getValue();
                                boolean zBooleanValue4 = ((Boolean) dqVar14.getValue()).booleanValue();
                                final j6.w wVar7 = wVar4;
                                j6.w wVar8 = wVar7;
                                if (!zEquals) {
                                    wVar8 = wVar5;
                                }
                                String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425e2, bfVar7);
                                if (!hVar.B().equals(e42.d.CH)) {
                                    strS3 = null;
                                }
                                l7 l7Var2 = l7Var;
                                final byte b103 = 0;
                                if (zEquals) {
                                    bfVar7.CD(1095003689);
                                    dVarG8 = i9.k.G(-192682139, new d98.q8(l7Var2, c6Var3, (byte) 13), bfVar7);
                                    bfVar7.Z(false);
                                } else {
                                    bfVar7.CD(1095483104);
                                    bfVar7.Z(false);
                                    dVarG8 = null;
                                }
                                p69.j jVar19 = jVar16;
                                k0 k0Var12 = k0Var11;
                                if (jVar19 == null || k0Var12.Z4()) {
                                    jVar19 = null;
                                }
                                boolean z44 = z41;
                                if (jVar19 == null) {
                                    bfVar7.CD(1096798247);
                                    bfVar7.Z(false);
                                    dVarG9 = null;
                                } else {
                                    bfVar7.CD(1096798248);
                                    dVarG9 = i9.k.G(1238251445, new d50.cw(z44, (Object) wVar6, (Object) wVar7, (Object) jVar19, (byte) 7), bfVar7);
                                    bfVar7.Z(false);
                                }
                                final p69.j jVar20 = jVar17;
                                if (jVar20 == null) {
                                    bfVar7.CD(1097094576);
                                    bfVar7.Z(false);
                                    dVarG10 = null;
                                } else {
                                    bfVar7.CD(1097094577);
                                    dVarG10 = i9.k.G(735582486, new p69.j() { // from class: e32.d7
                                        @Override // p69.j
                                        public final Object invoke(Object obj105, Object obj106) {
                                            byte b104 = b103;
                                            p51.b2 b2Var5 = p51.b2.B;
                                            p69.j jVar21 = jVar20;
                                            j6.w wVar9 = wVar7;
                                            h9.m mVar7 = (h9.m) obj105;
                                            int iIntValue2 = ((Integer) obj106).intValue();
                                            switch (b104) {
                                                case 0:
                                                    h9.bf bfVar8 = (h9.bf) mVar7;
                                                    if (!bfVar8.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                                        bfVar8.C4();
                                                    } else {
                                                        jVar21.invoke(bfVar8, d37.b5.L(j6.c.CF, false, bfVar8, wVar9, 0));
                                                        bfVar8.Z(true);
                                                    }
                                                    break;
                                                default:
                                                    h9.bf bfVar9 = (h9.bf) mVar7;
                                                    if (!bfVar9.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                                        bfVar9.C4();
                                                    } else {
                                                        jVar21.invoke(bfVar9, d37.b5.L(j6.c.CF, false, bfVar9, wVar9, 0));
                                                        bfVar9.Z(true);
                                                    }
                                                    break;
                                            }
                                            return b2Var5;
                                        }
                                    }, bfVar7);
                                    bfVar7.Z(false);
                                }
                                final p69.j jVar21 = jVar18;
                                if (jVar21 == null) {
                                    bfVar7.CD(1097217584);
                                    bfVar7.Z(false);
                                    dVarG11 = null;
                                } else {
                                    bfVar7.CD(1097217585);
                                    final byte b104 = 1;
                                    dVarG11 = i9.k.G(-352275153, new p69.j() { // from class: e32.d7
                                        @Override // p69.j
                                        public final Object invoke(Object obj105, Object obj106) {
                                            byte b105 = b104;
                                            p51.b2 b2Var5 = p51.b2.B;
                                            p69.j jVar22 = jVar21;
                                            j6.w wVar9 = wVar7;
                                            h9.m mVar7 = (h9.m) obj105;
                                            int iIntValue2 = ((Integer) obj106).intValue();
                                            switch (b105) {
                                                case 0:
                                                    h9.bf bfVar8 = (h9.bf) mVar7;
                                                    if (!bfVar8.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                                        bfVar8.C4();
                                                    } else {
                                                        jVar22.invoke(bfVar8, d37.b5.L(j6.c.CF, false, bfVar8, wVar9, 0));
                                                        bfVar8.Z(true);
                                                    }
                                                    break;
                                                default:
                                                    h9.bf bfVar9 = (h9.bf) mVar7;
                                                    if (!bfVar9.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                                        bfVar9.C4();
                                                    } else {
                                                        jVar22.invoke(bfVar9, d37.b5.L(j6.c.CF, false, bfVar9, wVar9, 0));
                                                        bfVar9.Z(true);
                                                    }
                                                    break;
                                            }
                                            return b2Var5;
                                        }
                                    }, bfVar7);
                                    bfVar7.Z(false);
                                }
                                h9.bs bsVar3 = h9.l.B;
                                if (!z42 || zB || ((k61.cc) c6VarBS4.getValue()).BD() || !((Boolean) bVar55.invoke()).booleanValue()) {
                                    bfVar7.CD(1097453711);
                                    bfVar7.Z(false);
                                    bVar56 = null;
                                } else {
                                    bfVar7.CD(1097426494);
                                    boolean zN28 = bfVar7.N(k0Var12);
                                    Object objBV108 = bfVar7.BV();
                                    if (zN28 || objBV108 == bsVar3) {
                                        objBV108 = new dj9(0, k0Var12, null, "", "8008af7d7f49", 0, (byte) 26);
                                        bfVar7.CQ(objBV108);
                                    }
                                    bVar56 = (p70.m) objBV108;
                                    bfVar7.Z(false);
                                }
                                i9.d dVarG12 = i9.k.G(1803313763, new e19.dz((Object) wVar7, (Object) dVarG2, (Object) l2Var2, (Object) k0Var12, (byte) 4), bfVar7);
                                i9.d dVarG13 = i9.k.G(-539344412, new d8(wVar7, dVarG3, (byte) 0), bfVar7);
                                p69.b bVar57 = (p69.b) bVar56;
                                boolean zN29 = bfVar7.N(k0Var12) | bfVar7.L(hVar);
                                h9.c6 c6Var17 = c6VarBS2;
                                boolean zL59 = zN29 | bfVar7.L(c6Var17);
                                k1.p pVar3 = pVar;
                                boolean zN30 = zL59 | bfVar7.N(pVar3) | bfVar7.N(l7Var2);
                                h9.c6 c6Var18 = c6VarBS3;
                                boolean zL60 = zN30 | bfVar7.L(c6Var18);
                                Object objBV109 = bfVar7.BV();
                                if (zL60 || objBV109 == bsVar3) {
                                    objBV109 = new c68.bm(k0Var12, hVar, pVar3, l7Var2, c6Var17, c6Var18, (byte) 15);
                                    bfVar7.CQ(objBV109);
                                }
                                g4.C(bvVar, l8Var2, zBooleanValue4, wVar8, dVarG12, dVarG13, dVarG9, z44, dVarG10, dVarG11, bVar57, (p69.b) objBV109, dVarG8, strS3, kVar10, bfVar7, 221184, 0);
                            } else {
                                bfVar7.C4();
                            }
                            return p51.b2.B;
                        }
                    }, bfVar);
                    boolean zN28 = bfVar.N(k0Var);
                    Object objBV108 = bfVar.BV();
                    if (zN28) {
                        sj sjVar5 = new sj(k0Var, (byte) 16);
                        bfVar.CQ(sjVar5);
                        obj26 = sjVar5;
                    } else {
                        obj26 = objBV108;
                        if (objBV108 == bsVar) {
                            sj sjVar6 = new sj(k0Var, (byte) 16);
                            bfVar.CQ(sjVar6);
                            obj26 = sjVar6;
                        }
                    }
                    p69.b bVar56 = (p69.b) obj26;
                    i9.d dVarG8 = i9.k.G(-176042043, new d44.cv(this.CG, b2Var3, rdVar3, this.MT, c6VarBS12, mVar5, nVarG), bfVar);
                    boolean zN29 = bfVar.N(k0Var) | bfVar.N(jVar4);
                    Object objBV109 = bfVar.BV();
                    Object obj103 = objBV109;
                    if (zN29 || objBV109 == bsVar) {
                        bn5 bn5Var3 = new bn5(k0Var, jVar4, null, (byte) 9);
                        bfVar.CQ(bn5Var3);
                        obj103 = bn5Var3;
                    }
                    p69.j jVar19 = (p69.j) obj103;
                    boolean zL59 = bfVar.L(dqVar3);
                    Object objBV110 = bfVar.BV();
                    Object obj104 = objBV110;
                    if (zL59 || objBV110 == bsVar) {
                        d54.cd cdVar3 = new d54.cd(dqVar3, (byte) 25);
                        bfVar.CQ(cdVar3);
                        obj104 = cdVar3;
                    }
                    p69.b bVar57 = (p69.b) obj104;
                    boolean zL60 = bfVar.L(c6VarBS7) | bfVar.L(c6VarBS5) | bfVar.N(k0Var) | bfVar.L(c6VarBS6);
                    Object objBV111 = bfVar.BV();
                    Object obj105 = objBV111;
                    if (zL60 || objBV111 == bsVar) {
                        final byte b103 = 1;
                        p69.b bVar58 = new p69.b() { // from class: e32.dr
                            @Override // p69.b
                            public final Object invoke() {
                                boolean zB5;
                                byte b104 = b103;
                                h9.c6 c6Var17 = c6VarBS6;
                                h9.c6 c6Var18 = c6VarBS5;
                                h9.c6 c6Var19 = c6VarBS7;
                                k0 k0Var12 = k0Var;
                                switch (b104) {
                                    case 0:
                                        zB5 = k0Var12.P0.B5(ft.F(k0Var12, c6Var19, c6Var18, c6Var17), ((Boolean) c6Var17.getValue()).booleanValue());
                                        break;
                                    case 1:
                                        zB5 = ft.F(k0Var12, c6Var19, c6Var18, c6Var17);
                                        break;
                                    default:
                                        c63.d dVar3 = k0Var12.P0;
                                        boolean z210 = false;
                                        if (dVar3.B5(ft.F(k0Var12, c6Var19, c6Var18, c6Var17), ((Boolean) c6Var17.getValue()).booleanValue())) {
                                            g21.k kVar11 = ((k3) dVar3.CG).B;
                                            k2.C.getClass();
                                            if (g21.p.N(kVar11, k2.M())) {
                                                z210 = true;
                                            }
                                        }
                                        return Boolean.valueOf(z210);
                                }
                                return Boolean.valueOf(zB5);
                            }
                        };
                        bfVar.CQ(bVar58);
                        obj105 = bVar58;
                    }
                    p69.b bVar59 = (p69.b) obj105;
                    boolean zN30 = bfVar.N(k0Var);
                    Object objBV112 = bfVar.BV();
                    Object obj106 = objBV112;
                    if (zN30 || objBV112 == bsVar) {
                        sj sjVar7 = new sj(k0Var, (byte) 17);
                        bfVar.CQ(sjVar7);
                        obj106 = sjVar7;
                    }
                    p69.b bVar60 = (p69.b) obj106;
                    boolean zN31 = bfVar.N(k0Var) | bfVar.L(c6VarBS6) | bfVar.L(ksVar) | bfVar.L(c6VarBS5) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS8);
                    Object objBV113 = bfVar.BV();
                    Object obj107 = objBV113;
                    if (zN31 || objBV113 == bsVar) {
                        dx dxVar = new dx(this.CG, c6VarBS6, this.CH, c6VarBS5, c6VarBS7, c6VarBS8);
                        bfVar.CQ(dxVar);
                        obj107 = dxVar;
                    }
                    p69.b bVar61 = (p69.b) obj107;
                    boolean zN32 = bfVar.N(k0Var) | bfVar.L(c6VarBS7) | bfVar.L(c6VarBS5) | bfVar.L(c6VarBS6);
                    Object objBV114 = bfVar.BV();
                    Object obj108 = objBV114;
                    if (zN32 || objBV114 == bsVar) {
                        final byte b104 = 2;
                        p69.b bVar62 = new p69.b() { // from class: e32.dr
                            @Override // p69.b
                            public final Object invoke() {
                                boolean zB5;
                                byte b105 = b104;
                                h9.c6 c6Var17 = c6VarBS6;
                                h9.c6 c6Var18 = c6VarBS5;
                                h9.c6 c6Var19 = c6VarBS7;
                                k0 k0Var12 = k0Var;
                                switch (b105) {
                                    case 0:
                                        zB5 = k0Var12.P0.B5(ft.F(k0Var12, c6Var19, c6Var18, c6Var17), ((Boolean) c6Var17.getValue()).booleanValue());
                                        break;
                                    case 1:
                                        zB5 = ft.F(k0Var12, c6Var19, c6Var18, c6Var17);
                                        break;
                                    default:
                                        c63.d dVar3 = k0Var12.P0;
                                        boolean z210 = false;
                                        if (dVar3.B5(ft.F(k0Var12, c6Var19, c6Var18, c6Var17), ((Boolean) c6Var17.getValue()).booleanValue())) {
                                            g21.k kVar11 = ((k3) dVar3.CG).B;
                                            k2.C.getClass();
                                            if (g21.p.N(kVar11, k2.M())) {
                                                z210 = true;
                                            }
                                        }
                                        return Boolean.valueOf(z210);
                                }
                                return Boolean.valueOf(zB5);
                            }
                        };
                        bfVar.CQ(bVar62);
                        obj108 = bVar62;
                    }
                    p69.b bVar63 = (p69.b) obj108;
                    boolean zN33 = bfVar.N(bfVarB2) | bfVar.L(bmVar) | bfVar.N(k0Var) | bfVar.L(dqVar10) | bfVar.J(c0Var5.ordinal());
                    Object objBV115 = bfVar.BV();
                    Object obj109 = objBV115;
                    if (zN33 || objBV115 == bsVar) {
                        d37.m mVar6 = new d37.m(bmVar, bfVarB2, this.CG, c0Var5, dqVar10, (byte) 23);
                        bfVar.CQ(mVar6);
                        obj109 = mVar6;
                    }
                    p69.b bVar64 = (p69.b) obj109;
                    boolean zN34 = bfVar.N(dlVarF) | bfVar.M(z11);
                    Object objBV116 = bfVar.BV();
                    Object obj110 = objBV116;
                    if (zN34 || objBV116 == bsVar) {
                        d54.n6 n6Var = new d54.n6(z11, (Object) c6Var7, (Object) dlVarF, (Object) c6Var6, (byte) 9);
                        bfVar.CQ(n6Var);
                        obj110 = n6Var;
                    }
                    g4.H(this.KM, rdVar3, bVar29, bVar31, bVar37, bVar32, dqVarW, zB6, gVar, z21, this.L2, jVar13, pVar2, z32, str4, jVarC0, this.L3, f59, wVar, bVar40, hVarB, gVar3, this.LB, z33, bVar41, bVar42, dVarG4, dVarG5, dVarG6, dVarG7, wVarTS, wVarD, jVar3, this.CJ, b4Var, this.LC, this.LD, this.KH, bVar56, dVarG, size, nVarG, dVarG8, jVar19, bVar8, z22, zXP, gVar2, zBooleanValue3, bVar57, bVar59, bVar60, bVar61, bVar63, jVar6, c0VarSZ4, bVar64, blVar, dlVarF, b7Var3, (p69.b) obj110, f9Var, this.CM, zN26, wVarJ, wVarV2, this.LF, this.LG, null, bfVar, 64, 0, 920125488, 0, 384, 151257088, 0);
                    bfVar.B4();
                } catch (Throwable th2) {
                    j4.k.F(lVarB3, lVarC3, gVarG3);
                    throw th2;
                }
            } catch (Throwable th3) {
                j4.k.F(lVarB2, lVarC2, gVarG2);
                throw th3;
            }
        }
        if (!((Boolean) dqVar.getValue()).booleanValue() || bVar11 == null || !((Boolean) k0Var.PJ.getValue()).booleanValue()) {
            bfVar.CD(865340814);
            bfVar.B4();
            return;
        }
        bfVar.CD(865051553);
        boolean zN35 = bfVar.N(k0Var) | bfVar.L(bVar11);
        Object objBV117 = bfVar.BV();
        Object obj111 = objBV117;
        if (zN35 || objBV117 == bsVar) {
            e19.s sVar4 = new e19.s(k0Var, bVar11, (byte) 3);
            bfVar.CQ(sVar4);
            obj111 = sVar4;
        }
        p69.b bVar65 = (p69.b) obj111;
        boolean zN36 = bfVar.N(k0Var);
        Object objBV118 = bfVar.BV();
        Object obj112 = objBV118;
        if (zN36 || objBV118 == bsVar) {
            sj sjVar8 = new sj(k0Var, (byte) 18);
            bfVar.CQ(sjVar8);
            obj112 = sjVar8;
        }
        j77.f5.X(bVar65, (p69.b) obj112, false, bfVar, 0);
        bfVar.B4();
    }

    @Override // p69.j
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        B((h9.m) obj, ((Number) obj2).intValue());
        return p51.b2.B;
    }
}
