.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "QuietHoursNotice"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.QuietHoursNotice\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

    const v1, -0x5a1651fa

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$QuietHoursNotice;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "QuietHoursNotice"

    return-object v0
.end method
