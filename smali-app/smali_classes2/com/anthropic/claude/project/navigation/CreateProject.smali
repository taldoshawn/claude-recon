.class public final Lcom/anthropic/claude/project/navigation/CreateProject;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/StaysUpOverLinks;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/navigation/CreateProject;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.navigation.CreateProject\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/navigation/CreateProject;

    const v1, 0x7821b5d9

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/navigation/CreateProject;->INSTANCE:Lcom/anthropic/claude/project/navigation/CreateProject;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final DW()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "CreateProject"

    return-object v0
.end method
