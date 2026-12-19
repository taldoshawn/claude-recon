.class public final Lcom/anthropic/claude/webview/IsolatedWebViewProfile$Refused;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-boolean p2, p0, Lcom/anthropic/claude/webview/IsolatedWebViewProfile$Refused;->CF:Z

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/webview/IsolatedWebViewProfile$Refused;->CF:Z

    return v0
.end method
