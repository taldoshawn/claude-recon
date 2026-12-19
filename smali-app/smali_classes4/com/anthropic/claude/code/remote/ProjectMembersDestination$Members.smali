.class public final Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Members;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/ProjectMembersDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/ProjectMembersDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Members"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Members;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.ProjectMembersDestination.Members\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Members;

    const-string v1, "Members"

    const v2, -0x6e7dd0af

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Members;->INSTANCE:Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Members;

    return-void
.end method
