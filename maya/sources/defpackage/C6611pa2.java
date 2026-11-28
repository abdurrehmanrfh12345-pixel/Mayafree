package defpackage;

/* renamed from: pa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6611pa2 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public int R;
    public /* synthetic */ C1076Ki1 S;

    /* JADX WARN: Type inference failed for: r3v2, types: [pa2, vd2] */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).getClass();
        ?? abstractC8122vd2 = new AbstractC8122vd2(3, (CS) obj3);
        abstractC8122vd2.S = (C1076Ki1) obj;
        return abstractC8122vd2.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1076Ki1 c1076Ki1 = this.S;
            this.R = 1;
            c1076Ki1.getClass();
            obj = C1076Ki1.a(c1076Ki1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
