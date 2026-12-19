package com.anthropic.claude.chat.bottomsheet;

import d54.sm;
import d98.b31;
import e00.fm;
import h14.gz;
import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dm {
    public static boolean B(sm smVar, fm fmVar, b31 b31Var) {
        Boolean bool = (Boolean) smVar.invoke();
        if (bool == null) {
            bool = (Boolean) fmVar.invoke();
        }
        return bool.booleanValue() && !((Boolean) b31Var.invoke()).booleanValue();
    }

    public static gz C(boolean z) {
        return z ? gz.CF : gz.CG;
    }

    public static Boolean D(ArrayList arrayList) {
        Object objPrevious;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) objPrevious;
            if (!p70.q.H(chatScreenModalBottomSheetDestination, ChatScreenModalBottomSheetDestination.Closed.INSTANCE) && bp.F(chatScreenModalBottomSheetDestination) != 2) {
                break;
            }
        }
        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = (ChatScreenModalBottomSheetDestination) objPrevious;
        if (chatScreenModalBottomSheetDestination2 != null) {
            return Boolean.valueOf(bp.F(chatScreenModalBottomSheetDestination2) == 1);
        }
        return null;
    }
}
