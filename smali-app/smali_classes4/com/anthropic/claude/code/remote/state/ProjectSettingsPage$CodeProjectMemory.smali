.class public final Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;
.super Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CodeProjectMemory"
.end annotation


# static fields
.field public static final CG:Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;

    const v1, 0x7f141759

    invoke-direct {v0, v1}, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;-><init>(I)V

    sput-object v0, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;->CG:Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 1

    const v0, 0x451f16c5

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "CodeProjectMemory"

    return-object v0
.end method
