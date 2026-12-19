package com.anthropic.claude.chat.bottomsheet;

import d98.hn;
import d98.mm;
import f88.jr;
import f88.jt;
import java.util.Iterator;
import java.util.Set;
import k32.fm;

/* JADX INFO: loaded from: classes4.dex */
public final class cs implements p69.g {
    public final /* synthetic */ mm CF;

    public cs(mm mmVar) {
        this.CF = mmVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Object next;
        jr jrVar;
        String str = ((fm) obj).B;
        b64.q qVar = this.CF.B76;
        if (qVar == null) {
            return null;
        }
        Iterator<E> it = ((hn) qVar.CH).CG.SG().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            jt jtVar = (jt) next;
            String str2 = jtVar.K3;
            if ((str2 != null ? p70.q.H(str2, str) : false) && jtVar.K6 && ((jrVar = jtVar.JZ) == jr.CF || jrVar == jr.CL)) {
                break;
            }
        }
        jt jtVar2 = (jt) next;
        if (jtVar2 == null) {
            return null;
        }
        boolean z = true;
        if (!jtVar2.K7 && !((Set) ((h9.cj) qVar.CK).getValue()).contains(new f88.q(jtVar2.JX))) {
            z = false;
        }
        return new e71.dq(z, new e71.dh(qVar, jtVar2, (byte) 11));
    }
}
