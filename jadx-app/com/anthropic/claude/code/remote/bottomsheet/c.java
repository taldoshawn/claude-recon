package com.anthropic.claude.code.remote.bottomsheet;

import f16.cq3;
import f16.dh6;
import f16.dp8;
import f16.dq9;
import f16.dr0;
import j18.dv3;
import j18.lz;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final CodeRemoteBottomSheetDestination B(lz lzVar, dh6 dh6Var, List list) {
        dr0 dr0Var = (dr0) p52.b2.D9(cq3.DH(lzVar.K1));
        if (dr0Var != null) {
            if (!list.isEmpty() || !lzVar.K4.isEmpty()) {
                dr0Var = null;
            }
            if (dr0Var != null) {
                if (!(dr0Var instanceof dq9)) {
                    return new CodeRemoteBottomSheetDestination.ToolCallRunDetail((dp8) dr0Var);
                }
                dv3 dv3Var = ((dq9) dr0Var).JX;
                Map map = dh6Var.JZ;
                String str = dv3Var.CF;
                String str2 = (String) map.get(str);
                return str2 != null ? new CodeRemoteBottomSheetDestination.TaskDetail(str2, false, str) : new CodeRemoteBottomSheetDestination.ToolCallDetail(dv3Var);
            }
        }
        return new CodeRemoteBottomSheetDestination.CollapsedToolCalls(lzVar, list);
    }
}
