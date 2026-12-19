package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes4.dex */
public interface ResearchDetailsSheetDestination extends g32.j {
    public static final Dismissed B = null;
    public static final ResearchSources C = null;
    public static final ResearchTimeline D = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination\nsm0m1m2";

    public static final class Dismissed extends g51.b implements ResearchDetailsSheetDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-1379027998, "Dismissed");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination.Dismissed\no";
    }

    public static final class ResearchSources extends g51.b implements ResearchDetailsSheetDestination {
        public static final ResearchSources INSTANCE = new ResearchSources(-865411562, "ResearchSources");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination.ResearchSources\no";
    }

    public static final class ResearchTimeline extends g51.b implements ResearchDetailsSheetDestination {
        public static final ResearchTimeline INSTANCE = new ResearchTimeline(-585966173, "ResearchTimeline");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination.ResearchTimeline\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
