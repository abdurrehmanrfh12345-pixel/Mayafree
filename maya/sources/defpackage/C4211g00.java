package defpackage;

/* renamed from: g00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4211g00 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ QG1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4211g00(QG1 qg1, int i) {
        super(1);
        this.O = i;
        this.P = qg1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C4462h00 c4462h00 = (C4462h00) obj;
                if (!c4462h00.Z) {
                    return EnumC2660Zo2.O;
                }
                if (!(c4462h00.b0 == null)) {
                    EX2.e("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    throw null;
                }
                c4462h00.b0 = null;
                QG1 qg1 = this.P;
                qg1.N = qg1.N;
                return EnumC2660Zo2.N;
            case 1:
                if (!((KA1) obj).c0) {
                    return EnumC2660Zo2.N;
                }
                this.P.N = false;
                return EnumC2660Zo2.P;
            default:
                if (((SR1) obj).f.a.a.N.length() > 0) {
                    this.P.N = false;
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4211g00(C4804iM1 c4804iM1, C4462h00 c4462h00, QG1 qg1) {
        super(1);
        this.O = 0;
        this.P = qg1;
    }
}
