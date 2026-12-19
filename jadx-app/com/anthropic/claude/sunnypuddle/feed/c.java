package com.anthropic.claude.sunnypuddle.feed;

import d08.cw;
import g51.p;
import j81.b1;
import j81.b3;
import j81.b7;
import j81.b9;
import j81.bb;
import j81.ll;
import j81.v;
import java.util.Map;
import p69.j;
import p70.q;
import q14.b4;
import q14.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements j {
    public final /* synthetic */ ll CF;

    public c(ll llVar) {
        this.CF = llVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        b1 b1VarD;
        n nVar = (n) obj;
        Map map = (Map) obj2;
        q14.c cVar = this.CF.C;
        b9 b9Var = (b9) q15.b1.B0(cVar, nVar, p.B(b9.class), null);
        try {
            b7 b7Var = (b7) q15.b1.B0(cVar, nVar, p.B(b7.class), null);
            Object obj3 = map.get(cw.Audiences);
            b4 b4Var = obj3 instanceof b4 ? (b4) obj3 : null;
            n nVar2 = b4Var != null ? (n) b4Var.get("alerts") : null;
            q14.b9 b9Var2 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
            String strB = b9Var2 != null ? b9Var2.B() : null;
            if (!q.H(strB, "internal")) {
                q.H(strB, "rolling_out");
            }
            b1VarD = b.G(b7Var);
        } catch (IllegalArgumentException unused) {
            b1VarD = null;
        }
        if (b1VarD == null) {
            try {
                b1VarD = b.D((bb) q15.b1.B0(cVar, nVar, p.B(bb.class), null));
            } catch (IllegalArgumentException unused2) {
                b1VarD = null;
            }
            if (b1VarD == null) {
                b1VarD = null;
                if (b9Var.B) {
                    throw new Undrawable();
                }
            }
        }
        n nVar3 = b9Var.C;
        d08.q qVarF = null;
        if (nVar3 != null) {
            try {
                qVarF = b.F((v) q15.b1.B0(cVar, nVar3, p.B(v.class), null));
            } catch (IllegalArgumentException unused3) {
            }
        }
        return new b3(b1VarD, qVarF);
    }
}
