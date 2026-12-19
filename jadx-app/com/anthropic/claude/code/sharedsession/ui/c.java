package com.anthropic.claude.code.sharedsession.ui;

import c26.b4;
import c26.g;
import c26.t;
import c26.v;
import c42.d;
import c42.h;
import c42.l;
import c42.p;
import c84.cc;
import f33.cj0;
import f40.b0;
import k40.b5;
import p51.j;
import p58.f;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements v {
    public final v B;

    public c(b4 b4Var) {
        this.B = b4Var;
        new g();
    }

    @Override // c26.v
    public final h B() {
        return h.S;
    }

    @Override // c26.v
    public final Object C(l lVar, f fVar) {
        return H(lVar, new cj0(this, fVar, (byte) 23));
    }

    @Override // c26.v
    public final t D() {
        throw new IllegalStateException("a shared session's page builds no loader of its own");
    }

    @Override // c26.v
    public final c37.g F() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    @Override // c26.v
    public final c42.c G(l lVar) {
        v vVar = this.B;
        if (vVar != null) {
            Object obj = lVar.C;
            cc ccVar = obj instanceof cc ? (cc) obj : null;
            if ((ccVar != null ? b0.B(ccVar) : null) == null) {
                vVar = null;
            }
        } else {
            vVar = null;
        }
        if (vVar != null) {
            c42.g gVarB5 = l.B5(lVar);
            b5.X(gVarB5);
            b5.Q(gVarB5);
            c42.c cVarG = vVar.G(gVarB5.B());
            if (cVarG != null) {
                return cVarG;
            }
        }
        return new b(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    public final Object H(l lVar, cj0 cj0Var) {
        Object objC = cj0Var.CG;
        j.F(objC);
        if (!cj0Var.CH) {
            v vVar = this.B;
            if (vVar != null) {
                Object obj = lVar.C;
                cc ccVar = obj instanceof cc ? (cc) obj : null;
                if ((ccVar != null ? b0.B(ccVar) : null) == null) {
                    vVar = null;
                }
            } else {
                vVar = null;
            }
            if (vVar != null) {
                c42.g gVarB5 = l.B5(lVar);
                b5.X(gVarB5);
                b5.Q(gVarB5);
                l lVarB = gVarB5.B();
                cj0Var.CJ = lVar;
                cj0Var.CH = true;
                objC = vVar.C(lVarB, cj0Var);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            return new d(null, lVar, new SharePicturesOnlyImageLoader$NotFetched("a shared session's page fetches no image but the share's own"));
        }
        lVar = (l) cj0Var.CJ;
        p pVar = (p) objC;
        if (pVar != null) {
            return pVar;
        }
        return new d(null, lVar, new SharePicturesOnlyImageLoader$NotFetched("a shared session's page fetches no image but the share's own"));
    }
}
