.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay;
.implements Lcom/anthropic/claude/tandem/contract/PageOpening;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProvidedPage"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.ProvidedPage\nchatId\nC:V\u00ca\u00c9"


# instance fields
.field public final B:Ljava/lang/String;

.field public JX:Lj87/d;

.field public JZ:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->B:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JX:Lj87/d;

    iput-boolean v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JZ:Z

    return-object v0
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->B:Ljava/lang/String;

    new-instance v0, Lk32/bp;

    invoke-direct {v0, p0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final C4()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
