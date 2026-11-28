package defpackage;

import java.util.concurrent.ExecutorService;

/* renamed from: c70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3238c70 implements InterfaceC8849yY {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ C3238c70(ExecutorService executorService, int i) {
        this.a = i;
        this.b = executorService;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.shutdown();
                return;
            case 1:
                this.b.shutdown();
                return;
            default:
                this.b.shutdown();
                return;
        }
    }
}
