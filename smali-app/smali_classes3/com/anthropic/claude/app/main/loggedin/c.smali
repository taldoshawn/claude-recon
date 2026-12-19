.class public final Lcom/anthropic/claude/app/main/loggedin/c;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Ll08/j;

.field public final synthetic CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

.field public final synthetic CK:Lg66/b4;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CH:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CK:Lg66/b4;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v4, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CH:Ll08/j;

    invoke-static {v4}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    iget-object v5, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_0

    return-object v6

    :cond_0
    new-instance v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/c;->CK:Lg66/b4;

    iget-object v0, p0, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/dg;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lk32/dg;->B:Ljava/lang/String;

    :cond_1
    invoke-interface {v5}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;->R1()Lc67/p;

    move-result-object v0

    invoke-direct {v3, v1, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    invoke-static {v3, p0}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    const/4 v2, 0x0

    aput-object v3, v0, v2

    new-instance v1, Lc08/g;

    const/16 v3, 0xd

    invoke-direct {v1, v0, v3}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld48/cb;

    invoke-direct {v0, v2}, Ld48/cb;-><init>(B)V

    invoke-virtual {v4, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-object v6
.end method
