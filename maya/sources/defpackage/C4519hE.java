package defpackage;

/* renamed from: hE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4519hE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public final /* synthetic */ boolean T = false;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4519hE(String str, CS cs) {
        super(2, cs);
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4519hE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4519hE(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long nanoTime;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            nanoTime = ((this.T ? 25000L : 5000L) * 1000000) + System.nanoTime();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nanoTime = this.R;
            LX2.c(obj);
        }
        do {
            long nanoTime2 = System.nanoTime();
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            if (nanoTime2 >= nanoTime) {
                return c0589Fq2;
            }
            C5520lE c5520lE = C5520lE.a;
            if (C5520lE.E(this.U)) {
                return c0589Fq2;
            }
            this.R = nanoTime;
            this.S = 1;
        } while (AbstractC4040fJ2.d(350L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
