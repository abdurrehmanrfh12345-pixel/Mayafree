package defpackage;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final class Y81 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ C2746a91 N;

    public Y81(C2746a91 c2746a91) {
        this.N = c2746a91;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.N.c();
    }
}
