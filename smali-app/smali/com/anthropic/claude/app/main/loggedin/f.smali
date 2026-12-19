.class public final Lcom/anthropic/claude/app/main/loggedin/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

.field public final synthetic CG:Ld48/b7;

.field public final synthetic CH:Lp69/g;

.field public final synthetic CJ:Lp69/b;

.field public final synthetic CK:Ld48/bm;

.field public final synthetic CL:Ll08/j;

.field public final synthetic CM:Lg69/j;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Ld48/b7;Lp69/g;Lp69/b;Ld48/bm;Ll08/j;Lg69/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CF:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CG:Ld48/b7;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CH:Lp69/g;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CJ:Lp69/b;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CK:Ld48/bm;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CL:Ll08/j;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CM:Lg69/j;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Lk32/dg;

    iget-object v4, p1, Lk32/dg;->B:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CF:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    check-cast v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    invoke-static {v0}, Lh47/d;->C3(Lc67/p;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CG:Ld48/b7;

    iget-object v1, v0, Ld48/b7;->D:Lj4/b1;

    new-instance v2, Lk32/dg;

    invoke-direct {v2, v4}, Lk32/dg;-><init>(Ljava/lang/String;)V

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {v1, v2, v5}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x0

    iput-boolean v2, v0, Ld48/b7;->H:Z

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v4}, Lk32/dg;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CH:Lp69/g;

    invoke-interface {v1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CJ:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CK:Ld48/bm;

    iget-object v0, v0, Ld48/bm;->B:Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    iget-object v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    iget-object v6, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->CF:Ljava/lang/String;

    new-instance v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    invoke-direct {v3, v4, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;-><init>(Ljava/lang/String;Lc67/p;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CM:Lg69/j;

    invoke-virtual {v0}, Lg66/b5;->B()Lg66/b4;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lg66/b4;->B:Ljava/lang/String;

    invoke-static {v1, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    :cond_1
    invoke-static {v3, v0}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    aput-object v3, v0, v2

    new-instance v1, Ld48/cf;

    invoke-direct {v1, v0, v2}, Ld48/cf;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld48/cg;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/f;->CL:Ll08/j;

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_2
    return-object v5
.end method
