.class public final Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;
.super Lcom/anthropic/claude/code/remote/state/ProjectFormPage;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/state/ProjectFormPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProjectRepositories"
.end annotation


# static fields
.field public static final CG:Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;

    const v1, 0x7f140eff

    invoke-direct {v0, v1}, Lcom/anthropic/claude/code/remote/state/ProjectFormPage;-><init>(I)V

    sput-object v0, Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;->CG:Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/code/remote/state/ProjectFormPage$ProjectRepositories;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 1

    const v0, 0x11aabafa

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ProjectRepositories"

    return-object v0
.end method
