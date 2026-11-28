package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: Bx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0199Bx0 implements Runnable, InterfaceC2115Ui1, View.OnAttachStateChangeListener {
    public WindowInsets N;
    public final int O;
    public final C6273oE2 P;
    public boolean Q;
    public boolean R;
    public C5523lE2 S;

    public RunnableC0199Bx0(C6273oE2 c6273oE2) {
        this.O = !c6273oE2.s ? 1 : 0;
        this.P = c6273oE2;
    }

    public final C5523lE2 a(View view, C5523lE2 c5523lE2) {
        this.S = c5523lE2;
        C6273oE2 c6273oE2 = this.P;
        c6273oE2.getClass();
        C5022jE2 c5022jE2 = c5523lE2.a;
        c6273oE2.q.f(AbstractC3082bU2.e(c5022jE2.f(8)));
        if (this.Q) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.R) {
            c6273oE2.r.f(AbstractC3082bU2.e(c5022jE2.f(8)));
            C6273oE2.a(c6273oE2, c5523lE2);
        }
        return c6273oE2.s ? C5523lE2.b : c5523lE2;
    }

    public final void b(WD2 wd2) {
        this.Q = false;
        this.R = false;
        C5523lE2 c5523lE2 = this.S;
        if (wd2.a.a() != 0 && c5523lE2 != null) {
            C6273oE2 c6273oE2 = this.P;
            c6273oE2.getClass();
            C5022jE2 c5022jE2 = c5523lE2.a;
            c6273oE2.r.f(AbstractC3082bU2.e(c5022jE2.f(8)));
            c6273oE2.q.f(AbstractC3082bU2.e(c5022jE2.f(8)));
            C6273oE2.a(c6273oE2, c5523lE2);
        }
        this.S = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.Q) {
            this.Q = false;
            this.R = false;
            C5523lE2 c5523lE2 = this.S;
            if (c5523lE2 != null) {
                C6273oE2 c6273oE2 = this.P;
                c6273oE2.getClass();
                c6273oE2.r.f(AbstractC3082bU2.e(c5523lE2.a.f(8)));
                C6273oE2.a(c6273oE2, c5523lE2);
                this.S = null;
            }
        }
    }
}
