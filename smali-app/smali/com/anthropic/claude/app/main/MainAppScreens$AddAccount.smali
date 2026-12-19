.class public final Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/main/MainAppScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/main/MainAppScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AddAccount"
.end annotation


# static fields
.field public static final F:Lk32/cl; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.MainAppScreens.AddAccount\noverABlock\nstartingEmail\nreplaces\nczZnVm3?#0nV\u00d5?\u00cd"


# instance fields
.field public final B:Z

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;->B:Z

    iput-object p2, p0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;->D:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/ck;->B:Lk32/ck;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    iget-boolean p0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;->B:Z

    const-string v0, "AddAccount(overABlock="

    const-string v1, ")"

    invoke-static {v0, v1, p0}, Lc70/wq;->M(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
