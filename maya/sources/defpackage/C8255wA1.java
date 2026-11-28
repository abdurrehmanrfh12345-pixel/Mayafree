package defpackage;

/* renamed from: wA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8255wA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8255wA1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8255wA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8255wA1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                GA1 ga1 = GA1.a;
                V50 b = GA1.b();
                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                b.getClass();
                InterfaceC5580lT c = AbstractC6588pV.c(b, c0652Gg1);
                C8005vA1 c8005vA1 = new C8005vA1(this.S, null);
                this.R = 1;
                if (KX2.h(c, c8005vA1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            GA1.d.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            GA1.d.f(null);
            throw th;
        }
    }
}
