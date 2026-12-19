.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay;
.implements Lk65/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ImageGalleryFullScreen"
.end annotation


# static fields
.field public static final D:Lc91/t; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ImageGalleryFullScreen\ninitialSelectedId\nchatId\nc:Vm2#0nV\u00ca?\u00c9"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ImageGalleryFullScreen;->C:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc91/s;->B:Lc91/s;

    return-object v0
.end method


# virtual methods
.method public final C4()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
