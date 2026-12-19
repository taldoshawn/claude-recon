.class public final Lcom/anthropic/claude/markdown/parser/TooManyCellsException;
.super Ljava/lang/IllegalArgumentException;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(IZ)V
    .locals 2

    const-string v0, "More than "

    const-string v1, " table cells"

    invoke-static {p1, v0, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    iput-boolean p2, p0, Lcom/anthropic/claude/markdown/parser/TooManyCellsException;->CF:Z

    return-void
.end method
