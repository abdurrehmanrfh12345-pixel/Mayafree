package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class EX2 {
    public static String a(O12 o12) {
        if (o12 instanceof I12) {
            return null;
        }
        if (o12.equals(J12.a)) {
            return "This box has a password. Type it to add the box.";
        }
        if (o12.equals(N12.a)) {
            return "Wrong password. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
        }
        if (o12 instanceof G12) {
            int i = ((G12) o12).a;
            return i > 0 ? AbstractC5894mj.i("Too many wrong passwords — the box takes none for ", i, " seconds. Wait, then try again.") : "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
        }
        if (o12.equals(C12.a)) {
            return "That is not a Box ID. It looks like 70:4B:CA:6D:B1:5C — 12 letters and numbers.";
        }
        if (o12.equals(L12.a)) {
            return "No box with this ID has ever been online. Check the ID — or, if the box has never had WiFi, add it from next to it.";
        }
        if (o12.equals(E12.a)) {
            return "The box is not connected to the internet right now — check its power and WiFi.";
        }
        if (o12.equals(F12.a)) {
            return "This box still has the default password, which only works next to it. Add it on its own WiFi or over Bluetooth — or ask whoever has it to set a password first.";
        }
        if (o12.equals(K12.a)) {
            return "No internet on this phone.";
        }
        if (o12.equals(H12.a)) {
            return "The box didn't answer — try again.";
        }
        if (o12.equals(M12.a)) {
            return "The box can't be reached from here — check its power, and that it is on WiFi.";
        }
        if (o12 instanceof D12) {
            return b(((D12) o12).a);
        }
        throw new RuntimeException();
    }

    public static String b(EnumC6418op enumC6418op) {
        switch (enumC6418op.ordinal()) {
            case 0:
                return "This phone doesn't have Bluetooth LE.";
            case 1:
                return "Maya".concat(" isn't allowed to use Bluetooth yet.");
            case 2:
                return "Bluetooth is switched off.";
            case 3:
                return "Couldn't connect. Move closer and check the box has power. If another phone is connected to it over Bluetooth, close the app there first.";
            case 4:
                return "That device didn't answer like a MAYA box.";
            case 5:
                return "Wrong password. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
            case 6:
                return "The box's password was changed — enter the new one.";
            case 7:
                return "The box was reset with its button. Tap the button on the box once and it is added back by itself.";
            case 8:
                return "This box still has the default password, and over Bluetooth that only works for 5 minutes after its button is pressed. Press the button on the box once, then try again.";
            case 9:
                return "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
            case 10:
                return "This box has a password. Type it to add the box.";
            case 11:
                return "This box has old firmware (before 1.5) and can't be used over Bluetooth. Update the box.";
            case 12:
                return "The Bluetooth connection dropped. Try again.";
            default:
                throw new RuntimeException();
        }
    }

    public static String c(HashMap hashMap, Set set) {
        String str;
        Iterator it = set.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            StringBuilder sb = (StringBuilder) hashMap.get((String) it.next());
            if (sb != null) {
                str = sb.toString();
            }
        } while (str == null);
        if (str == null) {
            str = "";
        }
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', 8220, 8221)).toString();
    }

    public static final void d(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void e(String str) {
        throw new IllegalStateException(str);
    }

    public static final void f(String str) {
        throw new IllegalStateException(str);
    }
}
