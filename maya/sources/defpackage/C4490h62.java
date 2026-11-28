package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: h62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4490h62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3737e62 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4490h62(C3737e62 c3737e62, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, CS cs) {
        super(2, cs);
        this.R = c3737e62;
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
        this.Y = interfaceC1367Nd16;
        this.Z = interfaceC1367Nd17;
        this.a0 = interfaceC1367Nd18;
        this.b0 = interfaceC1367Nd19;
        this.c0 = interfaceC1367Nd110;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4490h62 c4490h62 = (C4490h62) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4490h62.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4490h62(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3737e62 c3737e62 = this.R;
        String string = c3737e62.a.getString("handle", "");
        if (string == null) {
            string = "";
        }
        this.T.setValue(string);
        SharedPreferences sharedPreferences = c3737e62.a;
        String string2 = sharedPreferences.getString("caption_tone", "");
        if (string2 == null) {
            string2 = "";
        }
        this.U.setValue(string2);
        String string3 = sharedPreferences.getString("default_platform", "INSTAGRAM");
        this.V.setValue(string3 != null ? string3 : "");
        this.W.setValue(Boolean.valueOf(sharedPreferences.getBoolean("daily_on", false)));
        C3988f62 a = c3737e62.a();
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        interfaceC1367Nd1.setValue(a);
        this.Y.setValue(((C3988f62) interfaceC1367Nd1.getValue()).a());
        this.Z.setValue(Integer.valueOf(c3737e62.b().size()));
        this.a0.setValue(Boolean.valueOf(sharedPreferences.getBoolean("daily_auto", false)));
        this.b0.setValue(Boolean.valueOf(C0900Iq1.a.h(this.S)));
        this.c0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
