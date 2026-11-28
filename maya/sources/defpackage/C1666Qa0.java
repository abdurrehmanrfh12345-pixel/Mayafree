package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.List;
import org.json.JSONObject;

/* renamed from: Qa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1666Qa0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C8841yW S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1666Qa0(String str, C8841yW c8841yW, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c8841yW;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1666Qa0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1666Qa0(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x001c. Please report as an issue. */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject jSONObject;
        JSONObject s;
        LX2.c(obj);
        String str = this.R;
        int hashCode = str.hashCode();
        C8841yW c8841yW = this.S;
        JSONObject jSONObject2 = this.T;
        switch (hashCode) {
            case -1788382756:
                if (str.equals("share_file")) {
                    String optString = jSONObject2.optString("query");
                    String optString2 = jSONObject2.optString("type");
                    String optString3 = jSONObject2.optString("app");
                    AbstractC3066bQ2 e = c8841yW.e(optString, optString2);
                    if (e instanceof C1458Oa0) {
                        Intent intent = new Intent("android.intent.action.SEND");
                        C4242g71 c4242g71 = ((C1458Oa0) e).c;
                        intent.setType(c4242g71.d);
                        intent.putExtra("android.intent.extra.STREAM", c4242g71.b);
                        intent.addFlags(268435457);
                        jSONObject = c8841yW.d(intent, optString3, AbstractC6454oy.g(new StringBuilder("'"), c4242g71.a, "'"));
                    } else {
                        if (!(e instanceof C1562Pa0)) {
                            throw new RuntimeException();
                        }
                        jSONObject = ((C1562Pa0) e).c;
                    }
                    return jSONObject;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -1122239600:
                if (str.equals("delete_file")) {
                    String optString4 = jSONObject2.optString("query");
                    String optString5 = jSONObject2.optString("type");
                    c8841yW.getClass();
                    if (AbstractC2396Xa2.p(optString4)) {
                        jSONObject = AbstractC8195vw.s("success", "message", "Kaunsi file delete karni hai — naam ya keyword batao. Bina naam ke main kuch delete nahi karungi.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            jSONObject.put("_reason", "needs_input");
                        }
                    } else {
                        AbstractC3066bQ2 e2 = c8841yW.e(optString4, optString5);
                        if (e2 instanceof C1458Oa0) {
                            C4242g71 c4242g712 = ((C1458Oa0) e2).c;
                            try {
                                int delete = ((Context) c8841yW.c).getContentResolver().delete(c4242g712.b, null, null);
                                String str2 = c4242g712.a;
                                if (delete > 0) {
                                    String str3 = "'" + str2 + "' delete kar diya.";
                                    s = new JSONObject();
                                    s.put("success", true);
                                    s.put("message", str3);
                                } else {
                                    String str4 = "'" + str2 + "' delete nahi ho paya.";
                                    s = new JSONObject();
                                    s.put("success", false);
                                    s.put("message", str4);
                                }
                            } catch (SecurityException unused) {
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c4242g712.a, "' delete karne ke liye system permission maang raha hai — gallery app se manually delete karna padega."), false);
                            } catch (Exception e3) {
                                s = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Delete fail: ", e3.getMessage()), false);
                            }
                            return s;
                        }
                        if (!(e2 instanceof C1562Pa0)) {
                            throw new RuntimeException();
                        }
                        jSONObject = ((C1562Pa0) e2).c;
                    }
                    return jSONObject;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 435168369:
                if (str.equals("find_files")) {
                    String optString6 = jSONObject2.optString("query");
                    String optString7 = jSONObject2.optString("type");
                    c8841yW.getClass();
                    if (V61.c(optString6)) {
                        AbstractC3066bQ2 e4 = c8841yW.e(optString6, optString7);
                        if (e4 instanceof C1458Oa0) {
                            C4242g71 c4242g713 = ((C1458Oa0) e4).c;
                            jSONObject = AbstractC8195vw.s("success", "message", AbstractC5894mj.k(c4242g713.d, "). Path: ", AbstractC1564Pa2.s0(optString6).toString(), AbstractC8232w42.g("Ye file mil gayi: ", c4242g713.a, " (")), true);
                        } else {
                            if (!(e4 instanceof C1562Pa0)) {
                                throw new RuntimeException();
                            }
                            jSONObject = ((C1562Pa0) e4).c;
                        }
                    } else {
                        List list = C4493h71.b;
                        List b = ((C4493h71) c8841yW.d).b(optString6, AbstractC1417Nq.i(optString7), 10);
                        if (b.isEmpty()) {
                            if (AbstractC2396Xa2.p(optString6)) {
                                optString6 = "recent";
                            }
                            jSONObject = AbstractC8195vw.s("success", "message", "Kuch nahi mila '" + ((Object) optString6) + "' ke liye.", false);
                        } else {
                            jSONObject = AbstractC8195vw.s("success", "message", AT0.d(b.size(), "Ye mile (", "):\n", SK.R(b, "\n", null, null, C5501l90.Z, 30)), true);
                        }
                    }
                    return jSONObject;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 1545922129:
                if (str.equals("open_file")) {
                    AbstractC3066bQ2 e5 = c8841yW.e(jSONObject2.optString("query"), jSONObject2.optString("type"));
                    if (!(e5 instanceof C1458Oa0)) {
                        if (e5 instanceof C1562Pa0) {
                            return ((C1562Pa0) e5).c;
                        }
                        throw new RuntimeException();
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    C4242g71 c4242g714 = ((C1458Oa0) e5).c;
                    try {
                        ((Context) c8841yW.c).startActivity(intent2.setDataAndType(c4242g714.b, c4242g714.d).addFlags(268435457));
                        String str5 = "'" + c4242g714.a + "' khol diya.";
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("message", str5);
                        return jSONObject3;
                    } catch (Exception e6) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Open nahi ho paya: ", e6.getMessage()), false);
                    }
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }
}
