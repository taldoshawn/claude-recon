.class public final Lcom/anthropic/claude/app/main/loggedin/k;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/k;->CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/k;->CJ:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
