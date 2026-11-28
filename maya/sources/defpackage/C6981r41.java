package defpackage;

/* renamed from: r41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6981r41 extends AbstractC8122vd2 implements InterfaceC1167Lf0 {
    public int R;
    public /* synthetic */ long S;
    public /* synthetic */ long T;
    public /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: Type inference failed for: r2v0, types: [vd2, r41] */
    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        long longValue = ((Number) obj).longValue();
        long longValue2 = ((Number) obj2).longValue();
        ?? abstractC8122vd2 = new AbstractC8122vd2(4, (CS) obj4);
        abstractC8122vd2.S = longValue;
        abstractC8122vd2.T = longValue2;
        abstractC8122vd2.U = (InterfaceC0439Ef0) obj3;
        return abstractC8122vd2.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            long j = this.S;
            long j2 = this.T;
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.U;
            UG ug = UG.S;
            this.R = 1;
            obj = ug.i0(j, j2, interfaceC0439Ef0, this);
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
