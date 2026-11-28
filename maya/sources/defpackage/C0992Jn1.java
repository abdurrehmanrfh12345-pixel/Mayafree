package defpackage;

import java.util.List;

/* renamed from: Jn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0992Jn1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ EnumC0576Fn1 P;
    public final /* synthetic */ EnumC1719Qn1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C0795Hq0 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0992Jn1(List list, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, F3 f3) {
        super(1);
        this.O = list;
        this.P = enumC0576Fn1;
        this.Q = enumC1719Qn1;
        this.R = j;
        this.S = j2;
        this.T = c0795Hq0;
        this.U = f3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        List list = this.O;
        ((C9024zF0) obj).p(list.size(), new MR0(12, list), new MR0(13, list), new C5802mM(new C0888In1(list, this.P, this.Q, this.R, this.S, this.T, (F3) this.U), true, -632812321));
        return C0589Fq2.a;
    }
}
