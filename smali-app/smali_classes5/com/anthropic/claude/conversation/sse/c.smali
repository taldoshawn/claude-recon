.class public abstract synthetic Lcom/anthropic/claude/conversation/sse/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic B(Ljava/lang/Throwable;)I
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;

    if-eqz v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    instance-of p0, p0, Lcom/anthropic/claude/conversation/sse/AttachmentTextUnavailableException;

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, -0x2

    return p0
.end method
