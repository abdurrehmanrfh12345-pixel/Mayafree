package defpackage;

/* renamed from: rG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7030rG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7030rG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, rG2] */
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
            C7780uG2 c7780uG2 = C7780uG2.a;
            this.R = 1;
            if (C7780uG2.a(interfaceC7329sT, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
