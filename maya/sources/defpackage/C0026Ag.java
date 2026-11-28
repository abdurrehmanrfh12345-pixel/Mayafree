package defpackage;

import android.content.Context;

/* renamed from: Ag, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0026Ag extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2918aq1 R;
    public int S;
    public final /* synthetic */ C2918aq1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0026Ag(C2918aq1 c2918aq1, Context context, CS cs) {
        super(2, cs);
        this.T = c2918aq1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0026Ag) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0026Ag(this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004f -> B:6:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C2918aq1 c2918aq1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (c2918aq1.h() > 0) {
            }
        } else if (i == 1) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C9131zg c9131zg = new C9131zg(this.U, null);
            this.R = c2918aq1;
            this.S = 2;
            obj = KX2.h(lv, c9131zg, this);
            if (obj != enumC7579tT) {
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2918aq1 c2918aq12 = this.R;
            LX2.c(obj);
            c2918aq12.i(((Number) obj).longValue());
            if (c2918aq1.h() > 0) {
                this.R = null;
                this.S = 1;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                LV lv2 = AbstractC7349sY.b;
                C9131zg c9131zg2 = new C9131zg(this.U, null);
                this.R = c2918aq1;
                this.S = 2;
                obj = KX2.h(lv2, c9131zg2, this);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                c2918aq12 = c2918aq1;
                c2918aq12.i(((Number) obj).longValue());
                if (c2918aq1.h() > 0) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
