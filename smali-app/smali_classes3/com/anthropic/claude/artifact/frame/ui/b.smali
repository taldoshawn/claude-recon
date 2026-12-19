.class public final synthetic Lcom/anthropic/claude/artifact/frame/ui/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/artifact/frame/ui/q;

.field public final synthetic CG:Ld64/df;

.field public final synthetic CH:Lh9/c6;


# direct methods
.method public synthetic constructor <init>(Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CF:Lcom/anthropic/claude/artifact/frame/ui/q;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CG:Ld64/df;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CH:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CH:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CF:Lcom/anthropic/claude/artifact/frame/ui/q;

    iget-object v0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/b;->CG:Ld64/df;

    if-eq v0, p0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CH:Z

    :cond_0
    iput-object p0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    iput-object v2, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
