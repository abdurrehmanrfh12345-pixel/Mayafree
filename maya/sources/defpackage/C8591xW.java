package defpackage;

/* renamed from: xW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8591xW extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2638Zj0 R;
    public final /* synthetic */ String S = "You are mini-Maya, a fast helper for the main Maya assistant. Answer the task directly and concisely. Reply in the same language/tone as the task (Hinglish if it's Hinglish). Plain text only.";
    public final /* synthetic */ String T;
    public final /* synthetic */ C2439Xl1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8591xW(C2638Zj0 c2638Zj0, String str, C2439Xl1 c2439Xl1, CS cs) {
        super(2, cs);
        this.R = c2638Zj0;
        this.T = str;
        this.U = c2439Xl1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8591xW) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8591xW(this.R, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2638Zj0 c2638Zj0 = this.R;
        boolean i = c2638Zj0.i();
        String str = this.T;
        String str2 = this.S;
        String str3 = null;
        String a = i ? c2638Zj0.a(str2, str) : null;
        if (a == null) {
            C2439Xl1 c2439Xl1 = this.U;
            if (c2439Xl1.i()) {
                str3 = c2439Xl1.a(str2, str);
            }
        } else {
            str3 = a;
        }
        return (str3 == null || AbstractC2396Xa2.p(str3)) ? AbstractC8195vw.s("success", "message", "Sub-agent se jawab nahi aaya — key galat ho sakti hai ya net issue.", false) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Sub-agent result:\n", str3), true);
    }
}
