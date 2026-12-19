.class public abstract Lcom/anthropic/claude/madewidget/contract/ScriptFailure;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/madewidget/contract/ScriptFailure$Host;,
        Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;,
        Lcom/anthropic/claude/madewidget/contract/ScriptFailure$OutOfMemory;,
        Lcom/anthropic/claude/madewidget/contract/ScriptFailure$Thrown;,
        Lcom/anthropic/claude/madewidget/contract/ScriptFailure$TimedOut;
    }
.end annotation


# instance fields
.field public final CF:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure;->CF:Ljava/lang/String;

    return-void
.end method
