package defpackage;

import android.view.ActionMode;
import android.view.View;

/* renamed from: rl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7154rl2 {
    public static final C7154rl2 a = new Object();

    public final void a(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    public final ActionMode b(View view, ActionMode.Callback callback, int i) {
        return view.startActionMode(callback, i);
    }
}
