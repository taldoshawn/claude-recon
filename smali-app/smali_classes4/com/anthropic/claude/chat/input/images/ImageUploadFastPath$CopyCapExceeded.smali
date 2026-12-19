.class final Lcom/anthropic/claude/chat/input/images/ImageUploadFastPath$CopyCapExceeded;
.super Ljava/io/IOException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "source is larger than the copy cap its reported size was within"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method
