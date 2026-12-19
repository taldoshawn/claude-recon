.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;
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
    name = "ArtifactInvitationPage"
.end annotation


# static fields
.field public static final C:Lk32/b5; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ArtifactInvitationPage\ninvite\nc:Vm1#0"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactInvitationPage;->B:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/b4;->H:Lk32/b4;

    return-object v0
.end method


# virtual methods
.method public final C4()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final JT()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
