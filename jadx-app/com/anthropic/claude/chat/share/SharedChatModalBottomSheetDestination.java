package com.anthropic.claude.chat.share;

import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import e65.c6;
import java.util.List;
import k09.lq;

/* JADX INFO: loaded from: classes4.dex */
public interface SharedChatModalBottomSheetDestination extends g32.j {
    public static final Closed B = null;
    public static final PreviewLink C = null;
    public static final ReplyLabelHelp D = null;
    public static final ViewCode F = null;
    public static final ViewCollapsedTools G = null;
    public static final ViewCombinedSources H = null;
    public static final ViewEvent J = null;
    public static final ViewEvents K = null;
    public static final ViewSources L = null;
    public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination\nsm0m1m2m3m4m5m6m7m8";

    public static final class Closed extends g51.b implements SharedChatModalBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-856860300, "Closed");
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.Closed\no";
    }

    public static final class PreviewLink extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.PreviewLink\nsource\nurl\nc:Mn?T";
        public final lq B;
        public final String C;

        public PreviewLink(lq lqVar, String str) {
            this.B = lqVar;
            this.C = str;
        }
    }

    public static final class ReplyLabelHelp extends g51.c implements SharedChatModalBottomSheetDestination, UntrackedDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ReplyLabelHelp\nversion\nc:T";
        public final String B;

        public ReplyLabelHelp(String str) {
            this.B = str;
        }

        public final String toString() {
            return g32.k.C(this);
        }
    }

    public static final class ViewCode extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewCode\ncode\nlanguage\nc:T:?T";
        public final String B;
        public final String C;

        public ViewCode(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    public static final class ViewCollapsedTools extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final c6 C = null;
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewCollapsedTools\nblockIds\nc:[m1";
        public final List B;

        public ViewCollapsedTools(List list) {
            this.B = list;
        }
    }

    public static final class ViewCombinedSources extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final lq D = null;
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewCombinedSources\ncitations\notherSources\nc:[m2:[m2";
        public final List B;
        public final List C;

        public ViewCombinedSources(List list, List list2) {
            this.B = list;
            this.C = list2;
        }
    }

    public static final class ViewEvent extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewEvent\nmessageId\nc:VÈÇ";
        public final String B;

        public ViewEvent(String str) {
            this.B = str;
        }
    }

    public static final class ViewEvents extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewEvents\nmessageIds\nc:[Ç";
        public final List B;

        public ViewEvents(List list) {
            this.B = list;
        }
    }

    public static final class ViewSources extends g51.c implements SharedChatModalBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewSources\ncitationId\nc:T";
        public final String B;

        public ViewSources(String str) {
            this.B = str;
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
