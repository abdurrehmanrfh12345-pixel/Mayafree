package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6544pK U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TJ(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.U = c6544pK;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        TJ tj = new TJ(this.U, this.V, cs);
        tj.T = obj;
        return tj;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x012d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        FI e;
        String concat;
        Object g;
        FI fi;
        Object n;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C6544pK c6544pK = this.U;
        if (i == 0) {
            LX2.c(obj);
            SimpleDateFormat simpleDateFormat = C6544pK.i;
            JSONObject jSONObject = this.V;
            String p = c6544pK.p(jSONObject, true);
            e = c6544pK.e.e(p);
            Context context = c6544pK.a;
            if (e == null) {
                String obj2 = AbstractC1564Pa2.s0(p).toString();
                String j0 = AbstractC1564Pa2.j0(obj2, ' ', obj2);
                if (!AbstractC2396Xa2.u(j0, "http://", false) && !AbstractC2396Xa2.u(j0, "https://", false)) {
                    j0 = Pattern.compile("^[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z][A-Za-z]+(/\\S*)?$").matcher(j0).matches() ? "https://".concat(j0) : null;
                }
                if (j0 == null) {
                    this.S = 1;
                    n = c6544pK.n(p, this);
                    if (n == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return (JSONObject) n;
                }
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(j0)).addFlags(268435456));
                    String concat2 = j0.concat(" khol diya.");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", concat2);
                    return jSONObject2;
                } catch (Exception unused) {
                    JSONObject s = AbstractC8195vw.s("success", "message", j0.concat(" khul nahi paaya — koi browser install hai kya?"), false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s;
                    }
                    s.put("_reason", "error");
                    return s;
                }
            }
            if (!e.c()) {
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("'"), e.b, "' website nahi hai, isliye browser me khulega nahi. Files bhejni ho to `share_project` ya `export_project_files` bolo."), false);
            }
            String str = e.k;
            if (!(!AbstractC2396Xa2.p(str))) {
                str = null;
            }
            concat = str != null ? " Online link: ".concat(str) : null;
            if (concat == null) {
                concat = "";
            }
            if (!jSONObject.optBoolean("in_chrome", false)) {
                MV0 mv0 = MV0.a;
                String g2 = AbstractC6454oy.g(new StringBuilder("https://sites.maya.invalid/"), e.a, "/");
                this.T = e;
                this.R = concat;
                this.S = 2;
                g = mv0.g(this, context, g2);
                if (g == enumC7579tT) {
                    return enumC7579tT;
                }
                fi = e;
                if (!(((AbstractC8588xV0) g) instanceof C8338wV0)) {
                }
            }
        } else {
            if (i == 1) {
                LX2.c(obj);
                n = obj;
                return (JSONObject) n;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            concat = this.R;
            fi = (FI) this.T;
            LX2.c(obj);
            g = obj;
            if (!(((AbstractC8588xV0) g) instanceof C8338wV0)) {
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", fi.b, "' apne browser me khol di (Chrome me chahiye to bolo).", concat), true);
            }
            W5.c("CODE open in Maya's browser failed, falling back to Chrome");
            e = fi;
        }
        C5540lJ c5540lJ = c6544pK.f;
        File b = c5540lJ.b.b(e);
        boolean f = b == null ? false : c5540lJ.f(b);
        String str2 = e.b;
        if (f) {
            return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", str2, "' Chrome me khol di.", concat), true);
        }
        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' khul nahi paayi — koi browser install hai kya?"), false);
        if (AbstractC2396Xa2.p("error")) {
            return s2;
        }
        s2.put("_reason", "error");
        return s2;
    }
}
