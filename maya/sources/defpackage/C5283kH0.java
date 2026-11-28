package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: kH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5283kH0 extends CancellationException {
    public final /* synthetic */ int N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5283kH0(String str, int i) {
        super(str);
        this.N = i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.N) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 1:
                setStackTrace(MN2.a);
                return this;
            case 2:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 3:
                setStackTrace(new StackTraceElement[0]);
                return this;
            default:
                setStackTrace(EP2.a);
                return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5283kH0() {
        super("The coroutine scope left the composition");
        this.N = 0;
    }
}
