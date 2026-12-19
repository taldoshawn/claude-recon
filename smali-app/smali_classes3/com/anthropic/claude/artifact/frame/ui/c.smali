.class public final synthetic Lcom/anthropic/claude/artifact/frame/ui/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lh14/h3;

.field public final synthetic CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;


# direct methods
.method public synthetic constructor <init>(Lh14/h3;Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/c;->CF:Lh14/h3;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/c;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/ui/c;->CF:Lh14/h3;

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/c;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    invoke-virtual {v0, p0}, Lh14/h3;->W(Ljava/lang/Object;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
