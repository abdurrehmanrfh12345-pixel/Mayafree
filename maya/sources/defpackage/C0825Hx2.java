package defpackage;

import android.media.AudioTrack;

/* renamed from: Hx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0825Hx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1552Ox2 T;
    public final /* synthetic */ AudioTrack U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0825Hx2(C1552Ox2 c1552Ox2, AudioTrack audioTrack, CS cs) {
        super(2, cs);
        this.T = c1552Ox2;
        this.U = audioTrack;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0825Hx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0825Hx2 c0825Hx2 = new C0825Hx2(this.T, this.U, cs);
        c0825Hx2.S = obj;
        return c0825Hx2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(1:(1:4)(2:20|21))(3:22|(2:26|(1:28))|15)|5|6|7|8|(1:10)|11|(1:13)|14|15) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        r3 = new defpackage.RK1(r0);
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (!this.T.r && this.T.Y.get() <= 0) {
                C1552Ox2 c1552Ox2 = this.T;
                this.S = interfaceC7329sT;
                this.R = 1;
                if (C1552Ox2.d(c1552Ox2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        byte[] bArr = (byte[]) AbstractC4723i20.a.getValue();
        this.T.E = System.currentTimeMillis() + 180 + 200;
        Object rk1 = new Integer(this.U.write(bArr, 0, bArr.length));
        Object num = new Integer(-1);
        if (rk1 instanceof RK1) {
            rk1 = num;
        }
        int intValue = ((Number) rk1).intValue();
        if (this.T.f0) {
            C1552Ox2.e(this.T, bArr, intValue, this.U, false);
        }
        AbstractC8766yD0.c("earcon", "filler-played");
        return c0589Fq2;
    }
}
