.class public final Lcom/anthropic/claude/app/main/loggedin/l;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

.field public final synthetic CL:Lg66/b4;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;Lg66/b4;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CJ:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CK:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CL:Lg66/b4;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CH:Z

    iget-object v3, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CK:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    iget-object v5, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CJ:Ll08/j;

    const/4 v2, 0x1

    if-nez v0, :cond_0

    new-instance v0, Ld45/cr;

    const/4 v1, 0x7

    invoke-direct {v0, v5, v1}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {v0}, Lg10/b;->F(Lp69/b;)Ld54/d1;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/app/main/loggedin/k;

    invoke-direct {v1, v3}, Lcom/anthropic/claude/app/main/loggedin/k;-><init>(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;)V

    iput-boolean v2, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CH:Z

    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    new-instance v4, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->B:Ljava/lang/String;

    iget-object v1, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->C:Lc67/p;

    invoke-direct {v4, v0, v1}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/l;->CL:Lg66/b4;

    invoke-static {v4, p0}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    new-array v0, v2, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    const/4 v1, 0x0

    aput-object v4, v0, v1

    new-instance v1, Lc08/g;

    const/16 v2, 0x16

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld48/cb;

    const/16 v2, 0x9

    invoke-direct {v0, v2}, Ld48/cb;-><init>(B)V

    invoke-virtual {v5, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
