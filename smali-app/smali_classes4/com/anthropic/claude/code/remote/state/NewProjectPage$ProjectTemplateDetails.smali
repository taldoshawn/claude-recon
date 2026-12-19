.class public final Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;
.super Lcom/anthropic/claude/code/remote/state/NewProjectPage;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/state/NewProjectPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProjectTemplateDetails"
.end annotation


# instance fields
.field public final CG:Lj18/dg8;


# direct methods
.method public constructor <init>(Lj18/dg8;)V
    .locals 1

    const v0, 0x7f140f12

    invoke-direct {p0, v0}, Lcom/anthropic/claude/code/remote/state/NewProjectPage;-><init>(I)V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;->CG:Lj18/dg8;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;->CG:Lj18/dg8;

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;->CG:Lj18/dg8;

    invoke-virtual {p0, v0}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/NewProjectPage$ProjectTemplateDetails;->CG:Lj18/dg8;

    invoke-virtual {p0}, Lg51/c;->hashCode()I

    move-result v0

    return v0
.end method
