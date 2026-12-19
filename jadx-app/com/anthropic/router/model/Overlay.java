package com.anthropic.router.model;

import g32.j;
import l04.t;

/* JADX INFO: loaded from: classes2.dex */
public interface Overlay extends j, t {
    default boolean BH() {
        return true;
    }

    default boolean C4() {
        return true;
    }

    default boolean CH() {
        return !CK();
    }

    default boolean CK() {
        return false;
    }

    default boolean DW() {
        return CH();
    }

    default boolean F3(Destination destination) {
        return false;
    }

    default boolean JT() {
        return (BH() || CK()) ? false : true;
    }

    default boolean K0() {
        return false;
    }

    default boolean LZ() {
        return false;
    }
}
