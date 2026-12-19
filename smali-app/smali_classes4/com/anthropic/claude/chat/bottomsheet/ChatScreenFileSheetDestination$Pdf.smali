.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Pdf;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;
.implements Ll07/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Pdf"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.Pdf\nallowDownload\nfile\nczZ:M"


# instance fields
.field public final B:Z

.field public final C:Ld73/h;


# direct methods
.method public constructor <init>(Ld73/h;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Pdf;->B:Z

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Pdf;->C:Ld73/h;

    return-void
.end method


# virtual methods
.method public final BW()Ld73/h;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Pdf;->C:Ld73/h;

    return-object v0
.end method

.method public final CZ()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
