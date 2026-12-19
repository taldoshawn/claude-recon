.class public abstract Lcom/anthropic/claude/app/shell/content/l;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/anthropic/router/model/Destination;
    .locals 4

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lcom/anthropic/router/model/Destination;

    instance-of v1, v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    iget-object v0, v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v2, Lcom/anthropic/router/model/Destination;

    if-nez v2, :cond_5

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lcom/anthropic/router/model/Destination;

    instance-of v1, v0, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    if-eqz v1, :cond_2

    check-cast v0, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    iget-object v0, v0, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_3
    check-cast v2, Lcom/anthropic/router/model/Destination;

    if-nez v2, :cond_4

    new-instance v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    invoke-direct {v0, p1, p2}, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_4
    return-object v2

    :cond_5
    return-object v2
.end method

.method public static synthetic C(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/anthropic/router/model/Destination;
    .locals 1

    const-string v0, ""

    invoke-static {p0, p1, v0}, Lcom/anthropic/claude/app/shell/content/l;->B(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/anthropic/router/model/Destination;

    move-result-object v0

    return-object v0
.end method
