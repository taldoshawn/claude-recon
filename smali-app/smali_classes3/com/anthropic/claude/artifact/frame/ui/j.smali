.class public final Lcom/anthropic/claude/artifact/frame/ui/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Lh14/b4;

.field public final synthetic CG:Ll08/j;


# direct methods
.method public constructor <init>(Lh14/b4;Ll08/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/j;->CF:Lh14/b4;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/j;->CG:Ll08/j;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/ui/j;->CF:Lh14/b4;

    invoke-virtual {v0}, Lh14/b4;->D()V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    sget-object v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Lc08/g;

    const/16 v2, 0x17

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld71/dt;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/j;->CG:Ll08/j;

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
