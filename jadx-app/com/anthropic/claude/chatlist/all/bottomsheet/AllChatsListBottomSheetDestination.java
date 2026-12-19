package com.anthropic.claude.chatlist.all.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;
import g51.b;
import g51.c;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface AllChatsListBottomSheetDestination extends j {
    public static final Closed B = null;
    public static final SelectProject C = null;
    public static final String a = "com.anthropic.claude.chatlist.all.bottomsheet.AllChatsListBottomSheetDestination\nsm0m1";

    public static final class Closed extends b implements AllChatsListBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-1912845046, null);
        public static final String a = "com.anthropic.claude.chatlist.all.bottomsheet.AllChatsListBottomSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    public static final class SelectProject extends c implements AllChatsListBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chatlist.all.bottomsheet.AllChatsListBottomSheetDestination.SelectProject\nchatIds\nsessions\nc:(ÉzI";
        public final Set B;
        public final int C;

        public SelectProject(int i, Set set) {
            this.B = set;
            this.C = i;
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
