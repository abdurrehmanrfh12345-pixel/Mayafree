package defpackage;

/* renamed from: bI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3032bI0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4536hI0 R;
    public int S;
    public final /* synthetic */ C4536hI0 T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3032bI0(C4536hI0 c4536hI0, boolean z, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3032bI0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3032bI0(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC4787iI0 enumC4787iI0;
        C4536hI0 c4536hI0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                M92 m92 = this.T.f;
                int[] iArr = C0723Gy0.a;
                if (C0723Gy0.c) {
                    enumC4787iI0 = EnumC4787iI0.S;
                } else {
                    enumC4787iI0 = (EnumC4787iI0) this.T.f.getValue();
                    boolean z = this.U;
                    EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.N;
                    if (z || enumC4787iI0 == enumC4787iI02) {
                        enumC4787iI0 = enumC4787iI02;
                    }
                }
                m92.getClass();
                m92.j(null, enumC4787iI0);
                M92 m922 = this.T.j;
                Boolean bool = Boolean.TRUE;
                m922.getClass();
                m922.j(null, bool);
                c4536hI0 = this.T;
                this.R = c4536hI0;
                this.S = 1;
                obj = C4536hI0.b(c4536hI0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    M92 m923 = this.T.j;
                    Boolean bool2 = Boolean.FALSE;
                    m923.getClass();
                    m923.j(null, bool2);
                    this.T.d = System.currentTimeMillis();
                    return C0589Fq2.a;
                }
                c4536hI0 = this.R;
                LX2.c(obj);
            }
            this.R = null;
            this.S = 2;
            if (C4536hI0.a(c4536hI0, (AbstractC1054Kd) obj, this) == enumC7579tT) {
                return enumC7579tT;
            }
            M92 m9232 = this.T.j;
            Boolean bool22 = Boolean.FALSE;
            m9232.getClass();
            m9232.j(null, bool22);
            this.T.d = System.currentTimeMillis();
            return C0589Fq2.a;
        } catch (Throwable th) {
            M92 m924 = this.T.j;
            Boolean bool3 = Boolean.FALSE;
            m924.getClass();
            m924.j(null, bool3);
            throw th;
        }
    }
}
