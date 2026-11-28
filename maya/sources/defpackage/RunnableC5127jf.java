package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: jf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC5127jf implements Runnable {
    public final /* synthetic */ int N;
    public final int O;
    public final Object P;
    public final Object Q;

    public /* synthetic */ RunnableC5127jf(Object obj, int i, Object obj2, int i2) {
        this.N = i2;
        this.Q = obj;
        this.O = i;
        this.P = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2165Uv c2165Uv;
        ArrayList arrayList;
        int decrementAndGet;
        switch (this.N) {
            case 0:
                ((TextView) this.P).setTypeface((Typeface) this.Q, this.O);
                return;
            case 1:
                int i = this.O;
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.P;
                C6041nJ0 c6041nJ0 = (C6041nJ0) this.Q;
                AtomicInteger atomicInteger = c6041nJ0.Q;
                ArrayList arrayList2 = c6041nJ0.O;
                boolean isDone = c6041nJ0.isDone();
                boolean z = c6041nJ0.P;
                if (isDone || arrayList2 == null) {
                    AbstractC9082zT2.h("Future was done before all dependencies completed", z);
                    return;
                }
                try {
                    try {
                        try {
                            try {
                                AbstractC9082zT2.h("Tried to set value from future which is not done", interfaceFutureC8790yJ0.isDone());
                                arrayList2.set(i, OJ2.e(interfaceFutureC8790yJ0));
                                decrementAndGet = atomicInteger.decrementAndGet();
                                AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet >= 0);
                            } catch (ExecutionException e) {
                                if (z) {
                                    c6041nJ0.S.c(e.getCause());
                                }
                                int decrementAndGet2 = atomicInteger.decrementAndGet();
                                AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet2 >= 0);
                                if (decrementAndGet2 != 0) {
                                    return;
                                }
                                ArrayList arrayList3 = c6041nJ0.O;
                                if (arrayList3 != null) {
                                    c2165Uv = c6041nJ0.S;
                                    arrayList = new ArrayList(arrayList3);
                                }
                            }
                        } catch (CancellationException unused) {
                            if (z) {
                                c6041nJ0.cancel(false);
                            }
                            int decrementAndGet3 = atomicInteger.decrementAndGet();
                            AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet3 >= 0);
                            if (decrementAndGet3 != 0) {
                                return;
                            }
                            ArrayList arrayList4 = c6041nJ0.O;
                            if (arrayList4 != null) {
                                c2165Uv = c6041nJ0.S;
                                arrayList = new ArrayList(arrayList4);
                            }
                        }
                    } catch (Error e2) {
                        c6041nJ0.S.c(e2);
                        int decrementAndGet4 = atomicInteger.decrementAndGet();
                        AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet4 >= 0);
                        if (decrementAndGet4 != 0) {
                            return;
                        }
                        ArrayList arrayList5 = c6041nJ0.O;
                        if (arrayList5 != null) {
                            c2165Uv = c6041nJ0.S;
                            arrayList = new ArrayList(arrayList5);
                        }
                    } catch (RuntimeException e3) {
                        if (z) {
                            c6041nJ0.S.c(e3);
                        }
                        int decrementAndGet5 = atomicInteger.decrementAndGet();
                        AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet5 >= 0);
                        if (decrementAndGet5 != 0) {
                            return;
                        }
                        ArrayList arrayList6 = c6041nJ0.O;
                        if (arrayList6 != null) {
                            c2165Uv = c6041nJ0.S;
                            arrayList = new ArrayList(arrayList6);
                        }
                    }
                    if (decrementAndGet == 0) {
                        ArrayList arrayList7 = c6041nJ0.O;
                        if (arrayList7 != null) {
                            c2165Uv = c6041nJ0.S;
                            arrayList = new ArrayList(arrayList7);
                            c2165Uv.b(arrayList);
                            return;
                        }
                        AbstractC9082zT2.h(null, c6041nJ0.isDone());
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    int decrementAndGet6 = atomicInteger.decrementAndGet();
                    AbstractC9082zT2.h("Less than 0 remaining futures", decrementAndGet6 >= 0);
                    if (decrementAndGet6 == 0) {
                        ArrayList arrayList8 = c6041nJ0.O;
                        if (arrayList8 != null) {
                            c6041nJ0.S.b(new ArrayList(arrayList8));
                        } else {
                            AbstractC9082zT2.h(null, c6041nJ0.isDone());
                        }
                    }
                    throw th;
                }
            case 2:
                ((C0541Fe2) this.P).a((Intent) this.Q, this.O);
                return;
            default:
                ((SystemForegroundService) this.Q).R.notify(this.O, (Notification) this.P);
                return;
        }
    }

    public /* synthetic */ RunnableC5127jf(Object obj, Object obj2, int i, int i2) {
        this.N = i2;
        this.P = obj;
        this.Q = obj2;
        this.O = i;
    }
}
