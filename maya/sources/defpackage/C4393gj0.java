package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: gj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4393gj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6145nj0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ List T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4393gj0(C6145nj0 c6145nj0, String str, List list, ArrayList arrayList, CS cs) {
        super(2, cs);
        this.R = c6145nj0;
        this.S = str;
        this.T = list;
        this.U = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4393gj0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4393gj0(this.R, this.S, this.T, (ArrayList) this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.R;
        c6145nj0.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.U.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C7233s5 c7233s5 = (C7233s5) it.next();
            C3891ej0 f = c6145nj0.f();
            String str = c7233s5.a;
            String str2 = this.S;
            boolean z = f.h(str2, str) != null;
            String str3 = c7233s5.a;
            if (!z || this.T.contains(str3)) {
                String str4 = c7233s5.b;
                int length = str4.length();
                String str5 = c7233s5.c;
                if (length != 0) {
                    String h = c6145nj0.f().h(str2, str3);
                    if (h == null) {
                        arrayList2.add(str3.concat(": local copy me hai hi nahi"));
                    } else {
                        PN2 e = C7562tO2.e(h, str4, str5, false);
                        if (e instanceof C8722y20) {
                            C8722y20 c8722y20 = (C8722y20) e;
                            if (c6145nj0.f().n(str2, str3, c8722y20.c)) {
                                StringBuilder i = AbstractC1815Rl1.i(str3, " line ");
                                i.append(c8722y20.e);
                                arrayList.add(i.toString());
                            } else {
                                arrayList2.add(str3.concat(": save nahi hui"));
                            }
                        } else if (e instanceof C8972z20) {
                            arrayList2.add(str3.concat(": agent ne jo purana code quote kiya wo file me mila nahi"));
                        } else if (e instanceof C8472x20) {
                            StringBuilder i2 = AbstractC1815Rl1.i(str3, ": wo snippet ");
                            i2.append(((C8472x20) e).c);
                            i2.append(" jagah hai, isliye kuch nahi badla");
                            arrayList2.add(i2.toString());
                        } else if (e instanceof A20) {
                            arrayList2.add(str3.concat(": purana aur naya code ek jaisa tha"));
                        }
                    }
                } else if (z) {
                    arrayList2.add(str3 + ": pehle se hai, nayi banane se mana kiya");
                } else if (c6145nj0.f().n(str2, str3, str5)) {
                    arrayList.add("nayi file: ".concat(str3));
                } else {
                    arrayList2.add(str3.concat(": likhi nahi ja saki"));
                }
            } else {
                arrayList2.add(str3 + ": ye file agent ko di hi nahi gayi thi, isliye chhodi");
            }
        }
        if (arrayList.isEmpty()) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Kuch bhi apply nahi hua:\n", SK.R(arrayList2, "\n", null, null, null, 62), "\n\nKaam thoda alag tarike se batao, ya file khud padh ke github_edit_file se karo."), false);
        }
        StringBuilder sb = new StringBuilder(AbstractC5894mj.i("Local copy me ", arrayList.size(), " badlaav ho gaye:\n"));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC1815Rl1.k("  ", (String) it2.next(), "\n", sb);
        }
        if (!arrayList2.isEmpty()) {
            sb.append("\nYe nahi ho paye:\n");
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                AbstractC1815Rl1.k("  ", (String) it3.next(), "\n", sb);
            }
        }
        sb.append("\nAbhi sab phone pe hai, GitHub pe kuch nahi gaya. github_local_changes se padh ke user ko sunao, phir haan mile to github_push_changes.");
        return AbstractC8195vw.s("success", "message", sb.toString(), true);
    }
}
