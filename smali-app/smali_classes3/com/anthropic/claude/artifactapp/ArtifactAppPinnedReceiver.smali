.class public final Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final CM:Lp93/cl;

.field public static final CN:Lp93/cd;


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;

.field public final CK:Lp51/h;

.field public final CL:Lp51/h;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x5

    invoke-static {v0, v1, v0, v2}, Lp93/v;->C(IIII)Lp93/cl;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CM:Lp93/cl;

    invoke-static {v0}, Lp93/v;->F(Lp93/cb;)Lp93/cd;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CN:Lp93/cd;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Ld79/j;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Ld79/j;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CF:Lp51/h;

    new-instance v0, Ld79/j;

    const/16 v2, 0x9

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CG:Lp51/h;

    new-instance v0, Ld79/j;

    const/16 v2, 0xa

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CH:Lp51/h;

    new-instance v0, Ld79/j;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CJ:Lp51/h;

    new-instance v0, Ld79/j;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CK:Lp51/h;

    new-instance v0, Ld79/j;

    const/16 v2, 0xd

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CL:Lp51/h;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-static {p2}, Ld72/rf;->BF(Landroid/net/Uri;)Ld79/r;

    move-result-object v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    sget-object v0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CM:Lp93/cl;

    invoke-virtual {v0, v3}, Lp93/cl;->C(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v5

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CF:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/b;

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppPinnedReceiver;->CG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld54/kh;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v3, p1, v2}, Ld54/kh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v4, v0, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    new-instance v1, Ld79/v;

    invoke-direct {v1, v5, v2}, Ld79/v;-><init>(Landroid/content/BroadcastReceiver$PendingResult;B)V

    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    return-void
.end method
