package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class SS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public final /* synthetic */ C4832iT1 T;
    public final /* synthetic */ InterfaceC0259Cm0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ J92 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SS1(C4832iT1 c4832iT1, InterfaceC0259Cm0 interfaceC0259Cm0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c4832iT1;
        this.U = interfaceC0259Cm0;
        this.V = context;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SS1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SS1(this.T, this.U, this.V, (InterfaceC1367Nd1) this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0074 -> B:5:0x0077). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i2 == 0) {
            LX2.c(obj);
            ExecutorService executorService = XS1.b;
            if (((C5582lT1) this.W.getValue()).a != EnumC1120Kt1.O) {
                return c0589Fq2;
            }
            i = 3;
            C4832iT1 c4832iT1 = this.T;
            if (i > 0) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.R;
            LX2.c(obj);
            i--;
            C4832iT1 c4832iT12 = this.T;
            if (i > 0) {
                M92 m92 = c4832iT12.h;
                while (true) {
                    Object value = m92.getValue();
                    M92 m922 = m92;
                    if (m922.h(value, C5582lT1.a((C5582lT1) value, null, null, null, 0.0f, i, null, null, null, null, null, 1007))) {
                        break;
                    }
                    m92 = m922;
                }
                ((C7447sw1) this.U).a(9);
                this.R = i;
                this.S = 1;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                i--;
                C4832iT1 c4832iT122 = this.T;
                if (i > 0) {
                    XS1.h(this.V, c4832iT122, new U9(1, this.U, InterfaceC0259Cm0.class, "performHapticFeedback", "performHapticFeedback-CdsT49E(I)V", 0, 11));
                    return c0589Fq2;
                }
            }
        }
    }
}
