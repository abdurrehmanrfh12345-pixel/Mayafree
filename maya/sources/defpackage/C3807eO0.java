package defpackage;

import java.util.List;

/* renamed from: eO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3807eO0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3807eO0(List list, C2663Zp1 c2663Zp1, int i) {
        super(1);
        this.O = i;
        this.P = list;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.Q.i(((Number) this.P.get(((Number) obj).intValue())).intValue());
                return C0589Fq2.a;
            default:
                this.Q.i(((Number) this.P.get(((Number) obj).intValue())).intValue());
                return C0589Fq2.a;
        }
    }
}
