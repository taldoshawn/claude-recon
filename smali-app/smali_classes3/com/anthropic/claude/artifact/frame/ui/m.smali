.class public final Lcom/anthropic/claude/artifact/frame/ui/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/artifact/frame/ui/q;

.field public final synthetic CG:Ld64/df;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/m;->CF:Lcom/anthropic/claude/artifact/frame/ui/q;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/m;->CG:Ld64/df;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/ui/m;->CF:Lcom/anthropic/claude/artifact/frame/ui/q;

    iget-object v0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/m;->CG:Ld64/df;

    if-eq v0, p0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CH:Z

    :cond_0
    iput-object p0, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    :cond_1
    iput-object p1, v1, Lcom/anthropic/claude/artifact/frame/ui/q;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
