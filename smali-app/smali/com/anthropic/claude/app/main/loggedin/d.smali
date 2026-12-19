.class public final Lcom/anthropic/claude/app/main/loggedin/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Ll08/j;

.field public final synthetic CG:Ld48/b7;


# direct methods
.method public constructor <init>(Ll08/j;Ld48/b7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/d;->CF:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/d;->CG:Ld48/b7;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/d;->CF:Ll08/j;

    iget-object v0, v0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v3, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    instance-of v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    const/4 v4, 0x0

    if-eqz v0, :cond_0

    check-cast v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    iget-object v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->B:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/d;->CG:Ld48/b7;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lh9/bs;->CL:Lh9/bs;

    new-instance v2, Ld47/bh;

    const/16 v5, 0xb

    invoke-direct {v2, p0, v0, v5}, Ld47/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v0, Lh9/dl;->B:Lf75/q;

    new-instance v0, Lh9/b3;

    invoke-direct {v0, v1, v2}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v4, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->B:Ljava/lang/String;

    :cond_0
    if-eqz v4, :cond_1

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v4}, Lk32/dg;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method
