package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: qk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6898qk extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C7397sk S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6898qk(String str, C7397sk c7397sk, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c7397sk;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6898qk) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6898qk(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List G;
        long j;
        String p0;
        String str;
        LX2.c(obj);
        String str2 = this.R;
        int hashCode = str2.hashCode();
        JSONObject jSONObject = this.T;
        C7397sk c7397sk = this.S;
        boolean z = false;
        if (hashCode != -206598346) {
            if (hashCode != 395500471) {
                if (hashCode == 1708628779 && str2.equals("set_whatsapp_autoreply")) {
                    c7397sk.getClass();
                    ArrayList arrayList = new ArrayList();
                    boolean has = jSONObject.has("enabled");
                    C6648pk c6648pk = c7397sk.b;
                    if (has) {
                        boolean optBoolean = jSONObject.optBoolean("enabled");
                        if (optBoolean && !c6648pk.f() && !c6648pk.a.getBoolean("setup_done", false)) {
                            return AbstractC8195vw.s("success", "message", "Auto-reply pehli baar Settings se hi on hota hai — Settings → Messages & WhatsApp. Wahan likha hai ki main tumhare naam se logon ko khud reply karungi, aur wo ek baar padh lena chahiye. Uske baad 'auto reply on kar do' bol ke kabhi bhi chalu-band kar sakte ho.", false);
                        }
                        AbstractC4244g8.p(c6648pk.a, "enabled", optBoolean);
                        arrayList.add(optBoolean ? "auto-reply ON" : "auto-reply OFF");
                    }
                    String k = AbstractC8195vw.k("instructions", jSONObject);
                    if (k.length() > 0) {
                        if (jSONObject.optBoolean("append", false) && (!AbstractC2396Xa2.p(c6648pk.h()))) {
                            c6648pk.n(c6648pk.h() + "\n" + k);
                            arrayList.add("ek aur rule add kiya");
                        } else {
                            c6648pk.n(k);
                            arrayList.add("reply ka style update kiya");
                        }
                    }
                    String k2 = AbstractC8195vw.k("away_message", jSONObject);
                    if (k2.length() > 0) {
                        c6648pk.a.edit().putString("fallback", AbstractC1564Pa2.p0(300, AbstractC1564Pa2.s0(k2).toString())).apply();
                        arrayList.add("offline wala message set kiya");
                    }
                    if (jSONObject.has("only_when_asleep")) {
                        boolean optBoolean2 = jSONObject.optBoolean("only_when_asleep", true);
                        AbstractC4244g8.p(c6648pk.a, "only_asleep", optBoolean2);
                        arrayList.add(optBoolean2 ? "sirf sote waqt reply karungi" : "jaagte waqt bhi reply karungi");
                    }
                    if (jSONObject.has("signature")) {
                        return AbstractC8195vw.s("success", "message", "Auto-reply wali line na main badal sakti hoon na hata sakti hoon — usi se saamne wale ko pata chalta hai ki jawab apne aap gaya hai. Baaki reply ka matter, style ya away message badalna ho to bata do, kar dungi.", false);
                    }
                    if (arrayList.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Kya badalna hai ye samajh nahi aaya — on/off karna hai, ya reply ka style?", false);
                    }
                    if (c6648pk.f()) {
                        str = AbstractC1815Rl1.g("Abhi ON hai — ", c6648pk.a.getBoolean("only_asleep", true) ? "jab main so rahi hoon ya band hoon" : "hamesha", " WhatsApp messages ka jawab main de dungi, groups ko chhod ke.");
                    } else {
                        str = "Abhi OFF hai — koi auto-reply nahi jayega.";
                    }
                    StringBuilder h = AbstractC8232w42.h(SK.R(arrayList, ", ", null, null, null, 62), ". ", str, " Reply ka style abhi ye hai: \"", c6648pk.e());
                    h.append("\"");
                    return AbstractC8195vw.s("success", "message", h.toString(), true);
                }
            } else if (str2.equals("get_whatsapp_autoreply")) {
                C6648pk c6648pk2 = c7397sk.b;
                boolean f = c6648pk2.f();
                List l0 = SK.l0(c6648pk2.i(), 6);
                String R = l0.isEmpty() ? "Abhi tak kuch nahi bheja." : SK.R(l0, "\n", null, null, new C7147rk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 0), 30);
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                c5040jJ0.add(c6648pk2.a.getBoolean("only_asleep", true) ? "sirf sote/band hone pe" : "hamesha");
                c5040jJ0.add("groups nahi");
                if (!C6648pk.d(c6648pk2.a.getString("allow", null)).isEmpty()) {
                    c5040jJ0.add("sirf: ".concat(SK.R(C6648pk.d(c6648pk2.a.getString("allow", null)), ", ", null, null, null, 62)));
                }
                if (!c6648pk2.a().isEmpty()) {
                    c5040jJ0.add("chhod ke: ".concat(SK.R(c6648pk2.a(), ", ", null, null, null, 62)));
                }
                String R2 = SK.R(AbstractC4716i03.e(c5040jJ0), ", ", null, null, null, 62);
                String str3 = f ? "ON" : "OFF";
                c6648pk2.m();
                int i = c6648pk2.a.getInt("total_today", 0);
                String e = c6648pk2.e();
                String g = c6648pk2.g();
                StringBuilder o = AbstractC8195vw.o("WhatsApp auto-reply: ", str3, " (", R2, "). Aaj ");
                AbstractC8195vw.t(i, " reply gaye.\nStyle: \"", e, "\"\nNet na ho ya model jawab na de to ye default message jata hai: \"", o);
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(g, "\"\nPichhle jawab:\n", R, o), true);
            }
        } else if (str2.equals("support_summary")) {
            C6648pk c6648pk3 = c7397sk.b;
            if (!c6648pk3.a.getBoolean("support_granted", false)) {
                JSONObject s = AbstractC8195vw.s("success", "message", "Customer support mode is phone pe available nahi hai, isliye uska koi summary nahi hai.", false);
                if (AbstractC2396Xa2.p("nothing_to_do")) {
                    return s;
                }
                s.put("_reason", "nothing_to_do");
                return s;
            }
            double optDouble = jSONObject.optDouble("hours", 24.0d);
            int l = BU2.l(Double.isNaN(optDouble) ? 24 : (int) optDouble, 1, 72);
            long currentTimeMillis = System.currentTimeMillis();
            C2608Zb2 x = C2608Zb2.f.x(c7397sk.a);
            synchronized (x.d) {
                x.d();
                G = C1310Mp0.G((ArrayList) x.e, currentTimeMillis);
            }
            C8618xc2 i2 = AbstractC2127Ul1.i(l, currentTimeMillis, G);
            String str4 = c6648pk3.a.getBoolean("support_enabled", false) ? "" : "Customer support mode abhi band hai - Settings me Messages & WhatsApp se on hota hai. ";
            if (i2.c == 0 && i2.g == 0 && i2.h == 0 && i2.i == 0) {
                z = true;
            }
            int i3 = i2.a;
            if (z) {
                p0 = AbstractC5894mj.i("Pichhle ", i3, " ghante me customer support me kuch nahi hua - na koi jawab gaya, na koi ruka.");
            } else {
                StringBuilder sb = new StringBuilder();
                int i4 = i2.c;
                if (i4 == 0) {
                    AbstractC8232w42.m("Pichhle ", i3, " ghante me customer support se koi jawab nahi gaya.", sb);
                } else {
                    int i5 = i2.b;
                    StringBuilder l2 = AbstractC8195vw.l("Pichhle ", i3, " ghante me ", i5 == 1 ? "1 insaan" : AbstractC8195vw.f(i5, " logon"), " ko ");
                    l2.append(i4);
                    l2.append(" jawab ");
                    sb.append(l2.toString());
                    sb.append(i4 == 1 ? "gaya" : "gaye");
                    if (!i2.d.isEmpty()) {
                        sb.append(" (");
                        sb.append(SK.R(i2.d, ", ", null, null, C7002r92.T, 30));
                        sb.append(")");
                    }
                    sb.append(".");
                }
                StringBuilder sb2 = new StringBuilder();
                int i6 = i2.i;
                if (i6 > 0) {
                    AbstractC8232w42.m(" ", i6, " baar jawab likha gaya par bheja nahi ja saka (WhatsApp ka notification hat chuka tha).", sb2);
                }
                int i7 = i2.h;
                if (i7 > 0) {
                    AbstractC8232w42.m(" ", i7, " baar jawab gaya hi nahi kyunki support ka setup us waqt ready nahi tha.", sb2);
                }
                int i8 = i2.g;
                if (i8 > 0) {
                    AbstractC8232w42.m(" ", i8, " baar message personal laga, wahan kuch nahi bheja.", sb2);
                }
                int length = 1498 - sb2.length();
                List list = i2.e;
                if (list.isEmpty()) {
                    if (i4 > 0) {
                        sb.append(" Kisi ko tumhe khud dekhne ki zaroorat nahi lagi.");
                    }
                    j = currentTimeMillis;
                } else {
                    int size = list.size();
                    AbstractC1815Rl1.k("\n", size == 1 ? "1 insaan" : AbstractC8195vw.f(size, " logon"), " ko tumhe khud dekhna hai:", sb);
                    j = currentTimeMillis;
                    AbstractC2127Ul1.k(sb, i2.e, length, currentTimeMillis, true);
                }
                if ((!i2.f.isEmpty()) && sb.length() + 120 < length) {
                    sb.append("\nJinka kaam ho gaya:");
                    AbstractC2127Ul1.k(sb, i2.f, length, j, false);
                }
                if (sb2.length() > 0) {
                    sb.append("\n");
                    sb.append(AbstractC1564Pa2.s0(sb2.toString()).toString());
                }
                p0 = AbstractC1564Pa2.p0(1500, sb.toString());
            }
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str4, p0), true);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str2), false);
    }
}
