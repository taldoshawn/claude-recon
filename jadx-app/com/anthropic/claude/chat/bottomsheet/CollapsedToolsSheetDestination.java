package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;
import d54.ss;

/* JADX INFO: loaded from: classes4.dex */
public interface CollapsedToolsSheetDestination extends g32.j {
    public static final Dismissed B = null;
    public static final HostPage C = null;
    public static final ListedTaskPage D = null;
    public static final ListedTaskPageById F = null;
    public static final Narration G = null;
    public static final ProductPage H = null;
    public static final Sources J = null;
    public static final StepTask K = null;
    public static final Summary L = null;
    public static final TaskList M = null;
    public static final Thinking N = null;
    public static final ToolContent P = null;
    public static final Viewer Q = null;
    public static final WholeFile R = null;
    public static final WholeStep S = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination\nsm0m1m2m3m4m5m6m7m8m9m:m;m<m=m>";

    public static final class Dismissed extends g51.b implements CollapsedToolsSheetDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-2072294019, "Dismissed");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Dismissed\no";
    }

    public static final class HostPage extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.HostPage\nsheet\nc:M";
        public final ChatScreenModalBottomSheetDestination B;

        public HostPage(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
            this.B = chatScreenModalBottomSheetDestination;
        }

        public final String toString() {
            return ss.N("HostPage(", g32.k.C(this.B), ")");
        }
    }

    public static final class ListedTaskPage extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ListedTaskPage\nblockId\ncall\nrowKey\nc:M:Véên?T";
        public final e65.c6 B;
        public final String C;
        public final String D;

        public ListedTaskPage(e65.c6 c6Var, String str, String str2) {
            this.B = c6Var;
            this.C = str;
            this.D = str2;
        }
    }

    public static final class ListedTaskPageById extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ListedTaskPageById\nblockId\ntaskId\nnameFingerprint\nrowKey\nc:M:T:In?T";
        public final e65.c6 B;
        public final String C;
        public final int D;
        public final String F;

        public ListedTaskPageById(e65.c6 c6Var, String str, int i, String str2) {
            this.B = c6Var;
            this.C = str;
            this.D = i;
            this.F = str2;
        }

        public final String toString() {
            return "ListedTaskPageById(blockId=" + this.B + ", rowKey=" + this.F + ")";
        }
    }

    public static final class Narration extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Narration\nblockId\nc:M";
        public final e65.c6 B;

        public Narration(e65.c6 c6Var) {
            this.B = c6Var;
        }
    }

    public static final class ProductPage extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ProductPage\nname\nc:T";
        public final String B;

        public ProductPage(String str) {
            this.B = str;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Sources extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Sources\nblockId\nrowKey\nc:Mn?T";
        public final e65.c6 B;
        public final String C;

        public Sources(e65.c6 c6Var, String str) {
            this.B = c6Var;
            this.C = str;
        }
    }

    public static final class StepTask extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.StepTask\nblockId\nrowKey\nc:Mn?T";
        public final e65.c6 B;
        public final String C;

        public StepTask(e65.c6 c6Var, String str) {
            this.B = c6Var;
            this.C = str;
        }
    }

    public static final class Summary extends g51.b implements CollapsedToolsSheetDestination {
        public static final Summary INSTANCE = new Summary(1192547706, "Summary");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Summary\no";
    }

    public static final class TaskList extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.TaskList\nblockId\nrowKey\nc:Mn?T";
        public final e65.c6 B;
        public final String C;

        public TaskList(e65.c6 c6Var, String str) {
            this.B = c6Var;
            this.C = str;
        }
    }

    public static final class Thinking extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Thinking\nblockId\nc:M";
        public final e65.c6 B;

        public Thinking(e65.c6 c6Var) {
            this.B = c6Var;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class ToolContent extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ToolContent\nblockId\nrowKey\nc:Mn?T";
        public final e65.c6 B;
        public final String C;

        public ToolContent(e65.c6 c6Var, String str) {
            this.B = c6Var;
            this.C = str;
        }
    }

    public static final class Viewer extends g51.b implements CollapsedToolsSheetDestination, EmptyDestination {
        public static final Viewer INSTANCE = new Viewer(-1965164098, "Viewer");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.Viewer\no";
    }

    public static final class WholeFile extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.WholeFile\nblockId\nrowKey\nc:Mn?T";
        public final e65.c6 B;
        public final String C;

        public WholeFile(e65.c6 c6Var, String str) {
            this.B = c6Var;
            this.C = str;
        }
    }

    public static final class WholeStep extends g51.c implements CollapsedToolsSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.WholeStep\nblockId\ntoolUseId\nrowKey\nc:M:Véên?T";
        public final e65.c6 B;
        public final String C;
        public final String D;

        public WholeStep(e65.c6 c6Var, String str, String str2) {
            this.B = c6Var;
            this.C = str;
            this.D = str2;
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
