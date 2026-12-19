package com.anthropic.claude.app;

import d37.h2;
import h9.c6;
import j77.f6;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b7 implements p69.g {
    public final /* synthetic */ String CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ c6 CJ;

    public b7(String str, p69.b bVar, String str2, c6 c6Var) {
        this.CF = str;
        this.CG = bVar;
        this.CH = str2;
        this.CJ = c6Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Object next;
        String str = ((g65.m) obj).B;
        String strM = g65.m.M(str);
        String str2 = this.CF;
        if (p70.q.H(strM, str2.concat("/exit/close"))) {
            this.CG.invoke();
        }
        if (p70.q.H(g65.m.M(str), str2.concat("/exit/actions"))) {
            String strB5 = g65.m.B5(str, "state");
            if (strB5 == null) {
                strB5 = "";
            }
            if (f6.B8(this.CH, strB5)) {
                String strB6 = g65.m.B5(str, "items");
                if (strB6 == null) {
                    strB6 = "";
                }
                Iterator it = w.G(strB6).iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!p70.q.H(((h2) next).F, "back"));
                this.CJ.setValue((h2) next);
            }
        }
        String strM2 = g65.m.M(str);
        return Boolean.valueOf(p79.b5.C5(strM2 != null ? strM2 : "", str2.concat("/exit/"), false));
    }
}
