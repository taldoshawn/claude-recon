package com.anthropic.claude.code.remote.bottomsheet;

import c70.j5;
import c70.lt;
import c70.q5;
import c70.vh;
import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import f16.b95;
import f16.dp8;
import f16.dt2;
import f33.c51;
import f33.vk;
import f36.lf;
import h34.hl;
import j18.b38;
import j18.dv3;
import j18.lx;
import j18.lz;
import j18.ns;
import java.util.List;
import k32.cp;
import k73.fj;

/* JADX INFO: loaded from: classes4.dex */
public interface CodeRemoteBottomSheetDestination extends g32.j {

    public static final class ApprovalDiffDetail extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final String C;
        public final String D;
        public final boolean F;

        public ApprovalDiffDetail(String str, String str2, String str3, boolean z) {
            this.B = str;
            this.C = str2;
            this.D = str3;
            this.F = z;
        }
    }

    public static final class AttachmentMedia extends g51.c implements AttachmentViewer {
        public final j10.b JX;
        public final q5 JZ;

        public AttachmentMedia(j10.b bVar, q5 q5Var) {
            this.JX = bVar;
            this.JZ = q5Var;
        }

        @Override // g51.c
        public final Object B37() {
            return new Object[]{this.JX, Integer.valueOf(this.JZ.ordinal() + 1)};
        }
    }

    public static final class AttachmentOffice extends g51.c implements AttachmentViewer {
        public final j10.b JX;
        public final String JZ;
        public final hl K0;

        public AttachmentOffice(j10.b bVar, String str, hl hlVar) {
            this.JX = bVar;
            this.JZ = str;
            this.K0 = hlVar;
        }

        @Override // g51.c
        public final Object B37() {
            return new Object[]{this.JX, new cp(this.JZ), Integer.valueOf(this.K0.ordinal() + 1)};
        }
    }

    public static final class AttachmentOptions extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final AttachmentOptions CH = new AttachmentOptions(260796188, "AttachmentOptions");
    }

    public static final class AttachmentPdf extends g51.b implements AttachmentViewer {
        public static final AttachmentPdf CH = new AttachmentPdf(-379942800, "AttachmentPdf");
    }

    public static final class AttachmentText extends g51.c implements AttachmentViewer {
        public final j10.b B;

        public AttachmentText(j10.b bVar) {
            this.B = bVar;
        }
    }

    public interface AttachmentViewer extends CodeRemoteBottomSheetDestination {
    }

    public static final class AttachmentWebPage extends g51.c implements AttachmentViewer {
        public final j10.b B;
        public final String C;
        public final boolean D;

        public AttachmentWebPage(j10.b bVar, String str, boolean z) {
            this.B = bVar;
            this.C = str;
            this.D = z;
        }
    }

    public static final class BackgroundShellOutput extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;

        public BackgroundShellOutput(String str) {
            this.B = str;
        }
    }

    public static final class BackgroundTasksDetail extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final BackgroundTasksDetail CH = new BackgroundTasksDetail(412628498, "BackgroundTasksDetail");
    }

    public static final class BackgroundWorkflow extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;

        public BackgroundWorkflow(String str) {
            this.B = str;
        }
    }

    public static final class BuyCredits extends g51.c implements CodeRemoteBottomSheetDestination {
        public final vh JX;

        public BuyCredits(vh vhVar) {
            this.JX = vhVar;
        }

        @Override // g51.c
        public final Object B37() {
            return Integer.valueOf(this.JX.ordinal() + 1);
        }
    }

    public static final class ChannelEvents extends g51.c implements CodeRemoteBottomSheetDestination {
        public final lx B;

        public ChannelEvents(lx lxVar) {
            this.B = lxVar;
        }
    }

    public static final class ChannelMessage extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final String C;

        public ChannelMessage(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    public static final class Closed extends g51.b implements CodeRemoteBottomSheetDestination, EmptyDestination {
        public static final Closed CH = new Closed(-1097440021, "Closed");
    }

    public static final class CollapsedToolCalls extends g51.c implements StepPage {
        public final lz B;
        public final List C;

        public CollapsedToolCalls(lz lzVar, List list) {
            this.B = lzVar;
            this.C = list;
        }
    }

    public static final class ConnectorAccountKind extends g51.c implements CodeRemoteBottomSheetDestination {
        public final CodeRemoteBottomSheetDestination B;

        public ConnectorAccountKind(CodeRemoteBottomSheetDestination codeRemoteBottomSheetDestination) {
            this.B = codeRemoteBottomSheetDestination;
        }
    }

    public static final class ConnectorDirectory extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final ConnectorDirectory CH = new ConnectorDirectory(561384863, "ConnectorDirectory");
    }

    public static final class ConnectorDirectoryDetail extends g51.c implements CodeRemoteBottomSheetDestination {
        public final d08.x B;

        public ConnectorDirectoryDetail(d08.x xVar) {
            this.B = xVar;
        }
    }

    public static final class ConnectorDirectoryDetailById extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;

        public ConnectorDirectoryDetailById(String str) {
            this.B = str;
        }
    }

    public static final class ConnectorDirectoryNames extends g51.c implements CodeRemoteBottomSheetDestination {
        public final d08.r B;
        public final List C;

        public ConnectorDirectoryNames(d08.r rVar, List list) {
            this.B = rVar;
            this.C = list;
        }
    }

    public static final class Connectors extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final Connectors CH = new Connectors(1581859269, "Connectors");
    }

    public static final class DiffBaseSelection extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final DiffBaseSelection CH = new DiffBaseSelection(-1993219881, "DiffBaseSelection");
    }

    public static final class DiffCommitSelection extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final DiffCommitSelection CH = new DiffCommitSelection(-1037583823, "DiffCommitSelection");
    }

    public static final class DiffView extends g51.c implements CodeRemoteBottomSheetDestination {
        public final lf B;

        public DiffView(lf lfVar) {
            this.B = lfVar;
        }
    }

    public static final class EffortSelection extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final EffortSelection CH = new EffortSelection(105248097, "EffortSelection");
    }

    public static final class FullMessage extends g51.c implements StepPage {
        public final String B;

        public FullMessage(String str) {
            this.B = str;
        }
    }

    public static final class InitChecklist extends g51.c implements CodeRemoteBottomSheetDestination {
        public final j12.f B;

        public InitChecklist(j12.f fVar) {
            this.B = fVar;
        }
    }

    public static final class LaunchOption extends g51.c implements CodeRemoteBottomSheetDestination, UntrackedDestination {
        public final String B;

        public LaunchOption(String str) {
            this.B = str;
        }
    }

    public static final class ModelSelection extends g51.c implements CodeRemoteBottomSheetDestination {
        public final j5 JX;

        public ModelSelection(j5 j5Var) {
            this.JX = j5Var;
        }

        @Override // g51.c
        public final Object B37() {
            return Integer.valueOf(this.JX.ordinal() + 1);
        }
    }

    public static final class NextStepRecordDetail extends g51.c implements StepPage {
        public final vk B;

        public NextStepRecordDetail(vk vkVar) {
            this.B = vkVar;
        }
    }

    public static final class PermissionModeSelection extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final PermissionModeSelection CH = new PermissionModeSelection(-336126981, "PermissionModeSelection");
    }

    public static final class PlanView extends g51.c implements StepPage {
        public final dv3 B;

        public PlanView(dv3 dv3Var) {
            this.B = dv3Var;
        }
    }

    public static final class ReceivedMessageDetail extends g51.c implements StepPage {
        public final String JX;
        public final b38 JZ;
        public final String K0;
        public final ns K1;

        public ReceivedMessageDetail(String str, b38 b38Var, String str2, ns nsVar) {
            this.JX = str;
            this.JZ = b38Var;
            this.K0 = str2;
            this.K1 = nsVar;
        }

        @Override // g51.c
        public final Object B37() {
            ns nsVar = this.K1;
            return new Object[]{this.JX, this.JZ, this.K0, nsVar != null ? Integer.valueOf(nsVar.ordinal() + 1) : null};
        }
    }

    public static final class RenderedRead extends g51.c implements StepPage {
        public final c51 B;

        public RenderedRead(c51 c51Var) {
            this.B = c51Var;
        }
    }

    public static final class ScheduleTaskDetails extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;

        public ScheduleTaskDetails(String str) {
            this.B = str;
        }
    }

    public static final class SelectText extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;

        public SelectText(String str) {
            this.B = str;
        }
    }

    public static final class SessionArtifacts extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionArtifacts CH = new SessionArtifacts(1065896874, "SessionArtifacts");
    }

    public static final class SessionDebugDetails extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionDebugDetails CH = new SessionDebugDetails(277858566, "SessionDebugDetails");
    }

    public static final class SessionDetails extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionDetails CH = new SessionDetails(-390355125, "SessionDetails");
    }

    public static final class SessionPullRequests extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionPullRequests CH = new SessionPullRequests(1885627840, "SessionPullRequests");
    }

    public static final class SessionRepositories extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionRepositories CH = new SessionRepositories(-69268993, "SessionRepositories");
    }

    public static final class SessionStatus extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final SessionStatus CH = new SessionStatus(984339913, "SessionStatus");
    }

    public static final class ShareSession extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final ShareSession CH = new ShareSession(-613635594, "ShareSession");
    }

    public static final class SideChat extends g51.c implements CodeRemoteBottomSheetDestination {
        public final lt JX;
        public final boolean JZ;

        public SideChat(lt ltVar, boolean z) {
            this.JX = ltVar;
            this.JZ = z;
        }

        @Override // g51.c
        public final Object B37() {
            return new Object[]{Integer.valueOf(this.JX.ordinal() + 1), Boolean.valueOf(this.JZ)};
        }
    }

    public interface StepPage extends CodeRemoteBottomSheetDestination {
    }

    public static final class TagValues extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final String C;
        public final String D;

        public TagValues(String str, String str2, String str3) {
            this.B = str;
            this.C = str2;
            this.D = str3;
        }
    }

    public static final class Tags extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final Tags CH = new Tags(1219464024, "Tags");
    }

    public static final class TaskDetail extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final boolean C;
        public final String D;

        public TaskDetail(String str, boolean z, String str2) {
            this.B = str;
            this.C = z;
            this.D = str2;
        }
    }

    public static final class TaskList extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final String C;

        public TaskList(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    public static final class ToolCallDetail extends g51.c implements StepPage {
        public final dv3 B;

        public ToolCallDetail(dv3 dv3Var) {
            this.B = dv3Var;
        }
    }

    public static final class ToolCallRunDetail extends g51.c implements StepPage {
        public final dp8 B;

        public ToolCallRunDetail(dp8 dp8Var) {
            this.B = dp8Var;
        }
    }

    public static final class Usage extends g51.c implements CodeRemoteBottomSheetDestination {
        public final fj B;
        public final boolean C;

        public Usage(fj fjVar, boolean z) {
            this.B = fjVar;
            this.C = z;
        }
    }

    public static final class ViewCode extends g51.c implements CodeRemoteBottomSheetDestination {
        public final String B;
        public final String C;

        public ViewCode(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        public final boolean B38() {
            return h96.f.H(this.C);
        }
    }

    public static final class ViewThinking extends g51.c implements StepPage {
        public final String B;

        public ViewThinking(String str) {
            this.B = str;
        }
    }

    public static final class WaitingMessages extends g51.b implements CodeRemoteBottomSheetDestination {
        public static final WaitingMessages CH = new WaitingMessages(1766480410, "WaitingMessages");
    }

    public static final class WorkspaceFile extends g51.c implements CodeRemoteBottomSheetDestination {
        public final b95 JX;
        public final dt2 JZ;
        public boolean K0;

        public WorkspaceFile(b95 b95Var, dt2 dt2Var) {
            this.JX = b95Var;
            this.JZ = dt2Var;
        }

        @Override // g51.c
        public final Object B37() {
            return new Object[]{this.JX, this.JZ};
        }
    }

    @Override // g32.j
    default int B() {
        return 2;
    }
}
