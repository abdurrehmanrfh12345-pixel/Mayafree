package defpackage;

import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Yv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2581Yv implements Runnable {
    public final /* synthetic */ int N;
    public final int O;
    public final Object P;

    public /* synthetic */ RunnableC2581Yv(Object obj, int i, int i2) {
        this.N = i2;
        this.P = obj;
        this.O = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                HX2 hx2 = (HX2) ((C2258Vs0) this.P).O;
                if (hx2 != null) {
                    hx2.b(this.O);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.P;
                int size = arrayList.size();
                int i = 0;
                if (this.O != 1) {
                    while (i < size) {
                        ((AbstractC4476h30) arrayList.get(i)).a();
                        i++;
                    }
                    return;
                } else {
                    while (i < size) {
                        ((AbstractC4476h30) arrayList.get(i)).b();
                        i++;
                    }
                    return;
                }
            case 2:
                ((SystemForegroundService) this.P).R.cancel(this.O);
                return;
            default:
                ((C7284sH2) this.P).j(this.O);
                return;
        }
    }

    public RunnableC2581Yv(List list, int i, Throwable th) {
        this.N = 1;
        AbstractC9082zT2.g(list, "initCallbacks cannot be null");
        this.P = new ArrayList(list);
        this.O = i;
    }
}
