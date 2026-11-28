package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class IV2 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C9101zY1 b;

    public /* synthetic */ IV2(C9101zY1 c9101zY1, int i) {
        this.a = i;
        this.b = c9101zY1;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return this.b.a();
            case 1:
                return this.b.a();
            default:
                return this.b.a();
        }
    }
}
