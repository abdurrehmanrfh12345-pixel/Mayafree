package defpackage;

/* renamed from: e42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3729e42 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7482t42 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3729e42(C7482t42 c7482t42, int i) {
        super(1);
        this.O = i;
        this.P = c7482t42;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return this.P.c(((Number) obj).intValue());
            default:
                return this.P.c(((Number) obj).intValue());
        }
    }
}
