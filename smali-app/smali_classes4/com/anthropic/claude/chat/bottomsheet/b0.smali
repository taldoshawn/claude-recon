.class public final Lcom/anthropic/claude/chat/bottomsheet/b0;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ld77/h;

.field public final synthetic CK:Lp69/j;

.field public final synthetic CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;


# direct methods
.method public constructor <init>(Ld77/h;Lp69/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CJ:Ld77/h;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CK:Lp69/j;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Ld77/f;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CJ:Ld77/h;

    const/16 v2, 0x14

    invoke-direct {v0, v1, v2}, Ld77/f;-><init>(Ld77/h;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/z;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CK:Lp69/j;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    invoke-direct {v1, v2, v3}, Lcom/anthropic/claude/chat/bottomsheet/z;-><init>(Lp69/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;)V

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/chat/bottomsheet/b0;->CH:Z

    invoke-virtual {v0, v1, p0}, Lp93/cg;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
