.class public final Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;
.super Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ReadCustomInstructions"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute.ReadCustomInstructions\no"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;->INSTANCE:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$ReadCustomInstructions;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 1

    const v0, 0x3fd20645

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ReadCustomInstructions"

    return-object v0
.end method
