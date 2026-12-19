package d44;

import c70.rf;
import d37.km;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cs {
    public final l04.f2 B;
    public final fp B0;
    public final p90.c7 B1;
    public cr B2;
    public final c09.b6 B3;
    public final m06.d B4;
    public final LinkedHashMap B5;
    public final b99.b B6;
    public boolean B7;
    public final bw C;
    public final fj D;
    public final bm F;
    public final d37.bp G;
    public final b7.b0 H;
    public final d2 J;
    public final List K;
    public final List L;
    public final cx M;
    public final d3 N;
    public final cp P;
    public final List Q;
    public final b7.b5 R;
    public final cx S;
    public final p69.b T;
    public final d37.bq V;
    public final db W;
    public final df X;
    public final b76.bd Z;

    public cs(l04.f2 f2Var, bw bwVar, br brVar, fj fjVar, bm bmVar, d37.bp bpVar, b7.b0 b0Var, d2 d2Var, List list, List list2, cx cxVar, d3 d3Var, p90.b8 b8Var, b7.b2 b2Var, cp cpVar, List list3, b7.b5 b5Var, cx cxVar2, p69.b bVar, d37.bq bqVar, db dbVar, df dfVar, b76.bd bdVar, fp fpVar, p90.c7 c7Var) {
        this.B = f2Var;
        this.C = bwVar;
        this.D = fjVar;
        this.F = bmVar;
        this.G = bpVar;
        this.H = b0Var;
        this.J = d2Var;
        this.K = list;
        this.L = list2;
        this.M = cxVar;
        this.N = d3Var;
        this.P = cpVar;
        this.Q = list3;
        this.R = b5Var;
        this.S = cxVar2;
        this.T = bVar;
        this.V = bqVar;
        this.W = dbVar;
        this.X = dfVar;
        this.Z = bdVar;
        this.B0 = fpVar;
        this.B1 = c7Var;
        this.B3 = new c09.b6(b8Var, b2Var, cpVar, new b76.bd(0, this, null, "", "0ff2a98f3a43", 0, (byte) 10));
        this.B4 = new m06.d(f2Var, bwVar, brVar, bmVar, cpVar, fpVar);
        int iB7 = p52.bl.B7(p52.b3.B5(list3, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7 < 16 ? 16 : iB7);
        for (Object obj : list3) {
            linkedHashMap.put(obj, new fs());
        }
        this.B5 = linkedHashMap;
        int i = this.B0.B;
        b99.b bVar2 = new b99.b();
        bVar2.B = i;
        this.B6 = bVar2;
    }

    public final boolean B(bb bbVar) {
        bb bbVarB;
        boolean zD = this.B0.D.D(bbVar.B39());
        if (zD && (bbVarB = this.C.B()) != null) {
            bbVarB.KF = this.B6;
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01df  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x0207  */
    /* JADX WARN: Code duplicated, block: B:110:0x020f A[PHI: r4
      0x020f: PHI (r4v5 d44.c9) = (r4v4 d44.c9), (r4v12 d44.c9) binds: [B:98:0x01d0, B:107:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0217  */
    /* JADX WARN: Code duplicated, block: B:113:0x021c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0223  */
    /* JADX WARN: Code duplicated, block: B:117:0x0228  */
    /* JADX WARN: Code duplicated, block: B:118:0x0239  */
    /* JADX WARN: Code duplicated, block: B:120:0x023e  */
    /* JADX WARN: Code duplicated, block: B:121:0x024a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0252  */
    /* JADX WARN: Code duplicated, block: B:124:0x0255  */
    /* JADX WARN: Code duplicated, block: B:126:0x025a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0268  */
    /* JADX WARN: Code duplicated, block: B:130:0x026e  */
    /* JADX WARN: Code duplicated, block: B:133:0x028f  */
    /* JADX WARN: Code duplicated, block: B:134:0x029e  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:250:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x01f8 A[EDGE_INSN: B:254:0x01f8->B:104:0x01f8 BREAK  A[LOOP:1: B:100:0x01d8->B:256:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d2  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011b, code lost:
    
        if (((java.lang.Boolean) r30.S.invoke(r6)).booleanValue() != false) goto L57;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0268, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C() {
        /*
            Method dump skipped, instruction units count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d44.cs.C():void");
    }

    public final boolean D(l04.dt dtVar, bb bbVar, l04.g2 g2Var, l04.fd fdVar) {
        c09.b6 b6Var = this.B3;
        l04.dt dtVar2 = (l04.dt) b6Var.CL;
        fs fsVar = ct.C;
        b0 b0Var = (b0) (dtVar2 == dtVar ? ((HashMap) b6Var.CN).get(fsVar) : null);
        byte b = 1;
        if (b0Var == null) {
            p69.g gVar = (p69.g) this.V.invoke(fdVar);
            if (gVar == null) {
                return true;
            }
            this.B3.D(dtVar, bbVar, g2Var, fsVar, new b61.g((Object) this, (Object) dtVar, (Object) bbVar, (byte) 10), new km(this, fdVar, gVar, b));
            return false;
        }
        k58.bx bxVarB9 = p6.f.B9(b0Var.B38());
        if (bxVarB9 == null) {
            if (b0Var.B39().ordinal() == 0) {
                return true;
            }
            this.B4.BC(bbVar, rf.LEFT);
            return false;
        }
        l04.f2 f2Var = this.B;
        l04.fc fcVar = l04.fc.CK;
        f2Var.D(fcVar);
        this.B4.CR(dtVar, bbVar, g2Var, fcVar, new g35.h(bxVarB9.B38()));
        return false;
    }
}
