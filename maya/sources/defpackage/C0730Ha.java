package defpackage;

/* renamed from: Ha, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0730Ha extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0730Ha(long j, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0959Jf0 interfaceC0959Jf0, int i) {
        super(2);
        this.O = 2;
        this.P = j;
        this.R = interfaceC0543Ff0;
        this.S = interfaceC0959Jf0;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                long j = this.P;
                AbstractC1042Ka.a((InterfaceC9141zi1) this.R, (InterfaceC0216Cb1) this.S, j, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                long j2 = this.P;
                LR2.a(this.R, (EnumC3097bY1) this.S, j2, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Q | 1);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.S;
                AbstractC0163Bo0.b(this.P, interfaceC0543Ff0, interfaceC0959Jf0, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0730Ha(Object obj, Object obj2, long j, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.S = obj2;
        this.P = j;
        this.Q = i;
    }
}
