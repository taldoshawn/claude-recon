package com.anthropic.claude.project.details;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface TickedChatsSheetDestination extends j {
    public static final Closed B = null;
    public static final Move C = null;
    public static final String a = "com.anthropic.claude.project.details.TickedChatsSheetDestination\nsm0m1";

    public static final class Closed extends g51.b implements TickedChatsSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-1739750066, "Closed");
        public static final String a = "com.anthropic.claude.project.details.TickedChatsSheetDestination.Closed\no";
    }

    public static final class Move extends g51.c implements TickedChatsSheetDestination {
        public static final String a = "com.anthropic.claude.project.details.TickedChatsSheetDestination.Move\nchatIds\nsessions\nc:(É:I";
        public final Set B;
        public final int C;

        public Move(int i, Set set) {
            this.B = set;
            this.C = i;
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
