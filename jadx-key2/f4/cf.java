package f4;

import dalvik.annotation.optimization.NeverInline;
import f36.bj2;
import m4.dh;

/* JADX INFO: loaded from: classes2.dex */
public final class cf implements g4.bc_ {
    public cr B;
    public p69.g B0;
    public final bm B1;
    public final bm B2;
    public final bm B3;
    public final k3.h B4;
    public long B5;
    public final h9.cj B6;
    public final h9.cj B7;
    public final h9.ct C;
    public final dh D;
    public final m71.c F;
    public n9.b9 G;
    public final h9.cj H;
    public final h9.cj J;
    public m1.bh K;
    public final h9.cj L;
    public n4.l M;
    public final h9.cj N;
    public final h9.cj P;
    public final h9.cj Q;
    public final h9.cj R;
    public final h9.cj S;
    public boolean T;
    public final h9.cj V;
    public final c9 W;
    public final h9.cj X;
    public final h9.cj Z;

    public cf(cr crVar, h9.ct ctVar, dh dhVar) {
        this.B = crVar;
        this.C = ctVar;
        this.D = dhVar;
        m71.c cVar = new m71.c();
        n4.l lVar = n4.m.B;
        long j = n4.br.C;
        n9.b4 b4Var = new n9.b4(lVar, j, (n4.br) null);
        cVar.CF = b4Var;
        cVar.CG = new b08.b4(lVar, b4Var.C);
        this.F = cVar;
        Boolean bool = Boolean.FALSE;
        this.H = h9.j.BH(bool);
        this.J = h9.j.BH(new o6.h(0.0f));
        this.L = h9.j.BH(null);
        this.N = h9.j.BH(c0.CF);
        this.P = h9.j.BH(bool);
        this.Q = h9.j.BH(bool);
        this.R = h9.j.BH(bool);
        this.S = h9.j.BH(bool);
        this.T = true;
        this.V = h9.j.BH(Boolean.TRUE);
        this.W = new c9(dhVar);
        this.X = h9.j.BH(bool);
        this.Z = h9.j.BH(bool);
        this.B0 = new bj2((byte) 8);
        this.B1 = new bm(this, (byte) 1);
        this.B2 = new bm(this, (byte) 2);
        this.B3 = new bm(this, (byte) 3);
        this.B4 = k3.k.H();
        this.B5 = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
        this.B6 = h9.j.BH(new n4.br(j));
        this.B7 = h9.j.BH(new n4.br(j));
    }

    @Override // g4.bc_
    public final float B() {
        return ((o6.h) this.J.getValue()).CF;
    }

    public final c0 C() {
        return (c0) this.N.getValue();
    }

    @NeverInline
    public final boolean D() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    public final m1.bh F() {
        m1.bh bhVar = this.K;
        if (bhVar == null || !bhVar.H()) {
            return null;
        }
        return bhVar;
    }

    @NeverInline
    public final d6 G() {
        return (d6) this.L.getValue();
    }

    public final void H(long j) {
        this.B7.setValue(new n4.br(j));
    }

    public final void J(long j) {
        this.B6.setValue(new n4.br(j));
    }
}
