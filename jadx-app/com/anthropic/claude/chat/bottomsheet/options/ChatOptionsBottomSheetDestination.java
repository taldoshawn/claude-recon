package com.anthropic.claude.chat.bottomsheet.options;

import com.anthropic.claude.core.logging.EmptyDestination;
import d08.r;
import d08.x;
import g32.j;
import java.util.List;
import k32.cc;
import k32.cd;
import k32.d2;
import k32.d3;

/* JADX INFO: loaded from: classes.dex */
public interface ChatOptionsBottomSheetDestination extends j {
    public static final AddFromMcpServer B = null;
    public static final SelectPermissionMode B0 = null;
    public static final SelectProject B1 = null;
    public static final SelectSkill B2 = null;
    public static final SkillDetail B3 = null;
    public static final SkillEdit B4 = null;
    public static final TagValues B5 = null;
    public static final Tags B6 = null;
    public static final AddToChat C = null;
    public static final Closed D = null;
    public static final ComputerStatus F = null;
    public static final ConnectorAccountKind G = null;
    public static final ConnectorDirectory H = null;
    public static final ConnectorDirectoryDetail J = null;
    public static final ConnectorDirectoryDetailById K = null;
    public static final ConnectorDirectoryNames L = null;
    public static final Connectors M = null;
    public static final LocalDevices N = null;
    public static final McpPromptTemplate P = null;
    public static final McpServerTools Q = null;
    public static final McpSetAllToolsPermission R = null;
    public static final McpToolPermission S = null;
    public static final ModuleRowPage T = null;
    public static final NewProject V = null;
    public static final Plans W = null;
    public static final SelectArtifact X = null;
    public static final SelectDevice Z = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination\nsm0m1m2m3m4m5m6m7m8m9m:m;m<m=m>m?m@mAmBmCmDmEmFmGmHmImJ";

    /* JADX INFO: loaded from: classes4.dex */
    public static final class AddFromMcpServer extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.AddFromMcpServer\nserverId\nc:VÙ×";
        public final String B;

        public AddFromMcpServer(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class AddToChat extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final AddToChat INSTANCE = new AddToChat(1833309287, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.AddToChat\no";

        @Override // g51.b
        public final String toString() {
            return "AddToChat";
        }
    }

    public static final class Closed extends g51.b implements ChatOptionsBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-2138860967, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ComputerStatus extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final ComputerStatus INSTANCE = new ComputerStatus(-2055098662, "ComputerStatus");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ComputerStatus\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorAccountKind extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorAccountKind\nover\nc:M";
        public final ChatOptionsBottomSheetDestination B;

        public ConnectorAccountKind(ChatOptionsBottomSheetDestination chatOptionsBottomSheetDestination) {
            this.B = chatOptionsBottomSheetDestination;
        }

        public final ChatOptionsBottomSheetDestination B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorDirectory extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final ConnectorDirectory INSTANCE = new ConnectorDirectory(-330004979, "ConnectorDirectory");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorDirectory\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorDirectoryDetail extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorDirectoryDetail\nserver\nc:M";
        public final x B;

        public ConnectorDirectoryDetail(x xVar) {
            this.B = xVar;
        }

        public final x B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorDirectoryNames extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorDirectoryNames\nlist\nnames\nc:M:[T";
        public final r B;
        public final List C;

        public ConnectorDirectoryNames(r rVar, List list) {
            this.B = rVar;
            this.C = list;
        }

        public final r B38() {
            return this.B;
        }

        public final List B39() {
            return this.C;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Connectors extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final Connectors INSTANCE = new Connectors(-505018317, "Connectors");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.Connectors\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class LocalDevices extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final LocalDevices INSTANCE = new LocalDevices(-1792093665, "LocalDevices");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.LocalDevices\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class McpPromptTemplate extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.McpPromptTemplate\nserverId\npromptName\nc:VÙ×:T";
        public final String B;
        public final String C;

        public McpPromptTemplate(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        public final String B38() {
            return this.C;
        }

        public final String B39() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class McpSetAllToolsPermission extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.McpSetAllToolsPermission\nserverId\nc:VÙ×";
        public final String B;

        public McpSetAllToolsPermission(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class McpToolPermission extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final d3 D = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.McpToolPermission\nserverId\ntoolKey\nc:VÙ×:Vm2#0";
        public final String B;
        public final String C;

        public McpToolPermission(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        public static Object a(int i, Object obj) {
            return d2.B;
        }

        public final String B38() {
            return this.B;
        }

        public final String B39() {
            return this.C;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class NewProject extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final NewProject INSTANCE = new NewProject(556046278, "NewProject");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.NewProject\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Plans extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final Plans INSTANCE = new Plans(1328469981, "Plans");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.Plans\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectArtifact extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final SelectArtifact INSTANCE = new SelectArtifact(1402820315, "SelectArtifact");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SelectArtifact\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectDevice extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final SelectDevice INSTANCE = new SelectDevice(-322364001, "SelectDevice");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SelectDevice\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectPermissionMode extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final SelectPermissionMode INSTANCE = new SelectPermissionMode(-1414030757, "SelectPermissionMode");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SelectPermissionMode\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectProject extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final SelectProject INSTANCE = new SelectProject(1022506224, "SelectProject");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SelectProject\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectSkill extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final SelectSkill INSTANCE = new SelectSkill(3620328, "SelectSkill");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SelectSkill\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SkillDetail extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SkillDetail\nskillId\nc:T";
        public final String B;

        public SkillDetail(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SkillEdit extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SkillEdit\nskillId\nc:T";
        public final String B;

        public SkillEdit(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class TagValues extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.TagValues\nkeyId\nname\nquery\nc:T:T:T";
        public final String B;
        public final String C;
        public final String D;

        public TagValues(String str, String str2, String str3) {
            this.B = str;
            this.C = str2;
            this.D = str3;
        }

        public final String B38() {
            return this.B;
        }

        public final String C7() {
            return this.D;
        }

        public final String getName() {
            return this.C;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Tags extends g51.b implements ChatOptionsBottomSheetDestination {
        public static final Tags INSTANCE = new Tags(-649774010, "Tags");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.Tags\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorDirectoryDetailById extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final cd C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorDirectoryDetailById\nid\nc:Vm1#0";
        public final String B;

        public ConnectorDirectoryDetailById(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return cc.B;
        }

        public final String M0() {
            return this.B;
        }

        public /* synthetic */ ConnectorDirectoryDetailById(String str, int i) {
            this(str);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class McpServerTools extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.McpServerTools\nserverId\nc:VÙ×";
        public final String B;

        public McpServerTools(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }

        public /* synthetic */ McpServerTools(String str, int i) {
            this(str);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ModuleRowPage extends g51.c implements ChatOptionsBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ModuleRowPage\nrowKey\nsubPageKey\nisUntracked\nc:Tn?TzZ";
        public final String B;
        public final String C;
        public final boolean D;

        public /* synthetic */ ModuleRowPage(int i) {
            this("launch_option", null, (i & 4) == 0);
        }

        public final String B38() {
            return this.C;
        }

        @Override // g32.j
        public final boolean JV() {
            return this.D;
        }

        public final String PX() {
            return this.B;
        }

        public ModuleRowPage(String str, String str2, boolean z) {
            this.B = str;
            this.C = str2;
            this.D = z;
        }
    }
}
