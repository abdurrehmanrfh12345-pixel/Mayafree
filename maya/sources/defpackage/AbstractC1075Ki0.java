package defpackage;

import android.content.Context;

/* renamed from: Ki0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1075Ki0 implements InterfaceC6659pm2 {
    public final Context a;

    public AbstractC1075Ki0(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C0867Ii0 c0867Ii0;
        int i;
        AbstractC1075Ki0 abstractC1075Ki0;
        String str;
        String str2;
        if (cs instanceof C0867Ii0) {
            c0867Ii0 = (C0867Ii0) cs;
            int i2 = c0867Ii0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0867Ii0.U = i2 - Integer.MIN_VALUE;
                Object obj = c0867Ii0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0867Ii0.U;
                if (i != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c0867Ii0.Q = this;
                    c0867Ii0.R = interfaceC0959Jf0;
                    c0867Ii0.U = 1;
                    obj = k.a("github", c0867Ii0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    abstractC1075Ki0 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0959Jf0 = c0867Ii0.R;
                    abstractC1075Ki0 = c0867Ii0.Q;
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return AbstractC8195vw.s("success", "message", "GitHub abhi connect nahi hai. Settings → Connectors me jaake GitHub link kar do, phir bolna.", false);
                }
                abstractC1075Ki0.getClass();
                XP b = WP.c.k(abstractC1075Ki0.a).a.b("github");
                if (b == null || (str2 = b.e) == null || !(true ^ AbstractC2396Xa2.p(str2))) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                LV lv = AbstractC7349sY.b;
                C0971Ji0 c0971Ji0 = new C0971Ji0(interfaceC0959Jf0, str, str2, null);
                c0867Ii0.Q = null;
                c0867Ii0.R = null;
                c0867Ii0.U = 2;
                obj = KX2.h(lv, c0971Ji0, c0867Ii0);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c0867Ii0 = new C0867Ii0(this, cs);
        Object obj2 = c0867Ii0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0867Ii0.U;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }
}
