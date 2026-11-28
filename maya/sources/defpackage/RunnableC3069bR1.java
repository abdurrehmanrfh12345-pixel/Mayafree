package defpackage;

import androidx.appcompat.widget.SearchView;

/* renamed from: bR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC3069bR1 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ SearchView O;

    public /* synthetic */ RunnableC3069bR1(SearchView searchView, int i) {
        this.N = i;
        this.O = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.q();
                return;
            default:
                AbstractC4834iU abstractC4834iU = this.O.E0;
                if (abstractC4834iU instanceof ViewOnClickListenerC2088Ub2) {
                    abstractC4834iU.b(null);
                    return;
                }
                return;
        }
    }
}
