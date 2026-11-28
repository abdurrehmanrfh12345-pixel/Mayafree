package defpackage;

/* renamed from: Tv, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2061Tv extends C6262oC {
    public final InterfaceC0959Jf0 R;

    public C2061Tv(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        super(interfaceC0959Jf0, interfaceC5580lT, i, i2);
        this.R = interfaceC0959Jf0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.C6262oC, defpackage.AbstractC6012nC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(TC1 tc1, CS cs) {
        C1957Sv c1957Sv;
        int i;
        if (cs instanceof C1957Sv) {
            c1957Sv = (C1957Sv) cs;
            int i2 = c1957Sv.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1957Sv.T = i2 - Integer.MIN_VALUE;
                Object obj = c1957Sv.R;
                Object obj2 = EnumC7579tT.N;
                i = c1957Sv.T;
                if (i != 0) {
                    LX2.c(obj);
                    c1957Sv.Q = tc1;
                    c1957Sv.T = 1;
                    if (super.c(tc1, c1957Sv) == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tc1 = c1957Sv.Q;
                    LX2.c(obj);
                }
                if (((SC1) tc1).Q.q()) {
                    throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
                }
                return C0589Fq2.a;
            }
        }
        c1957Sv = new C1957Sv(this, cs);
        Object obj3 = c1957Sv.R;
        Object obj22 = EnumC7579tT.N;
        i = c1957Sv.T;
        if (i != 0) {
        }
        if (((SC1) tc1).Q.q()) {
        }
    }

    @Override // defpackage.C6262oC, defpackage.AbstractC6012nC
    public final AbstractC6012nC d(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return new C2061Tv(this.R, interfaceC5580lT, i, i2);
    }
}
