package defpackage;

import java.util.List;

/* renamed from: ou2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6441ou2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6441ou2(int i, List list) {
        super(1);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.get(((Number) obj).intValue());
                return null;
            case 1:
                this.P.get(((Number) obj).intValue());
                return null;
            case 2:
                return "macro-" + ((QO0) this.P.get(((Number) obj).intValue())).a;
            case 3:
                this.P.get(((Number) obj).intValue());
                return null;
            case 4:
                return "mem-" + ((O71) this.P.get(((Number) obj).intValue())).a;
            case 5:
                this.P.get(((Number) obj).intValue());
                return null;
            case 6:
                return "hid-" + ((O71) this.P.get(((Number) obj).intValue())).a;
            case 7:
                this.P.get(((Number) obj).intValue());
                return null;
            case 8:
                return "card-" + ((VC1) this.P.get(((Number) obj).intValue())).a;
            case 9:
                this.P.get(((Number) obj).intValue());
                return null;
            case 10:
                return AT0.e(((C4686ht2) ((C1727Qp1) this.P.get(((Number) obj).intValue())).N).a, "doc-");
            default:
                this.P.get(((Number) obj).intValue());
                return null;
        }
    }
}
