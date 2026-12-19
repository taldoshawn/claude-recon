package j82;

import d09.t9;
import d09.tb;
import d09.tc;
import d09.td;
import j18.b34;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class fp implements fl {
    public final g73.b B;
    public final i52.f C;
    public final h39.x D;
    public final h39.x F;
    public final com.anthropic.claude.sunnypuddle.link.b G;
    public d2 K;
    public final LinkedHashSet M;
    public final boolean H = true;
    public final boolean J = true;
    public final b34 L = new b34(this, 8);

    public fp(i52.f fVar, g73.b bVar, i52.f fVar2, i52.f fVar3, i52.f fVar4, h39.x xVar, h39.x xVar2) {
        this.B = bVar;
        this.C = fVar4;
        this.D = xVar;
        this.F = xVar2;
        this.G = new com.anthropic.claude.sunnypuddle.link.b(fVar);
        fVar2.M = new fm(this, (byte) 0);
        fVar3.N = new fm(this, (byte) 1);
        this.M = new LinkedHashSet();
    }

    @Override // j82.fl
    public final p69.l B(p69.j jVar, p69.j jVar2, p69.j jVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(188430604);
        c0.l lVarB = b7.t.B(bfVar);
        if (lVarB == null) {
            p99.d.Q("ProviderScreensInAnActivity.rememberOpener needs a LocalActivityResultRegistryOwner; none is provided here.");
            return null;
        }
        c0.k activityResultRegistry = lVarB.getActivityResultRegistry();
        l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(this), new fm(this, (byte) 2));
        d2 d2Var = (d2) l01.b.Q(p70.b8.B(d2.class), l01.b.L(p70.b8.B(d2.class)), null, gVar, bfVar, 4);
        h9.j.H(d2Var, bdVar.B.D(), (p69.g) g51.r.C(bfVar, bfVar.N(d2Var) | bfVar.N(bdVar), new d7(d2Var, bdVar, (byte) 3)), bfVar);
        h9.c6 c6VarBS = h9.j.BS(jVar, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(jVar2, bfVar);
        h9.c6 c6VarBS3 = h9.j.BS(jVar3, bfVar);
        h9.j.G(activityResultRegistry, d2Var, this.G, (p69.g) g51.r.C(bfVar, bfVar.N(d2Var) | bfVar.N(activityResultRegistry) | bfVar.N(this) | bfVar.L(c6VarBS) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3), new f53.v((Object) d2Var, (Object) activityResultRegistry, (Object) this, (Object) c6VarBS, (Object) c6VarBS2, (Object) c6VarBS3, (byte) 23)), bfVar);
        p77.b bVar = (p70.m) g51.r.C(bfVar, bfVar.L(d2Var), new com.anthropic.claude.sunnypuddle.link.c(4, d2Var, null, "", "cf4584ed7c4e", 0));
        bfVar.Z(false);
        return (p69.l) bVar;
    }

    @Override // j82.fl
    public final boolean C() {
        return ((Boolean) this.F.get()).booleanValue();
    }

    @Override // j82.fl
    public final boolean D() {
        return this.H;
    }

    @Override // j82.fl
    public final boolean F() {
        return ((Boolean) this.D.get()).booleanValue();
    }

    @Override // j82.fl
    public final String G(String str) {
        i52.z zVarB;
        i52.f fVar = this.C;
        b70.bb bbVarB = ((i52.j) fVar.K.getValue()).B(str);
        if (bbVarB != null) {
            int i = i52.b4.P;
            String str2 = bbVarB.D;
            boolean z = bbVarB.C;
            i52.b4 b4Var = new i52.b4(fVar.B, null);
            i52.b3 b2Var = new i52.b2(str2);
            b4Var.F = b2Var;
            if (z) {
                b2Var = i52.b0.CH;
            }
            b4Var.G = b2Var;
            b4Var.M = Boolean.valueOf(z);
            synchronized (b4Var.D) {
                zVarB = b4Var.B(null);
            }
            if (zVarB instanceof i52.w) {
                return ((i52.w) zVarB).B;
            }
        }
        return null;
    }

    @Override // j82.fl
    public final td H(String str) {
        i52.z zVarB;
        tc tcVar = tc.CH;
        l79.k kVar = this.C.P;
        if (kVar != null) {
            String str2 = (String) kVar.CH;
            if (!(str2 != null ? str2.equals(str) : false)) {
                kVar = null;
            }
            if (kVar != null) {
                i52.b4 b4Var = (i52.b4) kVar.CJ;
                synchronized (b4Var.D) {
                    zVarB = b4Var.B(null);
                }
                if (zVarB instanceof i52.w) {
                    return new tb(((i52.w) zVarB).B);
                }
                int iX = d2.fn.X(((i52.x) zVarB).B);
                if (iX != 0 && iX != 1 && iX != 5) {
                    return t9.CH;
                }
            }
        }
        return tcVar;
    }

    @Override // j82.fl
    public final void J(String str) {
        i52.f fVar = this.C;
        p51.p pVar = fVar.K;
        i52.j jVar = pVar.C() ? (i52.j) pVar.getValue() : (i52.j) fVar.D.invoke();
        if (jVar != null) {
            jVar.C(p52.v.S("opening.".concat(str)), false);
        }
    }
}
