.class public final Lcom/anthropic/claude/filedownload/CancelPressed;
.super Ljava/util/concurrent/CancellationException;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    const-string v0, "The person pressed Cancel"

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iput-boolean p1, p0, Lcom/anthropic/claude/filedownload/CancelPressed;->CF:Z

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/filedownload/CancelPressed;->CF:Z

    return v0
.end method
