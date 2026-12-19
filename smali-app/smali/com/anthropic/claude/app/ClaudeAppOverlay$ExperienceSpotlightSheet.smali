.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;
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
    name = "ExperienceSpotlightSheet"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ExperienceSpotlightSheet\nexperienceId\nmustAnswer\nc:TzZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;->B:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;->C:Z

    return-void
.end method


# virtual methods
.method public final CK()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ExperienceSpotlightSheet;->C:Z

    return v0
.end method
