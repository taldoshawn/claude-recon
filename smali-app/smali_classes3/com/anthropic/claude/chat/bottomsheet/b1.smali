.class public final Lcom/anthropic/claude/chat/bottomsheet/b1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

.field public final synthetic CG:Ld98/bg6;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld98/bg6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/b1;->CF:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/b1;->CG:Ld98/bg6;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/b1;->CF:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iget-object v3, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    instance-of v0, v3, Ld77/m$b;

    if-eqz v0, :cond_0

    check-cast v3, Ld77/m$b;

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v6, 0x0

    if-eqz v3, :cond_8

    iget-object v4, v3, Ld77/m$b;->J:Ljava/lang/String;

    if-eqz v4, :cond_8

    invoke-virtual {v3}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    instance-of v1, v0, Ld73/b4;

    if-eqz v1, :cond_1

    check-cast v0, Ld73/b4;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ld73/b4;->B()Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ld77/m$b;->D()Ld77/d2;

    move-result-object v1

    const/4 v0, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ld77/d2;->B38()Ljava/lang/String;

    move-result-object v0

    :cond_3
    :goto_2
    const/4 v5, 0x0

    if-eqz v0, :cond_6

    new-instance v3, Lk32/cp;

    invoke-direct {v3, v0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/cp;->B:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/b1;->CG:Ld98/bg6;

    iget-object v1, p0, Ld98/bg6;->D:Le64/w;

    iget-object v1, v1, Le64/w;->LC:Lm06/d;

    invoke-virtual {v1, v4}, Lm06/d;->C7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :cond_4
    if-eqz v2, :cond_5

    const/4 v3, 0x0

    :cond_5
    if-eqz v3, :cond_6

    iget-object v5, v3, Lk32/cp;->B:Ljava/lang/String;

    :cond_6
    const/4 v0, 0x0

    if-eqz v5, :cond_7

    new-instance v0, Lk32/cp;

    invoke-direct {v0, v5}, Lk32/cp;-><init>(Ljava/lang/String;)V

    :cond_7
    if-eqz v0, :cond_8

    iget-object v6, v0, Lk32/cp;->B:Ljava/lang/String;

    :cond_8
    if-eqz v6, :cond_9

    new-instance v0, Lk32/cp;

    invoke-direct {v0, v6}, Lk32/cp;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_9
    const/4 v0, 0x0

    return-object v0
.end method
