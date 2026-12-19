.class public abstract synthetic Lcom/anthropic/claude/filedownload/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic B(Ljava/lang/Exception;)I
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/filedownload/SharedFileShare$Superseded;

    if-eqz v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    instance-of v0, p0, Lcom/anthropic/claude/filedownload/SharedFileShare$CameBackTooLate;

    if-eqz v0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    instance-of p0, p0, Ljava/io/IOException;

    if-eqz p0, :cond_2

    const/4 p0, 0x2

    return p0

    :cond_2
    const/4 p0, -0x2

    return p0
.end method
