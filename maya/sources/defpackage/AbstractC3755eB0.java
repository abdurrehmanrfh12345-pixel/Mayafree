package defpackage;

import java.util.Map;

/* renamed from: eB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3755eB0 {
    public static final Map a;

    static {
        EnumC3254cB0 enumC3254cB0 = EnumC3254cB0.TAB;
        C1727Qp1 c1727Qp1 = new C1727Qp1("tab", enumC3254cB0);
        C1727Qp1 c1727Qp12 = new C1727Qp1("next", enumC3254cB0);
        C1727Qp1 c1727Qp13 = new C1727Qp1("next field", enumC3254cB0);
        EnumC3254cB0 enumC3254cB02 = EnumC3254cB0.SHIFT_TAB;
        C1727Qp1 c1727Qp14 = new C1727Qp1("shift+tab", enumC3254cB02);
        C1727Qp1 c1727Qp15 = new C1727Qp1("tab+shift", enumC3254cB02);
        C1727Qp1 c1727Qp16 = new C1727Qp1("previous field", enumC3254cB02);
        EnumC3254cB0 enumC3254cB03 = EnumC3254cB0.ENTER;
        C1727Qp1 c1727Qp17 = new C1727Qp1("enter", enumC3254cB03);
        C1727Qp1 c1727Qp18 = new C1727Qp1("return", enumC3254cB03);
        C1727Qp1 c1727Qp19 = new C1727Qp1("go", enumC3254cB03);
        EnumC3254cB0 enumC3254cB04 = EnumC3254cB0.SELECT_ALL;
        C1727Qp1 c1727Qp110 = new C1727Qp1("ctrl+a", enumC3254cB04);
        C1727Qp1 c1727Qp111 = new C1727Qp1("select all", enumC3254cB04);
        EnumC3254cB0 enumC3254cB05 = EnumC3254cB0.COPY;
        C1727Qp1 c1727Qp112 = new C1727Qp1("ctrl+c", enumC3254cB05);
        C1727Qp1 c1727Qp113 = new C1727Qp1("copy", enumC3254cB05);
        EnumC3254cB0 enumC3254cB06 = EnumC3254cB0.PASTE;
        C1727Qp1 c1727Qp114 = new C1727Qp1("ctrl+v", enumC3254cB06);
        C1727Qp1 c1727Qp115 = new C1727Qp1("paste", enumC3254cB06);
        EnumC3254cB0 enumC3254cB07 = EnumC3254cB0.CUT;
        C1727Qp1 c1727Qp116 = new C1727Qp1("ctrl+x", enumC3254cB07);
        C1727Qp1 c1727Qp117 = new C1727Qp1("cut", enumC3254cB07);
        EnumC3254cB0 enumC3254cB08 = EnumC3254cB0.BACKSPACE;
        C1727Qp1 c1727Qp118 = new C1727Qp1("backspace", enumC3254cB08);
        C1727Qp1 c1727Qp119 = new C1727Qp1("bksp", enumC3254cB08);
        EnumC3254cB0 enumC3254cB09 = EnumC3254cB0.CLEAR;
        C1727Qp1 c1727Qp120 = new C1727Qp1("clear", enumC3254cB09);
        C1727Qp1 c1727Qp121 = new C1727Qp1("delete all", enumC3254cB09);
        C1727Qp1 c1727Qp122 = new C1727Qp1("ctrl+a+backspace", enumC3254cB09);
        EnumC3254cB0 enumC3254cB010 = EnumC3254cB0.ESCAPE;
        C1727Qp1 c1727Qp123 = new C1727Qp1("esc", enumC3254cB010);
        C1727Qp1 c1727Qp124 = new C1727Qp1("escape", enumC3254cB010);
        EnumC3254cB0 enumC3254cB011 = EnumC3254cB0.UP;
        C1727Qp1 c1727Qp125 = new C1727Qp1("up", enumC3254cB011);
        EnumC3254cB0 enumC3254cB012 = EnumC3254cB0.DOWN;
        C1727Qp1 c1727Qp126 = new C1727Qp1("down", enumC3254cB012);
        EnumC3254cB0 enumC3254cB013 = EnumC3254cB0.LEFT;
        C1727Qp1 c1727Qp127 = new C1727Qp1("left", enumC3254cB013);
        EnumC3254cB0 enumC3254cB014 = EnumC3254cB0.RIGHT;
        C1727Qp1 c1727Qp128 = new C1727Qp1("right", enumC3254cB014);
        C1727Qp1 c1727Qp129 = new C1727Qp1("arrowup", enumC3254cB011);
        C1727Qp1 c1727Qp130 = new C1727Qp1("arrowdown", enumC3254cB012);
        C1727Qp1 c1727Qp131 = new C1727Qp1("arrowleft", enumC3254cB013);
        C1727Qp1 c1727Qp132 = new C1727Qp1("arrowright", enumC3254cB014);
        EnumC3254cB0 enumC3254cB015 = EnumC3254cB0.PAGE_DOWN;
        C1727Qp1 c1727Qp133 = new C1727Qp1("pagedown", enumC3254cB015);
        C1727Qp1 c1727Qp134 = new C1727Qp1("page down", enumC3254cB015);
        C1727Qp1 c1727Qp135 = new C1727Qp1("pgdn", enumC3254cB015);
        EnumC3254cB0 enumC3254cB016 = EnumC3254cB0.PAGE_UP;
        C1727Qp1 c1727Qp136 = new C1727Qp1("pageup", enumC3254cB016);
        C1727Qp1 c1727Qp137 = new C1727Qp1("page up", enumC3254cB016);
        C1727Qp1 c1727Qp138 = new C1727Qp1("pgup", enumC3254cB016);
        EnumC3254cB0 enumC3254cB017 = EnumC3254cB0.UNDO;
        a = CP0.f(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, c1727Qp19, c1727Qp110, c1727Qp111, c1727Qp112, c1727Qp113, c1727Qp114, c1727Qp115, c1727Qp116, c1727Qp117, c1727Qp118, c1727Qp119, c1727Qp120, c1727Qp121, c1727Qp122, c1727Qp123, c1727Qp124, c1727Qp125, c1727Qp126, c1727Qp127, c1727Qp128, c1727Qp129, c1727Qp130, c1727Qp131, c1727Qp132, c1727Qp133, c1727Qp134, c1727Qp135, c1727Qp136, c1727Qp137, c1727Qp138, new C1727Qp1("ctrl+z", enumC3254cB017), new C1727Qp1("undo", enumC3254cB017));
    }
}
