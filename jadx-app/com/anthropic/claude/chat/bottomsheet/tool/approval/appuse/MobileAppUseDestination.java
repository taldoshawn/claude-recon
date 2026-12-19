package com.anthropic.claude.chat.bottomsheet.tool.approval.appuse;

import com.anthropic.claude.core.logging.EmptyDestination;
import d08.c9;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface MobileAppUseDestination extends j {
    public static final Approval B = null;
    public static final CalendarSelection C = null;
    public static final Dismissed D = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination\nsm0m1m2";

    public static final class Approval extends g51.b implements MobileAppUseDestination {
        public static final Approval INSTANCE = new Approval(-303379473, "Approval");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination.Approval\no";
    }

    public static final class CalendarSelection extends g51.c implements MobileAppUseDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination.CalendarSelection\napprovalOnDone\nc:?M";
        public final c9 B;

        public CalendarSelection(c9 c9Var) {
            this.B = c9Var;
        }
    }

    public static final class Dismissed extends g51.b implements MobileAppUseDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(1256756349, "Dismissed");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination.Dismissed\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
