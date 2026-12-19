package com.anthropic.router.model;

import g32.j;
import l04.b;
import l04.c;
import l04.d;

/* JADX INFO: loaded from: classes2.dex */
public interface Destination extends j, d {
    default boolean B30() {
        return false;
    }

    default int BD() {
        return 0;
    }

    default Destination CM(Destination destination) {
        return this;
    }

    default c CT() {
        return b.CH;
    }

    default boolean FB() {
        return BD() == 1;
    }

    default boolean JD(Destination destination) {
        return false;
    }

    default int K2() {
        return 3;
    }

    default int P5() {
        return SD();
    }

    default int SD() {
        return 1;
    }

    default boolean TH() {
        return false;
    }

    default boolean VM() {
        return false;
    }

    default boolean VX(Destination destination) {
        return false;
    }

    default Object getKey() {
        return this;
    }

    default Destination getParent() {
        return null;
    }
}
