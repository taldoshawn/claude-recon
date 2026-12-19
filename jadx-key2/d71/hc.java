package d71;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final class hc extends ActionMode.Callback2 {
    public final ActionMode.Callback B;
    public final boolean C;
    public final /* synthetic */ hd D;

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public hc(hd hdVar, ActionMode.Callback callback) {
        boolean z;
        WebView.HitTestResult hitTestResult;
        this.D = hdVar;
        this.B = callback;
        k84.b9 b9Var = hdVar.C;
        if (b9Var != null && (hitTestResult = b9Var.getHitTestResult()) != null) {
            z = hitTestResult.getType() == 9;
        }
        this.C = z;
    }

    public final boolean B(Menu menu) {
        Object obj;
        if (!this.D.F || this.C) {
            return false;
        }
        p76.n nVarX = p76.v.X(0, menu.size());
        ArrayList arrayList = new ArrayList(p52.b3.B5(nVarX, 10));
        Iterator it = nVarX.iterator();
        while (((p76.m) it).CH) {
            arrayList.add(menu.getItem(((p52.bh) it).nextInt()));
        }
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (((MenuItem) obj).getItemId() == 16908353);
        MenuItem menuItem = (MenuItem) obj;
        menu.add(0, 12598855, menuItem != null ? menuItem.getOrder() : 0, g35.f.D(R.string._0_resource_name_obfuscated_res_0x7f1403b8)).setShowAsAction(6);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        if (menuItem.getItemId() != 12598855) {
            return this.B.onActionItemClicked(actionMode, menuItem);
        }
        this.D.B.invoke();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        WebSettings settings;
        hd hdVar = this.D;
        k84.b9 b9Var = hdVar.C;
        if (b9Var != null && (settings = b9Var.getSettings()) != null) {
            int i = 0;
            if (hdVar.F && !this.C) {
                i = 7;
            }
            settings.setDisabledActionModeMenuItems(i);
        }
        if (!this.B.onCreateActionMode(actionMode, menu)) {
            return false;
        }
        hdVar.D = actionMode;
        B(menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        hd hdVar = this.D;
        if (hdVar.D == actionMode) {
            hdVar.D = null;
        }
        this.B.onDestroyActionMode(actionMode);
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        ActionMode.Callback callback = this.B;
        if (callback instanceof ActionMode.Callback2) {
            ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
        } else {
            super.onGetContentRect(actionMode, view, rect);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        boolean z = menu.findItem(12598855) != null;
        if (z) {
            menu.removeItem(12598855);
        }
        return B(menu) || z || this.B.onPrepareActionMode(actionMode, menu);
    }
}
