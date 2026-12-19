.class public final Lcom/anthropic/claude/madewidget/appwidget/WidgetWakeReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CF:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    .line 1
    const-class v0, Lh82/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lh82/f;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-wide v2, Lh82/f;->J:J

    .line 15
    .line 16
    new-instance v4, Ld27/w;

    .line 17
    .line 18
    const/16 v5, 0xd

    .line 19
    .line 20
    invoke-direct {v4, p0, v5}, Ld27/w;-><init>(Ljava/lang/Object;B)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1, v2, v3, v4}, Lh82/f;->J(Landroid/content/BroadcastReceiver$PendingResult;JLp69/j;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
