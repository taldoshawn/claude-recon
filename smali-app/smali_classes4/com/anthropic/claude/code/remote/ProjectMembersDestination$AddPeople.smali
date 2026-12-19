.class public final Lcom/anthropic/claude/code/remote/ProjectMembersDestination$AddPeople;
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
    name = "AddPeople"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/ProjectMembersDestination$AddPeople;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.ProjectMembersDestination.AddPeople\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/ProjectMembersDestination$AddPeople;

    const-string v1, "AddPeople"

    const v2, -0x1c336d38

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/ProjectMembersDestination$AddPeople;->INSTANCE:Lcom/anthropic/claude/code/remote/ProjectMembersDestination$AddPeople;

    return-void
.end method
