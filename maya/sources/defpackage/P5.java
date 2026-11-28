package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class P5 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ S5 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ List V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P5(S5 s5, String str, String str2, List list, String str3, CS cs) {
        super(2, cs);
        this.S = s5;
        this.T = str;
        this.U = str2;
        this.V = list;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((P5) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new P5(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            try {
                try {
                    if (i == 0) {
                        LX2.c(obj);
                        S5 s5 = this.S;
                        String str = this.T;
                        String str2 = this.U;
                        List list = this.V;
                        String str3 = this.W;
                        this.R = 1;
                        Set set = S5.l;
                        if (s5.v(str, str2, list, str3, this) == enumC7579tT) {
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
                }
            } catch (Exception e2) {
                S5 s52 = this.S;
                T5 t5 = s52.i;
                if (t5 == null) {
                    t5 = new T5(1, 56, "", null, H30.N);
                }
                T5 a = T5.a(t5, null, 5, "Error: " + e2.getMessage(), null, null, 51);
                s52.i = a;
                MayaForegroundService.p6.i(a);
                this.S.g.j(Boolean.FALSE, "Task beech me ruk gaya: " + e2.getMessage());
            }
            return C0589Fq2.a;
        } finally {
            this.S.j = null;
        }
    }
}
