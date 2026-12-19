.class public final Lcom/anthropic/claude/coil/PictureTooLarge;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Z


# direct methods
.method public synthetic constructor <init>()V
    .locals 2

    .line 64
    const-string v0, "one"

    const/4 v1, 0x0

    .line 65
    invoke-direct {p0, v0, v1}, Lcom/anthropic/claude/coil/PictureTooLarge;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "A picture\'s download passed the size limit for "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/coil/PictureTooLarge;->CF:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/claude/coil/PictureTooLarge;->CG:Z

    return-void
.end method
