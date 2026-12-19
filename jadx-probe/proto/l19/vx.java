package l19;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class vx {
    public final q14.w B;
    public final k57.b C;
    public final l17.bg D;
    public int F;
    public vr H;
    public p51.k J;
    public vr K;
    public boolean L;
    public boolean M;
    public boolean P;
    public String Q;
    public final k63.cl G = new k63.cl((byte) 5);
    public final LinkedHashSet N = new LinkedHashSet();
    public final LinkedHashSet R = new LinkedHashSet();
    public final LinkedHashMap S = new LinkedHashMap();
    public final LinkedHashMap T = new LinkedHashMap();
    public volatile Map V = p52.bb.CF;
    public final LinkedHashSet W = new LinkedHashSet();

    public vx(q14.w wVar, k57.b bVar, l17.bg bgVar) {
        this.B = wVar;
        this.C = bVar;
        this.D = bgVar;
    }

    public static String D(q14.b4 b4Var, String str) {
        String strB;
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get(str) : null;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null) {
            return null;
        }
        return strB;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    public static void H(vx vxVar, String str, String str2, List list, l09.j3 j3Var, boolean z, String str3, boolean z8, l09.bf bfVar, int i) {
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            z8 = false;
        }
        if ((i & 128) != 0) {
            bfVar = null;
        }
        LinkedHashMap linkedHashMap = vxVar.S;
        List list2 = (List) linkedHashMap.get(str);
        if (bfVar == null && list.isEmpty() && list2 == null) {
            return;
        }
        if (!list.isEmpty() || list2 != null) {
            linkedHashMap.put(str, list);
        }
        ArrayList arrayList = new ArrayList();
        int i24 = 0;
        for (Object obj : list) {
            int i39 = i24 + 1;
            if (i24 < 0) {
                p52.v.B3();
                throw null;
            }
            l09.hh hhVar = (l09.hh) obj;
            l09.hh hhVar2 = list2 != null ? (l09.hh) p52.b2.C4(list2, i24) : null;
            l09.w tVar = null;
            if (hhVar2 != hhVar) {
                if ((hhVar2 instanceof l09.hd) && (hhVar instanceof l09.hd)) {
                    l09.hd hdVar = (l09.hd) hhVar2;
                    String str4 = hdVar.C;
                    boolean z10 = hdVar.B;
                    l09.hd hdVar2 = (l09.hd) hhVar;
                    String str5 = hdVar2.C;
                    if (z10 == hdVar2.B && hdVar.D == hdVar2.D && p79.b5.C5(str5, str4, false)) {
                        tVar = new l09.v(i24, str5.substring(str4.length()));
                    } else {
                        tVar = new l09.t(i24, hhVar);
                    }
                } else {
                    tVar = new l09.t(i24, hhVar);
                }
            }
            if (tVar != null) {
                arrayList.add(tVar);
            }
            i24 = i39;
        }
        if (str2 == null || str2.length() <= 0) {
            str2 = null;
        }
        l09.bv bvVar = new l09.bv(str, str2, Math.min(list.size(), list2 != null ? list2.size() : 0), arrayList, j3Var, z, str3, z8, bfVar);
        vxVar.G.DC(bvVar);
        vxVar.D.invoke(bvVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void B() {
        r1 r1Var;
        l20.fw fwVar;
        this.L = true;
        p51.k kVar = this.J;
        ?? arrayList = 0;
        arrayList = 0;
        if (kVar != null && (r1Var = (r1) kVar.CF) != null) {
            List<qz> list = r1Var.G;
            arrayList = new ArrayList();
            for (qz qzVar : list) {
                qx qxVar = qzVar instanceof qx ? (qx) qzVar : null;
                String str = null;
                if (qxVar != null) {
                    if (qxVar.G) {
                        qxVar = null;
                    }
                    if (qxVar != null && (fwVar = qxVar.B) != null) {
                        str = fwVar.C;
                    }
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = p52.b9.CF;
        }
        p52.b7.BB(this.N, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003e  */
    public final void C(bc4 bc4Var) {
        String str;
        String str2;
        bc2 bc2Var = bc4Var instanceof bc2 ? (bc2) bc4Var : null;
        if (bc2Var == null || (str = bc2Var.C) == null) {
            str = null;
        }
        if (bc2Var == null || (str2 = bc2Var.D) == null) {
            str2 = null;
        }
        vr vrVar = this.H;
        if (vrVar == null) {
            F(true);
        } else if (str != null) {
            String str3 = vrVar.D;
            if (!(str3 != null ? str.equals(str3) : false) && (vrVar.G || (vrVar.D != null && str2 != null && !vrVar.F.contains(new sc(str2))))) {
                F(true);
            }
        }
        this.Q = str2;
    }

    public final void F(boolean z) {
        vr vrVar = this.H;
        if (vrVar != null) {
            if (vrVar.C.G.isEmpty()) {
                vrVar = null;
            }
            this.K = vrVar;
        }
        this.H = null;
        if (z) {
            this.K = null;
            this.L = false;
            this.M = false;
        }
    }

    public final r1 G() {
        return new r1(this.C, this.B, new kz(0, this, null, "", "962083e81cd2", 0, (byte) 29), new vw(0, this, null, "", "e3810789a611", 0, (byte) 0));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:68:0x012c A[EDGE_INSN: B:68:0x012c->B:69:0x012d BREAK  A[LOOP:1: B:63:0x0119->B:86:?]] */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x0019, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0035, please report this as an issue */
    public final vt J(String str, r1 r1Var, r0 r0Var) {
        boolean z;
        String str2;
        p51.k kVar;
        String str3 = r0Var.D;
        List list = r0Var.B;
        boolean zEquals = str.equals("message_start");
        vr vrVar = this.H;
        if (vrVar == null) {
            vrVar = this.K;
            if (vrVar == null) {
                int i = this.F + 1;
                this.F = i;
                vrVar = new vr(this, z7.d.R("turn-", i), r1Var);
                kVar = this.J;
                if (r1Var == (kVar != null ? (r1) kVar.CF : null)) {
                    vrVar.L = kVar != null ? ((Number) kVar.CG).intValue() : 0;
                }
            } else {
                if (vrVar.C != r1Var) {
                    vrVar = null;
                }
                if (vrVar == null) {
                    int i24 = this.F + 1;
                    this.F = i24;
                    vrVar = new vr(this, z7.d.R("turn-", i24), r1Var);
                    kVar = this.J;
                    if (r1Var == (kVar != null ? (r1) kVar.CF : null)) {
                        vrVar.L = kVar != null ? ((Number) kVar.CG).intValue() : 0;
                    }
                }
            }
            this.H = vrVar;
        }
        LinkedHashSet linkedHashSet = vrVar.F;
        this.J = new p51.k(r1Var, Integer.valueOf(list.size()));
        vrVar.L = Math.min(vrVar.L, list.size());
        if (vrVar.C != r1Var) {
            vrVar.C = r1Var;
            vrVar.L = 0;
            vrVar.H = vrVar.M;
            vrVar.J = vrVar.P;
            String str4 = vrVar.D;
            sc scVar = str4 != null ? new sc(str4) : null;
            if (vrVar.G || this.L) {
                scVar = null;
            }
            vrVar.K = scVar != null ? scVar.B : null;
        }
        if (zEquals || (str.equals("content_block_start") && (vrVar.G || this.L))) {
            vrVar.K = null;
        }
        if (zEquals && (str2 = this.Q) != null) {
            linkedHashSet.add(new sc(str2));
        }
        if (str3 != null) {
            vrVar.D = str3;
            linkedHashSet.add(new sc(str3));
        }
        List list2 = vrVar.H;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        int i39 = 0;
        for (Object obj : list) {
            int i100 = i39 + 1;
            if (i39 < 0) {
                p52.v.B3();
                throw null;
            }
            arrayList.add(new p51.k((qz) obj, Boolean.valueOf(r0Var.G.contains(Integer.valueOf(i39)))));
            i39 = i100;
        }
        vrVar.M = p52.b2.CZ(list2, p52.b2.BT(arrayList, vrVar.L));
        if (r0Var.F) {
            z = true;
            break;
        }
        z = false;
        if (vrVar.J && str3 == null) {
            if (list.isEmpty()) {
                z = true;
                break;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
            } while (!((qz) it.next()).W());
        }
        vrVar.P = z;
        boolean z8 = true;
        if (!z && (!vrVar.G || zEquals)) {
            z8 = false;
        }
        vrVar.G = z8;
        String str5 = null;
        if (z && (str5 = r0Var.H) == null) {
            str5 = vrVar.Q;
        }
        vrVar.Q = str5;
        String str6 = vrVar.B;
        String str7 = vrVar.D;
        ArrayList arrayListB = vrVar.N.B(vrVar.M);
        boolean z10 = vrVar.P;
        String str8 = vrVar.Q;
        int size = vrVar.H.size();
        int i101 = vrVar.L;
        return new vt(str6, str7, arrayListB, z10, str8, size - i101, i101, vrVar.K);
    }
}
