.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;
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
    name = "AuthenticatedWeb"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.AuthenticatedWeb\nurlPath\ntitle\nopenInBrowserUrl\ncloseWhenPageLeavesLock\nc:V\u00e4\u00e6:?Tn?TzZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Z


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 64
    and-int/lit8 v0, p1, 0x4

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p2, p3, p4, v0}, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->D:Ljava/lang/String;

    iput-boolean p4, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->F:Z

    return-void
.end method
