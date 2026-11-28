package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: lw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5696lw extends AbstractC3195bx {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;

    public /* synthetic */ C5696lw() {
    }

    @Override // defpackage.AbstractC3195bx
    public void a() {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC3195bx abstractC3195bx = (AbstractC3195bx) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC3195bx)).execute(new Q9(abstractC3195bx, 5));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC3195bx
    public final void b(InterfaceC4197fx interfaceC4197fx) {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC3195bx abstractC3195bx = (AbstractC3195bx) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC3195bx)).execute(new D7(11, abstractC3195bx, interfaceC4197fx));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                return;
            default:
                ((C2165Uv) this.b).b(null);
                ((InterfaceC0822Hx) this.c).n(this);
                return;
        }
    }

    @Override // defpackage.AbstractC3195bx
    public void c(q13 q13Var) {
        switch (this.a) {
            case 0:
                Iterator it = ((HashSet) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC3195bx abstractC3195bx = (AbstractC3195bx) it.next();
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC3195bx)).execute(new D7(12, abstractC3195bx, q13Var));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                return;
            default:
                return;
        }
    }

    public C5696lw(C2165Uv c2165Uv, InterfaceC0822Hx interfaceC0822Hx) {
        this.b = c2165Uv;
        this.c = interfaceC0822Hx;
    }
}
