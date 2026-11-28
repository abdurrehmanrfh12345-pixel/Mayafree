package defpackage;

import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CZ1 {
    public static final C6534pH1 a = new C6534pH1("\\s+");

    public static String a(String str, boolean z) {
        String str2;
        int hashCode = str.hashCode();
        if (hashCode == -1852497085) {
            if (str.equals("SERVER")) {
                str2 = "Our server has a problem right now. Nothing is wrong on your side.";
            }
            str2 = "Could not reach the server. Check the internet connection.";
        } else if (hashCode != 2050553) {
            if (hashCode == 1803529904 && str.equals("REFUSED")) {
                str2 = "The server would not take the request. The project may be too big.";
            }
            str2 = "Could not reach the server. Check the internet connection.";
        } else {
            if (str.equals("BUSY")) {
                str2 = "The server is very busy. Wait a minute and try again.";
            }
            str2 = "Could not reach the server. Check the internet connection.";
        }
        return str2.concat(z ? " It is not known whether the site went up; publishing again is safe." : "");
    }

    public static String b(JSONObject jSONObject) {
        String optString = jSONObject.optString("error");
        if (TX2.b(optString, "not_found")) {
            return "That site is not online under this licence any more.";
        }
        if (TX2.b(optString, "bad_collection")) {
            return "The server does not accept that as a collection name.";
        }
        if (TX2.b(optString, "bad_cursor")) {
            return "The list moved on while it was open. Close this and open it again.";
        }
        if (TX2.b(optString, "rate_limited")) {
            return "Too many requests in a short time. Wait a few minutes.";
        }
        if (AbstractC2396Xa2.u(optString, "hosting_", false) || optString.equals("suspended") || optString.equals("already_activated") || optString.equals("unbound")) {
            return d(W51.d(jSONObject)).c;
        }
        String optString2 = jSONObject.optString("message");
        if (!(!AbstractC2396Xa2.p(optString2))) {
            optString2 = null;
        }
        return optString2 == null ? AbstractC2396Xa2.p(optString) ^ true ? AbstractC1815Rl1.g("The server said \"", optString, "\".") : "The server gave no usable answer." : optString2;
    }

    public static String c(int i) {
        return i + " entr" + (i == 1 ? "y" : "ies");
    }

    public static C7605tZ1 d(T51 t51) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (t51 instanceof K51) {
            K51 k51 = (K51) t51;
            boolean z = k51.c;
            boolean z2 = k51.d;
            return new C7605tZ1(1, z2 ? "Already up to date" : z ? "It is online" : "Updated", AbstractC5894mj.s(z2 ? "Nothing had changed since the last publish. " : z ? "Anyone with this link can open it: " : "The same link now shows the new version: ", k51.b), true);
        }
        str = "";
        if (t51 instanceof N51) {
            N51 n51 = (N51) t51;
            boolean z3 = n51.b;
            String str7 = z3 ? "Your Maya Sites plan has ended" : "This needs the Maya Sites plan";
            String str8 = z3 ? "Nothing was published. Your sites are paused, not deleted, and come back when you renew. " : "Putting a website online needs the plan. ";
            U51 u51 = n51.a;
            if (u51 != null) {
                if (!(true ^ u51.b.isEmpty())) {
                    u51 = null;
                }
                if (u51 != null) {
                    String concat = SK.R(u51.b, ", ", null, null, RU1.S, 30).concat(".");
                    if (concat != null) {
                        str = concat;
                    }
                }
            }
            return new C7605tZ1(2, str7, str8.concat(str), false);
        }
        if (t51 instanceof L51) {
            L51 l51 = (L51) t51;
            return new C7605tZ1(4, "That address is taken", AbstractC5894mj.k(l51.a, ".getmaya.cloud belongs to someone else.", true ^ l51.b.isEmpty() ? AbstractC1815Rl1.g(" Free right now: ", SK.R(l51.b, ", ", null, null, null, 62), ".") : "", new StringBuilder()), false);
        }
        if (t51 instanceof F51) {
            F51 f51 = (F51) t51;
            String str9 = f51.b;
            if (TX2.b(str9, "brand")) {
                String str10 = f51.c;
                str6 = AbstractC1815Rl1.g("It contains the name of a real company or bank", true ^ AbstractC2396Xa2.p(str10) ? AbstractC1815Rl1.g(" (", str10, ")") : "", ". Those are not allowed here.");
            } else {
                str6 = TX2.b(str9, "reserved") ? "That name is kept for the system." : "Only a-z, 0-9 and '-' in the middle, 3 to 30 characters.";
            }
            return new C7605tZ1(4, "That address cannot be used", str6, false);
        }
        if (t51 instanceof P51) {
            P51 p51 = (P51) t51;
            String str11 = p51.a;
            if ((true ^ AbstractC2396Xa2.p(str11)) && !str11.equals("other")) {
                str = AbstractC1815Rl1.g(" (", str11, ")");
            }
            String str12 = p51.b;
            if (AbstractC2396Xa2.p(str12)) {
                str12 = "Something on the page is not hosted here.";
            }
            return new C7605tZ1(5, "The page did not pass the check", "Every page is checked before it gets a public address, and this one was refused" + str + ". " + ((Object) str12) + " Nothing was published. Change that part of the page, then publish again.", false);
        }
        if (t51.equals(Q51.a)) {
            return new C7605tZ1(3, "The check is not running right now", "Every page is checked before it goes online, and the checker did not answer. Nothing is wrong with your page: nobody has looked at it yet. Try again in a few minutes.", false);
        }
        if (t51 instanceof J51) {
            J51 j51 = (J51) t51;
            StringBuilder sb = new StringBuilder("All ");
            int i = j51.a;
            return new C7605tZ1(6, AbstractC5894mj.m(sb, i, " places are in use"), AbstractC8195vw.i("Your plan holds ", i, " websites", true ^ j51.b.isEmpty() ? ": ".concat(SK.R(j51.b, ", ", null, null, null, 62)) : "", ". Take one offline, or publish this project to one of those addresses."), false);
        }
        if (t51 instanceof G51) {
            G51 g51 = (G51) t51;
            String str13 = g51.a;
            boolean b = TX2.b(str13, "too_big");
            String str14 = g51.b;
            if (b) {
                str = true ^ AbstractC2396Xa2.p(str14) ? AbstractC1815Rl1.g(" (", str14, ")") : "";
                str3 = "The site is too big";
                str4 = ". Use smaller images or fewer files.";
            } else {
                if (TX2.b(str13, "empty")) {
                    str5 = "There is no HTML page in this project to put online.";
                    return new C7605tZ1(5, "This project cannot be published as it is", str5, false);
                }
                str = true ^ AbstractC2396Xa2.p(str14) ? AbstractC1815Rl1.g(" (", str14, ")") : "";
                str3 = "One file cannot be hosted";
                str4 = ". Change its name or type.";
            }
            str5 = AbstractC1815Rl1.g(str3, str, str4);
            return new C7605tZ1(5, "This project cannot be published as it is", str5, false);
        }
        if (t51 instanceof M51) {
            String str15 = ((M51) t51).a;
            return new C7605tZ1(7, "Publishing is switched off for this licence", AbstractC5894mj.j(true ^ AbstractC2396Xa2.p(str15) ? AbstractC1815Rl1.g("Reason: ", str15, ". ") : "", "Contact support to have it looked at."), false);
        }
        if (t51 instanceof R51) {
            String str16 = ((R51) t51).b;
            return new C7605tZ1(7, "This site was taken down by the host", AbstractC5894mj.j(true ^ AbstractC2396Xa2.p(str16) ? AbstractC1815Rl1.g("Reason: ", str16, ". ") : "", "Publishing again will not bring it back. Contact support."), false);
        }
        if (t51.equals(O51.a)) {
            return new C7605tZ1(3, "Too many tries", "That was a lot of publishing in a short time. Wait a few minutes.", false);
        }
        if (t51 instanceof H51) {
            return new C7605tZ1(3, "The hosting server is not answering", "This is on our side, not your site's. Sites that are already online keep working. Try again in a few minutes.", false);
        }
        if (!(t51 instanceof I51)) {
            if (t51 instanceof S51) {
                return new C7605tZ1(1, "An answer this version does not know", AbstractC6454oy.g(new StringBuilder("The server said \""), ((S51) t51).a, "\". Update the app and try again."), false);
            }
            throw new RuntimeException();
        }
        String str17 = ((I51) t51).a;
        int hashCode = str17.hashCode();
        if (hashCode == -1661628965) {
            if (str17.equals("suspended")) {
                str2 = "This licence is switched off at the moment.";
            }
            str2 = AbstractC1815Rl1.g("The licence check did not pass (", str17, ").");
        } else if (hashCode != -293117307) {
            if (hashCode == 1320085162 && str17.equals("already_activated")) {
                str2 = "This licence key is in use on another phone.";
            }
            str2 = AbstractC1815Rl1.g("The licence check did not pass (", str17, ").");
        } else {
            if (str17.equals("unbound")) {
                str2 = "The licence is not tied to this phone. Enter the key again in Settings.";
            }
            str2 = AbstractC1815Rl1.g("The licence check did not pass (", str17, ").");
        }
        return new C7605tZ1(8, "The licence was not accepted", str2, false);
    }

    public static long e(double d) {
        if (Double.isNaN(d) || d <= 0.0d) {
            return 0L;
        }
        if (d < 1.0E11d) {
            d *= 1000.0d;
        }
        return (long) d;
    }

    public static String f(int i, Object obj) {
        String g = a.g(obj == null ? true : obj.equals(JSONObject.NULL) ? "" : obj instanceof String ? (String) obj : obj.toString(), " ");
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < g.length(); i2++) {
            char charAt = g.charAt(i2);
            if (!Character.isISOControl(charAt)) {
                sb.append(charAt);
            }
        }
        String l = AbstractC4244g8.l(sb);
        return l.length() > i ? AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(i, l)).toString(), "…") : l;
    }

    public static String g(long j) {
        return j <= 0 ? "0 KB" : j < 1048576 ? AbstractC5894mj.g(Math.max(1L, j / 1024), " KB") : String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
    }
}
