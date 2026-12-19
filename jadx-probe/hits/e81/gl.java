package e81;

import com.anthropic.claude.db.ClaudeDatabase;
import d71.rr;
import d98.b24;
import d98.bn5;
import d98.bv4;
import j18.dq0;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gl implements fh {
    public final q14.c B;
    public final g62.c C;
    public final p90.b4 D;
    public final g80.bn F;
    public final j3 G;
    public final e37.c8 H;
    public final e37.cz J;
    public final c26.t K;
    public boolean L;
    public boolean M;
    public boolean N;

    public gl(ClaudeDatabase claudeDatabase, q14.c cVar, g62.c cVar2, p90.b4 b4Var, p90.b4 b4Var2, g80.bn bnVar) {
        this.B = cVar;
        this.C = cVar2;
        this.D = b4Var;
        this.F = bnVar;
        j3 j3Var = new j3((byte) 0);
        this.G = j3Var;
        e37.c8 c8Var = new e37.c8((byte) 1);
        this.H = c8Var;
        e37.cz czVar = new e37.cz((byte) 1);
        this.J = czVar;
        this.K = new c26.t(claudeDatabase, j3Var, c8Var, czVar, b4Var, b4Var2, bnVar);
    }

    @Override // e81.fh
    public final boolean B(String str) {
        return ((h7) this.K.CN).B(str);
    }

    @Override // e81.fh
    public final Object B0(String str, boolean z, p58.f fVar) {
        Object objB0 = this.K.B0(new gf(str, z, this, (byte) 0), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final Object B1(String str, boolean z, p58.f fVar) {
        Object objB0 = this.K.B0(new d71.k7((Object) this, str, z, (byte) 2), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final void B2(String str, String str2) {
        this.G.J(str, str2);
    }

    @Override // e81.fh
    public final void B3(Object obj, String str) {
        this.H.M(obj, str);
    }

    @Override // e81.fh
    public final d23.x B4(String str) {
        return ((h7) this.K.CN).B4(str);
    }

    @Override // e81.fh
    public final Object B5(String str, boolean z, p58.f fVar) {
        return C0(str, z, new fv(this, fVar, (byte) 3));
    }

    @Override // e81.fh
    public final boolean B6() {
        return this.N;
    }

    @Override // e81.fh
    public final Object B7(g80.z zVar, String str, p58.f fVar) {
        Object objB0 = this.K.B0(new d58.v((g80.s) zVar, this, str, (byte) 11), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final Object B8(String str, boolean z, p58.f fVar) {
        Object objB0 = this.K.B0(new gf(str, z, this, (byte) 1), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final List B9() {
        return ((h7) this.K.CN).B9();
    }

    @Override // e81.fh
    public final Object BB(g80.z zVar, List list, h2 h2Var, p58.f fVar) {
        return this.K.B0(new ft(zVar, list, h2Var, (byte) 1), fVar);
    }

    @Override // e81.fh
    public final hw BC(String str, String str2) {
        return this.H.S(str, str2);
    }

    @Override // e81.fh
    public final Object BD(g80.z zVar, p58.f fVar) {
        Object objB0;
        boolean zDZ = zVar.DZ();
        p51.b2 b2Var = p51.b2.B;
        if (zDZ) {
            c26.t tVar = this.K;
            h6 h6Var = (h6) ((h7) tVar.CK).G.get(zVar);
            if ((h6Var != null ? h6Var.C : null) == null && (objB0 = tVar.B0(new bn5(this, zVar, null, (byte) 12), fVar)) == p59.b.CF) {
                return objB0;
            }
        }
        return b2Var;
    }

    @Override // e81.fh
    public final Object BG(d54.j3 j3Var) {
        return p90.b9.BX(this.D, new d70.br((Object) this, (p58.f) null, (byte) 13), j3Var);
    }

    @Override // e81.fh
    public final Object BH(Set set, p58.f fVar) {
        return BZ(set, new fv(this, fVar, (byte) 2));
    }

    @Override // e81.fh
    public final Object BJ(c84.m mVar, boolean z, p58.f fVar) {
        return this.K.B0(new bv4(new e77.t(mVar, null, (byte) 3), z, this, null), fVar);
    }

    @Override // e81.fh
    public final Object BK(c84.m mVar, boolean z, h2 h2Var, p58.f fVar) {
        return this.K.B0(new bv4(new d50.bj(mVar, h2Var, null, (byte) 12), z, this, null), fVar);
    }

    @Override // e81.fh
    public final void BL(Object obj, String str, String str2) {
        this.G.G(obj, str, str2);
    }

    @Override // e81.fh
    public final Object BM(String str, g51.f fVar) {
        return p90.b9.BX(this.D, new fd((Object) this, (Object) str, (byte) 1), fVar);
    }

    @Override // e81.fh
    public final List BN(g80.z zVar) {
        return ((h7) this.K.CN).BN(zVar);
    }

    @Override // e81.fh
    public final void BP(Object obj, String str) {
        this.G.F(obj, str);
    }

    @Override // e81.fh
    public final Object BQ(g80.z zVar, List list, boolean z, h2 h2Var, p58.f fVar) {
        return this.K.B0(new g9(this, zVar, list, z, h2Var), fVar);
    }

    @Override // e81.fh
    public final void BR(Object obj, String str, String str2) {
        this.G.H(obj, str, str2);
    }

    @Override // e81.fh
    public final c84.m BS(String str) {
        return ((h7) this.K.CN).BS(str);
    }

    @Override // e81.fh
    public final Object BT(g80.z zVar, List list, h2 h2Var, p58.f fVar) {
        return this.K.B0(new g1(zVar, (ArrayList) list, h2Var, this, null), fVar);
    }

    public final Object BV(fv fvVar) {
        p51.j.F(fvVar.CG);
        if (!fvVar.CJ) {
            fw fwVar = new fw();
            fvVar.CJ = true;
            Object objB0 = this.K.B0(fwVar, fvVar);
            p59.b bVar = p59.b.CF;
            if (objB0 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object BW(fk fkVar, g80.z zVar, List list, boolean z, g51.l lVar) {
        if (zVar.DZ()) {
            Object objBV = i3.b.BV(this.F, new fs(zVar, (byte) 0), new g0(list, z, zVar, fkVar, this, null), lVar);
            if (objBV == p59.b.CF) {
                return objBV;
            }
        }
        return p51.b2.B;
    }

    public final Object BX(String str, fv fvVar) {
        p51.j.F(fvVar.CG);
        if (!fvVar.CJ) {
            g4 g4Var = new g4(str, (byte) 0);
            fvVar.CJ = true;
            Object objB0 = this.K.B0(g4Var, fvVar);
            p59.b bVar = p59.b.CF;
            if (objB0 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object BZ(Set set, fv fvVar) {
        p51.j.F(fvVar.CG);
        if (!fvVar.CJ) {
            d44.d8 d8Var = new d44.d8((Object) set, (byte) 5);
            fvVar.CJ = true;
            Object objB0 = this.K.B0(d8Var, fvVar);
            p59.b bVar = p59.b.CF;
            if (objB0 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    @Override // e81.fh
    public final Object C(c84.m mVar, h2 h2Var, p58.f fVar) {
        return this.K.B0(new gk(mVar, h2Var, (byte) 1), fVar);
    }

    public final Object C0(String str, boolean z, fv fvVar) {
        p51.j.F(fvVar.CG);
        if (!fvVar.CJ) {
            g7 g7Var = new g7(str, z, (p58.f) null);
            fvVar.CJ = true;
            Object objB0 = this.K.B0(g7Var, fvVar);
            p59.b bVar = p59.b.CF;
            if (objB0 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x007d, code lost:
    
        if (r9.D(r8, r0, r15) == r7) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [e81.hk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [e81.hk] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r13v0, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v0, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v1, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r2v1, types: [e81.hk] */
    /* JADX WARN: Type inference failed for: r5v1, types: [p69.g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C1(e81.fk r9, e81.hk r10, java.lang.String r11, p69.j r12, p69.g r13, p69.g r14, d51.bb r15) {
        /*
            r8 = this;
            java.lang.Object r3 = r15.CG
            p51.j.F(r3)
            byte r0 = r15.CH
            p59.b r7 = p59.b.CF
            r1 = 1
            r5 = 4
            if (r0 == 0) goto L2a
            java.lang.Object r14 = r15.CN
            g51.f r14 = (g51.f) r14
            if (r0 != r1) goto L80
            p69.g r14 = (p69.g) r14
            java.lang.Object r13 = r15.CM
            g51.f r13 = (g51.f) r13
            p69.g r13 = (p69.g) r13
            java.lang.Object r11 = r15.CL
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r15.CK
            g51.c r10 = (g51.c) r10
            e81.hk r10 = (e81.hk) r10
            java.lang.Object r9 = r15.CJ
            e81.fk r9 = (e81.fk) r9
            goto L4a
        L2a:
            d72.n r3 = new d72.n
            r3.<init>(r10, r12, r5)
            r15.CJ = r9
            r0 = r10
            g51.c r0 = (g51.c) r0
            r15.CK = r0
            r15.CL = r11
            r0 = r13
            g51.f r0 = (g51.f) r0
            r15.CM = r0
            r0 = r14
            g51.f r0 = (g51.f) r0
            r15.CN = r0
            r15.CH = r1
            java.lang.Object r3 = r9.B(r3, r15)
            if (r3 == r7) goto L7f
        L4a:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r6 = r3.booleanValue()
            g62.c r8 = r8.C
            long r0 = r8.D()
            long r0 = -r0
            g80.w r2 = g80.w.CH
            g80.p r4 = e81.bv.M(r10, r2, r0)
            d52.w r8 = new d52.w
            r8.<init>(r11, r5)
            e81.gh r0 = new e81.gh
            r1 = r13
            r2 = r10
            r3 = r9
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = 0
            r15.CJ = r1
            r15.CK = r1
            r15.CL = r1
            r15.CM = r1
            r15.CN = r1
            r1 = 2
            r15.CH = r1
            java.lang.Object r0 = r9.D(r8, r0, r15)
            if (r0 != r7) goto L80
        L7f:
            return r7
        L80:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e81.gl.C1(e81.fk, e81.hk, java.lang.String, p69.j, p69.g, p69.g, d51.bb):java.lang.Object");
    }

    @Override // e81.fh
    public final boolean D(String str) {
        return this.J.C(str);
    }

    @Override // e81.fh
    public final d23.z F(dq0 dq0Var) {
        return ((h7) this.K.CN).F(dq0Var);
    }

    @Override // e81.fh
    public final Object G(p58.f fVar) {
        return BV(new fv(this, (d07.c) fVar, (byte) 0));
    }

    @Override // e81.fh
    public final Object H(String str, p58.f fVar) {
        return BX(str, new fv(this, (d56.bb) fVar, (byte) 1));
    }

    @Override // e81.fh
    public final Object J(String str, String str2, p58.f fVar) {
        Object objB0 = this.K.B0(new d44.dd((Object) str, (Object) str2, (Object) this, false, (byte) 4), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final void K(Object obj, String str) {
        this.H.N(obj, str);
    }

    @Override // e81.fh
    public final Object L(p58.f fVar) {
        return this.K.B0(new b24((Object) this, (p58.f) null, (byte) 29), fVar);
    }

    @Override // e81.fh
    public final Object M(c84.m mVar, boolean z, p58.f fVar) {
        return this.K.B0(new bv4(new rr(mVar, z, (byte) 1), z, this, null), fVar);
    }

    @Override // e81.fh
    public final void P(String str, hw hwVar, Object obj) {
        this.H.R(str, hwVar, obj);
    }

    @Override // e81.fh
    public final d23.v Q(String str) {
        return ((h7) this.K.CN).Q(str);
    }

    @Override // e81.fh
    public final Object R(List list, p58.f fVar) {
        return this.K.B0(new g2((ArrayList) list, (byte) 1), fVar);
    }

    @Override // e81.fh
    public final Object S(g80.z zVar, List list, Set set, h2 h2Var, boolean z, p58.f fVar) {
        Object objB0 = this.K.B0(new d48.b0(this, zVar, list, z, set, h2Var, (p58.f) null), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final List T(g80.z zVar) {
        return ((h7) this.K.CN).T(zVar);
    }

    @Override // e81.fh
    public final Object V(g80.z zVar, String str, p58.f fVar) {
        Object objB0 = this.K.B0(new d58.v(zVar, str, this, (byte) 10), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final Object W(String str, String str2, p58.f fVar) {
        Object objB0 = this.K.B0(new d44.dd((Object) str, (Object) str2, (Object) this, false, (byte) 5), fVar);
        return objB0 == p59.b.CF ? objB0 : p51.b2.B;
    }

    @Override // e81.fh
    public final void X(String str, hw hwVar) {
        this.H.Q(str, hwVar);
    }

    @Override // e81.fh
    public final Object Z(String str, boolean z, p69.g gVar, p58.f fVar) {
        return this.K.B0(new d37.fl(z, this, str, gVar, null), fVar);
    }
}
