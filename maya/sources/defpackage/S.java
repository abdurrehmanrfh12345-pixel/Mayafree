package defpackage;

/* loaded from: classes.dex */
public final class S extends Throwable {
    public final /* synthetic */ int N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(String str, int i) {
        super(str);
        this.N = i;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        int i = this.N;
        synchronized (this) {
            switch (i) {
                case 0:
                    return this;
                case 1:
                    return this;
                default:
                    return this;
            }
        }
    }
}
