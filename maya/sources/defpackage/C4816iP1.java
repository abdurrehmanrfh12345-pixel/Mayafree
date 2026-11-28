package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.io.File;

/* renamed from: iP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4816iP1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4816iP1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        SharedPreferences.Editor edit2;
        SharedPreferences.Editor remove;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd15 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd16 = this.Q;
        Context context = this.P;
        C0900Iq1 c0900Iq1 = C0900Iq1.a;
        switch (this.O) {
            case 0:
                String str = (String) interfaceC1367Nd16.getValue();
                String a = AbstractC2059Tu1.a(str);
                if (a == null) {
                    SharedPreferences r = c0900Iq1.r(context);
                    if (r == null) {
                        a = "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
                    } else {
                        r.edit().putString("pin", AbstractC1564Pa2.s0(str).toString()).apply();
                        c0900Iq1.s(context);
                        C0900Iq1.t(context, true);
                        File file = W5.a;
                        AbstractC8195vw.u("PIN saved (", AbstractC1564Pa2.s0(str).toString().length(), " digits)");
                        a = null;
                    }
                }
                if (a != null) {
                    AbstractC7102rY2.c(interfaceC1367Nd15, interfaceC1367Nd14, a, EnumC2685Zv.O);
                } else {
                    interfaceC1367Nd13.setValue(c0900Iq1.q(context));
                    interfaceC1367Nd16.setValue("");
                    interfaceC1367Nd1.setValue(Boolean.FALSE);
                    interfaceC1367Nd12.setValue(null);
                    AbstractC7102rY2.c(interfaceC1367Nd15, interfaceC1367Nd14, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_pin_saved, new Object[0]), EnumC2685Zv.N);
                }
                return c0589Fq2;
            default:
                SharedPreferences r2 = c0900Iq1.r(context);
                if (r2 != null && (edit2 = r2.edit()) != null && (remove = edit2.remove("pin")) != null) {
                    remove.apply();
                }
                if (!c0900Iq1.f(context)) {
                    SharedPreferences r3 = c0900Iq1.r(context);
                    if (r3 != null && (edit = r3.edit()) != null && (putBoolean = edit.putBoolean("enabled", false)) != null) {
                        putBoolean.apply();
                    }
                    C0900Iq1.t(context, false);
                }
                W5.c("PIN forgotten");
                interfaceC1367Nd16.setValue("");
                interfaceC1367Nd15.setValue("");
                interfaceC1367Nd14.setValue(Boolean.valueOf(c0900Iq1.k(context)));
                interfaceC1367Nd13.setValue(null);
                AbstractC7102rY2.c(interfaceC1367Nd1, interfaceC1367Nd12, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_pin_cleared, new Object[0]), EnumC2685Zv.N);
                return c0589Fq2;
        }
    }
}
