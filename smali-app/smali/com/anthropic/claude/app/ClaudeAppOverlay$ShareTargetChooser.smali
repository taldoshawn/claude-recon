.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ShareTargetChooser"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ShareTargetChooser\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    const v1, 0x32e43a1e

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ShareTargetChooser;

    return-void
.end method


# virtual methods
.method public final CH()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ShareTargetChooser"

    return-object v0
.end method
