package f93;

import d3.br;
import d54.dz;
import d98.b16;
import d98.b68;
import d98.b70;
import d98.mm;
import d98.s2;
import d98.vc;
import e92.dr;
import e92.jw;
import l08.j;
import o80.k;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final mm B;
    public final j C;
    public final br D;
    public final s2 F;
    public final s2 G;
    public final b68 H;
    public final s2 J;
    public final s2 K;
    public final s2 L;
    public final vc M;
    public final vc N;
    public final s2 P;
    public final s2 Q;
    public final s2 R;
    public final p69.b S;
    public final dr T = new dr(this, (byte) 9);
    public final b70 V = new b70(this, 1);
    public final b70 W = new b70(this, 2);
    public final b70 X = new b70(this, 3);

    public c(mm mmVar, j jVar, br brVar, s2 s2Var, s2 s2Var2, b68 b68Var, s2 s2Var3, s2 s2Var4, s2 s2Var5, vc vcVar, vc vcVar2, s2 s2Var6, s2 s2Var7, s2 s2Var8, b16 b16Var) {
        this.B = mmVar;
        this.C = jVar;
        this.D = brVar;
        this.F = s2Var;
        this.G = s2Var2;
        this.H = b68Var;
        this.J = s2Var3;
        this.K = s2Var4;
        this.L = s2Var5;
        this.M = vcVar;
        this.N = vcVar2;
        this.P = s2Var6;
        this.Q = s2Var7;
        this.R = s2Var8;
        this.S = b16Var;
    }

    public final p69.b B() {
        mm mmVar = this.B;
        int iB8 = dz.B8(mmVar.NH.B);
        if (iB8 == -1) {
            k.X();
            return null;
        }
        if (iB8 != 0) {
            jw jwVar = mmVar.ZT;
            if (jwVar != null && ((Boolean) jwVar.H.getValue()).booleanValue()) {
                return this.W;
            }
        } else {
            if (mmVar.PZ.B(f88.dz.K0)) {
                return this.V;
            }
        }
        return null;
    }
}
