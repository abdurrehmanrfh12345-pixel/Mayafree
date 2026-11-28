package defpackage;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* renamed from: Gb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631Gb0 extends ActionMode.Callback2 {
    public final C4911in1 a;

    public C0631Gb0(C4911in1 c4911in1) {
        this.a = c4911in1;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.a.o(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.a.p(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.a.a;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        WF1 wf1 = (WF1) this.a.b;
        if (rect != null) {
            rect.set((int) wf1.a, (int) wf1.b, (int) wf1.c, (int) wf1.d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        C4911in1 c4911in1 = this.a;
        c4911in1.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        C4911in1.d(menu, 1, (InterfaceC0439Ef0) c4911in1.c);
        C4911in1.d(menu, 2, (InterfaceC0439Ef0) c4911in1.d);
        C4911in1.d(menu, 3, (InterfaceC0439Ef0) c4911in1.e);
        C4911in1.d(menu, 4, (InterfaceC0439Ef0) c4911in1.f);
        return true;
    }
}
