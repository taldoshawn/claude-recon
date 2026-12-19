.class public final synthetic Lcom/anthropic/claude/filedownload/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lp90/c7;


# direct methods
.method public synthetic constructor <init>(Lp90/c7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/filedownload/d;->CF:Lp90/c7;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/d;->CF:Lp90/c7;

    invoke-interface {p0}, Lp90/c7;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_0
    new-instance v0, Lcom/anthropic/claude/filedownload/SharedDragOutStore$PressLetGo;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
.end method
