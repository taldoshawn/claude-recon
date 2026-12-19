.class public final Lcom/anthropic/claude/login/c;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/login/g;

.field public final synthetic CG:Lcom/anthropic/claude/login/LoginScreens;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/login/g;Lcom/anthropic/claude/login/LoginScreens;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/login/c;->CF:Lcom/anthropic/claude/login/g;

    iput-object p2, p0, Lcom/anthropic/claude/login/c;->CG:Lcom/anthropic/claude/login/LoginScreens;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p3}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 2

    new-instance v0, Lcom/anthropic/claude/login/c;

    iget-object v1, p0, Lcom/anthropic/claude/login/c;->CF:Lcom/anthropic/claude/login/g;

    iget-object p0, p0, Lcom/anthropic/claude/login/c;->CG:Lcom/anthropic/claude/login/LoginScreens;

    invoke-direct {v0, v1, p0, p2}, Lcom/anthropic/claude/login/c;-><init>(Lcom/anthropic/claude/login/g;Lcom/anthropic/claude/login/LoginScreens;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/login/c;->CF:Lcom/anthropic/claude/login/g;

    iget-object v3, v0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    new-instance v0, Lcom/anthropic/claude/login/LoginScreens$Welcome;

    iget-object v1, p0, Lcom/anthropic/claude/login/c;->CG:Lcom/anthropic/claude/login/LoginScreens;

    check-cast v1, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;

    iget-object v1, v1, Lcom/anthropic/claude/login/LoginScreens$WelcomeBack;->B:Lh75/lp;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/login/LoginScreens$Welcome;-><init>(Lh75/lp;)V

    const/4 v4, 0x1

    new-array v1, v4, [Lcom/anthropic/claude/login/LoginScreens;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    new-instance v0, Ld48/cf;

    invoke-direct {v0, v1, v4}, Ld48/cf;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Lh75/dt;

    invoke-direct {v1, v2}, Lh75/dt;-><init>(B)V

    invoke-virtual {v3, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
