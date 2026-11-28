package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class VZ2 {
    public static C1854Rv0 a;

    public static final int a(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static C3281cI b(int i, List list, boolean z) {
        if (list.isEmpty()) {
            return new C3281cI("", "", true);
        }
        if (z) {
            return new C3281cI("", AbstractC8195vw.i("(Dhyaan do: ", list.size(), " badlaav file me apply nahi ho paaye — ", SK.R(SK.l0(list, 3), "; ", null, null, null, 62), ".)"), true);
        }
        return new C3281cI(AT0.i("[EDIT LAGI HI NAHI — DONE se pehle theek karo]\n", i > 0 ? AbstractC5894mj.i("Kuch edits lag gayi, par ye ", list.size(), " nahi lagi:") : "Is turn ki koi bhi edit file me apply nahi hui:", "\n", SK.R(SK.l0(list, 6), "\n", null, null, EG.X, 30), "\nMatlab jo tumne kaha wo project me abhi hai hi nahi. Jis file me badlaav chahiye use pehle READ karo, phir ya WRITE se poori file likho, ya SEARCH block me file ka asli text hu-ba-hu (character by character, indent ke saath) quote karo. Uske baad DONE bolo."), "", false);
    }
}
