package com.anthropic.claude.chat.approval;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface ScheduleTaskSheetPage extends j {
    public static final Dismissed B = null;
    public static final ScheduleTaskApproval C = null;
    public static final String a = "com.anthropic.claude.chat.approval.ScheduleTaskSheetPage\nsm0m1";

    public static final class Dismissed extends g51.b implements ScheduleTaskSheetPage, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-1776578601, "Dismissed");
        public static final String a = "com.anthropic.claude.chat.approval.ScheduleTaskSheetPage.Dismissed\no";
    }

    public static final class ScheduleTaskApproval extends g51.b implements ScheduleTaskSheetPage {
        public static final ScheduleTaskApproval INSTANCE = new ScheduleTaskApproval(-1544359119, "ScheduleTaskApproval");
        public static final String a = "com.anthropic.claude.chat.approval.ScheduleTaskSheetPage.ScheduleTaskApproval\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
