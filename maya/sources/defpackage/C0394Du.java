package defpackage;

/* renamed from: Du, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0394Du extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0394Du(String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = str2;
        this.U = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0394Du) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0394Du c0394Du = new C0394Du(this.S, this.T, this.U, cs);
        c0394Du.R = obj;
        return c0394Du;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        String str = this.S;
        String str2 = this.T;
        String str3 = this.U;
        try {
            C0602Fu c0602Fu = C0602Fu.a;
            StringBuilder sb = new StringBuilder("A phone call is ringing");
            if (!AbstractC2396Xa2.p(str2)) {
                AbstractC1815Rl1.k(" from \"", str2, "\"", sb);
            }
            sb.append(". The owner has just been told who is calling. Then this was heard near the phone, in Hinglish:\n\n\"");
            sb.append(AbstractC1564Pa2.p0(240, str3));
            sb.append("\"\n\nDid the owner tell his assistant what to do with this call? Answer with exactly one word and nothing else:\nACCEPT - he wants the call answered\nREJECT - he wants it declined, cut, silenced or sent away (saying he is busy or will call back later counts)\nNONE - it is not an instruction about this call: he was talking to someone else, it is a television or another person, or it is unclear\n\nA name, a single word that is not an order, words in another language, or anything a person might say with no call in mind: NONE. If you are not sure, answer NONE.");
            rk1 = C0602Fu.a(str, sb.toString());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
