package defpackage;

/* renamed from: wE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8269wE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8269wE(int i, CS cs) {
        super(2, cs);
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8269wE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8269wE c8269wE = new C8269wE(this.T, cs);
        c8269wE.S = obj;
        return c8269wE;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            KE ke = KE.a;
            int i2 = this.T;
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = ke.j(i2, this, false);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((C6770qE) obj).a == null) {
            try {
                C5520lE c5520lE = C5520lE.a;
                InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
            } catch (Throwable unused) {
            }
        }
        return C0589Fq2.a;
    }
}
