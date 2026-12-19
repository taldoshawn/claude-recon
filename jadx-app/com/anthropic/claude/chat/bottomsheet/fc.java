package com.anthropic.claude.chat.bottomsheet;

import d71.h7;
import d98.bs7;
import d98.dq8;
import e00.fx;
import f16.bh6;

/* JADX INFO: loaded from: classes4.dex */
public final class fc {
    public final ChatScreenModalBottomSheetDestination B;
    public final bs7 C;
    public final h7 D;
    public final h9.cj F = h9.j.BH(null);
    public l08.j G;
    public fx H;

    public fc(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, bs7 bs7Var, h7 h7Var) {
        this.B = chatScreenModalBottomSheetDestination;
        this.C = bs7Var;
        this.D = h7Var;
    }

    public final bh6 B() {
        return (bh6) this.F.getValue();
    }

    public final boolean C(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        l08.j jVar = this.G;
        if (jVar == null) {
            return false;
        }
        Object obj = ((l51.b) jVar.CG.getValue()).B.B;
        CollapsedToolsSheetDestination.HostPage hostPage = obj instanceof CollapsedToolsSheetDestination.HostPage ? (CollapsedToolsSheetDestination.HostPage) obj : null;
        return p70.q.H(hostPage != null ? hostPage.B : null, chatScreenModalBottomSheetDestination);
    }

    public final boolean D(CollapsedToolsSheetDestination collapsedToolsSheetDestination, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        l08.j jVar = this.G;
        if (jVar == null) {
            return false;
        }
        if (!C(chatScreenModalBottomSheetDestination)) {
            jVar = null;
        }
        if (jVar == null) {
            return false;
        }
        l51.h.B9(jVar, new dq8(collapsedToolsSheetDestination, (byte) 18));
        return true;
    }
}
