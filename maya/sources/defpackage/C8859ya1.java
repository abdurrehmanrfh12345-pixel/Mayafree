package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* renamed from: ya1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8859ya1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9109za1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8859ya1(C9109za1 c9109za1, String str, int i, String str2, CS cs) {
        super(2, cs);
        this.S = c9109za1;
        this.T = str;
        this.U = i;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8859ya1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8859ya1(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C9109za1 c9109za1 = this.S;
                String str = this.T;
                this.R = 1;
                LinkedHashSet linkedHashSet = C9109za1.u;
                if (c9109za1.n(str, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String str2 = this.S.m;
            if (str2 != null) {
                this.S.d.d(str2, "failed", "Mission beech me ruk gaya: " + e2.getMessage());
            }
            C9109za1 c9109za12 = this.S;
            T5 t5 = c9109za12.l;
            if (t5 == null) {
                t5 = new T5(1, 56, "", null, H30.N);
            }
            T5 a = T5.a(t5, null, 5, AbstractC5894mj.s("Error: ", e2.getMessage()), null, null, 51);
            c9109za12.l = a;
            MayaForegroundService.p6.i(a);
            this.S.g.l(new C5610la1(EnumC2390Wz0.X, AbstractC5894mj.s("Mission beech me ruk gaya: ", e2.getMessage()), this.S.j, this.T, this.U, this.V, null));
        }
        return C0589Fq2.a;
    }
}
