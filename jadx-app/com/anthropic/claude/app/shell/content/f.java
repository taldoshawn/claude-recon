package com.anthropic.claude.app.shell.content;

import d55.gt;
import d55.gv;
import d55.gw;
import l04.d0;
import l04.fd;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static gw B(fd fdVar) {
        d0 d0Var = fdVar.D;
        ScheduledTaskLinkHint scheduledTaskLinkHint = d0Var instanceof ScheduledTaskLinkHint ? (ScheduledTaskLinkHint) d0Var : null;
        if (scheduledTaskLinkHint != null) {
            return new gt(scheduledTaskLinkHint.B, scheduledTaskLinkHint.R7(fdVar.H));
        }
        if (d0Var instanceof CoworkListHint) {
            return gv.CH;
        }
        return null;
    }
}
