package com.anthropic.claude.sessions.api;

import i97.l1;
import i97.l3;
import j10.j9;
import j18.dm2;
import j18.dm5;
import j18.pl;
import j18.pq;
import j18.q8;
import java.util.Iterator;
import java.util.List;
import p58.f;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements j9 {
    public final j9 B;

    public d(j9 j9Var) {
        this.B = j9Var;
    }

    @Override // j10.j9
    public final Object C(String str, l1 l1Var) {
        return this.B.C(str, l1Var);
    }

    @Override // j10.j9
    public final Object D(String str, String str2, l3 l3Var) {
        return this.B.D(str, str2, l3Var);
    }

    @Override // j10.j9
    public final Object F(String str, List list, String str2, f fVar) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dm5 dm5Var = (dm5) it.next();
                dm2 dm2Var = dm5Var instanceof dm2 ? (dm2) dm5Var : null;
                q8 q8Var = dm2Var != null ? dm2Var.F : null;
                pq pqVar = !(q8Var instanceof pq) ? null : (pq) q8Var;
                if (pqVar != null) {
                    p61.c cVar = pl.CH;
                    if (!cVar.isEmpty()) {
                        Iterator it2 = cVar.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (!((pl) it2.next()).CF.equals(pqVar.B));
                    }
                }
                return new d27.c(new FeedWriteRefusedException("Refused: this stream may send only ui_* requests to the session's worker"));
            }
        }
        return this.B.F(str, list, str2, fVar);
    }
}
