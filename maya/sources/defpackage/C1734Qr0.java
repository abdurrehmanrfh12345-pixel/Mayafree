package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Qr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1734Qr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734Qr0(Context context, Object obj, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1734Qr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1734Qr0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1080Kj1 c1080Kj1 = C1080Kj1.a;
            Context context = this.S;
            Object obj2 = this.T;
            this.R = 1;
            Context applicationContext = context.getApplicationContext();
            if (!C1080Kj1.b) {
                C1080Kj1.h(applicationContext);
            }
            InterfaceC3916ep1 a = C1080Kj1.a(c1080Kj1, applicationContext);
            if (a instanceof C3665dp1) {
                obj = C0767Hj0.g0.r(applicationContext, GA1.a, ((C3665dp1) a).a, obj2, this);
            } else {
                if (!(a instanceof C3415cp1)) {
                    throw new RuntimeException();
                }
                try {
                    File file = W5.a;
                    W5.c("TTS-LOCAL speed not run: " + ((C3415cp1) a).a.b());
                } catch (Throwable unused) {
                }
                C3415cp1 c3415cp1 = (C3415cp1) a;
                obj = new C2327Wj1(c3415cp1.a.b(), c3415cp1.a);
            }
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
