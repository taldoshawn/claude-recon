package com.anthropic.claude.widget.codesessions;

import e81.gm;
import j77.z;
import j83.qb;
import java.util.ArrayList;
import java.util.List;
import k87.cg;
import k88.kj;
import k89.bd;
import k89.bk;
import k89.w;
import k92.v;
import p51.b2;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements gm {
    public final bd B;
    public final w C;
    public final v D;
    public final k89.v F;

    public n(bd bdVar, w wVar, v vVar, k89.v vVar2) {
        this.B = bdVar;
        this.C = wVar;
        this.D = vVar;
        this.F = vVar2;
    }

    @Override // e81.gm
    public final Object C(String str, p58.f fVar) {
        return b2.B;
    }

    @Override // e81.gm
    public final Object D(String str, p58.f fVar) {
        return G(str, new qb(this, fVar));
    }

    public final Object G(String str, qb qbVar) {
        Object objB6 = qbVar.CG;
        p51.j.F(objB6);
        byte b = qbVar.CH;
        bd bdVar = this.B;
        b2 b2Var = b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            qbVar.CK = str;
            qbVar.CH = (byte) 1;
            objB6 = p93.v.B6(bdVar.J, qbVar);
            if (objB6 != bVar) {
            }
        }
        if (b == 1) {
            str = (String) qbVar.CK;
        } else if (b != 2) {
            return b2Var;
        }
        qbVar.CK = null;
        qbVar.CH = (byte) 3;
        return ((bk) this.C).D(qbVar) == bVar ? bVar : b2Var;
        q qVar = (q) objB6;
        if (qVar != null) {
            List list = qVar.D;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!z.C0(((q.b) obj).B39()).equals(z.C0(str))) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != qVar.D.size()) {
                q qVar2 = new q(qVar.B, qVar.C, arrayList);
                cg cgVar = new cg((Object) this, (Object) qVar, (byte) 8);
                qbVar.CK = null;
                qbVar.CH = (byte) 2;
                if (bdVar.N(qVar2, cgVar, new kj(bdVar, qbVar, (byte) 5)) != bVar) {
                    qbVar.CK = null;
                    qbVar.CH = (byte) 3;
                    if (((bk) this.C).D(qbVar) == bVar) {
                    }
                }
            }
        }
    }
}
