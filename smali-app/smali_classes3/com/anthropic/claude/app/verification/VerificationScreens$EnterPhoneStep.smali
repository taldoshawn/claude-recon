.class public final Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/verification/VerificationScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/verification/VerificationScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EnterPhoneStep"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.verification.VerificationScreens.EnterPhoneStep\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;

    const-string v1, "EnterPhoneStep"

    const v2, 0x5b10cd89

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;->INSTANCE:Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;

    return-void
.end method
