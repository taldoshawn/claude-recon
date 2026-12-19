package g51;

import h9.bf;
import j6.w;
import m1.c7;
import m3.b9;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final void B(h9.m mVar, w wVar, c7 c7Var) {
        bf bfVar = (bf) mVar;
        int iHashCode = Long.hashCode(bfVar.BV);
        i9.j jVarS = bfVar.S();
        w wVarD = j6.b.D(mVar, wVar);
        bfVar.CJ();
        if (bfVar.BT) {
            m3.h.JN.getClass();
            bfVar.R(b9.L4);
        } else {
            bfVar.CT();
        }
        m3.h.JN.getClass();
        h9.j.BW(mVar, c7Var, m3.g.G);
        h9.j.BW(mVar, jVarS, m3.g.F);
        h9.j.BW(mVar, Integer.valueOf(iHashCode), m3.g.H);
        h9.j.BR(mVar);
        h9.j.BW(mVar, wVarD, m3.g.D);
    }
}
