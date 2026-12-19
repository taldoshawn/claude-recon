.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MemoryPreview"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.MemoryPreview\nmemorySynthesis\nupdatedAt\nprojectId\nc:T:\u00c6nV\u00cf?\u00d0"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lp80/n;

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lp80/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;->B:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;->C:Lp80/n;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$MemoryPreview;->D:Ljava/lang/String;

    return-void
.end method
