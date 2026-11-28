package defpackage;

/* renamed from: mn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5913mn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8162vn2 S;
    public final /* synthetic */ EnumC0057An2 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5913mn2(C8162vn2 c8162vn2, EnumC0057An2 enumC0057An2, long j, CS cs) {
        super(2, cs);
        this.S = c8162vn2;
        this.T = enumC0057An2;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5913mn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5913mn2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C8162vn2 c8162vn2 = this.S;
                EnumC0057An2 enumC0057An2 = this.T;
                long j = this.U;
                this.R = 1;
                if (C8162vn2.a(c8162vn2, enumC0057An2, j, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            this.S.g = false;
            throw th;
        }
        this.S.g = false;
        return C0589Fq2.a;
    }
}
