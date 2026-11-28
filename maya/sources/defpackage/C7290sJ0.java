package defpackage;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: sJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7290sJ0 implements AbsListView.OnScrollListener {
    public final /* synthetic */ AbstractC7790uJ0 a;

    public C7290sJ0(AbstractC7790uJ0 abstractC7790uJ0) {
        this.a = abstractC7790uJ0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            AbstractC7790uJ0 abstractC7790uJ0 = this.a;
            if (abstractC7790uJ0.i0.getInputMethodMode() == 2 || abstractC7790uJ0.i0.getContentView() == null) {
                return;
            }
            Handler handler = abstractC7790uJ0.e0;
            RunnableC7040rJ0 runnableC7040rJ0 = abstractC7790uJ0.a0;
            handler.removeCallbacks(runnableC7040rJ0);
            runnableC7040rJ0.run();
        }
    }
}
