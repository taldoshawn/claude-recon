package com.anthropic.claude.app.shell.content;

import com.anthropic.router.model.Destination;
import java.util.List;
import java.util.ListIterator;
import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    public static final Destination B(List list, String str, String str2) {
        Object objPrevious;
        Object objPrevious2;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            Destination destination = (Destination) objPrevious;
            if ((destination instanceof CoworkDetail.CoworkScheduledTask) && q.H(((CoworkDetail.CoworkScheduledTask) destination).B, str)) {
                break;
            }
        }
        Destination destination2 = (Destination) objPrevious;
        if (destination2 != null) {
            return destination2;
        }
        ListIterator listIterator2 = list.listIterator(list.size());
        while (true) {
            objPrevious2 = null;
            if (!listIterator2.hasPrevious()) {
                break;
            }
            objPrevious2 = listIterator2.previous();
            Destination destination3 = (Destination) objPrevious2;
            if ((destination3 instanceof CoworkScheduledTaskRuns) && q.H(((CoworkScheduledTaskRuns) destination3).B, str)) {
                break;
            }
        }
        Destination destination4 = (Destination) objPrevious2;
        return destination4 == null ? new CoworkDetail.CoworkScheduledTask(str, str2) : destination4;
    }
}
