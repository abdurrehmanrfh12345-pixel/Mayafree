package defpackage;

/* loaded from: classes.dex */
public final class U32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((U32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, U32] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.S = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C3479d42 c3479d42 = C3479d42.a;
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = C3479d42.a.h(false, false, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((S32) obj).a == null) {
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
