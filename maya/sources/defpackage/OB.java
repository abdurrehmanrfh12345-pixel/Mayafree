package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OB implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int N;
    public final /* synthetic */ X81 O;

    public /* synthetic */ OB(X81 x81, int i) {
        this.N = i;
        this.O = x81;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.N) {
            case 0:
                RB rb = (RB) this.O;
                if (rb.k()) {
                    ArrayList arrayList = rb.V;
                    if (arrayList.size() <= 0 || ((QB) arrayList.get(0)).a.h0) {
                        return;
                    }
                    View view = rb.c0;
                    if (view == null || !view.isShown()) {
                        rb.dismiss();
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((QB) it.next()).a.a();
                    }
                    return;
                }
                return;
            default:
                H82 h82 = (H82) this.O;
                if (!h82.k() || h82.V.h0) {
                    return;
                }
                View view2 = h82.a0;
                if (view2 == null || !view2.isShown()) {
                    h82.dismiss();
                    return;
                } else {
                    h82.V.a();
                    return;
                }
        }
    }
}
