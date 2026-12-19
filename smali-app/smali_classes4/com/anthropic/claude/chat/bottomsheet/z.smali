.class public final Lcom/anthropic/claude/chat/bottomsheet/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lp69/j;

.field public final synthetic CG:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;


# direct methods
.method public constructor <init>(Lp69/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/z;->CF:Lp69/j;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/z;->CG:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/z;->CF:Lp69/j;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/z;->CG:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    invoke-interface {v0, p0, p1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
