.class public final Lcom/anthropic/claude/app/main/p;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CJ:Lcom/anthropic/claude/app/main/MainAppScreens;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/main/MainAppScreens;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/p;->CJ:Lcom/anthropic/claude/app/main/MainAppScreens;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v2, Ljava/util/Set;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    check-cast v2, Ljava/lang/Iterable;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/p;->CJ:Lcom/anthropic/claude/app/main/MainAppScreens;

    check-cast v0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;

    iget-object v0, v0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;->D:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    :cond_0
    invoke-static {v2, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
