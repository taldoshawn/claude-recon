.class public final Lcom/anthropic/claude/app/shell/GoToPageOverlay;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/GoToOverlay;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.shell.GoToPageOverlay\nsearchFrom\nlistsEveryChat\nshowing\nc:MzZzI"


# instance fields
.field public final B:Lc70/gq;

.field public final C:Z

.field public final D:I


# direct methods
.method public constructor <init>(Lc70/gq;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/GoToPageOverlay;->B:Lc70/gq;

    iput-boolean p2, p0, Lcom/anthropic/claude/app/shell/GoToPageOverlay;->C:Z

    iput p3, p0, Lcom/anthropic/claude/app/shell/GoToPageOverlay;->D:I

    return-void
.end method


# virtual methods
.method public final J3()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
