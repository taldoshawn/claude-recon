.class public final Lcom/anthropic/claude/app/main/MainAppScreens$RequiredUpdate;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/main/MainAppScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/main/MainAppScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RequiredUpdate"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/main/MainAppScreens$RequiredUpdate;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.MainAppScreens.RequiredUpdate\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$RequiredUpdate;

    const v1, -0x58043650

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/main/MainAppScreens$RequiredUpdate;->INSTANCE:Lcom/anthropic/claude/app/main/MainAppScreens$RequiredUpdate;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "RequiredUpdate"

    return-object v0
.end method
