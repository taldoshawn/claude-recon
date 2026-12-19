package com.anthropic.claude.code.sessionpicturesonchatscreen.ui;

import c31.k;
import c31.m;
import c42.s;
import f33.cj0;
import f36.lc;
import f38.j;
import f60.hn;
import f88.mz;
import k92.b8;
import p58.f;
import q41.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements k {
    public final /* synthetic */ f38.k B;
    public final /* synthetic */ j C;
    public final /* synthetic */ s D;

    public c(f38.k kVar, j jVar, s sVar) {
        this.B = kVar;
        this.C = jVar;
        this.D = sVar;
    }

    @Override // c31.k
    public final Object B(f fVar) {
        return C(new lc(this, fVar, (byte) 5));
    }

    public final Object C(lc lcVar) throws CodeSessionImages$NotRead {
        Object objP1 = lcVar.CG;
        p51.j.F(objP1);
        if (!lcVar.CH) {
            mz mzVar = this.C.B;
            lcVar.CH = true;
            f38.k kVar = this.B;
            objP1 = kVar.P1(mzVar, false, false, new cj0(kVar, lcVar, (byte) 22));
            p59.b bVar = p59.b.CF;
            if (objP1 == bVar) {
                return bVar;
            }
        }
        hn hnVar = (hn) objP1;
        if (hnVar == null) {
            throw new CodeSessionImages$NotRead("the session picture was not read");
        }
        l lVar = new l();
        lVar.m18write(hnVar.CF);
        return new m(b8.H(lVar, this.D.H), null, c29.k.CJ);
    }
}
