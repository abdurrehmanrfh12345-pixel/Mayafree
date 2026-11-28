package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes.dex */
public final class YM1 implements Runnable {
    public final /* synthetic */ int N;
    public final Runnable O;

    public /* synthetic */ YM1(Runnable runnable, int i) {
        this.N = i;
        this.O = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                try {
                    this.O.run();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                this.O.run();
                return;
            case 2:
                Deque deque = (Deque) C0940Ja1.O.get();
                AbstractC8082vT2.k(deque);
                Runnable runnable = this.O;
                deque.add(runnable);
                if (deque.size() > 1) {
                    return;
                }
                do {
                    runnable.run();
                    deque.removeFirst();
                    runnable = (Runnable) deque.peekFirst();
                } while (runnable != null);
                return;
            default:
                C0940Ja1.O.set(new ArrayDeque());
                this.O.run();
                return;
        }
    }
}
