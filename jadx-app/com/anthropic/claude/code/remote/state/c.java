package com.anthropic.claude.code.remote.state;

import c68.b1;
import c68.b8;
import c68.c5;
import d54.b49;
import d55.fc;
import d98.fq;
import f16.b54;
import f31.k7;
import f33.b22;
import f33.bc0;
import f33.kr;
import f33.qs;
import f34.rj;
import f34.ss;
import f34.sv;
import f75.q;
import g3.w;
import g90.d4;
import h14.bc_;
import h9.b3;
import h9.bs;
import h9.cj;
import i74.h;
import i82.dl;
import j18.d22;
import java.util.List;
import p52.b9;
import p69.j;
import p79.x;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final int B;
    public final cj B0;
    public final cj B1;
    public final cj B2;
    public final bc0 B3;
    public final bc_ B4;
    public final bc_ B5;
    public final b1 C;
    public final String D;
    public final j F;
    public final cj G;
    public final w H;
    public final w J;
    public i74.c K;
    public final cj L = h9.j.BH(null);
    public final b3 M;
    public final d4 N;
    public final cj P;
    public final cj Q;
    public final cj R;
    public final cj S;
    public final cj T;
    public final cj V;
    public ss W;
    public final cj X;
    public final b22 Z;

    /* JADX WARN: Multi-variable type inference failed */
    public c(int i, b1 b1Var, c5 c5Var, String str, String str2, String str3, dl dlVar, j jVar) {
        this.B = i;
        this.C = b1Var;
        this.D = str3;
        this.F = jVar;
        this.G = h9.j.BH(dlVar);
        this.H = new w(str, 2);
        this.J = new w(str2, 2);
        bs bsVar = bs.CL;
        b54 b54Var = new b54(this, (byte) 5);
        q qVar = h9.dl.B;
        this.M = new b3(bsVar, b54Var);
        this.N = new d4(null, true, c5Var, 5);
        this.P = h9.j.BH(Boolean.FALSE);
        this.Q = h9.j.BH(null);
        this.R = h9.j.BH(null);
        this.S = h9.j.BH(d22.CH);
        this.T = h9.j.BH(null);
        this.V = h9.j.BH(null);
        b9 b9Var = b9.CF;
        this.X = h9.j.BH(b9Var);
        this.Z = new b22(new qs((byte) 8));
        this.B0 = h9.j.BH(b9Var);
        this.B1 = h9.j.BH(0);
        this.B2 = h9.j.BH("");
        this.B3 = new bc0(ProjectSheetForm.NewProject.CH, new qs((byte) 10));
        b8 b8Var = new b8(5, b1Var, null);
        int i24 = 0;
        String str4 = "5c317179136f";
        int i39 = 0;
        this.B4 = new bc_(new k7(0, this, null, "", "14ddb7ff8285", i24, (byte) 6), new kr(null == true ? 1 : 0, b8Var, str4, i24, (byte) 0), new k7(0, b8Var, null, "", "52a49c439167", i39, (byte) 7));
        b8 b8Var2 = new b8(3, b1Var, null);
        this.B5 = new bc_(new k7(0, this, null, "", "14ddb7ff8285", null == true ? 1 : 0, (byte) 4), new b49(null == true ? 1 : 0, b8Var2, str4, i24, (byte) 29), new k7(0, b8Var2, null == true ? 1 : 0, "", "52a49c439167", i39, (byte) 5));
    }

    public final i74.c B() {
        return (i74.c) this.L.getValue();
    }

    public final boolean C() {
        if (K()) {
            return true;
        }
        i74.c cVarB = B();
        if (cVarB == null) {
            return false;
        }
        h hVar = cVarB.B;
        return hVar.P7() || hVar.P3();
    }

    public final List D() {
        return (List) this.B0.getValue();
    }

    public final dl F() {
        return (dl) this.G.getValue();
    }

    public final List G() {
        return (List) this.X.getValue();
    }

    public final int H() {
        return ((Number) this.B1.getValue()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    public final boolean J() {
        i74.c cVar;
        if (C()) {
            return false;
        }
        if (fq.B3(this.D, fc.L(this.H.G().CH)) && x.D1(this.J.G().CH) && ((String) this.Q.getValue()) == null && ((String) this.R.getValue()) == null && ((d22) this.S.getValue()) == d22.CH && ((String) this.V.getValue()) == null && G().isEmpty() && this.Z.D().isEmpty() && D().isEmpty() && H() <= 0) {
            sv svVar = (sv) this.T.getValue();
            if (svVar == null) {
                cVar = this.K;
                return cVar != null ? false : false;
            }
            String strP = rj.P(svVar);
            ss ssVar = this.W;
            if (!(!p70.q.H(strP, ssVar != null ? rj.P(ssVar) : null))) {
                cVar = this.K;
                if (cVar != null || !(!cVar.B.P8())) {
                }
            }
        }
        return true;
    }

    public final boolean K() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }
}
