package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.R;

/* renamed from: Un, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2133Un extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2133Un(Context context, Uri uri, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = uri;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2133Un) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2133Un(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        Context context = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                LV lv = AbstractC7349sY.b;
                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                lv.getClass();
                InterfaceC5580lT c = AbstractC6588pV.c(lv, c0652Gg1);
                C2029Tn c2029Tn = new C2029Tn(context, this.T, null);
                this.R = 1;
                obj = KX2.h(c, c2029Tn, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            Object obj2 = ((SK1) obj).N;
            interfaceC1367Nd1.setValue(null);
            AbstractC0886In abstractC0886In = (AbstractC0886In) (obj2 instanceof RK1 ? null : obj2);
            boolean z = abstractC0886In instanceof C0782Hn;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            if (z) {
                VU2.b(interfaceC1367Nd13, false);
                C0782Hn c0782Hn = (C0782Hn) abstractC0886In;
                String valueOf = String.valueOf(c0782Hn.a.a);
                C0990Jn c0990Jn = c0782Hn.a;
                interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_backup_saved, valueOf, String.valueOf(c0990Jn.b), String.valueOf(c0990Jn.c)));
            } else if (abstractC0886In instanceof C0678Gn) {
                VU2.b(interfaceC1367Nd13, true);
                interfaceC1367Nd12.setValue(((C0678Gn) abstractC0886In).a);
            } else if (abstractC0886In == null) {
                VU2.b(interfaceC1367Nd13, true);
                interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_backup_save_failed, new Object[0]));
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            interfaceC1367Nd1.setValue(null);
            throw th;
        }
    }
}
