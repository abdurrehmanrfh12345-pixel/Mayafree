package defpackage;

import java.util.concurrent.ExecutorService;

/* renamed from: d70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3489d70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ ExecutorService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3489d70(ExecutorService executorService, int i) {
        super(1);
        this.O = i;
        this.P = executorService;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return new C3238c70(this.P, 0);
            case 1:
                return new C3238c70(this.P, 1);
            default:
                return new C3238c70(this.P, 2);
        }
    }
}
