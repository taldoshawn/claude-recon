.class public final Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Move;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/details/TickedChatsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/details/TickedChatsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Move"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.details.TickedChatsSheetDestination.Move\nchatIds\nsessions\nc:(\u00c9:I"


# instance fields
.field public final B:Ljava/util/Set;

.field public final C:I


# direct methods
.method public constructor <init>(ILjava/util/Set;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Move;->B:Ljava/util/Set;

    iput p1, p0, Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Move;->C:I

    return-void
.end method
