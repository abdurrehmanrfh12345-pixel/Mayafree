package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Xr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2462Xr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2928at R;
    public int S;
    public final /* synthetic */ C7680ts0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2462Xr0(C7680ts0 c7680ts0, CS cs) {
        super(2, cs);
        this.T = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2462Xr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2462Xr0(this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0051 -> B:8:0x0033). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0054 -> B:8:0x0033). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2928at c2928at;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C7680ts0 c7680ts0 = this.T;
        if (i == 0) {
            LX2.c(obj);
            C4181ft c4181ft = c7680ts0.B;
            c4181ft.getClass();
            c2928at = new C2928at(c4181ft);
        } else if (i == 1) {
            c2928at = this.R;
            LX2.c(obj);
            if (((Boolean) obj).booleanValue()) {
                return C0589Fq2.a;
            }
            c2928at.c();
            this.R = c2928at;
            this.S = 2;
            if (C7680ts0.a(c7680ts0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2928at = this.R;
            try {
                LX2.c(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                c7680ts0.d.l("MEMSEARCH index error ".concat(th.getClass().getSimpleName()));
            }
        }
        this.R = c2928at;
        this.S = 1;
        obj = c2928at.b(this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
