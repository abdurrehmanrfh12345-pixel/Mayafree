package defpackage;

/* loaded from: classes.dex */
public final class CO1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CO1(long j, long j2, long j3, String str, boolean z) {
        super(1);
        this.O = str;
        this.P = j;
        this.Q = j2;
        this.R = j3;
        this.S = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        return new C8811yO1(((Number) obj).longValue(), EnumC8561xO1.P, this.O, this.P, this.Q, this.R, this.S, 24512);
    }
}
