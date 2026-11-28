package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.CancellationException;

/* renamed from: Or2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1528Or2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2360Wr2 S;
    public final /* synthetic */ C0801Hr2 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1528Or2(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, Context context, CS cs) {
        super(2, cs);
        this.S = c2360Wr2;
        this.T = c0801Hr2;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1528Or2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1528Or2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C2360Wr2 c2360Wr2 = this.S;
        try {
        } catch (C1009Jr2 e) {
            e.getMessage();
            M92 m92 = c2360Wr2.e;
            EZ ez = new EZ(e.N, e.O);
            m92.getClass();
            m92.j(null, ez);
        } catch (CancellationException unused) {
            M92 m922 = c2360Wr2.e;
            EZ ez2 = new EZ(7, AbstractC8320wQ2.h(c2360Wr2.a, R.string.system_update_err_cancelled, new Object[0]));
            m922.getClass();
            m922.j(null, ez2);
        } catch (Throwable unused2) {
            M92 m923 = c2360Wr2.e;
            EZ ez3 = new EZ(9, AbstractC8320wQ2.h(c2360Wr2.a, R.string.system_update_err_unknown, new Object[0]));
            m923.getClass();
            m923.j(null, ez3);
        }
        if (i == 0) {
            LX2.c(obj);
            C0801Hr2 c0801Hr2 = this.T;
            this.R = 1;
            obj = C2360Wr2.a(c2360Wr2, c0801Hr2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        File file = (File) obj;
        M92 m924 = c2360Wr2.e;
        HZ hz = new HZ(file);
        m924.getClass();
        m924.j(null, hz);
        Context context = this.U;
        this.R = 2;
        if (C2360Wr2.b(c2360Wr2, file, context, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
