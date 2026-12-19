.class public final Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AccountVerification"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.loggedin.LoggedInScreens.AccountVerification\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;

    const v1, 0x3324f43a

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "AccountVerification"

    return-object v0
.end method
