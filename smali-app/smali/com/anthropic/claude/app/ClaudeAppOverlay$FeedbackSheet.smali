.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;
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
    name = "FeedbackSheet"
.end annotation


# static fields
.field public static final L:Lk32/f; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.FeedbackSheet\ninitialScreenshotUri\nconversationId\ncodeSessionId\nscreenName\nchatsOnScreen\nafterRecording\nmayKeepWords\nfollowedReportId\ncn?TnV\u00ca?\u00c9nV\u00d2?\u00d3n?Tl[\u00c9zZzZnVm8?#0"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/util/List;

.field public final H:Z

.field public final J:Z

.field public final K:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->G:Ljava/util/List;

    iput-boolean p6, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->H:Z

    iput-boolean p7, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->J:Z

    iput-object p8, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->K:Ljava/lang/String;

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Ljava/lang/String;ZLjava/lang/String;I)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;
    .locals 9

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    :cond_0
    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->C:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->D:Ljava/lang/String;

    iget-object v4, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->F:Ljava/lang/String;

    iget-object v5, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->G:Ljava/util/List;

    and-int/lit8 v0, p4, 0x20

    if-eqz v0, :cond_1

    iget-boolean p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->H:Z

    :cond_1
    iget-boolean v7, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->J:Z

    and-int/lit16 v0, p4, 0x80

    if-eqz v0, :cond_2

    iget-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->K:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    move-object v1, p1

    move v6, p2

    move-object v8, p3

    invoke-direct/range {v0 .. v8}, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V

    return-object v0
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/d;->B:Lk32/d;

    return-object v0
.end method
