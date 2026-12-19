.class public final Lcom/anthropic/claude/app/shell/EditTabs;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/d0;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/shell/EditTabs;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.shell.EditTabs\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/shell/EditTabs;

    const v1, -0x16e3df6c

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/shell/EditTabs;->INSTANCE:Lcom/anthropic/claude/app/shell/EditTabs;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final TH()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EditTabs"

    return-object v0
.end method
