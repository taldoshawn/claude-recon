.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;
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
    name = "CreateEnvironment"
.end annotation


# static fields
.field public static final D:Lk32/d9; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.CreateEnvironment\nentryPoint\nsetUpWithClaudeFor\nck0MnVm2?#1"


# instance fields
.field public final B:Lc70/kq;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc70/kq;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;->B:Lc70/kq;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;->C:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-eqz p0, :cond_0

    sget-object v0, Lk32/d8;->B:Lk32/d8;

    return-object v0

    :cond_0
    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$CreateEnvironment;

    sget-object v0, Lc70/kq;->CH:Lc70/kq;

    return-object v0
.end method
