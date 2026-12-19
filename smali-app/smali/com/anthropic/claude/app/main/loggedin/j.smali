.class public final Lcom/anthropic/claude/app/main/loggedin/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ll08/j;

.field public final synthetic CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

.field public final synthetic CH:Lg69/j;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg69/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CF:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CH:Lg69/j;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lk32/dg;

    iget-object v0, p1, Lk32/dg;->B:Ljava/lang/String;

    new-instance v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    check-cast v1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    iget-object v1, v1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->C:Lc67/p;

    invoke-direct {v3, v0, v1}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CH:Lg69/j;

    invoke-virtual {v0}, Lg66/b5;->B()Lg66/b4;

    move-result-object v0

    invoke-static {v3, v0}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    const/4 v1, 0x0

    aput-object v3, v0, v1

    new-instance v1, Lc08/g;

    const/16 v2, 0x10

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld48/cb;

    const/4 v2, 0x3

    invoke-direct {v0, v2}, Ld48/cb;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/j;->CF:Ll08/j;

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
