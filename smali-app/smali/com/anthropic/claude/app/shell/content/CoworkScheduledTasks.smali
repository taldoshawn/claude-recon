.class public final Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/content/CoworkScheduled;


# static fields
.field public static final a:Ljava/lang/String; = "cowork/ClaudeAppDestination.List.CoworkScheduledTasks\nentryPoint\nck0M"


# instance fields
.field public final B:Lc75/h;


# direct methods
.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;

    sget-object v0, Lc75/h;->CF:Lc75/h;

    return-object v0
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    const-class v0, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    return-object v0
.end method
