.class public final Lcom/anthropic/claude/ui/links/NoPreinstalledLinkApp;
.super Landroid/content/ActivityNotFoundException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Landroid/content/ActivityNotFoundException;-><init>()V

    iput p1, p0, Lcom/anthropic/claude/ui/links/NoPreinstalledLinkApp;->CF:I

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    iget v0, p0, Lcom/anthropic/claude/ui/links/NoPreinstalledLinkApp;->CF:I

    return v0
.end method
