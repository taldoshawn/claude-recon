.class public final Lcom/anthropic/claude/app/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll55/c;


# instance fields
.field public final CF:Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

.field public final CG:Lj87/d;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/r;->CF:Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    iget-object v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JX:Lj87/d;

    iput-object v0, p0, Lcom/anthropic/claude/app/r;->CG:Lj87/d;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JX:Lj87/d;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JZ:Z

    return-void
.end method


# virtual methods
.method public final onDestroy()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/app/r;->CF:Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->JZ:Z

    return-void
.end method
