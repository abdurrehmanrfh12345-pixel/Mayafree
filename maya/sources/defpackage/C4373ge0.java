package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: ge0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4373ge0 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC5580lT R;
    public final /* synthetic */ InterfaceC0959Jf0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4373ge0(InterfaceC5580lT interfaceC5580lT, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(cs);
        this.R = interfaceC5580lT;
        this.S = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4373ge0) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4373ge0 c4373ge0 = new C4373ge0(this.R, this.S, cs);
        c4373ge0.Q = obj;
        return c4373ge0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, Ad2] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0057 -> B:8:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006c -> B:8:0x0028). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object a;
        C0017Ad2 c0017Ad2;
        C0017Ad2 c0017Ad22;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0017Ad2 c0017Ad23 = this.P;
        InterfaceC5580lT interfaceC5580lT = this.R;
        try {
        } catch (CancellationException e) {
            e = e;
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
                throw e;
            }
            this.Q = c0017Ad23;
            this.P = 3;
            Object a2 = AbstractC4574hR2.a(c0017Ad23, this);
            c0017Ad22 = c0017Ad23;
            if (a2 == enumC7579tT) {
                return enumC7579tT;
            }
            c0017Ad2 = c0017Ad22;
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
            }
        }
        if (c0017Ad23 == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Q;
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
            }
        } else if (c0017Ad23 != 1) {
            if (c0017Ad23 == 2) {
                C0017Ad2 c0017Ad24 = (C0017Ad2) this.Q;
                LX2.c(obj);
                c0017Ad22 = c0017Ad24;
            } else {
                if (c0017Ad23 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0017Ad2 c0017Ad25 = (C0017Ad2) this.Q;
                LX2.c(obj);
                c0017Ad22 = c0017Ad25;
            }
            c0017Ad2 = c0017Ad22;
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
                try {
                } catch (CancellationException e2) {
                    c0017Ad23 = c0017Ad2;
                    e = e2;
                    if (AbstractC3599dY2.g(interfaceC5580lT)) {
                    }
                }
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.S;
                this.Q = c0017Ad2;
                this.P = 1;
                if (interfaceC0959Jf0.j(c0017Ad2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                c0017Ad23 = c0017Ad2;
                this.Q = c0017Ad23;
                this.P = 2;
                a = AbstractC4574hR2.a(c0017Ad23, this);
                c0017Ad22 = c0017Ad23;
                if (a == enumC7579tT) {
                    return enumC7579tT;
                }
                c0017Ad2 = c0017Ad22;
                if (AbstractC3599dY2.g(interfaceC5580lT)) {
                    return C0589Fq2.a;
                }
            }
        } else {
            C0017Ad2 c0017Ad26 = (C0017Ad2) this.Q;
            LX2.c(obj);
            c0017Ad23 = c0017Ad26;
            this.Q = c0017Ad23;
            this.P = 2;
            a = AbstractC4574hR2.a(c0017Ad23, this);
            c0017Ad22 = c0017Ad23;
            if (a == enumC7579tT) {
            }
            c0017Ad2 = c0017Ad22;
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
            }
        }
    }
}
