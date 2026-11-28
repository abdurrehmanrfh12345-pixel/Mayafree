package defpackage;

/* renamed from: tr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7677tr1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ String P;
    public final /* synthetic */ C1631Pr1 Q;
    public final /* synthetic */ EnumC6109na0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7677tr1(String str, EnumC6109na0 enumC6109na0, C1631Pr1 c1631Pr1, String str2) {
        super(2);
        this.P = str;
        this.R = enumC6109na0;
        this.Q = c1631Pr1;
        this.S = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                C6682ps1 c6682ps1 = (C6682ps1) obj;
                long longValue = ((Number) obj2).longValue();
                EnumC6109na0 enumC6109na0 = this.R;
                C7427sr1 c7427sr1 = new C7427sr1(enumC6109na0, this.S, 0);
                String str = this.P;
                c6682ps1.b(longValue, c7427sr1, str);
                return new C1727Qp1(enumC6109na0 == EnumC6109na0.R ? null : C1631Pr1.a(this.Q, c6682ps1, str, longValue), Boolean.TRUE);
            default:
                C6682ps1 c6682ps12 = (C6682ps1) obj;
                long longValue2 = ((Number) obj2).longValue();
                C7427sr1 c7427sr12 = new C7427sr1(this.R, this.S, 1);
                String str2 = this.P;
                c6682ps12.b(longValue2, c7427sr12, str2);
                return new C1727Qp1(C1631Pr1.a(this.Q, c6682ps12, str2, longValue2), Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7677tr1(String str, C1631Pr1 c1631Pr1, EnumC6109na0 enumC6109na0, String str2) {
        super(2);
        this.P = str;
        this.Q = c1631Pr1;
        this.R = enumC6109na0;
        this.S = str2;
    }
}
