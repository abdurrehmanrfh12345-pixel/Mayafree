package defpackage;

import java.util.concurrent.Callable;

/* renamed from: bm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC3152bm0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ CallableC3152bm0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                ((Runnable) this.b).run();
                return null;
            case 1:
                LV2 lv2 = (LV2) this.b;
                lv2.getClass();
                return AH0.c.a(lv2.g);
            case 2:
                C4355gZ2 c4355gZ2 = (C4355gZ2) this.b;
                c4355gZ2.getClass();
                return AH0.c.a(c4355gZ2.a);
            default:
                C5221k13 c5221k13 = (C5221k13) this.b;
                c5221k13.getClass();
                return AH0.c.a(c5221k13.g);
        }
    }
}
