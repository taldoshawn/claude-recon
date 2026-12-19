.class public final Lcom/anthropic/claude/app/shell/GoToPanelOverlay;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/GoToOverlay;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.shell.GoToPanelOverlay\nsearchFrom\nneedsRoom\nc:?MtZ"


# instance fields
.field public final B:Lc70/gq;

.field public final C:Z


# direct methods
.method public constructor <init>(Lc70/gq;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/GoToPanelOverlay;->B:Lc70/gq;

    iput-boolean p2, p0, Lcom/anthropic/claude/app/shell/GoToPanelOverlay;->C:Z

    return-void
.end method


# virtual methods
.method public final J3()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/app/shell/GoToPanelOverlay;->C:Z

    return v0
.end method
