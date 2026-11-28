package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

/* renamed from: dV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3587dV2 {
    public static C1854Rv0 a;

    public static int a(Context context) {
        Object rk1;
        try {
            rk1 = Integer.valueOf(((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1;
        }
        return ((Number) rk1).intValue();
    }

    public static String b(AbstractC7990v62 abstractC7990v62) {
        String str;
        String str2;
        String str3;
        String str4 = abstractC7990v62.a.a.O;
        if (!(abstractC7990v62 instanceof C7490t62)) {
            if (abstractC7990v62 instanceof C7240s62) {
                return AbstractC6454oy.g(AbstractC1815Rl1.i(str4, ": "), ((C7240s62) abstractC7990v62).b, " (maine post NAHI kiya).");
            }
            if (abstractC7990v62 instanceof C6491p62) {
                str3 = " phone me hai hi nahi.";
            } else if (abstractC7990v62 instanceof C6990r62) {
                str3 = ": reel wala screen video ke saath khula hi nahi — net slow ho sakta hai ya video bahut badi hai. Kuch post nahi hua, dobara bol sakte ho.";
            } else {
                if (!(abstractC7990v62 instanceof C7740u62)) {
                    if (!(abstractC7990v62 instanceof C6741q62)) {
                        throw new RuntimeException();
                    }
                    StringBuilder i = AbstractC1815Rl1.i(str4, ": ");
                    i.append(((C6741q62) abstractC7990v62).b);
                    return i.toString();
                }
                str = ": Share daba to diya par confirm nahi hua ki reel gayi. ";
                str2 = " me khud dekh lo — main dobara nahi dabaungi, warna do baar post ho jayegi.";
            }
            return AbstractC5894mj.j(str4, str3);
        }
        if (((C7490t62) abstractC7990v62).b) {
            str = ": Share ho gaya — screen dekh ke confirm kiya ki reel upload ho rahi hai ya lag chuki hai. Badi video me upload ko kuch minute lagte hain; tab tak ";
            str2 = " band mat karna.";
        } else {
            str = ": Share daba diya aur reel wala screen band ho gaya, par screen dekh ke pakka nahi kar payi — ek baar ";
            str2 = " me dekh lena.";
        }
        return AbstractC2628Zg2.l(str4, str, str4, str2);
    }

    public static String c(AbstractC7990v62 abstractC7990v62) {
        String str;
        String str2 = abstractC7990v62.a.a.O;
        if (abstractC7990v62 instanceof C6491p62) {
            str = " phone me hai hi nahi — reel editor khula nahi.";
        } else {
            if (abstractC7990v62 instanceof C6741q62) {
                return AbstractC6454oy.g(AbstractC1815Rl1.i(str2, ": "), ((C6741q62) abstractC7990v62).b, " Reel editor khula nahi, kuch post nahi hua.");
            }
            if (!(abstractC7990v62 instanceof C6990r62)) {
                return b(abstractC7990v62);
            }
            str = " ka reel editor video ke saath khula hi nahi — net slow ho sakta hai ya video bahut badi hai. Kuch post nahi hua; ek baar dobara try kar sakti ho.";
        }
        return AbstractC5894mj.j(str2, str);
    }

    public static String d(EnumC7197rw1 enumC7197rw1, String str, AbstractC3086bV2 abstractC3086bV2) {
        String str2;
        String str3;
        String g = AbstractC1815Rl1.g(abstractC3086bV2 instanceof C2774aG1 ? "sabse nayi video '" : "video '", str, "'");
        int ordinal = enumC7197rw1.ordinal();
        if (ordinal == 0) {
            str2 = "Instagram ka reel editor khul gaya hai aur usme ";
            str3 = " load hai. Abhi kuch post NAHI hua, aur koi doosri video mat lo. Aage tum khud chalo: read_screen_elements se dekho, phir tap_element / type_text. Editor me: neeche-daayein 'Next'; 'Edit video'; aur ek row me Add audio, Add text, Voiceover, Captions, Add sticker. 'Next' ke baad 'New reel' screen: caption field ('Write a caption and add hashtags…'), 'Tag people', 'Add location', 'Add AI label', 'Save draft' aur 'Share'. NIYAM: Share dabane se PEHLE user ko caption aur kya post hoga wo batao aur saaf 'haan' ka intezaar karo. Share ek hi baar dabao. \"Post ho gayi\" tabhi bolo jab screen pe upload ya posted dikhe. Chhodna ho to: Back, Back, phir 'Start over', phir 'Back to Home' — adhoori reel screen pe mat chhodo.";
        } else {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            str2 = "Facebook ka reel composer khul gaya hai aur usme ";
            str3 = " load hai. Abhi kuch post NAHI hua, aur koi doosri video mat lo. Facebook ke ye screens naape nahi gaye hain, isliye har step pe read_screen_elements se padh kar hi chalo (labels na dikhen to screen share se dekho): aam taur pe Next, phir description field, phir publish button. 'Share to …' wale switch, Boost aur Accounts Center ko mat chhuo. NIYAM: Share dabane se PEHLE user ko caption aur kya post hoga wo batao aur saaf 'haan' ka intezaar karo. Share ek hi baar dabao. \"Post ho gayi\" tabhi bolo jab screen pe upload ya posted dikhe. Chhodna ho to Back dabao aur 'Discard' lo — adhoori reel screen pe mat chhodo.";
        }
        return AbstractC1815Rl1.g(str2, g, str3);
    }

    public static C1617Po e(Context context) {
        Object rk1;
        try {
            Intent registerReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
            int a2 = (intExtra < 0 || intExtra2 <= 0) ? a(context) : (intExtra * 100) / intExtra2;
            int intExtra3 = registerReceiver != null ? registerReceiver.getIntExtra("plugged", -1) : -1;
            int intExtra4 = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
            int i = 2;
            if (intExtra3 <= 0 || intExtra4 != 5) {
                if (intExtra3 <= 0 || intExtra4 != 2) {
                    if (intExtra3 > 0) {
                        i = 3;
                    } else if (intExtra4 != 2) {
                        i = intExtra3 == 0 ? 4 : 5;
                    }
                }
                i = 1;
            }
            rk1 = new C1617Po(a2, intExtra3 <= 0 ? "" : (intExtra3 & 1) != 0 ? "charger" : (intExtra3 & 2) != 0 ? "USB" : (intExtra3 & 4) != 0 ? "wireless" : "dock", i);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object c1617Po = new C1617Po(a(context), "", 5);
        if (rk1 instanceof RK1) {
            rk1 = c1617Po;
        }
        return (C1617Po) rk1;
    }

    public static void f(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(AbstractC4244g8.j("at index ", i2));
            }
        }
    }
}
