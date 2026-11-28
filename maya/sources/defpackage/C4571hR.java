package defpackage;

import android.content.Intent;
import org.json.JSONObject;

/* renamed from: hR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4571hR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ P42 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4571hR(String str, P42 p42, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = p42;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4571hR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4571hR(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.R;
        boolean b = TX2.b(str, "save_contact");
        P42 p42 = this.S;
        JSONObject jSONObject = this.T;
        if (b) {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("number");
            p42.getClass();
            Intent intent = new Intent("android.intent.action.INSERT");
            intent.setType("vnd.android.cursor.dir/contact");
            intent.putExtra("name", string);
            intent.putExtra("phone", string2);
            intent.addFlags(268435456);
            return p42.l(intent, "'" + string + "' ka contact editor khol diya — Save dabā do 😊.");
        }
        if (!TX2.b(str, "edit_contact")) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
        }
        String string3 = jSONObject.getString("name");
        String string4 = jSONObject.getString("number");
        p42.getClass();
        Intent intent2 = new Intent("android.intent.action.INSERT_OR_EDIT");
        intent2.setType("vnd.android.cursor.item/contact");
        intent2.putExtra("name", string3);
        intent2.putExtra("phone", string4);
        intent2.addFlags(268435456);
        String p = L03.p(p42.b, string3);
        return p42.l(intent2, AT0.i("'", string3, "'", p != null ? AbstractC1815Rl1.g(" (", p, " mila)") : "", " ka contact edit ke liye khol diya — Save kar do."));
    }
}
