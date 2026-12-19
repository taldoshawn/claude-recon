.class public final Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;
.super Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EditCustomInstructions"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute.EditCustomInstructions\nprojectId\nc:V\u00cf\u00d0"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

    iget-object p0, p0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    iget-object v0, p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    return v1
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method
