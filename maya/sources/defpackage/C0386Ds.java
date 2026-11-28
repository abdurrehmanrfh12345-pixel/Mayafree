package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* renamed from: Ds, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0386Ds extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public JK R;
    public int S;
    public final /* synthetic */ C5105jZ1 T;
    public final /* synthetic */ BrowserActivity U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0386Ds(C5105jZ1 c5105jZ1, BrowserActivity browserActivity, String str, CS cs) {
        super(2, cs);
        this.T = c5105jZ1;
        this.U = browserActivity;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0386Ds) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0386Ds(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        JK jk;
        FI fi;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        BrowserActivity browserActivity = this.U;
        if (i == 0) {
            LX2.c(obj);
            C5105jZ1 c5105jZ1 = this.T;
            if (c5105jZ1 == null) {
                MV0 mv0 = MV0.a;
                this.S = 1;
                return mv0.h(this, browserActivity, this.V) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
            jk = new JK(browserActivity.getApplicationContext());
            LV lv = AbstractC7349sY.b;
            C0282Cs c0282Cs = new C0282Cs(jk, c5105jZ1, null);
            this.R = jk;
            this.S = 2;
            obj = KX2.h(lv, c0282Cs, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            fi = (FI) obj;
            if (fi != null) {
            }
        } else {
            if (i == 1) {
                LX2.c(obj);
            }
            if (i == 2) {
                jk = this.R;
                LX2.c(obj);
                fi = (FI) obj;
                if (fi != null) {
                    return c0589Fq2;
                }
                C5540lJ c5540lJ = new C5540lJ(browserActivity.getApplicationContext(), jk);
                this.R = null;
                this.S = 3;
                if (c5540lJ.g(fi, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        }
        return c0589Fq2;
    }
}
