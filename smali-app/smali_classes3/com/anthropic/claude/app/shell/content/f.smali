.class public abstract Lcom/anthropic/claude/app/shell/content/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(Ll04/fd;)Ld55/gw;
    .locals 4

    iget-object v3, p0, Ll04/fd;->D:Ll04/d0;

    instance-of v0, v3, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v1, v3

    check-cast v1, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;

    :cond_0
    if-eqz v1, :cond_1

    new-instance v0, Ld55/gt;

    iget-object v2, v1, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;->B:Ljava/lang/String;

    iget-object p0, p0, Ll04/fd;->H:Ljava/lang/String;

    invoke-virtual {v1, p0}, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;->R7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Ld55/gt;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_1
    instance-of v0, v3, Lcom/anthropic/claude/app/shell/content/CoworkListHint;

    if-eqz v0, :cond_2

    sget-object v0, Ld55/gv;->CH:Ld55/gv;

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method
