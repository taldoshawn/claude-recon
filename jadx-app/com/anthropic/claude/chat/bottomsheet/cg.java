package com.anthropic.claude.chat.bottomsheet;

import e00.gg;
import h14.h3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends g51.f implements p69.g {
    public final /* synthetic */ h3 CH;
    public final /* synthetic */ fc CJ;
    public final /* synthetic */ List CK;
    public final /* synthetic */ gg CL;
    public final /* synthetic */ e65.c6 CM;
    public final /* synthetic */ p69.g CN;
    public final /* synthetic */ boolean CP;
    public final /* synthetic */ p69.j JX;
    public final /* synthetic */ p69.j JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(h3 h3Var, fc fcVar, List list, gg ggVar, e65.c6 c6Var, p69.g gVar, boolean z, p69.j jVar, p69.j jVar2) {
        super(1, null);
        this.CH = h3Var;
        this.CJ = fcVar;
        this.CK = list;
        this.CL = ggVar;
        this.CM = c6Var;
        this.CN = gVar;
        this.CP = z;
        this.JX = jVar;
        this.JZ = jVar2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination;
        p51.j.F(obj);
        h3 h3Var = this.CH;
        boolean zQ = h3Var.Q();
        p51.b2 b2Var = p51.b2.B;
        if (zQ) {
            fc fcVar = this.CJ;
            if (fcVar != null && (chatScreenModalBottomSheetDestination = fcVar.B) != null) {
                h3Var.X(new CollapsedToolsSheetDestination.HostPage(chatScreenModalBottomSheetDestination));
                return b2Var;
            }
            List list = (List) p52.b2.D9(this.CK);
            if (list == null) {
                list = p52.b9.CF;
            }
            e65.c6 c6Var = this.CM;
            gg ggVar = this.CL;
            CollapsedToolsSheetDestination collapsedToolsSheetDestination = null;
            if (ggVar != null && !ggVar.B38() && c6Var == null) {
                Iterator it = list.iterator();
                Object obj2 = null;
                boolean z8 = false;
                while (true) {
                    if (!it.hasNext()) {
                        if (!z8) {
                            break;
                        }
                        break;
                    }
                    Object next = it.next();
                    e55.b7 b7Var = (e55.b7) next;
                    if (!ggVar.K1 || !(b7Var instanceof e55.b5)) {
                        obj2 = next;
                        if (!z8) {
                            z8 = true;
                        }
                    }
                    obj2 = null;
                    break;
                }
                e55.b7 b7Var2 = (e55.b7) obj2;
                if (b7Var2 != null) {
                    collapsedToolsSheetDestination = (CollapsedToolsSheetDestination) this.CN.invoke(b7Var2);
                }
            }
            if (c6Var != null) {
                z = this.CP;
            } else {
                z = false;
                if (collapsedToolsSheetDestination != null && list.size() == 1 && (ggVar == null || ggVar.L1 == 4)) {
                    z = true;
                }
            }
            if (!z) {
                h3Var.X(CollapsedToolsSheetDestination.Summary.INSTANCE);
            }
            if (collapsedToolsSheetDestination != null) {
                h3Var.X(collapsedToolsSheetDestination);
            }
            if (c6Var != null) {
                e65.bm bmVar = (e65.bm) this.JZ.invoke(c6Var, null);
                h3Var.X(this.JX.invoke(c6Var, bmVar != null ? bmVar.KG : null));
            }
        }
        return b2Var;
    }
}
