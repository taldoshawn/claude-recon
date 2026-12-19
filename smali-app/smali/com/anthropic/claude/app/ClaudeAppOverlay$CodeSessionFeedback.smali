.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CodeSessionFeedback"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.CodeSessionFeedback\nrequest\nc:M"


# instance fields
.field public final B:Lf21/d;


# direct methods
.method public constructor <init>(Lf21/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeSessionFeedback;->B:Lf21/d;

    return-void
.end method
