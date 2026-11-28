package defpackage;

/* renamed from: t8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7495t8 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7495t8(long j, long j2, String str) {
        super(1);
        C3160bo0 c3160bo0 = EnumC8561xO1.O;
        this.R = str;
        this.P = j;
        this.Q = j2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return new C8811yO1(((Number) obj).longValue(), EnumC8561xO1.Q, AbstractC1564Pa2.s0((String) this.R).toString(), this.P, 0L, this.Q, false, 32720);
            default:
                ((C7680ts0) this.R).d.l("MEMSEARCH query embed landed late waited_ms=" + this.P + " more_ms=" + C2566Yr0.m(this.Q));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7495t8(C7680ts0 c7680ts0, long j, long j2) {
        super(1);
        this.R = c7680ts0;
        this.P = j;
        this.Q = j2;
    }
}
