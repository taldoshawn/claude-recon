.class public final Lcom/anthropic/claude/chat/bottomsheet/x;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

.field public final synthetic CK:Z

.field public final synthetic CL:Z

.field public final synthetic CM:Ld98/bg6;

.field public final synthetic CN:Lb09/t;

.field public final synthetic CP:Z

.field public final synthetic JX:Ld77/h;

.field public final synthetic JZ:Lh9/c6;

.field public final synthetic K0:Ll08/j;

.field public final synthetic K1:Lh9/c6;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;ZZLd98/bg6;Lb09/t;ZLd77/h;Lh9/c6;Ll08/j;Lh9/c6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CK:Z

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CL:Z

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CM:Ld98/bg6;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CN:Lb09/t;

    iput-boolean p6, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CP:Z

    iput-object p7, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->JX:Ld77/h;

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->JZ:Lh9/c6;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->K0:Ll08/j;

    iput-object p10, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->K1:Lh9/c6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CH:B

    sget-object v12, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v12

    :cond_0
    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iget-object v0, v5, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    instance-of v1, v0, Ld77/m$b;

    if-eqz v1, :cond_1

    check-cast v0, Ld77/m$b;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_6

    iget-object v7, v0, Ld77/m$b;->J:Ljava/lang/String;

    if-eqz v7, :cond_6

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/w;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->K0:Ll08/j;

    iget-object v6, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->K1:Lh9/c6;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CM:Ld98/bg6;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->JX:Ld77/h;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->JZ:Lh9/c6;

    invoke-direct/range {v0 .. v6}, Lcom/anthropic/claude/chat/bottomsheet/w;-><init>(Ld98/bg6;Ld77/h;Lh9/c6;Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Lh9/c6;)V

    iget-boolean v2, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CK:Z

    iget-boolean v4, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CL:Z

    sget-object v3, Lp59/b;->CF:Lp59/b;

    if-eqz v2, :cond_2

    if-nez v4, :cond_2

    iget-object v1, v1, Ld98/bg6;->D:Le64/w;

    const/4 v2, 0x1

    iput-byte v2, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CH:B

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CN:Lb09/t;

    invoke-virtual {v1, v7, v0, v2, p0}, Le64/w;->P(Ljava/lang/String;Le64/b3;Lb09/t;Lg51/f;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v3, :cond_6

    goto :goto_1

    :cond_2
    iget-object v5, v1, Ld98/bg6;->D:Le64/w;

    iget-boolean v1, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CP:Z

    if-eqz v1, :cond_3

    const/4 v10, 0x1

    if-eqz v4, :cond_4

    :cond_3
    const/4 v10, 0x0

    :cond_4
    const/4 v1, 0x2

    iput-byte v1, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CH:B

    iget-object v6, v5, Le64/w;->LC:Lm06/d;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Ld38/gw;

    const/4 v1, 0x6

    invoke-direct {v11, v6, p0, v1}, Ld38/gw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iget-object v9, p0, Lcom/anthropic/claude/chat/bottomsheet/x;->CN:Lb09/t;

    move-object v8, v0

    invoke-virtual/range {v6 .. v11}, Lm06/d;->BL(Ljava/lang/String;Le64/b3;Lb09/t;ZLd38/gw;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_5

    move-object v0, v12

    :cond_5
    if-ne v0, v3, :cond_6

    :goto_1
    return-object v3

    :cond_6
    return-object v12
.end method
