package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* renamed from: sk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7397sk implements InterfaceC6659pm2 {
    public final Context a;
    public final C6648pk b;
    public final boolean c;
    public final ArrayList d;

    public C7397sk(Context context) {
        Object rk1;
        this.a = context;
        C6648pk G = C6648pk.b.G(context);
        this.b = G;
        try {
            rk1 = Boolean.valueOf(G.a.getBoolean("support_granted", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean booleanValue = ((Boolean) (rk1 instanceof RK1 ? Boolean.FALSE : rk1)).booleanValue();
        this.c = booleanValue;
        this.d = SK.d0(booleanValue ? Collections.singletonList("support_summary") : H30.N, TK.m("set_whatsapp_autoreply", "get_whatsapp_autoreply"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return SK.d0(this.c ? Collections.singletonList(C0573Fm2.a("support_summary")) : H30.N, TK.m(C0573Fm2.a("set_whatsapp_autoreply"), C0573Fm2.a("get_whatsapp_autoreply")));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C6898qk(str, this, jSONObject, null), cs);
    }
}
