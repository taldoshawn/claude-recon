.class public final Lcom/anthropic/claude/api/result/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/api/result/DeleteUnansweredException;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method
