package j10;

import d54.ss;
import d71.rp;
import i97.vk;
import i97.xd;
import j18.b45;
import j18.bl1;
import j18.bn9;
import j18.bq5;
import j18.c91;
import j18.cb9;
import j18.cc0;
import j18.cd2;
import j18.cl4;
import j18.cl5;
import j18.cm2;
import j18.cm3;
import j18.cm4;
import j18.cm8;
import j18.cq8;
import j18.ct4;
import j18.cv3;
import j18.cv6;
import j18.cv8;
import j18.cx1;
import j18.cx8;
import j18.dc8;
import j18.dc9;
import j18.dd0;
import j18.dd8;
import j18.dj3;
import j18.dj5;
import j18.dm1;
import j18.dm2;
import j18.dm3;
import j18.dm5;
import j18.dp0;
import j18.dp1;
import j18.dp2;
import j18.dp3;
import j18.dp5;
import j18.dz0;
import j18.f82;
import j18.f83;
import j18.f84;
import j18.f86;
import j18.rt;
import j18.sp;
import j18.sv;
import j18.t4;
import j18.tx;
import j18.v1;
import j18.v2;
import j18.v3;
import j18.v4;
import j18.v6;
import j18.x6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class l6 implements k3 {
    public static final long CB;
    public static final long CC;
    public static final Set CD;
    public final p93.d1 B0;
    public volatile p92.k B1;
    public js B2;
    public int B3;
    public final h9.cj B4;
    public final AtomicReference B5;
    public final o88.f B6;
    public final AtomicReference B7;
    public final AtomicReference B8;
    public final AtomicReference B9;
    public final AtomicReference BB;
    public final AtomicReference BC;
    public final AtomicReference BD;
    public final AtomicReference BF;
    public final AtomicReference BG;
    public final h95.bc_ BH;
    public final hl BJ;
    public final dn BK;
    public volatile List BL;
    public final AtomicReference BM;
    public final AtomicReference BN;
    public final AtomicReference BP;
    public final AtomicReference BQ;
    public final AtomicReference BR;
    public final AtomicReference BS;
    public final gn BT;
    public final p92.k BV;
    public final p92.k BW;
    public final p92.k BX;
    public final p92.k BZ;
    public final j9 C;
    public volatile boolean C0;
    public volatile boolean C1;
    public final p93.d1 C2;
    public final p93.cf C3;
    public AtomicReference C4;
    public volatile boolean C5;
    public final AtomicReference C6;
    public final qd C7;
    public final l5 C8;
    public volatile f91.q C9;
    public final q14.c D;
    public final g12.j F;
    public final j11.c7 G;
    public final q5 H;
    public final c68.b1 J;
    public final g73.b K;
    public final g62.c L;
    public final pf M;
    public final g66.bg N;
    public final g12.z P;
    public volatile g6 Q;
    public final g7 R;
    public final qb S;
    public boolean T;
    public final boolean V;
    public final boolean W;
    public j11.c X;
    public volatile p69.b Z;

    static {
        new jf();
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        CB = p80.l.W(15, mVar);
        CC = p80.l.W(2, mVar);
        CD = p52.t.D9(new String[]{"ExitPlanMode", "AskUserQuestion"});
    }

    public l6(j9 j9Var, q14.c cVar, g12.j jVar, j11.c7 c7Var, q5 q5Var, c68.b1 b1Var, g73.b bVar, g62.c cVar2, pf pfVar, g66.bg bgVar, g12.z zVar, g6 g6Var, g7 g7Var, qb qbVar) {
        this.C = j9Var;
        this.D = cVar;
        this.F = jVar;
        this.G = c7Var;
        this.H = q5Var;
        this.J = b1Var;
        this.K = bVar;
        this.L = cVar2;
        this.M = pfVar;
        this.N = bgVar;
        this.P = zVar;
        this.Q = g6Var;
        this.R = g7Var;
        this.S = qbVar;
        j11.bk bkVar = (j11.bk) c7Var;
        this.V = bkVar.H();
        g21.k kVar = bkVar.B;
        j09.b bVar2 = j09.b.C;
        bVar2.getClass();
        this.W = !g21.p.N(kVar, j09.b.B8());
        this.Z = new c72.c3((byte) 16);
        p93.d1 d1VarD = p93.v.D(Boolean.TRUE);
        this.B0 = d1VarD;
        this.B1 = m90.jm.B(Integer.MAX_VALUE, 0, null, 6);
        this.B2 = Z(null);
        this.B4 = h9.j.BH(null);
        p52.bb bbVar = p52.bb.CF;
        AtomicReference atomicReference = new AtomicReference(bbVar);
        this.B5 = atomicReference;
        this.B6 = new o88.f((byte) 3);
        p52.bc_ bc_Var = p52.bc_.CF;
        AtomicReference atomicReference2 = new AtomicReference(bc_Var);
        this.B7 = atomicReference2;
        this.B8 = new AtomicReference(bc_Var);
        AtomicReference atomicReference3 = new AtomicReference(bbVar);
        this.B9 = atomicReference3;
        this.BB = new AtomicReference(bbVar);
        this.BC = new AtomicReference(bc_Var);
        AtomicReference atomicReference4 = new AtomicReference(bbVar);
        this.BD = atomicReference4;
        AtomicReference atomicReference5 = new AtomicReference(bc_Var);
        this.BF = atomicReference5;
        this.BG = new AtomicReference(bc_Var);
        h95.bc_ bc_Var2 = new h95.bc_((byte) 1);
        this.BH = bc_Var2;
        g21.k kVar2 = bkVar.B;
        bVar2.getClass();
        hl hlVar = new hl(g21.p.C(kVar2, j09.b.B6()), new k4(this, (byte) 0));
        this.BJ = hlVar;
        g21.k kVar3 = bkVar.B;
        bVar2.getClass();
        dn dnVar = new dn(g21.p.C(kVar3, j09.b.X()), new k4(this, (byte) 1));
        this.BK = dnVar;
        this.BL = p52.b9.CF;
        this.BM = new AtomicReference(bc_Var);
        this.BN = new AtomicReference(bc_Var);
        this.BP = new AtomicReference(bc_Var);
        AtomicReference atomicReference6 = new AtomicReference(bc_Var);
        this.BQ = atomicReference6;
        AtomicReference atomicReference7 = new AtomicReference(bc_Var);
        this.BR = atomicReference7;
        this.BS = new AtomicReference(bbVar);
        gn gnVar = new gn();
        this.BT = gnVar;
        p92.k kVarB = m90.jm.B(-1, 0, null, 6);
        this.BV = kVarB;
        p92.k kVarB2 = m90.jm.B(-1, 0, null, 6);
        this.BW = kVarB2;
        p92.k kVarB3 = m90.jm.B(-1, 0, null, 6);
        this.BX = kVarB3;
        p92.k kVarB4 = m90.jm.B(Integer.MAX_VALUE, 0, null, 6);
        this.BZ = kVarB4;
        p93.d1 d1VarD2 = p93.v.D(null);
        this.C2 = d1VarD2;
        p93.cf cfVarG = p93.v.G(d1VarD2);
        this.C3 = cfVarG;
        this.C4 = new AtomicReference(null);
        this.C6 = new AtomicReference(null);
        this.C7 = new qd(new i99.cj((Object) this, (byte) 10), atomicReference, atomicReference2, atomicReference6, atomicReference7, atomicReference3, atomicReference4, atomicReference5, new xd(this, (byte) 22), bc_Var2, new i97.c8(this, (byte) 6), gnVar, kVarB, kVarB2, kVarB3, kVarB4, new f34.g(this), new d55.hc(this, (byte) 23), cfVarG, d1VarD, new d65.p((Object) this, (p58.f) null, (byte) 19), new i82.c1(this, (byte) 19), new xd(this, (byte) 23), hlVar, dnVar);
        this.C8 = new l5(this);
        this.C9 = new f91.q((byte) 2);
    }

    public static Object BG(l6 l6Var, cb9 cb9Var, boolean z, boolean z8, String str, p60.d dVar, int i) {
        boolean z10 = (i & 2) == 0;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z8 = false;
        }
        if ((i & 16) != 0) {
            str = l6Var.W();
        }
        return l6Var.BF(cb9Var, z10, z, z8, str, new vk(l6Var, dVar, (byte) 11));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9 A[RETURN] */
    public static Object BM(l6 l6Var, String str, ArrayList arrayList, p69.b bVar, dm2 dm2Var, List list, kf kfVar, h34.k7 k7Var) {
        Object objF;
        kf kfVarP;
        Object objB = k7Var.CH;
        p59.b bVar2 = p59.b.CF;
        p51.j.F(objB);
        byte b = k7Var.CK;
        if (b == 0) {
            qb qbVar = l6Var.S;
            k7Var.CG = l6Var;
            k7Var.CL = str;
            k7Var.CM = bVar;
            k7Var.CN = dm2Var;
            k7Var.CP = list;
            k7Var.CJ = kfVar;
            k7Var.CK = (byte) 1;
            objB = qbVar.B(str, arrayList, new q9(qbVar, k7Var));
            if (objB != bVar2) {
            }
            return bVar2;
        }
        Object obj = k7Var.CJ;
        if (b != 1) {
            kfVar = (kf) obj;
            if (b != 2) {
                return objB;
            }
            list = (List) k7Var.CP;
            dm2Var = (dm2) k7Var.CN;
            bVar = (p69.b) k7Var.CM;
            str = (String) k7Var.CL;
            l6Var = (l6) k7Var.CG;
        } else {
            kfVar = (kf) obj;
            list = (List) k7Var.CP;
            dm2Var = (dm2) k7Var.CN;
            bVar = (p69.b) k7Var.CM;
            str = (String) k7Var.CL;
            l6Var = (l6) k7Var.CG;
        }
        bVar.invoke();
        j9 j9Var = l6Var.C;
        if (kfVar != null || kfVar.C() || ((kfVarP = l6Var.C9.P()) != null && kfVarP.C())) {
            dm2Var = null;
        }
        ArrayList arrayListCZ = p52.b2.CZ(p52.v.V(dm2Var), list);
        k7Var.CG = null;
        k7Var.CL = null;
        k7Var.CM = null;
        k7Var.CN = null;
        k7Var.CP = null;
        k7Var.CJ = null;
        k7Var.CK = (byte) 3;
        objF = j9Var.F(str, arrayListCZ, null, k7Var);
        if (objF != bVar2) {
            return bVar2;
        }
        return objF;
        d27.g gVar = (d27.g) objB;
        int iP = d26.g.P(gVar);
        if (iP == -1) {
            o80.k.X();
            return null;
        }
        if (iP == 0) {
            return gVar;
        }
        f91.q qVar = l6Var.C9;
        k7Var.CG = l6Var;
        k7Var.CL = str;
        k7Var.CM = bVar;
        k7Var.CN = dm2Var;
        k7Var.CP = list;
        k7Var.CJ = kfVar;
        k7Var.CK = (byte) 2;
        if (qVar.H(k7Var) != bVar2) {
            bVar.invoke();
            j9 j9Var2 = l6Var.C;
            if (kfVar != null) {
                dm2Var = null;
            } else {
                dm2Var = null;
            }
            ArrayList arrayListCZ2 = p52.b2.CZ(p52.v.V(dm2Var), list);
            k7Var.CG = null;
            k7Var.CL = null;
            k7Var.CM = null;
            k7Var.CN = null;
            k7Var.CP = null;
            k7Var.CJ = null;
            k7Var.CK = (byte) 3;
            objF = j9Var2.F(str, arrayListCZ2, null, k7Var);
            if (objF != bVar2) {
                return objF;
            }
        }
        return bVar2;
    }

    public static j18.qk C0(j18.n8 n8Var) {
        if (n8Var instanceof j18.n5) {
            return new j18.qk(null, null, null, null, null, null, null, null, null, null, null, "accept", ((j18.n5) n8Var).B38(), 26623);
        }
        if (p70.q.H(n8Var, j18.n7.CH)) {
            return new j18.qk(null, null, null, null, null, null, null, null, null, null, null, "accept", null, 30719);
        }
        if (p70.q.H(n8Var, j18.n6.CH)) {
            return new j18.qk(null, null, null, null, null, null, null, null, null, null, null, "decline", null, 30719);
        }
        o80.k.X();
        return null;
    }

    public static Object J(l6 l6Var, j18.q8 q8Var, long j, boolean z, p93.p pVar, String str, String str2, p69.b bVar, kf kfVar, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            pVar = null;
        }
        boolean z8 = (i & 16) == 0;
        boolean z10 = (i & 32) == 0;
        if ((i & 64) != 0) {
            str = null;
        }
        if ((i & 128) != 0) {
            str2 = l6Var.K.B().D();
        }
        if ((i & 256) != 0) {
            bVar = new j02.l((byte) 23);
        }
        if ((i & 512) != 0) {
            kfVar = null;
        }
        return l6Var.H(q8Var, j, z, pVar, z8, z10, str, str2, bVar, kfVar, new kq(l6Var, fVar));
    }

    public static Object L(l6 l6Var, j18.q8 q8Var, g59.m mVar, long j, String str, kf kfVar, p58.f fVar, int i) {
        if ((i & 8) != 0) {
            str = l6Var.K.B().D();
        }
        if ((i & 16) != 0) {
            kfVar = null;
        }
        l6Var.getClass();
        return l6Var.K(q8Var, mVar, j, str, kfVar, new kr(l6Var, fVar));
    }

    public final boolean B0(String str) {
        return ((Set) this.BN.get()).contains(str) && !((Set) this.BF.get()).contains(str);
    }

    public final void B1(Set set) {
        Object obj;
        AtomicReference atomicReference = this.BG;
        do {
            obj = atomicReference.get();
        } while (!e19.cr.S(atomicReference, obj, p52.bs.B8((Set) obj, set)));
        Set setB6 = p52.bs.B6(set, (Iterable) obj);
        if (setB6.isEmpty()) {
            return;
        }
        this.B1.G(new dd0(setB6));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TRY_ENTER, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8 A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x013a A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x016a A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0178 A[Catch: Exception -> 0x0092, CancellationException -> 0x01cc, TryCatch #0 {CancellationException -> 0x01cc, blocks: (B:5:0x0020, B:14:0x004b, B:16:0x0051, B:18:0x006f, B:20:0x0075, B:24:0x0095, B:26:0x00ab, B:27:0x00ad, B:29:0x00c0, B:31:0x00c8, B:32:0x00ca, B:34:0x00dd, B:35:0x00df, B:37:0x00f2, B:38:0x00f4, B:40:0x0105, B:41:0x0107, B:43:0x011f, B:44:0x0121, B:46:0x0132, B:48:0x013a, B:49:0x013c, B:51:0x014d, B:52:0x014f, B:54:0x0162, B:56:0x016a, B:57:0x0174, B:59:0x0178, B:63:0x017f, B:65:0x0185, B:67:0x018b, B:68:0x018f, B:71:0x0195, B:10:0x002a, B:11:0x0036), top: B:83:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0194  */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0051, please report this as an issue */
    public final Object B2(String str, String str2, String str3, String str4, boolean z, p69.b bVar, p69.b bVar2, d72.mb mbVar) {
        dm5 dm5Var;
        c48.m mVar;
        d27.g gVar;
        AtomicReference atomicReference;
        Object obj;
        AtomicReference atomicReference2;
        Object obj2;
        AtomicReference atomicReference3;
        Object obj3;
        AtomicReference atomicReference4;
        Object obj4;
        AtomicReference atomicReference5;
        Object obj5;
        AtomicReference atomicReference6;
        Object obj6;
        dm3 dm3Var;
        List listB39;
        j18.qj qjVarB38;
        j18.qk qkVarB38;
        AtomicReference atomicReference7;
        Object obj7;
        AtomicReference atomicReference8;
        Object obj8;
        c48.m mVar2;
        g31.c cVar = g31.c.CG;
        Object objF = mbVar.CJ;
        p59.b bVar3 = p59.b.CF;
        try {
            if (mbVar.CK) {
                z = mbVar.CH;
                dm5Var = (dm5) mbVar.CN;
                str4 = (String) mbVar.CM;
                str3 = (String) mbVar.CL;
                str = (String) mbVar.CG;
                try {
                    p51.j.F(objF);
                    gVar = (d27.g) objF;
                    if (gVar instanceof d27.d) {
                        i93.m.BK((d27.d) gVar, str + " failed", null, 14);
                        mVar2 = g31.l.B;
                        if (mVar2 != null && mVar2.H(cVar)) {
                            mVar2.J(cVar, "Claude", str + " failed: " + c68.c4.C((d27.d) gVar));
                        }
                        return new cm2(new Exception(i93.c4.CJ((d27.d) gVar)), (d27.d) gVar, str3, 8);
                    }
                    atomicReference = this.BB;
                    do {
                        obj = atomicReference.get();
                    } while (!b05.dg.X(atomicReference, obj, p52.bk.BF((Map) obj, str3)));
                    if (!((Map) obj).containsKey(str3)) {
                        atomicReference8 = this.B5;
                        do {
                            obj8 = atomicReference8.get();
                        } while (!b05.dg.X(atomicReference8, obj8, p52.bk.BF((Map) obj8, str4)));
                    }
                    atomicReference2 = this.BD;
                    do {
                        obj2 = atomicReference2.get();
                    } while (!b05.dg.X(atomicReference2, obj2, p52.bk.BF((Map) obj2, str3)));
                    atomicReference3 = this.BF;
                    do {
                        obj3 = atomicReference3.get();
                    } while (!e19.cr.S(atomicReference3, obj3, p52.bs.B5((Set) obj3, str3)));
                    atomicReference4 = this.BS;
                    do {
                        obj4 = atomicReference4.get();
                    } while (!b05.dg.X(atomicReference4, obj4, p52.bk.BF((Map) obj4, new p51.k(str3, str4))));
                    atomicReference5 = this.BQ;
                    do {
                        obj5 = atomicReference5.get();
                    } while (!e19.cr.S(atomicReference5, obj5, p52.bs.B5((Set) obj5, str3)));
                    if (((Set) obj5).contains(str3)) {
                        atomicReference7 = this.B7;
                        do {
                            obj7 = atomicReference7.get();
                        } while (!e19.cr.S(atomicReference7, obj7, p52.bs.B9((Set) obj7, str3)));
                    }
                    atomicReference6 = this.B9;
                    do {
                        obj6 = atomicReference6.get();
                    } while (!b05.dg.X(atomicReference6, obj6, p52.bk.BF((Map) obj6, str3)));
                    if (((Map) obj6).containsKey(str3)) {
                        this.B1.G(new dc9(str4));
                    }
                    if (dm5Var instanceof dm3) {
                        dm3Var = (dm3) dm5Var;
                    } else {
                        dm3Var = null;
                    }
                    listB39 = null;
                    if (dm3Var != null && (qjVarB38 = dm3Var.B38()) != null && (qkVarB38 = qjVarB38.B38()) != null) {
                        listB39 = qkVarB38.B39();
                    }
                    return new cm3(str3, listB39 != null, z);
                } catch (Exception e) {
                    e = e;
                    i90.l.B4(e, str + " threw");
                    mVar = g31.l.B;
                    if (mVar != null && mVar.H(cVar)) {
                        mVar.J(cVar, "Claude", e8.l.X(str, " failed: ", c68.m.D(e)));
                    }
                    return new cm2(e, (d27.d) null, (String) null, 14);
                }
            }
            p51.j.F(objF);
            try {
                dm5Var = (dm5) bVar2.invoke();
                j9 j9Var = this.C;
                List listS = p52.v.S(dm5Var);
                try {
                    mbVar.CG = str;
                    mbVar.CL = str3;
                    mbVar.CM = str4;
                    mbVar.CN = dm5Var;
                    mbVar.CH = z;
                    mbVar.CK = true;
                    objF = j9Var.F(str2, listS, null, mbVar);
                    if (objF == bVar3) {
                        return bVar3;
                    }
                    gVar = (d27.g) objF;
                    if (gVar instanceof d27.d) {
                        i93.m.BK((d27.d) gVar, str + " failed", null, 14);
                        mVar2 = g31.l.B;
                        if (mVar2 != null) {
                            mVar2.J(cVar, "Claude", str + " failed: " + c68.c4.C((d27.d) gVar));
                        }
                        return new cm2(new Exception(i93.c4.CJ((d27.d) gVar)), (d27.d) gVar, str3, 8);
                    }
                    atomicReference = this.BB;
                    do {
                        obj = atomicReference.get();
                    } while (!b05.dg.X(atomicReference, obj, p52.bk.BF((Map) obj, str3)));
                    if (!((Map) obj).containsKey(str3)) {
                        atomicReference8 = this.B5;
                        do {
                            obj8 = atomicReference8.get();
                        } while (!b05.dg.X(atomicReference8, obj8, p52.bk.BF((Map) obj8, str4)));
                    }
                    atomicReference2 = this.BD;
                    do {
                        obj2 = atomicReference2.get();
                    } while (!b05.dg.X(atomicReference2, obj2, p52.bk.BF((Map) obj2, str3)));
                    atomicReference3 = this.BF;
                    do {
                        obj3 = atomicReference3.get();
                    } while (!e19.cr.S(atomicReference3, obj3, p52.bs.B5((Set) obj3, str3)));
                    atomicReference4 = this.BS;
                    do {
                        obj4 = atomicReference4.get();
                    } while (!b05.dg.X(atomicReference4, obj4, p52.bk.BF((Map) obj4, new p51.k(str3, str4))));
                    atomicReference5 = this.BQ;
                    do {
                        obj5 = atomicReference5.get();
                    } while (!e19.cr.S(atomicReference5, obj5, p52.bs.B5((Set) obj5, str3)));
                    if (((Set) obj5).contains(str3)) {
                        atomicReference7 = this.B7;
                        do {
                            obj7 = atomicReference7.get();
                        } while (!e19.cr.S(atomicReference7, obj7, p52.bs.B9((Set) obj7, str3)));
                    }
                    atomicReference6 = this.B9;
                    do {
                        obj6 = atomicReference6.get();
                    } while (!b05.dg.X(atomicReference6, obj6, p52.bk.BF((Map) obj6, str3)));
                    if (((Map) obj6).containsKey(str3)) {
                        this.B1.G(new dc9(str4));
                    }
                    if (dm5Var instanceof dm3) {
                        dm3Var = (dm3) dm5Var;
                    } else {
                        dm3Var = null;
                    }
                    listB39 = null;
                    if (dm3Var != null) {
                        listB39 = qkVarB38.B39();
                    }
                    return new cm3(str3, listB39 != null, z);
                } catch (Exception e14) {
                    e = e14;
                    i90.l.B4(e, str + " threw");
                    mVar = g31.l.B;
                    if (mVar != null) {
                        mVar.J(cVar, "Claude", e8.l.X(str, " failed: ", c68.m.D(e)));
                    }
                    return new cm2(e, (d27.d) null, (String) null, 14);
                }
            } catch (Exception e97) {
                e = e97;
            }
        } catch (CancellationException e100) {
            throw e100;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b6, code lost:
    
        if (r0 == r13) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B3(j18.q8 r17, long r18, java.lang.String r20, d67.w r21) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.B3(j18.q8, long, java.lang.String, d67.w):java.lang.Object");
    }

    public final Object B4(String str, Integer num, String str2, bl1 bl1Var, boolean z, p58.f fVar) {
        long j;
        j18.pz pzVarK = j18.pn.K(str, num, str2, bl1Var);
        if (z && ((Boolean) this.Z.invoke()).booleanValue()) {
            j = 120000;
        } else {
            j = 10000;
            if (p70.q.H(str2, "base64")) {
                j = 30000;
            }
        }
        return B3(pzVarK, j, z ? "wake_tap" : null, new d67.w(this, fVar, (byte) 3));
    }

    public final cm2 B5(String str, String str2, String str3, boolean z, Map map, boolean z8) {
        g31.j jVar = g31.j.CG;
        if (!p70.q.H(((Map) this.B9.get()).get(str2), str3)) {
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", j7.b.V("Not sending the decision: this stream holds no request ", str2, " for toolUseId=", str3));
            }
            IllegalStateException illegalStateException = new IllegalStateException();
            i90.l.B4(illegalStateException, "sendBridgeToolApproval: the stream does not hold the card's request for this tool call; decision not sent");
            return new cm2(illegalStateException, (d27.d) null, (String) null, 6);
        }
        if (((Set) this.BC.get()).contains(str2) && (!z8 || (!BW(str2, str3) && !p70.q.H(((Map) this.BB.get()).get(str2), str3)))) {
            c48.m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(jVar)) {
                mVar2.J(jVar, "Claude", ss.N("Not sending the decision: ", str2, " is withheld from the stream and this card is not that ask's own card"));
            }
            return new cm2(new IllegalStateException(), (d27.d) null, (String) null, 14);
        }
        if (this.M.B(str, str2) || (z && this.M.C(str, str2))) {
            return new cm2(new IllegalStateException(), (d27.d) null, (String) null, 14);
        }
        if (z && map.isEmpty() && ((Set) this.BQ.get()).contains(str2)) {
            return new cm2(new IllegalStateException(), (d27.d) null, (String) null, 14);
        }
        return null;
    }

    public final Object B6(String str, p90.z zVar, long j, p93.p pVar, boolean z, l1 l1Var) {
        Object objT = l1Var.CG;
        p51.j.F(objT);
        if (!l1Var.CJ) {
            if (this.BT.D(str) != null) {
                return null;
            }
            l1Var.CJ = true;
            objT = pVar != null ? p90.b9.T(new kx(j, pVar, z, this, zVar), l1Var) : p90.b9.C1(j, new ks(zVar), l1Var);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        cc0.b bVar2 = (cc0.b) objT;
        return bVar2 != null ? new kb(bVar2) : kc.CH;
    }

    public final Object B7(h95.c3 c3Var) {
        q14.n nVarB41;
        Object objJ = c3Var.CG;
        p51.j.F(objJ);
        byte b = c3Var.CH;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        if (b == 0) {
            j18.pv pvVarH = j18.pn.H();
            c3Var.CH = (byte) 1;
            objJ = J(this, pvVarH, 75000L, false, null, null, null, null, null, c3Var, 1016);
            if (objJ != bVar) {
            }
        }
        if (b != 1) {
            return objJ;
        }
        kd kdVar = (kd) objJ;
        if (p70.q.H(kdVar, k8.CH)) {
            return new f83(null);
        }
        if (kdVar instanceof k9) {
            return new f83(((k9) kdVar).B38());
        }
        if (p70.q.H(kdVar, kc.CH)) {
            return f82.CH;
        }
        if (!(kdVar instanceof kb)) {
            o80.k.X();
            return null;
        }
        cc0.b bVarB38 = ((kb) kdVar).B38();
        if (!bVarB38.B42() && bVarB38.B39() == j18.pj.CG) {
            return f84.CH;
        }
        if (!bVarB38.B42()) {
            bVarB38 = null;
        }
        if (bVarB38 == null || (nVarB41 = bVarB38.B41()) == null) {
            return f86.CH;
        }
        p90.b4 b4Var = this.F.getDefault();
        l2 l2Var = new l2(nVarB41, b44);
        c3Var.CH = (byte) 2;
        Object objBX = p90.b9.BX(b4Var, l2Var, c3Var);
        return objBX == bVar ? bVar : objBX;
    }

    public final Object B8(String str, String str2, l1 l1Var) {
        Object objM = l1Var.CG;
        p51.j.F(objM);
        if (!l1Var.CJ) {
            if (str2 != null) {
                if (BW(str2, str) || p70.q.H(((Map) this.BB.get()).get(str2), str)) {
                    return str2;
                }
                return null;
            }
            l1Var.CJ = true;
            objM = M(str, new e64.m(this, l1Var, (byte) 10));
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        String str3 = (String) objM;
        if (str3 == null || ((Set) this.BC.get()).contains(str3)) {
            return null;
        }
        return str3;
    }

    public final Object B9(String str, Long l, p69.b bVar, d38.d9 d9Var) {
        q00.d dVarC;
        Object obj = d9Var.CG;
        p59.b bVar2 = p59.b.CF;
        p51.j.F(obj);
        if (d9Var.CH) {
            dVarC = (q00.d) d9Var.CM;
            bVar = (p69.b) d9Var.CL;
            l = (Long) d9Var.CK;
            str = (String) d9Var.CJ;
        } else {
            dVarC = this.C7.C();
            d9Var.CJ = str;
            d9Var.CK = l;
            d9Var.CL = bVar;
            d9Var.CM = dVarC;
            d9Var.CH = true;
            if (dVarC.B(null, d9Var) == bVar2) {
                return bVar2;
            }
        }
        try {
            jq jqVarC3 = this.B2.C3(str, l);
            dVarC.S(null);
            if (jqVarC3 instanceof jp) {
                Iterator it = ((jp) jqVarC3).B38().iterator();
                while (it.hasNext()) {
                    this.B1.G((dd8) it.next());
                }
                return (cl5) bVar.invoke();
            }
            if (jqVarC3.equals(jm.CH)) {
                return new cl4(str, true);
            }
            if (jqVarC3.equals(jn.CH)) {
                return (cl5) bVar.invoke();
            }
            o80.k.X();
            return null;
        } catch (Throwable th) {
            dVarC.S(null);
            throw th;
        }
    }

    public final p51.b2 BB(String str) {
        Object obj;
        Map map;
        Object obj2;
        Object obj3;
        Set set;
        Object obj4;
        Map map2;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        p51.b2 b2Var = p51.b2.B;
        AtomicReference atomicReference = this.B9;
        do {
            obj = atomicReference.get();
            map = (Map) obj;
        } while (!b05.dg.X(atomicReference, obj, p52.bk.BF(map, str)));
        String str2 = (String) map.get(str);
        if (str2 == null) {
            return b2Var;
        }
        AtomicReference atomicReference2 = this.BS;
        do {
            obj2 = atomicReference2.get();
        } while (!b05.dg.X(atomicReference2, obj2, p52.bk.BF((Map) obj2, new p51.k(str, str2))));
        AtomicReference atomicReference3 = this.BQ;
        do {
            obj3 = atomicReference3.get();
            set = (Set) obj3;
        } while (!e19.cr.S(atomicReference3, obj3, p52.bs.B5(set, str)));
        if (set.contains(str)) {
            AtomicReference atomicReference4 = this.B7;
            do {
                obj8 = atomicReference4.get();
            } while (!e19.cr.S(atomicReference4, obj8, p52.bs.B9((Set) obj8, str)));
        }
        AtomicReference atomicReference5 = this.BB;
        do {
            obj4 = atomicReference5.get();
            map2 = (Map) obj4;
        } while (!b05.dg.X(atomicReference5, obj4, p52.bk.BF(map2, str)));
        if (!map2.containsKey(str)) {
            AtomicReference atomicReference6 = this.B5;
            do {
                obj7 = atomicReference6.get();
            } while (!b05.dg.X(atomicReference6, obj7, p52.bk.BF((Map) obj7, str2)));
        }
        AtomicReference atomicReference7 = this.BD;
        do {
            obj5 = atomicReference7.get();
        } while (!b05.dg.X(atomicReference7, obj5, p52.bk.BF((Map) obj5, str)));
        AtomicReference atomicReference8 = this.BF;
        do {
            obj6 = atomicReference8.get();
        } while (!e19.cr.S(atomicReference8, obj6, p52.bs.B5((Set) obj6, str)));
        this.B1.G(jf.C(this.BH.F(str2), str2));
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        if (r3 != r12) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
    
        if (r3 == r12) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BC(java.lang.String r14, java.lang.String r15, i88.cf r16) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BC(java.lang.String, java.lang.String, i88.cf):java.lang.Object");
    }

    public final Object BD(l1 l1Var) {
        p80.n nVar;
        Object objC2 = l1Var.CG;
        p51.j.F(objC2);
        if (l1Var.CJ) {
            nVar = (p80.n) objC2;
        } else {
            String strW = W();
            nVar = null;
            if (strW != null) {
                i97.l1 l1Var2 = new i97.l1(this, strW, (byte) 24);
                l1Var.CJ = true;
                objC2 = p90.b9.C2(CC, l1Var2, l1Var);
                p59.b bVar = p59.b.CF;
                if (objC2 == bVar) {
                    return bVar;
                }
                nVar = (p80.n) objC2;
            }
        }
        if (nVar == null) {
            return null;
        }
        p80.h hVar = p80.j.CG;
        return nVar.J(p80.j.B1(p80.l.X(75000L, p80.m.MILLISECONDS), CB));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:146:0x026c  */
    /* JADX WARN: Code duplicated, block: B:210:0x039c A[Catch: all -> 0x0383, TryCatch #0 {all -> 0x0383, blocks: (B:201:0x0374, B:207:0x038d, B:208:0x038f, B:210:0x039c, B:211:0x03a9, B:213:0x03b2, B:206:0x0386), top: B:362:0x0374 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0495  */
    /* JADX WARN: Code duplicated, block: B:265:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:280:0x0564  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:93:0x0157  */
    public final Object BF(cb9 cb9Var, boolean z, boolean z8, boolean z10, String str, vk vkVar) {
        boolean z11;
        boolean z12;
        Object obj;
        Set set;
        Object obj2;
        Set set2;
        boolean zContains;
        Object obj3;
        Object obj4;
        Set set3;
        String strD;
        AtomicReference atomicReference;
        Object obj5;
        Map mapBL;
        String strB53;
        boolean z13;
        Boolean bool;
        Object obj6;
        Object obj7;
        Set set4;
        String strD2;
        Object obj8;
        Set set5;
        String strD3;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        boolean z14;
        boolean z15;
        Object obj15;
        Object obj16;
        Set set6;
        Object obj17;
        Set set7;
        boolean zEquals;
        Object obj18;
        Map map;
        k32.f5 f5Var;
        pd pdVar;
        Object obj19;
        Object objF = vkVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (!vkVar.CH) {
                p51.j.F(objF);
                if (!cd2.Z(cb9Var) && !p70.q.H(cd2.B2(cb9Var), "initialize")) {
                    if (this.BK.B() && j18.nk.D(cb9Var)) {
                        return p51.b2.B;
                    }
                    if (!z10) {
                        if (((Set) this.BC.get()).contains(cb9Var.D())) {
                            return p51.b2.B;
                        }
                    }
                    dz dzVarB3 = m.B3(cb9Var);
                    String strB54 = dzVarB3 != null ? dzVarB3.B54() : null;
                    if (m.D(cb9Var, dzVarB3)) {
                        return p51.b2.B;
                    }
                    if (p70.q.H(dzVarB3 != null ? dzVarB3.B51() : null, "can_use_tool") && p70.q.H(dzVarB3.B52(), Boolean.TRUE) && strB54 != null) {
                        B1(p52.v.B1(strB54));
                    }
                    cv8 cv8VarB6 = null;
                    if (dzVarB3 != null) {
                        dz dzVar = p70.q.H(dzVarB3.B51(), "can_use_tool") ? dzVarB3 : null;
                        if (dzVar != null) {
                            cv8VarB6 = m.B6(dzVar, cb9Var.C());
                        }
                    }
                    if (cv8VarB6 != null && str != null) {
                        pf pfVar = this.M;
                        String strD4 = cb9Var.D();
                        cv6 cv6Var = cv8VarB6 instanceof cv6 ? (cv6) cv8VarB6 : null;
                        p80.n nVarB38 = cv6Var != null ? cv6Var.B38() : null;
                        String strC1 = j77.z.C1(str);
                        p80.n nVarF = pfVar.B.F();
                        AtomicReference atomicReference2 = pfVar.C;
                        do {
                            obj18 = atomicReference2.get();
                            map = (Map) obj18;
                            f5Var = new k32.f5(strC1);
                            pdVar = (pd) e8.l.N(strC1, map);
                            if (pdVar == null) {
                                pdVar = new pd();
                            }
                        } while (!e19.cr.T(atomicReference2, obj18, p52.bk.BL(map, new p51.k(f5Var, pdVar.B41(strD4, nVarB38, nVarF)))));
                    }
                    dz dzVar2 = null;
                    if (dzVarB3 != null && cb9Var.G() && p70.q.H(dzVarB3.B51(), "can_use_tool")) {
                        String strW = W();
                        if (str == null) {
                            zEquals = true;
                            if (strW != null) {
                                zEquals = false;
                            }
                        } else if (strW != null) {
                            zEquals = str.equals(strW);
                        } else {
                            zEquals = false;
                        }
                        if (zEquals) {
                            dzVar2 = dzVarB3;
                        }
                    }
                    ct4 ct4VarB5 = dzVar2 != null ? m.B5(dzVar2, cb9Var.C()) : null;
                    cm8 cm8VarQ = dzVar2 != null ? m.Q(dzVar2) : null;
                    cv3 cv3VarR = dzVar2 != null ? m.R(dzVar2) : null;
                    if (ct4VarB5 == null && cm8VarQ == null) {
                        z11 = cv3VarR != null;
                    }
                    if (((Set) this.B7.get()).contains(cb9Var.D())) {
                        if (!z) {
                            if (p70.q.H(dzVarB3 != null ? dzVarB3.B51() : null, "can_use_tool") && strB54 != null && strB54.equals(((Map) this.B9.get()).get(cb9Var.D()))) {
                                AtomicReference atomicReference3 = this.BN;
                                do {
                                    obj17 = atomicReference3.get();
                                    set7 = (Set) obj17;
                                } while (!e19.cr.S(atomicReference3, obj17, p52.bs.B5(set7, cb9Var.D())));
                                z14 = set7.contains(cb9Var.D());
                            }
                        }
                        if (z11 && p70.q.H(strB54, ((Map) this.B9.get()).get(cb9Var.D()))) {
                            AtomicReference atomicReference4 = this.BP;
                            do {
                                obj16 = atomicReference4.get();
                                set6 = (Set) obj16;
                            } while (!e19.cr.S(atomicReference4, obj16, p52.bs.B5(set6, cb9Var.D())));
                            z15 = set6.contains(cb9Var.D());
                        }
                        if (!z14 && !z15) {
                            return p51.b2.B;
                        }
                        AtomicReference atomicReference5 = this.B7;
                        do {
                            obj15 = atomicReference5.get();
                        } while (!e19.cr.S(atomicReference5, obj15, p52.bs.B5((Set) obj15, cb9Var.D())));
                    }
                    if (!z) {
                        if (p70.q.H(dzVarB3 != null ? dzVarB3.B51() : null, "can_use_tool")) {
                            boolean zH = p70.q.H(dzVarB3.B52(), Boolean.TRUE);
                            AtomicReference atomicReference6 = this.BF;
                            if (zH) {
                                do {
                                    obj14 = atomicReference6.get();
                                } while (!e19.cr.S(atomicReference6, obj14, p52.bs.B5((Set) obj14, cb9Var.D())));
                            } else {
                                do {
                                    obj13 = atomicReference6.get();
                                } while (!e19.cr.S(atomicReference6, obj13, p52.bs.B9((Set) obj13, cb9Var.D())));
                            }
                        }
                    }
                    if (z8) {
                        z12 = p70.q.H(dzVarB3 != null ? dzVarB3.B51() : null, "can_use_tool");
                    }
                    if (z12 && ((Set) this.BR.get()).contains(cb9Var.D())) {
                        return p51.b2.B;
                    }
                    if (p70.q.H(dzVarB3 != null ? dzVarB3.B51() : null, "can_use_tool") && strB54 != null && dzVarB3.B53() != null) {
                        AtomicReference atomicReference7 = this.B7;
                        if (z12) {
                            zContains = ((Set) atomicReference7.get()).contains(cb9Var.D());
                        } else {
                            do {
                                obj2 = atomicReference7.get();
                                set2 = (Set) obj2;
                            } while (!e19.cr.S(atomicReference7, obj2, p52.bs.B9(set2, cb9Var.D())));
                            zContains = set2.contains(cb9Var.D());
                        }
                        if (!zContains && !this.B2.BD(strB54)) {
                            dd8 dd8VarX = m.X(cb9Var.D(), dzVarB3);
                            List listBC = m.BC(dzVarB3);
                            if (listBC != null && !listBC.isEmpty()) {
                                AtomicReference atomicReference8 = this.BD;
                                do {
                                    obj12 = atomicReference8.get();
                                } while (!b05.dg.X(atomicReference8, obj12, p52.bk.BL((Map) obj12, new p51.k(cb9Var.D(), listBC))));
                            }
                            AtomicReference atomicReference9 = this.B9;
                            do {
                                obj3 = atomicReference9.get();
                            } while (!b05.dg.X(atomicReference9, obj3, d37.b5.T(cb9Var.D(), strB54, (Map) obj3)));
                            if (dd8VarX != null) {
                                this.BH.C(strB54, dzVarB3.B53());
                            }
                            AtomicReference atomicReference10 = this.BQ;
                            do {
                                obj4 = atomicReference10.get();
                                set3 = (Set) obj4;
                                strD = cb9Var.D();
                            } while (!e19.cr.S(atomicReference10, obj4, z12 ? p52.bs.B9(set3, strD) : p52.bs.B5(set3, strD)));
                            if (z10) {
                                AtomicReference atomicReference11 = this.BB;
                                do {
                                    obj11 = atomicReference11.get();
                                } while (!b05.dg.X(atomicReference11, obj11, d37.b5.T(cb9Var.D(), strB54, (Map) obj11)));
                            } else {
                                synchronized (this.B6) {
                                    if (cv8VarB6 != null) {
                                        S(strB54, cb9Var.D());
                                        atomicReference = this.B5;
                                        do {
                                            obj5 = atomicReference.get();
                                            mapBL = (Map) obj5;
                                            if (!mapBL.containsKey(strB54)) {
                                                mapBL = p52.bk.BL(mapBL, new p51.k(strB54, p90.b9.C()));
                                            }
                                        } while (!b05.dg.X(atomicReference, obj5, mapBL));
                                        ((p90.b0) ((p90.z) p52.bk.B9(mapBL, strB54))).C5(cb9Var.D());
                                    } else {
                                        if (ct4VarB5 != null) {
                                            try {
                                                if (F(cb9Var.D(), strB54, dzVarB3.B41())) {
                                                    S(strB54, cb9Var.D());
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        atomicReference = this.B5;
                                        do {
                                            obj5 = atomicReference.get();
                                            mapBL = (Map) obj5;
                                            if (!mapBL.containsKey(strB54)) {
                                                mapBL = p52.bk.BL(mapBL, new p51.k(strB54, p90.b9.C()));
                                            }
                                        } while (!b05.dg.X(atomicReference, obj5, mapBL));
                                        ((p90.b0) ((p90.z) p52.bk.B9(mapBL, strB54))).C5(cb9Var.D());
                                    }
                                }
                            }
                            if (dd8VarX != null) {
                                this.B1.G(dd8VarX);
                                return p51.b2.B;
                            }
                            if (CD.contains(dzVarB3.B53())) {
                                g59.b1 b1Var = g59.b1.B;
                                g59.b1.C("Interactive can_use_tool input unreadable; generic card", new g59.b2[0], "Log");
                            }
                            t tVarB = m.B(dzVarB3);
                            j18.cd cdVarZ = i93.cc.Z(dzVarB3.B40(), dzVarB3.B38());
                            k27.j jVarC8 = null;
                            if (!z) {
                                Set set8 = k27.j.JX;
                                jVarC8 = j78.bj.C8(dzVarB3.B53(), dzVarB3.B49(), dzVarB3.B47(), dzVarB3.B41());
                            }
                            if (!z && jVarC8 == null) {
                                Set set9 = k27.j.JX;
                                if (j78.bj.BP(dzVarB3.B53(), dzVarB3.B49(), dzVarB3.B47())) {
                                    g59.b1 b1Var2 = g59.b1.B;
                                    g59.b1.C("Ignored the credential form on request_credential; the card can only decline", new g59.b2[0], "Log");
                                }
                            }
                            p92.k kVar = this.B1;
                            String strD5 = cb9Var.D();
                            if (tVarB == null || (strB53 = tVarB.QS()) == null) {
                                strB53 = dzVarB3.B53();
                            }
                            String strB55 = dzVarB3.B53();
                            String strL = m.L(dzVarB3);
                            String strX0 = dzVarB3.X0();
                            String title = dzVarB3.getTitle();
                            if (title == null) {
                                title = m.N(dzVarB3);
                            }
                            String description = dzVarB3.getDescription();
                            String strS = m.S(dzVarB3);
                            String strT = m.T(dzVarB3);
                            rt rtVarM = z ? null : m.M(dzVarB3);
                            String strW2 = m.W(dzVarB3);
                            String strV = m.V(dzVarB3);
                            k32.cz czVar = strV != null ? new k32.cz(strV) : null;
                            if (z) {
                                czVar = null;
                            }
                            String str2 = czVar != null ? czVar.B : null;
                            cq8 cq8VarP = m.P(dzVarB3);
                            if (!z) {
                                z13 = m.B0(dzVarB3);
                            }
                            dz0 dz0VarZ = i94.b.Z(dzVarB3.B50());
                            cx8 cx8VarB1 = i90.h.B1(dzVarB3.B46());
                            List listB48 = dzVarB3.B48();
                            String strB42 = dzVarB3.B42();
                            Map mapB41 = dzVarB3.B41();
                            boolean z16 = true;
                            if (listBC != null && !listBC.isEmpty()) {
                                z16 = false;
                            }
                            boolean z17 = !z16;
                            String strB38 = tVarB != null ? tVarB.B38() : null;
                            String strF = cb9Var.F();
                            String strBV = cdVarZ != null ? cdVarZ.BV() : null;
                            if (z) {
                                bool = null;
                            } else if (cdVarZ != null) {
                                bool = Boolean.TRUE;
                            } else {
                                bool = Boolean.FALSE;
                                if (!i93.cc.B6(dzVarB3.B40())) {
                                    bool = null;
                                }
                            }
                            p79.v vVar = x6.K0;
                            x6 x6VarB0 = i93.cc.B0(dzVarB3.B40(), dzVarB3.B39(), dzVarB3.B53());
                            boolean zH2 = p70.q.H(dzVarB3.B45(), q14.p.D("write_tools_always_allow_off"));
                            boolean zH3 = p70.q.H(dzVarB3.B43(), q14.p.B(Boolean.TRUE));
                            cx1 cx1VarBB = i94.cs.BB(dzVarB3.B44());
                            c91 c91VarBB = i93.p.BB(dzVarB3.B40(), dzVarB3.B38());
                            boolean zContains2 = ((Set) this.BG.get()).contains(strB54);
                            t4 t4Var = sv.CH;
                            String strB56 = dzVarB3.B53();
                            if (strB56 == null) {
                                t4Var = null;
                            } else {
                                if (!k27.b.Q(strB56)) {
                                    strB56 = null;
                                }
                                if (strB56 == null) {
                                    t4Var = null;
                                } else if (z) {
                                    sp spVar = t4.JF;
                                    q14.n nVarB49 = dzVarB3.B49();
                                    q14.n nVarB47 = dzVarB3.B47();
                                    Map mapB42 = dzVarB3.B41();
                                    spVar.getClass();
                                    t4 t4VarD = sp.D(strB56, nVarB49, nVarB47, mapB42);
                                    if (t4VarD != null) {
                                        t4Var = t4VarD;
                                    }
                                }
                            }
                            kVar.G(new dc8(strD5, strB54, strB53, strB55, strL, strX0, title, description, strS, strT, rtVarM, strW2, str2, cq8VarP, z13, dz0VarZ, cx8VarB1, listB48, cm8VarQ, cv3VarR, strB42, mapB41, z17, strB38, strF, strBV, bool, x6VarB0, zH2, zH3, cx1VarBB, c91VarBB, cv8VarB6, ct4VarB5, jVarC8, zContains2, t4Var, j18.nk.G(cb9Var), z12));
                            AtomicReference atomicReference12 = this.BN;
                            if (z) {
                                do {
                                    obj10 = atomicReference12.get();
                                } while (!e19.cr.S(atomicReference12, obj10, p52.bs.B9((Set) obj10, cb9Var.D())));
                            } else {
                                do {
                                    obj6 = atomicReference12.get();
                                } while (!e19.cr.S(atomicReference12, obj6, p52.bs.B5((Set) obj6, cb9Var.D())));
                            }
                            AtomicReference atomicReference13 = this.BP;
                            do {
                                obj7 = atomicReference13.get();
                                set4 = (Set) obj7;
                                strD2 = cb9Var.D();
                            } while (!e19.cr.S(atomicReference13, obj7, z11 ? p52.bs.B5(set4, strD2) : p52.bs.B9(set4, strD2)));
                            if (!z) {
                                AtomicReference atomicReference14 = this.BS;
                                do {
                                    obj9 = atomicReference14.get();
                                } while (!b05.dg.X(atomicReference14, obj9, p52.bk.BL((Map) obj9, new p51.k(new p51.k(cb9Var.D(), strB54), dzVarB3.B41()))));
                            }
                            AtomicReference atomicReference15 = this.BR;
                            do {
                                obj8 = atomicReference15.get();
                                set5 = (Set) obj8;
                                strD3 = cb9Var.D();
                            } while (!e19.cr.S(atomicReference15, obj8, z12 ? p52.bs.B9(set5, strD3) : p52.bs.B5(set5, strD3)));
                            return p51.b2.B;
                        }
                        return p51.b2.B;
                    }
                    Object objBD = m.BD(cb9Var);
                    int iN = i97.bj.N((g51.c) objBD);
                    if (iN == 0) {
                        qt qtVar = (qt) objBD;
                        String strB = qtVar.B38().B();
                        AtomicReference atomicReference16 = this.B8;
                        do {
                            obj = atomicReference16.get();
                            set = (Set) obj;
                        } while (!e19.cr.S(atomicReference16, obj, p52.bs.B9(set, qtVar.B38())));
                        if (!set.contains(qtVar.B38())) {
                            g59.b1 b1Var3 = g59.b1.B;
                            g59.b1.C("Unsurfaced request left unanswered", new g59.b2[]{g04.b.BC("kind", g04.b.B1(qtVar.B38()))}, "Log");
                        }
                        g31.j jVar = g31.j.CG;
                        c48.m mVar = g31.l.B;
                        if (mVar != null && mVar.H(jVar)) {
                            mVar.J(jVar, "Claude", d98.fq.B5("Unsurfaced ", strB, " ", cb9Var.D(), "; leaving unanswered"));
                        }
                        return p51.b2.B;
                    }
                    if (iN != 1) {
                        o80.k.X();
                        return null;
                    }
                    qs qsVar = (qs) objBD;
                    String strW3 = W();
                    if (strW3 == null) {
                        return p51.b2.B;
                    }
                    g31.c cVar = g31.c.CG;
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(cVar)) {
                        mVar2.J(cVar, "Claude", ss.N("Unsurfaced can_use_tool ", cb9Var.D(), "; denying"));
                    }
                    dm3 dm3Var = new dm3(this.K.B().D(), new j18.qj(cb9Var.D(), qsVar.B38()));
                    j9 j9Var = this.C;
                    List listS = p52.v.S(dm3Var);
                    vkVar.CJ = cb9Var;
                    vkVar.CH = true;
                    objF = j9Var.F(strW3, listS, null, vkVar);
                    if (objF == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
            }
            cb9Var = (cb9) vkVar.CJ;
            p51.j.F(objF);
            d27.g gVar = (d27.g) objF;
            if (gVar instanceof d27.d) {
                g31.c cVar2 = g31.c.CG;
                c48.m mVar3 = g31.l.B;
                if (mVar3 != null && mVar3.H(cVar2)) {
                    mVar3.J(cVar2, "Claude", "Failed to answer control request: " + cb9Var.D() + ": " + c68.c4.C((d27.d) gVar));
                }
            } else {
                AtomicReference atomicReference17 = this.B7;
                do {
                    obj19 = atomicReference17.get();
                } while (!e19.cr.S(atomicReference17, obj19, p52.bs.B9((Set) obj19, cb9Var.D())));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g31.c cVar3 = g31.c.CG;
            c48.m mVar4 = g31.l.B;
            if (mVar4 != null && mVar4.H(cVar3)) {
                mVar4.J(cVar3, "Claude", j7.b.V("Failed to answer control request: ", cb9Var.D(), ": ", c68.p.N(e14)));
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final Object BH(String str, boolean z, Map map, boolean z8, String str2, String str3, boolean z10, String str4, boolean z11, String str5, String str6, String str7, bn9 bn9Var, l1 l1Var) {
        boolean z12;
        boolean z13;
        Object objB2 = l1Var.CG;
        p51.j.F(objB2);
        if (!l1Var.CJ) {
            String strW = W();
            if (strW == null) {
                return new cm2(new IllegalStateException("Not connected to a session"), (d27.d) null, (String) null, 14);
            }
            cm2 cm2VarB5 = B5(strW, str3, str, z, map, z11);
            if (cm2VarB5 != null) {
                return cm2VarB5;
            }
            if (z8 && str6 == null && ((Set) this.BF.get()).contains(str3)) {
                z12 = ((Set) this.BG.get()).contains(str) ? false : true;
            }
            if (z8) {
                z13 = z12 ? false : true;
            }
            e01.g gVar = new e01.g(z, z8, (byte) 3);
            k5 k5Var = new k5(z12, str2, this, str3, z10, str, z, map, str7, z8, str4, str6, str5, bn9Var);
            l1Var.CJ = true;
            objB2 = B2("sendBridgeToolApproval", strW, str3, str, z13, gVar, k5Var, new d72.mb(this, l1Var, (byte) 4));
            p59.b bVar = p59.b.CF;
            if (objB2 == bVar) {
                return bVar;
            }
        }
        cm4 cm4Var = (cm4) objB2;
        return cm4Var instanceof cm2 ? cm2.B38((cm2) cm4Var) : cm4Var;
    }

    public final Object BJ(String str, String str2, j18.qk qkVar, String str3, i82.z zVar) {
        g31.c cVar = g31.c.CG;
        Object objF = zVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (zVar.CH) {
                str3 = (String) zVar.CK;
                str2 = (String) zVar.CJ;
                p51.j.F(objF);
            } else {
                p51.j.F(objF);
                dm3 dm3Var = new dm3(this.K.B().D(), new j18.qj(str2, qkVar));
                j9 j9Var = this.C;
                List listS = p52.v.S(dm3Var);
                zVar.CJ = str2;
                zVar.CK = str3;
                zVar.CH = true;
                objF = j9Var.F(str, listS, null, zVar);
                if (objF == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objF;
            int iB2 = c68.p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 == 0) {
                return new cm3(str2);
            }
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(cVar)) {
                mVar.J(cVar, "Claude", "Failed to send " + str3 + ": " + c68.c4.C((d27.d) gVar));
            }
            return new cm2(new Exception(i93.c4.CJ((d27.d) gVar)), (d27.d) gVar, str2, 8);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            c48.m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(cVar)) {
                mVar2.J(cVar, "Claude", j7.b.V("Failed to send ", str3, ": ", c68.p.N(e14)));
            }
            return new cm2(e14, (d27.d) null, (String) null, 14);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
    
        if (r2 == r3) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BK(h91.cl r15) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BK(h91.cl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d0 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02e2 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0300 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x033b A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:134:0x034a A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0363  */
    /* JADX WARN: Code duplicated, block: B:142:0x0377 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, LOOP:3: B:141:0x0375->B:142:0x0377, LOOP_END, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:145:0x038d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0390 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:149:0x039a  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a0 A[Catch: Exception -> 0x02bd, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03c6 A[Catch: Exception -> 0x03cf, CancellationException -> 0x0516, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03dc A[Catch: Exception -> 0x041c, CancellationException -> 0x0516, TRY_ENTER, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:173:0x041f A[Catch: Exception -> 0x041c, CancellationException -> 0x0516, TRY_ENTER, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0464 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0466 A[Catch: Exception -> 0x04a8, CancellationException -> 0x0516, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:188:0x04aa A[Catch: Exception -> 0x04a8, CancellationException -> 0x0516, TRY_ENTER, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:190:0x04b0 A[Catch: Exception -> 0x04a8, CancellationException -> 0x0516, TRY_ENTER, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x016c A[Catch: Exception -> 0x01de, CancellationException -> 0x0516, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x017a A[Catch: Exception -> 0x01cf, CancellationException -> 0x0516, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x0516, blocks: (B:16:0x005e, B:184:0x04a5, B:21:0x0086, B:178:0x045b, B:179:0x045d, B:182:0x0466, B:188:0x04aa, B:190:0x04b0, B:191:0x04b5, B:26:0x00ae, B:167:0x0416, B:29:0x00e7, B:87:0x024a, B:88:0x0255, B:89:0x025d, B:91:0x0263, B:97:0x0276, B:98:0x027f, B:100:0x0285, B:102:0x0292, B:103:0x0296, B:105:0x029c, B:106:0x02a8, B:114:0x02c7, B:116:0x02d0, B:118:0x02e2, B:119:0x02ec, B:120:0x02fa, B:122:0x0300, B:123:0x0311, B:125:0x031d, B:127:0x0323, B:128:0x032b, B:131:0x033b, B:132:0x0344, B:134:0x034a, B:136:0x0357, B:137:0x035b, B:140:0x0365, B:142:0x0377, B:143:0x0387, B:147:0x0390, B:152:0x03a0, B:153:0x03a2, B:155:0x03b0, B:157:0x03b5, B:159:0x03c6, B:165:0x03dc, B:173:0x041f, B:175:0x0423, B:176:0x0426, B:201:0x04c0, B:202:0x04c3, B:34:0x0132, B:53:0x01c7, B:62:0x01d5, B:45:0x0166, B:47:0x016c, B:48:0x0172, B:50:0x017a, B:68:0x01e1, B:72:0x01e7, B:73:0x0223, B:74:0x0225, B:75:0x022a, B:44:0x0153), top: B:230:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d2  */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01c5 -> B:257:0x01c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object BL(java.lang.String r33, java.util.List r34, java.lang.String r35, java.lang.String r36, j18.b03 r37, j18.b45 r38, j10.hx r39, j18.cj7 r40, boolean r41, boolean r42, boolean r43, boolean r44, j18.tt r45, j03.n r46, j10.l3 r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BL(java.lang.String, java.util.List, java.lang.String, java.lang.String, j18.b03, j18.b45, j10.hx, j18.cj7, boolean, boolean, boolean, boolean, j18.tt, j03.n, j10.l3):java.lang.Object");
    }

    public final Object BN(String str, String str2, Map map, pb pbVar, i82.z zVar) {
        String strW;
        Object obj;
        Map mapBL;
        Object objB2 = zVar.CG;
        p51.j.F(objB2);
        boolean z = zVar.CH;
        pf pfVar = this.M;
        if (z) {
            strW = (String) zVar.CJ;
            pbVar = (pb) zVar.CK;
        } else {
            strW = W();
            if (strW == null) {
                return new cm2(new IllegalStateException("Not connected to a session"), (d27.d) null, (String) null, 14);
            }
            if ((pbVar instanceof p8) && !pfVar.C(strW, ((p8) pbVar).ZV())) {
                return new cm2(new IllegalStateException(), (d27.d) null, (String) null, 14);
            }
            String strZV = pbVar.ZV();
            i99.cj cjVar = new i99.cj((Object) pbVar, (byte) 11);
            h34.kg kgVar = new h34.kg((Object) this, str, str2, (Object) map, (Object) pbVar, (byte) 9);
            zVar.CK = pbVar;
            zVar.CJ = strW;
            zVar.CH = true;
            objB2 = B2("sendSiteAskAnswer", strW, strZV, str, false, cjVar, kgVar, new d72.mb(this, zVar, (byte) 4));
            p59.b bVar = p59.b.CF;
            if (objB2 == bVar) {
                return bVar;
            }
        }
        if (((cm4) objB2) instanceof cm3) {
            String strZV2 = pbVar.ZV();
            String strC1 = j77.z.C1(strW);
            AtomicReference atomicReference = pfVar.C;
            do {
                obj = atomicReference.get();
                mapBL = (Map) obj;
                pd pdVar = (pd) e8.l.N(strC1, mapBL);
                if (pdVar != null) {
                    mapBL = p52.bk.BL(mapBL, new p51.k(new k32.f5(strC1), pd.B38(pdVar, p52.bk.BF(pdVar.B39(), strZV2))));
                }
            } while (!e19.cr.T(atomicReference, obj, mapBL));
        }
        return objB2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0140, code lost:
    
        if (r3 == r4) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BP(java.lang.String r33, boolean r34, boolean r35, j18.b45 r36, java.util.Map r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, e38.gl r41) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BP(java.lang.String, boolean, boolean, j18.b45, java.util.Map, java.lang.String, java.lang.String, java.lang.String, e38.gl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (((j10.k9) r3).B40() != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum BQ(java.lang.String r13, j10.l1 r14) {
        /*
            r12 = this;
            java.lang.Object r3 = r14.CG
            p51.j.F(r3)
            boolean r0 = r14.CJ
            if (r0 != 0) goto L25
            j18.px r1 = j18.pn.N(r13)
            r0 = 1
            r14.CJ = r0
            r0 = r12
            r10 = r14
            r2 = 20000(0x4e20, double:9.8813E-320)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 1020(0x3fc, float:1.43E-42)
            java.lang.Object r3 = J(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11)
            p59.b r0 = p59.b.CF
            if (r3 != r0) goto L25
            return r0
        L25:
            j10.kd r3 = (j10.kd) r3
            j10.k8 r0 = j10.k8.CH
            boolean r0 = p70.q.H(r3, r0)
            if (r0 != 0) goto L99
            boolean r0 = r3 instanceof j10.k9
            if (r0 == 0) goto L3c
            j10.k9 r3 = (j10.k9) r3
            boolean r0 = r3.B40()
            if (r0 == 0) goto L99
            goto L96
        L3c:
            j10.kc r0 = j10.kc.CH
            boolean r0 = p70.q.H(r3, r0)
            if (r0 != 0) goto L96
            boolean r0 = r3 instanceof j10.kb
            if (r0 == 0) goto L9c
            j10.kb r3 = (j10.kb) r3
            j18.cc0$b r0 = r3.B38()
            boolean r0 = r0.B42()
            if (r0 == 0) goto L99
            j18.cc0$b r0 = r3.B38()
            q14.n r0 = r0.B41()
            boolean r1 = r0 instanceof q14.b4
            if (r1 == 0) goto L63
            q14.b4 r0 = (q14.b4) r0
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 == 0) goto L6f
            java.lang.String r1 = "send_now"
            java.lang.Object r0 = r0.get(r1)
            q14.n r0 = (q14.n) r0
            goto L70
        L6f:
            r0 = 0
        L70:
            boolean r1 = r0 instanceof q14.b9
            if (r1 == 0) goto L78
            q14.b9 r0 = (q14.b9) r0
            goto L79
        L78:
            r0 = 0
        L79:
            r1 = 0
            if (r0 == 0) goto L80
            java.lang.String r1 = q14.p.J(r0)
        L80:
            java.lang.String r0 = "stopped"
            boolean r0 = p70.q.H(r1, r0)
            if (r0 == 0) goto L8b
            j10.ht r0 = j10.ht.CF
            return r0
        L8b:
            java.lang.String r0 = "delivering"
            boolean r0 = p70.q.H(r1, r0)
            if (r0 == 0) goto L96
            j10.ht r0 = j10.ht.CG
            return r0
        L96:
            j10.ht r0 = j10.ht.CH
            return r0
        L99:
            j10.ht r0 = j10.ht.CJ
            return r0
        L9c:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BQ(java.lang.String, j10.l1):java.lang.Enum");
    }

    public final void BR(j11.c cVar) {
        this.X = cVar;
    }

    public final void BS(f16.kk kkVar) {
        this.Z = kkVar;
    }

    public final dm2 BT(b45 b45Var) {
        g73.b bVar = this.K;
        return new dm2(bVar.B().D(), bVar.B().D(), j18.pn.P(b45Var.B()));
    }

    public final void BV(List list, LinkedHashSet linkedHashSet) {
        Object obj;
        Set set;
        ArrayList arrayList;
        AtomicReference atomicReference = this.BC;
        do {
            obj = atomicReference.get();
            set = (Set) obj;
            arrayList = new ArrayList();
            for (Object obj2 : linkedHashSet) {
                if (!j18.c1.F((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
        } while (!e19.cr.S(atomicReference, obj, p52.bs.B8(set, arrayList)));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            if (!j18.c1.F(((bq5) obj3).B42())) {
                arrayList2.add(obj3);
            }
        }
        this.BL = arrayList2;
        if (list.isEmpty()) {
            return;
        }
        this.BW.G(p51.b2.B);
    }

    public final boolean BW(String str, String str2) {
        p58.k kVar = (p90.z) ((Map) this.B5.get()).get(str2);
        return kVar != null && ((p90.cm) kVar).S() && p70.q.H(((p90.b0) kVar).BD(), str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0110  */
    /* JADX WARN: Code duplicated, block: B:50:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:60:0x0071 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[PHI: r7 r8 r13 r14
      PHI (r7v3 java.util.Iterator) = (r7v0 java.util.Iterator), (r7v1 java.util.Iterator), (r7v7 java.util.Iterator) binds: [B:11:0x0040, B:55:0x015a, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      PHI (r8v3 h34.gf) = (r8v0 h34.gf), (r8v1 h34.gf), (r8v7 h34.gf) binds: [B:11:0x0040, B:55:0x015a, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      PHI (r13v4 java.util.HashSet) = (r13v1 java.util.HashSet), (r13v2 java.util.HashSet), (r13v8 java.util.HashSet) binds: [B:11:0x0040, B:55:0x015a, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      PHI (r14v3 boolean) = (r14v0 boolean), (r14v1 boolean), (r14v4 boolean) binds: [B:11:0x0040, B:55:0x015a, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x015a -> B:12:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object BX(java.util.List r13, boolean r14, h44.r r15) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BX(java.util.List, boolean, h44.r):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
    
        if (((j10.k9) r3).B40() != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum BZ(java.lang.String r13, j10.l1 r14) {
        /*
            r12 = this;
            java.lang.Object r3 = r14.CG
            p51.j.F(r3)
            boolean r0 = r14.CJ
            if (r0 != 0) goto L2a
            j18.b34 r0 = new j18.b34
            r0.<init>(r13)
            j18.pq r1 = r0.B4()
            r0 = 1
            r14.CJ = r0
            r0 = r12
            r10 = r14
            r2 = 15000(0x3a98, double:7.411E-320)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 1020(0x3fc, float:1.43E-42)
            java.lang.Object r3 = J(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11)
            p59.b r0 = p59.b.CF
            if (r3 != r0) goto L2a
            return r0
        L2a:
            j10.kd r3 = (j10.kd) r3
            j10.k8 r0 = j10.k8.CH
            boolean r0 = p70.q.H(r3, r0)
            if (r0 != 0) goto L5c
            boolean r0 = r3 instanceof j10.k9
            if (r0 == 0) goto L41
            j10.k9 r3 = (j10.k9) r3
            boolean r0 = r3.B40()
            if (r0 == 0) goto L5c
            goto L49
        L41:
            j10.kc r0 = j10.kc.CH
            boolean r0 = p70.q.H(r3, r0)
            if (r0 == 0) goto L4c
        L49:
            j10.qf r0 = j10.qf.CH
            return r0
        L4c:
            boolean r0 = r3 instanceof j10.kb
            if (r0 == 0) goto L8c
            j10.kb r3 = (j10.kb) r3
            j18.cc0$b r0 = r3.B38()
            boolean r0 = r0.B42()
            if (r0 != 0) goto L5f
        L5c:
            j10.qf r0 = j10.qf.CJ
            return r0
        L5f:
            j18.cc0$b r0 = r3.B38()
            q14.n r0 = r0.B41()
            boolean r1 = r0 instanceof q14.b4
            if (r1 == 0) goto L6e
            q14.b4 r0 = (q14.b4) r0
            goto L6f
        L6e:
            r0 = 0
        L6f:
            r1 = 0
            if (r0 == 0) goto L7a
            java.lang.String r1 = "cancelled"
            java.lang.Object r1 = r0.get(r1)
            q14.n r1 = (q14.n) r1
        L7a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            q14.b9 r0 = q14.p.B(r0)
            boolean r0 = p70.q.H(r1, r0)
            if (r0 == 0) goto L89
            j10.qf r0 = j10.qf.CF
            return r0
        L89:
            j10.qf r0 = j10.qf.CG
            return r0
        L8c:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.BZ(java.lang.String, j10.l1):java.lang.Enum");
    }

    public final Object D(String str, List list, p93.cf cfVar, p69.b bVar, i97.k2 k2Var) {
        e32.br brVar;
        Object objJ = k2Var.CG;
        p51.j.F(objJ);
        byte b = k2Var.CJ;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            brVar = new e32.br(new p70.b2(), bVar, (byte) 2);
            j18.q5 q5VarR = j18.pn.R(str, list);
            l8 l8VarZ = i93.c4.Z(cfVar);
            k2Var.CK = brVar;
            k2Var.CJ = (byte) 1;
            objJ = J(this, q5VarR, 120000L, false, l8VarZ, null, null, brVar, null, k2Var, 724);
            if (objJ != bVar2) {
            }
        }
        brVar = (e32.br) k2Var.CK;
        if (b != 1) {
            return objJ;
        }
        kd kdVar = (kd) objJ;
        if (p70.q.H(kdVar, k8.CH)) {
            return dj5.CH;
        }
        if ((kdVar instanceof k9) || p70.q.H(kdVar, kc.CH)) {
            return dj3.CH;
        }
        if (!(kdVar instanceof kb)) {
            o80.k.X();
            return null;
        }
        cc0.b bVarB38 = ((kb) kdVar).B38();
        brVar.invoke();
        p90.b4 b4Var = this.F.getDefault();
        kp kpVar = new kp(bVarB38);
        k2Var.CK = null;
        k2Var.CJ = (byte) 2;
        Object objBX = p90.b9.BX(b4Var, kpVar, k2Var);
        return objBX == bVar2 ? bVar2 : objBX;
    }

    public final boolean F(String str, String str2, Map map) {
        Map map2 = (Map) this.BS.get();
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            p51.k kVar = (p51.k) entry.getKey();
            Map map3 = (Map) entry.getValue();
            if (p70.q.H(kVar.CG, str2) && !p70.q.H(kVar.CF, str) && !p70.q.H(map3, map)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r2 != r3) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r5v1, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(p69.g r5, i97.k2 r6) {
        /*
            r4 = this;
            java.lang.Object r2 = r6.CG
            p51.j.F(r2)
            byte r0 = r6.CJ
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L16
            java.lang.Object r5 = r6.CK
            g51.f r5 = (g51.f) r5
            if (r0 == r1) goto L13
            return r2
        L13:
            p69.g r5 = (p69.g) r5
            goto L27
        L16:
            j11.c r4 = r4.X
            if (r4 == 0) goto L2c
            r0 = r5
            g51.f r0 = (g51.f) r0
            r6.CK = r0
            r6.CJ = r1
            java.lang.Object r2 = r4.D(r5, r6)
            if (r2 == r3) goto L38
        L27:
            d27.g r2 = (d27.g) r2
            if (r2 == 0) goto L2c
            return r2
        L2c:
            r0 = 0
            r6.CK = r0
            r0 = 2
            r6.CJ = r0
            java.lang.Object r0 = r5.invoke(r6)
            if (r0 != r3) goto L39
        L38:
            return r3
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.G(p69.g, i97.k2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0282  */
    /* JADX WARN: Code duplicated, block: B:151:0x0288  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:210:0x0348 A[Catch: all -> 0x039d, Exception -> 0x03a0, CancellationException -> 0x03a2, TRY_LEAVE, TryCatch #44 {CancellationException -> 0x03a2, Exception -> 0x03a0, all -> 0x039d, blocks: (B:208:0x0339, B:210:0x0348, B:214:0x0357, B:222:0x0364, B:258:0x03ad, B:259:0x03b2), top: B:401:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0364 A[Catch: all -> 0x039d, Exception -> 0x03a0, CancellationException -> 0x03a2, TRY_ENTER, TRY_LEAVE, TryCatch #44 {CancellationException -> 0x03a2, Exception -> 0x03a0, all -> 0x039d, blocks: (B:208:0x0339, B:210:0x0348, B:214:0x0357, B:222:0x0364, B:258:0x03ad, B:259:0x03b2), top: B:401:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0390  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ad A[Catch: all -> 0x039d, Exception -> 0x03a0, CancellationException -> 0x03a2, TRY_ENTER, TryCatch #44 {CancellationException -> 0x03a2, Exception -> 0x03a0, all -> 0x039d, blocks: (B:208:0x0339, B:210:0x0348, B:214:0x0357, B:222:0x0364, B:258:0x03ad, B:259:0x03b2), top: B:401:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0433  */
    /* JADX WARN: Code duplicated, block: B:323:0x0456  */
    /* JADX WARN: Code duplicated, block: B:382:0x031c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0276, code lost:
    
        if (r3 != r18) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02c1, code lost:
    
        if (r3 != r18) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x036d, code lost:
    
        if (r3 != r18) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x040d, code lost:
    
        if (r3 == r18) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01fd, code lost:
    
        if (r3 != r18) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [p90.b0, p90.z] */
    /* JADX WARN: Type inference failed for: r15v1, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v10, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v11, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v12, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v13, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r24v0, types: [j10.l6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v2, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r26v2, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r2v0, types: [j10.gn] */
    /* JADX WARN: Type inference failed for: r2v11, types: [p90.z] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(j18.q8 r25, long r26, boolean r28, p93.p r29, boolean r30, boolean r31, java.lang.String r32, java.lang.String r33, p69.b r34, j10.kf r35, j10.kq r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.l6.H(j18.q8, long, boolean, p93.p, boolean, boolean, java.lang.String, java.lang.String, p69.b, j10.kf, j10.kq):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [char, int] */
    public final Object K(j18.q8 q8Var, g59.m mVar, long j, String str, kf kfVar, kr krVar) {
        Object obj;
        j18.q8 q8Var2 = q8Var;
        long j30 = j;
        g59.m mVar2 = mVar;
        j18.qg qgVar = j18.qg.CH;
        j18.qc qcVar = j18.qc.CH;
        g31.j jVar = g31.j.CG;
        Object objJ = krVar.CJ;
        p59.b bVar = p59.b.CF;
        p51.j.F(objJ);
        if (krVar.CL) {
            j30 = krVar.CH;
            mVar2 = krVar.CG;
            obj = (j18.q8) krVar.CF;
        } else {
            krVar.CF = (g51.c) q8Var2;
            krVar.CG = mVar;
            krVar.CH = (int) j30;
            krVar.CL = true;
            objJ = J(this, q8Var2, j30, false, null, null, str, null, kfVar, krVar, 380);
            obj = q8Var2;
            if (objJ == bVar) {
                return bVar;
            }
        }
        kd kdVar = (kd) objJ;
        if (p70.q.H(kdVar, k8.CH)) {
            c48.m mVar3 = g31.l.B;
            if (mVar3 != null && mVar3.H(jVar)) {
                mVar3.J(jVar, "Claude", mVar2 + " dropped: not connected");
                return qcVar;
            }
        } else {
            if (!(kdVar instanceof k9)) {
                if (p70.q.H(kdVar, kc.CH)) {
                    c48.m mVar4 = g31.l.B;
                    if (mVar4 != null && mVar4.H(jVar)) {
                        mVar4.J(jVar, "Claude", "No verdict for " + mVar2 + " within " + j30 + "ms");
                        return qgVar;
                    }
                } else {
                    if (!(kdVar instanceof kb)) {
                        o80.k.X();
                        return null;
                    }
                    kb kbVar = (kb) kdVar;
                    if (kbVar.B38().B42()) {
                        return j18.qf.CH;
                    }
                    if (!(obj instanceof j18.q4) || !jt.J(kbVar.B38())) {
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.C("control request refused", new g59.b2[]{g04.b.BC("request", mVar2)}, "Log");
                        return j18.qd.CH;
                    }
                }
                return qgVar;
            }
            g31.c cVar = g31.c.CG;
            c48.m mVar5 = g31.l.B;
            if (mVar5 != null && mVar5.H(cVar)) {
                mVar5.J(cVar, "Claude", "Failed to send " + mVar2 + ": " + ((k9) kdVar).B41());
            }
        }
        return qcVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    public final Object M(String str, e64.m mVar) {
        p90.z zVarC;
        Object obj;
        Map map;
        Map mapBL;
        int i;
        g31.j jVar;
        c48.m mVar2;
        Object objBZ = mVar.CH;
        p59.b bVar = p59.b.CF;
        if (mVar.CJ) {
            i = mVar.CG;
            zVarC = (p90.z) mVar.CL;
            str = (String) mVar.CK;
            try {
                p51.j.F(objBZ);
                try {
                    return (String) objBZ;
                } catch (TimeoutCancellationException e) {
                    e = e;
                    if (i != 0) {
                        R(str, zVarC);
                    }
                    jVar = g31.j.CG;
                    mVar2 = g31.l.B;
                    if (mVar2 != null) {
                        mVar2.J(jVar, "Claude", ss.N("No control_request_id for toolUseId=", str, "; failing the decision instead of fabricating one"));
                    }
                    i90.l.B4(e, "control_request_id await timed out; decision send failed");
                    return null;
                } catch (CancellationException e14) {
                    e = e14;
                    if (i != 0) {
                        R(str, zVarC);
                    }
                    throw e;
                }
            } catch (TimeoutCancellationException e97) {
                e = e97;
                if (i != 0) {
                    R(str, zVarC);
                }
                jVar = g31.j.CG;
                mVar2 = g31.l.B;
                if (mVar2 != null) {
                    mVar2.J(jVar, "Claude", ss.N("No control_request_id for toolUseId=", str, "; failing the decision instead of fabricating one"));
                }
                i90.l.B4(e, "control_request_id await timed out; decision send failed");
                return null;
            } catch (CancellationException e100) {
                e = e100;
                if (i != 0) {
                    R(str, zVarC);
                }
                throw e;
            }
        }
        p51.j.F(objBZ);
        zVarC = p90.b9.C();
        AtomicReference atomicReference = this.B5;
        do {
            obj = atomicReference.get();
            map = (Map) obj;
            mapBL = map;
            if (!map.containsKey(str)) {
                mapBL = p52.bk.BL(map, new p51.k(str, zVarC));
            }
        } while (!b05.dg.X(atomicReference, obj, mapBL));
        p90.z zVar = (p90.z) map.get(str);
        if (zVar != null) {
            zVarC = zVar;
        }
        i = zVar == null ? 1 : 0;
        try {
            rp rpVar = new rp(zVarC, (byte) 5);
            mVar.CK = str;
            mVar.CL = zVarC;
            mVar.CG = i;
            mVar.CJ = true;
            objBZ = p90.b9.BZ(5000L, rpVar, mVar);
            if (objBZ == bVar) {
                return bVar;
            }
            return (String) objBZ;
        } catch (TimeoutCancellationException e101) {
            e = e101;
            if (i != 0) {
                R(str, zVarC);
            }
            jVar = g31.j.CG;
            mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(jVar)) {
                mVar2.J(jVar, "Claude", ss.N("No control_request_id for toolUseId=", str, "; failing the decision instead of fabricating one"));
            }
            i90.l.B4(e, "control_request_id await timed out; decision send failed");
            return null;
        } catch (CancellationException e102) {
            e = e102;
            if (i != 0) {
                R(str, zVarC);
            }
            throw e;
        }
    }

    public final void N(String str, String str2) {
        p90.b9.BF(this.P, null, 0, new h34.km((Object) this, (Object) str, (Object) new dm1(this.K.B().D(), str2), (byte) 19), 3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    public final p93.p P(String str, boolean z, int i, boolean z8, int i24, p83.j jVar) {
        boolean z10;
        g3 g3VarF;
        ft ftVar;
        boolean z11;
        String strW = W();
        String strB4 = strW != null ? strW.equals(str) : false ? this.B2.B4() : null;
        if (W() != null) {
            String strW2 = W();
            if (!(strW2 != null ? strW2.equals(str) : false)) {
                p52.b9 b9Var = p52.b9.CF;
                this.BL = b9Var;
                AtomicReference atomicReference = this.BN;
                p52.bc_ bc_Var = p52.bc_.CF;
                atomicReference.set(bc_Var);
                this.BP.set(bc_Var);
                this.BQ.set(bc_Var);
                this.BR.set(bc_Var);
                AtomicReference atomicReference2 = this.BS;
                p52.bb bbVar = p52.bb.CF;
                atomicReference2.set(bbVar);
                this.BC.set(bc_Var);
                this.BB.set(bbVar);
                this.BK.C();
                this.C7.D(b9Var);
                this.C9 = new f91.q((byte) 2);
            }
        }
        this.B4.setValue(new k32.f5(str));
        g21.k kVar = ((j11.bk) this.G).B;
        j09.b.C.getClass();
        boolean zN = g21.p.N(kVar, j09.b.BB());
        if (i24 == 2) {
            z10 = zN;
        }
        g6 g6Var = this.Q;
        if (g6Var == null) {
            g3VarF = null;
        } else {
            if (z10) {
                z11 = this.T ? false : true;
            }
            g3VarF = g6Var.F(str, z11);
            if (g3VarF != null) {
                long jB = this.L.B() - g3VarF.F();
                p80.h hVar = p80.j.CG;
                if (jB >= p80.j.P(p80.l.W(1, p80.m.DAYS))) {
                    g3VarF = null;
                }
            } else {
                g3VarF = null;
            }
        }
        g3 g3Var = (g3) this.C4.get();
        if (g3Var == null) {
            g3Var = g3VarF;
        } else {
            if (!p70.q.H(g3Var.G(), str) || !z10) {
                g3Var = null;
            }
            if (g3Var == null) {
                g3Var = g3VarF;
            }
        }
        AtomicReference atomicReference3 = new AtomicReference(null);
        this.C4 = atomicReference3;
        this.B2 = new js(this.L, this.K, strB4, this.V, i, new i79.b4(new HashSet(), this, k26.b0.B4(str) ? "" : g18.g.B(str)), this.N.D, z8, this.W, jVar);
        this.B3++;
        p92.k kVarB = m90.jm.B(Integer.MAX_VALUE, 0, null, 6);
        this.B1 = kVarB;
        this.T = true;
        ft ftVar2 = (ft) this.C6.getAndSet(null);
        if (ftVar2 != null && ftVar2.F() && g3Var == null) {
            ftVar = ftVar2;
            if (!p70.q.H(ftVar2.D(), str)) {
                ftVar = null;
            }
        } else {
            ftVar = null;
        }
        if (ftVar == null && ftVar2 != null) {
            ftVar2.B();
        }
        p93.d dVarJ = p93.v.J(new d44.dd((Object) this.H, (Object) new b14.k(str, z, zN, g3Var, ftVar, new d((Object) atomicReference3, (Object) this, (byte) 4)), (Object) this.C7, false, (byte) 19));
        p93.p cgVar = dVarJ;
        if (k26.b0.B4(str)) {
            cgVar = new p93.cg(new g32.b(dVarJ, (p58.f) null, kVarB));
        }
        return p93.v.BB(p93.v.H(p93.br.C(cgVar, p93.v.BH(kVarB)), Integer.MAX_VALUE), this.F.C());
    }

    public final Object Q(q14.n nVar, String str, vk vkVar) {
        Object objBX = vkVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (vkVar.CH) {
                str = (String) vkVar.CJ;
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                p90.b4 b4Var = this.F.getDefault();
                l0 l0Var = new l0(this, nVar, (byte) 0);
                vkVar.CJ = str;
                vkVar.CH = true;
                objBX = p90.b9.BX(b4Var, l0Var, vkVar);
                if (objBX == bVar) {
                    return bVar;
                }
            }
            dp5 dp5Var = (dp5) objBX;
            if (dp5Var.B38() != null && !p70.q.H(dp5Var.B38(), str)) {
                return new dp0(null);
            }
            return new dp2(dp5Var);
        } catch (IllegalArgumentException e) {
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CJ, "TaskOutputTail", p70.b8.B(e.getClass()).D());
            return dp3.CH;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(String str, p90.z zVar) {
        Object obj;
        Map mapBF;
        synchronized (this.B6) {
            try {
                AtomicReference atomicReference = this.B5;
                do {
                    obj = atomicReference.get();
                    mapBF = (Map) obj;
                    if (mapBF.get(str) == zVar && !((p90.cm) zVar).S()) {
                        mapBF = p52.bk.BF(mapBF, str);
                    }
                } while (!b05.dg.X(atomicReference, obj, mapBF));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void S(String str, String str2) {
        AtomicReference atomicReference;
        Object obj;
        LinkedHashMap linkedHashMap;
        Object obj2;
        do {
            atomicReference = this.B9;
            obj = atomicReference.get();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String str3 = (String) entry.getKey();
                if (!p70.q.H((String) entry.getValue(), str) || p70.q.H(str3, str2)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!h75.kt.R(atomicReference, obj, linkedHashMap));
        AtomicReference atomicReference2 = this.B5;
        p58.k kVar = (p90.z) ((Map) atomicReference2.get()).get(str);
        if (kVar == null || !((p90.cm) kVar).S() || p70.q.H(((p90.b0) kVar).BD(), str2)) {
            return;
        }
        do {
            obj2 = atomicReference2.get();
        } while (!b05.dg.X(atomicReference2, obj2, p52.bk.BF((Map) obj2, str)));
    }

    public final Object T(String str, String str2, d54.d1 d1Var, l1 l1Var) {
        tx txVar;
        q14.n nVarB41;
        v2 v2Var = v2.CH;
        v6 v6Var = v6.CH;
        Object objJ = l1Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objJ);
        if (!l1Var.CJ) {
            j18.pr prVarD = j18.pn.D(str, str2);
            l1Var.CJ = true;
            objJ = J(this, prVarD, 60000L, false, d1Var, null, null, null, null, l1Var, 996);
            if (objJ == bVar) {
                return bVar;
            }
        }
        kd kdVar = (kd) objJ;
        if (!p70.q.H(kdVar, k8.CH)) {
            if (kdVar instanceof k9) {
                if (!((k9) kdVar).B40()) {
                }
            } else if (!p70.q.H(kdVar, kc.CH)) {
                if (!(kdVar instanceof kb)) {
                    o80.k.X();
                    return null;
                }
                kb kbVar = (kb) kdVar;
                cc0.b bVarB38 = kbVar.B38();
                if (!bVarB38.B42()) {
                    bVarB38 = null;
                }
                if (bVarB38 == null || (nVarB41 = bVarB38.B41()) == null) {
                    txVar = null;
                } else {
                    try {
                        txVar = (tx) q15.b1.B0(this.D, nVarB41, i93.b5.C4(), null);
                    } catch (IllegalArgumentException e) {
                        c92.h hVar = c92.k.B;
                        c92.k.B(c92.j.CJ, "ForkConversationPayload", p70.b8.B(e.getClass()).D());
                        txVar = null;
                    }
                }
                if (!kbVar.B38().B42()) {
                    return v1.CH;
                }
                if (txVar == null) {
                    return v6Var;
                }
                if (!txVar.B38()) {
                    return new v4(txVar.B39());
                }
                String strB40 = txVar.B40();
                if (strB40 == null) {
                    return v6Var;
                }
                k32.cm cmVar = k32.cm.B;
                String strF = k32.cm.F(strB40, (String[]) Arrays.copyOf(k32.f5.D, 2));
                if (strF == null) {
                    strF = null;
                }
                String str3 = null;
                if (strF != null) {
                    k32.f5 f5Var = new k32.f5(strF);
                    if (!p70.q.H(f5Var.B, strB40)) {
                        f5Var = null;
                    }
                    if (f5Var != null) {
                        str3 = f5Var.B;
                    }
                }
                k32.f5 f5Var2 = str3 != null ? new k32.f5(str3) : null;
                String str4 = f5Var2 != null ? f5Var2.B : null;
                return str4 != null ? new v3(str4, 0) : v6Var;
            }
            return v6Var;
        }
        return v2Var;
    }

    public final Object V(boolean z, j18.p5 p5Var, p69.b bVar, d37.hj hjVar) {
        q14.n nVarB41;
        Object objJ = hjVar.CH;
        p51.j.F(objJ);
        byte b = hjVar.CJ;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            j18.ps psVarF = j18.pn.F(p5Var);
            hjVar.CG = z;
            hjVar.CJ = (byte) 1;
            objJ = J(this, psVarF, 45000L, z, null, null, null, bVar, null, hjVar, 760);
            if (objJ != bVar2) {
            }
        }
        z = hjVar.CG;
        if (b != 1) {
            return objJ;
        }
        kd kdVar = (kd) objJ;
        if (p70.q.H(kdVar, k8.CH) || (kdVar instanceof k9) || p70.q.H(kdVar, kc.CH)) {
            return j18.nx.CH;
        }
        byte b44 = 0;
        if (!(kdVar instanceof kb)) {
            o80.k.X();
            return null;
        }
        cc0.b bVarB38 = ((kb) kdVar).B38();
        if (!bVarB38.B42()) {
            bVarB38 = null;
        }
        if (bVarB38 == null || (nVarB41 = bVarB38.B41()) == null) {
            return j18.nz.CH;
        }
        p90.b4 b4Var = this.F.getDefault();
        l2 l2Var = new l2(nVarB41, b44);
        hjVar.CG = z;
        hjVar.CJ = (byte) 2;
        Object objBX = p90.b9.BX(b4Var, l2Var, hjVar);
        return objBX == bVar2 ? bVar2 : objBX;
    }

    public final String W() {
        k32.f5 f5Var = (k32.f5) this.B4.getValue();
        if (f5Var != null) {
            return f5Var.B;
        }
        return null;
    }

    public final Object X(String str, boolean z, e32.jb jbVar) {
        Object objJ = jbVar.CH;
        p51.j.F(objJ);
        byte b = jbVar.CJ;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            j18.pt ptVarG = j18.pn.G(str, z);
            jbVar.CK = str;
            jbVar.CG = z;
            jbVar.CJ = (byte) 1;
            objJ = J(this, ptVarG, 10000L, false, null, null, null, null, null, jbVar, 1016);
            if (objJ != bVar) {
            }
        }
        z = jbVar.CG;
        str = (String) jbVar.CK;
        if (b != 1) {
            return objJ;
        }
        kd kdVar = (kd) objJ;
        if (!p70.q.H(kdVar, k8.CH)) {
            if (kdVar instanceof k9) {
                k9 k9Var = (k9) kdVar;
                if (!d27.n.J(k9Var.B38())) {
                    Integer numB39 = k9Var.B39();
                    if (numB39 == null || numB39.intValue() != 400) {
                        return new dp0(i93.c4.C7(k9Var.B38()));
                    }
                }
            } else {
                if (p70.q.H(kdVar, kc.CH)) {
                    return new dp0(null);
                }
                if (!(kdVar instanceof kb)) {
                    o80.k.X();
                    return null;
                }
                kb kbVar = (kb) kdVar;
                q14.n nVarB41 = kbVar.B38().B41();
                if (kbVar.B38().B42()) {
                    if (nVarB41 == null) {
                        return new dp0(null);
                    }
                    jbVar.CK = null;
                    jbVar.CG = z;
                    jbVar.CJ = (byte) 2;
                    Object objQ = Q(nVarB41, str, new vk(this, jbVar, (byte) 10));
                    return objQ == bVar ? bVar : objQ;
                }
            }
            return dp3.CH;
        }
        return dp1.CH;
    }

    public final js Z(String str) {
        return new js(this.L, this.K, str, this.V, this.N.D, this.W, 3376);
    }
}
