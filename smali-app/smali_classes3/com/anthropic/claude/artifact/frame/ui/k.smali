.class public final synthetic Lcom/anthropic/claude/artifact/frame/ui/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lh14/h3;


# direct methods
.method public synthetic constructor <init>(Lh14/h3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/k;->CF:Lh14/h3;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/k;->CF:Lh14/h3;

    invoke-virtual {p0}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    return-object v0
.end method
