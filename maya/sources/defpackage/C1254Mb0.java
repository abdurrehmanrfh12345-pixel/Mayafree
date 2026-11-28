package defpackage;

/* renamed from: Mb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1254Mb0 extends PO1 {
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1254Mb0(InterfaceC5580lT interfaceC5580lT, CS cs, int i) {
        super(cs, interfaceC5580lT);
        this.R = i;
    }

    @Override // defpackage.C5004jA0
    public final boolean H(Throwable th) {
        switch (this.R) {
            case 0:
                if (th instanceof HF) {
                    return true;
                }
                return A(th);
            default:
                return false;
        }
    }
}
