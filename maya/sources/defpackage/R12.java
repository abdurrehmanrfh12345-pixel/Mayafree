package defpackage;

/* loaded from: classes.dex */
public final class R12 implements T12 {
    public final String a;
    public final EnumC2970b22 b;
    public final Y12 c;

    public R12(String str, EnumC2970b22 enumC2970b22, Y12 y12) {
        this.a = str;
        this.b = enumC2970b22;
        this.c = y12;
    }

    public final String a() {
        String j;
        EnumC2970b22 enumC2970b22 = EnumC2970b22.T;
        Y12 y12 = this.c;
        String str = this.a;
        EnumC2970b22 enumC2970b222 = this.b;
        if (enumC2970b222 == enumC2970b22) {
            int i = y12 == null ? -1 : Q12.a[y12.ordinal()];
            if (i == -1) {
                return AbstractC5894mj.j(str, " isn't in Bluetooth range — move closer, or check its power.");
            }
            if (i == 1) {
                return AbstractC1815Rl1.g("Bluetooth is off — turn it on to control ", str, ".");
            }
            if (i == 2) {
                return AbstractC1815Rl1.g("Maya isn't allowed to use Bluetooth — allow it to control ", str, ".");
            }
            throw new RuntimeException();
        }
        String str2 = "";
        switch (enumC2970b222.ordinal()) {
            case 0:
                j = AbstractC5894mj.j(str, " is offline — check its power and WiFi.");
                break;
            case 1:
                j = AbstractC1815Rl1.g("No internet on this phone — can't reach ", str, ".");
                break;
            case 2:
                j = AbstractC5894mj.j(str, " didn't answer — try again.");
                break;
            case 3:
                j = AbstractC5894mj.j(str, " isn't answering on this WiFi — check its power.");
                break;
            case 4:
                j = AbstractC5894mj.j(str, " has old firmware and only works on its own WiFi. Update the box to use it from anywhere.");
                break;
            case 5:
                j = AbstractC5894mj.j(str, " refused that command.");
                break;
            case 6:
                j = "";
                break;
            case 7:
                j = AbstractC5894mj.j(str, " has never been on the internet, so it only works next to it — on its WiFi or over Bluetooth.");
                break;
            case 8:
                j = AbstractC5894mj.j(str, "'s password was changed — enter the new one in Devices.");
                break;
            case 9:
                j = AbstractC5894mj.j(str, " was reset with its button. Tap the button on the box once, then try again.");
                break;
            case 10:
                j = AbstractC1815Rl1.g("Enter ", str, "'s password in Devices to use it.");
                break;
            default:
                throw new RuntimeException();
        }
        if (enumC2970b222 == EnumC2970b22.V || enumC2970b222 == EnumC2970b22.X || enumC2970b222 == EnumC2970b22.W) {
            return j;
        }
        int i2 = y12 == null ? -1 : Q12.a[y12.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                str2 = " Turn on Bluetooth to control it while you're next to it.";
            } else {
                if (i2 != 2) {
                    throw new RuntimeException();
                }
                str2 = " Allow Bluetooth for Maya to control it while you're next to it.";
            }
        }
        return AbstractC5894mj.j(j, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R12)) {
            return false;
        }
        R12 r12 = (R12) obj;
        return TX2.b(this.a, r12.a) && this.b == r12.b && this.c == r12.c;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Y12 y12 = this.c;
        return hashCode + (y12 == null ? 0 : y12.hashCode());
    }

    public final String toString() {
        return "Offline(name=" + this.a + ", why=" + this.b + ", nearby=" + this.c + ")";
    }
}
