.class public final Lcom/anthropic/claude/core/di/CycleException;
.super Lcom/anthropic/claude/core/di/DiException;
.source "SourceFile"


# instance fields
.field public final CF:Lg16/b4;

.field public final CG:Lg16/d;

.field public final CH:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lg16/d;Lg16/b4;)V
    .locals 2

    const-string v0, ""

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p2, p0, Lcom/anthropic/claude/core/di/CycleException;->CF:Lg16/b4;

    iput-object p1, p0, Lcom/anthropic/claude/core/di/CycleException;->CG:Lg16/d;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Lg16/d;->B()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object v0, p0, Lcom/anthropic/claude/core/di/CycleException;->CH:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final B(Lg16/d;Lg16/b4;)V
    .locals 3

    invoke-virtual {p1}, Lg16/d;->B()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p2, Lg16/b4;->M:Lg16/b5;

    iget-object v0, p2, Lg16/b5;->C:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v2, " in "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/core/di/CycleException;->CH:Ljava/util/ArrayList;

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 6

    new-instance v0, Lp52/bn;

    iget-object p0, p0, Lcom/anthropic/claude/core/di/CycleException;->CH:Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Lp52/bn;-><init>(Ljava/util/List;)V

    const-string v1, " \u2192 "

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Dependency cycle: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
